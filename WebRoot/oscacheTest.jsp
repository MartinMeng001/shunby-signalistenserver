<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>

<html>
	<head>
		<title>oscache实例</title>
	</head>
	<script type="text/javascript">
	function btnRefresh() {
		alert("123");
		var mytr = document.getElementById("tbRefresh").insertRow(); //为job表添加一行
		//为该行创建id属性并规定值
		var mytd_1 = mytr.insertCell();

		mytd_1.innerHTML = "<oscache:flush key='testcache12' scope='application' />";
		//__tag_15$4_
		//WebOSCacheUtil.flushKey(suserid, domainname, 4);
		//alert("aaaa");
		//document.getElementById("testcache1").refresh=true;
	}
</script>
	<body>
		<br>
		没有缓存的日期:<%=new Date()%>
		<br>
		<br>


		<br>
		<br>


	</body>


</html>
