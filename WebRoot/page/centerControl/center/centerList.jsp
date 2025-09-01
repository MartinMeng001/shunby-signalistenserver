<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<%
String path = request.getContextPath();
%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
  <head>
    
    <title>中心控制</title>
    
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
	<link rel="stylesheet" type="text/css" href="../../../CSS/PublicUI.css">
	<link rel="stylesheet" type="text/css"
		href="../../../CSS/stylesheets/css3buttons.css">
	<link rel="stylesheet" href="../../../CSS/Common.css" type="text/css"></link>
	<SCRIPT src="../../../js/common.js"  type="text/javascript"></SCRIPT>
	<SCRIPT src="../../../js/My97DatePicker/WdatePicker.js"  type="text/javascript"></SCRIPT>		

	</head>

	<body class="whiteback">
		<div class="contentarea">
			<div class="toptitlearea">
				&nbsp;&nbsp;控制-->中心控制
			</div>
			<table cellpadding="0" cellspacing="0" border="0" class="listtable">
				<tr>
					<td class="workspace">
						地图
					</td>
					<td class="operatelistarea">
						<div class="operatetitle">
							&nbsp;&nbsp;中心控制操作
						</div>
						<div class="operatebutton">
							<br />
							<a class="button"><span class="tag icon"></span>信号机控制台 </a>
							<br /><br />
							<a class="button"><span class="pin icon"></span>灯色查询</a>							
							<br /><br />
							<a class="button"><span class="calendar icon"></span>相序表输出</a>
							<br /><br />
							<a class="button"><span class="clock icon"></span>GPS对时</a>							
							<br /><br />			
							
						</div>						
					<div class="operatelist">
							<table cellpadding="0" cellspacing="0" border="0"
								class="operatelisttable">
								
								<tr>
									<td>
										保福寺
									</td>
								</tr>
								<tr>
									<td>
										五道口
									</td>
								</tr>								
							</table>
						</div>
					</td>
				</tr>
			</table>
		</div>
		<div id="winEdit"></div>
	</body>	
</html>
