<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<%
	String path = request.getContextPath();
	session.setAttribute("moduleName", "module.analysis");	
%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
	<head>
		<title>交通流分析</title>
		<meta http-equiv="pragma" content="no-cache">
		<meta http-equiv="cache-control" content="no-cache">
		<meta http-equiv="expires" content="0">
		<meta http-equiv="keywords" content="keyword1,keyword2,keyword3">
		<meta http-equiv="description" content="This is my page">
		<link rel="stylesheet" href="../../../jeasyui/thems/gray/easyui.css"
			type="text/css"></link>
		<link rel="stylesheet" href="../../../jeasyui/thems/icon.css"
			type="text/css"></link>
		<link rel="stylesheet" href="../../../CSS/jeasyui.css" type="text/css"></link>
		<link rel="stylesheet" href="../../../CSS/PublicUI.css"
			type="text/css"></link>
		<link rel="stylesheet" href="../../../CSS/css3buttons.css"
			type="text/css"></link>
		<link rel="stylesheet" href="../../../CSS/stylesheets/css3buttonsedit.css"
			type="text/css"></link>		
		<link rel="stylesheet" href="../../../CSS/Common.css" type="text/css"></link>
		<link rel="stylesheet" href="../../../CSS/ListPageStyle.css"
			type="text/css" />
		<script type="text/javascript"
			src="../../../jeasyui/jquery-1.7.2.min.js"></script>
		<script type="text/javascript"
			src="../../../jeasyui/jquery.easyui.min.js"></script>
		<script type="text/javascript"
			src="../../../js/highcharts/highcharts.js"></script>
		<script type="text/javascript"
			src="../../../js/highcharts/exporting.js"></script>
		
		<script src="../../../js/common.js" type="text/javascript"></script>	
<!--		<script type="text/javascript"-->
<!--			src="../../../jeasyui/jquery-1.8.0.min.js"></script>-->
<!--		<script type="text/javascript"-->
<!--			src="../../../jeasyui/jquery.easyui.min.js"></script>-->
			
		<link rel="stylesheet" href="../../../jqueryui/themes/base/jquery.ui.all.css" />
		<script type="text/javascript" src="../../../jqueryui/external/jquery.bgiframe-2.1.2.js"></script>
		<script type="text/javascript" src="../../../jqueryui/ui/jquery.ui.core.js"></script>
		<script type="text/javascript" src="../../../jqueryui/ui/jquery.ui.widget.js"></script>
		<script type="text/javascript" src="../../../jqueryui/ui/jquery.ui.mouse.js"></script>
		<script type="text/javascript" src="../../../jqueryui/ui/jquery.ui.draggable.js"></script>
		<script type="text/javascript" src="../../../jqueryui/ui/jquery.ui.position.js"></script>
		<script type="text/javascript" src="../../../jqueryui/ui/jquery.ui.resizable.js"></script>
		<script type="text/javascript" src="../../../jqueryui/ui/jquery.ui.dialog.js"></script>	
		<script type="text/javascript" src="../../../jeasyui/locale/easyui-lang-zh_CN.js"></script>
	 <script type="text/javascript">
		var chartdata=new Array();
		var Xdata=new Array();
		var startyear;
		var startmonth;
		var startday;
		var endyear;
		var endmonth;
		var endday;
		var j = 0;
		
		$(function () { 
		 	$("#container").height($(window).height()-160);
		 	$("#dtStart").datetimebox({
			formatter:formatD,
				 editable:false,
				 width:128
			});
			$("#dtEnd").datetimebox({
				formatter:formatD,
				 editable:false,
				 width:128
			});
			$("#dtOutStart").datetimebox({
				formatter:formatD,
				 editable:false,
				 width:128
			});
		$("#dtOutEnd").datetimebox({
				formatter:formatD,
				 editable:false,
				 width:128
			});
			
		});
		//应 提出 公共 方法  设置 日期格式

			//function formatD(date){
			//return date.getFullYear()+"-"+(date.getMonth()+1)+"-"+date.getDate();
			//}
			
			 //日期格式化   
