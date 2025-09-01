package com.smp2.annuniatorService.toolsZX._4U;

import java.util.Iterator;
import java.util.Vector;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

import communicate.sbCommand.sbCmdBRTEntry;
import communicate.sbCommand.sbCommandBase.sbOperationObject;
import communicate.sbCommand.sbStandardAnswer;

public class CMD_4U_F0_SetBRT extends RequestCmdOperationObject {
	public CMD_4U_F0_SetBRT(sbCmdBRTEntry entry) {
		super("SetBrtConfig");
		BuildCommandJson(entry);
	}

	public Vector<BRTConfigItem> BrtConfig = new Vector<BRTConfigItem>();

	public void BuildCommandJson(sbCmdBRTEntry _Entry) {
		try {
			for (int i = 0; i < 9; i++)//9
			{
				if (_Entry.params1[i].getPriority() < 1) {
					BRTConfigItem item = new BRTConfigItem(); System.out.println("CMD_4U_F0_SetBRT BuildCommandJson = "+ i);
					item.Authority = 1;//_Entry.params1[i].getAnthority();
					item.CheckRadius = _Entry.params2[i].getCheckRadius();
					String name_info = _Entry.params1[i].getName();
					if (name_info.length() == 12) {
						item.Name = name_info.substring(0, 8);
						if(" ".equals(name_info.substring(8, 9))) {
							item.Direction = DirectionConvert(0);
							item.Distance = 0;
						}else {
							try {
								item.Direction = DirectionConvert(Integer.parseInt(name_info.substring(8, 9)));
								item.Distance = Integer.parseInt(name_info.substring(9));
							}catch(Exception e) {
								item.Direction = DirectionConvert(0);
								item.Distance = 0;
							}
						}
					}

					item.DirectionFrom="East";
					item.DirectionTo="West";
					item.Latitude = "N10.10.10";
					item.Longitude = "E10.10.10";
					item.MaxGLedTime = 0;
					item.MinGLedTime = 0;
					item.Priority = 1;
					item.Speed = 0;
					item.Step = 0;
					item.Switch = 0;
					BrtConfig.add(item);
					continue;
				}
				BRTConfigItem item = new BRTConfigItem(); System.out.println("CMD_4U_F0_SetBRT BuildCommandJson = "+ i);
				item.Authority = _Entry.params1[i].getAnthority();
				item.CheckRadius = _Entry.params2[i].getCheckRadius();
				String name_info = _Entry.params1[i].getName();
				if (name_info.length() == 12) {
					item.Name = name_info.substring(0, 8);
					if(" ".equals(name_info.substring(8, 9))) {
						item.Direction = DirectionConvert(0);
						item.Distance = 0;
					}else {
						try {
							item.Direction = DirectionConvert(Integer.parseInt(name_info.substring(8, 9)));
							item.Distance = Integer.parseInt(name_info.substring(9));
						}catch(Exception e) {
							item.Direction = DirectionConvert(0);
							item.Distance = 0;
						}
					}
				}

				item.DirectionFrom = DirectionConvert(_Entry.params1[i].getDirectionFrom());
				item.DirectionTo = DirectionConvert(_Entry.params1[i].getDirectionTo());
				item.Latitude = String.format("%s%d.%d.%d", _Entry.params2[i].getposYdir() == 4 ? "N" : "S",
						_Entry.params2[i].getposYv1(), _Entry.params2[i].getposYv2(), _Entry.params2[i].getposYv3());
				item.Longitude = String.format("%s%d.%d.%d", _Entry.params2[i].getposXdir() == 1 ? "E" : "W",
						_Entry.params2[i].getposXv1(), _Entry.params2[i].getposXv2(), _Entry.params2[i].getposXv3());
				item.MaxGLedTime = _Entry.params2[i].getMaxGreen();
				item.MinGLedTime = _Entry.params2[i].getMinGreen();
				item.Priority = _Entry.params1[i].getPriority();
				item.Speed = _Entry.params2[i].getSpeed();
				item.Step = _Entry.params2[i].getStep();
				item.Switch = _Entry.params1[i].getSwitching() ? 1 : 0;
				BrtConfig.add(item);
			}
		} catch (Exception e) {
			System.out.println(e.toString());
		}
	}

	public sbStandardAnswer Parse_4U(JSONObject param) throws Exception {
		sbStandardAnswer ret = new sbStandardAnswer(sbOperationObject.Known, null);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData_4U(param.getJSONArray("Bytes"));
			ret = new sbStandardAnswer(sbOperationObject.SetBRT, tmp);

			return ret;
		}

