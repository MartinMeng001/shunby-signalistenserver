package com.smp2.annuniatorService.toolsZX.common.video4g;

import com.alibaba.fastjson.JSONObject;

public class Video4GItem {
	private String ip;
	private int signalType;
	private String crossName;
	private int online;
	private String version;
	private int bAddManual;
	private double longtitude;

	public String getIp() {
		return ip;
	}

	public void setIp(String ip) {
		this.ip = ip;
	}

	public int getSignalType() {
		return signalType;
	}

	public void setSignalType(int signalType) {
		this.signalType = signalType;
	}

	public String getCrossName() {
		return crossName;
	}

	public void setCrossName(String crossName) {
		this.crossName = crossName;
	}

	public int getOnline() {
		return online;
	}

	public void setOnline(int online) {
		this.online = online;
	}

	public String getVersion() {
		return version;
	}

	public void setVersion(String version) {
		this.version = version;
	}

	public int getbAddManual() {
		return bAddManual;
	}

	public void setbAddManual(int bAddManual) {
		this.bAddManual = bAddManual;
	}

	public double getLongtitude() {
		return longtitude;
	}

	public void setLongtitude(double longtitude) {
		this.longtitude = longtitude;
	}

	public double getLatitude() {
		return latitude;
	}

	public void setLatitude(double latitude) {
		this.latitude = latitude;
	}

	private double latitude;

	@Override
	public String toString() {
		return "Cross{" + "ip='" + ip + '\'' + ", crossName=" + crossName + ", online=" + online + ", bAddManual="
				+ bAddManual + '}';
	}
	/**
	 * 将对象转换为fastjson的JSONObject对象
	 * @return JSONObject 包含所有字段的JSON对象
	 */
	public JSONObject toJSONObject() {
		JSONObject jsonObject = new JSONObject();
		jsonObject.put("ip", ip);
		jsonObject.put("signalType", signalType);
		jsonObject.put("crossName", crossName);
		jsonObject.put("online", online);
		jsonObject.put("version", version);
		jsonObject.put("bAddManual", bAddManual);
		jsonObject.put("longtitude", longtitude);
		jsonObject.put("latitude", latitude);
		return jsonObject;
	}
}
