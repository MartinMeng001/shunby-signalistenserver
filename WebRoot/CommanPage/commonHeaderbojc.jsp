<%@ page contentType="text/html; charset=gb2312"%>
<html>
	<head>
		<meta charset="UTF-8">
		<title>Basic MenuButton - jQuery EasyUI Demo</title>

	</head>
	<body style="margin: 0; padding: 0">
		<table width="100%" border="0" align="center" cellpadding="0"
			cellspacing="0">
			<tr>
				<td colspan="3">
					<table width="100%" border="0" cellspacing="0" cellpadding="0">
						<tr>
							<td class="leftHeaer" id="mtitle"></td>
							<td class="mainHeader">
								<table width="100%" border="0" cellspacing="0" cellpadding="0">
									<tr>
										<td align="left"
											style="font: 10px '微软雅黑'; font-weight: bold; color: #FFF">
										</td>
										<td valign="bottom"
											style="font: 12px '微软雅黑'; font-weight: bold; color: #FFF;">
											<div class="mainright">
												<span>&nbsp;&nbsp;设置</span>
												<span>&nbsp;&nbsp;登录</span>
												<span>&nbsp;&nbsp;注册</span>
											</div>
										</td>
										<td align="right" valign="bottom"></td>
									</tr>
									<tr>
										<td align="left">
										</td>
										<td align="right" valign="bottom">
											<div style="margin-top: 5px; margin-right: 10px;">
												<span><input type="button" class="searchbutton"
														style="float: right" /> </span>
												<span><input type="text" id="search"
														style="width: 100px; height: 23px; float: right" /> </span>
											</div>
										</td>
										<td align="right" valign="bottom"></td>
									</tr>
									<tr>
										<td width="40px"></td>
										<td colspan="2" class="area">
											&nbsp;&nbsp;&nbsp;&nbsp;北京市
										</td>
									</tr>
								</table>
							</td>
							<td class="rightHeader" id="mtitle2"></td>
						</tr>
					</table>
				</td>
			</tr>
			<tr>
				<td class="navtitlebar" id="ntitle"></td>
				<td class="navtitlebar" style="width: 1024px;">
					<div id="nav">
						<div onclick=setSelect();>
							<a id="linkHome" href="#" class="easyui-linkbutton"
								data-options="plain:true">首页</a>
						</div>
						<div>
							<a id="linkSystem" href="#" class="easyui-menubutton"
								data-options="menu:'#mm1',iconCls:'icon-sys'">系统</a>
						</div>
						<a id="linkMonitor" href="#" class="easyui-menubutton"
							data-options="menu:'#mm2',iconCls:'icon-look'">监控</a>
						<a id="linkControl" href="#" class="easyui-menubutton"
							data-options="menu:'#mm3',iconCls:'icon-control'">控制</a>
						<a id="linkBug" href="#" class="easyui-menubutton"
							data-options="menu:'#mm4',iconCls:'icon-error'">故障</a>
						<a id="linkSimulation" href="#" class="easyui-menubutton"
							data-options="menu:'#mm5',iconCls:'icon-simulate'">仿真</a>
						<a id="linkAnalysis" href="#" class="easyui-menubutton"
							data-options="menu:'#mm6',iconCls:'icon-query'">分析</a>
						<a id="linkUser" href="#" class="easyui-menubutton"
							data-options="menu:'#mm7',iconCls:'icon-user'">用户</a>
						<a id="linkAbout" href="#" class="easyui-menubutton"
							data-options="menu:'#mm8',iconCls:'icon-help'">关于</a>
					</div>
					<div id="items">
						<div id="mm1">
							
							<div class="item" onclick=setNav(this);>
								<a href="javascript:geturl('register',false)">产品注册</a>
							</div>
							<div class="menu-sep"></div>
							<div class="item" onclick=setNav(this);>
								<a href="javascript:geturl('log',false)">系统日志</a>
							</div>
							<div class="menu-sep"></div>
							<div class="item" onclick=setNav(this);>
								<a href="javascript:geturl('gisDiagram',false)">GIS专属图</a>
							</div>
							<div class="menu-sep"></div>
							<div class="item" onclick=setNav(this);>
								<a href="javascript:geturl('intersection',true)">路口登记</a>
							</div>
							
							<div class="item" onclick=setNav(this);>
								<a href="javascript:geturl('sections',true)">路段登记</a>
							</div>
							
							<div class="item" onclick=setNav(this);>
								<a href="javascript:geturl('road',true)">道路登记</a>
							</div>
							
							<div class="item" onclick=setNav(this);>
								<a href="javascript:geturl('trafficArea',true)">交通辖区</a>
							</div>
							<div class="menu-sep"></div>
							<div class="item" onclick=setNav(this);;;data-options="iconCls:'icon-remove'">
								<a href="javascript:geturl('signal',true)">信号机登记</a>
							</div>
							
							<div class="item" onclick=setNav(this);>
								<a href="javascript:geturl('signalbasic',true)">信号机基础配置</a>
							</div>
							<div class="item" onclick=setNav(this);>
								<a href="javascript:geturl('annunciatorPreSet',true)">信号机预设配置</a>
							</div>
							<div class="menu-sep"></div>
							<div class="item" onclick=setNav(this);>
								<a href="javascript:geturl('holiday',false)">节假日设置</a>
							</div>
							
							<div class="item" onclick=setNav(this);>
								<a href="javascript:geturl('special',false)">特殊时段设置</a>
							</div>
							
							<div class="item" onclick=setNav(this);;;data-options="iconCls:'icon-remove'">
								<a href="javascript:geturl('crowd',false)">拥堵级别设置</a>
							</div>
						</div>
						
						
						<div id="mm2">
							<div class="item">
								<a href="javascript:geturl('commonMonitoring',true)">常规监控</a>
							</div>
							<div class="menu-sep"></div>
							<div class="item">
								<a href="javascript:geturl('trafficFlowMonitoring',true)">交通流监控</a>
							</div>

							<div class="item">
								<a href="javascript:geturl('trunkLineGreenWave',true)">干线绿波监控</a>
							</div>
							<div class="menu-sep"></div>
							<div class="item">
								<a href="javascript:geturl('annunciatorMonitoring',true)">信号机状态、故障监控</a>
							</div>
							
							<div class="item">
								<a href="javascript:geturl('annunciatorPhaseMonitoring',true)">信号机相序监控</a>
							</div>
							<div class="menu-sep"></div>
							<div class="item">
								<a href="javascript:geturl('trunkCrossMonitoring',true)">干线路口监控</a>
							</div>
							
							<div class="item">
								<a href="javascript:geturl('regionMonitoring',true)">协调区域路口监控</a>
							</div>
							
							<div class="item">
								<a href="javascript:geturl('specilMonitoring',true)">特勤任务监控</a>
							</div>
						</div>
						<div id="mm3">
						<div class="item" onclick=setNav(this);>
								<a href="#">方案库</a>
							</div>
							<div class="item" onclick=setNav(this);>
								<a href="javascript:geturl('schemeRecomm')">方案推荐</a>
							</div>
							<div class="item" onclick=setNav(this);>
								<a href="javascript:geturl('')">日计划时段自动划分</a>
							</div>
							<div class="menu-sep"></div>
							<div class="item" onmousedown=setNav(this);>
								<a href="javascript:geturl('integrade')">信号机控制</a>
							</div>
							<div class="menu-sep"></div>
							<div >
								<span>干线</span>
								<div style="width:150px">								
									<div class="item" onclick=setNav(this);>
									<a href="javascript:geturl('mainLine',true)">干线</a>
									</div>
									<div class="menu-sep"></div>
									<div class="item" onclick=setNav(this);>
										<a href="javascript:geturl('mainLinePeriod')">干线协调时段设置</a>
									</div>
									<div class="menu-sep"></div>
									<div class="item" onclick=setNav(this);>
										<a href="javascript:geturl('trunkLineHarmonizeScheme')">干线协调方案</a>
									</div>
									<div class="menu-sep"></div>
									<div class="item" onclick=setNav(this);>
										<a href="javascript:geturl('trunkLineSimulationShow')">干线协调方案仿真</a>
									</div>
									<div class="menu-sep"></div>
									<div class="item" onclick=setNav(this);>
										<a href="javascript:geturl('trunkLineSimulation')">仿真分析</a>
									</div>
								
								</div>
							</div>

							<div >
								<span>区域</span>
								<div style="width:150px">
									<div class="item" onclick=setNav(this);;;data-options="iconCls:'icon-remove'">
										<a href="javascript:geturl('area',true)">区域设置</a>
									</div>
									<div class="menu-sep"></div>
									<div class="item" onclick=setNav(this);>
										<a href="javascript:geturl('areaPeriod')">区域协调时段设置</a>
									</div>
								</div>
							</div>
							

							<div >
								<span>特勤线路</span>
								<div style="width:150px">
									<div class="item" onclick=setNav(this);>
										<a href="javascript:geturl('guard',true)">特勤线路</a>
									</div>
									<div class="menu-sep"></div>
									<div class="item" onclick=setNav(this);>
										<a href="javascript:geturl('guardScheme')">特勤线路方案生成</a>
									</div>
								</div>
							</div>
							
							<div class="menu-sep"></div>							
							<div class="item" onclick=setNav(this);>
								<a href="javascript:geturl('largeActive')">大型活动</a>
							</div>
							
							<div class="menu-sep"></div>							
							<div class="item" onclick=setNav(this);>
								<a href="javascript:geturl('center')">中心控制</a>
							</div>
							
							<div class="menu-sep"></div>
							<div class="item" onclick=setNav(this);>
								<a href="javascript:geturl('stage')">相位相序表</a>
							</div>
							<div class="menu-sep"></div>
							<div class="item" onclick=setNav(this);>
								<a href="javascript:geturl('scheme')">方案表</a>
							</div>
							<div class="menu-sep"></div>
							<div class="item" onclick=setNav(this);>
								<a href="javascript:geturl('dayplan')">日计划</a>
							</div>
							<div class="menu-sep"></div>
							<div class="item" onclick=setNav(this);>
								<a href="javascript:geturl('weekdo')">周日调度</a>
							</div>
							<div class="menu-sep"></div>
							<div class="item" onclick=setNav(this);>
								<a href="javascript:geturl('holidaydo')">节假日调度</a>
							</div>
						</div>
						<div id="mm4">
							<div class="item" onclick=setNav(this);;;data-options="iconCls:'icon-remove'">
								<a href="javascript:geturl('Dynamicstoppage',false)">信号机故障监控</a>
							</div>
							<div class="menu-sep"></div>
							<div class="item" onclick=setNav(this);>
								<a href="javascript:geturl('Historystoppage',false)">信号机故障历史</a>
							</div>
							<div class="menu-sep"></div>
							<div class="item" onclick=setNav(this);>
								<a href="javascript:geturl('Liststoppage',false)">信号机故障维护</a>
							</div>
						</div>
						<div id="mm5">
							<div class="item" onclick=setNav(this);>
								<a href="#">路口满溢控制仿真</a>
							</div>
							<div class="item" onclick=setNav(this);>
								<a href="#">路口堵塞控制仿真</a>
							</div>
							<div class="item" onclick=setNav(this);>
						    	<a href="javascript:geturl('trunkLineSimulationShow')">绿波带仿真</a>
							</div>
							<div class="item" onclick=setNav(this);>
								<a href="#">区域协调仿真</a>
							</div>
						</div>
						<div id="mm6">
							<div class="item" onclick=setNav(this);>
								<a href="#">交通流分析</a>
							</div>
							<div class="item" onclick=setNav(this);>
								<a href="#">交通流时段分析</a>
							</div>
						</div>
						<div id="mm7">
							<div class="item" onclick=
	setNav(this);
