<%@ page language="java" import="java.util.*" pageEncoding="ISO-8859-1"%>
<%
String path = request.getContextPath();
String basePath = request.getScheme()+"://"+request.getServerName()+":"+request.getServerPort()+path+"/";
%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
  <head>
    <base href="<%=basePath%>">
    
    <title>My JSP 'TimerTest.jsp' starting page</title>
    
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
			<input type="button" value="increase" />
			<input type="button" value="stop" />
			<input type="button" value="decrease" />
		</p>
		<p>
			<div></div>
			<input type="button" value="increase" />
			<input type="button" value="stop" />
			<input type="button" value="decrease" />
		</p>
		<p>
			<div></div>
			<input type="button" value="increase" />
			<input type="button" value="stop" />
			<input type="button" value="decrease" />
		</p>
		<p>
			<div></div>
			<input type="button" value="increase" />
			<input type="button" value="stop" />
			<input type="button" value="decrease" />
		</p>
	</body>
	<script language="javascript" type="text/javascript">
	var div = document.getElementsByTagName("div");
	var elem = new Array();
	var status = new Array();
	var interval = 100;
	//initial
	var input = document.getElementsByTagName("input");
	for ( var i = 0; i < input.length; i += 3) {
		input[i].index = input[i + 1].index = input[i + 2].index = Math
				.floor(i / 3);
		input[i].onclick = function() {
			c.up(this.index)
		}
		input[i + 1].onclick = function() {
			c.pause(this.index)
		}
		input[i + 2].onclick = function() {
			c.down(this.index)
		}
	}
	//run_animation
	var d = function() {
		var timer = 0, div;
		var m = 0;
		this.go_up = function(con, target) {
			timer = setInterval(con.up, interval);
			div = target;
		}
		this.go_down = function(con) {
			timer = setInterval(con.down, interval)
		}
		this.up = function() {
			if (m >= 100) {
				div.innerHTML = m + ",timer=" + timer;
				clearInterval(timer)
			} else {
				m++;
				div.innerHTML = m;
			}
		}
		this.down = function() {
			if (m <= 0) {
				div.innerHTML = m + ", timer=" + timer;
				clearInterval(timer)
			} else {
				m--;
				div.innerHTML = m;
			}
		}
		this.pause = function() {
			clearInterval(timer);
		}
	}
	//start
	var c = {
		up : function(tar) {
			if (status[tar] == tar) {
				elem[tar].pause();
				elem[tar].go_up(elem[tar], div[tar]);
			} else {
				var n = tar;
				tar = new d();
				elem[n] = tar;
				status[n] = n;
				tar.go_up(tar, div[n]);
			}
		},
		pause : function(tar) {
			elem[tar].pause();
		},
		down : function(tar) {
			if (elem[tar] != undefined) {
				elem[tar].pause();
				elem[tar].go_down(elem[tar])
			}
		}
	}
</script>
</html>
