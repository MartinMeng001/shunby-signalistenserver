<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<%@ taglib prefix="s" uri="/struts-tags" %>
<%
String path = request.getContextPath();
%>
<%@page import="com.smp.common.constant.*"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
  <head>
     <title>用户注册</title>    
	<meta http-equiv="pragma" content="no-cache">
	<meta http-equiv="cache-control" content="no-cache">
	<meta http-equiv="expires" content="0"> 
	<script type="text/javascript" src="../../jeasyui/jquery-1.7.2.min.js"></script>
	<script type="text/javascript" src="../../jeasyui/jquery.easyui.min.js"></script>
   <link rel="stylesheet" type="text/css" href="../../jeasyui/thems/gray/easyui.css">
   <link rel="stylesheet" type="text/css" href="../../jeasyui/thems/icon.css">
  </head>
  <script type="text/javascript">
  function SubmitFrom(){
        document.myfrom.submit()
  }
function ResetFrom(){
        document.myfrom.reset()
}
  function SubmitFrom2(){
        document.myfrom2.submit()
  }
function ResetFrom2(){
        document.myfrom2.reset()
}
</script>
  
  <% HashMap map = new LinkedHashMap();
  map.put(1,"1个月");
  map.put(3,"3个月");
  map.put(6,"6个月");
  map.put('A',"一年");
  map.put('B',"两年");
  map.put('C',"三年");
  map.put(0,"不限");
  request.setAttribute("map",map);
  request.setAttribute("productName","7");  
  %>
  <body>
 <font color="red" size="2"><s:fielderror /></font> 
    <div id="tt" class="easyui-tabs" data-options="tools:'#tab-tools'" style="width:600px;height:280px;">
    
		<div title="输入私有注册码"  style="padding:20px;">
		 <form action="AddRegister" method="post" name="myfrom">	
	     <input type="hidden" name="operationId" id="operationId" value="<%=Operation.ADD%>"/>
	     <input type="hidden" name="eventType" id="eventType" value="<%=EventType.REGISTER_LOG%>"/>	 
		<s:select name="productName" list="#request.map"  label="产品名称" listKey="key" listValue="value" value="#request.productName"  headerKey="T" headerValue="--请选择--"></s:select><br/>
		   <br/><s:textfield  label="公司名称" name="companyName" size="70"/><br/>
		  <br/> 复制注册码到下面的空格内，点击确定按钮<br/>
		    <br/><s:textfield name="licenceKey" size="70" /><br/>
		    <br/><br/>
		    <a href="javascript:SubmitFrom()" class="easyui-linkbutton" data-options="iconCls:'icon-ok'">确定</a>
		       <a href="javascript:ResetFrom()" class="easyui-linkbutton" data-options="iconCls:'icon-cancel'">取消</a>
			<a href="#" class="easyui-linkbutton" data-options="iconCls:'icon-help'">帮助</a>
		  
		  </form>   
		</div>		
	
		<div title="试用申请码"  style="padding:20px;" id="test">	
			<form action="AddRegister?type=test" method="post" name="myfrom2">		
	     <input type="hidden" name="operationId" id="operationId" value="<%=Operation.ADD%>"/>
	        <input type="hidden" name="eventType" id="eventType" value="<%=EventType.REGISTER_LOG%>"/> 
		    <s:textfield label="公司名称" name="companyNameTest" size="70"/><br/>
		   <br/><s:textfield  label="试用申请码" name="licenceKeyTest" size="70"/><br/>
		    <br/><br/><a href="javascript:SubmitFrom2()" class="easyui-linkbutton" data-options="iconCls:'icon-ok'">确定</a>
		    <a href="javascript:ResetFrom2()" class="easyui-linkbutton" data-options="iconCls:'icon-cancel'">取消</a>
			<a href="#" class="easyui-linkbutton" data-options="iconCls:'icon-help'">帮助</a>
		 
		</form>
		</div>
	</div>
  </body>
  
</html>
