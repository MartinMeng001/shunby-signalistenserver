<%@ page contentType="text/html; charset=gb2312"%>

<link href="../CSS/MasterCss.css" rel="stylesheet" type="text/css" />
<script type="text/javascript" src="../jeasyui/jquery-1.7.2.min.js"></script>
<script type="text/javascript">
	var count;
	function divFooterDisplay(menu, isFullScreen, fontSize, tilte) {
		//直接输出div	
		var txtCount=parseInt(window.parent.document.getElementById("txtCount").value);
		if(!document.getElementById(menu)){		
			if(txtCount<6){//txtCount从0开始
				window.parent.document.getElementById("tdFooter").innerHTML = window.parent.document.getElementById("tdFooter").innerHTML +
					"<div id='"+menu+"' class='task"+fontSize+"f'>"+
						"<a href = \"javascript:getfooturl('"+ menu + "'," + isFullScreen + ");\"> <lable class='navtitlefont1'>"+tilte+"</lable> </a>"+
						"<img src='../../Image/footer/taskclose.png' class='taskimg' onclick='CloseTask(this);' />"+
					"</div>"; 				
			}
			count=txtCount;
			count++;	
			window.parent.document.getElementById("txtCount").value=count;
		}
	}
function getfooturl(menu, isFullScreen) {	
		var page = setPage(menu, isFullScreen);			
		
		//监控
		if (menu == "commonMonitoring") {
			divFooterDisplay('commonMonitoring', true, '4', '常规监控');
		}
		//控制
		else if (menu == "integrade") {
			divFooterDisplay('integrade', true, '5', '修改信号机');
		}
		//仿真
		else if (menu == "trunkLineSimulationShow") {
			divFooterDisplay('trunkLineSimulationShow', true, '5', '绿波带仿真');
		}else if(menu == "oversimulation"){
			divFooterDisplay('oversimulation', false, '7', '路口满溢控制仿真');			
		}else if(menu == "blocksimulation"){
			divFooterDisplay('blocksimulation', false, '7', '路口堵塞控制仿真');			
		}
		//分析
		else if (menu == "analysis") {
			divFooterDisplay('analysis', false, '5', '交通流分析');
		} else if (menu == "analysisperiod") {
			divFooterDisplay('analysisperiod', false, '7', '交通流时段分析');
		} else if (menu == "analysishistory") {
			divFooterDisplay('analysishistory', false, '5', '交通流明细');
		} else if (menu == "analysiscreateperiod") {
			divFooterDisplay('analysiscreateperiod', false, '7', '交通流时段划分');
		}
		
		var txtCount=parseInt(window.parent.document.getElementById("txtCount").value);
		if(txtCount<=6){	
			window.parent.document.getElementById("iframeF").src = page;
		}else {		
			count--;
			window.parent.document.getElementById("txtCount").value=count;
			window.parent.document.getElementById("iframeF").src = "../../CommanPage/Home.jsp";
			isFullScreen=true;
			alert("已经打开了六个，请关闭其他的页面，再打开新页面");
		}
		
		if (isFullScreen == true) {
			window.parent.document.getElementById("iframeDiv").style.position = "absolute";
			window.parent.document.getElementById("iframeDiv").style.left = "0px";
			window.parent.document.getElementById("iframeDiv").style.top = "117px"
			window.parent.document.getElementById("iframeF").style.width = $(document)
						.width();
			window.parent.document.getElementById("iframeF").style.height = $(document)
						.height();
		} else {
			window.parent.document.getElementById("iframeDiv").style.position = "absolute";
			window.parent.document.getElementById("iframeDiv").style.left = (($(document)
						.width() - 1016) / 2)
						+ "px";
			window.parent.document.getElementById("iframeDiv").style.top = "117px";
			window.parent.document.getElementById("iframeF").style.width = "1016px";
			window.parent.document.getElementById("iframeF").style.height = $(document)
						.height();
		}
		//setNavSelect("mm1")
	}
	function setPage(menu, isFullScreen) {
		var page;
		//控制
		if (menu == "integrade") {
			page = "../../page/centerControl/integrade/schemeList.jsp";
		}
		//监控
		else if (menu == "commonMonitoring") {
			page = "../../page/monitoring/CommonMonitoring/CommonMonitoring.jsp";
		}
		//仿真
		else if (menu == "trunkLineSimulationShow") {
			page = "../../page/Control/TrunkLine/SimulationLineList.jsp";
		}else if(menu == "oversimulation"){
			page = "../../page/simulation/IntersectionSimulation/oversimulation.jsp";	
		}else if(menu == "blocksimulation"){
			page = "../../page/simulation/IntersectionSimulation/controlsimulation.jsp";
		}
		//分析
		else if (menu == "analysis") {
			page = "../../page/analytic/trafficFlow/TrafficFlowList.jsp";
		} else if (menu == "analysisperiod") {
			page = "../../page/analytic/timeFlow/TimeFlowList.jsp";
		} else if (menu == "analysishistory") {
			page = "../../page/analytic/timeFlow/detectionQuery.jsp";
		} else if (menu == "analysiscreateperiod") {
			page = "../../page/analytic/timeFlow/flowperiodList.jsp";
		}
		return page;
	}
	
	$( function() {
		$("#tdBottom").height($(document).height()-355);
		$("#tdLeft").width(($(document).width()-960)/2);
		$("#tdRight").width(($(document).width()-960)/2);
	});