>
								<a href="javascript:geturl('user')">用户管理</a>
							</div>
							<div class="menu-sep"></div>
							<div class="item" onclick=
	setNav(this);
>
								<a href="javascript:geturl('actor')">用户组管理</a>
							</div>
							<div class="menu-sep"></div>
							<div class="item" onclick=
	setNav(this);
>
								<a href="javascript:geturl('authority')">用户授权</a>
							</div>
						</div>
						<div id="mm8">
							<div class="item" onclick=
	setNav(this);
>
								<a href="#">使用说明</a>
							</div>
							<div class="item" onclick=
	setNav(this);
>
								<a href="#">关于SMP系统</a>
							</div>
							<div class="item" onclick=
	setNav(this);
>
								<a href="javascript:geturl('register',false)">产品注册</a>
							</div>
						</div>
					</div>
				</td>
				<td class="navtitlebar" id="ntitle2">
					&nbsp;
					<input type="text" id="txtHid" style="display: none" value="" />
					<input type="text" id="txtMouseOver" style="display: none" value="" />
				</td>
			</tr>
		</table>
	</body>

	<script type="text/javascript">
	function setParentSelect(aId) {
		document.getElementById(aId).style.color = "#000000";
		document.getElementById(aId).style.background = "url(../../Image/header/titleSelect.png) no-repeat";
		document.getElementById("txtHid").value = aId;
	}
	function setParentUnSelect(aId) {
		document.getElementById(aId).style.color = "";
		document.getElementById(aId).style.background = "";
	}

	function setSelect() {
		var aId = document.getElementById("txtHid").value;
		if (aId != "" && aId != "undefined")
			setParentUnSelect(aId);
		setParentSelect("linkHome");
	}

	function setNav(obj) {
		var aId = document.getElementById("txtHid").value;
		if (aId != "" && aId != "undefined")
			setParentUnSelect(aId);

		var divId = obj.parentNode.id;
		setNavSelect(divId);
	}

	function setNavSelect(divId) {
		if (divId == "mm1")
			setParentSelect("linkSystem");
		else if (divId == "mm2")
			setParentSelect("linkMonitor");
		else if (divId == "mm3")
			setParentSelect("linkControl");
		else if (divId == "mm4")
			setParentSelect("linkBug");
		else if (divId == "mm5")
			setParentSelect("linkSimulation");
		else if (divId == "mm6")
			setParentSelect("linkAnalysis");
		else if (divId == "mm7")
			setParentSelect("linkUser");
		else if (divId = "mm8")
			setParentSelect("linkAbout");
	}

