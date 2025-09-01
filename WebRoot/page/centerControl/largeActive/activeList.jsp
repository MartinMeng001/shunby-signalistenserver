<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<%
String path = request.getContextPath();
%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
  <head>
    
    <title>大型活动</title>
    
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
	<SCRIPT src="../../../js/addtablerow.js"  type="text/javascript"></SCRIPT>
	<SCRIPT src="../../../js/My97DatePicker/WdatePicker.js"  type="text/javascript"></SCRIPT>		

	</head>

	<body class="whiteback">
		<div class="contentarea">
			<div class="toptitlearea">
				&nbsp;&nbsp;控制-->大型活动
			</div>
			<table cellpadding="0" cellspacing="0" border="0" class="listtable">
				<tr>
					<td class="workspace">
						地图
					</td>
					<td class="operatelistarea">
						<div class="operatetitle">
							&nbsp;&nbsp;大型活动操作
						</div>
						<div class="operatebutton">
							<br />
							<a href="javascript:enter()" class="button"><span class="plus icon"></span>增&nbsp;&nbsp;加</a>
							<br />
							<br />
							<a class="button"><span class="pen icon"></span>修&nbsp;&nbsp;改</a>
							<br />
							<br />
							<a class="button"><span class="cross icon"></span>删&nbsp;&nbsp;除</a>
							<br />
							<br />
							<a href="javascript:specialEnter()" class="button"><span class="home icon"></span>特殊时段方案</a>	
							<br />
							<br />
							<a href="javascript:enter()" class="button"><span class="plus icon"></span>重&nbsp;&nbsp;选</a>
							<br />
							<br />						
							
						</div>
						<div class="operatetitle">
							&nbsp;&nbsp;大型活动列表
						</div>
						<div class="operatelist">
							<br />
							<br />
							<table cellpadding="0" cellspacing="0" border="0"
								class="operatelisttable">
								<tr>
									<th>
										编号
									</th>
									<th>
										名称
									</th>
									<th>
										相关路口
									</th>
								</tr>
								<tr>
									<td>
										1
									</td>
									<td>
										XX交易会
									</td>
									<td>
										
									</td>
								</tr>
								<tr>
									<td>
										1
									</td>
									<td>
										XX交易会
									</td>
									<td>
										
									</td>
								</tr>
							<tr>
									<td>
										1
									</td>
									<td>
										XX交易会
									</td>
									<td>
										
									</td>
								</tr>
								<tr>
									<td>
										1
									</td>
									<td>
										XX交易会
									</td>
									<td>
										
									</td>
								</tr>
								<tr>
									<td>
										1
									</td>
									<td>
										XX交易会
									</td>
									<td>
										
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
	<script type="text/javascript">
	function enter()
	{
	     openWin('#winEdit','大型活动控制',800,400,'activeEdit.jsp');
	}
	function specialEnter()
	{
	     openWin('#winEdit','大型活动特殊时段控制',800,400,'activeSpeicalEdit.jsp');
	}
	</script>
</html>
