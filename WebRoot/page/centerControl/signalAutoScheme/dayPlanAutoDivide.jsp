<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<%
String path = request.getContextPath();
%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
  <head>
    <title>日计划时段自动划分</title>
    
	<meta http-equiv="pragma" content="no-cache">
	<meta http-equiv="cache-control" content="no-cache">
	<meta http-equiv="expires" content="0">    
	<meta http-equiv="keywords" content="keyword1,keyword2,keyword3">
	<meta http-equiv="description" content="This is my page">
	<link rel="stylesheet" href="../../../jeasyui/thems/gray/easyui.css" type="text/css"></link>
	<link rel="stylesheet" href="../../../jeasyui/thems/icon.css" type="text/css"></link>
	<link rel="stylesheet" href="../../../CSS/jeasyui.css" type="text/css"></link>
	<script type="text/javascript" src="../../../jeasyui/jquery-1.7.2.min.js"></script>
	<script type="text/javascript" src="../../../jeasyui/jquery.easyui.min.js"></script>
	<link rel="stylesheet" href="../../../CSS/Common.css" type="text/css"></link>
	<SCRIPT src="../../../js/My97DatePicker/WdatePicker.js"  type="text/javascript"></SCRIPT>
	<script src="../../../js/highcharts.js"></script> 
	<script src="../../../js/myplancharts.js"></script>   
	<script src="../../../js/checkRegex.js" type="text/javascript"></script>  
	<link rel="stylesheet" type="text/css"
		href="../../../CSS/stylesheets/css3buttons.css">

​
  </head>
  
  <body>
     <div class="easyui-window" title="日计划时段自动划分" data-options="modal: true,shadow: false,closable: true,
	draggable: false,minimizable:false,maximizable:false,resizable:false,collapsible:false"  
	style="width: 1016px; height: 517px">
      <div id="all" >  
   <div id="tbSignal" class="easyui-tabs"  style="width:998; height: 480px;"> 
		<div title="信号机1"  style="padding: 20px">
		<table>
		<tr>
		<td>开始时间:</td>
		<td><input id="strattime" name="strattime" type="text" readonly="readonly"/>
		<img onclick="WdatePicker({el:'strattime'})" src="../../../js/My97DatePicker/skin/datePicker.gif" width="16" height="22" align="absmiddle">
		</td>
		<td>结束时间:</td>
		<td><input id="endtime" name="endtime" type="text" readonly="readonly"/>
		<img onclick="WdatePicker({el:'endtime'})" src="../../../js/My97DatePicker/skin/datePicker.gif" width="16" height="22" align="absmiddle">
		</td>
		</tr>
		<tr><td>关键方向：</td>
		<td><input type="radio" id="ew" checked="checked"/>东西向
		<input type="radio" id="sn"/>南北向</td></tr>
		<tr><td>时段数：</td>
		<td><input type="text" name="periodCount" onblur="checkNumber(this.value,this.id)" id="periodCount"/>
		<a href="javascript:devide()" class="button"><span class="tag icon"></span>划分</a>
		</td></tr>
		</table>
		<div id="pic" style="display:none;min-width: 800px; height: 400px; margin: 0 auto">		
		<div id="container" ></div>
		</div>
		<div id="sotab" style="display:none">
		日计划
				<table class="edittable" width="400">
				<tr><th>时段</th><th>开始时间</th></tr>								
				<tr><td>1</td><td>00:00-04:00</td></tr>
				<tr><td>2</td><td>04:00-06:00</td></tr>
				<tr><td>3</td><td>08:00-10:00</td></tr>
				<tr><td>4</td><td>12:00-14:00</td></tr>
				<tr><td>5</td><td>14:00-16:00</td></tr>
				<tr><td>6</td><td>16:00-18:00</td></tr>
				<tr><td>7</td><td>18:00-20:00</td></tr>
				<tr><td>8</td><td>14:00-16:00</td></tr>
				<tr><td>9</td><td>16:00-18:00</td></tr>
				<tr><td>10</td><td>18:00-20:00</td></tr>
				<tr><td>11</td><td>18:00-20:00</td></tr>
				</table>
				</div>
		</div>
   </div>
   </div>
   </div>
  </body>
  <script type="text/javascript">
function devide()
{
    if(document.getElementById("strattime").value=="" || document.getElementById("endtime").value=="")
    {
        alert("请选择日期");
        return;
    }
    else if(document.getElementById("periodCount").value=="")
    {
        alert("请填写时段数");
        return;
    }
    else
    {
	   document.getElementById("pic").style.display="";
	   document.getElementById("sotab").style.display="";
   	}
}
</script>​
</html>
