package com.smp.sysSet.action;

import com.opensymphony.xwork2.ModelDriven;
import com.smp.base.BaseAction;
import com.smp.common.Common;
import com.smp.sysSet.domain.Signal;
import com.smp.sysSet.serviceImpl.AnalysisService;
import com.smp.sysSet.serviceImpl.CommonService;
import com.smp.sysSet.serviceImpl.SignalService;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import org.apache.commons.collections.CollectionUtils;
import org.apache.struts2.ServletActionContext;
import org.apache.struts2.interceptor.ServletRequestAware;

public class SignalAction extends BaseAction implements ModelDriven<Signal>, ServletRequestAware {
	private static final long serialVersionUID = -2935007868903382201L;
	private SignalService signalService = new SignalService();
	private Signal signal = new Signal();
	protected int signalid;
	protected String hightemperature1;
	protected String lowtemperature1;
	protected String ntcip;
	private String crossid;
	private String sourceid;
	private String goalids;
	private JSONObject resultObj;
	private JSONArray resultArray;
	private HttpServletRequest request;

	// 构造方法和基础 getter/setter
	public Signal getSignal() {
		return this.signal;
	}

	public void setSignal(Signal signal) {
		this.signal = signal;
	}

	public Signal getModel() {
		return this.signal;
	}

	public String getNtcip() {
		return this.ntcip;
	}

	public void setNtcip(String ntcip) {
		this.ntcip = ntcip;
	}

	public int getSignalid() {
		return this.signalid;
	}

	public void setSignalid(int signalid) {
		this.signalid = signalid;
	}

	public String getHightemperature1() {
		return this.hightemperature1;
	}

	public void setHightemperature(String hightemperature1) {
		this.hightemperature1 = hightemperature1;
	}

	public String getLowtemperature1() {
		return this.lowtemperature1;
	}

	public void setLowtemperature(String lowtemperature1) {
		this.lowtemperature1 = lowtemperature1;
	}

	public String getCrossid() {
		return this.crossid;
	}

	public void setCrossid(String crossid) {
		this.crossid = crossid;
	}

	public String getSourceid() {
		return this.sourceid;
	}

	public void setSourceid(String sourceid) {
		this.sourceid = sourceid;
	}

	public String getGoalids() {
		return this.goalids;
	}

	public void setGoalids(String goalids) {
		this.goalids = goalids;
	}

	// resultObj 和 resultArray 的 getter/setter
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

	// 辅助方法：解析可能为空的 Double 值
	private Double parseDoubleValue(Object value) {
		if (value == null || value.toString().isEmpty()) {
			return null;
		}
		return Double.valueOf(value.toString());
	}

	// 辅助方法：安全地获取对象字符串值
	private String safeGetStringValue(Object value) {
		return value == null ? "" : String.valueOf(value);
	}

	// 空实现的方法
	protected void AddpageInAction() throws Exception {
	}

	protected void EditpageInAction() throws Exception {
	}

	// 保存温度信息
	public String SaveTemperature() throws Exception {
		this.resultObj = JSONObject.parseObject(getJsonObjects());
		Map<String, Object> map = new HashMap<>();
		for (String key : this.resultObj.keySet()) {
			map.put(key, this.resultObj.get(key));
		}

		this.signal = this.signalService.FindById(Integer.valueOf(map.get("signalid").toString()));

		// 解析并设置温度相关参数
		signal.setHightemperature(parseDoubleValue(map.get("hightemperature")));
		signal.setLowtemperature(parseDoubleValue(map.get("lowtemperature")));

		signal.setNtype(map.get("ntype").toString());
		signal.setEtype(map.get("etype").toString());
		signal.setStype(map.get("stype").toString());
		signal.setWtype(map.get("wtype").toString());

		// 解析方向温度
		signal.setNtypetemp(parseDoubleValue(map.get("ntypetemp")));
		signal.setEtypetemp(parseDoubleValue(map.get("etypetemp")));
		signal.setStypetemp(parseDoubleValue(map.get("stypetemp")));
		signal.setWtypetemp(parseDoubleValue(map.get("wtypetemp")));

		this.signalService.Update(this.signal);
		return "savetemperature";
	}

