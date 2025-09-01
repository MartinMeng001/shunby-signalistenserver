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
		.tdback {
				background-color: Black;
				vertical-align: top; 
				width:300px;
			}
		.span {
				 color: white;
			}
		.img{
			width:300px;
			height:300px;	
			display:none;
		}
		</style>
	<script type="text/javascript">
	  	var interval_basic;
	  	$(function(){ 
	  	   	start(); 
	  	})
		function start()
		{  
			//清空 
			clearInterval(interval_basic);
			 
			//实时读取数据					
		  	interval_basic= setInterval(refresh, 10); 
		}      
		function stop( )
  		{
			clearInterval(interval_basic);
		} 
		function refresh()
		{      
			 var ips=getQueryString("ips");
			 var sports=getQueryString("sports");
			 
			
			 var ipArray=ips.split(',');
			 var sportArray=sports.split(',');
			  for(var i=0;i<ipArray.length;i++)
			   {
			  
			   	var spanname= "span"+(i+1);
			  	$("#"+spanname).html("Connecting ... ");
			 	var videoName="Video"+(i+1);
			 	var sip=ipArray[i];
			 	var sport=sportArray[i];
			 	document.getElementById(videoName).style.display="block";
		 	  	document.getElementById(videoName).src = "VideoImage.jsp?sip="+sip+"&&sport="+sport; 		 		
			  	$("#"+spanname).html(sip+":"+sport);
			 } 
		}  
		function getQueryString(name) {
           var reg = new RegExp("(^|&)" + name + "=([^&]*)(&|$)", "i");
            var r = window.location.search.substr(1).match(reg);
            if (r != null)
               return unescape(r[2]);
            return null; 
        }	
        
        window.onbeforeunload = function(){
			clearInterval(); 
     }
	</script>
	</head>

	<body> 
		<div id="container" style="text-align: center;">
			<table style="margin: 4px;">
				<tr style="height: 300px">
					<td class="tdback">
						<table border="0" cellpadding="0" cellspacing="0" style="margin: 4px; width: 100%">
							<tr style="height:30px;">
								<td style="text-align: left; vertical-align: middle; ">
									<div id="span1" class="span"></div> 
								</td>
							</tr> 
							<tr>
								<td style="text-align: left; vertical-align: middle;">
									<img id="Video1" class="img" src="" /> 
								</td>
							</tr> 
						</table>
					</td>
					<td class="tdback">
						<table border="0" cellpadding="0" cellspacing="0" style="margin: 4px; width: 100%">
							<tr style="height:30px;">
								<td style="text-align: left; vertical-align: middle;">
									<div id="span2" class="span"></div> 
								</td>
							</tr> 
							<tr>
								<td style="text-align: left; vertical-align: middle;">
									<img id="Video2" class="img"  src="" />
	
								</td>
							</tr> 
						</table>
					</td>
				</tr>
				<tr style="height: 300px">
					<td class="tdback">
						<table border="0" cellpadding="0" cellspacing="0" style="margin: 4px; width: 100%">
							<tr style="height:30px;">
								<td style="text-align: left; vertical-align: middle;">
									<div id="span3" class="span"></div> 
								</td>
							</tr> 
							<tr>
								<td style="text-align: left; vertical-align: middle;">
									<img id="Video3" class="img" src="" />
								</td>
							</tr> 
						</table>
					</td>
					<td class="tdback">
						<table border="0" cellpadding="0" cellspacing="0"	style="margin: 4px; width: 100%">
							<tr style="height:30px;">
								<td style="text-align: left; vertical-align: middle;">
									<div id="span4" class="span"></div> 
								</td>
							</tr> 
							<tr>
								<td style="text-align: left; vertical-align: middle;">
									<img id="Video4" class="img"  src="" />
								</td>
							</tr> 
						</table>
					</td>
				</tr>
			</table> 
		</div>  
	</body>
</html>
