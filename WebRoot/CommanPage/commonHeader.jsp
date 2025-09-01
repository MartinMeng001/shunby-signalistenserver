<%@ page contentType="text/html; charset=gb2312"%>
<html>
	<head>
		<meta charset="UTF-8">
		<title></title>
<style type="text/css">
.cityleft{
	float:left;
	background: url(../../Image/header/title_button.jpg) no-repeat;
	width:4px;
	height:23px;
}
.cityright{
	float:left;
	background: url(../../Image/header/title_button.jpg) right no-repeat;
	width:4px;
	height:23px;
}
.city{
	background: url(../../Image/header/citytitlebg.png) repeat-x;
	font: 18px;
	font-weight: bold;
	color: #FFF;
	min-width:79px;
	padding-left:8px;
	padding-right:8px;
	height: 23px;
	line-height:23px;
	text-align:center;
	float:left;
}
</style>

	</head>
	<body style="margin: 0; padding: 0;">
		<table width="100%" border="0" align="center" cellpadding="0"
			cellspacing="0">
			<tr>
				<td colspan="3" valign="top">
					<table width="100%" border="0" cellspacing="0" cellpadding="0">
						<tr>
							<td class="leftHeaer">
								&nbsp;
							</td>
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
												<span>&nbsp;&nbsp;</span>
												<a href="javascript:login()" style="color:#0a558c;text-decoration:none;">
												<span>登录</span></a>
												<!--<span>&nbsp;&nbsp;</span><a href="javascript:geturl('register',false)"><span>注册</span></a>
											--></div>
										</td>
										<td align="right" valign="bottom">
										</td>
									</tr>
									<tr>
										<td align="left">
										</td>
										<td align="right" valign="bottom">	&nbsp;									
											<!--<div style="margin-top: 5px; margin-right: 10px;">
												<span> <input type="button" class="searchbutton"
														style="float: right" /> </span><span> <input type="text"
														id="search"
														style="width: 100px; height: 23px; float: right" /> </span>
											</div>
										--></td>
										<td align="right" valign="bottom">
										</td>
									</tr>
									<tr>
										<td width="40px">
										</td>
										<td align="left">
											<div class="cityleft">&nbsp;</div>
											<div class="city" id="cityname"></div>
											<div class="cityright">&nbsp;</div>
											<div style="float:right;margin-right:40px;color:#0a558c;font-size: 14px;font-weight: bold;">
												用户：<%=session.getAttribute("username") %>
											</div>
										</td>
										<td></td>
									</tr>
								</table>
							</td>
							<td class="rightHeader">
								&nbsp;
							</td>
						</tr>
					</table>
				</td>
			</tr>
			<tr>
				<td class="navtitlebar">
					&nbsp;
				</td>
				<td class="navtitlebar" style="width: 1016px;">
					<div id="nav">
						<!-- <div onclick="setSelect();">
							<a id="linkHome" href="#" class="easyui-linkbutton"
								data-options="plain:true"><label class="navtitlefont">首页</label></a>
						</div> -->
						<a id="linkControl" href="#" class="easyui-menubutton"
							data-options="menu:'#mm3',iconCls:'icon-control'"><label class="navtitlefont1">控制</label></a>
						<a id="linkMonitor" onclick="setNav('mm2');" href="#"
							class="easyui-menubutton"
							data-options="menu:'#mm2',iconCls:'icon-look'"> <label class="navtitlefont1">监控<font style="display:none;">1</font></label></a>
						<a id="linkSimulation" href="#" class="easyui-menubutton"
							data-options="menu:'#mm5',iconCls:'icon-simulate'"> <label class="navtitlefont1">仿真</label></a>
						<a id="linkAnalysis" href="#" class="easyui-menubutton"
							data-options="menu:'#mm6',iconCls:'icon-query'"> <label class="navtitlefont1">分析</label></a>
						<a id="linkSystem" href="#" class="easyui-menubutton"
							data-options="menu:'#mm1',iconCls:'icon-sys'"> <label class="navtitlefont1">系统</label></a>
						<a id="linkBug" href="#" class="easyui-menubutton"
							data-options="menu:'#mm4',iconCls:'icon-error'"> <label class="navtitlefont1">故障</label></a>
						<a id="linkUser" href="#" class="easyui-menubutton"
							data-options="menu:'#mm7',iconCls:'icon-user'"> <label class="navtitlefont1">用户</label></a>
						<a id="linkAbout" href="# " class="easyui-menubutton"
							data-options="menu:'#mm8',iconCls:'icon-help'"> <label class="navtitlefont1">关于</label></a>
					</div>
					<div id="items">
						<div id="mm1">							
							<div class="item" onclick="setNav('mm1');"
								data-options="iconCls:'icon-sys-gis'">
								<a href="javascript:geturl('gisDiagram',false)"><label class="navtitlefont2">GIS专属图</label></a>
							</div>
							<div class="menu-sep">
							</div>
							<div class="item" onclick="setNav('mm1');"
								data-options="iconCls:'icon-sys-cross'">
								<a href="javascript:geturl('intersection',true)"><label class="navtitlefont2">路口登记</label></a>
							</div>
							<div class="item" onclick="setNav('mm1');"
								data-options="iconCls:'icon-sys-section'">
								<a href="javascript:geturl('sections',true)"><label class="navtitlefont2">路段登记</label></a>
							</div>
							<div class="item" onclick="setNav('mm1');"
								data-options="iconCls:'icon-sys-road'">
								<a href="javascript:geturl('road',true)"><label class="navtitlefont2">道路登记</label></a>
							</div>
							<div class="item" onclick="setNav('mm1');"
								data-options="iconCls:'icon-sys-traffic'">
								<a href="javascript:geturl('trafficArea',true)"><label class="navtitlefont2">交通辖区</label></a>
							</div>
							<div class="menu-sep">
							</div>
							<div class="item" onclick="setNav('mm1');"
								data-options="iconCls:'icon-sys-holiday'">
								<a href="javascript:geturl('holiday',false)"><label class="navtitlefont2">节假日设置</label></a>
							</div>
							<div class="item" onclick="setNav('mm1');">
								<a href="javascript:geturl('special',false)"><label class="navtitlefont2">特殊时段设置</label></a>
							</div>
							<div class="item" onclick="setNav('mm1');">
								<a href="javascript:geturl('crowd',false)"><label class="navtitlefont2">道路拥堵级别设置</label></a>
							</div>
							<div class="menu-sep">
							</div>
							<div class="item" onclick="setNav('mm1');" >
								<a href="javascript:geturl('lab',false)"><label class="navtitlefont2">方案库</label></a>
							</div>
						</div>
						<!-- <div id="mm2">
                       <div class="item" onclick="setNav('mm2');" data-options="iconCls:'icon-moniter-common'">
                            <a href="javascript:geturl('commonMonitoring',true)">常规监控</a>
                        </div>
                        <div class="menu-sep">
                        </div>
                        <div class="item" onclick="setNav('mm2');" data-options="iconCls:'icon-moniter-cross'">
                            <a href="javascript:geturl('trafficFlowMonitoring',true)">交通流监控</a>
                        </div>
                        <div class="item" onclick="setNav('mm2');" data-options="iconCls:'icon-moniter-green'">
                            <a href="javascript:geturl('trunkLineGreenWave',true)">干线绿波监控</a>
                        </div>
                        <div class="menu-sep">
                        </div>
                        <div class="item" onclick="setNav('mm2');" data-options="iconCls:'icon-moniter-error'">
                            <a href="javascript:geturl('annunciatorMonitoring',true)">信号机状态、故障监控</a>
                        </div>
                        <div class="item" onclick="setNav('mm2');" data-options="iconCls:'icon-moniter-stream'">
                            <a href="javascript:geturl('annunciatorPhaseMonitoring',true)">信号机相序监控</a>
                        </div>
                        <div class="menu-sep">
                        </div>
                        <div class="item" onclick="setNav('mm2');">
                            <a href="javascript:geturl('trunkCrossMonitoring',true)">干线路口监控</a>
                        </div>
                        <div class="item" onclick="setNav('mm2');" data-options="iconCls:'icon-moniter-area'">
                            <a href="javascript:geturl('regionMonitoring',true)">协调区域路口监控</a>
                        </div>
                        <div class="item" onclick="setNav('mm2');" data-options="iconCls:'icon-moniter-task'">
                            <a href="javascript:geturl('specilMonitoring',true)">特勤任务监控</a>
                        </div>
                        
                    </div> -->
						<div id="mm3">

							<div>
								<span><label class="navtitlefont2">信号机</label></span>
								<div style="width: 150px">
									<div class="item" onmousedown="setNav('mm3');"
										data-options="iconCls:'icon-control-signal'">
										<a href="javascript:geturl('registersignal',true)"><label class="navtitlefont3">登记信号机</label></a>
									</div>
									<!--<div class="item" onmousedown="setNav('mm3');"
										data-options="iconCls:'icon-control-signal'">
										<a href="javascript:geturl('newsignal',false)"><label class="navtitlefont3">新建信号机</label></a>
									</div>
									
									-->
									<div class="item" onclick="setNav('mm3');"
										data-options="iconCls:'icon-sys-basic'">
										<a href="javascript:geturl('integrade',true)"><label class="navtitlefont3">修改信号机</label></a>
									</div>
									<div class="item" onclick="setNav('mm3');">
										<a href="javascript:geturl('copysignal',false)"><label class="navtitlefont3">复制信号机</label></a>
									</div>
									 <div class="item" onclick="setNav('mm3');">
										<a href="javascript:geturl('readsignal',false)"><label class="navtitlefont3">读取信号机</label></a>
									</div> 
								</div>
							<!--  
								<div style="width: 150px">
									<div class="item" onmousedown="setNav('mm3');"
										data-options="iconCls:'icon-control-signal'">
										<a href="javascript:geturl('integrade',true)"><label class="navtitlefont3">信号机控制</label></a>
									</div>
									<div class="item" onclick="setNav('mm3');"
										data-options="iconCls:'icon-sys-basic'">
										<a href="javascript:geturl('signal',true)"><label class="navtitlefont3">信号机登记</label></a>
									</div>
									<div class="item" onclick="setNav('mm3');">
										<a href="javascript:geturl('signalbasic',true)"><label class="navtitlefont3">信号机基本配置</label></a>
									</div>
									<div class="item" onclick="setNav('mm3');">
										<a href="javascript:geturl('annunciatorPreSet',true)"><label class="navtitlefont3">信号机预设配置</label></a>
									</div> 
								</div>
							 -->
							</div>
							<div class="menu-sep">
							</div>
							<div class="item" onclick="setNav('mm3');" data-options="iconCls:'icon-control-trunk'">
								<a href="javascript:geturl('mainLine',true)"><label class="navtitlefont2">干线</label></a>
							</div>
							<div class="item" onclick="setNav('mm3');"  data-options="iconCls:'icon-control-area'">
								<a href="javascript:geturl('area',true)"><label class="navtitlefont2">区域</label></a>
							</div>
							<div class="item" onclick="setNav('mm3');"  data-options="iconCls:'icon-control-route'">
								<a href="javascript:geturl('guard',true)"><label class="navtitlefont2">特勤线路</label></a>
							</div>
							<!--<div class="menu-sep">
							</div>
							 <div class="item" onclick="setNav('mm3');"
								data-options="iconCls:'icon-control-center'">
								<a href="javascript:geturl('center')"><label class="navtitlefont2">中心控制</label></a>
							</div>
							 -->
							<div class="menu-sep">
							</div>
							 <div class="item" onclick="setNav('mm3');">
								<a href="javascript:geturl('signalcenter',true)"><label class="navtitlefont2">信号机中心控制</label></a>
							</div> 
						</div>
						<div id="mm4">
							<div class="item" onclick="setNav('mm4');"
								data-options="iconCls:'icon-error-monitor'">
								<a href="javascript:geturl('Dynamicstoppage',false)"><label class="navtitlefont2">信号机故障监控</label></a>
							</div>
							<div class="menu-sep">
							</div>
							<div class="item" onclick="setNav('mm4');"
								 data-options="iconCls:'icon-error-history'">
								<a href="javascript:geturl('Historystoppage',false)"><label class="navtitlefont2">信号机故障历史</label></a>
							</div>
							<div class="menu-sep">
							</div>
							<div class="item" onclick="setNav('mm4');"
								data-options="iconCls:'icon-error_maintain'">
								<a href="javascript:geturl('Liststoppage',false)"><label class="navtitlefont2">信号机故障维护</label></a>
							</div>
						</div>
						<div id="mm5">
							<div class="item" onclick="setNav('mm5');"
								data-options="iconCls:'icon-simulate-over'">
								<a href="javascript:geturl('oversimulation',false)"><label class="navtitlefont2">路口满溢控制仿真</label></a>
							</div>
							<div class="item" onclick="setNav('mm5');">
								<a href="javascript:geturl('blocksimulation',false)"><label class="navtitlefont2">路口感应控制仿真</label></a>
							</div>
							<div class="item" onclick="setNav('mm5');"
								data-options="iconCls:'icon-simulate-green'">
								<a href="javascript:geturl('trunkLineSimulationShow',true)"><label class="navtitlefont2">绿波带仿真</label></a>
							</div>
							<!-- <div class="item" onclick="setNav('mm5');"
								data-options="iconCls:'icon-simulate-region'">
								<a href="#"><label class="navtitlefont2">区域协调仿真</label></a>
							</div>
							 -->
						</div>
						<div id="mm6">
							<div class="item" onclick="setNav('mm6');"
								data-options="iconCls:'icon-analytic-stream'">
								<a href="javascript:geturl('analysis', false)"><label class="navtitlefont2">交通流分析</label></a>
							</div>
							<div class="item" onclick="setNav('mm6');"
								data-options="iconCls:'icon-analytic-period'">
								<a href="javascript:geturl('analysisperiod', false)"><label class="navtitlefont2">交通流时段分析</label></a>
							</div>
							<div class="item" onclick="setNav('mm6');">
								<a href="javascript:geturl('analysishistory', false)"><label class="navtitlefont2">交通流明细</label></a>
							</div>
							<div class="item" onclick="setNav('mm6');">
								<a href="javascript:geturl('analysiscreateperiod', false)"><label class="navtitlefont2">交通流时段划分</label></a>
							</div>
						</div>
						<div id="mm7">
							<div class="item" onclick="setNav('mm7');"
								data-options="iconCls:'icon-sys-log'">
								<a href="javascript:geturl('log',false)"><label class="navtitlefont2">系统日志</label></a>
							</div>
							<div class="menu-sep">
							</div>
							<div class="item" onclick="setNav('mm7');">
								<a href="javascript:geturl('user')"><label class="navtitlefont2">用户管理</label></a>
							</div>
							<div class="menu-sep">
							</div>
							<div class="item" onclick="setNav('mm7');">
								<a href="javascript:geturl('actor')"><label class="navtitlefont2">用户组管理</label></a>
							</div>
							<div class="menu-sep">
							</div>
							<div class="item" onclick="setNav('mm7');">
								<a href="javascript:geturl('authority')"><label class="navtitlefont2">用户授权</label></a>
							</div>
							<div class="menu-sep">
							</div>
							<div class="item" onclick="setNav('mm7');">
								<a href="javascript:geturl('changepwd')"><label class="navtitlefont2">修改密码</label></a>
							</div>
						</div>
						<div id="mm8">
							<!-- <div class="item" onclick="setNav('mm8');">
								<a href="#"><label class="navtitlefont2">使用说明</label></a>
							</div> -->
							<div class="item" onclick="setNav('mm8');">
								<a href="javascript:geturl('about')"><label class="navtitlefont2">关于</label></a>
							</div>
							<!-- 
							<div class="item" onclick="setNav('mm8');"
