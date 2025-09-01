package com.smp.common.dataobj;

import EM.CoordinateConverter;

public class SignalData {
    // 信号机相关字段
    private String ip;
    private String signalCode;
    private String mac;
    private Integer port;
    private String serverip;
    private Integer serverport;
    private String ntcip;
    private Double hightemperature;
    private Double lowtemperature;
    private Integer detectcycle;
    private String isown;
    private String ip2;
    private String mac2;
    
    // 路口相关字段
    private String crossName;
    private String crossCode;
    private String shape;
    private Double longitude;
    private Double latitude;
    private Integer length;
    private Integer nsaturation;
    private Integer esaturation;
    private Integer ssaturation;
    private Integer wsaturation;
    private boolean isActive=true;

	// 坐标系标识，用于判断是否需要转换
    private boolean isAMapCoordinate = false; // 是否为高德坐标
    
    // 构造函数
    public SignalData() {
    	this.length = 30;
    }
    
    public SignalData(String ip) {
        this.ip = ip;
    }
    
    /**
     * 设置高德坐标（GCJ-02坐标系）
     * @param longitude 高德经度
     * @param latitude 高德纬度
     */
    public void setAMapCoordinate(double longitude, double latitude) {
        this.longitude = longitude;
        this.latitude = latitude;
        this.isAMapCoordinate = true;
    }
    
    /**
     * 设置百度坐标（BD-09坐标系）
     * @param longitude 百度经度
     * @param latitude 百度纬度
     */
    public void setBaiduCoordinate(double longitude, double latitude) {
        this.longitude = longitude;
        this.latitude = latitude;
        this.isAMapCoordinate = false;
    }
    
    /**
     * 获取百度坐标系的经纬度
     * 如果当前是高德坐标，会自动转换为百度坐标
     * @return 百度坐标点
     */
    public CoordinateConverter.Point getBaiduCoordinate() {
        if (longitude == null || latitude == null) {
            return null;
        }
        
        if (isAMapCoordinate) {
            // 高德坐标转百度坐标
            return CoordinateConverter.gcj02ToBd09(longitude, latitude);
        } else {
            // 已经是百度坐标
            return new CoordinateConverter.Point(longitude, latitude);
        }
    }
    
    /**
     * 获取高德坐标系的经纬度
     * 如果当前是百度坐标，会自动转换为高德坐标
     * @return 高德坐标点
     */
    public CoordinateConverter.Point getAMapCoordinate() {
        if (longitude == null || latitude == null) {
            return null;
        }
        
        if (isAMapCoordinate) {
            // 已经是高德坐标
            return new CoordinateConverter.Point(longitude, latitude);
        } else {
            // 百度坐标转高德坐标
            return CoordinateConverter.bd09ToGcj02(longitude, latitude);
        }
    }
    
    // Getter和Setter方法
    public String getIp() { return ip; }
    public void setIp(String ip) { this.ip = ip; }
   
    public boolean isActive() {
		return isActive;
	}

	public void setActive(boolean isActive) {
		this.isActive = isActive;
	}
	
    public String getSignalCode() { return signalCode; }
    public void setSignalCode(String signalCode) { this.signalCode = signalCode; }
    
    public String getMac() { return mac; }
    public void setMac(String mac) { this.mac = mac; }
    
    public Integer getPort() { return port; }
    public void setPort(Integer port) { this.port = port; }
    
    public String getServerip() { return serverip; }
    public void setServerip(String serverip) { this.serverip = serverip; }
    
    public Integer getServerport() { return serverport; }
    public void setServerport(Integer serverport) { this.serverport = serverport; }
    
    public String getNtcip() { return ntcip; }
    public void setNtcip(int sigtype) {
    	switch(sigtype) {
    	case 1:	// 5U
    	case 3:
    		this.ntcip = "0";
    		break;
    	case 0:	// 3U4U
    	case 2:
    		this.ntcip = "3";
    		break;
    	case 4:	// Jari
    	case 5:
    		this.ntcip = "6";
    		break;
    	case 6:	// HK
    		this.ntcip = "7";
    		break;
    	case 8:	// Hisense
    	case 9:
    		this.ntcip = "8";
    		break;
    	case 10:	// HK-v2020
    	case 11:
    		this.ntcip = "9";
    		break;
    	case 12:	// DaHua
    	case 13:
    		this.ntcip = "A";
    		break;
    	case 102:	// HLYY
    		this.ntcip = "F";
    		break;
    	case 100:	// GB2017
    	case 101:
    		this.ntcip = "G";
    		break;
    	default:
    		this.ntcip = "0";
    		break;
    	}
    }
    
    public Double getHightemperature() { return hightemperature; }
    public void setHightemperature(Double hightemperature) { this.hightemperature = hightemperature; }
    
    public Double getLowtemperature() { return lowtemperature; }
    public void setLowtemperature(Double lowtemperature) { this.lowtemperature = lowtemperature; }
    
    public Integer getDetectcycle() { return detectcycle; }
    public void setDetectcycle(Integer detectcycle) { this.detectcycle = detectcycle; }
    
    public String getIsown() { return isown; }
    public void setIsown(String isown) { this.isown = isown; }
    
    public String getIp2() { return ip2; }
    public void setIp2(String ip2) { this.ip2 = ip2; }
    
    public String getMac2() { return mac2; }
    public void setMac2(String mac2) { this.mac2 = mac2; }
    
    public String getCrossName() { return crossName; }
    public void setCrossName(String crossName) { this.crossName = crossName; }
    
    public String getCrossCode() { return crossCode; }
    public void setCrossCode(String crossCode) { this.crossCode = crossCode; }
    
    public String getShape() { return shape; }
    public void setShape(String shape) { this.shape = shape; }
    
    public Double getLongitude() { return longitude; }
    public void setLongitude(Double longitude) { this.longitude = longitude; }
    
    public Double getLatitude() { return latitude; }
    public void setLatitude(Double latitude) { this.latitude = latitude; }
    
    public Integer getLength() { return length; }
    public void setLength(Integer length) { this.length = length; }
    
    public Integer getNsaturation() { return nsaturation; }
    public void setNsaturation(Integer nsaturation) { this.nsaturation = nsaturation; }
    
    public Integer getEsaturation() { return esaturation; }
    public void setEsaturation(Integer esaturation) { this.esaturation = esaturation; }
    
    public Integer getSsaturation() { return ssaturation; }
    public void setSsaturation(Integer ssaturation) { this.ssaturation = ssaturation; }
    
    public Integer getWsaturation() { return wsaturation; }
    public void setWsaturation(Integer wsaturation) { this.wsaturation = wsaturation; }
}
