<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<%
String path = request.getContextPath();
String basePath = request.getScheme()+"://"+request.getServerName()+":"+request.getServerPort()+path+"/";
%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
  <head>
    <base href="<%=basePath%>">
    <script>
    function redirectURL()
    {
	    window.location="page/monitoring/VideoAndPhaseMonitoring/Video.jsp?ips=192.168.0.148,192.168.0.178,192.168.0.168,192.168.0.198&sports=9004,9005,9003,9006";
    }
    
    </script>
  </head>
  
  <body>
   <form >  
	  1.信号机ip地址，参数名称：ips。多个用 ,分割 。
	 <br/>
	  2.端口号，参数名称：sports。多个用 ,分割 。
	 <br/>  
   	例如Video.jsp?ips=192.168.0.168,192.168.0.178,192.168.0.188,192.168.0.198&sport=9003,9003,9003,9003
    <input type="button" value="查看视频" onclick="redirectURL();"  /> 
   </form> 

  </body>
</html>
