package com.smp.userGroup.action;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

import net.sf.json.JSONObject;


import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import com.smp.common.CommPermmision;
import com.smp.common.Common;
import com.smp.common.ErrorInfo;
import com.smp.common.Regex;
import com.smp.userGroup.domain.PubUser;
import com.smp.userGroup.domain.PubUserandactor;
import com.smp.userGroup.serviceImpl.UserServiceImpl;

public class UserAction extends ActionSupport implements ModelDriven<PubUser>{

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
	private String idList;
	public String getIdList() {
		return idList;
	}
	public void setIdList(String idList) {
		this.idList = idList;
	}
	public String ModelList() throws Exception {
	        ArrayList<PubUser> arrlist =  userService.GetList();
	        Map map = new HashMap();
	        ArrayList<Map<String, String>> al = new ArrayList();
	        for(int i=0;i<arrlist.size();i++)
	        {
	          Map m = new HashMap();
	          m.put("id", String.valueOf(arrlist.get(i).getId()));
	          m.put("pwd", String.valueOf(arrlist.get(i).getPwd()));
	          m.put("loginName", String.valueOf(arrlist.get(i).getLoginname()));
	          m.put("orgName", String.valueOf(String.valueOf(arrlist.get(i).getOrgname())));
	          m.put("empName", String.valueOf(arrlist.get(i).getEmpname()));
	          m.put("contactDetail", arrlist.get(i).getContactdetail()!=null?String.valueOf(String.valueOf(arrlist.get(i).getContactdetail())):"");
	          m.put("remark", arrlist.get(i).getRemark()!=null?String.valueOf(arrlist.get(i).getRemark()):"");
	         
	          al.add(m);
	        }
	        map.put("total", arrlist.size());
	        map.put("rows", al);
	      //  map = Common.SetButtonSatus(map); todd:权限处理
	        resultObj=JSONObject.fromObject(map); 
	        System.out.println(resultObj.toString());
	        setResultObj(resultObj);
	      
		    return "success";
		  }
	
	public String Add() throws Exception {
		
		if(inputCheck("add"))
		{
			PubUser mdl = new PubUser();
		    mdl.setLoginname(user.getLoginname());
			mdl.setOrgname(user.getOrgname());
			mdl.setEmpname(user.getEmpname());
			mdl.setContactdetail(user.getContactdetail());
			mdl.setRemark(user.getRemark());
			mdl.setPwd(user.getPwd());
			mdl.setIsactive("1");
			String msg=userService.AddUserWithAuthority(mdl, getIdList());
			if (msg == ErrorInfo.GetErrorMessage(ErrorInfo.ER_NOERROR)) {
				return "success";
			} else {
				return "error";
			}
		}
		else return "error"; 
	}
	
	@SuppressWarnings("unchecked")
	public boolean inputCheck(String type) throws IOException
	{
	    ArrayList<Map<String, String>> list = new ArrayList();
	    Map<String, String> map = new HashMap<String, String>();
		CommPermmision  permission = new CommPermmision();
		
		if (getModel().getLoginname() == null || "".equals(getModel().getLoginname().trim())) {
			map.put("field", getText("用户名不能为空"));
			list.add(map);
		}
		else if(!Regex.ToRegex(getModel().getLoginname()))	
		{
			map = new HashMap<String, String>();
			map.put("field", getText("用户名不能包括非法字符"));
			list.add(map);
		}
		else if(getModel().getLoginname().length()>60)
		{
			map = new HashMap<String, String>();
			map.put("field", getText("用户名长度超出60字节"));
			list.add(map);
		}
		else if(type=="add")
		{
			if(!permission.UniqueField("PubUser","loginname",getModel().getLoginname().trim()))
			{
				map = new HashMap<String, String>();
				map.put("field", getText("用户名已经存在，请录入其他名称"));
				list.add(map);
			}
		}
		if (getModel().getPwd() == null || "".equals(getModel().getPwd().trim())) {			
			map = new HashMap<String, String>();
			map.put("field", getText("请录入密码"));
			list.add(map);
		}
		else if(getModel().getPwd().length()>60)
		{
			map = new HashMap<String, String>();
			map.put("field", getText("密码长度过长"));
			list.add(map);
		}
		else if(getModel().getContactdetail()!=null && getModel().getContactdetail()!="")
		{
			if(!Regex.RegexNumber(getModel().getContactdetail()))
			{
				map = new HashMap<String, String>();
				map.put("field", getText("联系电话非法"));
				list.add(map);
			}
		}
		Common.writeJson(list);
		System.out.println(list.toString());
		if(list.size()>0) return false;
		else return true;
	}
	
   public String Update() throws Exception {
		
	   if(inputCheck("update"))
		{
		    PubUser mdl = new PubUser();
		    mdl.setLoginname(user.getLoginname());
			mdl.setOrgname(user.getOrgname());
			mdl.setEmpname(user.getEmpname());
			mdl.setContactdetail(user.getContactdetail());
			mdl.setRemark(user.getRemark());
			mdl.setPwd(user.getPwd());
			mdl.setId(user.getId());
			mdl.setIsactive("1");
			
			if (!getIdList().equals(""))
			{			
				PubUser userModel = userService.findById(user.getId());
				Set<PubUser> userlist = userModel.getPubUserandactors();
				Iterator it=userlist.iterator();
				while(it.hasNext())
				{
					PubUserandactor pubactor = (PubUserandactor) it.next();
					userService.DelUserWithAuthority(pubactor);
					
				}
			}
			
			String msg=userService.UpdateUserWithAuthority(mdl, getIdList());
			if (msg == ErrorInfo.GetErrorMessage(ErrorInfo.ER_NOERROR)) {
				return "success";
			} else {
				return "error";
			}
		}else return "error";
	}

	public String Del() throws Exception {
		
		String msg=userService.DelUser(user.getId());
		if (msg == ErrorInfo.GetErrorMessage(ErrorInfo.ER_NOERROR)) {
			return "success";
		} else {
			return "error";
		}
	}
}
