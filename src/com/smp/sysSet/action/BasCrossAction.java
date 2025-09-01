package com.smp.sysSet.action;

import Monitor.signalstatus;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.opensymphony.xwork2.ModelDriven;
import com.smp.base.BaseAction;
import com.smp.common.ClearChild;
import com.smp.common.TimeHelper;
import com.smp.common.UtilTool;
import com.smp.sysSet.domain.BasChannelization;
import com.smp.sysSet.domain.BasCross;
import com.smp.sysSet.domain.BasRegion;
import com.smp.sysSet.service.IBasRouteService;
import com.smp.sysSet.serviceImpl.BasCrossService;
import com.smp.sysSet.serviceImpl.BasRouteService;
import com.smp.sysSet.serviceImpl.CommonService;
//import communicate.MainServerListen;

import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.commons.collections.CollectionUtils;
import org.apache.struts2.ServletActionContext;

public class BasCrossAction implements ModelDriven<BasCross> {
	private static final long serialVersionUID = 1L;
	private BasCrossService basCrossservice = new BasCrossService();
	private IBasRouteService routeService = new BasRouteService();
	private BasCross basCross = new BasCross();
	private JSONObject resultObj;
	private JSONArray resultArray;
	private String crossids;
	private int rid;
	private String demoobject;
	NetCheckAction netcheck = new NetCheckAction();

	public String getDemoobject() {
		return this.demoobject;
	}

	public void setDemoobject(String demoobject) {
		this.demoobject = demoobject;
	}

	public JSONArray getResultArray() {
		return this.resultArray;
	}

	public void setResultArray(JSONArray resultArray) {
		this.resultArray = resultArray;
	}

	public BasCross getModel() {
		return this.basCross;
	}

	public JSONObject getResultObj() {
		return this.resultObj;
	}

	public void setResultObj(JSONObject resultObj) {
		this.resultObj = resultObj;
	}

	public int getRid() {
		return this.rid;
	}

	public void setRid(int rid) {
		this.rid = rid;
	}

	public String getCrossids() {
		return this.crossids;
	}

	public void setCrossids(String crossids) {
		this.crossids = crossids;
	}

	protected void AddInAction() throws Exception {
		this.basCross.setIsvalid("1");
		this.basCross.setIsactive("1");
		this.basCrossservice.save(this.basCross);
		this.netcheck.IsValidNetSet();
	}

	protected void DelInAction() throws Exception {
		Map map = new HashMap();
		try {
			this.basCrossservice.delete(this.basCross.getCrossid());
			ClearChild.execsql("update signal set isactive = 0, ip='' where crossid="
					+ String.valueOf(this.basCross.getCrossid()));
			// ClearChild.execsql("update signal set isactive = 0 where crossid="
			// +String.valueOf(this.basCross.getCrossid()));
			// ClearChild.execsql("update signal set isactive = 0 where crossid="
			// +String.valueOf(this.basCross.getCrossid()));
			// ClearChild.execsql("update signal set isactive = 0 where crossid="
			// +String.valueOf(this.basCross.getCrossid()));
			map.put("success", "ok");
		} catch (Exception e) {
			map.put("success", "");
		}
//                resultObj = JSONObject.fromObject(map);
//                System.out.println(resultObj.toString());
//                setResultObj(resultObj);       
	}

	protected void UpdateInAction() throws Exception {
		this.basCross.setIsvalid("1");
		this.basCross.setIsactive("1");
		this.basCrossservice.Update(this.basCross);
		this.netcheck.IsValidNetSet();
	}

	public String Repain() throws Exception {
		BasCross bc = this.basCrossservice.findById(this.basCross.getCrossid());
		bc.setLongtitude(this.basCross.getLongtitude());
		bc.setLatitude(this.basCross.getLatitude());
		this.basCrossservice.Update(bc);
		return "";
	}

	protected void LoadJsonInitInAction() throws Exception {
		BasCross mdl = basCrossservice.findById(basCross.getCrossid());
		ArrayList<Map<String, String>> al = new ArrayList<>();
		ArrayList<Map<String, String>> alNew = new ArrayList<>();
		Map map = new HashMap();
		map.put("crossid", mdl.getCrossid());
		map.put("name", mdl.getName());
		map.put("code", mdl.getCode());
		map.put("shap", mdl.getShape());
		map.put("longtitude", mdl.getLongtitude());
		map.put("latitude", mdl.getLatitude());
		map.put("length", mdl.getLength());
		map.put("isown", mdl.getIsown() == null ? "0" : mdl.getIsown());
		map.put("ip", mdl.getIp() == null ? "" : mdl.getIp());
		map.put("fiveDirection", mdl.getFiveDirection() == null ? "" : mdl.getFiveDirection());
		map.put("niangle", mdl.getNiangle() == null ? "" : mdl.getNiangle());
		map.put("noangle", mdl.getNoangle() == null ? "" : mdl.getNoangle());
		map.put("siangle", mdl.getSiangle() == null ? "" : mdl.getSiangle());
		map.put("soangle", mdl.getSoangle() == null ? "" : mdl.getSoangle());
		map.put("eiangle", mdl.getEiangle() == null ? "" : mdl.getEiangle());
		map.put("eoangle", mdl.getEoangle() == null ? "" : mdl.getEoangle());
		map.put("wiangle", mdl.getWiangle() == null ? "" : mdl.getWiangle());
		map.put("woangle", mdl.getWoangle() == null ? "" : mdl.getWoangle());
		map.put("fiangle", mdl.getFiangle() == null ? "" : mdl.getFiangle());
		map.put("foangle", mdl.getFoangle() == null ? "" : mdl.getFoangle());
		map.put("nsaturationValue", mdl.getNsaturation() == null ? "" : mdl.getNsaturation());
		map.put("esaturationValue", mdl.getEsaturation() == null ? "" : mdl.getEsaturation());
		map.put("ssaturationValue", mdl.getSsaturation() == null ? "" : mdl.getSsaturation());
		map.put("wsaturationValue", mdl.getWsaturation() == null ? "" : mdl.getWsaturation());

		if (!mdl.getBasChannelizations().isEmpty()) {
			Iterator<BasChannelization> iterator = mdl.getBasChannelizations().iterator();

			String[] strArray = new String[10];
			boolean isNoth = true;
			boolean isSouth = true;
			boolean isEast = true;
			boolean isWest = true;
			int count = 0;
			while (iterator.hasNext()) {
				BasChannelization temp = iterator.next();
				Map m = new HashMap();
				m.put("itemid", temp.getItemid());
				m.put("direction", temp.getDirection());
				m.put("isIn", temp.getIsin());
				m.put("lanenum", temp.getLanenum() == null ? 1 : (temp.getLanenum() == 0 ? 1 : temp.getLanenum()));
				m.put("routeid", temp.getBasRoute() != null ? temp.getBasRoute().getRouteid() : "");
				m.put("inchannel", temp.getInchannel() != null ? temp.getInchannel() : "");
				m.put("lenthtocenter",
						(temp.getLenthtocenter() != null || String.valueOf(temp.getLenthtocenter()) != "")
								? temp.getLenthtocenter()
								: "10");
				m.put("isused",
						(temp.getIsused() != null || String.valueOf(temp.getIsused()) != "") ? temp.getIsused() : "1");
				strArray[count] = temp.getDirection();
				al.add(m);
				count++;
			}
			if (mdl.getShape().equals("1")) {
				if (count == 8) {
					map.put("rows", al);
					map.put("total", al.size());
				} else {
					for (Direction item : Direction.values()) {
						Map m = new HashMap();
						Map mreverse = new HashMap();
						MapAdd(m, mreverse, alNew, item);
					}
					map.put("rows", alNew);
					map.put("total", alNew.size());
				}
			} else if (mdl.getShape().equals("2")) {
				if (count == 6) {
					for (int k = 0; k < 6; k++) {
						if (strArray[k] == "7") {
							isSouth = false;
						} // north(1),east(4),south(7),west("A");
					}
					if (isSouth) {
						map.put("rows", al);
						map.put("total", al.size());
					}
				} else {
					for (Direction item : Direction.values()) {
						Map m = new HashMap();
						Map mreverse = new HashMap();
						MapAdd(m, mreverse, alNew, item);
					}
					map.put("rows", alNew);
					map.put("total", alNew.size());
				}
			} else if (mdl.getShape().equals("3")) {
				if (count == 6) {
					for (int k = 0; k < 6; k++) {
						if (strArray[k] == "1") {
							isNoth = false;
						} // north(1),east(4),south(7),west("A");
					}
					if (isNoth) {
						map.put("rows", al);
						map.put("total", al.size());
					}
				} else {
					for (Direction item : Direction.values()) {
						Map m = new HashMap();
						Map mreverse = new HashMap();
						MapAdd(m, mreverse, alNew, item);
					}
					map.put("rows", alNew);
					map.put("total", alNew.size());
				}
			} else if (mdl.getShape().equals("4")) {
				if (count == 6) {
					for (int k = 0; k < 6; k++) {
						if (strArray[k] == "4") {
							isEast = true;
						} // north(1),east(4),south(7),west("A");
					}
					if (isEast) {
						map.put("rows", al);
						map.put("total", al.size());
					}
				} else {
					for (Direction item : Direction.values()) {
						Map m = new HashMap();
						Map mreverse = new HashMap();
						MapAdd(m, mreverse, alNew, item);
					}
					map.put("rows", alNew);
					map.put("total", alNew.size());
				}
			} else if (mdl.getShape().equals("5")) {
				if (count == 6) {
					for (int k = 0; k < 6; k++) {
						if (strArray[k] == "A") {
							isWest = true;
						} // north(1),east(4),south(7),west("A");
					}
					if (isWest) {
						map.put("rows", al);
						map.put("total", al.size());
					}
				} else {
					for (Direction item : Direction.values()) {
						Map m = new HashMap();
						Map mreverse = new HashMap();
						MapAdd(m, mreverse, alNew, item);
					}
					map.put("rows", alNew);
					map.put("total", alNew.size());
				}
			} else if (mdl.getShape().equals("6")) {
				if (count == 4) {
					for (int k = 0; k < 4; k++) {
						if (strArray[k] == "1") {
							isNoth = true;
						} // north(1),east(4),south(7),west("A");
						else if (strArray[k] == "7") {
							isSouth = true;
						}
					}
					if (isNoth || isSouth) {
						map.put("rows", al);
						map.put("total", al.size());
					}
				} else {
					for (Direction item : Direction.values()) {
						Map m = new HashMap();
						Map mreverse = new HashMap();
						MapAdd(m, mreverse, alNew, item);
					}
					map.put("rows", alNew);
					map.put("total", alNew.size());
				}
			} else if (mdl.getShape().equals("7")) {
				if (count == 4) {
					for (int k = 0; k < 4; k++) {
						if (strArray[k] == "4") {
							isEast = true;
						} // north(1),east(4),south(7),west("A");
						else if (strArray[k] == "A") {
							isWest = true;
						}
					}
					if (isEast || isWest) {
						map.put("rows", al);
						map.put("total", al.size());
					}
				} else {
					for (Direction item : Direction.values()) {
						Map m = new HashMap();
						Map mreverse = new HashMap();
						MapAdd(m, mreverse, alNew, item);
					}
					map.put("rows", alNew);
					map.put("total", alNew.size());
				}
			}
			if (mdl.getShape().equals("8")) {
				if (count == 10) {
					map.put("rows", al);
					map.put("total", al.size());
				} else {
					for (Direction item : Direction.values()) {
						Map m = new HashMap();
						Map mreverse = new HashMap();
						MapAdd(m, mreverse, alNew, item);
					}
					map.put("rows", alNew);
					map.put("total", alNew.size());
				}
			}
		} else {
			basCross = mdl;
			if (basCross.getShape().equals("1")) {
				for (Direction item : Direction.values()) {
					if (!item.value.equals("F")) {
						Map m = new HashMap();
						Map mreverse = new HashMap();
						MapAdd(m, mreverse, al, item);
					}
				}
			}
			if (basCross.getShape().equals("2")) {
				for (Direction item : Direction.values()) {
					if (!item.value.equals(7) && !item.value.equals("F")) {
						Map m = new HashMap();
						Map mreverse = new HashMap();
						MapAdd(m, mreverse, al, item);
					}
				}
			}
			if (basCross.getShape().equals("3")) {
				for (Direction item : Direction.values()) {
					if (!item.value.equals(1) && !item.value.equals("F")) {
						Map m = new HashMap();
						Map mreverse = new HashMap();
						MapAdd(m, mreverse, al, item);
					}
				}
			}
			if (basCross.getShape().equals("4")) {
				for (Direction item : Direction.values()) {
					if (!item.value.equals(4) && !item.value.equals("F")) {
						Map m = new HashMap();
						Map mreverse = new HashMap();
						MapAdd(m, mreverse, al, item);
					}
				}
			}
			if (basCross.getShape().equals("5")) {
				for (Direction item : Direction.values()) {
					if (!item.value.equals("A") && !item.value.equals("F")) {
						Map m = new HashMap();
						Map mreverse = new HashMap();
						MapAdd(m, mreverse, al, item);
					}
				}
			}
			if (basCross.getShape().equals("6")) {
				for (Direction item : Direction.values()) {
					if (!item.value.equals(1) && !item.value.equals(7) && !item.value.equals("F")) {
						Map m = new HashMap();
						Map mreverse = new HashMap();
						MapAdd(m, mreverse, al, item);
					}
				}
			}
			if (basCross.getShape().equals("7")) {
				for (Direction item : Direction.values()) {
					if (!item.value.equals("A") && !item.value.equals(4) && !item.value.equals("F")) {
						Map m = new HashMap();
						Map mreverse = new HashMap();
						MapAdd(m, mreverse, al, item);

					}
				}
			}
			if (basCross.getShape().equals("8")) {
				for (Direction item : Direction.values()) {
					Map m = new HashMap();
					Map mreverse = new HashMap();
					MapAdd(m, mreverse, al, item);
				}
			}
			map.put("rows", al);
			map.put("total", al.size());
		}
//		resultObj = JSONObject.fromObject(map);
//		System.out.println(resultObj.toString());
//		setResultObj(resultObj);
	}

