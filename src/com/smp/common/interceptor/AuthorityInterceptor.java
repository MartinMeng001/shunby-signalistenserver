package com.smp.common.interceptor;

import java.util.ResourceBundle;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.struts2.ServletActionContext;

import com.opensymphony.xwork2.ActionInvocation;
import com.opensymphony.xwork2.interceptor.AbstractInterceptor;
import com.smp.common.CommPermmision;
import com.smp.common.NoAuthority;


public class AuthorityInterceptor extends AbstractInterceptor{


	private static final long serialVersionUID = 1L;

	@Override	
	public String intercept(ActionInvocation invocation) throws Exception{
		 try{
 
		 HttpServletRequest request=ServletActionContext.getRequest();
		 HttpSession session = request.getSession(true);
		 String modulename = (String) session.getAttribute("moduleName");
		 
		 String username = request.getParameter("loginname");
		 if(username!=null && (String)session.getAttribute("username")==null)
		 {
			 session.setAttribute("username",username);
		 }			 
		 if(modulename!=null)
		 {
			 String[] nameArray = modulename.split("\\.");
			 if(nameArray.length>2 && nameArray[2].equals("log"))
			 {
				 modulename = nameArray[0]+"."+nameArray[1];
				 session.setAttribute("islog","false");
			 }
			 else
			 {
				 session.setAttribute("islog","true");
			 }
			 
		 }
		 
		 String result="";		 
		 CommPermmision permmsion = new CommPermmision();
		 ResourceBundle bundle = ResourceBundle.getBundle("errormessages");
		 modulename = bundle.getString(modulename);
		 int ModuleID = permmsion.GetModuleID(modulename);
		 if(modulename!=null && ModuleID!=0)
		 {
			 session.setAttribute("moduleID",String.valueOf(ModuleID));
		 }
		 if(modulename.equals("系统登录"))
		 {
			 session.setAttribute("eventType","A");
			 return invocation.invoke();
		 }
		 else 
		 {
			 session.setAttribute("eventType","B");
		 }
		 result = permmsion.Permission(ModuleID);
		 if(result=="noLogin")
		 {
			 NoAuthority.NoLogin();
		 }
		 else 
		 {
			 if(result=="noAuth")
			 {
				 NoAuthority.NoAuth();
			 }
			 else if(result=="yesAuth")
			 {
				 return invocation.invoke();
			}
		 }
		
      }
		 catch(Exception e){
			 NoAuthority.NoLogin();			
		}
		 return invocation.invoke();
	
	}

	
}
