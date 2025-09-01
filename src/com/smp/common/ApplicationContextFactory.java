package com.smp.common;

import org.apache.struts2.ServletActionContext;
import org.springframework.context.ApplicationContext;
import org.springframework.web.context.support.WebApplicationContextUtils;

public class ApplicationContextFactory {
  
	 public static ApplicationContext CreateInstance()
	 {
		 return MyApplicationContextUtil.getContext();
		 //return WebApplicationContextUtils.getWebApplicationContext(ServletActionContext.getServletContext());
	 }
}
