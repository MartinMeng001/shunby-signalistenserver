<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<%
	String path = request.getContextPath();
	session.setAttribute("moduleName", "module.home");
%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
		<title>信号机</title>
		<style>
* {
	margin: 0px auto;
	padding: 0px;
}

body,html {
	font-family: "宋体", Arial, Helvetica, sans-serif;
	margin: 0px;
	padding: 0px;
	width: 100%;
}
</style>
		<link href="../../CSS/MasterCss.css" rel="stylesheet" type="text/css" />
		<link href="../../CSS/nav.css" rel="stylesheet" type="text/css" />

		<link href="../../jeasyui/thems/default/easyui.css" rel="stylesheet"
			type="text/css">
		<link href="../../jeasyui/thems/icon.css" rel="stylesheet"
			type="text/css">
		
		<script type="text/javascript" src="../../jeasyui/jquery-1.7.2.min.js"></script>
		<script type="text/javascript"
			src="../../jeasyui/jquery.easyui.min.js"></script>

		<script type="text/javascript" src="../../js/common.js"></script>
		<script type="text/javascript">
		

$(function(){
if("<%=session.getAttribute("username")%>"=='null'){
    	login();
    }
});

    
	var footerCount = 0;
	window.onload = function() {
		if (document.getElementById("hidisFullScreen").value == "true") {
			document.getElementById("iframeDiv").style.position = "absolute";
			document.getElementById("iframeDiv").style.left = "0px";
			document.getElementById("iframeDiv").style.top = "117px";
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

	window.onresize = function() {

		if (document.getElementById("hidisFullScreen").value == "true") {
			document.getElementById("iframeDiv").style.position = "absolute";
			document.getElementById("iframeDiv").style.left = "0px";
			document.getElementById("iframeDiv").style.top = "117px";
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
</script>
	</head>

	<body id="bodyall" style="margin: 0; padding: 0;">
		<input type="hidden" id="txtCount" value="0"/>
		<table id="container" cellpadding="0" cellspacing="0" border="0"
			style="width: 100%; height: 100%; margin: 0px;">
			<tr>
				<td valign="top" style="height: 117px;">
					<%@ include file="../../CommanPage/commonHeader.jsp"%>
				</td>
			</tr>
			<tr>
				<td valign="top">

					<table width="100%" border="0" cellspacing="0" cellpadding="0">
						<tr>
							<td class="middle_left" id="middleleft">
								&nbsp;
							</td>
							<td class="middle" id="middle">
							</td>
							<td class="middle_right" id="middleright">
								&nbsp;
							</td>
						</tr>
					</table>

				</td>
			</tr>
			<tr>
				<td valign="bottom" style="height: 48px;"><%@ include
						file="../../CommanPage/CommonFooter.jsp"%>
				</td>
			</tr>
		</table>
		<div id="iframeDiv" style="position: absolute; left: 0px; top: 118px;">
			<iframe id="iframeF" src="" width="100%" frameborder="0" ></iframe>
		</div>
		
	</body>
</html>
