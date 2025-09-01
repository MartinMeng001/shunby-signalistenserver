package com.smp.sysSet.action;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.interceptor.ServletRequestAware;
import com.alibaba.fastjson.JSONObject;
import com.opensymphony.xwork2.ModelDriven;
import com.smp.base.BaseAction;
import com.smp.sysSet.domain.BasChannelization;
import com.smp.sysSet.domain.BasCross;
import com.smp.sysSet.domain.Detectiondata;
import com.smp.sysSet.domain.Signal;
import com.smp.sysSet.serviceImpl.DetectionDataService;
import com.smp.sysSet.serviceImpl.SignalService;

public class DetectionDataAction extends BaseAction implements ModelDriven<Detectiondata>, ServletRequestAware {
	private static final long serialVersionUID = -2935007868903382201L;
	private HttpServletRequest request;

	private DetectionDataService detectionDataService = new DetectionDataService();
	private Detectiondata detectiondata = new Detectiondata();

	private int mode;    // 0=default mode, 1=minute mode, 2=hour mode
	public Detectiondata getModel() {
		return detectiondata;
	}

	public Detectiondata getDetectiondata() {
		return detectiondata;
	}

	public void setDetectiondata(Detectiondata detectiondata) {
		this.detectiondata = detectiondata;
	}

	private String sigids;

	public String getSigids() {
		return sigids;
	}

	public void setSigids(String sigids) {
		this.sigids = sigids;
	}

	public String getFromdate() {
		return fromdate;
	}

	public void setFromdate(String fromdate) {
		this.fromdate = fromdate;
	}

	public String getTodate() {
		return todate;
	}

	public void setTodate(String todate) {
		this.todate = todate;
	}

	private String fromdate;
	private String todate;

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

	@Override
	protected void ListpageInAction() throws Exception {

	}

	protected String returnDirection3U4U(String vlane) {
		String stringDirect = "";
		String dataIn = vlane;
		if (vlane.length() > 2) {
			dataIn = vlane.substring(0, 1);
		}
		if (dataIn.equals("1"))
			stringDirect = "1";
		else if (dataIn.equals("2"))
			stringDirect = "1";
		else if (dataIn.equals("3"))
			stringDirect = "1";
		else if (dataIn.equals("4"))
			stringDirect = "4";
		else if (dataIn.equals("5"))
			stringDirect = "4";
		else if (dataIn.equals("6"))
			stringDirect = "4";
		else if (dataIn.equals("7"))
			stringDirect = "7";
		else if (dataIn.equals("8"))
			stringDirect = "7";
		else if (dataIn.equals("9"))
			stringDirect = "7";
		else if (dataIn.equals("10"))
			stringDirect = "A";
		else if (dataIn.equals("11"))
			stringDirect = "A";
		else if (dataIn.equals("12"))
			stringDirect = "A";
		return stringDirect;
	}
	