	// 加载信号机列表
	public void LoadJsonListInAction() throws Exception {
		ArrayList<Object> params = new ArrayList<>();
		params.add(ServletActionContext.getRequest().getSession().getAttribute("username"));

		String sql = "select distinct b.sigid, a.name, b.code, a.shape, b.mac, b.ip, b.hightemperature, b.lowtemperature, b.ntcip from bas_cross a join signal b on a.crossid = b.crossid join bas_regionandcross r on a.crossid = r.crossid join bas_region c on r.id = c.id where a.isactive = 1 and b.isactive = 1 and c.id in(select a.id from pub_userandactor ua,pub_user u,pub_actorandarea a where ua.id=u.id and ua.actor_id=a.actor_id and u.loginname=?) order by a.name";

		List<?> arrlist = new CommonService().execSQLQuery(sql, params);
		ArrayList<Map<String, Object>> al = new ArrayList<>();
		Map<String, Object> map = new HashMap<>();

		for (Object item : arrlist) {
			Object[] obj = (Object[]) item;
			if (obj[5] == null)
				continue;

			Map<String, Object> m = new HashMap<>();
			m.put("sigid", safeGetStringValue(obj[0]));
			m.put("code", safeGetStringValue(obj[2]));
			m.put("ip", safeGetStringValue(obj[5]));
			m.put("mac", safeGetStringValue(obj[4]));
			m.put("hightemperature", safeGetStringValue(obj[6]));
			m.put("lowtemperature", safeGetStringValue(obj[7]));
			m.put("ntcip", safeGetStringValue(obj[8]));
			m.put("name", safeGetStringValue(obj[1]));

			al.add(m);
		}

		map.put("total", arrlist.size());
		map.put("rows", al);

		this.resultObj = JSONObject.parseObject(JSONObject.toJSONString(map));
		System.out.println(this.resultObj.toString());
		setResultObj(this.resultObj);

		// return "ok";
	}

// 加载所有信号机选择
	public String LoadSignalSelectAll() throws Exception {
		try {
			String sql = "select distinct b.sigid, a.name, b.code, a.shape, b.mac, b.ip as signalip from bas_cross a join signal b on a.crossid = b.crossid, pub_user u where a.isactive = 1 and b.isactive = 1 order by a.name";
			List<?> arrlist = new CommonService().execSQLQuery(sql, null);

			ArrayList<Map<String, Object>> al = new ArrayList<>();
			Map<String, Object> map = new HashMap<>();

			for (Object item : arrlist) {
				Object[] obj = (Object[]) item;
				if (obj == null || obj[5] == null || obj[0] == null || obj[1] == null || obj[2] == null)
					continue;

				Map<String, Object> m = new HashMap<>();
				m.put("id", safeGetStringValue(obj[0]));
				m.put("name", safeGetStringValue(obj[1]));
				m.put("ip", safeGetStringValue(obj[5]));
				m.put("code", safeGetStringValue(obj[2]));
				al.add(m);
			}

			Collections.sort(al, new OrderByCrossCode());
			map.put("rows", al);

			this.resultObj = JSONObject.parseObject(JSONObject.toJSONString(map));
			System.out.println(this.resultObj.toString());
			setResultObj(this.resultObj);
		} catch (Exception e) {
			System.out.println(e.toString());
		}

		return "selectsignal";
	}

