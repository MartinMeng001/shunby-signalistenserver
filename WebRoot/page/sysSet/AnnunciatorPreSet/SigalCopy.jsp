<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<%
	String path = request.getContextPath();
	session.setAttribute("moduleName", "module.control");
	String basePath = request.getScheme() + "://"
			+ request.getServerName() + ":" + request.getServerPort()
			+ path + "/";
%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
	<head>
		<title>信号机复制</title>

		<meta http-equiv="pragma" content="no-cache">
		<meta http-equiv="cache-control" content="no-cache">
		<meta http-equiv="expires" content="0">
		<meta http-equiv="keywords" content="keyword1,keyword2,keyword3">
		<link rel="stylesheet" href="../../../jeasyui/thems/gray/easyui.css"
			type="text/css" />
		<link rel="stylesheet" href="../../../jeasyui/thems/icon.css"
			type="text/css" />
		<link rel="stylesheet" href="../../../CSS/Common.css" type="text/css" />
		<link rel="stylesheet"
			href="../../../CSS/stylesheets/css3buttonslist.css" type="text/css" />
		<link rel="stylesheet" href="../../../CSS/PublicUI.css"
			type="text/css" />
		<link rel="stylesheet" href="../../../CSS/ListPageStyle.css"
			type="text/css" />
		<script type="text/javascript"
			src="../../../jeasyui/jquery-1.7.2.min.js"></script>
		<script type="text/javascript"
			src="../../../jeasyui/jquery.easyui.min.js"></script>
		<script type="text/javascript"
			src="../../../jeasyui/datagrid-scrollview.js"></script>
		<SCRIPT src="../../../js/common.js" type="text/javascript"></SCRIPT>

		<script src="../../../js/monthDateSelect.js" type="text/javascript"></script>
		<script src="../../../js/checkRegex.js" type="text/javascript"></script>

<script type="text/javascript">
	var sourceshow;
	var goalshow;
	var S_flag = 0;
	$(function() {
			
		$("#winpage").height($(document).height() - 55); 
		
		$('#cc').combogrid( {
			panelWidth : 200,
			value : '006',
			idField : 'id',
			textField : 'code',
			url : 'Signal!LoadSignalSelect.action',
			columns : [ [ {
				field : 'code',
				title : '信号机编码',
				width : 80
			}, {
				field : 'name',
				title : '路口名称',
				width : 120
			} ] ]
		});
		
		ViewSourceTable();
	});

	function ViewSourceTable() {
		var idArray = new Array(); //定义一数组
		$.post("Signal!LoadSignalSelect.action", function(data) {
			$('#ttSource').datagrid( {
				width : 400,
				height : 380,
				title : '源信号机列表',
				rownumbers : true,
				singleSelect : true,
				idField : 'id',
				iconCls : 'icon-save',
				frozenColumns : [ [ {
					field : 'ck',
					checkbox : true, hidden:true
				} ] ],
				columns : [ [
				{
					field : 'code',
					title : '信号机编码',
					width : 120
				}, {
					field : 'name',
					title : '路口名称',
					width : 200
				} ] ],
				onCheck : function(rowIndex, rowData) {
					sourceshow = rowData.id;
					if (S_flag == 0){
						ViewGoalTable();
					}
					S_flag = 1;

					getgoalSelects();
					
					idArray = goalshow.split(",");

					for ( var i = 0; i < idArray.length; i++) {

						if (rowData.id == idArray[i]) {

							$('#ttSource').datagrid('uncheckRow', rowIndex);
							break;
						}
					}
				}
			});
			$('#ttSource').datagrid("loadData", data);
		});
	}

	function ViewGoalTable() {
		$.post("Signal!LoadSignalSelect.action", function(data) {
			$('#ttGoal').datagrid( {
				width : 400,
				height : 380,
				title : '目标信号机列表',
				rownumbers : true,
				idField : 'id',
				iconCls : 'icon-save',
				frozenColumns : [ [ {
					field : 'ck',
					checkbox : true
				} ] ],
				columns : [ [
				{
					field : 'code',
					title : '信号机编码',
					width : 120
				}, {
					field : 'name',
					title : '路口名称',
					width : 200
				} ] ],
				onCheck : function(rowIndex, rowData) {
					if (rowData.id == sourceshow) {
						$('#ttGoal').datagrid('uncheckRow', rowIndex);
					}
				}
			});
			$('#ttGoal').datagrid("loadData", data);
		});
	}

	function getgoalSelects() {
		goalshow = "";
	  
	    
			var rows = $('#ttGoal').datagrid('getSelections');
			
			if (rows!=null){
				for(var i = 0; i < rows.length; i++) {
					if (i == 0){
						goalshow = rows[i].id;
					}
					else{
						goalshow += "," + rows[i].id;
					}
				}
			}else{
				alert("请选择至少一个目标信号机！");
			}
	
	}
	function save() {
	    
		alert("复制操作将把源信号机的配置信息、方案信息、调度信息全部拷贝到选择的目标信号机中，你确认要执行复制操作吗？");
		
		if(sourceshow==null){
	        alert("请选择基础信号机！");
	    	return;
	    }else{
		
			getgoalSelects();
			//alert(sourceshow);
			//alert(goalshow);
			
			if (goalshow==""){
				alert("请选择哪些信号机要依据选择的源信号机进行复制！");
				return;
			}else{

				var url = 'Signal!saveSignalCopy.action';
				params = {
					sourceid : sourceshow,
					goalids : goalshow
				};
				$.getJSON(url, params, function(data) {
					alert(data.msg);
				});
			}
		}
	}
</script>

</head>
<body style="margin: 0; padding: 0;">
		<div id="WinDiv" class="giswindow" title="复制信号机"
			style="width: 1000px; vertical-align: top;">
			<div class="gisTitle">
				复制信号机
			</div>
			<img alt="" src="../../../Image/right-close.png"
				style="float: right; cursor: pointer;"
				onclick="CloseWinAndFooter('copysignal');" />
			<div style="clear: both;"></div>
			<div id="winpage" class="alldiv"><div style="padding: 20px">
				<div id="top">
					复制信号机：本模块实现如下功能。选择一个已配置完成的信号机作为基础，
					将其配置信息复制到其他的同类信号机中，从而提供一种快速配置信号机基础信息的方式。
					
				</div>
				<br />
				<table >
					<tr>
						<td valign="top">
							<table id="ttSource"></table>
							<br />
							<div style="margin-bottom: 2px;">
								<a href="javascript:save()" class="button" style="width:70px;"><span
									class="book icon"></span>复&nbsp;&nbsp;制</a>
								<a href="javascript:CloseWin()" class="button"
									style="width:70px;"><span class="cross icon"></span>取&nbsp;&nbsp;消</a>
							</div>
							<br />
						</td>
						<td></td>
						<td valign="top">
							<table id="ttGoal"></table>
						</td>
					</tr>
				</table>
			</div>
		</div></div>
	</body>
</html>
