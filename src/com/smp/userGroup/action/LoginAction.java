package com.smp.userGroup.action;


import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.struts2.ServletActionContext;

import com.opensymphony.xwork2.ActionSupport;

public class LoginAction extends ActionSupport{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	//UserServiceImpl userService = new UserServiceImpl();

	
	HttpServletRequest request=ServletActionContext.getRequest();
	 HttpSession session = request.getSession(true); 

     private String username;
     private String password;
     private String message;

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String LoginMethod() throws Exception
	{
		//Map map = new HashMap();
		if(1>0)
		{
			 session.setAttribute("username", username);
			 setMessage("success");
			 //map.put("msg", "success");	
			 return "success";
		}
		else
		{
			setMessage("failed");
			//map.put("msg", "error");	
			return "failed";
		}

	}
	
	
		
	}