	public String IsUnique() throws Exception {
		String sql = "select * from bas_cross where crossid <>? and name=? and isactive = '1' ";
		List<Object> params = new ArrayList<>();
		params.add(Integer.valueOf(this.basCross.getCrossid() == null ? 0 : this.basCross.getCrossid().intValue()));
		params.add(this.basCross.getName());

		String unique = new CommonService().isunique(sql, params) ? "1" : "0";
		Map map = new HashMap();
		map.put("unique", unique);

//		this.resultObj = JSONObject.fromObject(map);
//		setResultObj(this.resultObj);
		return "ok";
	}

	public String GetCrossControlInfo() throws Exception {
		ArrayList<Object> al = new ArrayList<>();
		Map map = new HashMap();

		ArrayList<Object> params = new ArrayList<>();
		params.add(ServletActionContext.getRequest().getSession().getAttribute("username"));
		params.add(ServletActionContext.getRequest().getParameter("SIGID"));

		String sql = "select distinct a.crossid, a.name, a.code, a.shape, a.longtitude,a.latitude,a.length,b.isown, a.ip, b.sigid, b.code, b.mac, b.ip as signalip from bas_cross a join signal b on a.crossid = b.crossid, pub_user u where a.isactive = 1 and b.isactive = 1 and u.loginname=? and b.sigid=?";
		List arrlist = new CommonService().execSQLQuery(sql, params);
		List noownDetail = GetNoOwnCrossInfo();
		List ownDetail = GetOwnCrossInfo();

		String nl = "0", ns = "0", nr = "0", nm = "0", nb = "0";
		String el = "0", es = "0", er = "0", em = "0", eb = "0";
		String sl = "0", ss = "0", sr = "0", sm = "0", sb = "0";
		String wl = "0", ws = "0", wr = "0", wm = "0", wb = "0";

		for (int i = 0; i < arrlist.size(); i++) {
			Object[] obj = (Object[]) arrlist.get(i);
			if (obj[12] == null)
				continue;
			if (obj[12] == "")
				continue;
			Map m = new HashMap();
			m.put("crossid", String.valueOf(obj[0]));
			m.put("name", String.valueOf(obj[1]));
			m.put("code", obj[2] == null ? "" : String.valueOf(obj[2]));
			m.put("shape", obj[3] == null ? "" : String.valueOf(obj[3]));
			m.put("longtitude", obj[4] == null ? "" : String.valueOf(obj[4]));
			m.put("latitude", obj[5] == null ? "" : String.valueOf(obj[5]));
			m.put("length", obj[6] == null ? "" : String.valueOf(obj[6]));
			m.put("sigid", String.valueOf(obj[9]));
			m.put("mac", obj[11] == null ? "" : String.valueOf(obj[11]));
			m.put("ip", obj[12] == null ? "" : String.valueOf(obj[12]));
			// m.put("isown", String.valueOf(obj[7]).equals("0") ? "0" : (obj[7] == null ?
			// "0" :"1"));
			int beown = String.valueOf(obj[7]).equals("0") ? 0 : (obj[7] == null ? 0 : 1);

			nl = "0";
			ns = "0";
			nr = "0";
			nm = "0";
			nb = "0";
			el = "0";
			es = "0";
			er = "0";
			em = "0";
			eb = "0";
			sl = "0";
			ss = "0";
			sr = "0";
			sm = "0";
			sb = "0";
			wl = "0";
			ws = "0";
			wr = "0";
			wm = "0";
			wb = "0";

			String direction = "1";
			String inchannel = " ";
			if (beown == 1) {
				for (int i2 = 0; i2 < ownDetail.size(); i2++) {
					Object[] obj2 = (Object[]) ownDetail.get(i2);
					if (String.valueOf(obj2[2]).equals(String.valueOf(obj[0]))) {
						if ((String.valueOf(obj2[0]).equals("1")) || (String.valueOf(obj2[0]).equals("2"))) {
							ns = String.valueOf(obj2[1]).endsWith("1") ? "1" : ns;
							nl = String.valueOf(obj2[1]).endsWith("2") ? "1" : nl;
							nr = String.valueOf(obj2[1]).endsWith("3") ? "1" : nr;
							nm = String.valueOf(obj2[1]).endsWith("4") ? "1" : nm;
							nb = String.valueOf(obj2[1]).endsWith("5") ? "1" : nb;
						}
						if ((String.valueOf(obj2[0]).equals("4")) || (String.valueOf(obj2[0]).equals("5"))) {
							es = String.valueOf(obj2[1]).endsWith("1") ? "1" : es;
							el = String.valueOf(obj2[1]).endsWith("2") ? "1" : el;
							er = String.valueOf(obj2[1]).endsWith("3") ? "1" : er;
							em = String.valueOf(obj2[1]).endsWith("4") ? "1" : em;
							eb = String.valueOf(obj2[1]).endsWith("5") ? "1" : eb;
						}
						if ((String.valueOf(obj2[0]).equals("7")) || (String.valueOf(obj2[0]).equals("8"))) {
							ss = String.valueOf(obj2[1]).endsWith("1") ? "1" : ss;
							sl = String.valueOf(obj2[1]).endsWith("2") ? "1" : sl;
							sr = String.valueOf(obj2[1]).endsWith("3") ? "1" : sr;
							sm = String.valueOf(obj2[1]).endsWith("4") ? "1" : sm;
							sb = String.valueOf(obj2[1]).endsWith("5") ? "1" : sb;
						}
						if ((String.valueOf(obj2[0]).equals("A")) || (String.valueOf(obj2[0]).equals("B"))) {
							ws = String.valueOf(obj2[1]).endsWith("1") ? "1" : ws;
							wl = String.valueOf(obj2[1]).endsWith("2") ? "1" : wl;
							wr = String.valueOf(obj2[1]).endsWith("3") ? "1" : wr;
							wm = String.valueOf(obj2[1]).endsWith("4") ? "1" : wm;
							wb = String.valueOf(obj2[1]).endsWith("5") ? "1" : wb;
						}
					}
				}
			} else {
				for (int i2 = 0; i2 < noownDetail.size(); i2++) {
					Object[] obj2 = (Object[]) noownDetail.get(i2);
					if (String.valueOf(obj2[2]).equals(String.valueOf(obj[0]))) {
						if ((String.valueOf(obj2[0]).equals("1")) || (String.valueOf(obj2[0]).equals("2"))) // North
						{
							ns = String.valueOf(obj2[1]).endsWith("1") ? "1" : ns;
							nl = String.valueOf(obj2[1]).endsWith("2") ? "1" : nl;
							nr = String.valueOf(obj2[1]).endsWith("3") ? "1" : nr;
							nm = String.valueOf(obj2[1]).endsWith("4") ? "1" : nm;
							nb = String.valueOf(obj2[1]).endsWith("5") ? "1" : nb;
						}
						if ((String.valueOf(obj2[0]).equals("4")) || (String.valueOf(obj2[0]).equals("5"))) {
							es = String.valueOf(obj2[1]).endsWith("1") ? "1" : es;
							el = String.valueOf(obj2[1]).endsWith("2") ? "1" : el;
							er = String.valueOf(obj2[1]).endsWith("3") ? "1" : er;
							em = String.valueOf(obj2[1]).endsWith("4") ? "1" : em;
							eb = String.valueOf(obj2[1]).endsWith("5") ? "1" : eb;
						}
						if ((String.valueOf(obj2[0]).equals("7")) || (String.valueOf(obj2[0]).equals("8"))) {
							ss = String.valueOf(obj2[1]).endsWith("1") ? "1" : ss;
							sl = String.valueOf(obj2[1]).endsWith("2") ? "1" : sl;
							sr = String.valueOf(obj2[1]).endsWith("3") ? "1" : sr;
							sm = String.valueOf(obj2[1]).endsWith("4") ? "1" : sm;
							sb = String.valueOf(obj2[1]).endsWith("5") ? "1" : sb;
						}
						if ((String.valueOf(obj2[0]).equals("A")) || (String.valueOf(obj2[0]).equals("B"))) {
							ws = String.valueOf(obj2[1]).endsWith("1") ? "1" : ws;
							wl = String.valueOf(obj2[1]).endsWith("2") ? "1" : wl;
							wr = String.valueOf(obj2[1]).endsWith("3") ? "1" : wr;
							wm = String.valueOf(obj2[1]).endsWith("4") ? "1" : wm;
							wb = String.valueOf(obj2[1]).endsWith("5") ? "1" : wb;
						}
					}
				}
			}
			m.put("nl", nl);
			m.put("ns", ns);
			m.put("nr", nr);
			m.put("nm", nm);
			m.put("nb", nb);
			m.put("el", el);
			m.put("es", es);
			m.put("er", er);
			m.put("em", em);
			m.put("eb", eb);
			m.put("sl", sl);
			m.put("ss", ss);
			m.put("sr", sr);
			m.put("sm", sm);
			m.put("sb", sb);
			m.put("wl", wl);
			m.put("ws", ws);
			m.put("wr", wr);
			m.put("wm", wm);
			m.put("wb", wb);

			al.add(m);
		}
		map.put("total", Integer.valueOf(arrlist.size()));
		map.put("rows", al);

//		this.resultObj = JSONObject.fromObject(map);
//		System.out.println(this.resultObj.toString());
//		setResultObj(this.resultObj);
		return "";
	}

