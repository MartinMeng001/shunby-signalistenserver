package com.smp.control.domain;

public class Channel {

	private int id;//通道ID
	private String channelName;//通道名
	private boolean isGreenWave;//是否绿波带
	private int channelCount;//该通道车道数
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getChannelName() {
		return channelName;
	}
	public void setChannelName(String channelName) {
		this.channelName = channelName;
	}
	public boolean isGreenWave() {
		return isGreenWave;
	}
	public void setGreenWave(boolean isGreenWave) {
		this.isGreenWave = isGreenWave;
	}
}                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  
