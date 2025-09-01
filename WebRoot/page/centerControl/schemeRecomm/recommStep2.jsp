<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<%
	String path = request.getContextPath();
%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
	<head>
		<title>方案推荐-第二步</title>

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
		<link rel="STYLESHEET" type="text/css"
			href="../../../codebase/dhtmlxtree.css">
		<script src="../../../codebase/dhtmlxcommon.js"></script>
		<script src="../../../codebase/dhtmlxtree.js"></script>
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
									推荐计算
								</td>
							</tr>
							<tr>
								<td>
									<div id="treeboxbox_tree0" style="margin-top: 20px"></div>
								</td>
							</tr>
							<tr>
								<td>
									<div id="container" style="min-width: 600px; height: 300px;"></div>
								</td>
							</tr>
						</table>
						<div class="bottomButton">
							<a href="javascript:nextStep()" class="button"><span
								class="calendar icon"></span>推荐方案对比</a>
						</div>
					</div>

					<div title="仿真推荐" style="padding: 20px">
					</div>
				</div>
			</div>
		</div>
	</body>
	<script type="text/javascript">
	function nextStep() {
		location.href = "recommStep3.jsp";
	}
	tree = new dhtmlXTreeObject("treeboxbox_tree0", "100%", "100%", 0);
	tree.setImagePath("../../../codebase/imgs/csh_scbrblue/");
	tree.enableDragAndDrop(0);
	tree.enableTreeLines(false);
	tree.setImageArrays("plus", "", "", "", "plus.gif");
	tree.setImageArrays("minus", "", "", "", "minus.gif");
	tree.setStdImages("iconGraph.gif", "folderOpen.gif", "folderClosed.gif");
	tree.setXMLAutoLoading("../../../codebase/tree_b.xml");
	tree.loadXML("../../../codebase/tree_b.xml");
</script>
</html>