		return ret;
	}

	public String DirectionConvert(int d) {
		switch (d) {
		case 1:
			return "East";
		case 2:
			return "West";
		case 3:
			return "South";
		case 4:
			return "North";
		}

		return "";
	}

	public class BRTConfigItem {
		public int Priority;// 优先级：取值1~9，1最大
		public String Name;// 最大长度6个字节 utf-8编码
		public String Direction;// "East" "West" "South" "North"
		public int Distance;// 0-999
		public String DirectionFrom;// "East" "West" "South" "North"
		public String DirectionTo;// "East" "West" "South" "North"
		public int Authority;// 取值1~3。1
								// 行驶方向单向左直右绿灯，其他方向红灯，绿灯时间为步长时间，黄2秒，切换到执行前相位。2.行驶方向双向左直右绿灯，其他方向红灯，绿灯时间为步长时间，黄2秒，切换到执行前相位。3自动检测。
		public int Switch;// 取值0，1。 0表示关，1表示开
		public int CheckRadius;// 检测半径：无符号短整数，单位米
		public int Step;// 步长：无符号短整数，单位秒
		public int MinGLedTime;// 最小绿灯时间：无符号短整数，单位秒
		public int MaxGLedTime;// 最大绿灯时间：无符号短整数，单位秒
		public int Speed;// 车速：无符号短整数，单位km/h
		public String Longitude;// 路口坐标经度 "E112.51.21"
		public String Latitude;// 路口坐标纬度 "N39.54.27"
	}
	
	public CMD_4U_F0_SetBRT() {
		super("SetBrtConfig");
	}
	public JSONObject Parse_4U1(JSONObject params) throws Exception{
		sbStandardAnswer ret = Parse_4U(params);
		JSONObject retobj=new JSONObject();
		if(ret==null) return retobj;
		if(ret.getSucceed()) {
			retobj.put("success", "ok");
		}else {
			retobj.put("success", "");
		}
		return retobj;
	}
	protected void jsonobj2params(JSONObject param) {
		sbCmdBRTEntry brtEntry = new sbCmdBRTEntry();
		brtEntry.init();
		int i=0;
		System.out.println(param);
		JSONArray array = param.getJSONArray("rows"); 
	    for(Iterator<Object> iter = array.iterator(); iter.hasNext();){ 
		   JSONObject jsonObject = (JSONObject)iter.next(); 
		   brtEntry.params1[i].setPriority(jsonObject.getIntValue("priority"));
		   brtEntry.params1[i].setName(jsonObject.getString("name"));
		   brtEntry.params1[i].setDirectionFrom(jsonObject.getIntValue("dirFrom"));
		   brtEntry.params1[i].setDirectionTo(jsonObject.getIntValue("dirTo"));
		   brtEntry.params1[i].setAnthority(jsonObject.getIntValue("anthority"));
		   brtEntry.params1[i].setSwitching(jsonObject.getIntValue("switching")==1?true:false);
		   
		   brtEntry.params2[i].setCheckRadius(jsonObject.getIntValue("radius"));
		   brtEntry.params2[i].setStep(jsonObject.getIntValue("step"));
		   brtEntry.params2[i].setMaxGreen(jsonObject.getIntValue("maxgreen"));
		   brtEntry.params2[i].setMinGreen(jsonObject.getIntValue("mingreen"));
		   brtEntry.params2[i].setSpeed(jsonObject.getIntValue("speed"));
		   brtEntry.params2[i].setPosXdir(jsonObject.getIntValue("posXdir"));
		   brtEntry.params2[i].setPosXv1(jsonObject.getIntValue("posXv1"));
		   brtEntry.params2[i].setPosXv2(jsonObject.getIntValue("posXv2"));
		   brtEntry.params2[i].setPosXv3(jsonObject.getIntValue("posXv3"));
		   
		   brtEntry.params2[i].setPosYdir(jsonObject.getIntValue("posYdir"));
		   brtEntry.params2[i].setPosYv1(jsonObject.getIntValue("posYv1"));
		   brtEntry.params2[i].setPosYv2(jsonObject.getIntValue("posYv2"));
		   brtEntry.params2[i].setPosYv3(jsonObject.getIntValue("posYv3"));
		   i++;
	    }	
		BuildCommandJson(brtEntry);
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		jsonobj2params(param);
		JSONObject rtnmap = wsClient.getCmdAnswer_4U1(this, signalIP, 0, CMD4U_SingletonSetting.getTimeoutMs());
		//JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
}
