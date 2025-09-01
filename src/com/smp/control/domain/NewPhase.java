package com.smp.control.domain;

import java.util.List;

public class NewPhase implements Cloneable {
	@Override
	public Object clone() throws CloneNotSupportedException {
		NewPhase o=null;    
        try    
         {    
        	o=(NewPhase)super.clone();
         }    
        catch(CloneNotSupportedException e)    
         {    
             System.out.println(e.toString());    
         }   
        return o;   
	}
	public NewPhase()
	{	}
	  private int seq;//有序
	  private boolean isgreenpass;  //是否正向方向相位
	  private boolean isreturngreenpass;//是否反向放行相位
	  private List<NewChannel> chanllist;//放行通道
	  
	  private int greensecond;  //相位绿时
	  private int yellowsecond;//相位黄时
	  private int redsecond;//相位红时
	  private int phasesecond;// 相位总时
	  private boolean iscoor;// 协调相位
	  private int  coorsecond;//相位差
	  
	public int getSeq() {
		return seq;
	}
	public void setSeq(int seq) {
		this.seq = seq;
	}
	public boolean getIsgreenpass() {
		return isgreenpass;
	}
	public void setIsgreenpass(boolean isgreenpass) {
		this.isgreenpass = isgreenpass;
	}
	public boolean getIsreturngreenpass() {
		return isreturngreenpass;
	}
	public void setIsreturngreenpass(boolean isreturngreenpass) {
		this.isreturngreenpass = isreturngreenpass;
	}
	public List<NewChannel> getChanllist() {
		return chanllist;
	}
	public void setChanllist(List<NewChannel> chanllist) {
		this.chanllist = chanllist;
	}
	public int getGreensecond() {
		return greensecond;
	}
	public void setGreensecond(int greensecond) {
		this.greensecond = greensecond;
	}
	public int getYellowsecond() {
		return yellowsecond;
	}
	public void setYellowsecond(int yellowsecond) {
		this.yellowsecond = yellowsecond;
	}
	public int getRedsecond() {
		return redsecond;
	}
	public void setRedsecond(int redsecond) {
		this.redsecond = redsecond;
	}
	public int getPhasesecond() {
		return phasesecond;
	}
	public void setPhasesecond(int phasesecond) {
		this.phasesecond = phasesecond;
	}
	public boolean getIscoor() {
		return iscoor;
	}
	public void setIscoor(boolean iscoor) {
		this.iscoor = iscoor;
	}
	public int getCoorsecond() {
		return coorsecond;
	}
	public void setCoorsecond(int coorsecond) {
		this.coorsecond = coorsecond;
	}
}
