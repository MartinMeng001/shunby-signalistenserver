package com.smp.sysSet.action;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;

import org.apache.struts2.ServletActionContext;
import org.apache.struts2.interceptor.ServletRequestAware;
import org.springframework.web.context.ServletContextAware;

import com.opensymphony.xwork2.ModelDriven;
import com.smp.base.BaseAction;
import com.smp.sysSet.domain.Signalvideo;
import com.smp.sysSet.serviceImpl.DetectionDataService;

import experiments.period;

// Import FastJSON instead of net.sf.json
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.JSON;

public class FlowperiodAction extends BaseAction implements
		ModelDriven<Signalvideo>, ServletRequestAware,ServletContextAware {
	private static final long serialVersionUID = -2935007868903382201L;
	private String Afilepath;
	public String getAfilepath() {
		return Afilepath;
	}

	public void setAfilepath(String afilepath) {
		Afilepath = afilepath;
	}

	period period = new period();	
	public period getPeriod() {
		return period;
	}

	public void setPeriod(period period) {
		this.period = period;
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


	int[] periodlist = new int[8];

	@Override
	protected void ListpageInAction() throws Exception {

	}
	private static double[] divideTime(double[] flow, int num) {
		double sum = 0;
		int n = flow.length;
		double[][] X = new double[n][n];
		double[][] D = new double[n][n];
		for (int i = 0; i < n; i++) {
			sum = 0;
			for (int j = i; j < n; j++) { sum += flow[j]; X[i][j] = sum / (j - i + 1); }
		}

		for (int i = 0; i < n; i++) {
			for (int j = i; j < n; j++) {
				sum = 0;
				for (int k = i; k <= j; k++) sum += (flow[k] - X[i][j]) * (flow[k] - X[i][j]);
				D[i][j] = sum;
			}
		}

		double[][] H = new double[num][n];
		int[][] M = new int[num][n];
		for (int i = 0; i < num; i++) {
			for (int j = 0; j < n; j++) {
				if (i == 0) { H[i][j] = D[i][j];} 
				else { H[i][j] = 0; }
			}
		}

		double minVal = 0;
		int min = 0;
		for (int k = 1; k < num; k++) {
			for (int m = k; m < n; m++) {
				minVal = Double.MAX_VALUE;
				min = -1;
				for (int i = k - 1; i < m; i++) {
					if (minVal > H[k - 1][i] + D[i + 1][m]) { minVal = H[k - 1][i] + D[i + 1][m]; min = i; }
				}
				H[k][m] = minVal;
				M[k][m] = min;
			}
		}

		n = n - 1;
		double[] result = new double[num];
		result[0] = H[num - 1][n];
		int k = 1;
		System.out.println("val:" + result[0]);
		while (num > 1) {	
			result[k++] = M[num - 1][n];
			System.out.println("M:" + M[num - 1][n]+","+flow[M[num - 1][n]]);
			n = M[num - 1][n];
			num = num - 1;
		}

		// System.out.println("val:" +
		// (D[0][5]+D[6][18]+D[19][30]+D[31][41]+D[42][50]+D[51][53]));
		
		return result;
	}

    @SuppressWarnings("unchecked")
	public String GetDeviceTime() throws Exception {
    	try
    	{
	    	List<Map<String, Object>> arrlist = new ArrayList<>();//new DetectionDataService().GetPeriod(sigids, fromdate + " 00:00:00", todate + " 23:59:59");
	    	ArrayList<Integer> flowList = new ArrayList<Integer>();
	    	System.out.println("dataAll="+arrlist.size());
	    	for (int i = 0; i < arrlist.size(); i++) {
	    		Integer flow=0;
	    		Map<String, Object> map = arrlist.get(i);
				Iterator<Map.Entry<String, Object>> it = map.entrySet().iterator();
				while (it.hasNext()) {
					Map.Entry<String, Object> entry = it.next();
					if (entry.getKey().toString().equals("fromtime")|| entry.getKey().toString().equals("totime")) {}
					else
					{
						if(!entry.getValue().equals(" ")){flow+=Integer.valueOf(entry.getValue().toString());}
					}
				}
	    		flowList.add(flow);
	    	}
	    	System.out.println("find data="+flowList.size());

//	    	Object [] objs=flowList.toArray();
//	    	double[] flow = new double[objs.length];
//	    	for(int i=0;i<objs.length;i++)
//	    	{
//	    		flow[i]= Double.valueOf(objs[i].toString());
//	    	}
	    	//Test
	    	double[] flow = new double[286];
	    	for(int i=0;i<286;i++)
	    	{
	    		flow[i]= Double.valueOf(100+i*10);
	    	}
	    	double[] rs = divideTime(flow,Integer.valueOf(ServletActionContext.getRequest().getParameter("sd")));
	        double[] reorder = new double[rs.length-1];
	        for(int i=0;i<rs.length-1;i++)
	        {
	        	reorder[i] = rs[i+1];
	        }
	        Arrays.sort(reorder);   
	        ArrayList<Map<String, Object>> al = new ArrayList<Map<String, Object>>();
			Map<String, Object> map = new HashMap<String, Object>();
			for(int i=0;i<reorder.length;i++)
			{
				Map<String, Object> m = new HashMap<String, Object>();
				if(i==0)
				{
				  m.put("startTime", arrlist.get(0).get("fromtime"));
				}else
				{
					m.put("startTime", arrlist.get((int)reorder[i-1]).get("totime"));
				}
				m.put("totime", arrlist.get((int)reorder[i]).get("totime"));
				al.add(m);
			}
			Map<String, Object> m = new HashMap<String, Object>();
			m.put("startTime", arrlist.get((int)reorder[reorder.length-1]).get("totime"));
			m.put("totime", arrlist.get(arrlist.size()-1).get("totime"));
			al.add(m);
			
			map.put("zb",rs[0]);
			map.put("total", arrlist.size());
		    map.put("rows", al);
		    
		    // Convert to JSON using FastJSON
		    resultObj = (JSONObject) JSON.toJSON(map);
		    System.out.println(resultObj.toString());
		    setResultObj(resultObj); 
    	}
    	catch(Exception e)
    	{
    		System.out.println(e.toString());
    	}

	    return "jsonloadlist";
	}
	@SuppressWarnings("unchecked")
	@Override
	protected void LoadJsonListInAction() throws Exception {
		String flow1 = "";
		String flow2 = "";
		String flow4 = "";
		String flow5 = "";
		String flow7 = "";
		String flow8 = "";
		String flowA = "";
		String flowB = "";

		String filePath = Afilepath;

		// kangyf update 2013-7-30
		List<Map<String, Object>> arrlist = new ArrayList<>();	// new DetectionDataService().GetPeriod(sigids, fromdate + " 00:00:00", todate + " 23:59:59");
		// kangyf update 2013-7-30 end
		String filepath = filePath;

		String filaname = filepath + "tmp.txt";
		try {
			Integer periodrows = arrlist.size();
			Integer periodcolumns = 0;

			FileWriter fos;
			try {
				fos = new FileWriter(filaname);
				for (int i = 0; i < arrlist.size(); i++) {
					Map<String, Object> map = arrlist.get(i);
					Iterator<Map.Entry<String, Object>> it = map.entrySet().iterator();
					Integer isfirst = 1;
					while (it.hasNext()) {
						Map.Entry<String, Object> entry = it.next();
						if (entry.getKey().toString().equals("fromtime")
								|| entry.getKey().toString().equals("totime")) {
						} else {
							if (i == 0) {
								periodcolumns = periodcolumns + 1;
							}

							if (isfirst == 1) {
								fos.write(entry.getValue().toString());
								isfirst = isfirst + 1;
							} else {
								fos.write("	" + entry.getValue().toString());
							}

							//处理返回各个方向曲线数据
							if(entry.getKey().toString().equals("flow1") ){
								if (i==0){
									flow1= "["+ entry.getValue().toString();
								}else{
									flow1= flow1 + "," + entry.getValue().toString();
								}
							}
							if(entry.getKey().toString().equals("flow2") ){
								if (i == 0) {
									flow2 = "[" + entry.getValue().toString();
								} else {
									flow2 = flow2 + "," + entry.getValue().toString();
								}
							}
							if (entry.getKey().toString().equals("flow4")) {
								if (i == 0) {
									flow4 = "[" + entry.getValue().toString();
								} else {
									flow4 = flow4 + "," + entry.getValue().toString();
								}
							}
							if (entry.getKey().toString().equals("flow5")) {
								if (i == 0) {
									flow5 = "[" + entry.getValue().toString();
								} else {
									flow5 = flow5 + "," + entry.getValue().toString();
								}
							}
							if (entry.getKey().toString().equals("flow7")) {
								if (i == 0) {
									flow7 = "[" + entry.getValue().toString();
								} else {
									flow7 = flow7 + "," + entry.getValue().toString();
								}
							}
							if (entry.getKey().toString().equals("flow8")) {
								if (i == 0) {
									flow8 = "[" + entry.getValue().toString();
								} else {
									flow8 = flow8 + "," + entry.getValue().toString();
								}
							}
							if (entry.getKey().toString().equals("flowa")) {
								if (i == 0) {
									flowA = "[" + entry.getValue().toString();
								} else {
									flowA = flowA + "," + entry.getValue().toString();
								}
							}
							if (entry.getKey().toString().equals("flowb")) {
								if (i == 0) {
									flowB = "[" + entry.getValue().toString();
								} else {
									flowB = flowB + "," + entry.getValue().toString();
								}
							}
						}
					}

					if (i == arrlist.size() - 1) {
						if (!flow1.equals("")) {
							flow1 = flow1 + "]";
						}
						if (!flow2.equals("")) {
							flow2 = flow2 + "]";
						}
						if (!flow4.equals("")) {
							flow4 = flow4 + "]";
						}
						if (!flow5.equals("")) {
							flow5 = flow5 + "]";
						}
						if (!flow7.equals("")) {
							flow7 = flow7 + "]";
						}
						if (!flow8.equals("")) {
							flow8 = flow8 + "]";
						}
						if (!flowA.equals("")) {
							flowA = flowA + "]";
						}
						if (!flowB.equals("")) {
							flowB = flowB + "]";
						}
					} else {
						fos.write("\r\n");
					}
				}
				fos.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
			periodlist = period.CallPeriod(filaname, periodrows, periodcolumns);
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println(e.toString());
		} finally {
			File file = new File(filaname);
			if (file.exists()) {
				file.delete();
			}
		}

		ArrayList<Map<String, Object>> al = new ArrayList<Map<String, Object>>();
		Map<String, Object> map = new HashMap<String, Object>();
		for (int i = 0; i < periodlist.length; i++) {
			if (periodlist[i] > 0) {
				Map<String, Object> m = new HashMap<String, Object>();
				m.put("periodno", periodlist[i]);
				m.put("periodtime", periodlist[i]);
				al.add(m);
			}
		}
		
		map.put("periodtotal", arrlist.size());
		map.put("periodrows", arrlist);
		map.put("total", periodlist.length +1);
		map.put("rows", al);
		map.put("flow1", flow1);
		map.put("flow2", flow2);
		map.put("flow4", flow4);
		map.put("flow5", flow5);
		map.put("flow7", flow7);
		map.put("flow8", flow8);
		map.put("flowA", flowA);
		map.put("flowB", flowB);

		// Convert to JSON using FastJSON
		resultObj = (JSONObject) JSON.toJSON(map);
		System.out.println(resultObj.toString());
		setResultObj(resultObj);
	}

	@Override
	protected void LoadJsonInitInAction() throws Exception {

	}

	public void setServletRequest(HttpServletRequest arg0) {
		this.request = arg0;

	}

	public Signalvideo getModel() {
		return null;
	}

	public void setServletContext(ServletContext arg0) {
		Afilepath = arg0.getRealPath("/");
	}
}