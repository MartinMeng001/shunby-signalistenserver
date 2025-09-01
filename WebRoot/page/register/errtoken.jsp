<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<%
String path = request.getContextPath();
String basePath = request.getScheme()+"://"+request.getServerName()+":"+request.getServerPort()+path+"/";
%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
  <head>
    <base href="<%=basePath%>">
	<meta http-equiv="pragma" content="no-cache">
	<meta http-equiv="cache-control" content="no-cache">
	<meta http-equiv="expires" content="0">
	<script type="text/javascript" src="jeasyui/jquery-1.7.2.min.js"></script>
	<script type="text/javascript" src="jeasyui/jquery.easyui.min.js"></script>
   <link rel="stylesheet" type="text/css" href="jeasyui/thems/gray/easyui.css">
   <link rel="stylesheet" type="text/css" href="jeasyui/thems/icon.css">  
  </head>
  <body>
    <div>对不起，不能重复，您已经注册过了 !</div><br><br/>
    <a href="<%=basePath%>page/register/keylist.jsp" class="easyui-linkbutton" data-options="iconCls:'icon-back'">返回注册列表</a>
  </body>
</html>
