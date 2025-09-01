package com.smp2.annuniatorService.toolsZX;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp.common.processtask.WebSignalBufferManager;
import com.smp2.annuniatorService.toolsZX._4U.CMD_4U_A1_GetTrouble;
import com.smp2.collections.StatusSetAllDevices;

import java.util.concurrent.atomic.AtomicInteger;

public class AnnuniatorServerDataProcessThreadPool {
    private static final Logger logger = LoggerFactory.getLogger(AnnuniatorServerDataProcessThreadPool.class);
    
    // 线程池配置常量
    private static final int CORE_POOL_SIZE = 3;
    private static final int MAX_POOL_SIZE = 40;
    private static final int KEEP_ALIVE_TIME = 1;
    private static final int QUEUE_CAPACITY = 40;
    
    private final ExecutorService executor;
    private String validToken = "";
    private final Object _sync = new Object();
    
    public AnnuniatorServerDataProcessThreadPool() {
        this.executor = initThreadPool();
        logger.info("AnnuniatorServerDataProcessThreadPool initialized");
    }

    protected ExecutorService initThreadPool() {
        return new ThreadPoolExecutor(
            CORE_POOL_SIZE,
            MAX_POOL_SIZE,
            KEEP_ALIVE_TIME,
            TimeUnit.SECONDS,
            new ArrayBlockingQueue<>(QUEUE_CAPACITY),
            new CustomThreadFactory("AnnuniatorProcessor-"),
            new CustomRejectionHandler()
        );
    }
    
    public void setValidToken(String token) {
        if (token == null || token.trim().isEmpty()) {
            logger.warn("Attempt to set empty or null token");
            return;
        }
        this.validToken = token;
        logger.debug("Token updated successfully");
    }

    public void addAutouploadDataItem(String dataItem, byte[] respByte) {
        if (dataItem == null || respByte == null) {
            logger.error("Null data item or response bytes received");
            return;
        }
        
        try {
            dataProcessInThreadPool(dataItem, respByte);
        } catch (Exception e) {
            logger.error("Failed to process data item: {}", dataItem, e);
        }
    }

    protected void dataProcessInThreadPool(String dataItem, byte[] respByte) {
        if (executor == null || executor.isShutdown()) {
            logger.warn("Thread pool is not available");
            return;
        }

        executor.submit(() -> {
            try {
                JSONObject obj = DataString2JSONObject(dataItem, respByte);
                if (obj != null) {
                    ParseJsonObj(obj);
                }
            } catch (Exception e) {
                logger.error("Error processing data in thread pool", e);
            }
        });
    }

    protected JSONObject DataString2JSONObject(String dataItem, byte[] respByte) {
        try {
            validateInputData(dataItem);
            
            JSONObject objectRoot = JSONObject.parseObject(dataItem);
            JSONObject message = getRequiredJsonObject(objectRoot, "Message");
            String token = getRequiredString(message, "Token");
            String type = getRequiredString(message, "Type");

            if ("PUSH".equals(type)) {
                if (!validToken.equals(token)) {
                    logger.warn("Token validation failed. Expected: {}, Received: {}", 
                              validToken, maskToken(token));
                    return null;
                }
                return objectRoot;
            }
            
            return null;
        } catch (Exception e) {
            logger.error("Failed to parse JSON data. Data: {}", maskSensitiveData(dataItem), e);
            if (logger.isDebugEnabled()) {
                logger.debug("Raw response bytes: {}", bytesToHexString(respByte));
            }
            return null;
        }
    }

    protected void ParseJsonObj(JSONObject jsonRoot) {
        try {
            JSONObject body = getRequiredJsonObject(jsonRoot.getJSONObject("Message"), "Body");
            String operation = getRequiredString(body, "Operation");
            JSONObject param = body.getJSONObject("Param");
            String signalIp = getRequiredString(body, "SignalIp");
            int signalType = body.getIntValue("SignalType");

            if (signalType == -1) {
                logger.warn("Invalid signal type for IP: {}", signalIp);
                return;
            }

            if (param == null) {
                logger.warn("Null parameters received for operation: {} from IP: {}", operation, signalIp);
                return;
            }

            processOperation(operation, param, signalIp, signalType);
        } catch (Exception e) {
            logger.error("Error parsing JSON object: {}", jsonRoot, e);
        }
    }

