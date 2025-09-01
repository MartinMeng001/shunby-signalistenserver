<%@ page language="java"
	import="java.util.*,com.smp.sysSet.domain.Signal" pageEncoding="utf-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<%
	String path = request.getContextPath();
	session.setAttribute("moduleName", "module.bug");
%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
	<head>
		<title></title>
		<link rel="stylesheet" href="../../../jeasyui/thems/gray/easyui.css"
			type="text/css"></link>
		<link rel="stylesheet" href="../../../jeasyui/thems/icon.css"
			type="text/css"></link>
		<link rel="stylesheet" href="../../../CSS/jeasyui.css" type="text/css"></link>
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
	</head>
	<body  style="margin: 0; padding: 0;" class="claro">
		<div id="WinDiv" class="giswindow" title="信号机故障维护"
			style="width: 1000px; vertical-align: top;">
			<div class="gisTitle">
				&nbsp;&nbsp;故障管理 --> 信号机故障维护
			</div>
			<img alt="" src="../../../Image/right-close.png"
				style="float: right; cursor: pointer;" onclick="CloseWinAndFooter('Liststoppage');"/>
			<div style="clear: both;"></div>
			<div id="winpage" class="alldiv">
			<table style="width: 995px; line-hight: 23px" border="0"
				cellspacing="0" cellpadding="0">
				<tr>
					<td colspan="8" class="emptyRowHeight"></td>
				</tr>
				<tr>
					<td style="width: 10px;"></td>
					<td style="width: 80px;">
						信号机：
					</td>
					<td style="width: 170px;">
						<select id="selSignal" style="width: 170px;">
							<option value="1" selected>
								信号机1
							</option>
							<option value="2">
								信号机2
							</option>
						</select>
					</td>
					<td style="width: 0px;">
						<!--<a href="javascript:changeSignal()" class="button"><span
							class="Query icon"></span>查 询</a>
					--></td>
					<td style="width: 170px;">
						<a href="javascript:readSigEvent()" class="button"><span
							class="CallScheme icon"></span>读取故障</a>
					</td>
					<td style="width: 170px;">
						<a href="javascript:clearSigEvent()" class="button"><span
							class="ClearActualSigEvent icon"></span>清除故障</a>
					</td>
					<td style="width: 170px;">
						<a href="javascript:saveEvent()" class="button"><span
							class="cog icon"></span>保  存</a>
					</td>
					<td></td>
				</tr>
				<tr>
					<td colspan="8" class="emptyRowHeight"></td>
				</tr>
			</table>
			<table id="tt" border="0" cellspacing="0"
				cellpadding="0" align="center">
			</table>
		</div>
	</div>
	<div id="wSignalFaultRead">
		<table width="100%" border="0" cellspacing="0" cellpadding="0">
							<tr>
								<td class="emptyRowHeight" colspan="2">
								</td>
							</tr>
							<tr>
							<td width="20px"></td>
							<td width="120px">开始故障号:</td>
							<td align="left">   
							   <input id="rfaultcode"></input>
							</td>
            			    </tr>
            			    <tr>
								<td class="emptyRowHeight" colspan="3">
								</td>
							</tr>
							<tr>
							<td width="20px"></td>
							<td width="120px">读取故障条数:</td>
							<td align="left">
							    <input id="rfaultnum"  class="easyui-numberbox" data-options="min:1,max:40,precision:0,required:true" ></input>
							</td>
            			    </tr>
            			     <tr>
								<td class="emptyRowHeight" colspan="3">
								</td>
							</tr>
							 <tr>
								<td colspan="3" id="rsave" align="right">
								 <table width="350px" border="0" cellspacing="0"
												cellpadding="0" style="margin-top: 20px">
												<tr>
													<td align="right" style="padding-right: 50px">
														<a href="javascript:readSigActualEvent()" class="button"
															style="width: 50px"><span class="cog icon"></span>确    定</a>
													</td>
												</tr>
								</table>
							    </td>
							</tr>
							  <tr>
								<td class="emptyRowHeight" colspan="3">
								</td>
							</tr>
							  <tr>
								<td width="20px">
								</td>
								<td colspan="2" id="rcount" align="left">
								</td>
							</tr>
            			 </table>		
		
	</div>
	
	<div id="wSignalFaultClear">
		<table width="100%" border="0" cellspacing="0" cellpadding="0">
							<tr>
								<td class="emptyRowHeight" colspan="2">
								</td>
							</tr>
							<tr>
							<td width="20px"></td>
							<td width="120px">开始故障号:</td>
							<td align="left">   
							   <input id="cfaultcode"></input>
							</td>
            			    </tr>
            			    <tr>
								<td class="emptyRowHeight" colspan="3">
								</td>
							</tr>
							<tr>
							<td width="20px"></td>
							<td width="120px">清除故障条数:</td>
							<td align="left">
							    <input id="cfaultnum"></input>
							</td>
            			    </tr>
            			     <tr>
								<td class="emptyRowHeight" colspan="3">
								</td>
							</tr>
							 <tr>
								<td colspan="3" align="right" id="csave">
								    <table width="350px" border="0" cellspacing="0"
												cellpadding="0" style="margin-top: 20px">
												<tr>
													<td align="right" style="padding-right: 50px">
														<a href="javascript:clearActualSigEvent()" class="button"
															style="width: 50px"><span class="cog icon"></span>确	      定</a>
													</td>
												</tr>
									</table>
							    </td>
							</tr>
							  <tr>
								<td class="emptyRowHeight" colspan="3">
								</td>
							</tr>
							  <tr>
								<td width="20px">
								</td>
								<td colspan="2" id="ccount" align="left">
								</td>
							</tr>
            			 </table>				
		
	</div>
	</body>
	<script type="text/javascript"
		src="../../../jeasyui/jquery-1.7.2.min.js"></script>
	<script type="text/javascript"
		src="../../../jeasyui/jquery.easyui.min.js"></script>

	<script type="text/javascript">
    var readData;
    var faultCount;
	$(function() {
		addSelOptions();
		addtable();
		$("#rsave").hide();
		$("#csave").hide();
		$('#wSignalFaultClear').hide();
		$('#wSignalFaultRead').hide();
		
		
	});

	function addSelOptions() {
		var selectObj = document.getElementById("selSignal");
		selectObj.options.length = 0;//删除所有选项option		
		 $.post("Signal!LoadJsonList.action",function(data)
	     {         
	               for(var i=0;i<data.rows.length;i++)
	               {
	                    
	                    selectObj.options.add(new Option(data.rows[i].name+'('+data.rows[i].ip+')', data.rows[i].sigid));
	               }
	      });
		
	}
	
	function addtable() {
			$('#tt').datagrid( {
						nowrap : true,//是否只显示一行，即文本过多是否省略部分。   
						striped : true,
						width : 995,
						height : $(document).height() - 80,	
						pagination : false,				
						fitColumns : true,
						rownumbers : true,
						singleSelect : true,
						columns : [ [ 
						{
							field : 'eventid',
							title : 'ID',
							width : 20,
							hidden : true
						}, {
							field : 'sigid',
							title : 'ID',
							width : 20,
							hidden : true
						},{
							field : 'eventtypid',
							title : 'ID',
							width : 20,
							hidden : true
						},{
							field : 'eventvalue',
							title : 'ID',
							width : 20,
							hidden : true
						},{
							field : 'eventcode',
							title : '事件流水号',
							width : 100,
							hidden : true
						}, {
							field : 'eventno',
							title : '事件类型',
							width : 100,
							hidden : true
						}, {
							field : 'eventnocontent',
							title : '事件类型',
							sortOrder:'desc',
							width : 100
						},{
							field : 'eventchildno',
							title : '事件子类型',
							width : 100,
							hidden : true
						},{
							field : 'eventchildnoContent',
							title : '事件子类型',
							width : 100
						},{
							field : 'eventcontent',
							title : '故障附加信息',
							width : 100
						}, {
							field : 'eventtime',
							title : '故障时间',
							width : 100
						}, {
							field : 'solvetime',
							title : '解决时间',
							width : 100
						} 
						] ]
					});
	}
	
	function changeSignal() {
		var SIGID = document.getElementById("selSignal").value;
		$.post("communication!GetFaultInfo.action?SIGID=" + SIGID,
				function(data) {
	                if (data.success=="ok") {
						$.post("Signalevent!LoadActualSigJsonList.action?SIGID=" + SIGID,
								function(data) {
									$('#tt').datagrid("loadData", data);
								});
					
					}
				});
	}

	function clearActualSigEvent() {		
		var SIGID = document.getElementById("selSignal").value;
		var DeleteIndex=$("#cfaultcode").numberspinner('getValue');
		var DeleteCount=$("#cfaultnum").numberspinner('getValue');
		if(parseInt(DeleteIndex)+parseInt(DeleteCount)>=faultCount+1)
		{
		  	alert('开始故障号和清除故障条数的和应小于故障条数'+faultCount+'条');
		  	return;
		}
		$.post("communication!deleteFaultInfo.action?SIGID=" + SIGID+"&DeleteIndex="+DeleteIndex +"&DeleteCount="
		+DeleteCount,
				function(data) {

					alert(data.success=="ok"?"清除信号机故障成功":"清除信号机故障成功失败");
					if(data.success=="ok"){
						$('#wSignalFaultClear').window("close");
					}
				});
	}
	function readSigActualEvent()
	{
	   	var SIGID = document.getElementById("selSignal").value;
		var StartIndex=$("#rfaultcode").numberspinner('getValue');
		var QueryCount=$("#rfaultnum").numberspinner('getValue');
		if(parseInt(StartIndex)+parseInt(QueryCount)>=faultCount+1)
		{
		   	alert('开始故障号和读取故障条数的和应小于故障条数'+faultCount+'条');
		  	return;
		}
		$.post("communication!GetFaultInfo.action?SIGID=" + SIGID+"&StartIndex="+StartIndex +"&QueryCount="
		+QueryCount,
				function(data) {
					alert(data.success=="ok"?"读取信号机故障成功":"读取信号机故障成功失败");
					if(data.success=="ok"){
						readData = data;
						$('#tt').datagrid("loadData", data);
						$('#wSignalFaultRead').window("close");
					}else
					{
					   alert(data.seterror);
					}
				});
	}
	function clearSigEvent()
	{
	   $('#wSignalFaultClear').show();
	   var selObj =document.getElementById("selSignal");
	   var signalName =selObj.options[selObj.selectedIndex].text;
	   var SIGID = selObj.value;
	   formatNumberSpinner('cfaultcode',1,3000);
	   formatNumberSpinner('cfaultnum',1,3000);
	   $('#wSignalFaultClear').window({  
						    width:400,  
						    height:300,
						    title:'信号机故障清除',
						    collapsible:false,
						    minimizable:false,
						    maximizable:false,
						    modal:true
						 	
		});
		$.post("communication!GetFaultCount.action?SIGID=" + SIGID,
				function(data) {
					if(data.success=="ok"){
					    faultCount = data.faultCount;
					    var content = "信号机："+signalName+",包含<span style='color:red'>"+data.faultCount+"</span>故障信息";
						$("#ccount").empty();
						$("#ccount").append(content);
					}
				});
		$("#csave").show();  
	}
	function readSigEvent()
	{ 
	   $('#wSignalFaultRead').show();
	   var selObj =document.getElementById("selSignal");
	   var signalName =selObj.options[selObj.selectedIndex].text;
	   var SIGID = selObj.value;
	   formatNumberSpinner('rfaultcode',1,3000);
	   formatNumberSpinner('rfaultnum',1,3000);
	   $('#wSignalFaultRead').window({  
						    width:400,  
						    height:300,
						    title:'信号机故障读取',
						   	collapsible:false,
						    minimizable:false,
						    maximizable:false,
						    modal:true
						 	
		});  
		$.post("communication!GetFaultCount.action?SIGID=" + SIGID,
				function(data) {
					if(data.success=="ok"){
					    faultCount = data.faultCount;
					    var content = "信号机："+signalName+",包含<span style='color:red'>"+data.faultCount+"</span>故障信息";
						$("#rcount").empty();
						$("#rcount").append(content);
					}
				});
		$("#rsave").show();
	}
	function saveEvent()
	{
	   var rows = readData.rows;
	   if(rows.length!=0){
	   var jsonObjects ="{'signalEvent':[";
	   for(var i=0; i<rows.length;i++)
	   {
	         var eventtypid =rows[i].eventtypid==""?'':rows[i].eventtypid;
	         var eventcode =rows[i].eventcode==""?'':rows[i].eventcode;
	         var eventvalue=rows[i].eventvalue==""?'':rows[i].eventvalue;
	         var eventcontent=rows[i].eventcontent==""?'':rows[i].eventcontent;
	         jsonObjects+="{'sigid':"+rows[i].sigid+",";
	         jsonObjects+="'eventtypid':'"+eventtypid+"',";
	         jsonObjects+="'eventcode':'"+eventcode+"',";
	         jsonObjects+="'eventno':"+rows[i].eventno+",";
	         jsonObjects+="'eventtime':'"+rows[i].eventtime+"',";
	         jsonObjects+="'eventvalue':'"+eventvalue+"',";
	         jsonObjects+="'solvetime':'"+rows[i].solvetime+"',";
	         jsonObjects+="'eventchildno':"+rows[i].eventchildno+",";
	         jsonObjects+="'eventcontent':'"+eventcontent+"'},";
	   }
	   jsonObjects = jsonObjects.substring(0,jsonObjects.length-1)
	   jsonObjects+="]}";
	   var params = {jsonObjects:jsonObjects};
           $.post("Signalevent!AddSingleEvent.action",params,function(data)
           {
           		alert('保存成功！');
           });
        }else
        {
            alert('没有要保存的数据！');
        }
	}
	function formatNumberSpinner(id,vmin,vmax)
	{
	   $('#'+id).numberspinner({  
			    min: vmin,  
			    max: vmax, 
			    width:120, 
			    value:0,
			    editable: true  
		}); 
	}
</script>
</html>
