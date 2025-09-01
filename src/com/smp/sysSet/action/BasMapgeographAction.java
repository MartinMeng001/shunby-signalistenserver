package com.smp.sysSet.action;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.struts2.ServletActionContext;

import com.alibaba.fastjson.JSONObject;
import com.opensymphony.xwork2.ActionContext;
import com.opensymphony.xwork2.ModelDriven;
import com.smp.base.BaseAction;
import com.smp.common.Common;
import com.smp.sysSet.domain.BasMapgeograph;
import com.smp.sysSet.serviceImpl.BasMapgeographService;
import com.smp.sysSet.serviceImpl.CommonService;

public class BasMapgeographAction extends BaseAction implements
		ModelDriven<BasMapgeograph> {
	
	private static final long serialVersionUID = 1L;

	private BasMapgeograph basMapgeograph = new BasMapgeograph();

	BasMapgeographService _service = new BasMapgeographService();
	private int gisid;
	private String name;
	private String coordinatesys;
	private int isbitmap;
	private String gisserver;
	private String gisuser;
	private String gispassword;
	private String gispublish;
	private int gislevel;
	private String remark;
	private String screenshotfile;
	private int isactive;

	public BasMapgeograph getBasMapgeograph() {
		return this.basMapgeograph;
	}

	public void setBasMapgeograph(BasMapgeograph basMapgeograph) {
		this.basMapgeograph = basMapgeograph;
	}

	public BasMapgeograph getModel() {
		return this.basMapgeograph;
	}

	protected void AddpageInAction() throws Exception {
		Map map = new HashMap();
		map.put("pass", "true");
		Common.writeJson(map);
	}

	protected void EditpageInAction() throws Exception {
		Map map = new HashMap();
		map.put("pass", "true");
		Common.writeJson(map);
	}

	public String Save() throws Exception {
		this.basMapgeograph.setIsactive("1");
		String msg = this._service.save(this.basMapgeograph);
		ActionContext.getContext().getSession().put("msg", msg);
		return "success";
	}

	public String Update() throws Exception {
		this.basMapgeograph.setIsactive("1");
		String msg = this._service.Update(this.basMapgeograph);
		ActionContext.getContext().getSession().put("msg", msg);
		return "success";
	}

	public String SetDefault() throws Exception {
		int id = Integer.valueOf(
				ServletActionContext.getRequest().getParameter("id"))
				.intValue();
		String sql = "update bas_mapgeograph set screenshotfile = '0'";
		new CommonService().execSQL(sql);

		sql = "update bas_mapgeograph set screenshotfile = '1' where gisid= "
				+ String.valueOf(id);
		new CommonService().execSQL(sql);

		Map map = new HashMap();
		map.put("success", "ok");
		this.resultObj = new JSONObject(map);
		System.out.println(this.resultObj.toString());
		setResultObj(this.resultObj);

		return this.JSONLOADLISTMESSAGE;
	}

	protected void DelInAction() throws Exception {
		int id = Integer.valueOf(
				ServletActionContext.getRequest().getParameter("id"))
				.intValue();
		String msg = this._service.delete(Integer.valueOf(id));
		ActionContext.getContext().getSession().put("msg", msg);
	}

	@SuppressWarnings("unchecked")
	protected void LoadJsonListInAction() throws Exception {
		List arrlist = this._service.findAll();
		ArrayList<Map> al = new ArrayList<>();
		Map map = new HashMap();
		for (int i = 0; i < arrlist.size(); i++) {
			Map m = new HashMap();
			m.put("gisid", ((BasMapgeograph) arrlist.get(i)).getGisid());
			m.put("name", ((BasMapgeograph) arrlist.get(i)).getName());
			m.put("coordinatesys", ((BasMapgeograph) arrlist.get(i))
					.getCoordinatesys());
			m.put("isbitmap", ((BasMapgeograph) arrlist.get(i)).getIsbitmap());
			m
					.put("gisserver", ((BasMapgeograph) arrlist.get(i))
							.getGisserver());
			m.put("gisuser", ((BasMapgeograph) arrlist.get(i)).getGisuser());
			m.put("gispassword", ((BasMapgeograph) arrlist.get(i))
					.getGispassword());
			m.put("gispublish", ((BasMapgeograph) arrlist.get(i))
					.getGispublish());
			m.put("gislevel", ((BasMapgeograph) arrlist.get(i)).getGislevel());
			m.put("remark",
					((BasMapgeograph) arrlist.get(i)).getRemark() == null ? ""
							: ((BasMapgeograph) arrlist.get(i)).getRemark());
			m.put("screenshotfile", ((BasMapgeograph) arrlist.get(i))
					.getScreenshotfile() == null ? ""
					: ((BasMapgeograph) arrlist.get(i)).getScreenshotfile());
			m.put("isactive", ((BasMapgeograph) arrlist.get(i)).getIsactive());
			al.add(m);
		}
		map.put("total", Integer.valueOf(arrlist.size()));
		map.put("rows", al);

		this.resultObj = new JSONObject(map);
		System.out.println(this.resultObj.toString());
		setResultObj(this.resultObj);
	}

	public String LoadJsonObjByID() throws Exception {
		String id = GetParameter("id");System.out.println("LoadJsonObjByID id="+id);
		this.basMapgeograph = this._service.findBydefault(Integer.valueOf(id));
		Map map = new HashMap<>();System.out.println("LoadJsonObjByID query");
		if (this.basMapgeograph == null) {System.out.println("LoadJsonObjByID query is null logic");
			map.put("name", "map1");
			map.put("gisserver", "SDSB");
			map.put("coordinatesys", "1");
			map.put("gispublish", "SDSB");
		} else {System.out.println("LoadJsonObjByID query is unnull logic");
			map.put("name", "map1");
			map.put("gisserver", "SDSB");
			map.put("coordinatesys", "1");
			map.put("gispublish", "SDSB");
//			map.put("name", this.basMapgeograph.getName());
//			map.put("gisserver", this.basMapgeograph.getGisserver());
//			map.put("coordinatesys", this.basMapgeograph.getCoordinatesys());
//			map.put("gispublish", this.basMapgeograph.getGispublish());
		}

		this.resultObj = new JSONObject(map);
		System.out.println(this.resultObj.toString());
		setResultObj(this.resultObj);
		//System.out.println("return?");
		return this.JSONLOADLISTMESSAGE;
	}

	public int getGisid() {
		return this.gisid;
	}

	public void setGisid(int gisid) {
		this.gisid = gisid;
	}

	public String getName() {
		return this.name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCoordinatesys() {
		return this.coordinatesys;
	}

	public void setCoordinatesys(String coordinatesys) {
		this.coordinatesys = coordinatesys;
	}

	public int getIsbitmap() {
		return this.isbitmap;
	}

	public void setIsbitmap(int isbitmap) {
		this.isbitmap = isbitmap;
	}

	public String getGisserver() {
		return this.gisserver;
	}

	public void setGisserver(String gisserver) {
		this.gisserver = gisserver;
	}

	public String getGisuser() {
		return this.gisuser;
	}

	public void setGisuser(String gisuser) {
		this.gisuser = gisuser;
	}

	public String getGispassword() {
		return this.gispassword;
	}

	public void setGispassword(String gispassword) {
		this.gispassword = gispassword;
	}

	public String getGispublish() {
		return this.gispublish;
	}

	public void setGispublish(String gispublish) {
		this.gispublish = gispublish;
	}

	public int getGislevel() {
		return this.gislevel;
	}

	public void setGislevel(int gislevel) {
		this.gislevel = gislevel;
	}

	public String getRemark() {
		return this.remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	public String getScreenshotfile() {
		return this.screenshotfile;
	}

	public void setScreenshotfile(String screenshotfile) {
		this.screenshotfile = screenshotfile;
	}

	public int getIsactive() {
		return this.isactive;
	}

	public void setIsactive(int isactive) {
		this.isactive = isactive;
	}

	protected void LoadBusinessInAction() throws Exception {
		String id = GetParameter("id");
		this.basMapgeograph = this._service.findById(Integer.valueOf(id));
	}

	public String IsUnique() throws Exception {
		Integer _gisid = Integer.valueOf(ServletActionContext.getRequest()
				.getParameter("ID"));
		String sql = "select * from BAS_MapGeograph where GISID <>? and name=? and isactive = '1' ";
		List<Object> params = new ArrayList<>();
		params.add(_gisid);
		params.add(this.basMapgeograph.getName());

		String unique = new CommonService().isunique(sql, params) ? "1" : "0";
		Map map = new HashMap();
		map.put("unique", unique);

		this.resultObj = new JSONObject(map);
		setResultObj(this.resultObj);
		return "ok";
	}
}