	// 加载特定区域信号机选择
	public String LoadSignalSelect() throws Exception {
		try {
			ArrayList<Object> params = new ArrayList<>();
			params.add(ServletActionContext.getRequest().getSession().getAttribute("username"));

			String sql = "select distinct b.sigid, a.name, a.code, a.shape, b.mac, b.ip as signalip from bas_cross a join signal b on a.crossid = b.crossid join bas_regionandcross r on a.crossid = r.crossid join bas_region c on r.id = c.id where a.isactive = 1 and b.isactive = 1 and c.id in(select a.id from pub_userandactor ua,pub_user u,pub_actorandarea a where ua.id=u.id and ua.actor_id=a.actor_id and u.loginname=?) order by a.name";
			List<?> arrlist = new CommonService().execSQLQuery(sql, params);

			ArrayList<Map<String, Object>> al = new ArrayList<>();
			Map<String, Object> map = new HashMap<>();

			for (Object item : arrlist) {
				Object[] obj = (Object[]) item;
				if (obj == null || obj[5] == null || obj[0] == null || obj[1] == null || obj[2] == null)
					continue;

				Map<String, Object> m = new HashMap<>();
				m.put("id", safeGetStringValue(obj[0]));
				m.put("name", safeGetStringValue(obj[1]));
				m.put("ip", safeGetStringValue(obj[5]));
				m.put("code", safeGetStringValue(obj[2]));
				al.add(m);
			}

			Collections.sort(al, new OrderByCrossCode());
			map.put("rows", al);

			this.resultObj = JSONObject.parseObject(JSONObject.toJSONString(map));
			System.out.println(this.resultObj.toString());
			setResultObj(this.resultObj);
		} catch (Exception e) {
			System.out.println(e.toString());
		}

		return "selectsignal";
	}

	// 加载信号机基本信息
	public String LoadSignalBaseInfo() throws Exception {
		int id = Integer.parseInt(ServletActionContext.getRequest().getParameter("SIGNALID"));
		Signal tmpsignal = this.signalService.FindById(id);

		Map<String, Object> map = new HashMap<>();
		map.put("NtcIP", safeGetStringValue(tmpsignal.getNtcip()));
		map.put("type", safeGetStringValue(tmpsignal.getConnectioType()));

		this.resultObj = JSONObject.parseObject(JSONObject.toJSONString(map));
		System.out.println(this.resultObj.toString());
		setResultObj(this.resultObj);

		return "ok";
	}

	public boolean findSignalByIP(String ip) throws Exception {
		String sql = "select a.sigid,a.crossid,b.name,b.shape from signal a join BAS_Cross b on a.crossid= b.crossid where a.ip =? and isactive = 1";

		Map<String, Object> map = new HashMap<>();
		List<Object> params = new ArrayList<>();
		params.add(ip);
		List<?> siglist = new CommonService().execSQLQuery(sql, params);

		if (CollectionUtils.isNotEmpty(siglist)) {
			return true;
		}

		return false;
	}

	// 通过IP加载信号机信息
	public String LoadJsonSignalByIP() throws Exception {
		String ip = ServletActionContext.getRequest().getParameter("IP");

		String sql = "select a.sigid,a.crossid,b.name,b.shape from signal a join BAS_Cross b on a.crossid= b.crossid where a.ip =? and isactive = 1";

		Map<String, Object> map = new HashMap<>();
		List<Object> params = new ArrayList<>();
		params.add(ip);
		List<?> siglist = new CommonService().execSQLQuery(sql, params);

		if (CollectionUtils.isNotEmpty(siglist)) {
			Object[] obj = (Object[]) siglist.get(0);
			int sigid = Integer.valueOf(String.valueOf(obj[0])).intValue();
			map.put("sigid", sigid);
			map.put("crossid", safeGetStringValue(obj[1]));
			map.put("name", safeGetStringValue(obj[2]));
			map.put("shape", safeGetStringValue(obj[3]));
		}

		this.resultObj = JSONObject.parseObject(JSONObject.toJSONString(map));
		System.out.println(this.resultObj.toString());
		setResultObj(this.resultObj);

		return "selectsignal";
	}

// 根据相位号加载相位信息（续上一段）
	public String LoadPhaseInfoByPhaseNO() throws Exception {
		String sid = ServletActionContext.getRequest().getParameter("sid");
		String phaseno = ServletActionContext.getRequest().getParameter("phaseNo");

		String sql = "select b.nlight,b.elight,b.slight,b.wlight from signal a join signalphase b on a.sigid = b.sigid where a.sigid = ? and b.phaseno=? and b.available = 1";

		Map<String, Object> map = new HashMap<>();
		List<Object> params = new ArrayList<>();
		params.add(sid);
		params.add(phaseno);

		List<?> siglist = new CommonService().execSQLQuery(sql, params);
		for (Object item : siglist) {
			Object[] obj = (Object[]) item;
			map.put("nlight", safeGetStringValue(obj[0]));
			map.put("elight", safeGetStringValue(obj[1]));
			map.put("slight", safeGetStringValue(obj[2]));
			map.put("wlight", safeGetStringValue(obj[3]));
		}

		this.resultObj = JSONObject.parseObject(JSONObject.toJSONString(map));
		System.out.println(this.resultObj.toString());
		setResultObj(this.resultObj);

		return "ok";
	}