	private void processOperation(String operation, JSONObject param, String signalIp, int signalType) {
		try {
			//System.out.println("[realtime]:"+param.toJSONString());
			if(signalIp==null) return;
			if(operation==null) return;
			switch (operation) {
				case "UploadOutputStatus_5U":
					processUploadStatus5U(param, signalIp);
					break;
				case "UploadCountdownInfo_5U":
					StatusSetAllDevices.ParseCountDownInfo_5U(param, signalIp);
					break;
				case "UploadFaultInfo_5U":
					StatusSetAllDevices.ParseFaultInfo_5U(param, signalIp);
					break;
				case "UploadOnlineStatus_4U":
					StatusSetAllDevices.ParseOnlineStatus_4U(param, signalIp);
					break;
				case "UploadCheckTimeResult":
					StatusSetAllDevices.ParseSignalTimeCheck(param, signalIp);
					break;
				case "UploadFaultInfo_4U":
					processFaultInfo4U(param, signalIp);
					break;
				case "UploadDetectionData_5U":
					StatusSetAllDevices.ParseDetectionData_5U(param, signalIp);
					break;
				case "UploadQueueLength_5U":
					StatusSetAllDevices.ParseQueueLength_5U(param, signalIp);
					break;
				case "UploadHandControlInfo_5U":
					StatusSetAllDevices.ParseHandControlInfo_5U(param, signalIp);
					break;
				case "UploadCheckTimeFault":
					StatusSetAllDevices.ParseCheckTimeFault(param, signalIp);
					break;
				case "Server4GUpload":
					StatusSetAllDevices.Parse4GHeartBeat(param, signalIp);
					break;
				case "UploadFaultInfo_1_4U":
					StatusSetAllDevices.ParseFaultInfo_5U(param, signalIp);
					break;
				case "UploadDetectionData_1_4U":
				case "UploadDetectionData_4U":
					StatusSetAllDevices.ParseDetectionData_5U(param, signalIp);
					break;
				case "UploadOutputStatus_Jari2007":
					StatusSetAllDevices.ParseRealTimeInfoColor_Jari(param, signalIp);
					break;
				case "UploadCurrentStatus_Jari2007":
					StatusSetAllDevices.ParseRealTimeInfoTime_Jari(param, signalIp);
					break;
				case "UploadEvent_Jari2007":
					processJariEventUpload(param, signalIp);
					break;
				case "UploadInvalidGreenTime_Phase_5U":
					StatusSetAllDevices.ParseInvalidGreenTimeInfoByPhase(param, signalIp);
					break;
				case "UploadInvalidGreenTime_Lane_5U":
					StatusSetAllDevices.ParseInvalidGreenTimeInfoByChannels(param, signalIp);
					break;
				case "UploadRealTimeStatus_Hik":
					StatusSetAllDevices.ParseRealTimeInfo_HK(param, signalIp);
					break;
				case "UploadRealTimeStatus_Hisense":
					StatusSetAllDevices.ParseRealTimeInfo_Hisense(param, signalIp);
					break;
				case "UploadRealTimeStatus_Hik2020":
					StatusSetAllDevices.ParseRealTimeInfo_HK2020(param, signalIp);
					break;
				case "Upload_2017":
					process2017Upload(param, signalIp);
					break;
				case "Upload_HLYY2017":
					processHLYY2017Upload(param, signalIp);
					break;
				case "UploadPreviousPeriodInfo_2017":
					StatusSetAllDevices.ParseGreenLosingDirection_2017(param, signalIp);
					break;
				case "UploadRealTimeStatus_2017":
					StatusSetAllDevices.ParseRealTimeInfo_2017(param, signalIp);
					break;
				case "GetSignalTypeList":
					StatusSetAllDevices.setRequiredUpdateWithoutReload();
					break;
				case "RealtimeStatus":
					ParseRealTimeStatus(param);
					break;
				case "SignalOffline":
					String offlineIp = checkSignalIP(signalIp, param);
					StatusSetAllDevices.ParseOfflineStatusCommon(offlineIp);
					break;
				case "SignalOnline":
					String onlineIp = checkSignalIP(signalIp, param);
					StatusSetAllDevices.ParseOnlineStatusCommon(onlineIp);
					break;
				case "UploadSignalInfo":
					System.out.println("[UploadSignalInfo]:"+param.toJSONString());
					WebSignalBufferManager.receiveSignalData(param.toJSONString());
					break;
				case "RemoveSignalInfo":
					System.out.println("[RemoveSignalInfo]:"+param.toJSONString());
					WebSignalBufferManager.receiveRemoveSignalData(param.toJSONString());
					break;
					
				// 忽略的消息
				case "UploadCurPhase_4U":
				case "UploadCurrentDayplan_2017":
					break;
				default:
					logger.debug("Unhandled operation: {}", operation);
			}
		} catch (Exception e) {
			logger.error("Error processing operation: {} for IP: {}: {}", new Object[]{operation, signalIp, e.getMessage()}, e);
			//logger.error("Error processing operation: {} for IP: {}: {}", new Object[]{operation, signalIp, e});
		}
	}

