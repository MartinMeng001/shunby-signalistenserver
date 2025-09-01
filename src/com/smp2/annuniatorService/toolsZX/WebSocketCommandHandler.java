// WebSocketCommandHandler.java
package com.smp2.annuniatorService.toolsZX;

import com.alibaba.fastjson.JSONObject;
import com.smp.test.LogTestServer;
import com.smp2.collections.StatusSetAllDevices;
import com.smp2.statusUnit.CrossStatusUnit;

import communicate.ownCommand.ownCommandAnswerBase;
import communicate.ownCommand.ownCommandEntry;
import communicate.sbCommand.sbCommandEntry;

import java.util.concurrent.ConcurrentHashMap;

public class WebSocketCommandHandler {
	private final WebSocketState state;
	private final ConcurrentHashMap<String, wsMessage> wsMessageMap;
	private final WebSocketClientStart clientStart;

	private static final int DEFAULT_4G_TIMEOUT_ADDITION = 3000;
	private static final int GB2017_SIGNAL_TYPE = 1;
	private static final int NTC_IP_SIGNAL_TYPE = 2;
	private static final int TYPE_4G = 3;

	public WebSocketCommandHandler(WebSocketState state, ConcurrentHashMap<String, wsMessage> wsMessageMap,
			WebSocketClientStart clientStart) {
		this.state = state;
		this.wsMessageMap = wsMessageMap;
		this.clientStart = clientStart;
	}

	public JSONObject getCmdAnswer_common(RequestCmdOperationObject cmd, String signal_ip, int signal_type,
			int waitMilliSec) throws Exception {
		if (!validateConnection())
			return null;

		try {
			CrossStatusUnit cross = StatusSetAllDevices.getCrossUnitByIP(signal_ip);
			if (cross == null)
				return null;

			String sip = getProcessedSignalIp(signal_ip, cross, waitMilliSec);
			if (sip.isEmpty())
				return null;

			return processCmdRequest(cmd, sip, cross.getAnnuniatorType(), waitMilliSec);
		} catch (Exception e) {
			LogTestServer.WriteDebugLog("[WebSocket] Command processing error: " + e.getMessage());
			return null;
		}
	}

	public JSONObject getCmdAnswer_4G(RequestCmdOperationObject cmd, String signal_ip, int waitMilliSec)
			throws Exception {
		if (!validateConnection())
			return null;

		try {
			CrossStatusUnit cross = StatusSetAllDevices.getCrossUnitByIP(signal_ip);
			if (cross == null || !cross.is4GType())
				return null;

			String sip = cross.getAnnuniator4GIP();
			if (sip.isEmpty())
				return null;

			return processCmdRequest(cmd, sip, TYPE_4G, waitMilliSec + DEFAULT_4G_TIMEOUT_ADDITION);
		} catch (Exception e) {
			LogTestServer.WriteDebugLog("[WebSocket] 4G command processing error: " + e.getMessage());
			return null;
		}
	}

	public ownCommandEntry getCmdAnswer_5U(RequestCmdOperationObject cmd, String signal_ip, int signal_type,
			int waitMilliSec) throws Exception {
		if (!validateConnection())
			return null;

		try {
			CrossStatusUnit cross = StatusSetAllDevices.getCrossUnitByIP(signal_ip);
			if (cross == null)
				return null;

			String sip = getProcessedSignalIp(signal_ip, cross, waitMilliSec);
			if (sip.isEmpty())
				return null;

			JSONObject result = processCmdRequest(cmd, sip, cross.getAnnuniatorType(), waitMilliSec);
			if (result != null) {
				return cmd.Parse_get(result);
			}
		} catch (Exception e) {
			LogTestServer.WriteDebugLog("[WebSocket] 5U get command error: " + e.getMessage());
		}
		return null;
	}