function formatD(date){  
 var month = date.getMonth()+1;  
 if( "" != date ){  
  if( date.getMonth() +1 < 10 ){  
   month = '0' + (date.getMonth() +1);  
  }  
  var day = date.getDate();  
   if( date.getDate() < 10 ){  
    day = '0' + date.getDate();  
 }  
  return date.getFullYear()+'-'+month+'-'+day+" "+date.getHours()+":"+date.getMinutes()+":"+date.getSeconds();//将2011-01-01  17：20：08 这种格式转换为2011-01-01  17：00：00   
 }else{  
     return "";  
    }  
   }  
			
			
		//根据对象 类型 获取 该类型 的
		//function changeSelObject() {
		//	var _selObject = $("#selObject").val();
		//	if(_selObject=="-1")
		//	{
		//		alert("请选择分析对象。");
		//	}
		//	else
		//	{ 
		//		var url = 'analysisperiod!GetAnalysisObject.action';
		//		
		//		var postPbjects = '{ "type":"'+_selObject+'"}';
		//		var params = { 
		//				jsonObjects : postPbjects
		//			};
		//		$.post(url,params, function (data) {
		//			var selId = document.getElementById('selContent');
		//			selId.options.length = 0;
		//			
		//			 $.each(data.rows, function(i) {
		//				 selId.options.add(new Option(data.rows[i].name,data.rows[i].itemid));	  
		//			 }); 		 
		//		});
		//	}
		//}
		var currselobj;
		var _selObject;
		function changeSelObjectdiv(value){
		    currselobj = value;
			_selObject=value;
			var url = 'analysisperiod!GetAnalysisObject.action';
			var postPbjects = '{ "type":"'+_selObject+'"}';
			var params = { 
					jsonObjects : postPbjects
				};
			//alert(postPbjects);
			$.post(url,params, function (data) {

				var selId = document.getElementById('selContent');
				selId.options.length = 0;
				
				 $.each(data.rows, function(i) {
					 selId.options.add(new Option(data.rows[i].name,data.rows[i].itemid));	  
				 }); 		 
			});
			var tddetail = document.getElementById('tddetail');
			if (value=="1"){
				tddetail.innerHTML ='路口：';
				spanSelText.innerHTML ='路口';
			}
			else if (value=="2"){
				tddetail.innerHTML ='干线：';
				spanSelText.innerHTML ='干线';
			}
			else if (value=="3"){
				tddetail.innerHTML ='道路：';
				spanSelText.innerHTML ='道路';
			}
			else if (value=="4"){
				tddetail.innerHTML ='区域：';
				spanSelText.innerHTML ='区域';
			}
			else if (value=="5"){
				tddetail.innerHTML ='辖区：';
				spanSelText.innerHTML ='辖区';
			}
		}
		//开始时间和结束时间比较大小
		function DateCompare() {

			var datevalue1 = $("#dtStart").datetimebox("getValue");
			var datevalue2 = $("#dtEnd").datetimebox("getValue");

			if (datevalue1 == "") {
				alert("请输入分析时间范围的开始时间。");
				return false;
			}
			if (datevalue2 == "") {
				alert("请输入分析时间范围的结束时间。");
				return false;
			}
			if (datevalue1 != "" && datevalue2 != "")//如果开始时间和终止时间均不为空，才进行时间比较
			{
				if (Date.parse(datevalue1) > Date.parse(datevalue2)) {
					alert("分析时间范围的开始时间不能大于结束时间。");
					return false;
				}
				return true;
			}
		}
		//排除开始时间 和 排除结束时间 比较 
		function OutDateCompare() {

			var datevalue1 = $("#dtOutStart").datetimebox("getValue");
			var datevalue2 = $("#dtOutEnd").datetimebox("getValue");
 
			if (datevalue1 != "" && datevalue2 == "") {
				alert("请输入排除时间范围的结束时间。");
				return false;
			}
			if (datevalue1 == "" && datevalue2 != "") {
				alert("请输入排除时间范围的开始时间。");
				return false;
			}
			if (datevalue1 != "" && datevalue2 != "")//如果开始时间和终止时间均不为空，才进行时间比较
			{
				if (datevalue1 > datevalue2) {
					alert("排除时间范围的开始时间不能大于结束时间。");
					return false;
				} 
			}
		 	return true;
		}
		//点击 分析 按钮 
		function addAnalytic() { 
			_selObject = $("#selObject").val();
			if(_selObject=="-1")
			{ alert("请选择分析对象类型。");return; }
			
			var _selContent =$("#selContent").val(); 
			if(_selContent=="")
			{	alert("请选择分析对象。");return; }
		 
			if (!DateCompare()) return;
			 if (!OutDateCompare()) return;
		
			GetChartData();
			
			j++;

		}
		//生成 图表 
		function GetChartData() {
	 	 
			var type= currselobj;//分析对象类型 1路口，2干线，3道路，4区域，5辖区		
			var typeid= $("#selContent").val();
			var grouptype= $("#selTime").val(); //统计类别 1 天 2周 3平均
			var fromdate= $("#dtStart").datetimebox("getValue");
			var todate= $("#dtEnd").datetimebox("getValue");
			var disfromdate= $("#dtOutStart").datetimebox("getValue");
			var distodate=  $("#dtOutEnd").datetimebox("getValue");
	
		 	var url = 'analysis!Analysis.action'; 
		 	var postPbjects = '{ "type":"'+type+'","typeid":"'+typeid+'","grouptype":"'+grouptype+'","fromdate":"'+fromdate+'","todate":"'+todate+'","disfromdate":"'+disfromdate+'","distodate":"'+distodate+'"}';
		 
			var params = { 
					jsonObjects : postPbjects
				};
				
			 $.post(url,params, function (data) {
			 
			 //返回值 范例    {"rows":[{"avgspeed":"1,2,3","period":"2012-09-08,2012-09-09,2012-09-10"}]}
				var datastr=""; //值
				var Xdatastr="";   // x轴 坐标值 
				
				chartdata.length = 0;
			 	$.each(data.rows, function(i) {			  
				 	if(datastr!="")
				 	{	 
				 		datastr=datastr+",";
				 		Xdatastr=Xdatastr+",";
				 	}
				 	 datastr+=data.rows[i].avgspeed;  	
				 	 Xdatastr+=data.rows[i].period;  
				}); 
			 
				Xdata=Xdatastr.split(','); //解析 X轴 坐标		
						 
				var temp=datastr.split(','); 
			 	 $.each(temp, function(i) {
			 	 	chartdata.push(parseInt(temp[i].replace(/[ ]/g,"")));  //获取Y轴的值
			 	 });
			 	 // chartdata = [1, 2, 3, 4, 5, 6, 7]; 
				 //Xdata = ['星期一', '星期二', '星期三', '星期四', '星期五', '星期六', '星期日'];
				addChartDiv();

		 	 });
		}
		
		function reselTime(value){
			$("#selTime").val(value);
			var selmenu = document.getElementById('selMenu');
			if (value=="1"){
				selmenu.innerHTML ='天';
			}
			else if (value=="2"){
				selmenu.innerHTML ='周';
			}
			else if (value=="3"){
				selmenu.innerHTML ='平均';
			}
			//alert($("#selTime").val());
		}
		function addChartDiv() {
            var _selObjectText;
	        if (currselobj=="1"){
				_selObjectText ='路口';
			}
			else if (currselobj=="2"){
				_selObjectText='干线';
			}
			else if (currselobj=="3"){
				_selObjectText ='道路';
			}
			else if (currselobj=="4"){
				_selObjectText='区域';
			}
			else if (currselobj=="5"){
				_selObjectText ='辖区';
			}
			
			//var _selObjectText = $("#selObject").find("option:selected").text();
			var _selObjectdetailText = $("#selContent").find("option:selected").text();
			var _selTime = $("#selTime").val();
			//var _selTimeText = $("#selTime").find("option:selected").text();
			var _selTimeText;
			if(_selTime=="1"){
				_selTimeText='天';
			}
			else if(_selTime=="2"){
				_selTimeText='周';
			}
			else if(_selTime=="3"){
				_selTimeText='平均';
			}
			//alert(_selTimeText+_selTime);
			var datevalue1 = $("#dtStart").datebox("getValue");
			var datevalue2 = $("#dtEnd").datebox("getValue");

			var Outdatevalue1 = $("#dtOutStart").datebox("getValue");
			var Outdatevalue2 = $("#dtOutEnd").datebox("getValue");

			var tdcontent = "分析对象类型：" + _selObjectText + "；明细：" + _selObjectdetailText + "；统计时间对象：" + _selTimeText + "；分析开始时间：" + datevalue1 + "；分析结束时间：" + datevalue2 + "";
 
			$('#container .dialog:last').after("<div id=\"dialog" + j + "\" class=\"dialog\" title=\"第" + j + 
			"次查询\"><table border=\"0\" width=\"100%\" cellpadding=\"0\" cellspacing=\"0\"><tr style=\"height: 350px;\">"+
			"<td><div id=\"chart" + j + "\" style=\"width: 100%; height: 320px; border: solid 1px silver; overflow-y: hidden;\">"+
			"</div></td></tr><tr><td><div style=\"overflow-y: hidden; height: 40px; \">" + tdcontent + "</div></td></tr></table></div>");
			
			 
             
			$("#dialog" + j + "").dialog({
			height: 440 ,
            width: 900,			
            resizable: false            
            });

			
			if (_selTime == "1") //天
			{
				startyear = new Date(datevalue1).getFullYear();
				startmonth = new Date(datevalue1).getMonth();
				startday = new Date(datevalue1).getDate();

				endyear = new Date(datevalue2).getFullYear();
				endmonth = new Date(datevalue2).getMonth();
				endday = new Date(datevalue2).getDate() + 1;
				 

				addDayChart("chart" + j + "", j);
			}
			else if (_selTime == "2")//周
			{ addColumChart("chart" + j + ""); }
			else if (_selTime == "3")//平均
			{ addAvgChart("chart" + j + ""); }

		}
	</script>
	<script type="text/javascript">
		function addDayChart(divID, j) { 
			var masterChart,
        detailChart;

			$(document).ready(function () {

				// create the master chart
				function createMaster() {

					masterChart = new Highcharts.Chart({
						chart: {
							renderTo: 'master-container' + j,
							reflow: false,
							borderWidth: 0,
							zoomType: 'x',
							backgroundColor: null,
							marginLeft: 50,
							marginRight: 20,							
							events: {

								// listen to the selection event on the master chart to update the
								// extremes of the detail chart
								selection: function (event) {
									var extremesObject = event.xAxis[0],
                                min = extremesObject.min,
                                max = extremesObject.max,
                                detailData = [],
                                xAxis = this.xAxis[0];

									// reverse engineer the last part of the data
									jQuery.each(this.series[0].data, function (i, point) {
										if (point.x > min && point.x < max) {
											detailData.push({
												x: point.x,
												y: point.y
											});
										}
									});

									// move the plot bands to reflect the new detail span
									xAxis.removePlotBand('mask-before');
									xAxis.addPlotBand({
										id: 'mask-before',
										from: max,
										to: min,
										color: 'rgba(0, 0, 0, 0.2)'
									});

									xAxis.removePlotBand('mask-after');
									xAxis.addPlotBand({
										id: 'mask-after',
										from: max,
										to: min,
										color: 'rgba(0, 0, 0, 0.2)'
									});


									detailChart.series[0].setData(detailData);

									return false;
								}
							}
						},
						title: {
							text: null
						},
						xAxis: { 
							showLastTickLabel: true,
						    categories: Xdata , 
							title: {
								text: null
							}
						},
						yAxis: {
							gridLineWidth: 0,
							labels: {
								enabled: false
							},
							title: {
								text: null
							},
							min: 0.6,
							showFirstLabel: false
						},
						tooltip: {
							formatter: function () {
								return false;
							}
						},
						legend: {
							enabled: false
						},
						credits: {
							enabled: false
						},
						plotOptions: {
							series: {
								fillColor: {
									linearGradient: [0, 0, 0, 70],
									stops: [
                                [0, '#4572A7'],
                                [1, 'rgba(0,0,0,0)']
                            ]
								},
								lineWidth: 1,
								marker: {
									enabled: false
								},
								shadow: false,
								states: {
									hover: {
										lineWidth: 1
									}
								},
								enableMouseTracking: false
							}
						},

						series: [{
							type: 'area',
							name: '', 
							data: chartdata
						}],

						exporting: {
							enabled: false
						}

					}, function (masterChart) {
						createDetail(masterChart)
					});
				}

				// create the detail chart
				function createDetail(masterChart) {

					// prepare the detail chart
					var detailData = [],
                detailStart = 0;

					jQuery.each(masterChart.series[0].data, function (i, point) {
						if (point.x >= detailStart) {
							detailData.push(point.y);
						}
					});

					// create a detail chart referenced by a global variable
					detailChart = new Highcharts.Chart({
						chart: {
							marginBottom: 120,
							renderTo: 'detail-container' + j,
							reflow: false,
							marginLeft: 50,
							marginRight: 20,
							type: "column",
							zoomType: 'x',
							style: {
								position: 'absolute'
							}
						},
						credits: {
							enabled: false
						},
						title: {
							text: ''
						},
						xAxis: {
							 categories: Xdata  
						},
						yAxis: {
							title: {
								text: null
							},
							maxZoom: 0.1
						},
						tooltip: {
							formatter: function () {
								return this.y;
							}
						},
						legend: {
							enabled: false
						},
						plotOptions: {
							series: {
								marker: {
									enabled: false,
									states: {
										hover: {
											enabled: true,
											radius: 3
										}
									}
								}
							}
						},
						series: [{
							name: '天',							
							data: detailData
						}],

						exporting: {
							enabled: false
						}

					});
				}

				// make the container smaller and add a second container for the master chart
				var $container = $('#' + divID)
            .css('position', 'relative');

				var $detailContainer = $('<div id="detail-container' + j + '">').appendTo($container);

				var $masterContainer = $('<div id="master-container' + j + '">')
            .css({ position: 'absolute', top: 300, height: 80, width: '100%' })
            .appendTo($container);

				// create master and in its callback, create the detail chart
				createMaster();
			});

		}
	</script>
	<script type="text/javascript">
		function addColumChart(divID) {
			var chart;
			chart = new Highcharts.Chart({
				chart: {
					renderTo: divID,
					type: 'column',
					zoomType: 'x',
					width: 800,
					height: 300
				},
				title: {
					text: ''
				},
				xAxis: {
					categories:Xdata
				},
				credits: {
					enabled: false
				},
				exporting: {
					enabled: false
				},
				yAxis: {
					title: {
						text: ''
					},
					plotLines: [{
						value: 0,
						width: 1,
						color: '#808080'
					}]
				},
				legend: {
					enabled: false
					//					layout: 'vertical',
					//					align: 'right',
					//					verticalAlign: 'top',
					//					borderWidth: 0
				},
				series: [{
					name: '周',
					data: chartdata
				}]
			});

		}
	</script>
	<script type="text/javascript">
		function addAvgChart(divID) {
			var chart;
			chart = new Highcharts.Chart({
				chart: {
					renderTo: divID,
					type: 'column',
					width: 800,
					height: 300,
					zoomType: 'x'
				},
				title: {
					text: ''
				},
				xAxis: {
					categories: Xdata
				},
				credits: {
					enabled: false
				},
				exporting: {
					enabled: false
				},
				yAxis: {
					title: {
						text: ''
					},
					plotLines: [{
						value: 0,
						width: 1,
						color: '#808080'
					}]
				},
				legend: { enabled: false
					//align: 'right', 
					//borderWidth: 0
				},
				series: [{
					name: '平均',
					data: chartdata
				}]
			});

		}	 
	  
	</script>
	<style type="text/css">
		#container
		{
			position: relative;
			overflow: auto;
			width: 1000px;
			height: 420px;
			background: #fafafa;
			border: 1px solid #ccc;
		}
		.parentdiv
		{
			width: 300px;
			height: 300px;
			float: left;
			border: 1px solid #D3D3D3;
			background-color: #f2f2f2;
			margin: 4px;
		}
		.topdiv
		{
			width: 300px;
			height: 300px;
			float: left;
			border: 1px solid #D3D3D3;
			background-color: #f2f2f2;
			margin: 4px;
		}
		.childdiv
		{
			width: 290px;
			height: 200px;
			border: 1px solid #D3D3D3;
			background-color: #FFFFFF;
			margin: 4px;
		}
		.dialog
		{
		height:410px;
		}
	</style>
	</head>
	<body>
		<div id="WinDiv" class="giswindow" title="交通流分析" style="width: 1000px; vertical-align: top;">	
			<div class="gisTitle">
				&nbsp; 分析统计--&gt;交通流分析
			</div>
			<img alt="" src="../../../Image/right-close.png"
				style="float: right; cursor: pointer;" onclick="CloseWinAndFooter('analysis');"/>
			<div style="clear: both;"></div>
			<div class="operatetitle" style="width:995px">
				&nbsp;&nbsp;分析条件
			</div>
			<div class="operatebutton" style="width:995px">
				<table border="0" cellpadding="0" cellspacing="0"
					style="margin: 4px;width:990px;">
					<tr>
						<td style="width: 100px;">
							分析对象类型：
						</td>
						<td style="width: 150px;" align="left">
							<div class="annunciatorPhase_show" id="divselect">
								<span>
									<a href="javascript:void(0)" id="selObject" name="selObject" 
										style="width: 128px" class="easyui-menubutton" 
										data-options="menu:'#mm2',iconCls:'icon-select'">&nbsp;&nbsp;<span id="spanSelText">请选择</span></a>
								 </span>
							</div>
							
							<div id="mm2" style="width: 150px;">
							<div onclick="changeSelObjectdiv('1')">
								路口
							</div>
							<div onclick="changeSelObjectdiv('2')">
								干线
							</div>
							<div onclick="changeSelObjectdiv('3')">
								道路
							</div>
							<div onclick="changeSelObjectdiv('4')">
								区域
							</div>
							<div onclick="changeSelObjectdiv('5')">
								辖区
							</div>
							</div>
							
						<!-- 	<select name="selObject" id="selObject" style="width: 128px"
								onchange="changeSelObject();">
								<option value="-1">
									请选择
								</option>
								<option value="1">
									路口
								</option>
								<option value="2">
									干线
								</option>
								<option value="3">
									道路
								</option>
								<option value="4">
									区域
								</option>
								<option value="5">
									辖区
								</option>
							</select> -->
						</td>
						<td style="width: 40px;" id="tddetail">
							明细：
						</td>
						<td style="width: 150px;" align="left">
							<select name="selContent" id="selContent" style="width: 128px">
							</select>
						</td>
						<td style="width: 120px;">
							统计时间对象：
						</td>
						<td style="width: 150px;" align="left">
							<div class="annunciatorPhase_show" id="divselect1">
								<span>
									<a href="javascript:void(0)" id="selMenu" name="selMenu" 
										style="width: 128px" class="easyui-menubutton" 
										data-options="menu:'#mm3',iconCls:'icon-select'">&nbsp;&nbsp;请选择</a>
								 </span>
							</div>
							<div id="mm3" style="width: 150px;">
								<div onclick="reselTime('1')">
									天
								</div>
								<div onclick="reselTime('2')">
									周
								</div>
								<div onclick="reselTime('3')">
									平均
								</div>
							</div>
							<input type="hidden" id="selTime">
						<!-- 	<select name="selTime" id="selTime" style="width: 128px">
								<option value="1">
									天
								</option>
								<option value="2">
									周
								</option>
								<option value="3">
									平均
								</option>
							</select> -->
						</td>
						<td style="width:100px">
							&nbsp;
						</td>
					</tr>
				</table>
				<table border="0" cellpadding="0" cellspacing="0"
					style="margin: 4px;width:990px;">
					<tr>
						<td style="width: 100px;">
							分析时间范围：
						</td>
						<td align="left" style="width:130px">
							<input id="dtStart" type="text" class="easyui-datetimebox" />
						</td>
						<td style="width: 20px;" align="center">
							-
						</td>
						<td align="left" style="width:130px">
							<input id="dtEnd" type="text" class="easyui-datetimebox" />
						</td>
						<td style="width:58px;">&nbsp;</td>
						<td style="width:120px;">
							排除时间分析范围：
						</td>
						<td align="left" style="width:130px">
							<input id="dtOutStart" type="text" class="easyui-datetimebox" />
						</td>
						<td style="width: 20px;" align="center">
							-
						</td>
						<td align="left" style="width:130px">
							<input id="dtOutEnd" type="text" class="easyui-datetimebox" />
						</td>
						<td style="width:20px;">&nbsp;</td>
						<td>
							<a href="javascript:addAnalytic()" class="button"><span
								class="SimulationAnalysis icon"></span>分&nbsp;&nbsp;析</a>
						</td>
					</tr>
				</table>
			</div>
			<div class="operatetitle" style="width:995px;border-left: 1px solid #ccc;border-right: 1px solid #ccc;">
				&nbsp;&nbsp;分析历史
			</div>
			<div id="container">
				<div id="dialog" class="dialog" title="Basic dialog" style="width:990px;height:410px;">				
				</div>
			</div>	
		</div>	
	</body>
</html>