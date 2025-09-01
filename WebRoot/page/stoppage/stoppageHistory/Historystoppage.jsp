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
			href="../../../jeasyui/thems/gray/easyui.css" type="text/css"></link>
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
		<div id="WinDiv" class="giswindow" title="信号机故障历史"
			style="width: 1000px; vertical-align: top;">
			<div class="gisTitle">
				&nbsp;&nbsp;故障管理 --> 信号机故障历史
			</div><img alt="" src="../../../Image/right-close.png"
				style="float: right; cursor: pointer;" onclick="CloseWinAndFooter('Historystoppage');"/>
			<div style="clear: both;"></div>
			<div id="winpage" class="alldiv" >
	
			<table width="995px" border="0" cellspacing="0" cellpadding="0">
				<tr>
					<td class="emptyRowHeight" colspan="6"></td>
				</tr>
				<tr>
					<td style="width: 10px;"></td>
					<td style="width: 80px;">
						查询方式：
					</td>
					<td style="width: 150px;">
						<select name="selType" id="selType" style="width: 100px"
							onchange=getSel('selType');
>
							<option value="1" selected>
								日期
							</option>
							<option value="2">
								故障类型
							</option>
							<option value="3">
								信号机
							</option>
						</select>
					</td>
					<td style="width: 400px;">
						<div id="divTime" style="display: block">
							<input id="fromDate" class="easyui-datetimebox"
								style="width: 150px" />
							-
							<!-- 	<input id="toDate" class="easyui-datetimebox" 
								type="text" data-options="required:true" style="width: 150px" /> -->
							<input id="toDate" class="easyui-datetimebox"
								style="width: 150px">
						</div>

						<div id="divFaultType" style="display: none">
							<select id="selFaultType" style="width: 170px">
								<option value="1">
									故障类型1
								</option>
								<option value="2">
									故障类型2
								</option>
							</select>
						</div>
						<div id="divSemaphore" style="display: none">
							<select id="selSignal" style="width: 170px;">
								<option value="1">
									信号机1
								</option>
								<option value="2">
									信号机2
								</option>
							</select>
						</div>
					</td>
					<td style="width: 170px;">
						<a href="javascript:Query()" class="button"><span
							class="Query icon"></span>查 询</a>
						
					</td>
					<td>
						<a href="exportsignalevent!ExportSignalEventCSVFile.action" class="button" >全部导出</a>&nbsp;
					</td>
				</tr>
				<tr>
					<td class="emptyRowHeight" colspan="6"></td>
				</tr>
				<tr>
					<td style="width: 10px;"></td>
					<td colspan="5">
						<div id='loading' style='display: none;'>
							loading...
						</div>
						<div><span id="totalnum"></span><br/></div>
						<div id="calendar" style="position:relative; height:450px; overflow:auto">
					
						</div>
					</td>
				</tr>
			</table>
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
							    <td style="font-size:12px">故障信号机:</td>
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
    <script type="text/javascript" src="../../../jeasyui/locale/easyui-lang-zh_CN.js"></script>
	<script type='text/javascript'>
	$(function() {
		//$.post("Signalevent!Historypage.action");		
		//LoadPage("Signalevent!LoadAllJsonList.action");		
	});
	
	function LoadPage(action) {	
	
	document.getElementById("totalnum").innerHTML="<span style='color:red;'>正在查询中，请等待</span>";
		$('#calendar').fullCalendar('destroy');	
		$('#calendar').fullCalendar({				 
			height: 500,
			aspectRatio: 1.35,	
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
			events: function(start, end, callback) {
				$("#calendar").fullCalendar('removeEvents');	
					
				$.ajax({
	            	url: action,
	               	type: 'POST',	               	
	               	success:function(data) {
	               	    document.getElementById("totalnum").innerHTML = "故障总条数："+data.total;
	               	    
						//正确格式：data='[{eventid: "11",eventcode:"title12",eventtime: "2012-11-1 08:00:00.0",solvetime: "2012-11-1 08:30:00.0"},{eventid: "12",eventcode:"title124",eventtime: "2012-11-30 00:00:00.0",solvetime: "2012-11-31 00:00:00.0"}]';
						//错误格式： data='[{"eventtime":"2012-11-29 00:00:00.0","eventcode":123,"eventvalue":12324,"eventno":12,"eventid":11,"solvetime":"2012-11-30 00:00:00.0"},{"eventtime":"2012-11-30 00:00:00.0","eventcode":124,"eventvalue":12124,"eventno":23,"eventid":12,"solvetime":"2012-11-31 00:00:00.0"}]';
	               		var dataNew='[';
	               		var dataText1="故障信号机：";
	               		var dataText2="IP:"
	               		for(var i=0;i<data.rows.length;i++){
	               			if(i==0)
	               				dataNew=dataNew+'{eventid:"'+data.rows[i].eventid+'",eventcrossname:"'+data.rows[i].signalcrossname+'",eventsignalip:"'+data.rows[i].signalip+'",eventno:"'+data.rows[i].eventnocontent+'_'+data.rows[i].eventchildnocontent+'('+data.rows[i].eventcontent+')",eventtime:"'+data.rows[i].eventtime+'",solvetime:"'+data.rows[i].solvetime+'",eventcontent:"'+data.rows[i].eventcontent+'"}'
	               			else

	               				dataNew=dataNew+',{eventid:"'+data.rows[i].eventid+'",eventcrossname:"'+data.rows[i].signalcrossname+'",eventsignalip:"'+data.rows[i].signalip+'",eventno:"'+data.rows[i].eventnocontent+'_'+data.rows[i].eventchildnocontent+'('+data.rows[i].eventcontent+')",eventtime:"'+data.rows[i].eventtime+'",solvetime:"'+data.rows[i].solvetime+'",eventcontent:"'+data.rows[i].eventcontent+'"}'
	               		}
	               		var	dataNew=dataNew+']';	               		
			           	var obj = eval(dataNew);
			           	
						$(obj).each(function(){
							var obj1 = new Object();
					  		obj1.id = this.eventid;
					  		obj1.title = dataText1+this.eventcrossname+","+dataText2+this.eventsignalip+","+this.eventno;
					  		obj1.start = $.fullCalendar.parseDate(this.eventtime);
	               			obj1.end = $.fullCalendar.parseDate(this.solvetime);
	               			obj1.solvetime = $.fullCalendar.parseDate(this.solvetime);
					  		obj1.content = this.eventcontent;
					  		obj1.crossname = this.eventcrossname;
					  		obj1.signalip = this.eventsignalip;
					  		$("#calendar").fullCalendar('renderEvent',obj1,true);//把从后台取出的数据进行封装以后在页面上以fullCalendar的方式进行显示   
				    	});                  
	            	   //callback(events);           		
	               	}
	           	});
			}  
		});  
	}