	public JSONObject getCmdAnswer1_5U(RequestCmdOperationObject cmd, String signal_ip, int signal_type,
			int waitMilliSec) throws Exception {
		if (!validateConnection())
			return null;

		try {
			CrossStatusUnit cross = StatusSetAllDevices.getCrossUnitByIP(signal_ip);
			if (cross == null)
				return null;

			String sip = getProcessedSignalIp(signal_ip, cross, waitMilliSec);
			if (sip.isEmpty())
				return null;

			JSONObject result = processCmdRequest(cmd, sip, cross.getAnnuniatorType(), waitMilliSec);
			if (result != null) {
				return cmd.Parse_get1(result);
			}
		} catch (Exception e) {
			LogTestServer.WriteDebugLog("[WebSocket] 5U get1 command error: " + e.getMessage());
		}
		return null;
	}

	public ownCommandAnswerBase setCmdAnswer_5U(RequestCmdOperationObject cmd, String signal_ip, int signal_type,
			int waitMilliSec) throws Exception {
		if (!validateConnection())
			return null;

		try {
			CrossStatusUnit cross = StatusSetAllDevices.getCrossUnitByIP(signal_ip);
			if (cross == null)
				return null;

			String sip = getProcessedSignalIp(signal_ip, cross, waitMilliSec);
			if (sip.isEmpty())
				return null;

			JSONObject result = processCmdRequest(cmd, sip, cross.getAnnuniatorType(), waitMilliSec);
			if (result != null) {
				return cmd.Parse_set(result);
			}
		} catch (Exception e) {
			LogTestServer.WriteDebugLog("[WebSocket] 5U set command error: " + e.getMessage());
		}
		return null;
	}

	public JSONObject setCmdAnswer1_5U(RequestCmdOperationObject cmd, String signal_ip, int signal_type,
			int waitMilliSec) throws Exception {
		if (!validateConnection())
			return null;

		try {
			CrossStatusUnit cross = StatusSetAllDevices.getCrossUnitByIP(signal_ip);
			if (cross == null)
				return null;

			String sip = getProcessedSignalIp(signal_ip, cross, waitMilliSec);
			if (sip.isEmpty())
				return null;

			JSONObject result = processCmdRequest(cmd, sip, cross.getAnnuniatorType(), waitMilliSec);
			if (result != null) {
				return cmd.Parse_set1(result);
			}
		} catch (Exception e) {
			LogTestServer.WriteDebugLog("[WebSocket] 5U set1 command error: " + e.getMessage());
		}
		return null;
	}

	public ownCommandAnswerBase delCmdAnswer_5U(RequestCmdOperationObject cmd, String signal_ip, int signal_type,
			int waitMilliSec) throws Exception {
		if (!validateConnection())
			return null;

		try {
			CrossStatusUnit cross = StatusSetAllDevices.getCrossUnitByIP(signal_ip);
			if (cross == null)
				return null;

			String sip = getProcessedSignalIp(signal_ip, cross, waitMilliSec);
			if (sip.isEmpty())
				return null;

			JSONObject result = processCmdRequest(cmd, sip, cross.getAnnuniatorType(), waitMilliSec);
			if (result != null) {
				return cmd.Parse_del(result);
			}
		} catch (Exception e) {
			LogTestServer.WriteDebugLog("[WebSocket] 5U del command error: " + e.getMessage());
		}
		return null;
	}

	public JSONObject delCmdAnswer_5U1(RequestCmdOperationObject cmd, String signal_ip, int signal_type,
			int waitMilliSec) throws Exception {
		if (!validateConnection())
			return null;

		try {
			CrossStatusUnit cross = StatusSetAllDevices.getCrossUnitByIP(signal_ip);
			if (cross == null)
				return null;

			String sip = getProcessedSignalIp(signal_ip, cross, waitMilliSec);
			if (sip.isEmpty())
				return null;

			JSONObject result = processCmdRequest(cmd, sip, cross.getAnnuniatorType(), waitMilliSec);
			if (result != null) {
				return cmd.Parse_del1(result);
			}
		} catch (Exception e) {
			LogTestServer.WriteDebugLog("[WebSocket] 5U del1 command error: " + e.getMessage());
		}
		return null;
	}

