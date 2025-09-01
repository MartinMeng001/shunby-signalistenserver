<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>


<%
	String path = request.getContextPath();
	String basePath = request.getScheme() + "://"
			+ request.getServerName() + ":" + request.getServerPort()
			+ path + "/";
%>

<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
	<head>
		<title>路口登记</title>
		<link rel="stylesheet" href="jeasyui/thems/default/easyui.css"
			type="text/css"></link>
		<link rel="stylesheet" href="jeasyui/thems/icon.css" type="text/css"></link>
		<link rel="stylesheet" href="CSS/jeasyui.css" type="text/css"></link>
		<script type="text/javascript" src="jeasyui/jquery-1.7.2.min.js"></script>
		<script type="text/javascript" src="jeasyui/jquery.easyui.min.js"></script>
		<script src="js/jquerydatagridheader.js.js" type="text/javascript"></script>

	</head>

<body>
    <hr/>
		<table id="dg">
      
    </table>
    <div>
    	<span>Req Command</span><br />
    	<span><a href="javascript:testA()" class="button" style="width: 70px">testA</a></span>
    </div>
    <div>
    	<span id="id_result"></span>
    </div>
  </body>
</html>
<script>
function testA(){
	$('#id_result').html('clicked testA');
}


</script>