</script>

	<script type='text/javascript'> 
	var  eventtypelist;
	function getSel(radId) {
		var selTypeValue = document.getElementById("selType").value ;
		if(selTypeValue=="1"){
			document.getElementById("divTime").style.display="block";
			document.getElementById("divFaultType").style.display="none";
			document.getElementById("divSemaphore").style.display="none";
		}
		else if(selTypeValue=="2"){
			document.getElementById("divTime").style.display="none";
			document.getElementById("divFaultType").style.display="block";
			document.getElementById("divSemaphore").style.display="none";
			
			var selectObj = document.getElementById("selFaultType");
			selectObj.options.length = 0;//删除所有选项option		
			$.post("Signalevent!LoadJsonEventType.action", function(data) {	
			    eventtypelist = data.rows;		
				for ( var i = 0; i < data.rows.length; i++) {
					selectObj.add(new Option(data.rows[i].eventname.toString(),data.rows[i].eventcode));
				}
			});
		}
		else if(selTypeValue=="3"){
			document.getElementById("divTime").style.display="none";
			document.getElementById("divFaultType").style.display="none";
			document.getElementById("divSemaphore").style.display="block";
			
			var selectObj = document.getElementById("selSignal");
			selectObj.options.length = 0;//删除所有选项option		
			$.post("Signalevent!LoadJsonSignal.action", function(data) {
				for ( var i = 0; i < data.rows.length; i++) {
					selectObj.add(new Option(data.rows[i].code.toString(),data.rows[i].sigid));
				}
			});
		}
	}
	function Export(){
	    $.post("exportsignalevent!ExportSignalEventCSVFile.action");
	}
	function Query() {
		var selTypeValue = document.getElementById("selType").value ;
		if(selTypeValue=="1"){
			//$('#dt').datetimebox('setValue', '6/1/2012 12:30:56');	// 设置datetimebox 值
			var fromdate = $('#fromDate').datetimebox('getValue');						
			var todate = $('#toDate').datetimebox('getValue');
			LoadPage("Signalevent!LoadConditionJsonList.action?fromDate=" + fromdate+"&&toDate="+todate);
		}
		else if(selTypeValue=="2"){
			var EVENTCODE = document.getElementById("selFaultType").value;
		//alert(EVENTCODE);
				for ( var i = 0; i < eventtypelist.length; i++) {
				   //alert(eventtypelist[i].eventcode);
				   if (eventtypelist[i].eventcode ==EVENTCODE)
				   {
				        LoadPage("Signalevent!LoadTypeJsonList.action?no=" + eventtypelist[i].no + "&childno="+eventtypelist[i].childno);
				        return;
				   }
				}
				
			//LoadPage("Signalevent!LoadTypeJsonList.action?EVENTCODE=" + EVENTCODE);
		}
		else if(selTypeValue=="3"){
			var SIGID = document.getElementById("selSignal").value;		
			LoadPage("Signalevent!LoadSigJsonList.action?SIGID=" + SIGID);
		}
	}
	</script>

</html>