	public sbCommandEntry getCmdAnswer_4U(RequestCmdOperationObject cmd, String signal_ip, int signal_type,
			int waitMilliSec) throws Exception {
		if (!validateConnection()) {
			LogTestServer.WriteDebugLog("[WebSocket] 4U command - connection not available");
			return null;
		}

		try {
			CrossStatusUnit cross = StatusSetAllDevices.getCrossUnitByIP(signal_ip);
			if (cross == null)
				return null;

			String sip = signal_ip;
			signal_type = cross.getAnnuniatorType();

			if (cross.is4GType()) {
				sip = cross.getAnnuniator4GIP();
				waitMilliSec += DEFAULT_4G_TIMEOUT_ADDITION;
			}

			if (sip.isEmpty())
				return null;

			JSONObject result = processCmdRequest(cmd, sip, signal_type, waitMilliSec);
			if (result != null) {
				return cmd.Parse_4U(result);
			}
		} catch (Exception e) {
			LogTestServer.WriteDebugLog("[WebSocket] 4U command error: " + e.getMessage());
		}
		return null;
	}

	public JSONObject getCmdAnswer_4U1(RequestCmdOperationObject cmd, String signal_ip, int signal_type,
			int waitMilliSec) throws Exception {
		if (!validateConnection()) {
			LogTestServer.WriteDebugLog("[WebSocket] 4U1 command - connection not available");
			return null;
		}

		try {
			CrossStatusUnit cross = StatusSetAllDevices.getCrossUnitByIP(signal_ip);
			if (cross == null)
				return null;

			String sip = signal_ip;
			signal_type = cross.getAnnuniatorType();

			if (cross.is4GType()) {
				sip = cross.getAnnuniator4GIP();
				waitMilliSec += DEFAULT_4G_TIMEOUT_ADDITION;
			}

			if (sip.isEmpty())
				return null;

			JSONObject result = processCmdRequest(cmd, sip, signal_type, waitMilliSec);
			if (result != null) {
				return cmd.Parse_4U1(result);
			}
		} catch (Exception e) {
			LogTestServer.WriteDebugLog("[WebSocket] 4U1 command error: " + e.getMessage());
		}
		return null;
	}

	public JSONObject getCmdAnswer_GB2017(RequestCmdOperationObject cmd, String signal_ip, int signal_type,
			int waitMilliSec) throws Exception {
		if (!validateConnection()) {
			LogTestServer.WriteDebugLog("[WebSocket] GB2017 command - connection not available");
			return null;
		}

		try {
			CrossStatusUnit cross = StatusSetAllDevices.getCrossUnitByIP(signal_ip);
			if (cross == null)
				return null;

			String sip = signal_ip;
			signal_type = cross.getAnnuniatorType(); // 覆盖传入的 signal_type，使用设备实际类型

			if (cross.is4GType()) {
				sip = cross.getAnnuniator4GIP();
				waitMilliSec += DEFAULT_4G_TIMEOUT_ADDITION;
			}

			if (sip.isEmpty())
				return null;

			JSONObject result = processCmdRequest(cmd, sip, signal_type, waitMilliSec);
			if (result != null) {
				if ("ERR".equals(result.getString("ResponseType"))) {
					return null;
				}
				return result;
			}
		} catch (Exception e) {
			LogTestServer.WriteDebugLog("[WebSocket] GB2017 command error: " + e.getMessage());
		}
		return null;
	}