	private List<Object[]> GetNoOwnCrossInfo() throws Exception {
		String sql = "select  a.direction, a.lights, c.crossid from Signallights a left join signal b on a.sigid= b.sigid  join bas_cross c on c.crossid= b.crossid where b.isactive = 1 and a.available = 1";
		return new CommonService().execSQLQuery(sql, null);
	}

	private List<Object[]> GetOwnCrossInfo() throws Exception {
		String sql = "select  a.direction, a.lights, c.crossid from Signallights a left join signal b on a.sigid= b.sigid  join bas_cross c on c.crossid= b.crossid where b.isactive = 1 and nvl(c.isown,0) = 1 and a.available = 1";
		return new CommonService().execSQLQuery(sql, null);
	}

	protected void MapAdd(Map m, Map mreverse, ArrayList<Map<String, String>> al, Direction item) {
		m.put("itemid", "");
		m.put("direction", item.value);
		m.put("isIn", Integer.valueOf(1));
		m.put("lanenum", Integer.valueOf(0));
		m.put("routeid", "");
		m.put("inchannel", "");
		m.put("isused", "1");
		m.put("lenthtocenter", "10");
		al.add(m);

		mreverse.put("itemid", "");
		mreverse.put("direction", item.value);
		mreverse.put("isIn", Integer.valueOf(0));
		mreverse.put("lanenum", Integer.valueOf(0));
		mreverse.put("routeid", "");
		mreverse.put("inchannel", "");
		mreverse.put("isused", "1");
		mreverse.put("lenthtocenter", "10");
		al.add(mreverse);
	}

	public String SetRouteLated() throws Exception {
		BasCross crossmdl = this.basCrossservice.findById(this.basCross.getCrossid());

		// this.resultObj = JSONObject.fromObject(getJsonObjects());
		Map map = new HashMap();
//			for (Iterator iter = this.resultObj.keys(); iter.hasNext();) {
//				String key = (String) iter.next();
//				map.put(key, this.resultObj.get(key));
//			}

		JSONArray array = new JSONArray(); // JSONArray.fromObject(map.get("channelization").toString());
		Set cset = new HashSet(0);
		for (Iterator iter = array.iterator(); iter.hasNext();) {
			JSONObject jsonObject = (JSONObject) iter.next();
			BasChannelization channelization = new BasChannelization();
			channelization.setBasCross(crossmdl);
			if (!jsonObject.getString("routeid").isEmpty()) {
				channelization
						.setBasRoute(this.routeService.findById(Integer.valueOf(jsonObject.getString("routeid"))));
			}
			channelization.setDirection(jsonObject.getString("direction"));
			channelization.setInchannel(jsonObject.getString("inchannel"));
			channelization.setIsin(Integer.valueOf(jsonObject.getIntValue("isin")));
			if (!jsonObject.getString("itemid").isEmpty()) {
				channelization.setItemid(jsonObject.getIntValue("itemid"));
			}
			channelization.setLanenum(Integer.valueOf(jsonObject.getIntValue("lanenum")));
			if (!jsonObject.getString("lenthtocenter").isEmpty()) {
				channelization.setLenthtocenter(Double.valueOf(jsonObject.getDouble("lenthtocenter")));
			}
			channelization.setIsused(jsonObject.getString("isused"));
			cset.add(channelization);
		}
		crossmdl.setBasChannelizations(cset);

		this.basCrossservice.Update(crossmdl);
		List<Object> params = new ArrayList<>();
		params.add(crossmdl.getCrossid());
		CommonService cs = new CommonService();

		String sql = "";
		sql = " update BAS_Channelization  set routeid=null where crossid =? and IsUsed='0'";
		cs.ExecuteSQLParams(sql, params);

		sql = " update BAS_ROUTE   set InCrossid= null, INDIRECTION = null   ";
		sql = sql + " where exists(  ";
		sql = sql + "   select a.routeid   ";
		sql = sql + "   from  BAS_ROUTE a  ";
		sql = sql + "   join BAS_CHANNELIZATION b on a.incrossid = b.crossid and a.indirection = b.direction   ";
		sql = sql + "   where b.crossid = ? and b.isused = '0'  ";
		sql = sql + " )";
		cs.ExecuteSQLParams(sql, params);

		sql = " update BAS_ROUTE   set outcrossid= null, outdirection = null   ";
		sql = sql + " where exists(  ";
		sql = sql + "   select a.routeid   ";
		sql = sql + "   from  BAS_ROUTE a  ";
		sql = sql + "   join BAS_CHANNELIZATION b on a.outcrossid = b.crossid and a.outdirection = b.direction   ";
		sql = sql + "   where b.crossid = ? and b.isused = '0'  ";
		sql = sql + " )";
		cs.ExecuteSQLParams(sql, params);

		return "";
	}

