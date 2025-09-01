package com.smp.control.domain;

import java.util.List;

public class Phase {
  private int seq;//有序
  private String phaseName;//相位
  private int useTime;//用时
  private List<Channel> lChannel;//放行车道号


public int getSeq() {
	return seq;
}
public List<Channel> getlChannel() {
	return lChannel;
}
public void setlChannel(List<Channel> lChannel) {
	this.lChannel = lChannel;
}
public void setSeq(int seq) {
	this.seq = seq;
}
public String getPhaseName() {
	return phaseName;
}
public void setPhaseName(String phaseName) {
	this.phaseName = phaseName;
}
public int getUseTime() {
	return useTime;
}
public void setUseTime(int useTime) {
	this.useTime = useTime;
}
}