	public JSONObject getCmdAnswer_NtcIP(RequestCmdOperationObject cmd, String signal_ip, int signal_type, int waitMilliSec) throws Exception {
		if (!validateConnection())
			return null;

		try {
			CrossStatusUnit cross = StatusSetAllDevices.getCrossUnitByIP(signal_ip);
			if (cross == null)
				return null;

			String sip = signal_ip;
			signal_type = cross.getAnnuniatorType(); // 覆盖传入的 signal_type 值

			// 大华不支持4G类型
			if (cross.is4GType()) {
				LogTestServer.WriteDebugLog("[WebSocket] NtcIP doesn't support 4G type: " + signal_ip);
				return null;
			}

			if (sip.isEmpty())
				return null;

			RequestCmd request = createRequest(cmd, sip, signal_type);
			clientStart.SendReq(request);

			if (request.waitForResult(waitMilliSec)) {
				if (validateResponse(request, sip, signal_type, cmd.operationName)) {
					JSONObject param = request.GetRspParam();
					String responseType = request.GetRspType();
					removeWsMessage(request.Message.Seq);
					return cmd.Parse_DaHua(param, responseType);
				}
			} else {
				LogTestServer
						.WriteDebugLog(String.format("[WebSocket] Request timeout: %s - %s", cmd.operationName, sip));
			}
			removeWsMessage(request.Message.Seq);
		} catch (Exception e) {
			LogTestServer.WriteDebugLog("[WebSocket] NtcIP command error: " + e.getMessage());
		}
		LogTestServer.WriteDebugLog("[WebSocket] CmdAnswer[NTCIP-DAHUA] Error");
		return null;
	}

	public JSONObject getCmdAnswer_Jari2007(RequestCmdOperationObject cmd, String signal_ip, int signal_type,
			int waitMilliSec) throws Exception {
		if (!validateConnection()) {
			LogTestServer.WriteDebugLog("[WebSocket] Jari2007 command - connection not available");
			return null;
		}

		try {
			CrossStatusUnit cross = StatusSetAllDevices.getCrossUnitByIP(signal_ip);
			if (cross == null)
				return null;

			String sip = signal_ip;
			signal_type = cross.getAnnuniatorType();

			if (cross.is4GType()) {
				sip = cross.getAnnuniator4GIP();
				waitMilliSec += DEFAULT_4G_TIMEOUT_ADDITION;
			}

			if (sip.isEmpty())
				return null;

			RequestCmd request = createRequest(cmd, sip, signal_type);
			clientStart.SendReq(request);

			if (request.waitForResult(waitMilliSec)) {
				if (validateResponse(request, sip, signal_type, cmd.operationName)) {
					JSONObject param = request.GetRspParam();
					String responseType = request.GetRspType(); // 从 request 对象获取响应类型
					return cmd.Parse_Jari2007(param, responseType);
				}
			} else {
				LogTestServer
						.WriteDebugLog(String.format("[WebSocket] Request timeout: %s - %s", cmd.operationName, sip));
			}
			removeWsMessage(request.Message.Seq);
		} catch (Exception e) {
			LogTestServer.WriteDebugLog("[WebSocket] Jari2007 command error: " + e.getMessage());
		}
		return null;
	}

	public JSONObject getCmdAnswer_Hik(RequestCmdOperationObject cmd, String signal_ip, int signal_type,
			int waitMilliSec) throws Exception {
		if (!validateConnection()) {
			LogTestServer.WriteDebugLog("[WebSocket] Hik command - connection not available");
			return null;
		}

		try {
			LogTestServer.WriteDebugLog("[WebSocket] HKType IP = " + signal_ip);
			CrossStatusUnit cross = StatusSetAllDevices.getCrossUnitByIP(signal_ip);
			if (cross == null)
				return null;

			String sip = signal_ip;
			signal_type = cross.getAnnuniatorType();
			LogTestServer.WriteDebugLog("[WebSocket] HKType = " + signal_type);

			// 海康不支持4G模式
			// if (cross.is4GType()) {
			// sip = cross.getAnnuniator4GIP();
			// waitMilliSec += DEFAULT_4G_TIMEOUT_ADDITION;
			// }

			if (sip.isEmpty())
				return null;

			LogTestServer.WriteDebugLog("[WebSocket] HKType send Req");
			RequestCmd request = createRequest(cmd, sip, signal_type);
			clientStart.SendReq(request);

			if (request.waitForResult(waitMilliSec)) {
				if (validateResponse(request, sip, signal_type, cmd.operationName)) {
					JSONObject param = request.GetRspParam();
					String responseType = request.GetRspType();
					removeWsMessage(request.Message.Seq);
					return cmd.Parse_Hik(param, responseType);
				}
			} else {
				LogTestServer
						.WriteDebugLog(String.format("[WebSocket] Request timeout: %s - %s", cmd.operationName, sip));
			}
			removeWsMessage(request.Message.Seq);
		} catch (Exception e) {
			LogTestServer.WriteDebugLog("[WebSocket] Hik command error: " + e.getMessage());
		}
		return null;
	}