	protected void LoadJsonListInAction() throws Exception {
		List arrlist = this.basCrossservice.findAll();
		ArrayList<Map> al = new ArrayList<>();
		Map map = new HashMap();
		for (int i = 0; i < arrlist.size(); i++) {
			Map m = new HashMap();
			m.put("crossid", ((BasCross) arrlist.get(i)).getCrossid());
			m.put("name", ((BasCross) arrlist.get(i)).getName());
			m.put("code", ((BasCross) arrlist.get(i)).getCode());
			m.put("shap", ((BasCross) arrlist.get(i)).getShape());
			m.put("longtitude", ((BasCross) arrlist.get(i)).getLongtitude());
			m.put("latitude", ((BasCross) arrlist.get(i)).getLatitude());
			m.put("length", ((BasCross) arrlist.get(i)).getLength());
			m.put("isown",
					((BasCross) arrlist.get(i)).getIsown() == null ? "0" : ((BasCross) arrlist.get(i)).getIsown());
			m.put("isActive", ((BasCross) arrlist.get(i)).getIsActive() == null ? "0"
					: ((BasCross) arrlist.get(i)).getIsActive());
			m.put("ip", ((BasCross) arrlist.get(i)).getIp() == null ? "" : ((BasCross) arrlist.get(i)).getIp());
			al.add(m);
		}
		map.put("total", Integer.valueOf(arrlist.size()));
		// Collections.sort(al, new OrderByCrossName());
		Collections.sort(al, new OrderByCrossCode());
		map.put("rows", al);

//		this.resultObj = JSONObject.fromObject(map);
//		System.out.println(this.resultObj.toString());
//		setResultObj(this.resultObj);
	}

	public String GetCrossByidForMap() throws Exception {
		String id = "";// GetParameter("id");
		String connectstatus = "";// GetParameter("connectstatus");

		String sql = "select crossid,name,shape,code,longtitude,latitude,length from bas_cross where isactive = '1' ";
		List<Object> params = new ArrayList<>();
		params.add(id);
		List arrlist = new CommonService().execSQLQuery(sql, null);

		Map m = new HashMap();
		if (CollectionUtils.isNotEmpty(arrlist)) {
			Object[] obj = (Object[]) arrlist.get(0);
			m.put("crossid", String.valueOf(obj[0]));
			m.put("name", String.valueOf(obj[1]));
			m.put("shap", String.valueOf(obj[2]));
			m.put("code", String.valueOf(obj[3]));
			m.put("longtitude", String.valueOf(obj[4]));
			m.put("latitude", String.valueOf(obj[5]));
			m.put("length", String.valueOf(obj[6]));
			m.put("connectstatus", connectstatus == null ? "" : connectstatus);
		}
//		this.resultObj = JSONObject.fromObject(m);
//		System.out.println(this.resultObj.toString());
//		setResultObj(this.resultObj);
		return "ok";
	}

	public String LoadJsonListForMap() throws Exception {
		String sql = "select crossid,name,shape,code,longtitude,latitude,length from bas_cross where isactive = '1' ";
		List arrlist = new CommonService().execSQLQuery(sql, null);
		ArrayList<Object> al = new ArrayList<>();
		Map map = new HashMap();
		for (int i = 0; i < arrlist.size(); i++) {
			Map m = new HashMap();
			Object[] obj = (Object[]) arrlist.get(i);
			m.put("crossid", String.valueOf(obj[0]));
			m.put("name", String.valueOf(obj[1]));
			m.put("shap", String.valueOf(obj[2]));
			m.put("code", String.valueOf(obj[3]));
			m.put("longtitude", String.valueOf(obj[4]));
			m.put("latitude", String.valueOf(obj[5]));
			m.put("length", String.valueOf(obj[6]));

			al.add(m);
		}
		map.put("total", Integer.valueOf(arrlist.size()));
		map.put("rows", al);

//		this.resultObj = JSONObject.fromObject(map);
//		System.out.println(this.resultObj.toString());
//		setResultObj(this.resultObj);
		return "ok";
	}

	public String GetJsonDataForCombox() throws Exception {
		List arrlist = this.basCrossservice.findAll();
		ArrayList<Object> al = new ArrayList<>();
		for (int i = 0; i < arrlist.size(); i++) {
			Map m = new HashMap();
			m.put("crossid", ((BasCross) arrlist.get(i)).getCrossid());
			m.put("name", ((BasCross) arrlist.get(i)).getName());
			m.put("code", ((BasCross) arrlist.get(i)).getCode());
			m.put("shap", ((BasCross) arrlist.get(i)).getShape());
			m.put("longtitude", ((BasCross) arrlist.get(i)).getLongtitude());
			m.put("latitude", ((BasCross) arrlist.get(i)).getLatitude());
			m.put("length", ((BasCross) arrlist.get(i)).getLength());
			al.add(m);
		}
//		this.resultArray = JSONArray.fromObject(al);
//		System.out.println(this.resultArray.toString());
//		setResultArray(this.resultArray);
		return "";
	}

	public String findCrossByIndex(int index) throws Exception {
		try {
			List arrlist = this.basCrossservice.findAll();
			if (index < arrlist.size()) {
				return ((BasCross) arrlist.get(index)).getName();
			}
		} catch (Exception e) {

		}
		return "";
	}

	public String LoadJsonWithSignal() throws Exception {
		ArrayList<Object> params = new ArrayList<>();
		// System.out.println("LoadJsonWithSignal Action");
		params.add(ServletActionContext.getRequest().getSession().getAttribute("username"));
		// String sql = "select a.crossid,
		// a.name,a.code,a.shape,a.longtitude,a.latitude, a.length,b.sigid, b.code as
		// scode, b.mac, b.ip as signalip from bas_cross a join signal b on a.crossid =
		// b.crossid join bas_regionandcross r on a.crossid = r.crossid join bas_region
		// c on r.id = c.id where a.isactive = 1 and b.isactive = 1 and c.id in(select
		// a.id from pub_userandactor ua,pub_user u,pub_actorandarea a where ua.id=u.id
		// and ua.actor_id=a.actor_id and u.loginname=?) order by a.name";
		// String sql = "select a.crossid,
		// a.name,a.code,a.shape,a.longtitude,a.latitude, a.length,b.sigid, b.code as
		// scode, b.mac, b.ip as signalip from bas_cross a join signal b on a.crossid =
		// b.crossid join bas_regionandcross r on a.crossid = r.crossid join bas_region
		// c on r.id = c.id where a.isactive = 1 and c.id in(select a.id from
		// pub_userandactor ua,pub_user u,pub_actorandarea a where ua.id=u.id and
		// ua.actor_id=a.actor_id and u.loginname=?) order by a.name";
		// String sql = "select a.crossid,
		// a.name,a.code,a.shape,a.longtitude,a.latitude, a.length,b.sigid, b.code as
		// scode, b.mac, b.ip as signalip from bas_cross a join signal b on a.crossid =
		// b.crossid join bas_regionandcross r on a.crossid = r.crossid join bas_region
		// c on r.id = c.id, pub_user u where a.isactive = 1 and u.loginname=? order by
		// a.name";
		String sql = "select distinct a.crossid, a.name,a.code,a.shape,a.longtitude,a.latitude, a.length,b.sigid, b.code as scode, b.mac, b.ip as signalip, b.readtimestr from bas_cross a join signal b on a.crossid = b.crossid join bas_regionandcross r on a.crossid = r.crossid join bas_region c on r.id = c.id, pub_user u where a.isactive = 1 and u.loginname=? order by a.name";
		List arrlist = new CommonService().execSQLQuery(sql, params);
		// System.out.println("LoadJsonWithSignal Action2");
		ArrayList<Map> al = new ArrayList<>();
		Map map = new HashMap();
		for (int i = 0; i < arrlist.size(); i++) {
			Object[] obj = (Object[]) arrlist.get(i);
			Map m = new HashMap();
			m.put("crossid", obj[0] == null ? "" : String.valueOf(obj[0]));
			m.put("name", obj[1] == null ? "" : String.valueOf(obj[1]));
			m.put("code", obj[2] == null ? "" : String.valueOf(obj[2]));
			m.put("shap", obj[3] == null ? "" : String.valueOf(obj[3]));
			m.put("longtitude", obj[4] == null ? "" : String.valueOf(obj[4]));
			m.put("latitude", obj[5] == null ? "" : String.valueOf(obj[5]));
			m.put("length", obj[6] == null ? "" : String.valueOf(obj[6]));
			m.put("sigid", obj[7] == null ? "" : String.valueOf(obj[7]));
			m.put("scode", obj[8] == null ? "" : String.valueOf(obj[8]));
			m.put("mac", obj[9] == null ? "" : String.valueOf(obj[9]));
			m.put("ip", obj[10] == null ? "" : String.valueOf(obj[10]));
			m.put("readtimestr", String.valueOf(obj[11]));
			m.put("own", 1);
			if (UtilTool.pingServer(obj[10] == null ? "" : String.valueOf(obj[10]), 100)) {
				m.put("isOnline", 1);
			} else {
				m.put("isOnline", 0);
			}
			al.add(m);
		}
		// System.out.println("LoadJsonWithSignal Action3");
		map.put("total", Integer.valueOf(arrlist.size()));
		// Collections.sort(al, new OrderByCrossName());
		Collections.sort(al, new OrderByCrossCode());
		map.put("rows", al);

//		this.resultObj = JSONObject.fromObject(map);
//		System.out.println(this.resultObj.toString());
//		setResultObj(this.resultObj);
		return "";
	}

