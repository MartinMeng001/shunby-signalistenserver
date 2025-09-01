package com.smp.log.service;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import java.net.InetAddress;
import java.util.Date;
import org.apache.struts2.ServletActionContext;


import com.opensymphony.xwork2.ActionInvocation;

import com.opensymphony.xwork2.interceptor.PreResultListener;
import com.smp.common.CommPermmision;
import com.smp.log.domain.PubLog;
import com.smp.log.serviceImpl.LogServiceImpl;


import org.springframework.orm.hibernate3.support.HibernateDaoSupport; 

public class LogInvoke  extends HibernateDaoSupport  implements PreResultListener {

 private ActionInvocation invocation;
 private boolean beforeResult=true;
 private String result;
 private int moduleID,opID,userid;
 
 public LogInvoke(ActionInvocation invocation){
  this.invocation=invocation;
  invocation.addPreResultListener(this);
 }
 
public String invoke(){
	 try{
		 if(beforeResult){
			 HttpServletRequest request=ServletActionContext.getRequest();
		     HttpSession session = request.getSession(true);
		     		      
			     CommPermmision permmsion = new CommPermmision();
			     String moduleName =String.valueOf(session.getAttribute("moduleName"));
			     String islog="";
			     if(session.getAttribute("islog")!=null)
			     islog=(String)session.getAttribute("islog") ;
			     if( moduleName.equals("module.home") || islog.equals("false"))
			     {
			    	 return invocation.invoke();
			     }
				 String moduleId = (String) session.getAttribute("moduleID");
				 if(moduleId!=null)
					 moduleID = Integer.parseInt(moduleId);
				
				 String eventType =  (String)session.getAttribute("eventType");
				 
				 String username = (String)session.getAttribute("username");
				 if(username!=null && username!="")
				 {
					 userid = permmsion.GetUserID(username);
				 }
				 //String logInfo = operationId+eventSource;
				 InetAddress addr = InetAddress.getLocalHost();
				 String ip = addr.getHostAddress().toString();//request.getRemoteAddr(); 
				 if(userid != 0){
				 PubLog log = new PubLog(eventType,moduleID,new Date(),userid,ip);
				 LogServiceImpl logservice=new LogServiceImpl();
				 logservice.saveLog(log);
			  
				 }
			 }
		 result=invocation.invoke();
	 	}
	 catch(Exception e){
		 e.printStackTrace();
		 }
	 return result;
 }
 /* (non-Javadoc)
  * @see com.opensymphony.xwork.interceptor.PreResultListener#beforeResult(com.opensymphony.xwork.ActionInvocation, Java.lang.String)
  */
 public void beforeResult(ActionInvocation arg0, String arg1) {
  // TODO Auto-generated method stub

  beforeResult=false;
  result=arg1;
 }

}
