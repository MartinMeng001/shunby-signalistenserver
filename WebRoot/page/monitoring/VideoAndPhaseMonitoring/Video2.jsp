<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>

<%@ taglib prefix="s" uri="/struts-tags"%>
<%
	String path = request.getContextPath();
	String basePath = request.getScheme() + "://"
			+ request.getServerName() + ":" + request.getServerPort()
			+ path + "/";
%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
	<head>
		<title>视频监控</title>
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
		<script type="text/javascript"
			src="../../../jeasyui/jquery-1.7.2.min.js"></script>
		<script type="text/javascript"
			src="../../../jeasyui/jquery.easyui.min.js"></script>
		<script type="text/javascript"
			src="../../../js/highcharts/highcharts.js"></script>
		<script type="text/javascript"
			src="../../../js/highcharts/exporting.js"></script>
		<style type="text/css">
body {
	background-color: gray;
} 
</style>
	<script type="text/javascript">
	  	var interval_basic;
		function start()
		{  
			clearInterval();
			
			//初始化信号机信息
			
			//实时读取数据					
		 //	interval_basic= setInterval(refresh, 10);
		   //	refresh();		  		 
		}    
		function start2()
		{  
	//	clearInterval();
			
			//初始化信号机信息
			
			//实时读取数据					
			//setInterval(refresh2, 1);
		   	 refresh2();		  		 
		} 
		function stop( )
  		{
			clearInterval(interval_basic);
		} 
		function refresh()
		{      
		 	document.getElementById("Video1").src = "VideoImage.jsp?sid=1"; 
		} 
		function refresh2()
		{     
			 var ip="192.168.0.12";
		 	var url1='<s:url action="video!getBigImgFromByte" escapeAmp="false"><s:param name="sip" value="%{${paramValues.sampleValue[0]}}"></s:param><s:param name="sport" value="2222"></s:param></s:url>';			 
		 	//document.getElementById("Video2").src = url1;
		 	alert(url1);
		} 
		function LodSignalInfo() {
			var url = 'video!LoadJsonList.action?SIGID=2';
			alert(url);
			$.post(url, function(data) {
				alert(data);
			});
		}
	</script>
	</head>

	<body>
	 ${paramValues.sampleValue[0]} ,
	 ${paramValues.sampleValue[1]} ,
	 ${paramValues.sampleValue[2]} ,
	 ${paramValues.sampleValue[3]} 
		<div class="contentarea" style="text-align:center; background-color: Black;">
		
			 <input type="text" name="sampleValue" value="192.168.0.168" /> 
				<img id="Video1"   src=""  />
				<img id="Video2" src=""  />

				<input id="btnStart" type="button" value="开始" style="float: left"
					onclick="start();" />
			
				<input id="btnStart2" type="button" value="开始2" style="float: left"
					onclick="start2();" />
				<input id="btnEnd1" type="button" value="停止" style="float: left"
					onclick="stop();" />


		</div>
	</body>
</html>
