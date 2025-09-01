package com.smp.userGroup.action;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;

import com.opensymphony.xwork2.ActionContext;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import com.smp.common.CommPermmision;
import com.smp.common.Common;
import com.smp.common.ErrorInfo;
import com.smp.common.Regex;
import com.smp.userGroup.domain.PubActor;
import com.smp.userGroup.service.IUserGroupService;
import com.smp.userGroup.serviceImpl.UserGroupServiceImpl;

public class UserGroupAction extends ActionSupport implements
		ModelDriven<PubActor> {
	UserGroupServiceImpl userGroupService = new UserGroupServiceImpl();
	private PubActor userGroup = new PubActor();
    private int id;
    public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}
	public PubActor getModel() {
		return userGroup;
	}
	private JSONObject resultObj;

	public JSONObject getResultObj() {
		return resultObj;
	}

	public void setResultObj(JSONObject resultObj) {
		this.resultObj = resultObj;
	}

	private JSONArray resultArray;

	public JSONArray getResultArray() {
		return resultArray;
	}

	public void setResultArray(JSONArray resultArray) {
		this.resultArray = resultArray;
	}

	public String Add() throws Exception {
		if(inputCheck("add"))
		{
		PubActor mdl = new PubActor();
		mdl.setActorname(userGroup.getActorname());
		mdl.setRemark(userGroup.getRemark());
		mdl.setIsactive("1");
		String msg = userGroupService.AddPubActor(mdl);
		ActionContext.getContext().getSession().put("msg", msg);
		return "success";
		}else return "error";
	}

	public String Update() throws Exception {
		if(inputCheck("upadte"))
		{
		PubActor mdl = new PubActor();
		mdl.setActorname(userGroup.getActorname());
		mdl.setRemark(userGroup.getRemark());
		mdl.setActorId(userGroup.getActorId());
		mdl.setIsactive("1");
		String msg = userGroupService.UpdatePubActor(mdl);
		ActionContext.getContext().getSession().put("msg", msg);
		if (msg == ErrorInfo.GetErrorMessage(ErrorInfo.ER_NOERROR)) {
			return "success";
		} else {
			return "error";
		}
		}else return "error";
	}

	public String Del() throws Exception {

		int id = userGroup.getActorId();
		String msg = userGroupService.DelPubActor(id);
		ActionContext.getContext().getSession().put("msg", msg);
		if (msg == ErrorInfo.GetErrorMessage(ErrorInfo.ER_NOERROR)) {
			return "success";
		} else {
			return "error";
		}
	}
	


	
	@SuppressWarnings("unchecked")
	public boolean inputCheck(String type) throws IOException
	{
		ArrayList<Map<String, String>> list = new ArrayList();
	    Map<String, String> map = new HashMap<String, String>();
		CommPermmision  permission = new CommPermmision();
		if (getModel().getActorname() == null || "".equals(getModel().getActorname().trim())) {
			map.put("field", getText("actorname.requried"));
			list.add(map);		
		}
		else if(!Regex.ToRegex(getModel().getActorname() ))
		{
			map.put("field", getText("actorname.regex"));
			list.add(map);	
		}
		else if(getModel().getActorname() .length()>60)
		{
			map.put("field", getText("actorname.Size"));
			list.add(map);	
		}
		else if(type=="add")
		{
			if(!permission.UniqueField("PubActor","actorName",getModel().getActorname()))
			{
			map.put("field", getText("actorname.isExist"));
			list.add(map);
			}
		}
		Common.writeJson(list);
		System.out.println(list.toString());
		if(list.size()>0) return false;
		else return true;
	}

	public String ModelList() throws Exception {
		ArrayList<PubActor> arrlist = userGroupService.GetList();
		Map map = new HashMap();
		ArrayList<Map<String, String>> al = new ArrayList();
		for (int i = 0; i < arrlist.size(); i++) {
			Map m = new HashMap();
			m.put("actorId", String.valueOf(arrlist.get(i).getActorId()));
			m.put("actorname", String.valueOf(arrlist.get(i).getActorname()));
			m.put("remark", String.valueOf(String.valueOf(arrlist.get(i)
					.getRemark())));
			al.add(m);
		}
		map.put("total", arrlist.size());
		map.put("rows", al);

		// map = Common.SetButtonSatus(map); //to do 权限控制。
		resultObj = JSONObject.fromObject(map);
		System.out.println(resultObj.toString());
		setResultObj(resultObj);

		return "success";
	}

	public String JsonList() throws Exception {
		ArrayList<PubActor> arrlist = userGroupService.GetList();
		ArrayList<Map<String, String>> al = new ArrayList();
		for (int i = 0; i < arrlist.size(); i++) {
			Map m = new HashMap();
			m.put("actor_id", String.valueOf(arrlist.get(i).getActorId()));
			m.put("actorname", String.valueOf(arrlist.get(i).getActorname()));
			m.put("remark", String.valueOf(String.valueOf(arrlist.get(i)
					.getRemark())));
			al.add(m);
		}
		resultArray = JSONArray.fromObject(al);
		System.out.println(resultArray.toString());
		setResultObj(resultObj);

		return "success";
	}
	public String HavaUserList() throws Exception {
		boolean flag=false;
		ArrayList<PubActor> arrlist = userGroupService.GetList();
		int userID = getId();
		ArrayList<PubActor> arrlistHase = userGroupService.GetHaveUser(userID);
		ArrayList<Map<String, String>> al = new ArrayList();
		for (int i = 0; i < arrlist.size(); i++) {
			Map m = new HashMap();
			m.put("actor_id", String.valueOf(arrlist.get(i).getActorId()));
			m.put("actorname", String.valueOf(arrlist.get(i).getActorname()));
			m.put("remark", String.valueOf(String.valueOf(arrlist.get(i)
					.getRemark())));
		  if(arrlistHase!=null){
			for(int j=0;j<arrlistHase.size();j++)
			{
				if(arrlist.get(i).getActorId()==arrlistHase.get(j).getActorId())
				{
				    flag=true;
				}
			    
			}
			if(flag)
			{
				m.put("selected", "selected");
			}else
			{
				m.put("selected", "unselected");
			}
		  }else
		  {
			  m.put("selected", "unselected");
		  }
			al.add(m);
			flag=false;
		}
		resultArray = JSONArray.fromObject(al);
		System.out.println(resultArray.toString());
		setResultObj(resultObj);

		return "success";
	}
	
}