data-options="iconCls:'icon-on-register'">
								<a href="javascript:geturl('register',false)"><label class="navtitlefont2">产品注册</label></a>
							</div>
						--></div>
					</div>
				</td>
				<td class="navtitlebar">
					&nbsp;
					<input type="text" id="txtHid" style="display: none" value="" />
					<input type="text" id="txtMouseOver" style="display: none" value="" />
				</td>
			</tr>
		</table>
		<input type="hidden" id="hidisFullScreen" />
	</body>
<script type="text/javascript">
$(function(){
    if("<%=session.getAttribute("username")%>"=='null'){
    	login();
    }else{

		var urlread = 'mapgeo!LoadJsonObjByID.action';
	    var paramsread = {
	    	id:0            
	    };
	    $.post(urlread,paramsread,function(dataread){
			document.getElementById("cityname").innerText = dataread.name;	
	    });
	    
	    geturl('home', true);
    }

});
</script>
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
	function setNav(obj) {
		var aId = document.getElementById("txtHid").value;
		if (aId != "" && aId != "undefined")
			setParentUnSelect(aId);
		//var divId = obj.parentNode.id;
		setNavSelect(obj);
	}

	function setNavSelect(divId) {
		if (divId == "mm1")
			setParentSelect("linkSystem");
		else if (divId == "mm2") {
			setParentSelect("linkMonitor");
			geturl('commonMonitoring', true);
		} else if (divId == "mm3")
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

	function getfooturl(menu, isFullScreen) {	
		var page = setPage(menu, isFullScreen);	
		document.getElementById("iframeF").src = page;
		setParentUnSelect(document.getElementById("txtHid").value);
	
		if (isFullScreen == true) {
			document.getElementById("iframeDiv").style.position = "absolute";
			document.getElementById("iframeDiv").style.left = "0px";
			document.getElementById("iframeDiv").style.top = "117px"
			document.getElementById("iframeF").style.width = $(document)
						.width();
			document.getElementById("iframeF").style.height = $(document)
						.height() - 165;
		} else {
			document.getElementById("iframeDiv").style.position = "absolute";
			document.getElementById("iframeDiv").style.left = (($(document)
						.width() - 1016) / 2)
						+ "px";
			document.getElementById("iframeDiv").style.top = "117px";
			document.getElementById("iframeF").style.width = "1016px";
			document.getElementById("iframeF").style.height = $(document)
						.height() - 165;
		}
		//setNavSelect("mm1")
		setNavSelect(divTitleId);
		
	}
	
	function divFooterDisplay(menu, isFullScreen, fontSize, tilte) {
		//直接输出div	
		var txtCount=parseInt(document.getElementById("txtCount").value);
		if(!document.getElementById(menu)){
		
			if(txtCount<6){//txtCount从0开始
				document.getElementById("tdFooter").innerHTML = document.getElementById("tdFooter").innerHTML +
					"<div id='"+menu+"' class='task"+fontSize+"f'>"+
						"<a href = \"javascript:getfooturl('"+ menu + "'," + isFullScreen + ");\"> <lable class='navtitlefont1'>"+tilte+"</lable> </a>"+
						"<img src='../../Image/footer/taskclose.png' class='taskimg' onclick='CloseTask(this);' />"+
					"</div>"; 				
			}
			footerCount=txtCount;
			footerCount++;	
			document.getElementById("txtCount").value=footerCount;
		}
	}

	function geturl(menu, isFullScreen) {
		var page=setPage(menu, isFullScreen);
		
		//系统			
		if (menu == "gisDiagram") {
			divFooterDisplay('gisDiagram', false, '5', 'GIS专属图');
		} else if (menu == "intersection") {
			divFooterDisplay('intersection', true, '4', '路口登记');
		} else if (menu == "sections") {
			divFooterDisplay('sections', true, '4', '路段登记');
		} else if (menu == "road") {
			divFooterDisplay('road', true, '4', '道路登记');
		} else if (menu == "trafficArea") {
			divFooterDisplay('trafficArea', true, '4', '交通辖区');
		} else if (menu == "holiday") {
			divFooterDisplay('holiday', false, '5', '节假日设置');
		} else if (menu == "special") {
			divFooterDisplay('special', false, '6', '特殊时段设置');
		} else if (menu == "crowd") {
			divFooterDisplay('crowd', false, '6', '拥堵级别设置');
		}
		//监控
		else if (menu == "commonMonitoring") {
			divFooterDisplay('commonMonitoring', true, '4', '常规监控');
		}
		//控制
		else if (menu == "lab") {
			divFooterDisplay('lab', false, '3', '方案库');
		}else if(menu == "registersignal"){
			divFooterDisplay('registersignal', true, '5', '登记信号机');
		}else if (menu == "newsignal") {
			divFooterDisplay('newsignal', true, '5', '新建信号机');
		}else if (menu == "integrade") {
			divFooterDisplay('integrade', true, '5', '修改信号机');
		}else if (menu == "copysignal") {
			divFooterDisplay('copysignal', true, '5', '复制信号机');
		}else if (menu == "readsignal") {
			divFooterDisplay('readsignal', true, '5', '读取信号机');
		}else if (menu == "mainLine") {
			divFooterDisplay('mainLine', true, '2', '干线');
		}else if (menu == "area") {
			divFooterDisplay('area', true, '4', '区域设置');
		}else if (menu == "guard") {
			divFooterDisplay('guard', true, '4', '特勤线路');
		} else if (menu == "center") {
			divFooterDisplay('center', true, '4', '中心控制');
		} else if (menu == "signalcenter") {
			divFooterDisplay('signalcenter', true, '5', '信号机控制');
		}
		//故障
		else if (menu == "Dynamicstoppage") {
			divFooterDisplay('Dynamicstoppage', false, '7', '信号机故障监控');
		} else if (menu == "Historystoppage") {
			divFooterDisplay('Historystoppage', false, '7', '信号机故障历史');
		} else if (menu == "Liststoppage") {
			divFooterDisplay('Liststoppage', false, '7', '信号机故障维护');
		}
		//仿真
		else if (menu == "trunkLineSimulationShow") {
			divFooterDisplay('trunkLineSimulationShow', true, '5', '绿波带仿真');
		}else if(menu == "oversimulation"){
			divFooterDisplay('oversimulation', false, '8', '路口满溢控制仿真');			
		}else if(menu == "blocksimulation"){
			divFooterDisplay('blocksimulation', false, '8', '路口堵塞控制仿真');			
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
		//用户
		else if (menu == "log") {
			divFooterDisplay('log', false, '4', '系统日志');
		} else if (menu == "user") {
			divFooterDisplay('user', false, '4', '用户管理');
		} else if (menu == "actor") {
			divFooterDisplay('actor', false, '5', '用户组管理');
		} else if (menu == "authority") {
			divFooterDisplay('authority', false, '4', '用户授权');
		}
		else if (menu == "changepwd") {
			divFooterDisplay('changepwd', false, '4', '修改密码');
		}
		//关于		
		else if (menu == "register") {
			divFooterDisplay('register', false, '4', '产品注册');
		}
		else if (menu == "about") {
			divFooterDisplay('about', false, '4', '关于');
		}

		var txtCount=parseInt(document.getElementById("txtCount").value);
		if(txtCount<=6){	
			document.getElementById("iframeF").src = page;
			SetFrameSize(isFullScreen);		
		}else {		
			footerCount--;
			document.getElementById("txtCount").value=footerCount;
			alert("已经打开了六个，请关闭其他的页面，再打开新页面");
		}		
	}
    var divTitleId;
	function setPage(menu, isFullScreen) {
		var page;
		
		if (menu == "home") {
			page = "../../CommanPage/Home.jsp";		}		
		//系统			
		else if (menu == "gisDiagram") {
			page = "../../page/sysSet/GISDiagram/gisDiagramList.jsp";
			divTitleId="mm1";
		} else if (menu == "intersection") {
			page = "../../page/sysSet/Intersection/IntersectionList.jsp";
			divTitleId="mm1";
		} else if (menu == "sections") {
			page = "../../page/sysSet/Sections/SectionsList.jsp";
			divTitleId="mm1";
		} else if (menu == "road") {
			page = "../../page/sysSet/Road/RoadList.jsp";
			divTitleId="mm1";
		} else if (menu == "trafficArea") {
			page = "../../page/sysSet/TrafficArea/TrafficAreaList.jsp";
			divTitleId="mm1";
		} else if (menu == "holiday") {
			page = "../../page/sysSet/holiday/holidayList.jsp";
			divTitleId="mm1";
		} else if (menu == "special") {
			page = "../../page/sysSet/special/specialIntervalList.jsp";
			divTitleId="mm1";
		} else if (menu == "crowd") {
			//page = "../../page/sysSet/Jams!LoadInit.action";
			page = "../../page/sysSet/TrafficRunLevel/TrafficLevel.jsp";
			divTitleId="mm1";
		}
		//监控
		else if (menu == "commonMonitoring") {
			page = "../../page/monitoring/CommonMonitoring/BasePageMonitoring.jsp";
			divTitleId="mm2";
		}
		//控制
		else if (menu == "lab") {
			page = "../../page/Control/SignalLab/SignalLabList.jsp";
			divTitleId="mm3";
		}else if (menu == "newsignal") {
			page = "../../page/centerControl/integrade/NewSignal.jsp";
			divTitleId="mm3";
		}else if (menu == "registersignal") {
			page = "../../page/centerControl/integrade/RegisterSignal.jsp";
			divTitleId="mm3";
		}else if (menu == "integrade") {
			page = "../../page/centerControl/integrade/schemeList.jsp";
			divTitleId="mm3";
		}else if (menu == "copysignal") {
			page = "../../page/sysSet/AnnunciatorPreSet/SigalCopy.jsp";
			divTitleId="mm3";
		}else if (menu == "readsignal") {
			page = "../../page/centerControl/integrade/ReadSignal.jsp";
			divTitleId="mm3";
		}else if (menu == "mainLine") {
			page = "../../page/centerControl/mainLine/mainLineList.jsp";
			divTitleId="mm3";
		}else if (menu == "area") {
			page = "../../page/centerControl/areaSet/areaList.jsp";
			divTitleId="mm3";
		}else if (menu == "guard") {
			page = "../../page/centerControl/guard/guardLineList.jsp";
			divTitleId="mm3";
		}else if (menu == "center") {
            page = "../../page/workbench/workbench.jsp";
			divTitleId="mm3";
		}else if (menu == "signalcenter") {
            page = "../../page/centerControl/integrade/CenterControlSignal.jsp";
			divTitleId="mm3";
		}
		//故障
		else if (menu == "Dynamicstoppage") {
			page = "../../page/stoppage/stoppage/Dynamicstoppage.jsp";
			divTitleId="mm4";
		} else if (menu == "Historystoppage") {
			page = "../../page/stoppage/stoppageHistory/Historystoppage.jsp";
			divTitleId="mm4";
		} else if (menu == "Liststoppage") {
			page = "../../page/stoppage/stoppageHistory/Liststoppage.jsp";
			divTitleId="mm4";
		}
		//仿真
		else if (menu == "trunkLineSimulationShow") {
			page = "../../page/Control/TrunkLine/SimulationLineList.jsp";
			divTitleId="mm5";
		}else if(menu == "oversimulation"){
			page = "../../page/simulation/IntersectionSimulation/oversimulation.jsp";
			divTitleId="mm5";	
		}else if(menu == "blocksimulation"){
			page = "../../page/simulation/IntersectionSimulation/controlsimulation.jsp";
			divTitleId="mm5";
		}
		//分析
		else if (menu == "analysis") {
			page = "../../page/analytic/trafficFlow/TrafficFlowList.jsp";
			divTitleId="mm6";
		} else if (menu == "analysisperiod") {
			page = "../../page/analytic/timeFlow/TimeFlowList.jsp";
			divTitleId="mm6";
		} else if (menu == "analysishistory") {
			page = "../../page/analytic/timeFlow/detectionQuery.jsp";
			divTitleId="mm6";
		} else if (menu == "analysiscreateperiod") {
			page = "../../page/analytic/timeFlow/flowperiodList.jsp";
			divTitleId="mm6";
		}
		//用户
		else if (menu == "log") {
			page = "../../page/log/loglist.jsp";
			divTitleId="mm7";
		} else if (menu == "user") {
			page = "../../page/userGroup/UserManger.jsp";
			divTitleId="mm7";
		} else if (menu == "actor") {
			page = "../../page/userGroup/UserGroupManager.jsp";
			divTitleId="mm7";
		} else if (menu == "authority") {
			page = "../../page/userGroup/Authority.jsp";
			divTitleId="mm7";
		}
		else if (menu == "changepwd") {
			page = "../../page/userGroup/ChangePwd.jsp";
			divTitleId="mm7";
		}
		//关于		
		else if (menu == "register") {
			page = "../../page/register/keylist.jsp";
			divTitleId="mm8";
		}
		else if (menu == "about") {
			page = "../../page/about/about.jsp";
			divTitleId="mm8";
		}
		return page;
	}

	function SetFrameSize(isFullScreen) {

		document.getElementById("hidisFullScreen").value = isFullScreen;

		if (isFullScreen == true) {
			document.getElementById("iframeDiv").style.position = "absolute";
			document.getElementById("iframeDiv").style.left = "0px";
			document.getElementById("iframeDiv").style.top = "117px"
			document.getElementById("iframeF").style.width = $(document)
					.width();
			document.getElementById("iframeF").style.height = $(document)
					.height() - 165;
		} else {
			document.getElementById("iframeDiv").style.position = "absolute";
			document.getElementById("iframeDiv").style.left = (($(document)
					.width() - 1016) / 2)
					+ "px";
			document.getElementById("iframeDiv").style.top = "117px";
			document.getElementById("iframeF").style.width = "1016px";
			document.getElementById("iframeF").style.height = $(document)
					.height() - 165;
		}
	}
	function login(){
		window.location.href="../../Login.jsp";
	}
</script>
</html>
