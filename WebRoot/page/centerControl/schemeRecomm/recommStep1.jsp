<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<%
	String path = request.getContextPath();
%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
	<head>
		<title>方案推荐-第一步</title>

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


	</head>

	<body>
		<div class="easyui-window" title="方案推荐"
			data-options="modal: true,shadow: false,closable: true,
	draggable: false,minimizable:false,maximizable:false,resizable:false,collapsible:false"
			style="width: 1016px; height: 517px">
			<div id="all">
				<div id="tbSignal" class="easyui-tabs"
					style="width: 998px; height: 480px;">
					<div title="交通流推荐" style="padding:20px;">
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
										style="width: 160px" readonly="readonly" />
									<img onclick="WdatePicker({el:'strattime'})"
										src="../../../js/My97DatePicker/skin/datePicker.gif"
										width="16px" height="22" align="absmiddle">
									--
									<input id="endtime" name="endtime" type="text"
										style="width: 160px" readonly="readonly" />
									<img onclick="WdatePicker( {el: 'endtime'});"
										src="../../../js/My97DatePicker/skin/datePicker.gif"
										width="16px" height="22" align="absmiddle">
								</td>
							</tr>
							<tr>
								<td colspan="2" class="emptyRowHeight"></td>
							</tr>
							<tr>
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
								<td colspan="2" class="emptyRowHeight"></td>
							</tr>
						</table>
						<div class="bottomButton">
							<a href="javascript:nextStep()" class="button"><span
								class="calendar icon"></span>推荐计算</a>
						</div>
					</div>

					<div title="仿真推荐" style="padding:20px;">
					</div>
				</div>
			</div>
		</div>
	</body>
	<script type="text/javascript">
	function nextStep() {
		if (document.getElementById("strattime").value == ""
				|| document.getElementById("endtime").value == "") {
			alert("请选择日期");
		} else
			location.href = "recommStep2.jsp";
	}
</script>
</html>