    private void processUploadStatus5U(JSONObject param, String signalIp) {
        try {
            //logger.debug("Processing UploadStatus5U for IP: {}", signalIp);
            StatusSetAllDevices.ParseRealTimeInfo_5U(param, signalIp);
        } catch (Exception e) {
        	logger.error("Failed to process UploadStatus5U. IP: {}, Params: {}",  new Object[]{signalIp, param}, e);
        }
    }
	
	private void process2017Upload(JSONObject param, String signalIp) {
		if (param == null || !param.containsKey("DataItem")) {
			logger.warn("Invalid 2017 upload data for IP: {}", signalIp);
			return;
		}
		try {
			StatusSetAllDevices.ParseUploadInfo_2017(param.getJSONObject("DataItem"), signalIp);
		} catch (Exception e) {
			logger.error("Failed to process 2017 upload data. IP: {}", 
						signalIp, e);
		}
	}
	private void processHLYY2017Upload(JSONObject param, String signalIp) {
		if (param == null || !param.containsKey("DataItem")) {
			logger.warn("Invalid HLYY 2017 upload data for IP: {}", signalIp);
			return;
		}
		try {
			StatusSetAllDevices.ParseRealTimeInfo_HLYY(param, signalIp);
		} catch (Exception e) {
			logger.error("Failed to process 2017 upload data. IP: {}", signalIp, e);
			e.printStackTrace();
		}
	}
	private void processJariEventUpload(JSONObject param, String signalIp) {
		if (param == null || !param.containsKey("DataItem")) {
			logger.warn("Invalid JariEvent upload data for IP: {}", signalIp);
			return;
		}
		try {
			System.out.println("UploadEvent_Jari2007 upload:"+param.toJSONString());
			//StatusSetAllDevices.ParseUploadInfo_2017(param.getJSONObject("DataItem"), signalIp);
		} catch (Exception e) {
			logger.error("Failed to process 2017 upload data. IP: {}", signalIp, e);
		}
	}

    private void processFaultInfo4U(JSONObject param, String signalIp) {
        try {
			int troubleNo = param.getIntValue("MaxFaultNo");
			if ("UnKnown".equals(param.getString("FaultType"))) {
				return;
			}
			if (troubleNo < 0 || troubleNo > 2000) {
				logger.warn("Invalid trouble number: {} for IP: {}", troubleNo, signalIp);
				return;
			}
			
			CMD_4U_A1_GetTrouble trouble = new CMD_4U_A1_GetTrouble(troubleNo);
			JSONObject data = trouble.getLatestTrouble(signalIp, null);
			if (data != null) {
				StatusSetAllDevices.ParseFaultInfo_4U(data, signalIp);
			}
		} catch (Exception e) {
			logger.error("Failed to process fault info 4U. IP: {}", 
						signalIp, e);
		}
    }
    
