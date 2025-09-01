<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<%
	String path = request.getContextPath();
%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=UTF-8" />
		<title>信号机预设配置</title>
		<link rel="stylesheet" type="text/css"
			href="../../../CSS/PublicUI.css">
		<link href="../../../CSS/nav.css" rel="stylesheet" type="text/css" />
		<link href="../../../CSS/MasterCss.css" rel="stylesheet" type="text/css" />
  	    <link rel="stylesheet" href="../../../CSS/Common.css" type="text/css"></link>
        <link rel="stylesheet" href="../../../CSS/css3buttons.css" type="text/css"></link>
        <link rel="stylesheet" href="../../../CSS/commanTable.css" type="text/css"></link>
        <link rel="stylesheet" href="../../../CSS/dropable.css" type="text/css"></link>
        <link rel="stylesheet" href="../../../CSS/stylesheets/simulation.css" type="text/css"></link>
		<link rel="stylesheet" type="text/css"
			href="http://serverapi.arcgisonline.com/jsapi/arcgis/3.1/js/dojo/dijit/themes/claro/claro.css" />
		<style>
</style>
	<link rel="stylesheet" href="../../../jeasyui/thems/gray/easyui.css" type="text/css"></link></head>
	<body class="claro" style="width: 100%">
		<%@ include file="../../../CommanPage/commonHeader.jsp"%>
		      <tr>
			<td width="100%" colspan="2" id="mainContent">
			 <div class="contentarea">
			<div class="toptitlearea">
				&nbsp;&nbsp;系统-->路口登记
			</div>
			<table cellpadding="0" cellspacing="0" border="0" class="listtable">
				<tr>
					<td class="mapArea">
					<div id="map">
					</div>
				    </td>
					<td class="operatelistarea">
						<div class="operatetitle">
							&nbsp;&nbsp;路口操作
						</div>
						<div class="operatebutton" style="height:262px">
							&nbsp;&nbsp;<a class="button" href="javascript:openPhaseSequenceTable()"><span class="cog icon" ></span>相位相序表</a>
							&nbsp;&nbsp;<a class="button" href="javascript:openPhaseSequenceScheme()"><span class="fork icon"></span>相位相序配时方案</a>
							&nbsp;&nbsp;<a class="button" href="javascript:OpenWindow('中心控制--》单信号机方案配置--》日计划表方案', 'DailaySchedulingScheme.jsp')"><span class="move icon"></span>日计划表方案</a>
                            &nbsp;&nbsp;<a class="button" href="javascript:OpenWindow('中心控制--》单信号机方案配置--》周日调度表方案', 'DaySchedulingScheme.jsp')"><span class="move icon"></span>周日调度表方案</a>
                            &nbsp;&nbsp;<a class="button" href="javascript:OpenWindow('中心控制--》单信号机方案配置--》节假日调度表方案', 'HolidaysSchedulingScheme.jsp')"><span class="move icon"></span>节假日调度表方案</a>
						     &nbsp;&nbsp;<a class="button" href="javascript:OpenWindow('中心控制--》单信号机方案配置--》特殊时段调度表方案', 'SepcialSchedulingScheme.jsp')"><span class="move icon"></span>特殊时段调度表方案</a>
						     &nbsp;&nbsp;<a class="button" href="javascript:OpenWindow('中心控制--》区域设置--》特殊时段调度表方案', '../RegionConfig/RegionHarmonizeSet.jsp')"><span class="move icon"></span>区域协调时段设置</a>
						     &nbsp;&nbsp;<a class="button" href="javascript:OpenWindow('测试', '../../monitoring/VideoAndPhaseMonitoring/VideoAndPhaseMonitoring.jsp')"><span class="move icon"></span>test</a>
						     &nbsp;&nbsp;<a class="button" href="javascript:OpenWindow('测试', '../../simulation/TrunkLineSimulation/TrunkLineSimulation.jsp')"><span class="move icon"></span>test1</a>
						     &nbsp;&nbsp;<a class="button" href="javascript:OpenWindow('测试', '../../simulation/TrunkLineSimulation/TrunkLineSimulationChart.jsp')"><span class="move icon"></span>test2</a>
						     
						        &nbsp;&nbsp;<a class="button" href="javascript:OpenWindowCustomer(1024,600,'测试', '../../simulation/RegionSimulation/RegionSimulation.jsp')"><span class="move icon"></span>test1</a>
						     &nbsp;&nbsp;<a class="button" href="javascript:OpenWindowCustomer(1024,600,'测试', '../../simulation/RegionSimulation/RegionSimulationChart.jsp')"><span class="move icon"></span>test2</a>
						     
						      &nbsp;&nbsp;<a class="button" href="javascript:OpenWindow('测试', '../../simulation/CrossingSimulation/CrossingSimulation.jsp')"><span class="move icon"></span>test423</a>
						      &nbsp;&nbsp;<a class="button" href="javascript:OpenWindow('测试', '../../stoppage/stoppageHistory/Liststoppage.jsp')"><span class="move icon"></span>test423</a>
						        &nbsp;&nbsp;<a class="button" href="javascript:OpenWindowCustomer(820,550,'测试', '../../stoppage/stoppage/Dynamicstoppage.jsp')"><span class="move icon"></span>test423</a>
						        &nbsp;&nbsp;<a class="button" href="javascript:OpenWindowCustomer(820,550,'测试', '../../stoppage/stoppageHistory/Historystoppage.jsp')"><span class="move icon"></span>test423</a>
						     
						 <a class="button" href="javascript:OpenWindowCustomer(840,550,'测试', '../../Control/TrunkLine/TrunkLineHarmonize.jsp')"><span class="move icon"></span>test1</a>
						 <a class="button" href="javascript:OpenWindowCustomer(840,550,'测试', '../../Control/TrunkLine/TrunkLineHarmonizeScheme.jsp')"><span class="move icon"></span>test1</a>
						 
						  <a class="button" href="javascript:OpenWindowCustomer(1024,600,'测试', '../../Control/TrunkLine/TrunkLineSimulation.jsp')"><span class="move icon"></span>test1</a>
						 <a class="button" href="javascript:OpenWindowCustomer(1024,600,'测试', '../../Control/TrunkLine/TrunkLineSimulationShow.jsp')"><span class="move icon"></span>test1</a>
						 
						   <a class="button" href="javascript:OpenWindowCustomer(1024,600,'测试', '../../Control/TrunkLine/TrunkLineSimulation.jsp')"><span class="move icon"></span>test1</a>
						 <a class="button" href="javascript:OpenWindowCustomer(820,500,'测试', '../../Control/RegionConfig/RegionHarmonizeSet.jsp')"><span class="move icon"></span>test1</a>
						  <a class="button" href="javascript:OpenWindowCustomer(1024,600,'测试', '../../Control/RegionConfig/RegionSimulation.jsp')"><span class="move icon"></span>test1</a>
						    <a class="button" href="javascript:OpenWindowCustomer(1024,600,'测试', '../../Control/RegionConfig/RegionSimulationChart.jsp')"><span class="move icon"></span>test1</a>
						    
						    
						     <a class="button" href="javascript:OpenWindowCustomer(1024,600,'测试', '../../Control/SecretService/SecretServiceMission.jsp')"><span class="move icon"></span>test1</a>
						  <a class="button" href="javascript:OpenWindowCustomer(1024,600,'测试', '../../Control/SecretService/SecretServiceMonitor.jsp')"><span class="move icon"></span>test1</a>
						    <a class="button" href="javascript:OpenWindowCustomer(1024,600,'测试', '../../Control/SecretService/SecretServiceSimulation.jsp')"><span class="move icon"></span>test1</a>
						   
						</div>
						<div class="operatetitle">
							&nbsp;&nbsp;路口列表
						</div>
						<div class="operatelist">
							<table cellpadding="0" cellspacing="0" border="0"
								class="operatelisttable">
								<tr>
									<th>
										路口名称
									</th>
									<th>
										路口形状
									</th>
								</tr>
								<tr>
									<td>
										路口1
									</td>
									<td>
										十字路口
									</td>
								</tr>
								<tr>
									<td>
										路口1
									</td>
									<td>
										十字路口
									</td>
								</tr>
								<tr>
									<td>
										路口1
									</td>
									<td>
										十字路口
									</td>
								</tr>
								<tr>
									<td>
										路口1
									</td>
									<td>
										十字路口
									</td>
								</tr>
								<tr>
									<td>
										路口1
									</td>
									<td>
										十字路口
									</td>
								</tr>
							</table>
						</div>
					</td>
				</tr>
			</table>
		</div>
			</td>
			</tr>
		<%@ include file="../../../CommanPage/CommonFooter.jsp"%>
		<div id="winEdit" >
		</div>
	</body>
	<script type="text/javascript"
		src="../../../jeasyui/jquery-1.7.2.min.js"></script>
	<script type="text/javascript" src="../../../js/slide.js"></script>
	<script type="text/javascript" src="../../../jeasyui/jquery.easyui.min.js"></script>
	<script type="text/javascript">
	var djConfig = {
		parseOnLoad : true
	};
	//相位相序表
	function openPhaseSequenceTable()
	{
	   $('#winEdit').window({
			title: '中心控制--》单信号机方案配置--》相位相序表',
			width: 800,
			height:500,
			modal: true,
			shadow: false,
			closable: true,
			draggable: false,
			minimizable:false,
			maximizable:false,
			resizable:false
			});
	    $('#winEdit').load('PhaseSequenceTable.jsp');
	}
	//相位相序配时方案
	function openPhaseSequenceScheme()
	{
	      $('#winEdit').window({
			title: '中心控制--》单信号机方案配置--》相位相序配时方案',
			width: 800,
			height:500,
			modal: true,
			shadow: false,
			closable: true,
			draggable: false,
			minimizable:false,
			maximizable:false,
			resizable:false
			});
	    $('#winEdit').load('PhaseSequenceScheme.jsp');
	}
	function OpenWindow(title,url)
	{
	    $('#winEdit').window({
			title: title,
			width: 800,
			height:500,
			modal: true,
			shadow: false,
			closable: true,
			draggable: false,
			minimizable:false,
			maximizable:false,
			resizable:false
			});
	    $('#winEdit').load(url);
	}
	function OpenWindowCustomer(width,height,title,url)
	{
	    $('#winEdit').window({
			title: title,
			width: width,
			height:height,
			modal: true,
			shadow: false,
			closable: true,
			draggable: false,
			minimizable:false,
			maximizable:false,
			resizable:false
			});
	    $('#winEdit').load(url);
	}
	function vsmSet()
	{
	    $('#winEdit').window({
			title: '系统--》信号机预设--》预设诱导信息',
			width: 620,
			height:480,
			modal: true,
			shadow: false,
			closable: true,
			draggable: false,
			minimizable:false,
			maximizable:false,
			resizable:false
			});
	    $('#winEdit').load('vmsSet.jsp');
	}
	function PrecedenceSet()
	{
	   
	     $('#winEdit').window({
			title: '系统--》信号机预设--》日计划',
			width: 815,
			height:535,
			modal: true,
			shadow: false,
			closable: true,
			draggable: false,
			minimizable:false,
			maximizable:false,
			resizable:false
			});
	    $('#winEdit').load('vmsSet.jsp');
	}
	function PhaseSet()
	{
	     $('#winEdit').window({
			title: '系统--》信号机预设--》日计划',
			width: 815,
			height:535,
			modal: true,
			shadow: false,
			closable: true,
			draggable: false,
			minimizable:false,
			maximizable:false,
			resizable:false
			});
	    $('#winEdit').load('PhaseSequenceTable.jsp');
	}