	public String LoadJsonWithSignalSql() throws Exception {
		ArrayList<Object> params = new ArrayList<>();
		params.add(ServletActionContext.getRequest().getSession().getAttribute("username"));
		// String sql = "select distinct a.crossid,
		// a.name,a.code,a.shape,a.longtitude,a.latitude, a.length,b.sigid, b.code as
		// scode, b.mac, b.ip as signalip from bas_cross a join signal b on a.crossid =
		// b.crossid join bas_regionandcross r on a.crossid = r.crossid join bas_region
		// c on r.id = c.id where a.isactive = 1 and b.isactive = 1 and c.id in(select
		// a.id from pub_userandactor ua,pub_user u,pub_actorandarea a where ua.id=u.id
		// and ua.actor_id=a.actor_id and u.loginname=?) order by a.name";
		// String sql = "select distinct a.crossid,
		// a.name,a.code,a.shape,a.longtitude,a.latitude, a.length,b.sigid, b.code as
		// scode, b.mac, b.ip as signalip from bas_cross a join signal b on a.crossid =
		// b.crossid join bas_regionandcross r on a.crossid = r.crossid join bas_region
		// c on r.id = c.id, pub_user u where a.isactive = 1 and b.isactive = 1 and
		// u.loginname=? order by a.name";
		String sql = "select distinct a.crossid, a.name,a.code,a.shape,a.longtitude,a.latitude, a.length,b.sigid, b.code as scode, b.mac, b.ip as signalip from bas_cross a join signal b on a.crossid = b.crossid, pub_user u where a.isactive = 1 and b.isactive = 1 and u.loginname=? order by a.name";
		List arrlist = new CommonService().execSQLQuery(sql, params);
		ArrayList<Map> al = new ArrayList<>();
		Map map = new HashMap();
		for (int i = 0; i < arrlist.size(); i++) {
			Object[] obj = (Object[]) arrlist.get(i);

			Map m = new HashMap();
			m.put("crossid", obj[0] == null ? "" : String.valueOf(obj[0]));
			m.put("name", obj[1] == null ? "" : String.valueOf(obj[1]));
			m.put("code", obj[2] == null ? "" : String.valueOf(obj[2]));
			m.put("shap", obj[3] == null ? "" : String.valueOf(obj[3]));
			m.put("longtitude", obj[4] == null ? "" : String.valueOf(obj[4]));
			m.put("latitude", obj[5] == null ? "" : String.valueOf(obj[5]));
			m.put("length", obj[6] == null ? "" : String.valueOf(obj[6]));
			m.put("sigid", obj[7] == null ? "" : String.valueOf(obj[7]));
			m.put("scode", obj[8] == null ? "" : String.valueOf(obj[8]));
			m.put("mac", obj[9] == null ? "" : String.valueOf(obj[9]));
			m.put("ip", obj[10] == null ? "" : String.valueOf(obj[10]));

			al.add(m);
		}
		map.put("total", Integer.valueOf(arrlist.size()));
		// Collections.sort(al, new OrderByCrossName());
		Collections.sort(al, new OrderByCrossCode());
		map.put("rows", al);

//		this.resultObj = JSONObject.fromObject(map);
//		//System.out.println(this.resultObj.toString());
//		setResultObj(this.resultObj);
		return "ok";// this.JSONLOADLISTMESSAGE
	}

	public static Date strToDateLong(String strDate) {
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		ParsePosition pos = new ParsePosition(0);
		Date strtodate = formatter.parse(strDate, pos);
		return strtodate;
	}

