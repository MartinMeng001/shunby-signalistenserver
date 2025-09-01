<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<%
String path = request.getContextPath();
String basePath = request.getScheme()+"://"+request.getServerName()+":"+request.getServerPort()+path+"/";
%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
  <head>
    
    <title>关于SMP</title>
    
	<meta http-equiv="pragma" content="no-cache">
	<meta http-equiv="cache-control" content="no-cache">
	<meta http-equiv="expires" content="0">    
	<meta http-equiv="keywords" content="keyword1,keyword2,keyword3">
	<meta http-equiv="description" content="This is my page">
	
	<link rel="stylesheet" href="../../jeasyui/thems/gray/easyui.css"
		type="text/css"></link>
	<link rel="stylesheet" href="../../jeasyui/thems/icon.css"
		type="text/css"></link>
	<link rel="stylesheet" href="../../CSS/jeasyui.css" type="text/css"></link>
	<link rel="stylesheet" href="../../CSS/Common.css" type="text/css"></link>
	<link rel="stylesheet" href="../../CSS/css3buttons.css"
		type="text/css"></link>
	<link rel="stylesheet" href="../../CSS/stylesheets/css3buttonslist.css"
		type="text/css"></link>
	<link rel="stylesheet" href="../../CSS/PublicUI.css"
		type="text/css"></link>
	<link rel="stylesheet" href="../../CSS/ListPageStyle.css"
		type="text/css"></link>
	<script type="text/javascript"
		src="../../jeasyui/jquery-1.7.2.min.js"></script>
	<script type="text/javascript"
		src="../../jeasyui/jquery.easyui.min.js"></script>
 	<script type="text/javascript"
			src="../../jeasyui/datagrid-scrollview.js"></script>
		<SCRIPT src="../../js/common.js" type="text/javascript"></SCRIPT>

  </head>
  
<body   style="margin: 0; padding: 0;">
		<div id="WinDiv" class="giswindow" title="关于SMP"
			style="width: 535px; height:310px;vertical-align:middle;margin-left:250px;margin-top:150px"">
			<div class="gisTitle"> 
				关于SMP 
			</div>
			<img alt="" src="../../Image/right-close.png"
				style="float: right; cursor: pointer;" onclick="CloseWinAndFooter('about');"/>
			<div style="clear: both;"></div>
			<div  style="width: 535px; height:260px;background: url(../../Image/about_smp.jpg) no-repeat;">
			<div style="width: 535px; height:260px;">
			<br/><br/><br/><br/><br/><br/><br/><br/>
			<span></span><span style="float:right;color:maroon;font-size: 20px;font-weight:bold">&nbsp;&nbsp;协同控制式信号机&nbsp;&nbsp;&nbsp;&nbsp;
			<br>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;管&nbsp;控&nbsp;平&nbsp;台&nbsp;</span><br/>
			</div>				
			</div>
			<div style="float:right;text-align:right;height:60px;line-height:30px;">
			版权所有(C) 山东双百电子有限公司
			</div>
			</div>
   
  </body>
</html>
