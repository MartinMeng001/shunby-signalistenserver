<%@ page language="java"
	import="java.util.*,com.smp.sysSet.domain.Signal" pageEncoding="utf-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
	<head>
		<title></title>
	
		<script type="text/javascript"
			src="jeasyui/jquery-1.7.2.min.js"></script>
		<script type="text/javascript"
			src="jeasyui/jquery.easyui.min.js"></script>
		
	</head>
	<body style="background: white" class="claro">

		<table style="width: 1024px; line-hight: 23px" border="0"
			cellspacing="0" cellpadding="0">
			<tr>
				<td colspan="4" class="emptyRowHeight"></td>
			</tr>
			<tr>
				<td style="width: 10px;"></td>
				<td style="width: 60px;">
					信号机：
				</td>
				<td style="width: 170px;">
					<select id="selSignal" style="width: 170px;">
						<option value="1" selected>
							信号机1
						</option>
						<option value="2">
							信号机2
						</option>
					</select>
				</td>
				<td style="width: 170px;">
					<a href="javascript:changeSignal()" class="button"><span
						class="cog icon"></span>查 询synchroniz</a>
				</td>
				<td style="width: 170px;">
					<a href="javascript:clearActualSigEvent()" class="button"><span
						class="cog icon"></span>清 除</a>
				</td>
				<td>
					&nbsp;
				</td>
			</tr>
			<tr>
				<td colspan="4" class="emptyRowHeight"></td>
			</tr>
		</table>
		<table id="tt"
			style="width: 800px; height : 500px; line-hight : 23px;"
			border="0" cellspacing="0" cellpadding="0">
		</table>
	</body>


	<script type="text/javascript">
	$(function() {
		$.post("Signalevent!Signalpage.action");
		addSelOptions();
	});

	function addSelOptions() {
		var selectObj = document.getElementById("selSignal");
		selectObj.options.length = 0;//删除所有选项option		

		$.post("Signalevent!LoadJsonSignal.action", function(data) {
			for ( var i = 0; i < data.rows.length; i++) {
				alert(data.rows.length);
				selectObj.add(new Option(data.rows[i].code.toString(),
						data.rows[i].sigid));
			}
		});
	}

	function changeSignal() {
		var SIGID = document.getElementById("selSignal").value;
		$.post("Signalevent!LoadActualSigJsonList.action?SIGID=1" ,
				function(data) {
				alert(data);
									$('#tt').datagrid( {
						width : 800,
						heigth : 500,
						title : '信号机故障维护',
						fitColumns : true,
						rownumbers : true,
						singleSelect : true,
						columns : [ [ {
							field : 'eventid',
							title : 'ID',
							width : 20
						}, {
							field : 'eventcode',
							title : '事件流水号',
							width : 100
						}, {
							field : 'eventno',
							title : '事件编号',
							width : 100
						}, {
							field : 'eventvalue',
							title : '事件值',
							width : 100
						}, {
							field : 'eventtime',
							title : '发声时间',
							width : 100
						}, {
							field : 'solvetime',
							title : '解决时间',
							width : 100
						} ] ], //{field:'name',title:'故障描述',width:120}, 
						onClickRow : function(rowIndex, rowData) {
							$("#flag").val("");
							$("#eventid").val(rowData.id);
						}
					});
					$('#tt').datagrid("loadData", data);
				});
	}

	function clearActualSigEvent() {
		var SIGID = document.getElementById("selSignal").value;
		$.post("Signalevent!ClearActualSigEvent.action?SIGID=" + SIGID,
				function(data) {
					$('#tt').datagrid( {
						width : 800,
						heigth : 500,
						title : '信号机故障维护',
						fitColumns : true,
						rownumbers : true,
						singleSelect : true,
						columns : [ [ {
							field : 'eventid',
							title : 'ID',
							width : 20
						}, {
							field : 'eventcode',
							title : '事件流水号',
							width : 100
						}, {
							field : 'eventno',
							title : '事件编号',
							width : 100
						}, {
							field : 'eventvalue',
							title : '事件值',
							width : 100
						}, {
							field : 'eventtime',
							title : '发声时间',
							width : 100
						}, {
							field : 'solvetime',
							title : '解决时间',
							width : 100
						} ] ], //{field:'name',title:'故障描述',width:120}, 
						onClickRow : function(rowIndex, rowData) {
							$("#flag").val("");
							$("#eventid").val(rowData.id);
						}
					});
					$('#tt').datagrid("loadData", data);
				});
	}
</script>
</html>
