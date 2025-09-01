package com.smp.sysSet.action;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Random;

import com.alibaba.fastjson.JSONObject;
import com.opensymphony.xwork2.ModelDriven;
import com.smp.sysSet.domain.Guarddevicestable;
import com.smp.sysSet.serviceImpl.GuardDevicestableService;

public class GuardDevicestableAction implements ModelDriven<Guarddevicestable> {
	private static final long serialVersionUID = 1L;
	private GuardDevicestableService guardDeviceService = new GuardDevicestableService();
	private Guarddevicestable guardDevice = new Guarddevicestable();
	private int tempTokenTime = 120*60*1000;	// 120*60*1000
	//private int tempTokenTime = 4*60*1000;
	public JSONObject getToken4GuardDevice() throws Exception{
		return null;
	}
	public JSONObject getGuardLineCrosses4GruadDevice() throws Exception{
		return null;
	}
	
	public boolean checkTokenValid(String deviceid, String token) throws Exception{
		Guarddevicestable item = getValidGuardDeviceItemByDeviceId(deviceid);
		if(item==null) return false;
		if(token.equals(item.getToken())){
			return true;
		}
		return false;
	}

	public String[] getValidRegions(String deviceid) throws Exception {
		String[] ret = null;
		Guarddevicestable item = getGuardDeviceItemByDeviceId(deviceid);
		if(item==null) return ret;
		String allowRegions = item.getAllowregions();
		if(allowRegions==null) return ret;
		ret = allowRegions.split(",");
		return ret;
	}
	
	public JSONObject getGuardLinesToken(String deviceid, boolean tempToken) throws Exception {
		JSONObject ret = new JSONObject();
		//Guarddevicestable item = getValidGuardDeviceItemByDeviceId(deviceid);
		Guarddevicestable item = getGuardDeviceItemByDeviceId(deviceid);
		if(item==null) {
			ret.put("result", "NoDevice");
		}else {
			if(checkTokenValid(item)==false) { 
				System.out.println("checkTokenValid(item)==false");
				if(tempToken) {			
					String token = makeToken();
					System.out.println("checkTokenValid(item)==false, tempToken=true, token="+token);
					item.setToken(token);
					Date validtime = new Date();
					long timeorg = validtime.getTime();
					validtime.setTime(timeorg+tempTokenTime);
					//validtime.setTime(timeorg+2*60*1000);
					item.setTokeninvalidtime(validtime);
					String result = guardDeviceService.Update(item);
					ret.put("token", token);
					ret.put("result", result);
				}else {
					ret.put("result", "invalidToken");
				}
			}else {
				ret.put("token", item.getToken());
				ret.put("result", "ok");
			}
		}
		return ret;
	}
	
	public JSONObject getGuardLinesToken(String deviceid, boolean tempToken, String guardlist) throws Exception {
		JSONObject ret = new JSONObject();
		//Guarddevicestable item = getValidGuardDeviceItemByDeviceId(deviceid);
		Guarddevicestable item = getGuardDeviceItemByDeviceId(deviceid);
		
		System.out.println("getGuardLinesToken tempToken"+tempToken+" guardlist="+guardlist);
		if(item==null) {
			System.out.println("getGuardLinesToken=null NoDevice");
			ret.put("result", "NoDevice");
		}else {
			// 如果当前Token无效，生成临时Token
			if(checkTokenValid(item)==false) { 
				System.out.println("checkTokenValid(item)==false");
				if(tempToken) {			
					String token = makeToken();
					System.out.println("checkTokenValid(item)==false, tempToken=true, token="+token);
					item.setToken(token);
					Date validtime = new Date();
					long timeorg = validtime.getTime();
					validtime.setTime(timeorg+tempTokenTime);
					//validtime.setTime(timeorg+2*60*1000);
					item.setTokeninvalidtime(validtime);
					if(guardlist!=null)item.setGuardlines(guardlist);
					String result = guardDeviceService.Update(item);
					ret.put("token", token);
					ret.put("invalidTime", date2StringAsFmt(validtime));
					ret.put("result", result);
				}else {
					ret.put("result", "invalidToken");
				}
			}else {
				System.out.println("getGuardLinesToken=null NoDevice");
				String result = "";
				// 如果当前Token有效，强制生成临时Token，当前token必须是临时token,临时token6位，否则不能生成新token
				if(tempToken) {
					String token = item.getToken();
					Date validtime = item.getTokeninvalidtime();
					if(item.getToken().length()!=12) {
						token = makeToken();
						item.setToken(token);
						validtime = new Date();
						long timeorg = validtime.getTime();
						validtime.setTime(timeorg+tempTokenTime);
						//validtime.setTime(timeorg+2*60*1000);
						item.setTokeninvalidtime(validtime);
						if(guardlist!=null)item.setGuardlines(guardlist);
						result = guardDeviceService.Update(item);
					}
					ret.put("token", token);
					ret.put("invalidTime", date2StringAsFmt(validtime));
					//ret.put("result", "ok");
				}else ret.put("token", item.getToken());
				ret.put("result", result);
			}
		}
		System.out.println(ret.toJSONString());
		return ret;
	}
	
