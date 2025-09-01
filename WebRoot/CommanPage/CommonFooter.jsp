<%@ page contentType="text/html; charset=gb2312"%>

<body style="margin: 0; padding: 0;">
	<script type="text/javascript">
	
	function CloseTask(obj) {
		//obj.parentNode.style.display = "none";
		obj.parentNode.parentNode.removeChild(obj.parentNode);
		var txtCount=parseInt(document.getElementById("txtCount").value);
		txtCount--;
		footerCount=txtCount;
		document.getElementById("txtCount").value=footerCount;
		var footerId=obj.parentNode.id;
		var $iframe = document.getElementById("iframeF");
 		var getobj = $iframe.contentWindow.document.getElementById("WinDiv");
 		//alert("footerId:"+footerId+"-----title:"+getobj.title);
 		switch (getobj.title){
 			//控制
 			case "方案库":if(footerId=="lab")getobj.style.display = "none";break;
 			case "登记信号机":if(footerId=="registersignal")getobj.style.display = "none";break;
 			case "新建信号机":if(footerId=="newsignal")getobj.style.display = "none";break;
 			case "修改信号机":if(footerId=="integrade")getobj.style.display = "none";break;
 			case "复制信号机":if(footerId=="copysignal")getobj.style.display = "none";break;
 			case "读取信号机":if(footerId=="readsignal")getobj.style.display = "none";break;
 			case "干线":if(footerId=="mainLine")getobj.style.display = "none";break;
 			case "区域设置":if(footerId=="area")getobj.style.display = "none";break;
 			case "特勤线路":if(footerId=="guard")getobj.style.display = "none";break;
 			case "中心控制":if(footerId=="center")
 							{
 								$iframe.contentWindow.ClosePage();	
 								getobj.style.display = "none";
 							}
 							break;
 			case "信号机控制":if(footerId=="signalcenter")getobj.style.display = "none";break;
 			//监控
 			case "常规监控":if(footerId=="commonMonitoring")getobj.style.display = "none";break;
 			//仿真
 			case "绿波带仿真":if(footerId=="trunkLineSimulationShow")getobj.style.display = "none";break;
 			case "路口满溢控制仿真":if(footerId=="oversimulation")getobj.style.display = "none";break;
 			case "路口堵塞控制仿真":if(footerId=="blocksimulation")getobj.style.display = "none";break;
 			//分析
 			case "交通流分析":if(footerId=="analysis")getobj.style.display = "none";break;
 			case "交通流时段分析":if(footerId=="analysisperiod")getobj.style.display = "none";break;
 			case "交通流明细":if(footerId=="analysishistory")getobj.style.display = "none";break;
 			case "交通流时段划分":if(footerId=="analysiscreateperiod")getobj.style.display = "none";break;
 			//系统
 			case "GIS专属图":if(footerId=="gisDiagram")getobj.style.display = "none";break;
 			case "路口登记":if(footerId=="intersection")getobj.style.display = "none";break;
 			case "路段登记":if(footerId=="sections")getobj.style.display = "none";break;
 			case "道路登记":if(footerId=="road")getobj.style.display = "none";break;
 			case "交通辖区":if(footerId=="trafficArea")getobj.style.display = "none";break;
 			case "节假日设置":if(footerId=="holiday")getobj.style.display = "none";break;
 			case "特殊时段设置":if(footerId=="special")getobj.style.display = "none";break;
 			case "拥堵级别设置":if(footerId=="crowd")getobj.style.display = "none";break;
 			//故障
 			case "信号机故障监控":if(footerId=="Dynamicstoppage")getobj.style.display = "none";break;
 			case "信号机故障历史":if(footerId=="Historystoppage")getobj.style.display = "none";break;
 			case "信号机故障维护":if(footerId=="Liststoppage")getobj.style.display = "none";break;
 			//用户
 			case "系统日志":if(footerId=="log")getobj.style.display = "none";break;
 			case "用户管理":if(footerId=="user")getobj.style.display = "none";break;
 			case "用户组管理":if(footerId=="actor")getobj.style.display = "none";break;
 			case "用户授权":if(footerId=="authority")getobj.style.display = "none";break;
 			case "关于SMP":if(footerId=="about") getobj.style.display = "none";break;
 			case "修改密码":if(footerId=="changepwd") getobj.style.display = "none";break;
 		}	
 		//getobj.style.display = "none";	
		 
		//alert(obj.src);
	}
</script>
	<table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr>
			<td class="botNavleft">
				&nbsp;
			</td>
			<td id="tdFooter" class="botNav" align="left">
				<div class="task2f" style="float:left">
					<!-- <a href="javascript:getfooturl('home',true);"><lable class='navtitlefont1'>首页</lable></a> -->
					<a href="javascript:geturl('home', true)"><lable class='navtitlefont1'>首页</lable></a>					
				</div>
			</td>
			<td class="botNavRight">
				&nbsp;
			</td>
		</tr>
	</table>
</body>
