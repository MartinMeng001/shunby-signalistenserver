package com.smp2.annuniatorService.toolsZX._5U;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;

import org.apache.commons.lang3.StringUtils;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

import communicate.ownCommand.ownCmdSignalBaseInformation;
import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownSignalBaseInformationEntry;
import communicate.ownCommand.ownCmdSignalBaseInformation.ownSignalBaseInformationCommand;

public class CMD_5U_001_SignalBaseInformation_get extends RequestCmdOperationObject {
	public CMD_5U_001_SignalBaseInformation_get(ownSignalBaseInformationCommand[] Command) {
		super("GetSignalBaseInformation", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.SignalBaseInformation.getIndex());
		for (int i = 0; i < Command.length; i++) {
			SignalParameters.add(Command[i].getIndex());
		}
	}
	public CMD_5U_001_SignalBaseInformation_get() {
		super("GetSignalBaseInformation", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.SignalBaseInformation.getIndex());
		entry2params();
	}
	public Vector<Integer> SignalParameters = new Vector<Integer>();

	protected void entry2params() {
		ownSignalBaseInformationCommand[] Command = new ownCmdSignalBaseInformation.ownSignalBaseInformationCommand[] { 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.maxPhase, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.maxPrePassPhase, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.maxTimingSchemeCount, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.maxInductionSchemeCount, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.maxCoordinationSchemeCount, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.maxAreaCoordinationSchemeCount, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.maxDailyPlanCount, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.maxNumberOfWeekSchedule, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.maxNumberOfHolidaySchedule, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.maxDetectorCount, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.softVersion, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredPerPassPhaseCount, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredTimingSchemeCount, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredInductionSchemeCount, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredCoordinationSchemeCount, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredAreaCoordinationSchemeCount, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredDailyPlanCount, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredNumberOfWeekSchedule, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredNumberOfHolidaySchedule, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredDetectorCount, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.faultCount, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.signalDeviceNumber, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.signalInternalVersion, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredMaxSecretPhaseCount, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredMaxTrafficSignsDailyPlanNumber, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredMaxTrafficSignsNumber, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredCoordinationInductionSchemeCount, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.currentControlPriority, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredSpecialHoursCount, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.maxAdaptiveSchemeCount, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredAdaptiveSchemeCount, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.maxMobileNumberCount, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredMobileNumberCount, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.currentLightGroupBrightness, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredTrainSchemeCount, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredInducedInfoCount, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredTGScreenCount,
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredTGTemplatgeCount,
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredTGRulesCount,
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.operationRecordCount, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredBusPhaseCount };
		for (int i = 0; i < Command.length; i++) {
			SignalParameters.add(Command[i].getIndex());
		}
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		ownSignalBaseInformationEntry rtn = (ownSignalBaseInformationEntry)wsClient.getCmdAnswer_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		if(rtn==null) return null;
		JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
	public JSONObject entry2JsonObj(ownSignalBaseInformationEntry rtn) throws Exception {
		//ArrayList<Object> al = new ArrayList<Object>();
		if(rtn==null) return null;
		Map<String, Object> m = new HashMap<String, Object>();
		if (rtn.getSucceed()) {
			m.put("maxPhase", rtn.maxPhase);
			m.put("maxPrePassPhase", rtn.maxPrePassPhase);
			m.put("maxTimingSchemeCount", rtn.maxTimingSchemeCount);
			m.put("maxInductionSchemeCount", rtn.maxInductionSchemeCount);
			m.put("maxCoordinationSchemeCount", rtn.maxCoordinationSchemeCount);
			m.put("maxAreaCoordinationSchemeCount", rtn.maxAreaCoordinationSchemeCount);
			m.put("maxDailyPlanCount", rtn.maxDailyPlanCount);
			m.put("maxNumberOfWeekSchedule", rtn.maxNumberOfWeekSchedule);
			m.put("maxNumberOfHolidaySchedule", rtn.maxNumberOfHolidaySchedule);
			m.put("maxDetectorCount", rtn.maxDetectorCount);

			m.put("softVersion", rtn.softVersion==null?"":rtn.softVersion);
			m.put("configuredPerPassPhaseCount", rtn.configuredPerPassPhaseCount);
			m.put("configuredTimingSchemeCount", rtn.configuredTimingSchemeCount);
			m.put("configuredInductionSchemeCount", rtn.configuredInductionSchemeCount);
			m.put("configuredCoordinationSchemeCount", rtn.configuredCoordinationSchemeCount);
			m.put("configuredAreaCoordinationSchemeCount", rtn.configuredAreaCoordinationSchemeCount);
			m.put("configuredDailyPlanCount", rtn.configuredDailyPlanCount);
			m.put("configuredNumberOfWeekSchedule", rtn.configuredNumberOfWeekSchedule);
			m.put("configuredNumberOfHolidaySchedule", rtn.configuredNumberOfHolidaySchedule);
			m.put("configuredDetectorCount", rtn.configuredDetectorCount);

			m.put("faultCount", rtn.faultCount);
			m.put("signalDeviceNumber", rtn.signalDeviceNumber==null?"":rtn.signalDeviceNumber);
			//m.put("signalMACAddress", "");// rtn.signalMACAddress
			m.put("configuredMaxSecretPhaseCount", rtn.configuredMaxSecretPhaseCount);
			m.put("configuredMaxTrafficSignsDailyPlanNumber", rtn.configuredMaxTrafficSignsDailyPlanNumber);
			m.put("configuredMaxTrafficSignsNumber", rtn.configuredMaxTrafficSignsNumber);
			//m.put("trainSignalPriorityNumber", "");
			m.put("currentControlPriority", rtn.currentControlPriority);

			m.put("signalInternalVersion", rtn.signalInternalVersion==null?"":rtn.signalInternalVersion);
			m.put("configuredCoordinationInductionSchemeCount", rtn.configuredCoordinationInductionSchemeCount);
			m.put("configuredSpecialHoursCount", rtn.configuredSpecialHoursCount);
			m.put("maxAdaptiveSchemeCount", rtn.maxAdaptiveSchemeCount);
			m.put("configuredAdaptiveSchemeCount", rtn.configuredAdaptiveSchemeCount);
			m.put("maxMobileNumberCount", rtn.maxMobileNumberCount);
			m.put("configuredMobileNumberCount", rtn.configuredMobileNumberCount);
			m.put("currentLightGroupBrightness", rtn.currentLightGroupBrightness);
			m.put("configuredTrainSchemeCount", rtn.configuredTrainSchemeCount);
			m.put("configuredInducedInfoCount", rtn.configuredInducedInfoCount);
			m.put("configuredTGScreenCount", rtn.configuredTGScreenCount);
			m.put("configuredTGRulesCount", rtn.configuredTGRulesCount);
			m.put("configuredTGTemplatgeCount", rtn.configuredTGTemplatgeCount);
			m.put("configuredBusPhaseCount", rtn.configuredBusPhaseCount);
			m.put("operatorCount", rtn.operationRecordCount);
			m.put("success", "ok");
			//al.add(m);
		}
		return JSONObject.parseObject(JSON.toJSONString(m));//
	}

	public ownSignalBaseInformationEntry Parse_get(JSONObject param) throws Exception {
		byte[] deviceResultBuffer = new byte[] { 4, OperationObject, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		ownSignalBaseInformationEntry ret = new ownSignalBaseInformationEntry(deviceResultBuffer);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData(param.getJSONArray("Bytes"));
			ret = new ownSignalBaseInformationEntry(tmp);
			if (ret.getSucceed()) {
				int i = 3;
				while (i < tmp.length) {
					ownSignalBaseInformationCommand cmd = ownSignalBaseInformationCommand.IndexOf(tmp[i]);
					i++;
					if (i < tmp.length) {
						if (cmd == ownSignalBaseInformationCommand.maxPhase) {
							ret.maxPhase = (tmp[i] & 0xFF);
							i++;
						} else if (cmd == ownSignalBaseInformationCommand.maxPrePassPhase) {
							ret.maxPrePassPhase = (tmp[i] & 0xFF);
							i++;
						} else if (cmd == ownSignalBaseInformationCommand.maxTimingSchemeCount) {
							ret.maxTimingSchemeCount = (tmp[i] & 0xFF);
							i++;
						} else if (cmd == ownSignalBaseInformationCommand.maxInductionSchemeCount) {
							ret.maxInductionSchemeCount = (tmp[i] & 0xFF);
							i++;
						} else if (cmd == ownSignalBaseInformationCommand.maxCoordinationSchemeCount) {
							ret.maxCoordinationSchemeCount = (tmp[i] & 0xFF);
							i++;
						} else if (cmd == ownSignalBaseInformationCommand.maxAreaCoordinationSchemeCount) {
							ret.maxAreaCoordinationSchemeCount = (tmp[i] & 0xFF);
							i++;
						} else if (cmd == ownSignalBaseInformationCommand.maxDailyPlanCount) {
							ret.maxDailyPlanCount = (tmp[i] & 0xFF);
							i++;
						} else if (cmd == ownSignalBaseInformationCommand.maxNumberOfWeekSchedule) {
							ret.maxNumberOfWeekSchedule = (tmp[i] & 0xFF);
							i++;
						} else if (cmd == ownSignalBaseInformationCommand.maxNumberOfHolidaySchedule) {
							ret.maxNumberOfHolidaySchedule = (tmp[i] & 0xFF);
							i++;
						} else if (cmd == ownSignalBaseInformationCommand.maxDetectorCount) {
							ret.maxDetectorCount = (tmp[i] & 0xFF);
							i++;
						} else if (cmd == ownSignalBaseInformationCommand.softVersion) {
							String[] softVersionPart = new String[4];
							for (int index = 0; index < 4; i++) {
								softVersionPart[index] = Integer.valueOf(tmp[i] & 0xFF).toString();

								index++;
							}

							ret.softVersion = StringUtils.join(softVersionPart, ".");
						} else if (cmd == ownSignalBaseInformationCommand.configuredPerPassPhaseCount) {
							ret.configuredPerPassPhaseCount = (tmp[i] & 0xFF);
							i++;
						} else if (cmd == ownSignalBaseInformationCommand.configuredTimingSchemeCount) {
							ret.configuredTimingSchemeCount = (tmp[i] & 0xFF);
							i++;
						} else if (cmd == ownSignalBaseInformationCommand.configuredInductionSchemeCount) {
							ret.configuredInductionSchemeCount = (tmp[i] & 0xFF);
							i++;
						} else if (cmd == ownSignalBaseInformationCommand.configuredCoordinationSchemeCount) {
							ret.configuredCoordinationSchemeCount = (tmp[i] & 0xFF);
							i++;
						} else if (cmd == ownSignalBaseInformationCommand.configuredAreaCoordinationSchemeCount) {
							ret.configuredAreaCoordinationSchemeCount = (tmp[i] & 0xFF);
							i++;
						} else if (cmd == ownSignalBaseInformationCommand.configuredDailyPlanCount) {
							ret.configuredDailyPlanCount = (tmp[i] & 0xFF);
							i++;
						} else if (cmd == ownSignalBaseInformationCommand.configuredNumberOfWeekSchedule) {
							ret.configuredNumberOfWeekSchedule = (tmp[i] & 0xFF);
							i++;
						} else if (cmd == ownSignalBaseInformationCommand.configuredNumberOfHolidaySchedule) {
							ret.configuredNumberOfHolidaySchedule = (tmp[i] & 0xFF);
							i++;
						} else if (cmd == ownSignalBaseInformationCommand.configuredDetectorCount) {
							ret.configuredDetectorCount = (tmp[i] & 0xFF);
							i++;
						} else if (cmd == ownSignalBaseInformationCommand.faultCount) {
							ret.faultCount = ((tmp[(i + 1)] & 0xFF) * 256 + (tmp[i] & 0xFF));
							i += 2;
						} else if (cmd == ownSignalBaseInformationCommand.signalDeviceNumber) {
							String[] signalDeviceNumberPart = new String[8];
							for (int index = 0; index < 8; i++) {
								signalDeviceNumberPart[index] = Integer.valueOf(tmp[i] & 0xFF).toString();

								index++;
							}

							ret.signalDeviceNumber = StringUtils.join(signalDeviceNumberPart, ".");
						} else if (cmd == ownSignalBaseInformationCommand.signalInternalVersion) {
							ret.signalInternalVersion = (Integer.valueOf(tmp[i] & 0xFF).toString() + ".");
							ret.signalInternalVersion = (ret.signalInternalVersion
									+ Integer.valueOf(tmp[(i + 1)] & 0xFF).toString() + ".");
							ret.signalInternalVersion = (ret.signalInternalVersion
									+ Integer.valueOf(tmp[(i + 2)] & 0xFF).toString() + ".");
							ret.signalInternalVersion = (ret.signalInternalVersion
									+ Integer.valueOf(tmp[(i + 3)] & 0xFF).toString() + ".");
							ret.signalInternalVersion = (ret.signalInternalVersion
									+ Integer.valueOf(tmp[(i + 4)] & 0xFF).toString() + ".");
							ret.signalInternalVersion += Integer.valueOf(tmp[(i + 5)] & 0xFF).toString();
							i += 6;
						} else if (cmd == ownSignalBaseInformationCommand.configuredMaxSecretPhaseCount) {
							ret.configuredMaxSecretPhaseCount = (tmp[i] & 0xFF);
							i++;
						} else if (cmd == ownSignalBaseInformationCommand.configuredMaxTrafficSignsDailyPlanNumber) {
							ret.configuredMaxTrafficSignsDailyPlanNumber = (tmp[i] & 0xFF);
							i++;
						} else if (cmd == ownSignalBaseInformationCommand.configuredMaxTrafficSignsNumber) {
							ret.configuredMaxTrafficSignsNumber = (tmp[i] & 0xFF);
							i++;
						} else if (cmd == ownSignalBaseInformationCommand.configuredCoordinationInductionSchemeCount) {
							ret.configuredCoordinationInductionSchemeCount = (tmp[i] & 0xFF);
							i++;
						} else if (cmd == ownSignalBaseInformationCommand.currentControlPriority) {
							ret.currentControlPriority = byteArrayToInt(
									new byte[] { (byte) (tmp[i] & 0xFF), (byte) (tmp[(i + 1)] & 0xFF) });
							i += 2;
						} else if (cmd == ownSignalBaseInformationCommand.configuredSpecialHoursCount) {
							ret.configuredSpecialHoursCount = (tmp[i] & 0xFF);
							i++;
						} else if (cmd == ownSignalBaseInformationCommand.maxAdaptiveSchemeCount) {
							ret.maxAdaptiveSchemeCount = (tmp[i] & 0xFF);
							i++;
						} else if (cmd == ownSignalBaseInformationCommand.configuredAdaptiveSchemeCount) {
							ret.configuredAdaptiveSchemeCount = (tmp[i] & 0xFF);
							i++;
						} else if (cmd == ownSignalBaseInformationCommand.maxMobileNumberCount) {
							ret.maxMobileNumberCount = (tmp[i] & 0xFF);
							i++;
						} else if (cmd == ownSignalBaseInformationCommand.configuredMobileNumberCount) {
							ret.configuredMobileNumberCount = (tmp[i] & 0xFF);
							i++;
						} else if (cmd == ownSignalBaseInformationCommand.currentLightGroupBrightness) {
							ret.currentLightGroupBrightness = (tmp[i] & 0xFF);
							i++;
						} else if (cmd == ownSignalBaseInformationCommand.configuredTrainSchemeCount) {
							ret.configuredTrainSchemeCount = (tmp[i] & 0xFF);
							i++;
						} else if (cmd == ownSignalBaseInformationCommand.configuredInducedInfoCount) {
							ret.configuredInducedInfoCount = (tmp[i] & 0xFF);
							i++;
						} else if (cmd == ownSignalBaseInformationCommand.operationRecordCount) {
							ret.operationRecordCount = byteArrayToInt(
									new byte[] { (byte) (tmp[i] & 0xFF), (byte) (tmp[(i + 1)] & 0xFF) });
							i += 2;
						} else if (cmd == ownSignalBaseInformationCommand.configuredBusPhaseCount) {
							ret.configuredBusPhaseCount = (tmp[i] & 0xFF);
							i++;
						} else if (cmd == ownSignalBaseInformationCommand.configuredTGTemplatgeCount) {
							ret.configuredTGTemplatgeCount = ((int) tmp[i] & 0xFF);
							i++;
						} else if (cmd == ownSignalBaseInformationCommand.configuredTGRulesCount) {
							ret.configuredTGRulesCount = ((int) tmp[i] & 0xFF);
							i++;
						} else if (cmd == ownSignalBaseInformationCommand.configuredTGScreenCount) {
							ret.configuredTGScreenCount = ((int) tmp[i] & 0xFF);
							i++;
						}
					}
				}
			}

			return ret;
		}
		return ret;
	}
	
	public String test(String signalIP, WebSocketClientStart wsClient) {
		JSONObject retobj = new JSONObject();
		JSONObject objinput = new JSONObject();
		try {
			JSONObject objoutput = setData(objinput, signalIP, wsClient);
			retobj.put("INPUT", objinput);
			retobj.put("OUTPUT", objoutput);
		} catch(Exception e) {
			System.out.println(e.toString());
		}
		return retobj.toString();
	}
}
