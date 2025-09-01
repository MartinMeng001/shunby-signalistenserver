package com.smp.base;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts2.ServletActionContext;

import AcutatedForitop.acuted;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.opensymphony.xwork2.ActionSupport;
import communicate.ownCommand.ownCommunicateCore;
import communicate.smpCommunicate.ownSignal;

public class BaseAction extends ActionSupport{
	private static final long serialVersionUID = 1L;
	//ҳ��
	protected String LISTPAGEMESSAGE = "listpage";//ҵ���б�ҳ��
	protected String ADDPAGEMESSAGE = "addpage";//����ҳ��
	protected String EDITPAGEMESSAGE = "editpage";//�༭ҳ��

	//��ݴ洢
	protected String SUCCESSMESSAGE = "success";//�ɹ�ִ��
	
	protected String INSERTMESSAGE = "insert";//�ɹ�����
	protected String UPDATEMESSAGE = "update";  //�ɹ��޸�
	protected String DELETEEMESSAGE = "delete";  //�ɹ�ɾ��
	
	//��ݻ�ȡ
	protected String LOADMESSAGE = "load";      //����������Ҫҳ����ص����
	protected String LOADLISTMESSAGE = "loadlist";      //�����б����
	protected String LOADINITMESSAGE = "init";          //���س�ʼ��
	protected String LOADBUSINESSMESSAGE = "business";      //����ҵ�����
	
	protected String JSONLOADLISTMESSAGE = "jsonloadlist";      //�����б����
	protected String JSONLOADINITMESSAGE = "jsoninit";          //���س�ʼ��
	protected String JSONLOADBUSINESSMESSAGE = "jsonbusiness";      //����ҵ�����
	protected String JSONARRAYSINESSMESSAGE = "jsonarray";      //返回业务数据
	
	
	protected String LOADGISMESSAGE = "gis";      //����GIS
	protected String LOADGISBACKMESSAGE = "gisback";      //����GIS��ͼ
	protected String LOADGISLEFTMESSAGE = "gisleft";      //����GIS���ҵ�����
	protected String LOADGISRIGHTMESSAGE = "gisright";    //����GIS�Ҳ���ҵ�����
	protected String LOADGISLISTMESSAGE = "gislist";      //����GIS�б����
	

	protected String INPUTMESSAGE = "input";    //������������
	
	protected JSONObject resultObj;  //���ص�JSON����
	protected JSONArray resultArray; //���ص�JSON����
	protected String msg; //���ص���Ϣ
	protected HttpServletRequest request;// = ServletActionContext.getRequest(); // ҳ��request

	protected String jsonObjects;
	public String getJsonObjects() {
		return jsonObjects;
	}
	protected HttpServletRequest getRequest() {
	    if (request == null) {
	        try {
	            request = ServletActionContext.getRequest();
	        } catch (Exception e) {
	            // 在 Web 服务环境中可能没有请求对象
	            return null;
	        }
	    }
	    return request;
	}
	public void setJsonObjects(String jsonObjects) {
		this.jsonObjects = jsonObjects;
	}
	
	
	public JSONObject getResultObj() {
		return resultObj;
	}

	public void setResultObj(JSONObject resultObj) {
		this.resultObj = resultObj;
	}

	public JSONArray getResultArray() {
		return resultArray;
	}

	public void setResultArray(JSONArray resultArray) {
		this.resultArray = resultArray;
	}

	public String getMsg() {
		return msg;
	}

	public void setMsg(String msg) {
		this.msg = msg;
	}
	
	//�򷵻�ҳ�洫��
	public void SetAttribute(String paramname, String paramvalue){
		request.setAttribute(paramname, paramvalue);	
		
	}
	
	//��ҳ���ȡ����
	public String GetParameter(String paramname){
		return ServletActionContext.getRequest().getParameter(paramname);	
		
	}
	
	/*                         */
	//ģ��ҳ�����
	public String Listpage()  throws Exception 
	{
		ListpageInAction() ;
		return LISTPAGEMESSAGE;
	}
	protected void ListpageInAction() throws Exception {
		
	}
	
	public String Addpage() throws Exception {
		AddpageInAction();
		return ADDPAGEMESSAGE;
	}
	protected void AddpageInAction() throws Exception {
		
	}
	
	public String Editpage() throws Exception {
		EditpageInAction();
		return EDITPAGEMESSAGE;
	}
	protected void EditpageInAction() throws Exception {
		
	}

	//��ݴ洢
	public String Add() throws Exception {
		AddInAction();
		return INSERTMESSAGE;
	}
	protected void AddInAction() throws Exception {		
		
	}
	
	public String Update() throws Exception {
		UpdateInAction();
		return UPDATEMESSAGE;
	}
	protected void UpdateInAction() throws Exception {
		
	}
	
	public String Del() throws Exception {
		DelInAction();
		return DELETEEMESSAGE;
	}
	protected void DelInAction() throws Exception {
		
	}
	
	//��ݻ�ȡ
	public String Load() throws Exception {
		LoadInAction() ;
		return LOADMESSAGE;
	}
	protected void LoadInAction() throws Exception {
		
	}
	
	public String LoadJsonList() throws Exception {
		LoadJsonListInAction();
		return JSONLOADLISTMESSAGE;
	}
	protected void LoadJsonListInAction() throws Exception {

	}
	
	public String LoadJsonInit() throws Exception {
		LoadJsonInitInAction();
		return JSONLOADINITMESSAGE;
	}
	protected void LoadJsonInitInAction() throws Exception {
		
	}
	
	public String LoadJsonBusiness() throws Exception {
		LoadJsonBusinessInAction();
		return JSONLOADBUSINESSMESSAGE;
	}
	protected void LoadJsonBusinessInAction() throws Exception {
		
	}
	
	public String LoadList() throws Exception {
		LoadListInAction();
		return LOADLISTMESSAGE;
	}
	protected void LoadListInAction() throws Exception {
		
	}
	
	public String LoadInit() throws Exception {
		LoadInitInAction();
		return LOADINITMESSAGE;
	}
	protected void LoadInitInAction() throws Exception {
		
	}
	
	public String LoadBusiness() throws Exception {
		LoadBusinessInAction();
		return LOADBUSINESSMESSAGE;
	}
	protected void LoadBusinessInAction() throws Exception {
		
	}
	
	public String LoadGis() throws Exception {
		LoadGisInAction();
		return LOADGISMESSAGE;
	}
	protected void LoadGisInAction() throws Exception {
		
	}
	
	public String LoadGisback() throws Exception {
		LoadGisbackInAction();
		return LOADGISBACKMESSAGE;
	}
	protected void LoadGisbackInAction() throws Exception {
		
	}
	
	public String LoadGisleft() throws Exception {
		LoadGisleftInAction();
		return LOADGISLEFTMESSAGE;
	}
	protected void LoadGisleftInAction() throws Exception {
		
	}
	
	public String LoadGisright() throws Exception {
		LoadGisrightInAction();
		return LOADGISRIGHTMESSAGE;
	}
	protected void LoadGisrightInAction() throws Exception {
		
	}
	
	public String LoadGislist() throws Exception {
		LoadGislistInAction();
		return LOADGISLISTMESSAGE;
	}
	protected void LoadGislistInAction() throws Exception {
		
	}
	

}