	protected Boolean be3U4UType(String sigid) {
		Boolean ret = false;
		try {
			SignalService signalService = new SignalService();
			Signal signal = signalService.FindById(Integer.valueOf(sigid));
			if (signal != null) {
				String type = signal.getNtcip();
				if (type.equals("3")) {
					ret = true;
				} else if (type.equals("4")) {
					ret = true;
				}
			}
		} catch (Exception e) {
			System.out.println("be3U4UType " + e.toString());
		}
		return ret;
	}
	protected String getChannelInfo(String direction, String vlane) {
		String name = "";
		if ("1".equals(direction) && "3".equals(vlane))
			name = "北直";
		else if ("A".equals(direction) && "3".equals(vlane))
			name = "西直";
		else if ("4".equals(direction) && "3".equals(vlane))
			name = "东直";
		else if ("7".equals(direction) && "3".equals(vlane))
			name = "南直";
		else if ("1".equals(direction) && "2".equals(vlane))
			name = "北左";
		else if ("A".equals(direction) && "2".equals(vlane))
			name = "西左";
		else if ("4".equals(direction) && "2".equals(vlane))
			name = "东左";
		else if ("7".equals(direction) && "2".equals(vlane))
			name = "南左";
		else if ("1".equals(direction) && "4".equals(vlane))
			name = "北右";
		else if ("A".equals(direction) && "4".equals(vlane))
			name = "西右";
		else if ("4".equals(direction) && "4".equals(vlane))
			name = "东右";
		else if ("7".equals(direction) && "4".equals(vlane))
			name = "南右";

		return name;
	}
	private String returnDirectionByDetectorNo(String detectorNo, String defVal) {
		String stringDirect = "";
		if (detectorNo.equals(""))
			return defVal;
		int detno = Integer.valueOf(detectorNo);
		if (detno > 100 && detno < 200) {
			if (detno < 110)
				stringDirect = "4";//stringDirect = "7";
			else if (detno < 120)
				stringDirect = "A";
			else if (detno < 130)
				stringDirect = "7";//stringDirect = "4";
			else if (detno < 140)
				stringDirect = "1";
			else
				return defVal;
			return stringDirect;
		}
		return defVal;
	}
	protected BasCross getCrossIdBySigId(String sigid) {
		BasCross cross = null;
		try {
			SignalService signalService = new SignalService();
			Signal signal = signalService.FindById(Integer.valueOf(sigid));
			if (signal != null) {
				cross = signal.getBasCross();
			}
		} catch (Exception e) {
			System.out.println(e.toString());
		}
		return cross;
	}
	protected String getInChannelFromCross(BasCross cross) {
		if (cross == null)
			return null;
		String ret = null;
		if (cross.getBasChannelizations().isEmpty() == false) {
			Iterator<BasChannelization> iterator = cross.getBasChannelizations().iterator();
			while (iterator.hasNext()) {
				BasChannelization channelization = iterator.next();
				if (channelization.getInchannel().length() > 2) {
					ret = channelization.getInchannel();
					break;
				}
			}
		}
		return ret;
	}
	protected String returnVlane2ByCode(char vlane) {
		String stringDirect = "";
		if (vlane == '1')
			stringDirect = "3";
		else if (vlane == '2')
			stringDirect = "2";
		else if (vlane == '3')
			stringDirect = "4";
		else if (vlane == '4')
			stringDirect = "0";
		else if (vlane == '5')
			stringDirect = "0";
		else if (vlane == '6')
			stringDirect = "0";
		else if (vlane == 'A')
			stringDirect = "3";
		else if (vlane == 'B')
			stringDirect = "3";
		else if (vlane == 'C')
			stringDirect = "3";
		return stringDirect;
	}
	protected String returnVlaneByCode(String vlane, String sigid) {
		BasCross cross = getCrossIdBySigId(sigid);
		if (cross == null)
			return null;
		String defvlane = getInChannelFromCross(cross);
		/*String defvlane = m_defvlane;*/
		if (defvlane == null)
			return null;
		String ret = "";
		for (int i = 0; i < defvlane.length(); i++) {
			if (vlane.equals(String.valueOf(i + 1))) {
				ret = returnVlane2ByCode(defvlane.charAt(i));
				break;
			}
		}
		return ret;
	}
	protected String returnVlaneByDetectorNoByCode(String detectorNo, String defVal, String sigid) {
		String stringDirect = "";
		if (detectorNo.equals(""))
			return returnVlaneByCode(defVal, sigid);
		int detno = Integer.valueOf(detectorNo);
		if (detno > 100 && detno < 200) {
			if (detno == 101 || detno == 111 || detno == 121 || detno == 131)
				stringDirect = "3";
			else if (detno == 102 || detno == 112 || detno == 122 || detno == 132)
				stringDirect = "2";
			else if (detno == 103 || detno == 113 || detno == 123 || detno == 133)
				stringDirect = "4";
			else
				stringDirect = "0";
			return stringDirect;
		}
		return returnVlaneByCode(defVal, sigid);
		// stringDirect=String.format("%d", detno);
		// return stringDirect;
	}
    protected String returnVlaneByDetectorNo(String detectorNo, String defVal, String sigid){
		String stringDirect = "";
		if (detectorNo.equals(""))
			return returnVlaneByCode(defVal, sigid);
		int detno = Integer.valueOf(detectorNo);
		if (detno > 100 && detno < 200) {
			if (detno == 101 || detno == 111 || detno == 121 || detno == 131)
				stringDirect = "3";
			else if (detno == 102 || detno == 112 || detno == 122 || detno == 132)
				stringDirect = "2";
			else if (detno == 103 || detno == 113 || detno == 123 || detno == 133)
				stringDirect = "4";
			else
				stringDirect = "0";
			return stringDirect;
		}
		return returnVlaneByCode(defVal, sigid);
    }	
	@SuppressWarnings("unchecked")
	@Override
	protected void LoadJsonListInAction() throws Exception {
//		int page = getPage();
//		int row = getRows();
//		int total = detectionDataService.QueryTotal(sigids, fromdate, todate);
//		Map map = new HashMap();
//		List<Object[]> resultlist = detectionDataService.Query(sigids, fromdate, todate, page, row);
//		ArrayList<Map<String, String>> al = new ArrayList();
//		for (int i = 0; i < resultlist.size(); i++) {
//			Object[] o = resultlist.get(i);
//			Map m = new HashMap();
//			m.put("name", o[0]);
//			m.put("time", o[1] == null ? "" : TimeHelper.format((java.util.Date) o[1]));
//			m.put("direction", o[2] == null ? "" : o[2]);
//			m.put("speed", o[3] == null ? "" : o[3]);
//			m.put("occupancy", o[4] == null ? "" : o[4]);
//			m.put("density", o[5] == null ? "" : o[5]);
//			m.put("flow", o[6] == null ? "" : o[6]);
//			al.add(m);
//		}
//
//		map.put("total", total);
//		map.put("rows", al);
//
//		resultObj = JSONObject.fromObject(map);
//		System.out.print(resultObj);
//
//		setResultObj(resultObj);

	}

