package com.smp.userGroup.action;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.struts2.ServletActionContext;

import com.alibaba.fastjson.JSONObject;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import com.smp.base.BaseAction;
import com.smp.common.CommPermmision;
import com.smp.common.Common;
import com.smp.common.ErrorInfo;
import com.smp.common.Regex;
import com.smp.userGroup.domain.PubUser;
import com.smp.userGroup.serviceImpl.UserServiceImpl;

public class UserLoginAction extends BaseAction implements ModelDriven<PubUser>{

	UserServiceImpl userService = new UserServiceImpl();
	private PubUser user=new PubUser();
	public PubUser getModel() { 
		return user;
     } 
	
	private JSONObject resultObj;

	public JSONObject getResultObj() {
		return resultObj;
	}

	public void setResultObj(JSONObject resultObj) {
		this.resultObj = resultObj;
	}
	
	private String pwd1;
	
	public String getPwd1() {
		return pwd1;
	}

	public void setPwd1(String pwd1) {
		this.pwd1 = pwd1;
	}

	public String LoginMethod() throws Exception
	{
		Map map = new HashMap();
		if(userService.findUser(user.getLoginname(), user.getPwd())>0)
		{
			
			ServletActionContext.getRequest().getSession().setAttribute("username", user.getLoginname());			 
			map.put("msg", "success");

		}
		else
		{
			map.put("msg", "error");		
		
		}
		resultObj = new JSONObject(map);
		System.out.println(resultObj.toString());
		setResultObj(resultObj);
		return "success";
	}
	
	@SuppressWarnings("unchecked")
	public String ChangePwd() throws Exception
	{
		Map map = new HashMap();
		List<PubUser> list = new ArrayList(); 
		list = userService.findByLoginname(user.getLoginname());	
		if(list.size()>0)
		{
			String pwdOld = list.get(0).getPwd();
			int id = list.get(0).getId();
			
			if(!getPwd1().equals(pwdOld))
			{			
				map.put("msg", "pwdNotExist");
			}
			else
			{
				PubUser model = userService.findById(id);
				model.setPwd(user.getPwd());
				userService.UpdateUser(model);
				map.put("msg", "success");	
			
			}
			
		}		
		resultObj = new JSONObject(map);
		System.out.println(resultObj.toString());
		setResultObj(resultObj);
		return "success";
	}


}