	public String LoadJsonWithsbAndownSignal() throws Exception {
		ArrayList<Map> al = new ArrayList<>();
		Map map = new HashMap();
		int own = 0;
		System.out.println("LoadJsonWithsbAndownSignal enter");
		ArrayList<Object> params = new ArrayList<>();
		params.add(ServletActionContext.getRequest().getSession().getAttribute("username"));

		// String sql = "select a.crossid, a.name, a.code, a.shape,
		// a.longtitude,a.latitude,a.length,a.isown, a.ip, b.sigid, b.code, b.mac, b.ip
		// as signalip from bas_cross a join signal b on a.crossid = b.crossid join
		// bas_regionandcross r on a.crossid = r.crossid join bas_region c on r.id =
		// c.id where a.isactive = 1 and b.isactive = 1 and c.id in(select a.id from
		// pub_userandactor ua,pub_user u,pub_actorandarea a where ua.id=u.id and
		// ua.actor_id=a.actor_id and u.loginname=?) order by a.name";
		// String sql = "select a.crossid, a.name, a.code, a.shape,
		// a.longtitude,a.latitude,a.length,a.isown, a.ip, b.sigid, b.code, b.mac, b.ip
		// as signalip from bas_cross a join signal b on a.crossid = b.crossid join
		// bas_regionandcross r on a.crossid = r.crossid join bas_region c on r.id =
		// c.id, pub_user u where a.isactive = 1 and b.isactive = 1 and u.loginname=?
		// order by a.name";
		// String sql = "select distinct a.crossid, a.name, a.code, a.shape,
		// a.longtitude,a.latitude,a.length,a.isown, a.ip, b.sigid, b.code, b.mac, b.ip
		// as signalip from bas_cross a join signal b on a.crossid = b.crossid join
		// bas_regionandcross r on a.crossid = r.crossid join bas_region c on r.id =
		// c.id, pub_user u where a.isactive = 1 and b.isactive = 1 and u.loginname=?
		// order by a.name";
		// String sql = "select distinct a.crossid, a.name, a.code, a.shape,
		// a.longtitude,a.latitude,a.length,b.isown, a.ip, b.sigid, b.code, b.mac, b.ip
		// as signalip, b.ntcip from bas_cross a join signal b on a.crossid = b.crossid,
		// pub_user u where a.isactive = 1 and b.isactive = 1 and u.loginname=? order by
		// a.name";
		String sql = "select distinct a.crossid, a.name, a.code, a.shape, a.longtitude,a.latitude,a.length,a.isown, a.ip, b.sigid, b.code, b.mac, b.ip as signalip, b.ntcip, c.name as regionname, c.id as regionid, b.readtimestr, b.mac2, b.ip2 from bas_cross a join signal b on a.crossid = b.crossid join bas_regionandcross r on a.crossid = r.crossid join bas_region c on r.id = c.id, pub_user u where a.isactive = 1 and b.isactive = 1 and c.id in (select a.id from pub_userandactor ua,pub_user u,pub_actorandarea a where ua.id=u.id and ua.actor_id=a.actor_id and u.loginname=?) order by a.name";
		System.out.println("LoadJsonWithsbAndownSignal query username="
				+ ServletActionContext.getRequest().getSession().getAttribute("username"));
		List arrlist = new CommonService().execSQLQuery(sql, params);
		List noownDetail = GetNoOwnCrossInfo();
		List ownDetail = GetOwnCrossInfo();
		signalstatus SignalStatus = new signalstatus();// System.out.println("LoadJsonWithsbAndownSignal ok");
		String nl = "0";
		String el = "0";
		String sl = "0";
		String wl = "0";
		String ns = "0";
		String es = "0";
		String ss = "0";
		String ws = "0";// System.out.println("LoadJsonWithsbAndownSignal size="+arrlist.size());
		for (int i = 0; i < arrlist.size(); i++) {
			Object[] obj = (Object[]) arrlist.get(i);
			// System.out.println("obj[13]="+obj.length);
			if (obj[12] == null)
				continue;
			if (obj[12] == "")
				continue;
			// if(obj[13]==null)continue;
			Map m = new HashMap();
			m.put("crossid", String.valueOf(obj[0]));
			m.put("name", String.valueOf(obj[1]));
			m.put("code", obj[2] == null ? "" : String.valueOf(obj[2]));
			m.put("shap", obj[3] == null ? "" : String.valueOf(obj[3]));
			m.put("longtitude", obj[4] == null ? "" : String.valueOf(obj[4]));
			m.put("latitude", obj[5] == null ? "" : String.valueOf(obj[5]));
			m.put("length", obj[6] == null ? "" : String.valueOf(obj[6]));
			own = String.valueOf(obj[7]).equals("0") ? 0 : (obj[7] == null ? 0 : 1);
			if (obj[13] == null) {
				m.put("own", "未知");
				m.put("isown", "10");
			} else if (String.valueOf(obj[13]).equals("3")) {
				m.put("own", "智能联网");
				m.put("isown", "0");
			} else if (String.valueOf(obj[13]).equals("4")) {
				m.put("own", "智能控制");
				m.put("isown", "0");
			} else if (String.valueOf(obj[13]).equals("5")) {
				m.put("own", "骏码");
				m.put("isown", "2");
			} else if (String.valueOf(obj[13]).equals("6")) {
				m.put("own", "杰瑞2007");
				m.put("isown", "2");
			} else {
				m.put("own", "大数据控制");
				m.put("isown", "1");
			}
			// m.put("own", String.valueOf(obj[7]).equals("0") ? "智能联网" : (obj[7] == null ?
			// "智能联网" :"大数据控制"));
			m.put("sigid", String.valueOf(obj[9]));
			m.put("scode", obj[10] == null ? "" : String.valueOf(obj[10]));
			m.put("mac", obj[11] == null ? "" : String.valueOf(obj[11]));
			m.put("ip", obj[12] == null ? "" : String.valueOf(obj[12]));
			m.put("crossidExt", obj[8] == null ? "" : String.valueOf(obj[8]));
			m.put("region", obj[14] == null ? "" : String.valueOf(obj[14]));
			m.put("regionid", obj[15] == null ? "" : String.valueOf(obj[15]));
			m.put("readtimestr", obj[16] == null ? "" : String.valueOf(obj[16]));
			m.put("sig4GId", obj[17] == null ? "" : String.valueOf(obj[17]));
			m.put("sig4GIp", obj[18] == null ? "" : String.valueOf(obj[18]));
			m.put("isOnline", 0);
			m.put("is4GOnline", "0");
			m.put("remoteip", "");

//                        if(obj[12] == null);
//                        else{
//                                try{
//                                        int index =  signalstatus.getIndexByIP(String.valueOf(obj[12]));
//                                        if(index==-1);
//                                        else{
//                                                m.put("isOnline",signalstatus.signalstatuslist.get(index).getStatus());
//                                                m.put("remoteip",signalstatus.signalstatuslist.get(index).getRemoteIP());
//                                                m.put("is4GOnline", signalstatus.signalstatuslist.get(index).getStatus4G());
//                                        }
//                                }catch(Exception e){
//                                        System.out.println(e.toString());
//                                }
//                        }
			nl = "0";
			el = "0";
			sl = "0";
			wl = "0";
			ns = "0";
			es = "0";
			ss = "0";
			ws = "0";
			// allowchannels="0";
			// String direction = "1";
			// String inchannel = " ";
			for (int i2 = 0; i2 < ownDetail.size(); i2++) {
				Object[] obj2 = (Object[]) ownDetail.get(i2);
				if (String.valueOf(obj2[2]).equals(String.valueOf(obj[0]))) {
					// allowchannels
					if ((String.valueOf(obj2[0]).equals("1")) || (String.valueOf(obj2[0]).equals("2"))) {
						ns = String.valueOf(obj2[1]).endsWith("1") ? "1" : ns;
						nl = String.valueOf(obj2[1]).endsWith("2") ? "1" : nl;
					}
					if ((String.valueOf(obj2[0]).equals("4")) || (String.valueOf(obj2[0]).equals("5"))) {
						es = String.valueOf(obj2[1]).toString().endsWith("1") ? "1" : es;
						el = String.valueOf(obj2[1]).toString().endsWith("2") ? "1" : el;
					}
					if ((String.valueOf(obj2[0]).equals("7")) || (String.valueOf(obj2[0]).equals("8"))) {
						ss = String.valueOf(obj2[1]).toString().endsWith("1") ? "1" : ss;
						sl = String.valueOf(obj2[1]).toString().endsWith("2") ? "1" : sl;
					}
					if ((String.valueOf(obj2[0]).equals("A")) || (String.valueOf(obj2[0]).equals("B"))) {
						ws = String.valueOf(obj2[1]).toString().endsWith("1") ? "1" : ws;
						wl = String.valueOf(obj2[1]).toString().endsWith("2") ? "1" : wl;
					}
				}
			}
			m.put("nl", nl);
			m.put("el", el);
			m.put("sl", sl);
			m.put("wl", wl);
			m.put("ns", ns);
			m.put("es", es);
			m.put("ss", ss);
			m.put("ws", ws);
			al.add(m);
		} // System.out.println("LoadJsonWithsbAndownSignal sort");
		Collections.sort(al, new OrderByCrossCode());
		map.put("total", Integer.valueOf(al.size()));
		map.put("rows", al);
//                this.resultObj = JSONObject.fromObject(map);
//                setResultObj(this.resultObj);
		return "";
	}