	public JSONObject getCmdAnswer_Hik2020(RequestCmdOperationObject cmd, String signal_ip, int signal_type,
			int waitMilliSec) throws Exception {
		if (!validateConnection()) {
			LogTestServer.WriteDebugLog("[WebSocket] Hik2020 command - connection not available");
			return null;
		}

		try {
			LogTestServer.WriteDebugLog("[WebSocket] HK2020Type IP = " + signal_ip);
			CrossStatusUnit cross = StatusSetAllDevices.getCrossUnitByIP(signal_ip);
			if (cross == null)
				return null;

			String sip = signal_ip;
			signal_type = cross.getAnnuniatorType();
			LogTestServer.WriteDebugLog("[WebSocket] HK2020Type = " + signal_type);

			// 海康不支持4G模式
			// if (cross.is4GType()) {
			// sip = cross.getAnnuniator4GIP();
			// waitMilliSec += DEFAULT_4G_TIMEOUT_ADDITION;
			// }

			if (sip.isEmpty())
				return null;

			LogTestServer.WriteDebugLog("[WebSocket] HK2020Type send Req");
			RequestCmd request = createRequest(cmd, sip, signal_type);
			clientStart.SendReq(request);

			if (request.waitForResult(waitMilliSec)) {
				if (validateResponse(request, sip, signal_type, cmd.operationName)) {
					JSONObject param = request.GetRspParam();
					String responseType = request.GetRspType();
					removeWsMessage(request.Message.Seq);
					return cmd.Parse_Hik2020(param, responseType);
				}
			} else {
				LogTestServer
						.WriteDebugLog(String.format("[WebSocket] Request timeout: %s - %s", cmd.operationName, sip));
			}
			removeWsMessage(request.Message.Seq);
		} catch (Exception e) {
			LogTestServer.WriteDebugLog("[WebSocket] Hik2020 command error: " + e.getMessage());
		}
		return null;
	}

	private boolean validateConnection() {
		if (!CommunicationManager.currentUsedCommunicate.getConnected()) {
			LogTestServer.WriteDebugLog("[WebSocket] Communication not connected");
			return false;
		}
		return true;
	}

	private String getProcessedSignalIp(String signal_ip, CrossStatusUnit cross, int waitMilliSec) {
		String sip = signal_ip;
		if (cross.is4GType()) {
			sip = cross.getAnnuniator4GIP();
			waitMilliSec += DEFAULT_4G_TIMEOUT_ADDITION;
		}
		return sip;
	}

	private JSONObject processCmdRequest(RequestCmdOperationObject cmd, String sip, int signalType, int waitMilliSec) {
		try {
			RequestCmd req = createRequest(cmd, sip, signalType);
			clientStart.SendReq(req);

			if (req.waitForResult(waitMilliSec)) {
				if (validateResponse(req, sip, signalType, cmd.operationName)) {
					JSONObject param = req.GetRspParam();
					removeWsMessage(req.Message.Seq);
					return param;
				}
			} else {
				LogTestServer
						.WriteDebugLog(String.format("[WebSocket] Request timeout: %s - %s", cmd.operationName, sip));
			}
			removeWsMessage(req.Message.Seq);
		} catch (Exception e) {
			LogTestServer.WriteDebugLog("[WebSocket] Request processing error: " + e.getMessage());
		}
		return null;
	}

