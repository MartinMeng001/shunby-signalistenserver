<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<%
String path = request.getContextPath();
%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
	<head>
		<title>方案推荐-第三步</title>

		<meta http-equiv="pragma" content="no-cache">
		<meta http-equiv="cache-control" content="no-cache">
		<meta http-equiv="expires" content="0">
		<meta http-equiv="keywords" content="keyword1,keyword2,keyword3">
		<meta http-equiv="description" content="This is my page">
		<link rel="stylesheet" href="../../../jeasyui/thems/gray/easyui.css"
			type="text/css"></link>
		<link rel="stylesheet" href="../../../jeasyui/thems/icon.css"
			type="text/css"></link>
		<link rel="stylesheet" href="../../../CSS/jeasyui.css" type="text/css"></link>
		<script type="text/javascript"
			src="../../../jeasyui/jquery-1.7.2.min.js"></script>
		<script type="text/javascript"
			src="../../../jeasyui/jquery.easyui.min.js"></script>
		<link rel="stylesheet" href="../../../CSS/Common.css" type="text/css"></link>
		<SCRIPT src="../../../js/My97DatePicker/WdatePicker.js"
			type="text/javascript"></SCRIPT>
		<script src="../../../js/highcharts.js"></script>
		<link rel="stylesheet" type="text/css"
			href="../../../CSS/stylesheets/css3buttons.css">
		<script src="../../../js/myplancharts.js"></script>

	</head>

	<body>
		<div class="easyui-window" title="方案推荐"
			data-options="modal: true,shadow: false,closable: true,
	draggable: false,minimizable:false,maximizable:false,resizable:false,collapsible:false"
			style="width: 1016px; height: 517px">
			<div id="all">
				<div id="tbSignal" class="easyui-tabs"
					style="width: 998px; height: 480px;">
					<div title="交通流推荐" style="padding: 20px">
						<table>
							<tr>
								<td>
									选择交通流历史
								</td>
							</tr>
							<tr>
								<td>
									日期:
								</td>
								<td>
									<input id="strattime" name="strattime" type="text"
										style="width: 160px" />
									<img onclick="WdatePicker({el:'strattime'})"
										src="../../../js/My97DatePicker/skin/datePicker.gif"
										width="16" height="22" align="absmiddle">
									--
									<input id="endtime" name="endtime" type="text"
										style="width: 160px" />
									<img onclick="WdatePicker({el:'endtime'})"
										src="../../../js/My97DatePicker/skin/datePicker.gif"
										width="16" height="22" align="absmiddle">
								</td>
								<td>
									路口：
								</td>
								<td>
									<select id="road" class="easyui-combobox" name="road"
										style="width: 200px;"
										data-options="required:true,multiple:true">
										<option value="1">
											西直门路
										</option>
										<option value="2">
											知春路口
										</option>
										<option value="3">
											黄庄路口
										</option>
										<option value="4">
											中关村南路
										</option>
									</select>
								</td>
							</tr>
							<tr>
								<td colspan="2">
									<div>
										原调度得分
										<div id="container" style="min-width: 600px; height: 300px;"></div>
									</div>
									<div>
										推荐得分对比
										<div id="containerCompare"
											style="min-width: 600px; height: 300px;"></div>
									</div>
								</td>
							</tr>
						</table>
					</div>
					<div title="仿真推荐" style="padding: 20px">
					</div>
				</div>
			</div>
		</div>
	</body>
</html>
