<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<%
	String path = request.getContextPath();
	session.setAttribute("moduleName", "module.system");
	String basePath = request.getScheme() + "://"
			+ request.getServerName() + ":" + request.getServerPort()
			+ path + "/";
%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
	<head>
		<meta http-equiv="pragma" content="no-cache">
		<meta http-equiv="cache-control" content="no-cache">
		<meta http-equiv="expires" content="0">
		<meta http-equiv="keywords" content="keyword1,keyword2,keyword3">
		<meta http-equiv="description" content="This is my page">
		<meta http-equiv=”Content-Type” content=”text/html;>
		<link rel="stylesheet" href="../../../jeasyui/thems/gray/easyui.css"
			type="text/css"></link>
		<link rel="stylesheet" href="../../../jeasyui/thems/icon.css"
			type="text/css"></link>
		<link rel="stylesheet" href="../../../CSS/jeasyui.css" type="text/css"></link>
		<link rel="stylesheet" href="../../../CSS/Common.css" type="text/css"></link>
		<link rel="stylesheet"
			href="../../../CSS/stylesheets/css3buttonslist.css" type="text/css"></link>
		<link rel="stylesheet" href="../../../CSS/PublicUI.css"
			type="text/css"></link>
		<link rel="stylesheet" href="../../../CSS/ListPageStyle.css"
			type="text/css"></link>
		<script type="text/javascript"
			src="../../../jeasyui/jquery-1.7.2.min.js"></script>
		<script type="text/javascript"
			src="../../../jeasyui/jquery.easyui.min.js"></script>
		<script type="text/javascript"
			src="../../../jeasyui/datagrid-scrollview.js"></script>
		<SCRIPT src="../../../js/common.js" type="text/javascript"></SCRIPT>
		<script src="../../../js/monthDateSelect.js" type="text/javascript"></script>
		<script src="../../../js/checkRegex.js" type="text/javascript"></script>
		<style type="text/css">
.datagrid-header-rownumber,.datagrid-cell-rownumber {
	width: 40px;
}
</style>
	</head>

	<body style="margin: 0; padding: 0;">
		<div id="WinDiv" class="giswindow" title="特殊时段设置"
			style="width: 1000px; vertical-align: top;">
			<div class="gisTitle">
				特殊时段设置
			</div>
			<img alt="" src="../../../Image/right-close.png"
				style="float: right; cursor: pointer;"
				onclick="CloseWinAndFooter('special');" />
			<div style="clear: both;"></div>
			<div id="winpage" class="alldiv">
				<table cellpadding="0" cellspacing="0" border="0"
					style="margin: 0; padding: 0; width: 100%;">
					<tr>
						<td>
							<table id="tbSpecial"
								style="width: 848px; border: 1px solid #D3D3D3;" cellpadding="0"
								cellspacing="0"></table>
						</td>
						<td class="operatearea" style="width: 150px;" align="left"
							valign="top">
							<div class="operatetitle">
								&nbsp;&nbsp;特殊时段操作
							</div>
							<div class="operatebutton">
								<br />
								<a href="javascript:add()" class="button"><span
									class="Add icon"></span>增&nbsp;&nbsp;加</a>
								<br />
								<br />
								<a href="javascript:edit()" class="button"><span
									class="Edit icon"></span>修&nbsp;&nbsp;改</a>
								<br />
								<br />
								<a href="javascript:DeleteSpecial()" class="button"><span
									class="Del icon"></span>删&nbsp;&nbsp;除</a>
								<br />
							</div>
						</td>
					</tr>
				</table>
			</div>
			<div id="winEdit">

			</div>
		</div>
	</body>
	<script type="text/javascript">
	$(function() {
		//$("#winpage").height($(document).height() - 35);
		
		LoadData();
	  }
	);

	function timeFormatter(value){
		var time;
		var hour;
		var minute;
		var second;
		time=value;
		
		hour=time.split(":")[0];
		minute=time.split(":")[1];
		second=time.split(":")[2];
		if (parseInt(hour)<10){
			hour='0'+hour;
		}
		if (parseInt(minute)<10){
			minute='0'+minute;
		}
		if (parseInt(second)<10){
			second='0'+second;
		}
		var retime;
		retime = hour+':'+minute+':'+second;
		return retime;
	}
	function dateFormatter(value,row,index){
		var date;
		date=row.month+'月'+row.day+'日';
		return date;
	}
	function LoadData() {
		
		$('#tbSpecial').datagrid( {
			nowrap : true,//是否只显示一行，即文本过多是否省略部分。   
			striped : true,
			height : $(document).height() - 35,
			url : 'speriod!LoadJsonList.action',
			idField : 'specialperiodid',
			columns : [ [ {
				field : 'specialperiodtitle',
				title : '特殊时段',
				width : 295,
				sortable : true
			}, {
				field : 'day',
				title : '日期',
				width : 245,
				sortable : true,
				formatter:dateFormatter,
			}, {
				field : 'timefrom',
				title : '开始时间',
				width : 150,
				sortable : true,
				formatter:timeFormatter,
			}, {
				field : 'timeto',
				title : '终止时间',
				width : 150,
				sortable : true,
				formatter:timeFormatter,
			} ] ],
			pagination : false,
			rownumbers : false,
			singleSelect : true
		});
	}
	function add() {
		$.getJSON("speriod!Addpage.action", function(data) {		    
			if (data.pass == "false")
				alert("对不起，您没有此权限，请联系管理员！")
			else
				openWin('#winEdit', '特殊时段编辑', 500, 350,'specilIntervalEdit.jsp');		
		});
	}
	
	function edit() {
		$.getJSON("speriod!Editpage.action", function(data) {
		    var row = $('#tbSpecial').datagrid('getSelected');
			if (row) {
				id=row.specialperiodid;
				
			    if (data.pass == "false")
					alert("对不起，您没有此权限，请联系管理员！")
				else{
					openWin("#winEdit", "特殊时段编辑", 500, 350,"speriod!LoadBusiness.action?id="+id);
				}
			}
			else {
				alert('请选择数据。');
			}
		});
	}
    
	function DeleteSpecial() {
		var row = $('#tbSpecial').datagrid('getSelected');
		if (row) {
			var id = row.specialperiodid;
			if(id!=""){
				$.messager.confirm('信息', '您确定删除吗?', function(r) {
					if (r) {
						$.post("speriod!Del.action?id=" + id );
						LoadData();
					}
				});
			}
			else {
				alert('请选择要删除的数据。');
			}
		}
	}
</script>
</html>

