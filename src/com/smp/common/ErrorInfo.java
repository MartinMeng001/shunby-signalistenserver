package com.smp.common;

public class ErrorInfo {
	
	  public final static int  ER_NOERROR=0x000001;
	  public final static int  ER_UNKNOW =0x000002;
	  
	  public static String GetErrorMessage(int error_code)
	  {
		  switch(error_code)
		  {
		  case ER_UNKNOW : return "未知错误，请与管理员联系。";
		   
		    default:return  "操作成功。";
		  }
	  }
	}
