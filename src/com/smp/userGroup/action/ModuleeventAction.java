package com.smp.userGroup.action;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import net.sf.json.JSONArray;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import com.smp.userGroup.domain.SysModuleevent;
import com.smp.userGroup.serviceImpl.ModuleeventServiceImpl;

public class ModuleeventAction extends ActionSupport implements ModelDriven<SysModuleevent>  {

	ModuleeventServiceImpl sv = new ModuleeventServiceImpl();
	private SysModuleevent moduleeventModel = new SysModuleevent();
	public SysModuleevent getModel() {
		// TODO Auto-generated method stub
		return  moduleeventModel;
	}
	private JSONArray resultArray;
	private int id;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}

	public JSONArray getResultArray() {
		return resultArray;
	}
	public void setResultArray(JSONArray resultArray) {
		this.resultArray = resultArray;
	}
	public String ModelList() throws Exception {
	          ArrayList<SysModuleevent> arrlist =  sv.GetList();
	          int actorID = getId();
	          ArrayList<SysModuleevent> arrlistCked  = sv.GetListByActorID(actorID);
	          ArrayList<Map<String, String>> arrayList = new ArrayList();
	          for(int i=0;i<arrlist.size();i++)
		      {
		    	    Map m = new HashMap();
					m.put("id", String.valueOf(arrlist.get(i).getEventId()));
					m.put("text", String.valueOf(arrlist.get(i).getEvent())); 
					if(arrlistCked!=null){
					for(int j=0;j<arrlistCked.size();j++)
					{
						if(arrlist.get(i).getEventId()==arrlistCked.get(j).getEventId())
						{
							m.put("checked", "true");
						}
					}}
					arrayList.add(m);
					
		      }
	     	  resultArray=JSONArray.fromObject(arrayList); 
	          System.out.println(resultArray.toString());
	          setResultArray(resultArray);      
	  	    return "success";
		  }
	
}
