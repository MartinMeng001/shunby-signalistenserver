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
		<title>节假日设置</title>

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
		<link rel="stylesheet" href="../../../CSS/Common.css" type="text/css"></link>
		<link rel="stylesheet" href="../../../CSS/css3buttons.css"
			type="text/css"></link>
		<link rel="stylesheet" href="../../../CSS/stylesheets/css3buttonslist.css"
			type="text/css"></link>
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
	<body   style="margin: 0; padding: 0;">
		<div id="WinDiv" class="giswindow" title="节假日设置"
			style="width: 1000px; vertical-align: top;">
			<div class="gisTitle">
				节假日设置
			</div>
			<img alt="" src="../../../Image/right-close.png"
				style="float: right; cursor: pointer;" onclick="CloseWinAndFooter('holiday');"/>
			<div style="clear: both;"></div>
			<div id="winpage" class="alldiv">
				<table cellpadding="0" cellspacing="0" border="0"
					style="margin: 0; padding: 0; width: 100%;">
					<tr>
						<td>
							<table id="tbHoliday" style="width: 848px; border: 1px solid #D3D3D3;"
								cellpadding="0" cellspacing="0"></table>
						</td>
						<td class="operatearea" style="width: 150px;"
							align="left" valign="top">
							<div class="operatetitle">
								&nbsp;&nbsp;节假日操作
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
								<a href="javascript:DeleteHoliday()" class="button"><span class="Del icon"></span>删&nbsp;&nbsp;除</a>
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
	$(function() 
		{
		  	LoadData();
		}
	);

	
</script>
<script type="text/javascript">
	function LoadData() {

		$('#tbHoliday').datagrid( 
			{
				nowrap : true,//是否只显示一行，即文本过多是否省略部分。   
				striped : true,
				height : $(document).height() - 35,
				url : 'LoadJsonListHoliday.action',
				idField : 'holidayid',
				columns : [ [ {
					field : 'holidayname',
					title : '节假日名称',
					width : 235,
					sortable : true
				}, {
					field : 'frommonth',
					title : '开始月份',
					width : 150,
					sortable : true
				}, {
					field : 'fromdate',
					title : '开始日期',
					width : 150,
					sortable : true
				}, {
					field : 'tomonth',
					title : '截止月份',
					width : 150,
					sortable : true
				}, {
					field : 'todate',
					title : '截止日期',
					width : 150,
					sortable : true
				} ] ],
				pagination : false,
				rownumbers : false,
				singleSelect : true
	
			}
		);
	}
	
	function add() 
	{
		$.getJSON("AddpageHoliday.action", function(data) 
			{
			if (data.pass == "false")//
					alert("对不起，您没有此权限，请联系管理员！")

				else
					openWin('#winEdit', '节假日编辑', 500, 300, 'holidayEdit.jsp');
					LoadData();
					

			}
		);

	}
	
	function edit() {
		var id = 0;
		$.getJSON("EditpageHoliday.action", function(data) {
			var row = $('#tbHoliday').datagrid('getSelected');
			if (row) {
				id = row.holidayid;

				if (data.pass == "false")//
					alert("对不起，您没有此权限，请联系管理员！")
				else {
					//alert(id);
					openWin('#winEdit', '节假日编辑', 500, 300,
							'LoadBusinessHoliday.action?id=' + id );
				}
			} else {
				alert('请选择数据。');
			}
		});
	}
	
	function DeleteHoliday() {
		var row = $('#tbHoliday').datagrid('getSelected');
		if (row) 
		{
			var id = row.holidayid;
			if(id!=="")
			{
				$.messager.confirm('信息', '您确定删除吗?', function(r) 
					{
						if (r) 
						{
							$.post("Holiday!Del.action?id=" + id);
							alert("删除成功！");
							LoadData();	
										   
						}
					}
				);
			}
			else {
				alert('请选择要删除的数据。');
			}
		
		}
		
	}

</script>
</html>