	// 获取连接类型
	public String getConnectType() throws Exception {
		String sigid = ServletActionContext.getRequest().getParameter("sigid");
		Map<String, String> map = new HashMap<>();

		try {
			this.signal = this.signalService.FindById(Integer.parseInt(sigid));
			if (this.signal == null) {
				map.put("result", "");
			} else {
				map.put("result", "ok");
				map.put("conntype", this.signal.is4GType() ? "1" : "0");
			}
		} catch (Exception e) {
			System.out.println("getConnectType " + e.toString());
			map.put("result", "");
		}

		this.resultObj = JSONObject.parseObject(JSONObject.toJSONString(map));
		System.out.println(this.resultObj.toString());
		setResultObj(this.resultObj);

		return "ok";
	}

	// 设置连接类型
	public String setConnectType() throws Exception {
		String sigid = ServletActionContext.getRequest().getParameter("sigid");
		String conntype = ServletActionContext.getRequest().getParameter("conntype");

		Map<String, String> map = new HashMap<>();
		try {
			this.signal = this.signalService.FindById(Integer.parseInt(sigid));
			if (this.signal == null) {
				map.put("result", "");
			} else {
				boolean is4G = false;
				if (conntype.charAt(0) == '1') { // 4G type
					this.signal.set4GType(true);
					is4G = true;
				} else {
					this.signal.setConnectionType(conntype.charAt(0));
				}

				String sql = "update signal a set a.readtimestr=? where a.sigid = ?";
				List<Object> params = new ArrayList<>();
				params.add(this.signal.getReadtimestr());
				params.add(sigid);

				CommonService cs = new CommonService();
				try {
					cs.ExecuteSQLParams(sql, params);
					map.put("result", "ok");
				} catch (Exception e) {
					System.out.println("Save4GParams Exception: " + e.toString());
					map.put("result", "");
				}
			}
		} catch (Exception e) {
			System.out.println("setConnectType " + e.toString());
			map.put("result", "");
		}

		this.resultObj = JSONObject.parseObject(JSONObject.toJSONString(map));
		System.out.println(this.resultObj.toString());
		setResultObj(this.resultObj);

		return "ok";
	}

	// 保存4G参数
	public String Save4GParams() throws Exception {
		String sigid = ServletActionContext.getRequest().getParameter("sigid");
		String ip4g = ServletActionContext.getRequest().getParameter("ip4G");
		String id4g = ServletActionContext.getRequest().getParameter("id4G");

		String sql = "update signal a set a.ip2=?, a.mac2=? where a.sigid = ?";
		List<Object> params = new ArrayList<>();
		params.add(ip4g);
		params.add(id4g);
		params.add(sigid);

		CommonService cs = new CommonService();
		Map<String, String> map = new HashMap<>();

		try {
			cs.ExecuteSQLParams(sql, params);
			map.put("result", "ok");
		} catch (Exception e) {
			System.out.println("Save4GParams Exception: " + e.toString());
			map.put("result", "");
		}

		this.resultObj = JSONObject.parseObject(JSONObject.toJSONString(map));
		System.out.println(this.resultObj.toString());
		setResultObj(this.resultObj);

		return "ok";
	}