	private RequestCmd createRequest(RequestCmdOperationObject cmd, String sip, int signalType) {
		RequestCmd req = new RequestCmd(state.getToken(), state.getFromIp(), state.getToIp());
		req.SetOperation(cmd, sip, signalType);
		return req;
	}

	private boolean validateResponse(RequestCmd req, String sip, int signalType, String operation) {
		if (req == null || req.GetRspSignalIp() == null)
			return false;

		return req.GetRspSignalIp().equals(sip) && req.GetRspSignalType() == signalType
				&& req.GetRspOperation().equalsIgnoreCase(operation);
	}

	private void removeWsMessage(String seq) {
		if (seq != null) {
			wsMessageMap.remove(seq);
		}
	}

	public JSONObject send2SignalConnector(RequestCmdOperationObject cmd) throws Exception {
		if (!validateConnection()) {
			throw new Exception("send2SignalConnector Error - Connection not available");
		}

		try {
			RequestCmd req = new RequestCmd(state.getToken(), state.getFromIp(), state.getToIp());
			req.SetOperation(cmd);
			clientStart.SendReq(req);

			if (req.waitForResult(WebSocketConfig.DEFAULT_CONNECT_TIMEOUT)) {
				if (req.GetRspOperation().equalsIgnoreCase(cmd.operationName)) {
					JSONObject param = req.GetRspParam();
					// 根据响应类型设置成功标志
					if ("RESPONSE".equals(req.GetRspType())) {
						param.put("success", "ok");
					} else if ("ERR".equals(req.GetRspType())) {
						param.put("success", "");
					}
					removeWsMessage(req.Message.Seq);
					return param;
				}
			} else {
				LogTestServer.WriteDebugLog(String.format("[WebSocket] Request timeout: %s", cmd.operationName));
			}
			removeWsMessage(req.Message.Seq);
		} catch (Exception e) {
			LogTestServer.WriteDebugLog("[WebSocket] Send to signal connector error: " + e.getMessage());
		}
		throw new Exception("send2SignalConnector Error");
	}

	public JSONObject send2SignalConnector(RequestCmdOperationObject cmd, String signal_ip, int waitMilliSec) throws Exception{
		if (!validateConnection()) {
			throw new Exception("send2SignalConnector Error - Connection not available");
		}

		try {
			RequestCmd req = new RequestCmd(state.getToken(), state.getFromIp(), state.getToIp());
			req.SetOperation(cmd, signal_ip, 1);
			clientStart.SendReq(req);

			if (req.waitForResult(waitMilliSec)) {
				if (req.GetRspOperation().equalsIgnoreCase(cmd.operationName)) {
					JSONObject param = req.GetRspParam();
					// 根据响应类型设置成功标志
					if ("RESPONSE".equals(req.GetRspType())) {
						param.put("success", "ok");
					} else if ("ERR".equals(req.GetRspType())) {
						param.put("success", "");
					}
					removeWsMessage(req.Message.Seq);
					return param;
				}
			} else {
				LogTestServer.WriteDebugLog(String.format("[WebSocket] Request timeout: %s - %s", cmd.operationName, signal_ip));
			}
			removeWsMessage(req.Message.Seq);
		} catch (Exception e) {
			LogTestServer.WriteDebugLog("[WebSocket] Send to signal connector error: " + e.getMessage());
		}
		throw new Exception("send2SignalConnector Error");
	}
	public JSONObject getCmdAnswer_Hisense(RequestCmdOperationObject cmd, String signal_ip, int signal_type,
			int waitMilliSec) throws Exception {
		if (!validateConnection()) {
			LogTestServer.WriteDebugLog("[WebSocket] Hisense command - connection not available");
			return null;
		}

		try {
			CrossStatusUnit cross = StatusSetAllDevices.getCrossUnitByIP(signal_ip);
			if (cross == null)
				return null;

			String sip = signal_ip;
			signal_type = cross.getAnnuniatorType();

			if (cross.is4GType()) {
				sip = cross.getAnnuniator4GIP();
				waitMilliSec += DEFAULT_4G_TIMEOUT_ADDITION;
			}

			if (sip.isEmpty())
				return null;

			RequestCmd request = createRequest(cmd, sip, signal_type);
			//System.out.println("[Hisense] send:"+request.toJsonString());
			clientStart.SendReq(request);

			if (request.waitForResult(waitMilliSec)) {
				if (validateResponse(request, sip, signal_type, cmd.operationName)) {
					JSONObject param = request.GetRspParam();
					String responseType = request.GetRspType();
					removeWsMessage(request.Message.Seq);
					return cmd.Parse_Hisense(param, responseType);
				}
			} else {
				LogTestServer.WriteDebugLog(String.format("[WebSocket] Request timeout: %s - %s", cmd.operationName, sip));
			}
			removeWsMessage(request.Message.Seq);
		} catch (Exception e) {
			LogTestServer.WriteDebugLog("[WebSocket] getCmdAnswer_Hisense CmdAnswer Error = " + e.getMessage());
		}
		LogTestServer.WriteDebugLog("[WebSocket] getCmdAnswer_Hisense CmdAnswer Error");
		return null;
	}