function geturl(menu, isFullScreen) {
		var page;
		if (menu == "user")
			page = "../../Image/Temp/UserManger.jpg";
		else if (menu == "actor")
			page = "../../Image/Temp/UserGroupManager.jpg";
		else if (menu == "authority")
			page = "../../Image/Temp/Authority.jpg";
		else if (menu == "register")
			page = "../../Image/Temp/keylist.jpg";
		else if (menu == "log")
			page = "../../Image/Temp/loglist.jpg";
		else if (menu == "gisDiagram")
			page = "../../Image/Temp/gisDiagramList.jpg";
		else if (menu == "intersection") {
			page = "../../Image/Temp/IntersectionList.jpg";
			document.getElementById("intersectiontask").style.display = "block";
		} else if (menu == "sections") {
			page = "../../Image/Temp/SectionsList.jpg";
			document.getElementById("sectionstask").style.display = "block";
		} else if (menu == "road") {
			page = "../../Image/Temp/RoadList.jpg";
			document.getElementById("roadtask").style.display = "block";
		} else if (menu == "trafficArea") {
			page = "../../Image/Temp/TrafficAreaList.jpg";
			document.getElementById("trafficAreatask").style.display = "block";
		} else if (menu == "signal")//signalbasic
			page = "../../Image/Temp/SignalList.jpg";
		else if (menu == "signalbasic")
			page = "../../Image/Temp/SignalBasicConfigurationList.jpg";
		else if (menu == "holiday")
			page = "../../Image/Temp/holidayList.jpg";
		else if (menu == "special")
			page = "../../Image/Temp/specialIntervalList.jpg";
		else if (menu == "crowd")
			page = "../../Image/Temp/crowd.jpg";
		else if (menu == "schemeRecomm")
			page = "../../Image/Temp/recommStep1.jpg";
		else if (menu == "signalAutoScheme")
			page = "../../Image/Temp/dayPlanAutoDivide.jpg";
		else if (menu == "integrade")
			page = "../../Image/Temp/schemeList.jpg";
		else if (menu == "mainLine")
			page = "../../Image/Temp/mainLineList.jpg";
		else if (menu == "area")
			page = "../../Image/Temp/areaList.jpg";
	   else if (menu == "areaPeriod")
			page = "../../Image/Temp/RegionHarmonizeSet.jpg";
		else if (menu == "guard")
			page = "../../Image/Temp/guardLineList.jpg";
	   else if (menu == "guardScheme")
			page = "../../Image/Temp/SecretServiceMission.jpg";
		else if (menu == "largeActive")
			page = "../../Image/Temp/activeList.jpg";
		else if (menu == "center")
			page = "../../Image/Temp/centerList.jpg";
		else if (menu == "mainLinePeriod")
			page = "../../Image/Temp/TrunkLineHarmonize.jpg";
		else if (menu == "trunkLineHarmonizeScheme")
			page = "../../Image/Temp/TrunkLineHarmonizeScheme.jpg";
		else if (menu == "trunkLineSimulation")  //未找到仿真分析图片
			page = "../../Image/Temp/TrunkLineSimulation.jpg";
		else if (menu == "trunkLineSimulationShow")
			page = "../../Image/Temp/TrunkLineSimulationShow.jpg";
		else if (menu == "annunciatorPreSet")
			page = "../../Image/Temp/annunciatorBasePreSet.jpg";
		else if (menu == "commonMonitoring")
			page = "../../Image/Temp/CommonMonitoring.jpg";
		else if (menu == "trafficFlowMonitoring")
			page = "../../Image/Temp/TrafficFlowMonitoring.jpg";
		else if (menu == "trunkLineGreenWave")
			page = "../../Image/Temp/TrunkLineGreenWave.jpg";
		else if (menu == "annunciatorMonitoring")
			page = "../../Image/Temp/AnnunciatorMonitoring.jpg";
		else if (menu == "annunciatorPhaseMonitoring")
			page = "../../Image/Temp/AnnunciatorPhaseMonitoring.jpg";
		else if (menu == "trunkCrossMonitoring")
			page = "../../Image/Temp/TrunkCrossMonitoring.jpg";
		else if (menu == "regionMonitoring")//没有协调区域路口监控图片
			page = "../../Image/Temp/RegionMonitoring.jpg";
		else if (menu == "specilMonitoring")
			page = "../../Image/Temp/SpecilMonitoring.jpg";
		else if (menu == "Dynamicstoppage")
			page = "../../Image/Temp/Dynamicstoppage.jpg";
		else if (menu == "Historystoppage")
			page = "../../Image/Temp/Historystoppage.jpg";
		else if (menu == "Liststoppage")//没有信号机故障维护图片
			page = "../../Image/Temp/Liststoppage.jpg";
		else if (menu == "weekdo")
			page = "../../Image/Temp/weekdo.jpg";
		else if (menu == "dayplan")
			page = "../../Image/Temp/DailaySchedulingScheme.jpg";
		else if (menu == "scheme")
			page = "../../Image/Temp/PhaseSequenceScheme.jpg";
		else if (menu == "stage")
			page = "../../Image/Temp/PhaseSequenceTable.jpg";
		else if (menu == "holidaydo")
			page = "../../Image/Temp/holidaydo.jpg";

		document.getElementById("iframeF").src = page;
		//document.getElementById("iframeF").style.background="#ffffff";
		if (isFullScreen == true) {
			document.getElementById("iframeF").style.width = $(document)
					.width();
			document.getElementById("iframeF").style.height = $(document)
					.height() - 195;
			document.getElementById("iframeDiv").style.position = "absolute";
			document.getElementById("iframeDiv").style.left = "0px";
			document.getElementById("iframeDiv").style.top = "118px";
		} else {
			document.getElementById("iframeF").style.width = "1024";
			document.getElementById("iframeF").style.height = $(document)
					.height() - 205;
			document.getElementById("iframeDiv").style.position = "absolute";
			
			document.getElementById("iframeDiv").style.left = (($(document).width()-1024)/2)+"px";
			document.getElementById("iframeDiv").style.top = "118px";
		}

	}
</script>
</html>