	// 按ID加载相位
	public String LoadPhaseByID() throws Exception {
		String sid = ServletActionContext.getRequest().getParameter("sid");
		String sql = "select b.itemid, b.phaseno from signal a join signalphase b on a.sigid = b.sigid where a.sigid = ? and b.available = 1";

		List<Object> params = new ArrayList<>();
		params.add(sid);
		List<?> phaseList = new CommonService().execSQLQuery(sql, params);

		ArrayList<Map<String, Object>> al = new ArrayList<>();
		for (Object item : phaseList) {
			Object[] obj = (Object[]) item;
			Map<String, Object> map = new HashMap<>();
			map.put("id", safeGetStringValue(obj[0]));
			map.put("text", safeGetStringValue(obj[1]));
			al.add(map);
		}

		this.resultArray = JSONArray.parseArray(JSONObject.toJSONString(al));
		System.out.println(this.resultArray.toString());
		setResultArray(this.resultArray);

		return this.JSONARRAYSINESSMESSAGE;
	}

	// 通过路口ID获取信号机IP
	public String GetSignalIPByCrossid(String id) throws Exception {
		String sql = "select a.sigid,a.ip from signal a join BAS_Cross b on a.crossid= b.crossid where a.crossid =?";

		List<Object> params = new ArrayList<>();
		params.add(id);
		List<?> siglist = new CommonService().execSQLQuery(sql, params);

		if (CollectionUtils.isNotEmpty(siglist)) {
			Object[] obj = (Object[]) siglist.get(0);
			return String.valueOf(obj[1]);
		}

		return "";
	}

	// 通过IP获取信号机名称
	public String GetSignalNameByIP(String ip) throws Exception {
		String sql = "select a.sigid,b.crossname from signal a join BAS_Cross b on a.crossid= b.crossid where a.ip =?";

		List<Object> params = new ArrayList<>();
		params.add(ip);
		List<?> siglist = new CommonService().execSQLQuery(sql, params);

		if (CollectionUtils.isNotEmpty(siglist)) {
			Object[] obj = (Object[]) siglist.get(0);
			return String.valueOf(obj[1]);
		}

		return "";
	}

	// 通过IP获取信号机ID
	public int GetSignalIdByIP(String ip) throws Exception {
		String sql = "select a.sigid,a.ip from signal where a.ip =?";

		List<Object> params = new ArrayList<>();
		params.add(ip);
		List<Object[]> siglist = new CommonService().execSQLQuery(sql, params);

		for (Object[] obj : siglist) {
			return Integer.valueOf(obj[0].toString());
		}

		return -1;
	}

	// 设置 ServletRequest
	public void setServletRequest(HttpServletRequest arg0) {
		this.request = arg0;
	}

// 加载业务数据
	protected void LoadJsonBusinessInAction() throws Exception {
		Integer id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGNALID"));
		Signal signal = this.signalService.FindById(id);

		Map<String, Object> map = new HashMap<>();
		map.put("sigid", signal.getSigid());
		map.put("code", safeGetStringValue(signal.getCode()));
		map.put("ip", safeGetStringValue(signal.getIp()));
		map.put("serverip", safeGetStringValue(signal.getServerip()));
		map.put("port", safeGetStringValue(signal.getPort()));
		map.put("serverport", safeGetStringValue(signal.getServerport()));
		map.put("mac", safeGetStringValue(signal.getMac()));
		map.put("hightemperature", safeGetStringValue(signal.getHightemperature()));
		map.put("lowtemperature", safeGetStringValue(signal.getLowtemperature()));
		map.put("ntcip", safeGetStringValue(signal.getNtcip()));
		map.put("name", signal.getBasCross() == null ? "" : signal.getBasCross().getName());
		map.put("crossid", signal.getBasCross() == null ? "" : signal.getBasCross().getCrossid());
		map.put("readtimestr", safeGetStringValue(signal.getReadtimestr()));

		map.put("ntype", safeGetStringValue(signal.getNtype()));
		map.put("etype", safeGetStringValue(signal.getEtype()));
		map.put("stype", safeGetStringValue(signal.getStype()));
		map.put("wtype", safeGetStringValue(signal.getWtype()));

		map.put("ntypetemp", safeGetStringValue(signal.getNtypetemp()));
		map.put("etypetemp", safeGetStringValue(signal.getEtypetemp()));
		map.put("stypetemp", safeGetStringValue(signal.getStypetemp()));
		map.put("wtypetemp", safeGetStringValue(signal.getWtypetemp()));

		map.put("ip4G", safeGetStringValue(signal.getIp2()));
		map.put("id4G", safeGetStringValue(signal.getMac2()));

		this.resultObj = JSONObject.parseObject(JSONObject.toJSONString(map));
		System.out.println(this.resultObj.toString());
		setResultObj(this.resultObj);
	}

