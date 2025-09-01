package com.smp.log.action;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.alibaba.fastjson.JSONObject;
import com.opensymphony.xwork2.ActionContext;
import com.opensymphony.xwork2.ActionSupport;
import com.smp.common.CommPermmision;
import com.smp.log.domain.PubLog;
import com.smp.log.serviceImpl.LogServiceImpl;
//import javax.servlet.http.HttpServletRequest;



public class LogAction extends ActionSupport{

	private static final long serialVersionUID = 1L;

	LogServiceImpl syslogService = new LogServiceImpl();

	private List<PubLog> list;
	private String logType;
	private String Type = null;
	private JSONObject resultObj;
	//private HttpServletRequest request;
	private int ID;	
	
	public int getID() {
		return ID;
	}
	public void setID(int ID) {
		this.ID = ID;
	}
	
	private int page;
	private int rows;
	
	public int getPage() {
		return page;
	}
	public void setPage(int page) {
		this.page = page;
	}
	public int getRows() {
		return rows;
	}
	public void setRows(int rows) {
		this.rows = rows;
	}
	public String DelLog() throws Exception {
			int logid=getID();
			String msg = syslogService.DelLog(logid);
			ActionContext.getContext().getSession().put("msg", msg);
			return SUCCESS;
		  }

	@SuppressWarnings("unchecked")
	public String getLogByType() throws Exception 
	{
		int page = getPage();
		int row = getRows();
		
		String logType=getType();
		int total = syslogService.getTotalPages(logType);
		this.list =syslogService.GetList(page,row,logType);
		Map map = new HashMap();
	    ArrayList<Map<String, String>> al = new ArrayList();
	    CommPermmision permmsion = new CommPermmision();
	        for(int i=0;i<this.list.size();i++)
	        {
	          Map m = new HashMap();
	          m.put("ID", String.valueOf(this.list.get(i).getId()));
	          m.put("EventType", String.valueOf(this.list.get(i).getEventtype()));
	          m.put("EventTime", String.valueOf(this.list.get(i).getEventtime()));
	          m.put("EventID", String.valueOf(String.valueOf(this.list.get(i).getEventid())));
	          m.put("EventUser", permmsion.GetUserName(this.list.get(i).getEventuserid()));
	         // m.put("EventUser", "1");
	          m.put("EventSource", String.valueOf(String.valueOf(this.list.get(i).getEventsource())));
	          m.put("EventBussiness", String.valueOf(String.valueOf(this.list.get(i).getBusinessno())));
	          m.put("EventDetail", String.valueOf(String.valueOf(this.list.get(i).getEventdetail())));
	          m.put("UserIP", String.valueOf(String.valueOf(this.list.get(i).getUserip())));
	          al.add(m);
	        }
	        map.put("total",total);
	        map.put("rows", al);
	        
	        //map = Common.SetButtonSatus(map);
	        resultObj=new JSONObject(map); 
			System.out.println(resultObj.toString());
	        setResultObj(resultObj); 
	        
		return SUCCESS;
	}	

	
	
	public void setType(String Type) {
		this.Type = Type;
	}

	public String getType() {
		return Type;
	}

	
	public List<PubLog> getList() {
		  return list;
		 }

		 public void setList(List<PubLog> list) {
		  this.list = list;
		 }

		 public JSONObject getResultObj() {
				return resultObj;
			}
			public void setResultObj(JSONObject resultObj) {
				this.resultObj = resultObj;
			}
		public String getLogType() {
			  return logType;
			  }
}
