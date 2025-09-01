<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<%
String path = request.getContextPath();
String basePath = request.getScheme()+"://"+request.getServerName()+":"+request.getServerPort()+path+"/";
%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
  <head>
    <base href="<%=basePath%>">
    
    <title>My JSP 'Time.jsp' starting page</title>
    
	<meta http-equiv="pragma" content="no-cache">
	<meta http-equiv="cache-control" content="no-cache">
	<meta http-equiv="expires" content="0">    
	<meta http-equiv="keywords" content="keyword1,keyword2,keyword3">
	<meta http-equiv="description" content="This is my page">
	<!--
	<link rel="stylesheet" type="text/css" href="styles.css">
	-->

  </head>
  
  <body>
		<p>
			<div></div>
			<a href="javascript:LoadTime()" class="button" style="width: 70px"><span
							class="StartListen icon"></span>显示时间</a><br/>
			<span>本机系统时间：</span><span id="showtime">&nbsp;</span><br/>
			<span>本机时间加十秒：</span><span id="timeadd">&nbsp;</span>
		</p>
		
	</body>
	<script language="javascript" type="text/javascript">
	/*$(function() {
		alert('aaaaaaaa');
		LoadTime();
	});*/
	
	function LoadTime(){
		var showtime =  new Date(); //本机时间,格式为 date
		var addtime = 10; 
		var time = 'Thu Dec 13 2012 17:58:40 GMT+0800 (China Standard Time)'; // 时间字符串
		//var addres = TimeAdd(showtime,addtime);
		var addres = TimeAdd(time,addtime);
		var showID=document.getElementById('showtime');
		var showaddID=document.getElementById('timeadd');
		showID.innerHTML = showtime;
		showaddID.innerHTML = addres;
		
		
	}
	
	function TimeAdd(showtime,addtime){  		// 时间相加的方法，入参格式为系统时间格式或字符串格式和整型秒数
		var stime = Date.parse(showtime);    	
		var atime = parseInt(addtime)*1000 ;
		var result ; 
		alert(stime);
		var addres = stime + atime ;
		result = new Date(addres);
		
		var year = result.getFullYear();
		var month = result.getMonth(); 
		var day = result.getDate();
		
		var hour = result.getHours();
		var minute = result.getMinutes();
		var second = result.getSeconds();
		
		//var revalue = 
		return result;
	}
	</script>
</html>