	// 加载路口信息
	public String LoadCrossInfo() throws Exception {
		Integer id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGNALID"));
		Signal signal = this.signalService.FindById(id);

		Map<String, Object> map = new HashMap<>();
		map.put("crossid", signal.getBasCross() == null ? "" : signal.getBasCross().getCrossid());
		map.put("crosstype", signal.getBasCross() == null ? "" : signal.getBasCross().getShape());
		map.put("ip", safeGetStringValue(signal.getIp()));
		map.put("port", safeGetStringValue(signal.getPort()));
		map.put("ntcip", safeGetStringValue(signal.getNtcip()));

		this.resultObj = JSONObject.parseObject(JSONObject.toJSONString(map));
		System.out.println(this.resultObj.toString());
		setResultObj(this.resultObj);

		return "ok";
	}

	// 加载业务数据
	protected void LoadBusinessInAction() throws Exception {
		Integer id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGNALID"));
		this.signal = this.signalService.FindById(id);
	}

	// 保存信号机复制
	public String saveSignalCopy() throws Exception {
		String result = new AnalysisService().signalCopy(this.sourceid, this.goalids);

		Map<String, Object> map = new HashMap<>();
		map.put("msg", result);
		Common.writeJson(map);

		return result;
	}

	// 页面跳转方法
	public String Videopage() throws Exception {
		return "videopage";
	}

	public String Theropage() throws Exception {
		return "theropage";
	}

	public String Vmspage() throws Exception {
		return "vmspage";
	}

	public String Detector() throws Exception {
		return "detector";
	}

	public String ExpandedOutPutpage() throws Exception {
		return "expandedoutput";
	}

	public String Conflictpage() throws Exception {
		return "conflict";
	}

	public String Channelpage() throws Exception {
		return "channel";
	}

	public String Prephasepage() throws Exception {
		return "prephase";
	}

	// 添加信号机
	protected void AddInAction() throws Exception {
		String msg = this.signalService.SetAvailable(this.signal.getSigid(), "1");

		Map<String, Object> map = new HashMap<>();
		map.put("msg", msg);
		System.out.println(msg);
		Common.writeJson(map);
	}

	// 更新信号机
	protected void UpdateInAction() throws Exception {
		Signal newsig = this.signalService.FindById(this.signal.getSigid());
		newsig.setIp(this.signal.getIp());
		newsig.setMac(this.signal.getMac());

		if (this.signal.getNtcip().equals("3") || this.signal.getNtcip().equals("4")) {
			newsig.setIsown("0");
		} else {
			newsig.setIsown("1");
		}

		newsig.setNtcip(this.signal.getNtcip());
		newsig.setCode(this.signal.getCode());
		newsig.setServerip(this.signal.getServerip());
		newsig.setServerport(this.signal.getServerport());
		newsig.setPort(this.signal.getPort());
		newsig.setIsactive("1");

		this.signalService.Update(newsig);

		if (this.signal.getReadtimestr() != null && !this.signal.getReadtimestr().equals("")) {
			String sql = "update signal a set readtimestr= ? where a.sigid=?";
			List<Object> params = new ArrayList<>();
			params.add(this.signal.getReadtimestr());
			params.add(this.signal.getSigid().toString());
			System.out.println(sql + " " + params.get(0).toString() + " " + params.get(1).toString());
			new CommonService().ExecuteSQLParams(sql, params);
		}
	}