	public JSONObject getGuardLinesToken_org(String deviceid, boolean tempToken, String guardlist) throws Exception {
		JSONObject ret = new JSONObject();
		//Guarddevicestable item = getValidGuardDeviceItemByDeviceId(deviceid);
		Guarddevicestable item = getGuardDeviceItemByDeviceId(deviceid);
		if(item==null) {
			ret.put("result", "NoDevice");
		}else {
			if(checkTokenValid(item)==false) { 
				System.out.println("checkTokenValid(item)==false");
				if(tempToken) {			
					String token = makeToken();
					System.out.println("checkTokenValid(item)==false, tempToken=true, token="+token);
					item.setToken(token);
					Date validtime = new Date();
					long timeorg = validtime.getTime();
					validtime.setTime(timeorg+tempTokenTime);
					item.setTokeninvalidtime(validtime);
					if(guardlist!=null)item.setGuardlines(guardlist);
					String result = guardDeviceService.Update(item);
					ret.put("token", token);
					ret.put("result", result);
				}else {
					ret.put("result", "invalidToken");
				}
			}else {
				ret.put("token", item.getToken());
				ret.put("result", "ok");
			}
		}
		return ret;
	}
	
	public JSONObject getGuardLinesCrosses(String deviceid, String token) {
		// 
		JSONObject ret = new JSONObject();
		Guarddevicestable item = getCommonValidGuardDeviceItemByDeviceId(deviceid);
		System.out.println("getGuardLinesCrosses Token[Rec]="+token+" Token[Db]="+item.getToken());
		if(item==null) {
			System.out.println("getGuardLinesCrosses NoValidItem");
			ret.put("result", "NoValidItem");
		}else {
			if(token.equals(item.getToken())) {
				ret.put("result", "ok");
				String[] lines = item.getGuardlines().split(",");
				for(int i=0;i<lines.length;i++) {
					int seqid = Integer.parseInt(lines[i]);
					JSONObject linecross = getCrossesBySeqId(seqid);
					ret.put(lines[i], linecross);
				}
				System.out.println("Guardlines:"+ret.toJSONString());
			}else {
				System.out.println("Token[Rec]="+token+" Token[Db]="+item.getToken());
				ret.put("result", "TokenMatchedError");
			}
		}
		return ret;
	}
	
	public JSONObject getGuardLinesCrosses(String lineid) {
		int seqid = Integer.parseInt(lineid);
		JSONObject linecross = getCrossesBySeqId(seqid);
		return linecross;
	}
	
	public Guarddevicestable getGuardDeviceItemByDeviceId(String deviceid) {
		try {
			Guarddevicestable item = guardDeviceService.findByDeviceId(deviceid);
			if(item==null) {
				System.out.println("Deviceid="+deviceid+" item is null");
			}
			return item;
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
	public Guarddevicestable getCommonValidGuardDeviceItemByDeviceId(String deviceid) {
		try {
			Guarddevicestable item = guardDeviceService.findByDeviceId(deviceid);
			if(item==null) return null;
			if(checkTokenValid(item)==false) return null;
			return item;
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	public Guarddevicestable getValidGuardDeviceItemByDeviceId(String deviceid) {
		try {
			Guarddevicestable item = guardDeviceService.findByDeviceId(deviceid);
			if(item==null) return null;
			if(checkTokenValid4Guard(item)==false) return null;
			return item;
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	protected JSONObject getCrossesBySeqId(int seqid) {
		AlphaGuardLineCrossesAction guardline = new AlphaGuardLineCrossesAction();
		JSONObject obj = guardline.findByGuardLineSeqId(seqid);
//		JSONObject ret = new JSONObject();
//		String seqidstr = new String();
//		seqidstr.valueOf(seqid);
//		ret.put(seqidstr, obj);
		return obj;
	}
	protected boolean checkTokenValid4Guard(Guarddevicestable item) {
		if(checkTokenValid(item)==false) return false;
		if(item.getDevicetype()==10) return true;	// 设备类型100可以使用临时token管控
		if(item.getToken().length()!=12) return false;	// 不是指挥中心设定token不能用于管控
		return true;
	}
	protected boolean checkTokenValid(Guarddevicestable item) {
		if(item.getToken()==null) { return false;}
		if(item.getToken().length()==0) { return false;}
		if(item.getTokeninvalidtime()==null) { return false;}
		if(item.getTokeninvalidtime().before(new Date())==false) return true;
		System.out.println("all items is wrong");
		return false;
	}

	protected String makeToken() {
		Random random = new Random();
		long seedtime = new Date().getTime();
		random.setSeed(seedtime);
		String token = new String();
		//long val = random.nextLong()%1000000;
		int val = random.nextInt(900000)+100000;	// 生成6位数随机数，说明是临时token
		System.out.println("random.nextInt()="+val);
		token = String.valueOf(val);
		return token;
	}
	
	protected String date2StringAsFmt(Date dateinfo) {
		LocalDateTime localDate = dateinfo.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
		return localDate.format(formatter);
	}

	@Override
	public Guarddevicestable getModel() {
		// TODO Auto-generated method stub
		return this.guardDevice;
	}

}