	public JSONObject send2SignalConnector(RequestCmdOperationObject cmd, String signal_ip, int signal_type,
			int waitMilliSec) throws Exception {
		if (!validateConnection()) {
			throw new Exception("send2SignalConnector Error - Connection not available");
		}

		try {
			CrossStatusUnit cross = StatusSetAllDevices.getCrossUnitByIP(signal_ip);
			if (cross == null) {
				throw new Exception("send2SignalConnector Error - Device not found");
			}

			String sip = signal_ip;
			signal_type = cross.getAnnuniatorType();

			if (cross.is4GType()) {
				sip = cross.getAnnuniator4GIP();
				waitMilliSec += DEFAULT_4G_TIMEOUT_ADDITION;
			}

			if (sip.isEmpty()) {
				throw new Exception("send2SignalConnector Error - Invalid IP");
			}

			RequestCmd req = new RequestCmd(state.getToken(), state.getFromIp(), state.getToIp());
			req.SetOperation(cmd, sip, signal_type);
			clientStart.SendReq(req);

			if (req.waitForResult(waitMilliSec)) {
				if (req.GetRspOperation().equalsIgnoreCase(cmd.operationName)) {
					JSONObject param = req.GetRspParam();
					// 根据响应类型设置成功标志
					if ("RESPONSE".equals(req.GetRspType())) {
						param.put("success", "ok");
					} else if ("ERR".equals(req.GetRspType())) {
						param.put("success", "");
					}
					removeWsMessage(req.Message.Seq);
					return param;
				}
			} else {
				LogTestServer.WriteDebugLog(String.format("[WebSocket] Request timeout: %s - %s", cmd.operationName, sip));
			}
			removeWsMessage(req.Message.Seq);
		} catch (Exception e) {
			LogTestServer.WriteDebugLog("[WebSocket] Send to signal connector error: " + e.getMessage());
		}
		throw new Exception("send2SignalConnector Error");
	}
	protected void handleSignalTypeInfo(RequestCmd req) {
        try {
            if (req.GetRspType().equals("RESPONSE")) {
                // 处理响应
                JSONObject param = req.GetRspParam();
                // TODO: 根据需要处理参数
            }
        } catch (Exception e) {
            LogTestServer.WriteDebugLog("[WebSocket] Handle signal type info error: " + e.getMessage());
        } finally {
            removeWsMessage(req.Message.Seq);
        }
    }
}