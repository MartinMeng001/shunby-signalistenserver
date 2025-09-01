package com.smp2.annuniatorService.toolsZX.Jari2007;

public class Jari2007_JsonBase {
	private boolean Success = true;//=1：成功  =0：失败
	private String errInfo = "";
	
	public boolean getSuccess() {
		return Success;
	}

	public void setSuccess(boolean success) {
		Success = success;
	}

	public String getErrInfo() {
		return errInfo;
	}

	public void setErrInfo(String errInfo) {
		this.errInfo = errInfo;
	}
}