	public String LoadJsonWithsbAndownSignalAll() throws Exception {
		ArrayList<Map> al = new ArrayList<>();
		Map map = new HashMap();
		int own = 0;
		ArrayList<Object> params = new ArrayList<>();
		params.add(ServletActionContext.getRequest().getSession().getAttribute("username"));
		// String sql = "select a.crossid, a.name, a.code, a.shape,
		// a.longtitude,a.latitude,a.length,a.isown, a.ip, b.sigid, b.code, b.mac, b.ip
		// as signalip from bas_cross a join signal b on a.crossid = b.crossid join
		// bas_regionandcross r on a.crossid = r.crossid join bas_region c on r.id =
		// c.id where a.isactive = 1 and b.isactive = 1 and c.id in(select a.id from
		// pub_userandactor ua,pub_user u,pub_actorandarea a where ua.id=u.id and
		// ua.actor_id=a.actor_id and u.loginname=?) order by a.name";
		// String sql = "select a.crossid, a.name, a.code, a.shape,
		// a.longtitude,a.latitude,a.length,a.isown, a.ip, b.sigid, b.code, b.mac, b.ip
		// as signalip from bas_cross a join signal b on a.crossid = b.crossid join
		// bas_regionandcross r on a.crossid = r.crossid join bas_region c on r.id =
		// c.id, pub_user u where a.isactive = 1 and b.isactive = 1 and u.loginname=?
		// order by a.name";
		// String sql = "select distinct a.crossid, a.name, a.code, a.shape,
		// a.longtitude,a.latitude,a.length,a.isown, a.ip, b.sigid, b.code, b.mac, b.ip
		// as signalip from bas_cross a join signal b on a.crossid = b.crossid join
		// bas_regionandcross r on a.crossid = r.crossid join bas_region c on r.id =
		// c.id, pub_user u where a.isactive = 1 and b.isactive = 1 and u.loginname=?
		// order by a.name";
		String sql = "select distinct a.crossid, a.name, a.code, a.shape, a.longtitude,a.latitude,a.length,b.isown, a.ip, b.sigid, b.code, b.mac, b.ip as signalip, b.ntcip from bas_cross a join signal b on a.crossid = b.crossid, pub_user u where a.isactive = 1 and b.isactive = 1 and u.loginname=? order by a.name";
		// String sql = "select distinct a.crossid, a.name, a.code, a.shape,
		// a.longtitude,a.latitude,a.length,a.isown, a.ip, b.sigid, b.code, b.mac, b.ip
		// as signalip, b.ntcip from bas_cross a join signal b on a.crossid = b.crossid
		// join bas_regionandcross r on a.crossid = r.crossid join bas_region c on r.id
		// = c.id, pub_user u where a.isactive = 1 and b.isactive = 1 and u.loginname=?
		// order by a.name";

		List<Object> arrlist = new CommonService().execSQLQuery(sql, params);
		List<Object[]> noownDetail = GetNoOwnCrossInfo();
		List<Object[]> ownDetail = GetOwnCrossInfo();

		String nl = "0";
		String el = "0";
		String sl = "0";
		String wl = "0";
		String ns = "0";
		String es = "0";
		String ss = "0";
		String ws = "0";

		for (int i = 0; i < arrlist.size(); i++) {
			Object[] obj = (Object[]) arrlist.get(i);
			// System.out.println("obj[13]="+obj.length);
			if (obj[12] == null)
				continue;
			if (obj[12] == "")
				continue;
			if (obj[13] == null)
				continue;
			Map m = new HashMap();
			m.put("crossid", String.valueOf(obj[0]));
			m.put("name", String.valueOf(obj[1]));
			m.put("code", obj[2] == null ? "" : String.valueOf(obj[2]));
			m.put("shap", obj[3] == null ? "" : String.valueOf(obj[3]));
			m.put("longtitude", obj[4] == null ? "" : String.valueOf(obj[4]));
			m.put("latitude", obj[5] == null ? "" : String.valueOf(obj[5]));
			m.put("length", obj[6] == null ? "" : String.valueOf(obj[6]));
			own = String.valueOf(obj[7]).equals("0") ? 0 : (obj[7] == null ? 0 : 1);
			// m.put("isown", String.valueOf(obj[7]).equals("0") ? "0" : (obj[7] == null ?
			// "0" :"1"));

			// System.out.println("isown="+String.valueOf(obj[7]));
			// System.out.println("String.valueOf(obj[13]="+String.valueOf(obj[13]));

			if (String.valueOf(obj[13]).equals("3")) {
				m.put("own", "智能联网");
				m.put("isown", "0");
			} else if (String.valueOf(obj[13]).equals("4")) {
				m.put("own", "智能控制");
				m.put("isown", "0");
			} else if (String.valueOf(obj[13]).equals("5")) {
				m.put("own", "骏码");
				m.put("isown", "2");
			} else {
				m.put("own", "大数据控制");
				m.put("isown", "1");
			}
			// m.put("own", String.valueOf(obj[7]).equals("0") ? "智能联网" : (obj[7] == null ?
			// "智能联网" :"大数据控制"));
			m.put("sigid", String.valueOf(obj[9]));
			m.put("scode", obj[10] == null ? "" : String.valueOf(obj[10]));
			m.put("mac", obj[11] == null ? "" : String.valueOf(obj[11]));
			m.put("ip", obj[12] == null ? "" : String.valueOf(obj[12]));
			m.put("crossidExt", obj[8] == null ? "" : String.valueOf(obj[8]));
			// if(UtilTool.pingServer(obj[12] == null ? "" : String.valueOf(obj[12]), 100))
			{
				m.put("isOnline", 0);
			}

			nl = "0";
			el = "0";
			sl = "0";
			wl = "0";
			ns = "0";
			es = "0";
			ss = "0";
			ws = "0";

			String direction = "1";
			String inchannel = " ";

			for (int i2 = 0; i2 < ownDetail.size(); i2++) {
				Object[] obj2 = (Object[]) ownDetail.get(i2);
				if (String.valueOf(obj2[2]).equals(String.valueOf(obj[0]))) {
					if ((String.valueOf(obj2[0]).equals("1")) || (String.valueOf(obj2[0]).equals("2"))) {
						ns = String.valueOf(obj2[1]).endsWith("1") ? "1" : ns;
						nl = String.valueOf(obj2[1]).endsWith("2") ? "1" : nl;
					}
					if ((String.valueOf(obj2[0]).equals("4")) || (String.valueOf(obj2[0]).equals("5"))) {
						es = String.valueOf(obj2[1]).toString().endsWith("1") ? "1" : es;
						el = String.valueOf(obj2[1]).toString().endsWith("2") ? "1" : el;
					}
					if ((String.valueOf(obj2[0]).equals("7")) || (String.valueOf(obj2[0]).equals("8"))) {
						ss = String.valueOf(obj2[1]).toString().endsWith("1") ? "1" : ss;
						sl = String.valueOf(obj2[1]).toString().endsWith("2") ? "1" : sl;
					}
					if ((String.valueOf(obj2[0]).equals("A")) || (String.valueOf(obj2[0]).equals("B"))) {
						ws = String.valueOf(obj2[1]).toString().endsWith("1") ? "1" : ws;
						wl = String.valueOf(obj2[1]).toString().endsWith("2") ? "1" : wl;
					}
				}
			}
			m.put("nl", nl);
			m.put("el", el);
			m.put("sl", sl);
			m.put("wl", wl);
			m.put("ns", ns);
			m.put("es", es);
			m.put("ss", ss);
			m.put("ws", ws);

			al.add(m);
		}
		Collections.sort(al, new OrderByCrossCode());
		map.put("total", Integer.valueOf(al.size()));
		map.put("rows", al);

//		this.resultObj = JSONObject.fromObject(map);
//		System.out.println(this.resultObj.toString());
//		setResultObj(this.resultObj);
		return "";
	}

	public String loadFlowAlarmCross() throws Exception {
		Date curDate = new Date();
		String sql = " select b.crossid," + " b.name," + " b.shape," + " b.longtitude," + " b.latitude," + " s.sigid,"
				+ " m.direction," + " m.sumflow," + " (case"
				+ " when m.direction = '1' and m.sumflow*12 > b.nsaturation then" + " 1"
				+ " when m.direction = '4' and m.sumflow*12  > b.esaturation then" + " 1"
				+ " when m.direction = '7' and m.sumflow*12  > b.ssaturation then" + " 1"
				+ " when m.direction = 'A' and m.sumflow*12  > b.wsaturation then" + " 1" + " else 0" + " end) alarm"
				+ " from bas_cross b" + " join signal s" + " on b.crossid = s.crossid" + " join"
				+ " ( select d.sigid, d.direction, sum(d.flow) sumflow" + " from detectiondata d"
				+ " where d.time between" + " to_date('"
				+ TimeHelper.format(new Date((curDate.getTime() / 1000L - 5 * 60) * 1000L))
				+ "', 'yyyy-mm-dd hh24:mi:ss') and" + " to_date('" + TimeHelper.format(curDate)
				+ "', 'yyyy-mm-dd hh24:mi:ss') and d.isqueuelength =0" + " group by d.direction, d.sigid) m"
				+ " on s.sigid = m.sigid where  b.isactive =1 order by crossid desc";
		System.out.println(sql);
		ArrayList<Map> al = new ArrayList<>();
		Map map = new HashMap();
		List arrlist = new CommonService().execSQLQuery(sql, null);
		for (int i = 0; i < arrlist.size(); i++) {
			Object[] obj = (Object[]) arrlist.get(i);
			Map m = new HashMap();

			m.put("crossid", String.valueOf(obj[0]));
			m.put("name", String.valueOf(obj[1]));
			m.put("shape", String.valueOf(obj[2]));
			m.put("longtitude", String.valueOf(obj[3]));
			m.put("latitude", String.valueOf(obj[4]));
			m.put("sigid", String.valueOf(obj[5]));
			m.put("direction", obj[6] == null ? "" : String.valueOf(obj[6]));
			m.put("sumflow", String.valueOf(obj[7]));
			m.put("alarm", String.valueOf(obj[8]));
			al.add(m);

		}
		map.put("total", Integer.valueOf(arrlist.size()));
		map.put("rows", al);

//			this.resultObj = JSONObject.fromObject(map);
//			System.out.println(this.resultObj.toString());
//			setResultObj(this.resultObj);
		return "ok";
	}

	public String GetStatusByIp() throws Exception {
		String ip = ServletActionContext.getRequest().getParameter("IP");// GetParameter("ip");
		Map m = new HashMap();
		try {
			System.out.println("online:enter--" + ip);
			String lightstatus = "";// MainServerListen.GetSignalStatusByIP2(ip == null ? "" :
									// String.valueOf(ip).trim());
			if (lightstatus == null)
				m.put("isOnline", 0);
			else if (lightstatus.equals("OK"))
				m.put("isOnline", 1);
			else
				m.put("isOnline", 0);
			System.out.println("online:ok--" + lightstatus);
		} catch (Exception e) {
			System.out.println(e.toString());
		}
//		this.resultObj = JSONObject.fromObject(m);
//		setResultObj(this.resultObj);
		return "ok";
	}

	public JSONObject getCrossById(int crossid) throws Exception {

		BasCross basCross = this.basCrossservice.findById(crossid);

		JSONObject m = new JSONObject();
		m.put("crossid", basCross.getCrossid());
		m.put("name", basCross.getName());
		m.put("code", basCross.getCode());
		m.put("shap", basCross.getShape());
		m.put("longtitude", basCross.getLongtitude());
		m.put("latitude", basCross.getLatitude());
		m.put("length", basCross.getLength());
		m.put("isown", basCross.getIsown());
		m.put("ip", basCross.getIp() == null ? "" : basCross.getIp());

		return m;
	}

	public String GetCrossByid() throws Exception {
		String id = "";// GetParameter("id");
		String connectstatus = "";// GetParameter("connectstatus");
		BasCross basCross = this.basCrossservice.findById(Integer.valueOf(id));

		Map m = new HashMap();
		m.put("crossid", basCross.getCrossid());
		m.put("name", basCross.getName());
		m.put("code", basCross.getCode());
		m.put("shap", basCross.getShape());
		m.put("longtitude", basCross.getLongtitude());
		m.put("latitude", basCross.getLatitude());
		m.put("length", basCross.getLength());
		m.put("isown", basCross.getIsown());
		m.put("ip", basCross.getIp() == null ? "" : basCross.getIp());
		m.put("connectstatus", connectstatus == null ? "" : connectstatus);

//		this.resultObj = JSONObject.fromObject(m);
//		System.out.println(this.resultObj.toString());
//		setResultObj(this.resultObj);
		return "";
	}