	public JSONObject QueryFlowDataByMode(String params) throws Exception {
		JSONObject retobj = new JSONObject();
		if(params == null) return retobj;
		JSONObject paramsobj = JSONObject.parseObject(params);
		int iPage = paramsobj.getIntValue("page");	//System.out.println("QueryFlowDataByMode iPage="+iPage);
		int iRow = paramsobj.getIntValue("rows");	//System.out.println("QueryFlowDataByMode iRow="+iRow);
		int iMode = paramsobj.getIntValue("mode");	//System.out.println("QueryFlowDataByMode iMode="+iMode);
		int type = 0;
		int reqcounts = 0;
		try {
			type = paramsobj.getIntValue("type");
			reqcounts = paramsobj.getIntValue("reqcounts");
		}catch(Exception e) {
			type = 0;
		}
		String sigid = paramsobj.getString("SIGID");	//System.out.println("QueryFlowDataByMode sigid="+sigid);
		String sFromdate = paramsobj.getString("fromdate");	//System.out.println("QueryFlowDataByMode sFromdate="+sFromdate);
		String sTodate = paramsobj.getString("todate");		//System.out.println("QueryFlowDataByMode sTodate="+sTodate);
		try {
			int total = this.detectionDataService.QueryTotalByMode(sigid, sFromdate, sTodate, iMode); //System.out.println("QueryFlowDataByMode total="+total);
			Map<String, Object> map = new HashMap<String, Object>();
			List<Object[]> resultlist = null;
			if(type==0) {
				resultlist = this.detectionDataService.QueryByMode(sigid, sFromdate, sTodate, iPage, iRow, iMode); //System.out.println("QueryFlowDataByMode 22 = "+resultlist.size());
			}else if(type==1) {
				resultlist = this.detectionDataService.QueryMaxCountsByMode(sigid, sFromdate, sTodate, iMode, reqcounts);
			}else if(type==2) {
				resultlist = this.detectionDataService.QueryMaxCountsByMode2(sigid, sFromdate, sTodate, iMode, reqcounts);
			}else {
				resultlist = this.detectionDataService.QueryByMode(sigid, sFromdate, sTodate, iPage, iRow, iMode);
			}
			ArrayList<Object> al = new ArrayList<Object>();
			Boolean is3U4U = this.be3U4UType(sigid); //System.out.println("QueryFlowDataByMode be3U4UType = "+is3U4U);
			for (int i = 0; i < resultlist.size(); i++) {
				Object[] o = (Object[]) resultlist.get(i);
				Map<String, Object> m = new HashMap<String, Object>();
				if (is3U4U) {
					String laneinfo = String.valueOf(o[8]);
					String direction = String.valueOf(o[8]);
					if (laneinfo.length() > 2) {
						if (direction.charAt(2) == '0')
							direction = String.valueOf('2');
						else if (direction.charAt(2) == '1')
							direction = String.valueOf('1');
						else if (direction.charAt(2) == '2')
							direction = String.valueOf('3');
						if (laneinfo.charAt(1) == '0')
							laneinfo = "4";
						else if (laneinfo.charAt(1) == '1')
							laneinfo = "10";
						else if (laneinfo.charAt(1) == '2')
							laneinfo = "7";
						else if (laneinfo.charAt(1) == '3')
							laneinfo = "1";
						// laneinfo = laneinfo.substring(0, 1);
					}
					String direction2 = returnDirection3U4U(laneinfo);
					m.put("name", o[1]);
					m.put("time", o[0] == null ? "" : o[0]);
					m.put("direction", direction2);
					m.put("speed", o[3] == null ? "" : o[3]);
					m.put("occupancy", o[4] == null ? "" : o[4]);
					m.put("density", o[5] == null ? "" : o[5]);
					m.put("flow", o[6] == null ? "" : o[6]);
					// m.put("vlane", o[8] == null ? "" : returnVlane3U4U(direction));//o[7]
					m.put("vlane", o[8] == null ? "" : getChannelInfo(direction2, direction));// o[7]
				} else {
					String direction = returnDirectionByDetectorNo(String.valueOf(o[8]), String.valueOf(o[2]));
					if (direction == null)
						direction = "";
					m.put("name", o[1]);
					m.put("time", o[0] == null ? "" : o[0]);
					// m.put("direction", o[2] == null ? "" : o[2]);
					m.put("direction", direction); // System.out.println("QueryFlowDataByMode 31");
					m.put("speed", o[3] == null ? "" : o[3]); // System.out.println("QueryFlowDataByMode 32");
					m.put("occupancy", o[4] == null ? "" : o[4]); // System.out.println("QueryFlowDataByMode 33");
					m.put("density", o[5] == null ? "" : o[5]); // System.out.println("QueryFlowDataByMode 34");
					m.put("flow", o[6] == null ? "" : o[6]); // System.out.println("QueryFlowDataByMode 35");
					// m.put("vlane", o[7] == null ? "" : returnVlane(String.valueOf(o[7]),
					// this.sigids));//returnVlaneByDetectorNo
					String vlane = returnVlaneByDetectorNo(String.valueOf(o[8]), String.valueOf(o[7]), sigid);
					if (vlane == null)
						vlane = "";

					m.put("vlane", getChannelInfo(direction, vlane)); // System.out.println("QueryFlowDataByMode 36");
				}
				al.add(m);
			}
			map.put("total", Integer.valueOf(total));// System.out.println("QueryFlowDataByMode 33");
			map.put("rows", al); // System.out.println("QueryFlowDataByMode 44");

			retobj.put("result", map);
		} catch (Exception e) {
			System.out.println("QueryFlowDataByMode "+e.toString());
		}
		return retobj;
	}

	public void setServletRequest(HttpServletRequest arg0) {
		this.request = arg0;

	}
}
