package com.smp.register.action;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.servlet.ServletRequest;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.struts2.ServletActionContext;

import com.alibaba.fastjson.JSONObject;
import com.opensymphony.xwork2.ActionContext;
import com.smp.base.BaseAction;
import com.smp.common.CommPermmision;
import com.smp.common.Common;
import com.smp.common.NoAuthority;
import com.smp.common.Regex;
import com.smp.common.TimeHelper;
import com.smp.register.domain.PubRegister;
import com.smp.register.serviceImpl.RegisterServiceImpl;

public class RegisterAction extends BaseAction{

	private static final long serialVersionUID = 1L;
	RegisterServiceImpl regService = new RegisterServiceImpl();
	private List<PubRegister> list;
	private String regdate = "";
	private String enddate = "";
	private JSONObject resultObj;
	private int registerID;		
	private String productName;
	private String companyName;
	private String licenceKey;
	private String companyNameTest;
	private String licenceKeyTest;
	
	public String getCompanyNameTest() {
		return companyNameTest;
	}
	public void setCompanyNameTest(String companyNameTest) {
		this.companyNameTest = companyNameTest;
	}
	public String getLicenceKeyTest() {
		return licenceKeyTest;
	}
	public void setLicenceKeyTest(String licenceKeyTest) {
		this.licenceKeyTest = licenceKeyTest;
	}
	public String getProductName() {
		return productName;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}
	public String getCompanyName() {
		return companyName;
	}
	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}
	public String getLicenceKey() {
		return licenceKey;
	}
	public void setLicenceKey(String licenceKey) {
		this.licenceKey = licenceKey;
	}	
	public int getRegisterID() {
		return registerID;
	}
	public void setRegisterID(int registerID) {
		this.registerID = registerID;
	}

	
	public String Del() throws Exception{
			int id=getRegisterID();			
			String msg=regService.DelRegister(id);
			ActionContext.getContext().getSession().put("msg", msg);
			return SUCCESS;
	}

	
	@SuppressWarnings("unchecked")
	public String getAll() throws Exception
	{  
			this.list =  regService.GetList();
			Map map = new HashMap();
			ArrayList<Map<String, String>> al = new ArrayList();
	        for(int i=0;i<this.list.size();i++)
	        {
	          Map m = new HashMap();
	          m.put("registerID", String.valueOf(this.list.get(i).getRegisterId()));
	          m.put("licenceKey", String.valueOf(this.list.get(i).getregistercode()));
	          m.put("productName", String.valueOf(String.valueOf(this.list.get(i).getproductname())));
	          if(String.valueOf(String.valueOf(this.list.get(i).getproductname()))=="不限")
	        	  m.put("validityDate", "");
	          else m.put("validityDate", String.valueOf(String.valueOf(this.list.get(i).getregistercodedate())));
	          al.add(m);
	        }
	        map.put("total", list.size());
	        map.put("rows", al);
	      // map = Common.SetButtonSatus(map);
	       resultObj=new JSONObject(map);

	       setResultObj(resultObj); 	
           return "success";
	}
	

	
	
   public String Add() throws Exception
   {
	
	ServletRequest request = ServletActionContext.getRequest();	
	if(request.getParameter("type")!=null)	{
		productName = "T";
		companyName = companyNameTest;
		licenceKey = licenceKeyTest;
	}
	
    PubRegister register = new PubRegister();
    register.setproductname(productName);
    register.setcompanyname(companyName);
    register.setregistercode(licenceKey);
	
	register = regService.AddRegister(register);
	setRegdate(TimeHelper.format(register.getregisterdate()));
	setEnddate(TimeHelper.format(register.getregistercodedate()));	
	return SUCCESS;
   }

public void validateAdd() {
	ServletRequest request = ServletActionContext.getRequest();
	if(request.getParameter("type")!=null)
	{
		if (getCompanyNameTest() == null || "".equals(getCompanyNameTest().trim())) {
			this.addFieldError("companyNameTest", getText("companyName.requried"));
		}
		else if(!Regex.ToRegex(getCompanyNameTest()))
		{
			this.addFieldError("companyNameTest", getText("companyName.regex"));
		}
		else if(getCompanyNameTest().length()>200)
		{
			this.addFieldError("companyNameTest", getText("companyName.Size"));
		}
		if (getLicenceKeyTest() == null || "".equals(getLicenceKeyTest().trim())) {
			this.addFieldError("licenceKeyTest", getText("key.requried"));
		}
		else if(!Regex.KeyRegex(getLicenceKeyTest()))
		{
			this.addFieldError("licenceKeyTest", getText("licenceKey.Chiese"));
		}
		
	}
	else
	{
		if (getCompanyName() == null || "".equals(getCompanyName().trim())) {
			this.addFieldError("companyName", getText("companyName.requried"));
		}
		else if(!Regex.ToRegex(getCompanyName()))
		{
			this.addFieldError("companyName", getText("companyName.regex"));
		}
		else if(getCompanyName().length()>200)
		{
			this.addFieldError("companyName", getText("companyName.Size"));
		}
		if (getLicenceKey() == null || "".equals(getLicenceKey().trim())) {
			this.addFieldError("licenceKey", getText("key.requried"));
		} 
		else if(!Regex.KeyRegex(getLicenceKey()))
		{
			this.addFieldError("licenceKey", getText("licenceKey.Chiese"));
		}
		else if(getLicenceKey().length()>200)
		{
			this.addFieldError("licenceKey", getText("licenceKey.Size"));
		}
		if (getProductName() == null || "T".equals(getProductName().trim()) || "".equals(getProductName().trim())) {
			this.addFieldError("productName", getText("productName.requried"));
		} 
	}
}


public List<PubRegister> getList() {
	  return list;
	 }

	 public void setList(List<PubRegister> list) {
	  this.list = list;
	 }

	 public String getRegdate() {
			return regdate;
		}


		public void setRegdate(String regdate) {
			this.regdate = regdate;
		}


		public String getEnddate() {
			return enddate;
		}


		public void setEnddate(String enddate) {
			this.enddate = enddate;
		}

	
		//public JSONObject getResultObj() {
		//	return resultObj;
		//}
		public void setResultObj(JSONObject resultObj) {
			this.resultObj = resultObj;
		}


}