	// 删除信号机
	protected void DelInAction() throws Exception {
		Map<String, Object> rtnmap = new HashMap<>();
		try {
			Signal newsig = this.signalService.FindById(this.signal.getSigid());
			newsig.setAvailable("0");
			newsig.setIp("");
			newsig.setIsactive("0");
			this.signalService.Update(newsig);
			rtnmap.put("success", "ok");
		} catch (Exception e) {
			rtnmap.put("success", "");
		}

		this.resultObj = JSONObject.parseObject(JSONObject.toJSONString(rtnmap));
		setResultObj(this.resultObj);
	}

	// 检查是否唯一
	public String IsUnique() throws Exception {
		String sql = "select * from signal where sigID <>? and IP=? and isActive=1";
		List<Object> params = new ArrayList<>();
		params.add(this.signal.getSigid());
		params.add(this.signal.getIp());

		String unique = new CommonService().isunique(sql, params) ? "1" : "0";
		Map<String, Object> rtnmap = new HashMap<>();
		rtnmap.put("unique", unique);

		this.resultObj = JSONObject.parseObject(JSONObject.toJSONString(rtnmap));
		setResultObj(this.resultObj);

		return "ok";
	}

	// 新信号机检查
	public String NewSignalCheck() throws Exception {
		Integer id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID"));

		List<Object> params = new ArrayList<>();
		params.add(id);

		Map<String, Object> rtnmap = new HashMap<>();

		String[] checkQueries = {
				"select * from BAS_Channelization a join signal b on a.crossid= b.crossid where b.SIGID =? and length(a.inchannel) > 0",
				"select * from signallights where SIGID =? and available='1'",
				"select * from signallightsrule where SIGID =?",
				"select * from stagetable where SIGID =? and isactive='1'",
				"select * from signalscheme where SIGID =? and available='1'",
				"select * from signaldayplan where SIGID =? and available='1'",
				"select * from signaldayschedule where type= 0 and SIGID =? and available='1'" };

		String[] checkKeys = { "channelcheck", "lightcheck", "lightrulecheck", "stagecheck", "schemecheck",
				"dayplancheck", "schedulecheck" };

		CommonService commonService = new CommonService();

		for (int i = 0; i < checkQueries.length; i++) {
			String haspass = commonService.isunique(checkQueries[i], params) ? "0" : "1";
			rtnmap.put(checkKeys[i], haspass);
		}

		this.resultObj = JSONObject.parseObject(JSONObject.toJSONString(rtnmap));
		setResultObj(this.resultObj);

		return "ok";
	}

	// 按交叉口ID获取信号机IP
	public String getSignalIPByCrossid(String id) throws Exception {
		String sql = "select a.sigid,a.ip from signal a join BAS_Cross b on a.crossid= b.crossid where a.crossid =?";

		List<Object> params = new ArrayList<>();
		params.add(id);
		List<?> siglist = new CommonService().execSQLQuery(sql, params);

		if (CollectionUtils.isNotEmpty(siglist)) {
			Object[] obj = (Object[]) siglist.get(0);
			return String.valueOf(obj[1]);
		}

		return "";
	}

	// 排序比较器类
	public class OrderByCrossCode implements Comparator<Map<String, Object>> {
		@Override
		public int compare(Map<String, Object> o1, Map<String, Object> o2) {
			String code1 = safeGetStringValue(o1.get("code"));
			String code2 = safeGetStringValue(o2.get("code"));
			return code1.compareTo(code2);
		}
	}
}