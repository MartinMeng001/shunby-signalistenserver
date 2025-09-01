<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<%
	String path = request.getContextPath();
	session.setAttribute("moduleName", "module.bug");
%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
	<head>
		<title></title>
		<link rel="stylesheet"
			href="../../../jeasyui/thems/default/easyui.css" type="text/css"></link>
		<link rel="stylesheet" href="../../../jeasyui/thems/icon.css"
			type="text/css"></link>
		<script type="text/javascript"
			src="../../../jeasyui/jquery-1.7.2.min.js"></script>
		<script type="text/javascript"
			src="../../../jeasyui/jquery.easyui.min.js"></script>
		<link rel="stylesheet" type="text/css"
			href="../../../CSS/PublicUI.css"></link>
		<link rel="stylesheet" href="../../../CSS/Common.css" type="text/css"></link>
		<link rel="stylesheet" type="text/css"
			href="../../../CSS/stylesheets/css3buttons.css"></link>
		<link rel="stylesheet" type="text/css" href="../../../js/arcgis/claro.css" />

		<link rel='stylesheet' type='text/css'
			href='../../../js/stoppageCalender/fullcalendar/fullcalendar.css' />
		<link rel='stylesheet' type='text/css'
			href='../../../js/stoppageCalender/fullcalendar/fullcalendar.print.css'
			media='print' />
		<link rel="stylesheet" href="../../../CSS/ListPageStyle.css"
			type="text/css"></link>
		<script src="../../../js/common.js" type="text/javascript"></script>
		<script type='text/javascript'
			src='../../../js/stoppageCalender/fullcalendar/fullcalendar.min.js'></script>
		<script type='text/javascript'
			src='../../../js/stoppageCalender/fullcalendar/gcal.js'></script>
		<style type='text/css'>
#loading {
	position: absolute;
	top: 5px;
	right: 5px;
}

