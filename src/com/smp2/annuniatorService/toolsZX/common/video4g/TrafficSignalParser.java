package com.smp2.annuniatorService.toolsZX.common.video4g;
import java.util.Base64;
import java.nio.charset.StandardCharsets;

public class TrafficSignalParser {
    public static void main(String[] args) {
        // 示例字符串
        String input = "192.168.2.45@100@5Y2O5YWJ6Lev5YyX5Lqs6Lev6Lev5Y+j@1@25.3.27.5";
        
        // 解析字符串
        parseTrafficSignalString(input);
    }
    
    public static void parseTrafficSignalString(String input) {
        // 使用@分割字符串
        String[] parts = input.split("@");
        
        if (parts.length != 5) {
            System.out.println("格式错误: 字符串应包含5个部分，由@分隔");
            return;
        }
        
        // 解析各部分
        String ip = parts[0];
        int signalType = Integer.parseInt(parts[1]);
        String base64Intersection = parts[2];
        int onlineStatus = Integer.parseInt(parts[3]);
        String version = parts[4];
        
        // 解码路口名
        String intersectionName = decodeBase64(base64Intersection);
        
        // 获取信号机类型名称
        String signalTypeName = getSignalTypeName(signalType);
        
        // 获取在线状态描述
        String statusDesc = onlineStatus == 1 ? "在线" : "离线";
        
        // 输出结果
        System.out.println("解析结果:");
        System.out.println("IP地址: " + ip);
        System.out.println("信号机类型: " + signalType + " - " + signalTypeName);
        System.out.println("路口名称: " + intersectionName);
        System.out.println("在线状态: " + onlineStatus + " - " + statusDesc);
        System.out.println("信号机版本: " + version);
    }
    
    private static String decodeBase64(String base64String) {
        try {
            byte[] decodedBytes = Base64.getDecoder().decode(base64String);
            return new String(decodedBytes, StandardCharsets.UTF_8);
        } catch (Exception e) {
            return "解码失败: " + e.getMessage();
        }
    }
    
    private static String getSignalTypeName(int signalType) {
        switch (signalType) {
            case 0: return "5U";
            case 1: return "GuoBiao";
            case 2: return "Ntcip";
            case 3: return "3U";
            case 4: return "4U";
            case 5: return "Junma";
            case 6: return "杰瑞2007";
            case 7: return "HK";
            case 8: return "Hisense";
            case 9: return "HK2020";
            case 10: return "DaHua";
            case 100: return "GB2017";
            case 102: return "华录易云";
            default: return "未知类型";
        }
    }
}
