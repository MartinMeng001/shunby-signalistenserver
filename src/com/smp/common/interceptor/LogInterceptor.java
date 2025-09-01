package com.smp.common.interceptor;

import com.opensymphony.xwork2.ActionInvocation;
import com.opensymphony.xwork2.interceptor.AbstractInterceptor;

import com.smp.log.service.LogInvoke;;
public class LogInterceptor  extends AbstractInterceptor{

	private static final long serialVersionUID = 1L;

	@Override
	public String intercept(ActionInvocation invocation) throws Exception {	
		LogInvoke log=new LogInvoke(invocation);
		return log.invoke();

	}
}
