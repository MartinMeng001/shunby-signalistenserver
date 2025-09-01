package dataServer.mqtt;

import org.eclipse.paho.client.mqttv3.IMqttDeliveryToken;
import org.eclipse.paho.client.mqttv3.MqttCallback;
import org.eclipse.paho.client.mqttv3.MqttClient;
import org.eclipse.paho.client.mqttv3.MqttConnectOptions;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.MqttMessage;

import com.alibaba.fastjson.JSONObject;
import com.smp.extendunit.AutoGuardLine.AutoGuardLineAction;
import com.smp.test.SchemeReq.SchemeReqFunction;

/**
 * 增强版MQTT回调处理类，不依赖ThreadRebootable
 */
public class EnhancedMqttCallback implements MqttCallback {
    
    private MqttClient client;
    private MqttConnectOptions options;
    private String[] topics;
    
    public EnhancedMqttCallback(MqttClient client, MqttConnectOptions options, String[] topics) {
        this.client = client;
        this.options = options;
        this.topics = topics;
        
        System.out.println("=== 增强版MQTT回调初始化 ===");
        System.out.println("客户端ID: " + client.getClientId());
        System.out.println("代理URI: " + client.getServerURI());
        System.out.println("主题数量: " + (topics != null ? topics.length : 0));
        System.out.println("已启用Paho自动重连机制");
    }

    @Override
    public void connectionLost(Throwable cause) {
        System.out.println("=== MQTT连接断开 ===");
        System.out.println("断开原因: " + cause.getMessage());
        System.out.println("异常类型: " + cause.getClass().getName());
        System.out.println("堆栈跟踪: ");
        cause.printStackTrace();
        
        System.out.println("Paho客户端自动重连机制将处理重连");
        
        // 由于设置了options.setAutomaticReconnect(true)，
        // Paho客户端会自动尝试重连，无需在这里手动重连
    }
    
    @Override
    public void deliveryComplete(IMqttDeliveryToken token) {
        try {
            // 消息发送完成回调
            if (token != null && token.getMessage() != null) {
                // 可以记录详细信息，但要避免过多日志
                // System.out.println("消息发送完成 - token ID: " + token.getMessageId());
            }
        } catch(Exception e) {
            System.out.println("处理消息发送完成回调时出错: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @Override
    public void messageArrived(String topic, MqttMessage message) throws Exception {
        // 消息到达回调
        if(topic == null) {
            System.out.println("收到消息但主题为null，忽略消息");
            return;
        }
        
        System.out.println("收到消息 - 主题: " + topic + ", QoS: " + message.getQos() + ", 重复: " + message.isDuplicate());
        
        try {
            // 处理特定主题
            if("mqtt/Simulator/reqScheme".equals(topic)) {
                processReqSchemeMessage(message);
            }
            else if("mqtt/AppData/crossStatusData".equals(topic)) {
                processCrossStatusDataMessage(message);
            }
            else {
                System.out.println("收到未知主题的消息: " + topic + " (未处理)");
            }
        } catch(Exception e) {
            System.out.println("处理消息时出错: " + e.getMessage());
            e.printStackTrace();
            // 捕获异常但不抛出，防止影响MQTT客户端
        }
    }
    
    /**
     * 处理reqScheme消息
     */
    private void processReqSchemeMessage(MqttMessage message) {
        byte[] payload = message.getPayload();
        if(payload != null) {
            if(payload.length > 0) {
                try {
                    String param = new String(payload, "utf-8");
                    System.out.println("处理 reqScheme 消息: " + param);
                    JSONObject paramsobj = JSONObject.parseObject(param);
                    SchemeReqFunction.addSchemeReqDataItem(paramsobj.getString("ip"), paramsobj.getString("type"));
                    System.out.println("reqScheme 消息处理成功");
                } catch(Exception e) {
                    System.out.println("处理 reqScheme 消息时出错: " + e.getMessage());
                    e.printStackTrace();
                }
            } else {
                System.out.println("reqScheme 消息的 payload 为空");
            }
        } else {
            System.out.println("reqScheme 消息的 payload 为 null");
        }
    }
    
    /**
     * 处理crossStatusData消息
     */
    private void processCrossStatusDataMessage(MqttMessage message) {
        byte[] payload = message.getPayload();
        if(payload != null) {
            if(payload.length > 0) {
                try {
                    String param = new String(payload, "utf-8");
                    System.out.println("处理 crossStatusData 消息 (长度: " + param.length() + ")");
                    AutoGuardLineAction.actionRun(param);
                    System.out.println("crossStatusData 消息处理成功");
                } catch(Exception e) {
                    System.out.println("处理 crossStatusData 消息时出错: " + e.getMessage());
                    e.printStackTrace();
                }
            } else {
                System.out.println("crossStatusData 消息的 payload 为空");
            }
        } else {
            System.out.println("crossStatusData 消息的 payload 为 null");
        }
    }
}