#calendarpx {
	width: 750px;
	margin: 0 auto;
}
</style>
	</head>
	<body  style="margin: 0; padding: 0;" class="claro">
		<div id="WinDiv" class="giswindow" title="信号机故障监控"
			style="width: 1000px; vertical-align: top;">
			<div class="gisTitle">
				&nbsp;&nbsp;故障管理 --> 信号机故障监控
			</div>
			<img alt="" src="../../../Image/right-close.png"
				style="float: right; cursor: pointer;" onclick="CloseWinLocal();"/>
			<div style="clear: both;"></div>
			<div id="winpage" class="alldiv">
			<table width="995px" border="0" cellspacing="0" cellpadding="0">
				<tr>
					<td class="emptyRowHeight" colspan="2"></td>
				</tr>
				<tr>
					<td colspan="2">
						<a href="javascript:startListen()" class="button" style="width: 70px"><span
							class="StartListen icon"></span>开启监控</a>
						<a href="javascript:stopListen()" class="button" style="width: 70px"><span
							class="StopListen icon"></span>停止监控</a>
						&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
						<span>监控信息采集倒计时：</span><span id="second">&nbsp;秒</span>
					</td>
				</tr>
				<tr>
					<td class="emptyRowHeight" colspan="2"></td>
				</tr>
				<tr>
					<td style="width: 10px;"></td>
					<td>
						<div id='loading' style='display: none;'>
							loading...
						</div>
						<div id='calendar' style="width: 100%;"></div>
					</td>
				</tr>
			</table>
			<input type="button" id="my-button" style="display:none;"></input>
			</div>
		</div>
		
		<div id="win" class="easyui-window" title="故障内容"
						style="width: 400px; height: 300px"
						data-options="modal:true,closed:true,draggable: false,minimizable:false,maximizable:false,resizable:false,collapsible:false	">
						<table width="380" border="0" cellspacing="0" cellpadding="0">
							   <tr>
								<td class="emptyRowHeight" colspan="3">
								</td>
							</tr>
							    <tr>
							    <td>&nbsp;</td>
							    <td style="font-size:12px">信号机对应路口:</td>
							    <td><input id="signalcrossname" type="text" readonly style="border:none"/></td>
							  </tr>
							    <tr>
							    <td>&nbsp;</td>
							    <td style="font-size:12px">IP:</td>
							    <td><input id="signalip" type="text" readonly style="border:none"/></td>
							  </tr>
							  <tr>
							    <td width="30" >&nbsp;</td>
							    <td style="font-size:12px">发生时间:</td>
							    <td><input id="eventtime" type="text" readonly style="border:none"/></td>
							  </tr>
							   <tr>
								<td class="emptyRowHeight" colspan="3">
								</td>
							</tr>
							  <tr>
							    <td>&nbsp;</td>
							    <td style="font-size:12px">解决时间:</td>
							    <td><input id="solvetime" type="text" readonly style="border:none"/></td>
							  </tr>
							   <tr>
								<td class="emptyRowHeight" colspan="3">
								</td>
							</tr>
							  <tr>
							    <td width="30" >&nbsp;</td>
							    <td width="80" valign="top" style="font-size:12px">故障内容:</td>
							    <td><textarea id="txtContent"  readonly style="width:230px;height:150px;resize:none;border:none"></textarea></td>
							  </tr>							
							</table>

			</div>
	</body>
	<script type='text/javascript'>
	var mytimerVar;
	var mysecondVar;
	var mySecond;
	function startListen(){
		mySecond = 30;
	    mytimerVar = setInterval(function(){reloadpage()},10000);	
	    mysecondVar = setInterval(function(){showsecond()},1000);		
	}
	function stopListen()
	{
		clearInterval(mytimerVar);
		clearInterval(mysecondVar);
		//alert('停止监控');
	}
	function showsecond(){
		if (mySecond==0)
			mySecond=30;
		var displayID=document.getElementById('second');
		var displaydata=mySecond+'秒';
		displayID.innerHTML = displaydata;
		mySecond=mySecond-1;		
	}
	function reloadpage(){
		var CurrentDate = new Date();
		LoadPage("Signalevent!LoadDayJsonList.action?CurrentDate="
				+ CurrentDate);
		//window.print();
		//alert('重新载入一次');
		fullCalendar('changeView', agendaDay);
	}
	function CloseWinLocal() 
	{
		clearInterval(mytimerVar);
		clearInterval(mysecondVar);
		CloseWinAndFooter('Dynamicstoppage');
	}
	$(function() {
		//$.post("Signalevent!Alertpage.action");
		//var CurrentDate = "2012-11-2 08:00:00.0";// document.getElementById("toDate").value;
		//var CurrentDate = new Date();// document.getElementById("toDate").value;
		var CurrentDate = new Date();
		LoadPage("Signalevent!LoadDayJsonList.action?CurrentDate="
				+ CurrentDate);
		fullCalendar('changeView', agendaDay);
	});

	$("#my-button").click(function() {
		var CurrentDate = $("#calendar").fullCalendar("getDate");
		alert("------CurrentDate---------" + CurrentDate);
	});

	function LoadPage(action) {

		$('#calendar').fullCalendar('destroy');
		$('#calendar').fullCalendar(
				{
					height : ($(document).height() - 80),
					aspectRatio : 1.35,
					defaultView : 'agendaDay',
					
					
					allDaySlot:false,
					
				eventClick: function(calEvent) {			
			     $('#win').window('open'); 
			     document.getElementById("signalcrossname").value=calEvent.crossname;	 
			     document.getElementById("signalip").value=calEvent.signalip;	
				 document.getElementById("txtContent").value=calEvent.content;	
				 
				 document.getElementById("eventtime").value=new Date(calEvent.start).format("yyyy-MM-dd hh:mm:ss");	
				 if(calEvent.solvetime==null)
				 document.getElementById("solvetime").value="";
				 else
				 document.getElementById("solvetime").value=new Date(calEvent.solvetime).format("yyyy-MM-dd hh:mm:ss") ;					
			},										 
		
													
					events : function(start, end, callback) {
						$("#calendar").fullCalendar('removeEvents');
						$.ajax( {
							url : action,
							type : 'POST',
							success : function(data) {
				
								//正确格式：data='[{eventid: "11",eventcode:"title12",eventtime: "2012-11-1 08:00:00.0",solvetime: "2012-11-1 08:30:00.0"},{eventid: "12",eventcode:"title124",eventtime: "2012-11-30 00:00:00.0",solvetime: "2012-11-31 00:00:00.0"}]';
								//错误格式：data='[{"eventtime":"2012-11-29 08:00:00.0","eventcode":123,"eventvalue":12324,"eventno":12,"eventid":11,"solvetime":"2012-11-28 10:00:00.0"},{"eventtime":"2012-11-30 00:00:00.0","eventcode":124,"eventvalue":12124,"eventno":23,"eventid":12,"solvetime":"2012-11-31 00:00:00.0"}]';
								var dataNew='[';
			               		var dataText1="信号机路口名：";
			               		var dataText2="IP:"
								var dataNew = '[';
								for ( var i = 0; i < data.rows.length; i++) {
									if (i == 0)
										dataNew = dataNew + '{eventid:"'
												+ data.rows[i].eventid+'",eventcrossname:"'+data.rows[i].signalcrossname+'",eventsignalip:"'+data.rows[i].signalip
												+ '",eventno:"'
												+ data.rows[i].eventnocontent+'_'+data.rows[i].eventchildnocontent+'('+data.rows[i].eventcontent
												+ ')",eventtime:"'
												+ data.rows[i].eventtime
												+ '",solvetime:"'
												+ data.rows[i].solvetime + '",eventcontent:"'+data.rows[i].eventcontent+'"}'
									else
										dataNew = dataNew + ',{eventid:"'
												+ data.rows[i].eventid+'",eventcrossname:"'+data.rows[i].signalcrossname+'",eventsignalip:"'+data.rows[i].signalip
												+ '",eventno:"'
												+ data.rows[i].eventnocontent+'_'+data.rows[i].eventchildnocontent+'('+data.rows[i].eventcontent
												+ ')",eventtime:"'
												+ data.rows[i].eventtime
												+ '",solvetime:"'
												+ data.rows[i].solvetime + '",eventcontent:"'+data.rows[i].eventcontent+'"}'
								}
								var dataNew = dataNew + ']';
								var obj = eval(dataNew);
								$(obj).each(
										function() {
											var obj1 = new Object();
											obj1.id = this.eventid;
											obj1.title = dataText1+this.eventcrossname+","+dataText2+this.eventsignalip+","+this.eventno;
											obj1.start = $.fullCalendar
													.parseDate(this.eventtime);
											obj1.end = $.fullCalendar
													.parseDate(this.eventtime);
											obj1.allDay = false;
											obj1.solvetime = $.fullCalendar.parseDate(this.solvetime);
											obj1.content = this.eventcontent;
					  						obj1.crossname = this.eventcrossname;
					  						obj1.signalip = this.eventsignalip;
											$("#calendar").fullCalendar(
													'renderEvent', obj1, true);//把从后台取出的数据进行封装以后在页面上以fullCalendar的方式进行显示   
										});
							}
						});
					}
				});
	}
</script>
</html>
