package com.smp.userGroup.action;

import java.util.ArrayList;
import java.util.List;

import com.opensymphony.xwork2.ActionSupport;
import com.smp.common.ErrorInfo;
import com.smp.sysSet.domain.BasRegion;
import com.smp.sysSet.service.IBasRegionService;
import com.smp.sysSet.serviceImpl.BasRegionService;
import com.smp.userGroup.domain.PubActor;
import com.smp.userGroup.domain.PubActorandarea;
import com.smp.userGroup.domain.PubActorandareaId;
import com.smp.userGroup.domain.PubActorandmodule;
import com.smp.userGroup.domain.PubActorandmoduleId;
import com.smp.userGroup.domain.SysModule;
import com.smp.userGroup.domain.SysModuleevent;

import com.smp.userGroup.serviceImpl.AuthorityService;
import com.smp.userGroup.serviceImpl.ModuleServiceImpl;
import com.smp.userGroup.serviceImpl.ModuleeventServiceImpl;
import com.smp.userGroup.serviceImpl.UserGroupServiceImpl;

public class AuthorityAction extends ActionSupport {

	private  String msg ="";
	private int actorIDs;
	private String moduleIDs;
	private String moduleEventIDs;
	private String SinAreaIDs;
	private AuthorityService sv = new AuthorityService();
	private UserGroupServiceImpl userGroupService = new UserGroupServiceImpl();
	private ModuleeventServiceImpl moduleEventSv = new ModuleeventServiceImpl();
	private ModuleServiceImpl      moduleSv = new ModuleServiceImpl();
	private IBasRegionService   sigAreaSv = new BasRegionService();
	public int getActorIDs() {
		return actorIDs;
	}
	public void setActorIDs(int actorIDs) {
		this.actorIDs = actorIDs;
	}
	public String getModuleIDs() {
		return moduleIDs;
	}
	public void setModuleIDs(String moduleIDs) {
		this.moduleIDs = moduleIDs;
	}
	public String getModuleEventIDs() {
		return moduleEventIDs;
	}
	public void setModuleEventIDs(String moduleEventIDs) {
		this.moduleEventIDs = moduleEventIDs;
	}
	public String getSinAreaIDs() {
		return SinAreaIDs;
	}
	public void setSinAreaIDs(String sinAreaIDs) {
		SinAreaIDs = sinAreaIDs;
	}
	
	public String Add() throws Exception {
	   
 		msg=AddBusiness();
		msg=AddArea();
		if (msg == ErrorInfo.GetErrorMessage(ErrorInfo.ER_NOERROR)) {
			return "success";
		} else {
			return "error";
		}
	}
	private String AddArea() throws Exception
	{
		 String[] sinAreaArr=getSinAreaIDs().split(",");
	     PubActor pubActorMDL =userGroupService.GetModel(getActorIDs());
	     List<PubActorandarea>  listSigArea = new ArrayList();
	     for(int i =0 ; i<sinAreaArr.length;i++ )
	     {
	    	 PubActor  amodel = pubActorMDL;
	    	 
	    	 //TODO:修改area为region实体
	    	 BasRegion  sigArea = sigAreaSv.FindById(Integer.parseInt(sinAreaArr[i]));
	    	 PubActorandareaId mdl = new PubActorandareaId(amodel,sigArea);
	    	 PubActorandarea actorAndArea = new PubActorandarea(mdl);
	    	 listSigArea.add(actorAndArea);
	     }
	     
	    return sv.AddAreaAuthority(listSigArea);
	}
	private String AddBusiness() throws Exception
	{
		 String[] moduleIDArr=getModuleIDs().split(",");
	     String[] moduleEventIDArr =getModuleEventIDs().split(",");
	     PubActor pubActorMDL =userGroupService.GetModel(getActorIDs());
	     List<PubActorandmodule>  listBusiness = new ArrayList();
	     for(int i =0 ; i<moduleIDArr.length;i++ )
	     {
	    	 
	    	 for(int j =0; j<moduleEventIDArr.length;j++)
	    	 {
	    		 PubActor  amodel = pubActorMDL;
	    		 SysModule smodel=null;
	    		 SysModuleevent  semodel=null;
	    		 if(!moduleEventIDArr[j].equals("")) 
    			 {
	    			 smodel = moduleSv.GetModel(Integer.parseInt(moduleIDArr[i]));
		    		 semodel= moduleEventSv.GetModel(Integer.parseInt(moduleEventIDArr[j]));	 
    			 }		
	    		 PubActorandmoduleId mdl = new PubActorandmoduleId(amodel,smodel,semodel);
	    		 PubActorandmodule actorandmodule = new PubActorandmodule(mdl);
	    		 listBusiness.add(actorandmodule);
	    	 }
	     }
	     
	    return sv.AddBusinessAuthority(listBusiness);
	}
	
	public String Check()
	{
		return "success";
	}
}
