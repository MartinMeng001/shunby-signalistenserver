package com.smp.userGroup.action;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import net.sf.json.JSONArray;

import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import com.smp.userGroup.domain.SysModule;
import com.smp.userGroup.serviceImpl.ModuleServiceImpl;

public class ModuleModelAction extends ActionSupport implements ModelDriven<SysModule>{
    
	ModuleServiceImpl sv = new ModuleServiceImpl();
	private SysModule moduleeventModel = new SysModule();
	private int id;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public SysModule getModel() {
		// TODO Auto-generated method stub
		return moduleeventModel ;
	}
	private JSONArray resultArray;
	public JSONArray getResultArray() {
		return resultArray;
	}
	public void setResultArray(JSONArray resultArray) {
		this.resultArray = resultArray;
	}
	public String ModelList() throws Exception {
		      
	          try {
	        	int actorID = getId();
		        ArrayList<SysModule> arrlistCked  = sv.GetListByActorID(actorID);
				ArrayList<SysModule> arrlist = sv.GetList();
				ArrayList<Map<String, String>> arrayList = new ArrayList();
				for (int i = 0; i < arrlist.size(); i++) {
					if(arrlist.get(i).getSysModule()!=null)
					{
							if (arrlist.get(i).getSysModule().getModuleId() == arrlist.get(i)
									.getModuleId()) {
								Map m = new HashMap();
								m.put("id", String.valueOf(arrlist.get(i)
										.getModuleId()));
								m.put("text", String.valueOf(arrlist.get(i)
										.getModulename()));
								if(arrlistCked!=null){
							    for(int mm=0;mm<arrlistCked.size();mm++)
							    {
							    	if(arrlist.get(i).getModuleId()==arrlistCked.get(mm).getModuleId())
							    	{
							    		m.put("checked", "true");
							    	}
							    }
								}
								ArrayList<SysModule> temp = new ArrayList<SysModule>();
								ArrayList<Map<String, String>> al = new ArrayList();
								for (int j = 0; j < arrlist.size(); j++) {
									if (arrlist.get(j).getSysModule().getModuleId() == arrlist
											.get(i).getModuleId()
											&& arrlist.get(j).getSysModule().getModuleId() != arrlist
													.get(j).getModuleId()) {
										temp.add(arrlist.get(j));
									}
								}
								for (int k = 0; k < temp.size(); k++) {
									Map mp = new HashMap();
									mp.put("id", String.valueOf(temp.get(k)
											.getModuleId()));
									mp.put("text", String.valueOf(temp.get(k)
											.getModulename()));
									if(arrlistCked!=null){
									for(int kk=0;kk<arrlistCked.size();kk++)
								    {
								    	if(arrlist.get(k).getModuleId()==arrlistCked.get(kk).getModuleId())
								    	{
								    		mp.put("checked", "true");
								    	}
								    }}
									al.add(mp);
								}
								System.out.println("--------------");
								m.put("children", al);
								arrayList.add(m);
							}
					}
					else 
					{
						
							Map m = new HashMap();
							m.put("id", String.valueOf(arrlist.get(i)
									.getModuleId()));
							m.put("text", String.valueOf(arrlist.get(i)
									.getModulename()));
							if(arrlistCked!=null){
							    for(int mm=0;mm<arrlistCked.size();mm++)
							    {
							    	if(arrlist.get(i).getModuleId()==arrlistCked.get(mm).getModuleId())
							    	{
							    		m.put("checked", "true");
							    	}
							    }
							}							
							arrayList.add(m);
						
					}

				}
				resultArray = JSONArray.fromObject(arrayList);
				System.out.println(resultArray.toString());
				setResultArray(resultArray);
			} catch (Exception e) {
				e.printStackTrace();
			}
			return "success";
		  }
}
