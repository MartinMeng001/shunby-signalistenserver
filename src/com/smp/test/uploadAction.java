package com.smp.test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.context.ApplicationContext;

import com.alibaba.fastjson.JSONObject;
import com.opensymphony.xwork2.ActionSupport;
import com.smp.common.MyApplicationContextUtil;
import com.smp.common.TimeHelper;
import com.smp.sysSet.domain.Eventtype;
import com.smp.sysSet.serviceImpl.CommonService;
import com.smp.sysSet.serviceImpl.DetectionDataService;
import com.smp.sysSet.serviceImpl.EventtypeService;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;
import com.smp2.annuniatorService.toolsZX._5U.CMD_5U_001_SignalBaseInformation_get;
import com.smp2.annuniatorService.toolsZX.common.CMD_DirectionManualControl;

import communicate.CommunicateAction;

public class uploadAction extends ActionSupport {

	// 获取上传的文件
	private File file;

	// 获取上传文件的名字
	private String fileFileName;

	// 获取上传文件的类型
	private String fileContentType;

	// 获取上传文件的主题
	private String title;

	// 统计上传CSV文件的列数
	private int columnCount = 0;

	// 用于存放CSV文件的List
	private ArrayList<String[]> csvList;

	private JSONObject resultObj;
	// 用于导出文件的流
	ByteArrayOutputStream baos = null;

	public int getColumnCount() {
		return columnCount;
	}

	public void setColumnCount(int columnCount) {
		this.columnCount = columnCount;
	}

	public ArrayList<String[]> getCsvList() {
		return csvList;
	}