    protected void ParseRealTimeStatus(JSONObject param) {
        try {
            if (param == null) {
                logger.warn("Received null parameter for real-time status");
                return;
            }

            JSONArray signalList = param.getJSONArray("SignalStatus");
            int signalCount = param.getIntValue("SignalCount");

            if (signalList == null || signalList.size() != signalCount) {
                logger.error("Signal list size mismatch. Expected: {}, Actual: {}", 
                            signalCount, signalList == null ? 0 : signalList.size());
                return;
            }

            for (int i = 0; i < signalCount; i++) {
                JSONObject signalStatus = signalList.getJSONObject(i);
                if (signalStatus == null) {
                    logger.warn("Null signal status at index: {}", i);
                    continue;
                }

                String signalIp = signalStatus.getString("SignalIp");
                if (signalIp == null || signalIp.trim().isEmpty()) {
                    logger.warn("Invalid signal IP at index: {}", i);
                    continue;
                }

                try {
                    StatusSetAllDevices.ParseRealTimeInfo_4U(signalStatus, signalIp);
                } catch (Exception e) {
                    logger.error("Failed to process real-time info for IP: {}",  signalIp, e);
                }
            }
        } catch (Exception e) {
            logger.error("Failed to parse real-time status: {}", 
                        param == null ? "null" : param.toJSONString(), e);
        }
    }

    // 辅助方法
    private void validateInputData(String data) {
        if (data == null || !data.startsWith("{\"Message\":")) {
            throw new IllegalArgumentException("Invalid data format");
        }
    }

    private JSONObject getRequiredJsonObject(JSONObject source, String key) {
        JSONObject value = source.getJSONObject(key);
        if (value == null) {
            throw new IllegalArgumentException("Required field missing: " + key);
        }
        return value;
    }

    private String getRequiredString(JSONObject source, String key) {
        String value = source.getString(key);
        if (value == null) {
            throw new IllegalArgumentException("Required field missing: " + key);
        }
        return value;
    }

    private String maskToken(String token) {
        if (token == null || token.length() <= 8) return "***";
        return token.substring(0, 4) + "..." + token.substring(token.length() - 4);
    }

    private String maskSensitiveData(String data) {
        // 实现敏感数据脱敏逻辑
        return data.replaceAll("\"Token\":\"[^\"]*\"", "\"Token\":\"***\"");
    }

    private String bytesToHexString(byte[] bytes) {
        if (bytes == null) return "null";
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) {
            sb.append(String.format("%02X ", b));
        }
        return sb.toString();
    }

    protected String checkSignalIP(String signalIP, JSONObject params) {
        try {
            // 对特殊IP "44.44.44.44" 的处理
            if ("44.44.44.44".equals(signalIP)) {
                String actualIP = params.getString("signal_ip");
                if (actualIP == null || actualIP.trim().isEmpty()) {
                    logger.warn("No actual IP found in params for special IP: {}", signalIP);
                    return signalIP;
                }
                //logger.debug("Mapped special IP {} to actual IP: {}", signalIP, actualIP);
                return actualIP;
            }
            return signalIP;
        } catch (Exception e) {
            logger.error("Error checking signal IP: {}", 
                        signalIP, e);
            return signalIP;  // 出错时返回原始IP
        }
    }
    // 自定义线程工厂
    private static class CustomThreadFactory implements ThreadFactory {
        private final ThreadGroup group;
        private final AtomicInteger threadNumber = new AtomicInteger(1);
        private final String namePrefix;

        CustomThreadFactory(String prefix) {
            SecurityManager s = System.getSecurityManager();
            group = (s != null) ? s.getThreadGroup() : Thread.currentThread().getThreadGroup();
            namePrefix = prefix;
        }

        @Override
        public Thread newThread(Runnable r) {
            Thread t = new Thread(group, r, namePrefix + threadNumber.getAndIncrement(), 0);
            if (t.isDaemon()) t.setDaemon(false);
            if (t.getPriority() != Thread.NORM_PRIORITY) t.setPriority(Thread.NORM_PRIORITY);
            return t;
        }
    }

    // 自定义拒绝策略
    private static class CustomRejectionHandler implements RejectedExecutionHandler {
        @Override
        public void rejectedExecution(Runnable r, ThreadPoolExecutor executor) {
            logger.error("Task rejected due to thread pool exhaustion. Active count: {}, Queue size: {}", 
                        executor.getActiveCount(), executor.getQueue().size());
        }
    }

    public void shutdown() {
        if (executor != null && !executor.isShutdown()) {
            try {
                executor.shutdown();
                if (!executor.awaitTermination(60, TimeUnit.SECONDS)) {
                    executor.shutdownNow();
                }
            } catch (InterruptedException e) {
                executor.shutdownNow();
                Thread.currentThread().interrupt();
            }
            logger.info("Thread pool shut down successfully");
        }
    }
}