</script>
<body
	style="margin: 0; padding: 0; background: url(../Image/header/back_bg.jpg) repeat-x;">

	<table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr>
			<td colspan="6" id="tdTop" style="height: 150px;">
				&nbsp;
			</td>
		</tr>
		<tr>
			<td id="tdLeft">
				&nbsp;
			</td>
			<td
				style="background: url(../Image/Home/monitor.png) no-repeat; cursor: pointer; width: 240px; height: 200px; padding: 8px;"
				onclick="getfooturl('commonMonitoring', true)">
			</td>
			<td
				style="background: url(../Image/Home/signal.png) no-repeat; cursor: pointer; width: 240px; height: 200px; padding: 8px;"
				onclick="getfooturl('integrade', true)">
			</td>
			<td
				style="background: url(../Image/Home/simulation.png) no-repeat; width: 240px; height: 200px; padding: 8px;">
				<table border="0" cellspacing="0" cellpadding="0">
					<tr>
						<td colspan="2" style="height: 130px"></td>
					</tr>
					<tr>
						<td
							style="background: url(../Image/Home/simulationBtn.png) no-repeat; width: 90px; height: 28px;">
							<a href="javascript:getfooturl('oversimulation', false);"
								style="text-decoration: none; padding-left: 8px"> <lable
									class='homefont' style="">路 口 满 溢</lable> </a>
						</td>
						<td
							style="background: url(../Image/Home/simulationBtn.png) no-repeat; width: 90px; height: 28px;">
							<a href="javascript:getfooturl('blocksimulation', false);"
								style="text-decoration: none; padding-left: 8px"> <lable
									class='homefont'>路 口 堵 塞</lable> </a>
						</td>
					</tr>
					<tr>
						<td
							style="background: url(../Image/Home/simulationBtn.png) no-repeat; width: 90px; height: 26px; padding-right: 2px;">
							<a href="javascript:getfooturl('trunkLineSimulationShow',true);"
								style="text-decoration: none; padding-left: 8px"> <lable
									class='homefont'>绿 波 带</lable> </a>
						</td>
						<!--<td
							style="background: url(../Image/Home/simulationBtn.png) no-repeat; width: 90px; height: 28px;">
							<a href="javascript:#"
								style="text-decoration: none; padding-left: 8px"> <lable
									class='homefont'>区 域 协 调</lable> </a>
						</td>-->
					</tr>
				</table>
			</td>
			<td
				style="background: url(../Image/Home/analysis.png) no-repeat; width: 240px; height: 200px; padding: 8px;">
				<table border="0" cellspacing="0" cellpadding="0">
					<tr>
						<td colspan="2" style="height: 130px">
							<br>
						</td>
					</tr>
					<tr>
						<td
							style="background: url(../Image/Home/analysisBtn.png) no-repeat; width: 90px; height: 28px; padding-right: 2px;">
							<a href="javascript:getfooturl('analysis', false);"
								style="text-decoration: none; padding-left: 8px"> <lable
									class='homefont'>交 通 流</lable> </a>
						</td>
						<td
							style="background: url(../Image/Home/analysisBtn.png) no-repeat; width: 90px; height: 28px;">
							<a href="javascript:getfooturl('analysisperiod', false);"
								style="text-decoration: none; padding-left: 8px"> <lable
									class='homefont'>交通流时段</lable> </a>
						</td>
					</tr>
					<tr>
						<td
							style="background: url(../Image/Home/analysisBtn.png) no-repeat; width: 90px; height: 26px; padding-right: 2px;">
							<a href="javascript:getfooturl('analysishistory', false);"
								style="text-decoration: none; padding-left: 8px"> <lable
									class='homefont'>交通流明细</lable> </a>
						</td>
						<td
							style="background: url(../Image/Home/analysisBtn.png) no-repeat; width: 90px; height: 26px;">
							<a href="javascript:getfooturl('analysiscreateperiod', false);"
								style="text-decoration: none; padding-left: 8px"> <lable
									class='homefont'>时 段 划 分</lable> </a>
						</td>
					</tr>
				</table>
			</td>
			<td id="tdRight">
				&nbsp;
			</td>
		</tr>
		<tr>
			<td colspan="6" id="tdBottom">
				&nbsp;
			</td>
		</tr>
	</table>
</body>