	public void setCsvList(ArrayList<String[]> csvList) {
		this.csvList = csvList;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public File getFile() {
		return file;
	}

	public void setFile(File file) {
		this.file = file;
	}

	public String getFileFileName() {
		return fileFileName;
	}

	public void setFileFileName(String fileFileName) {
		this.fileFileName = fileFileName;
	}

	public String getFileContentType() {
		return fileContentType;
	}

	public void setFileContentType(String fileContentType) {
		this.fileContentType = fileContentType;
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

	@Override
	public String execute() throws Exception {

		return SUCCESS;
	}

	/**
	 * CSVFile Download
	 * 
	 * @return
	 */
	public String writeCSVFile() {

		try {
			/*
			 * baos = new ByteArrayOutputStream(); CsvWriter cw = new CsvWriter(baos, ',',
			 * Charset.forName("SJIS")); String[] contents = { "zhangsan", "123456", "1111",
			 * "Shanghai" }; cw.writeRecord(contents, true); cw.writeRecord(contents, true);
			 * cw.close();
			 */
		} catch (Exception e) {
			e.printStackTrace();
		}
		return SUCCESS;
	}

	/*
	 * public String WriteExcelFile() throws Exception { try {
	 * 
	 * 
	 * baos = new ByteArrayOutputStream(); CsvWriter cw = new CsvWriter(baos, ',',
	 * Charset.forName("GBK")); String[] contents = {"故障类型", "故障子类型",
	 * "故障附加信息","故障发生时间", "故障消除时间" }; cw.writeRecord(contents, true);
	 * 
	 * List<Signalevent> arrlist = new SignaleventService().FindAll(); for (int i =
	 * 0; i < arrlist.size(); i++) { Signalevent model = arrlist.get(i);
	 * //contents[0] = String.valueOf(model.getEventcode()); contents[0] =
	 * String.valueOf(new CommunicateAction().GetEventType(model.getEventno()));
	 * Eventtype eventtype=new
	 * EventtypeService().FindByChildNo(model.getEventno(),model.getEventchildno()!=
	 * null? model.getEventchildno():0); contents[1] =
	 * String.valueOf(eventtype!=null? eventtype.getName():""); contents[2] =
	 * String.valueOf(model.getEventcontent()!=null?model.getEventcontent():"");
	 * contents[3] =
	 * String.valueOf(model.getEventtime()!=null?TimeHelper.format(model.
	 * getEventtime()):""); contents[4] =
	 * String.valueOf(model.getSolvetime()!=null?TimeHelper.format(model.
	 * getSolvetime()):"");
	 * 
	 * cw.writeRecord(contents, true); }
	 * 
	 * 
	 * cw.close(); } catch (IOException e) { e.printStackTrace(); } return SUCCESS;
	 * }
	 */

	public String ExportSignalEventCSVFile() throws Exception {

		/*
		 * baos = new ByteArrayOutputStream(); try { // 创建一个Excel文件 WritableWorkbook
		 * createBook = Workbook.createWorkbook(baos); // 创建一个sheet WritableSheet ws =
		 * createBook.createSheet("first", 0);
		 * 
		 * try { // List<Signalevent> arrlist = new SignaleventService().FindAll();
		 * String sql =
		 * "select c.name, b.ip, a.eventno,a.eventchildno,a.eventcontent, a.eventtime,a.solvetime"
		 * +
		 * " from signalevent a join signal b on a.sigid=b.sigid join bas_cross c on b.crossid= c.crossid where b.isactive = 1 "
		 * + " order by a.eventtime desc, c.name asc"; List<Object[]> arrlist = new
		 * CommonService().execSQLQuery(sql, null);
		 * 
		 * Label lb01 = new Label(0, 0, "信号机"); Label lb11 = new Label(1, 0, "故障类型");
		 * Label lb21 = new Label(2, 0, "故障子类型"); Label lb31 = new Label(3, 0,
		 * "故障附加信息"); Label lb41 = new Label(4, 0, "故障发生时间"); Label lb51 = new Label(5,
		 * 0, "故障消除时间");
		 * 
		 * ws.addCell(lb01); ws.addCell(lb11); ws.addCell(lb21); ws.addCell(lb31);
		 * ws.addCell(lb41); ws.addCell(lb51);
		 * 
		 * for (int i = 0; i < arrlist.size(); i++) { Object[] obj = arrlist.get(i);
		 * Label lb0 = new Label(0, i + 1, String.valueOf(obj[0])); Label lb1 = new
		 * Label(1, i + 1, String .valueOf(new
		 * CommunicateAction().GetEventType(Integer.valueOf(String.valueOf(obj[2])))));
		 * Eventtype eventtype = new
		 * EventtypeService().FindByChildNo(Integer.valueOf(String.valueOf(obj[2])),
		 * obj[3] != null ? Integer.valueOf(String.valueOf(obj[3])) : 0); Label lb2 =
		 * new Label(2, i + 1, String.valueOf(eventtype != null ? eventtype.getName() :
		 * "")); Label lb3 = new Label(3, i + 1, String.valueOf(obj[4] != null ?
		 * String.valueOf(obj[4]) : "")); Label lb4 = new Label(4, i + 1,
		 * String.valueOf(obj[5] != null ? String.valueOf(obj[5]) : "")); Label lb5 =
		 * new Label(5, i + 1, String.valueOf(obj[6] != null ? String.valueOf(obj[6]) :
		 * ""));
		 * 
		 * ws.addCell(lb0); ws.addCell(lb1); ws.addCell(lb2); ws.addCell(lb3);
		 * ws.addCell(lb4); ws.addCell(lb5); }
		 * 
		 * // 设置列宽 ws.setColumnView(0, 10); ws.setColumnView(1, 20); ws.setColumnView(2,
		 * 30); ws.setColumnView(3, 60); ws.setColumnView(4, 20); ws.setColumnView(5,
		 * 20);
		 * 
		 * // 将数据写到Excel文件中 createBook.write(); createBook.close(); } catch
		 * (RowsExceededException e) { e.printStackTrace(); } catch (WriteException e) {
		 * e.printStackTrace(); }
		 */

		/*
		 * } catch (IOException e) { e.printStackTrace(); }
		 */

		return SUCCESS;
	}

	public String ExportTrifficFlowCSVFile() throws Exception {

		/*
		 * baos = new ByteArrayOutputStream(); try { // 创建一个Excel文件 WritableWorkbook
		 * createBook = Workbook.createWorkbook(baos); // 创建一个sheet WritableSheet ws =
		 * createBook.createSheet("first", 0);
		 * 
		 * try { List<Object[]> arrlist = new DetectionDataService().Query(sigids,
		 * fromdate, todate, 0, 0);
		 * 
		 * Label lb11 = new Label(0, 0, "检测路口"); Label lb21 = new Label(1, 0, "检测时间");
		 * Label lb31 = new Label(2, 0, "方向"); Label lb41 = new Label(3, 0,
		 * "速度(公里/小时)"); Label lb51 = new Label(4, 0, "占有率(%)"); Label lb61 = new
		 * Label(5, 0, "交通密度(%)"); Label lb71 = new Label(6, 0, "流量(辆/小时)");
		 * 
		 * ws.addCell(lb11); ws.addCell(lb21); ws.addCell(lb31); ws.addCell(lb41);
		 * ws.addCell(lb51); ws.addCell(lb61); ws.addCell(lb71);
		 * 
		 * for (int i = 0; i < arrlist.size(); i++) { Object[] o = arrlist.get(i); Label
		 * lb1 = new Label(0, i + 1, String.valueOf(o[0])); Label lb2 = new Label(1, i +
		 * 1, String.valueOf(o[1] != null ? TimeHelper.format((java.util.Date) o[1]) :
		 * "")); Label lb3 = new Label(2, i + 1, String.valueOf(o[2] != null ?
		 * returnDirection(String.valueOf(o[2])) : "")); Label lb4 = new Label(3, i + 1,
		 * String.valueOf(o[3] != null ? o[3] : "")); Label lb5 = new Label(4, i + 1,
		 * String.valueOf(o[4] != null ? o[4] : "")); Label lb6 = new Label(6, i + 1,
		 * String.valueOf(o[5] != null ? o[5] : "")); Label lb7 = new Label(6, i + 1,
		 * String.valueOf(o[6] != null ? o[6] : ""));
		 * 
		 * ws.addCell(lb1); ws.addCell(lb2); ws.addCell(lb3); ws.addCell(lb4);
		 * ws.addCell(lb5); ws.addCell(lb6); ws.addCell(lb7); } // 设置列宽
		 * ws.setColumnView(0, 20); ws.setColumnView(1, 30); ws.setColumnView(2, 80);
		 * ws.setColumnView(3, 20); ws.setColumnView(4, 20); ws.setColumnView(5, 20);
		 * ws.setColumnView(6, 20);
		 * 
		 * // 将数据写到Excel文件中 createBook.write(); createBook.close(); } catch
		 * (RowsExceededException e) { e.printStackTrace(); } catch (WriteException e) {
		 * e.printStackTrace(); }
		 * 
		 * } catch (IOException e) { e.printStackTrace(); }
		 */

		return SUCCESS;
	}

	private String returnDirection(String direct) {
		String stringDirect = "";
		if (direct.equals("1"))
			stringDirect = "北";
		else if (direct.equals("2"))
			stringDirect = "东北";
		else if (direct.equals("4"))
			stringDirect = "东";
		else if (direct.equals("5"))
			stringDirect = "东南";
		else if (direct.equals("7"))
			stringDirect = "南";
		else if (direct.equals("8"))
			stringDirect = "西南";
		else if (direct.equals("A"))
			stringDirect = "西";
		else if (direct.equals("B"))
			stringDirect = "西北";
		return stringDirect;
	}

	/**
	 * get the InputStream
	 * 
	 * @return
	 */
	public InputStream getInputStream() {
		InputStream is = null;
		// 将OutputStream转为InputStream
		is = new ByteArrayInputStream(baos.toByteArray());
		return is;
	}

	/**
	 * Write Excel File
	 * 
	 * @return
	 */
	public String WriteExcelFile() {

		/*
		 * baos = new ByteArrayOutputStream(); try { // 创建一个Excel文件 WritableWorkbook
		 * createBook = Workbook.createWorkbook(baos); // 创建一个sheet WritableSheet ws =
		 * createBook.createSheet("first", 0);
		 * 
		 * try { Label lb1 = new Label(0, 0, "wanglei"); ws.addCell(lb1); Label lb2 =
		 * new Label(1, 0, "123456"); ws.addCell(lb2); Label lb3 = new Label(2, 0,
		 * "11111"); ws.addCell(lb3); Label lb4 = new Label(3, 0, "Shanghai");
		 * ws.addCell(lb4);
		 * 
		 * Label lb5 = new Label(0, 1, "zhangsan"); ws.addCell(lb5); Label lb6 = new
		 * Label(1, 1, "123456"); ws.addCell(lb6); Label lb7 = new Label(2, 1, "22222");
		 * ws.addCell(lb7); Label lb8 = new Label(3, 1, "Beijing"); ws.addCell(lb8); //
		 * 将数据写到Excel文件中 ws.setColumnView(0, 150); ws.setColumnView(1, 250);
		 * ws.setColumnView(2, 300); ws.setColumnView(3, 120); ws.setColumnView(4, 120);
		 * 
		 * createBook.write(); createBook.close(); } catch (RowsExceededException e) {
		 * e.printStackTrace(); } catch (WriteException e) { e.printStackTrace(); }
		 * 
		 * } catch (IOException e) { e.printStackTrace(); }
		 */

		return SUCCESS;
	}
	static protected WebSocketClientStart getWebSocket4AnnuniatorServer() {
		ApplicationContext context = MyApplicationContextUtil.getContext();
		WebSocketClientStart wsClient = (WebSocketClientStart) context.getBean("websocketclient");
		return wsClient;
	}
	public String test() throws Exception {

		Map<String, Object> map = new HashMap<>();

		map.put("total", 10);
		map.put("rows", "ok");

		// map = Common.SetButtonSatus(map);
		resultObj = new JSONObject(map);
		System.out.println(resultObj.toString());
		setResultObj(resultObj);

		return SUCCESS;
	}
	public String test5U001() throws Exception{
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_001_SignalBaseInformation_get cmd = new CMD_5U_001_SignalBaseInformation_get();
		String retstr = cmd.test("", wsClient);
		resultObj = JSONObject.parseObject(retstr);
		return SUCCESS;
	}
	
	public String testGuard() throws Exception{
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_DirectionManualControl cmd = new CMD_DirectionManualControl();	
		String retstr = cmd.test(0, "192.168.2.132", wsClient);
		resultObj = JSONObject.parseObject(retstr);
		return SUCCESS;
	}

	public void setResultObj(JSONObject resultObj) {
		this.resultObj = resultObj;
	}
}