</script>
	<script type="text/javascript"
		src="http://serverapi.arcgisonline.com/jsapi/arcgis/?v=3.1"></script>
	<script type="text/javascript">
	dojo.require("dijit.layout.BorderContainer");
	dojo.require("dijit.layout.ContentPane");
	dojo.require("esri.map");
	dojo.require("esri.layers.agstiled");
	dojo.require("esri.toolbars.draw");
	dojo.require("esri.geometry");
	dojo.require("esri.dijit.InfoWindow");

	var map, tb;
	function init() {
		initPageStyle();
		var initExtent = new esri.geometry.Extent( {
			"xmin" : 115.2694675,
			"ymin" : 39.3329715,
			"xmax" : 117.4693025,
			"ymax" : 41.165978499999994,
			"spatialReference" : {
				"wkid" : "WGS84"
			}
		});
		map = new esri.Map("map", {
			extent : initExtent,
			isPan : true,
			logo : false
		});
		dojo.connect(map, "onLoad", initToolbar);
		dojo.connect(map, "onLoad", showGraphic);
		dojo.connect(map, 'onLoad', function(map) { 
          dojo.connect(dijit.byId('map'), 'resize', map,map.resize); 
          map.infoWindow.resize(300, 200);
        });
		var basemap = new esri.layers.ArcGISTiledMapServiceLayer(
				"http://suyq-d:8399/arcgis/rest/services/peking/MapServer");
		map.addLayer(basemap);

	}

	function initToolbar(map) {
		tb = new esri.toolbars.Draw(map);

	}

	function showGraphic() {

		var myPoint = {
			"geometry" : {
				"x" : 116.38723095754372,
				"y" : 39.90921207616627,
				"spatialReference" : {
					"wkid" : "WGS84"
				}
			}
		}

		var symbol =  new esri.symbol.PictureMarkerSymbol({
                "url":"../../../Image/signal_error_32.png",
                 "height":16,
                 "width":16,
                  "type":"esriPMS"
               });

		ShowWindonBase = "<table width='280' border='0' cellspacing='0' cellpadding='0'>"+
                         " <tr>"+
                         "<td  width='80px'>名称：</td>"+
                         "<td><input name='txtName' type='text' width='60'/></td>"+
                         "</tr>"+
                         "<tr>"+
                         "<td>IP:</td>"+
                         " <td><input name='txtIp' type='text' width='60'/></td>"+
                         "</tr>"+
                         "<tr>"+
                         "<td>MAC地址:</td>"+
                         "<td><input name='txtMAC' type='text' width='60'/></td>"+
                         " </tr>"+
                         "<tr>"+
                         "<td>编号:</td>"+
                         "<td><input name='txtNu' type='text' width='60'/></td>"+
                         "</tr>"+
                         "<tr>"+
                         "<td>&nbsp;</td>"+
                         "<td></td>"+
                         "</tr>"+
                         "<tr>"+
                         "<td align='right' style='padding-right: 10px' colspan='2'>"+
						 "<a class='button'><span class='cog icon'></span>连 接</a>"+
						 "<a class='button'><span class='cog icon'></span>保 存</a>"+
						 "<a class='button'><span class='cog icon'></span>取 消</a></td>"+
                         "</tr>"+
                         "</table>";
		var MyinfoTemplate = new esri.InfoTemplate();

		MyinfoTemplate.setTitle("信号机");
		MyinfoTemplate.setContent(ShowWindonBase);

		var graphic = new esri.Graphic(myPoint);
		graphic.setSymbol(symbol);
		graphic.setInfoTemplate(MyinfoTemplate);

		map.graphics.add(graphic);

	}
	function initPageStyle() {
		var nwidth = $(document).width() - 1024;
		$("#ntitle").width(nwidth - 20);
		var bgw = parseInt(nwidth / 2);
		$("#mtitle").width(bgw);
		$("#mtitle2").width(bgw);
		$("#botomleft").width(bgw);
		$("#botomright").width(bgw);
		$("#mainContent").height($(document).height() - 235);
	}
	dojo.addOnLoad(init);
</script>

</html>