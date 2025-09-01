<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<%
String path = request.getContextPath();
%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
	<head>
		<title>信号机配置</title>
       <link rel="stylesheet" type="text/css" href="../../../CSS/commanTable.css" />
	</head>

	<body>
			<table width="100%" border="0" cellspacing="0" cellpadding="0">
				<tr>
					<td class="emptyRowHeight">
					</td>
				</tr>
				<tr>
					<td class="emptyRowHeight">
					</td>
				</tr>
				<tr>
					<td colspan="2">
						<div id="tbSingleConfigInfo">
	                    </div>
					</td>
				</tr>
			</table>
			
	</body>
<script type="text/javascript"><!--
   $(function(){
       GetSingLeConfig()
	 });
     var tbSingLeConfig='<table width="500px" border="0" cellspacing="0" cellpadding="0" align="center" class="showTable"><tr>';
	function GetSingLeConfig()
	{      

	     	var url = 'communication!GetSingleConfigInfoByJson.action?SIGID='+$("#sigid").val();
            $.post(url,function (data) {				
				   tbSingLeConfig+="<tr><td>方案中最大相位数</td><td>"+data[0].maxPhase+"</td>"
				   tbSingLeConfig+="<td>最大预设放行相位数</td><td>"+data[0].maxPrePassPhase+"</td>"
				   tbSingLeConfig+="<td>最大定时方案数</td><td>"+data[0].maxTimingSchemeCount+"</td></tr>"
				   
				   tbSingLeConfig+="<tr><td>最大感应方案数</td><td>"+data[0].maxInductionSchemeCount+"</td>"
				   tbSingLeConfig+="<td>最大线协调方案数</td><td>"+data[0].maxCoordinationSchemeCount+"</td>"
				   tbSingLeConfig+="<td>最大区域协调方案数</td><td>"+data[0].maxAreaCoordinationSchemeCount+"</td></tr>"
				   
				   tbSingLeConfig+="<tr><td>最大日计划数</td><td>"+data[0].maxDailyPlanCount+"</td>"
				   tbSingLeConfig+="<td>最大周日调度数</td><td>"+data[0].maxNumberOfWeekSchedule+"</td>"
				   tbSingLeConfig+="<td>最大节假日调度计划数</td><td>"+data[0].maxNumberOfHolidaySchedule+"</td></tr>"
				 
				   tbSingLeConfig+="<tr><td>最大检测器数</td><td>"+data[0].maxDetectorCount+"</td>"
				   tbSingLeConfig+="<td>软件版本号</td><td>"+data[0].softVersion+"</td>"
				   tbSingLeConfig+="<td>已配置的预设放行相位数</td><td>"+data[0].configuredPerPassPhaseCount+"</td></tr>"
				   
				   tbSingLeConfig+="<tr><td>已配置的定时方案数</td><td>"+data[0].configuredTimingSchemeCount+"</td>"
				   tbSingLeConfig+="<td>已配置的感应方案数</td><td>"+data[0].configuredInductionSchemeCount+"</td>"
				   tbSingLeConfig+="<td>已配置的线协调方案数</td><td>"+data[0].configuredCoordinationSchemeCount+"</td></tr>"
				   
				   tbSingLeConfig+="<tr><td>已配置的区域协调方案数</td><td>"+data[0].configuredAreaCoordinationSchemeCount+"</td>"
				   tbSingLeConfig+="<td>已配置的日计划数</td><td>"+data[0].configuredDailyPlanCount+"</td>"
				   tbSingLeConfig+="<td>已配置的周日调度数</td><td>"+data[0].configuredNumberOfWeekSchedule+"</td></tr>"
				   
				   tbSingLeConfig+="<tr><td>已配置的节假日调度计划数</td><td>"+data[0].configuredNumberOfHolidaySchedule+"</td>"
				   tbSingLeConfig+="<td>已配置的检测器数</td><td>"+data[0].configuredDetectorCount+"</td>"
				   tbSingLeConfig+="<td>故障数</td><td>"+data[0].faultCount+"</td></tr>"
				   
				   tbSingLeConfig+="<tr><td>信号机设备号</td><td>"+data[0].signalDeviceNumber+"</td>"
				   tbSingLeConfig+="<td>信号机MAC地址</td><td colspan='3'>"+data[0].signalMACAddress+"</td></tr>"
				 /*  tbSingLeConfig+="<td></td><td>"+data[0].configuredMaxSecretPhaseCount+"<td></tr>"
				   
				   tbSingLeConfig+="<tr><td></td><td>"+data[0].configuredMaxTrafficSignsDailyPlanNumber+"<td>"
				   tbSingLeConfig+="<td></td><td>"+data[0].configuredMaxTrafficSignsNumber+"<td>"
				   tbSingLeConfig+="<td></td><td>"+data[0].trainSignalPriorityNumber+"<td></tr>"
				   tbSingLeConfig+="<tr><td></td><td clospan='3'>"+data[0].currentControlPriority+"<td></tr>"*/
				 $("#tbSingleConfigInfo").append(tbSingLeConfig);
			});
						
          
	    
	}
	
</script>
</html>