	public String GetCrossByCrossids() throws Exception {
		List arrlist = this.basCrossservice.findByIDS(getCrossids());
		ArrayList<Map> al = new ArrayList<>();
		Map map = new HashMap();
		for (int i = 0; i < arrlist.size(); i++) {
			Map m = new HashMap();
			m.put("crossid", ((BasCross) arrlist.get(i)).getCrossid());
			m.put("name", ((BasCross) arrlist.get(i)).getName());
			m.put("code", ((BasCross) arrlist.get(i)).getCode());
			m.put("shap", ((BasCross) arrlist.get(i)).getShape());
			m.put("longtitude", ((BasCross) arrlist.get(i)).getLongtitude());
			m.put("latitude", ((BasCross) arrlist.get(i)).getLatitude());
			m.put("length", ((BasCross) arrlist.get(i)).getLength());

			al.add(m);
		}
		map.put("total", Integer.valueOf(arrlist.size()));
		map.put("rows", al);

//		this.resultObj = JSONObject.fromObject(map);
//		System.out.println(this.resultObj.toString());
//		setResultObj(this.resultObj);
		return "";
	}

	public String GetSignalByCrossids() throws Exception {
		Map map = new HashMap();
		ArrayList<Map> al = new ArrayList<Map>();
		String crossids = getCrossids();
		String sql = "select a.sigid,a.ip,a.crossid from signal a  where a.crossid in (" + crossids + ")";
		List siglist = new CommonService().execSQLQuery(sql, null);
		for (int i = 0; i < siglist.size(); i++) {
			Object[] obj = (Object[]) siglist.get(i);
			int sigid = Integer.valueOf(String.valueOf(obj[0])).intValue();
			String ip = obj[1] == null ? "" : String.valueOf(obj[1]);
			Map m = new HashMap();
			m.put("sigid", sigid);
			m.put("ip", ip);
			al.add(m);
		}
		map.put("total", al.size());
		map.put("rows", al);

//		this.resultObj = JSONObject.fromObject(map);
//		System.out.println(this.resultObj.toString());
//		setResultObj(this.resultObj);
		return "ok";
	}

	public HashSet<Integer> findCrossesByRegionID(int regionid) {
		HashSet<Integer> ret = new HashSet<>();
		try {
			List arrlist = this.basCrossservice.findByRegionID(regionid);
			// System.out.println("regionid="+regionid+" get info =
			// "+String.valueOf(arrlist.size()));
			for (int i = 0; i < arrlist.size(); i++) {
				Object[] o = (Object[]) arrlist.get(i);
				ret.add(((BasCross) o[0]).getCrossid());
			}
			return ret;
		} catch (Exception e) {
			System.out.println(e.toString());
		}
		return ret;
	}
	public List findCrossListByRegionID(int regionid) {
		try {
			List arrlist = this.basCrossservice.findByRegionID(regionid);
			return arrlist;
		} catch (Exception e) {
			System.out.println(e.toString());
		}
		return null;
	}

	public JSONObject findByRegionID(int regionid) {
		try {
			List arrlist = this.basCrossservice.findByRegionID(regionid);
			// System.out.println("regionid="+regionid+" get info =
			// "+String.valueOf(arrlist.size()));
			ArrayList<Map> al = new ArrayList<>();
			Map map = new HashMap();
			for (int i = 0; i < arrlist.size(); i++) {
				Object[] o = (Object[]) arrlist.get(i);

				Map m = new HashMap();
				m.put("crossid", ((BasCross) o[0]).getCrossid());
				m.put("name", ((BasCross) o[0]).getName());
				m.put("code", ((BasCross) o[0]).getCode());
				m.put("shap", ((BasCross) o[0]).getShape());
				m.put("longtitude", ((BasCross) o[0]).getLongtitude());
				m.put("latitude", ((BasCross) o[0]).getLatitude());
				m.put("length", ((BasCross) o[0]).getLength());

				m.put("id", ((BasRegion) o[1]).getId());// System.out.println("regionid="+String.valueOf(((BasRegion)
														// o[1]).getId()));
				m.put("rname", ((BasRegion) o[1]).getName());// System.out.println("regionname="+String.valueOf(((BasRegion)
																// o[1]).getName()));
				m.put("rremark", ((BasRegion) o[1]).getRemark() == null ? "" : ((BasRegion) o[1]).getRemark());

				al.add(m);

			}
			map.put("total", Integer.valueOf(arrlist.size()));
			// System.out.println("sort the data");
			Collections.sort(al, new OrderByCrossCode());
			// System.out.println("sort the data ok");
			map.put("rows", al);
			JSONObject ret = new JSONObject(map);
			return ret;
		} catch (Exception e) {
			System.out.println(e.toString());
		}
//    System.out.println(this.resultObj.toString());
//    setResultObj(this.resultObj);
		return null;
	}

	public String findByRegionID() throws Exception {
		try {
			// String rid = ServletActionContext.getRequest().getParameter("RID");
			// setRid(Integer.valueOf(rid));
			// System.out.println("find ByRegionId, id="+String.valueOf(getRid()));
			List arrlist = this.basCrossservice.findByRegionID(getRid());
			// System.out.println("get info = "+String.valueOf(arrlist.size()));
			ArrayList<Map> al = new ArrayList<>();
			Map map = new HashMap();
			for (int i = 0; i < arrlist.size(); i++) {
				Object[] o = (Object[]) arrlist.get(i);

				Map m = new HashMap();
				m.put("crossid", ((BasCross) o[0]).getCrossid());
				m.put("name", ((BasCross) o[0]).getName());
				m.put("code", ((BasCross) o[0]).getCode());
				m.put("shap", ((BasCross) o[0]).getShape());
				m.put("longtitude", ((BasCross) o[0]).getLongtitude());
				m.put("latitude", ((BasCross) o[0]).getLatitude());
				m.put("length", ((BasCross) o[0]).getLength());

				m.put("id", ((BasRegion) o[1]).getId());
				System.out.println("regionid=" + String.valueOf(((BasRegion) o[1]).getId()));
				m.put("rname", ((BasRegion) o[1]).getName());
				System.out.println("regionname=" + String.valueOf(((BasRegion) o[1]).getName()));
				m.put("rremark", ((BasRegion) o[1]).getRemark() == null ? "" : ((BasRegion) o[1]).getRemark());

				al.add(m);

			}
			map.put("total", Integer.valueOf(arrlist.size()));
			// System.out.println("sort the data");
			Collections.sort(al, new OrderByCrossCode());
			// System.out.println("sort the data ok");
			map.put("rows", al);
			// this.resultObj = JSONObject.fromObject(map);
		} catch (Exception e) {
			System.out.println(e.toString());
		}
		System.out.println(this.resultObj.toString());
		setResultObj(this.resultObj);
		return "";
	}

	public String GetLaneNum() throws Exception {
		BasCross mdl = this.basCrossservice.findById(this.basCross.getCrossid());
		ArrayList<Map> al = new ArrayList<>();
		Map map = new HashMap();
		map.put("crossid", mdl.getCrossid());
		map.put("name", mdl.getName());
		map.put("shap", mdl.getShape());

		if (!mdl.getBasChannelizations().isEmpty()) {
			Iterator iterator = mdl.getBasChannelizations().iterator();
			while (iterator.hasNext()) {
				Map m = new HashMap();
				BasChannelization temp = (BasChannelization) iterator.next();
				if (temp.getDirection().equals("1")) {
					m.put("isin", temp.getIsin());
					m.put("northNum", Integer.valueOf(temp.getLanenum() != null ? temp.getLanenum().intValue() : 0));
					m.put("entrance", "entrance");
					m.put("direction", "north");
					m.put("channel", temp.getInchannel() == null ? "" : temp.getInchannel());
				}

				if (temp.getDirection().equals("4")) {
					m.put("isin", temp.getIsin());
					m.put("eastNum", Integer.valueOf(temp.getLanenum() != null ? temp.getLanenum().intValue() : 0));
					m.put("entrance", "entrance");
					m.put("direction", "east");
					m.put("channel", temp.getInchannel() == null ? "" : temp.getInchannel());
				}

				if (temp.getDirection().equals("7")) {
					m.put("isin", temp.getIsin());
					m.put("southNum", Integer.valueOf(temp.getLanenum() != null ? temp.getLanenum().intValue() : 0));
					m.put("entrance", "entrance");
					m.put("direction", "south");
					m.put("channel", temp.getInchannel() == null ? "" : temp.getInchannel());
				}

				if (temp.getDirection().equals("A")) {
					m.put("isin", temp.getIsin());
					m.put("westNum", Integer.valueOf(temp.getLanenum() != null ? temp.getLanenum().intValue() : 0));
					m.put("entrance", "entrance");
					m.put("direction", "west");
					m.put("channel", temp.getInchannel() == null ? "" : temp.getInchannel());
				}

				al.add(m);
			}
		}
		map.put("rows", al);

//		this.resultObj = JSONObject.fromObject(map);
//		System.out.println(this.resultObj.toString());
//		setResultObj(this.resultObj);
		return "";
	}

	public static enum Direction {
		north(Integer.valueOf(1)), east(Integer.valueOf(4)), south(Integer.valueOf(7)), west("A"), five("F");

		private final Object value;

		private Direction(Object value) {
			this.value = value;
		}

		public Object value() {
			return this.value;
		}

	}

}