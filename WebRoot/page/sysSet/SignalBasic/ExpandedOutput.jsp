<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
	<head>
		<title>交通标识输出</title>
		<meta http-equiv="pragma" content="no-cache">
		<meta http-equiv="cache-control" content="no-cache">
		<meta http-equiv="expires" content="0">
		<meta http-equiv="keywords" content="keyword1,keyword2,keyword3">
		<meta http-equiv="description" content="This is my page">

		<link rel="stylesheet" type="text/css"
			href="../../../CSS/PublicUI.css">
		<link rel="stylesheet" type="text/css"
			href="../../../CSS/stylesheets/css3buttons.css">
		<link rel="stylesheet" href="../../../jeasyui/thems/gray/easyui.css"
			type="text/css"></link>
		<link rel="stylesheet" href="../../../jeasyui/thems/icon.css"
			type="text/css"></link>
		<link rel="stylesheet" href="../../../CSS/jeasyui.css" type="text/css"></link>
		<!-- <script type="text/javascript"	src="../../../jeasyui/jquery-1.7.2.min.js"></script> -->
		<script type="text/javascript"
			src="../../../jeasyui/jquery.easyui.min.js"></script>
		<link rel="stylesheet" href="../../../CSS/Common.css" type="text/css"></link>

	</head>
	<body>
		<div id="tabCan" class="easyui-tabs" style="width: 786px;">
			<div id="tab1" title="VMS输出" style="padding: 20px;">
				<div style="float: left;">
					<table id="exList" style="width: 240px; border: 1px solid #D3D3D3;"
						cellpadding="0" cellspacing="0">
					</table>
				</div>
				<div id="divSetting1"
					style="float: right; margin: 4px; width: 450px; height: 430px; background-color: #f2f2f2; border: 1px solid #D3D3D3;">
					<div style="margin: 4px;">
						开启关闭时间设置
					</div>
					<div
						style="width: 440px; height: 400px; margin: 4px; border: 1px solid #D3D3D3; background-color: #FFFFFF;">
						<div style="margin: 4px;">
							<input name="itemid1" id="itemid1" type="hidden" />
							<div style="float: left">
								激活：
							</div>
							<div>
								<input name="available1" type="checkbox" id="available1" />
							</div>
						</div>
						<table id="exList-1" title="开启关闭时间表"></table>
						<div style="padding: 8px;">
							<a href="javascript:saveSetting1()" class="button"
								style="width: 70px;"><span class="book icon"></span>设&nbsp;&nbsp;置</a>
						</div>
					</div>
				</div>
			</div>
			<!-- <div id="tab2" title="其他输出" style="padding: 20px;">

				<div style="float: left;">
					<table id="tt2" style="width: 240px; border: 1px solid #D3D3D3;"
						cellpadding="0" cellspacing="0">
					</table>
				</div>
				<div id="divSetting"
					style="float: right; margin: 4px; width: 450px; height: 430px; background-color: #f2f2f2; border: 1px solid #D3D3D3;">
					<div style="margin: 4px;">
						开启关闭时间设置
					</div>
					<div
						style="width: 440px; height: 400px; margin: 4px; border: 1px solid #D3D3D3; background-color: #FFFFFF;">
						<div style="margin: 4px;">
							<input name="itemid2" id="itemid2" type="hidden" />
							<div style="float: left">
								激活：
							</div>
							<input name="available2" type="checkbox" id="available2" />
						</div>
						<table id="tt2-1" title="开启关闭时间表"></table>
						<div style="padding: 8px">
							<a href="javascript:saveSetting2()" class="button"
								style="width: 70px;"><span class="book icon"></span>设&nbsp;&nbsp;置</a>
						</div>
					</div>
				</div>
			</div>
			-->
		</div>
		<div class="bottomButton">
			<a href="javascript:readInfo()" class="button" style="width: 70px;"><span
				class="ReadSignal icon"></span>读&nbsp;&nbsp;取</a>
			<a href="javascript:sendInfo()" class="button" style="width: 70px;"><span
				class="CallSend icon"></span>下&nbsp;&nbsp;发</a>
		</div>
	</body>
	<script type="text/javascript">
	var SIGID;
	$(function() {
	
		SIGID = <%=request.getParameter("SIGID")%>
		//alert(SIGID)
		loadtable1();
		//loadtable2();
		LoadData();
		//LoadData2();
	});
	
	function ableFormatter(value){  
		var s;
    	if(value=='1'){
			s ='<img src="../../../Image/Enable32.png" height="24px" width="24px" />';
        }
        else{
            s ='<img src="../../../Image/Disable32_1.png" height="24px" width="24px" />';
        }
        return s;
    }
    
    function editFormatter(value,row,index){
			 var s = '<a href="#" onclick="viewRight()">编辑</a> ';
			 return s;
		}

       /*function editFormatter2(value,row,index){
			 var s = '<a href="#" onclick="viewRight2()">编辑</a> ';
			 return s;
		}*/
    
    function viewRight()
    {
       var row = $('#exList').datagrid('getSelected');
		if (row) {
			var itemid = row.itemid;
			//alert(itemid);
			document.getElementById("itemid1").value = itemid;
			if (row.available == 1)
				document.getElementById("available1").checked = true;
			else
				document.getElementById("available1").checked = false;
			var url = "signalexoutput!LoadJsonBusiness.action?itemid="
					+ itemid;
			$.post(url, function(data) {
				$('#exList-1').datagrid("loadData",
						data);
			});
		}
}

   /*function viewRight2()
    {
       var row = $('#tt2').datagrid('getSelected');
									if (row) {
										var itemid = row.itemid;
										document.getElementById("itemid2").value = itemid;
										if (row.available == 1)
											document
													.getElementById("available2").checked = true;
										else
											document
													.getElementById("available2").checked = false;
										var url = "signalexoutput!LoadJsonBusiness.action?itemid="
												+ itemid;
										$.post(url, function(data) {
											$('#tt2-1').datagrid("loadData",
													data);
										});
									}
}*/
    
	function loadtable1() {
		$('#exList')
				.datagrid(
						{
							nowrap : true,//是否只显示一行，即文本过多是否省略部分。   
							striped : true,
							height : 436,
							sortName : 'code',
							sortOrder : 'desc',
							idField : 'itemid',
							frozenColumns : [ [ {
								field : 'ck',
								checkbox : false
							} ] ],
							columns : [ [ {
								field : 'code',
								title : '扩展模块',
								width : 70,
								sortable : true
							}, {
								field : 'available',
								title : '激活',
								width : 70,
							    formatter:ableFormatter, 
								sortable : true
							}, 
							{
								field : 'edit',
								title : '操作',
								width : 60,
							    formatter:editFormatter, 
								sortable : false
							}] ],
							/*toolbar : [ {
								text:'扩展模块时间表设置',
								iconCls : 'icon-edit',
								handler : function() {
									var row = $('#exList').datagrid(
											'getSelected');
									if (row) {
										var itemid = row.itemid;
										document.getElementById("itemid1").value = itemid;
										if (row.available == 1)
											document
													.getElementById("available1").checked = true;
										else
											document
													.getElementById("available1").checked = false;
										var url = "signalexoutput!LoadJsonBusiness.action?itemid="
												+ itemid;
										$.post(url, function(data) {
											$('#exList-1').datagrid("loadData",
													data);
										});
									}
								}
							} ],*/
							pagination : false, //包含分页   
							rownumbers : false,
							singleSelect : true
						});

		var lastIndex;
		$('#exList-1').datagrid(
				{
					nowrap : true,
					striped : true,
					rownumbers : true,
					width : 440,
					height : 330,
					columns : [ [
						{title:'开启时间',colspan:3},
						{title:'关闭时间',colspan:3}
					],[  
							{
								field : 'starthour',
								title : '时',
								align : 'right',
								width : 68,
								editor : {
									type : 'numberbox',
									options : {
										min : 0,
										max : 23,
										value : 0
									}
								}
							}, {
								field : 'startminute',
								title : '分',
								align : 'right',
								width : 68,
								editor : {
									type : 'numberbox',
									options : {
										min : 0,
										max : 60,
										value : 0
									}
								}
							}, {
								field : 'startsecond',
								title : '秒',
								align : 'right',
								width : 68,
								editor : {
									type : 'numberbox',
									options : {
										min : 0,
										max : 60,
										value : 0
									}
								}
							},

							{
								field : 'endhour',
								title : '时',
								align : 'right',
								width : 68,
								editor : {
									type : 'numberbox',
									options : {
										min : 0,
										max : 23,
										value : 0
									}
								}
							}, {
								field : 'endminute',
								title : '分',
								align : 'right',
								width : 68,
								editor : {
									type : 'numberbox',
									options : {
										min : 0,
										max : 60,
										value : 0
									}
								}
							}, {
								field : 'endsecond',
								title : '秒',
								align : 'right',
								width : 68,
								editor : {
									type : 'numberbox',
									options : {
										min : 0,
										max : 60,
										value : 0
									}
								}
							} ] ],
					toolbar : [
							{

								iconCls : 'icon-add',
								handler : function() {
									$('#exList-1').datagrid('endEdit',
											lastIndex);
									$('#exList-1').datagrid('appendRow', {
										starthour : '',
										startminute : '',
										startsecond : '',
										endhour : '',
										endminute : '',
										endsecond : ''
									});
									lastIndex = $('#exList-1').datagrid(
											'getRows').length - 1;
									$('#exList-1').datagrid('selectRow',
											lastIndex);
									$('#exList-1').datagrid('beginEdit',
											lastIndex);
								}
							},
							'-',
							{

								iconCls : 'icon-remove',
								handler : function() {
									var row = $('#exList-1').datagrid(
											'getSelected');
									if (row) {
										var index = $('#exList-1').datagrid(
												'getRowIndex', row);
										$('#exList-1').datagrid('deleteRow',
												index);
									}
								}
							}, '-', {

								iconCls : 'icon-save',
								handler : function() {
									$('#exList-1').datagrid('acceptChanges');
								}
							}, '-', {

								iconCls : 'icon-undo',
								handler : function() {
									$('#exList-1').datagrid('rejectChanges');
								}
							} ],
					onBeforeLoad : function() {
						$(this).datagrid('rejectChanges');
					},
					onClickRow : function(rowIndex) {
						//if (lastIndex != rowIndex) {						
							$('#exList-1').datagrid('endEdit', lastIndex);
							$('#exList-1').datagrid('beginEdit', rowIndex);
						//}
						//lastIndex = rowIndex;
					},
					pagination : false, //包含分页   
					rownumbers : false,
					singleSelect : true
				});

	}
	function LoadData() {
	
		$('#exList').datagrid(
						{
							nowrap : true,//是否只显示一行，即文本过多是否省略部分。   
							striped : true,
							height : 436,

							sortName : 'code',
							sortOrder : 'desc',
							idField : 'itemid',
							frozenColumns : [ [ {
								field : 'ck',
								checkbox : false
							} ] ],
							columns : [ [ {
								field : 'code',
								title : '扩展模块',
								width : 70,
								sortable : true
							}, {
								field : 'available',
								title : '激活',
								width : 70,
							    formatter:ableFormatter, 
								sortable : true
							} ,
							{
								field : 'edit',
								title : '操作',
								width : 60,
							    formatter:editFormatter, 
								sortable : false
							}
							] ],
							/*toolbar : [ {
								text:'扩展模块时间表设置',
								iconCls : 'icon-edit',
								handler : function() {
									var row = $('#exList').datagrid(
											'getSelected');
									if (row) {
										var itemid = row.itemid;
										document.getElementById("itemid1").value = itemid;
										if (row.available == 1)
											document
													.getElementById("available1").checked = true;
										else
											document
													.getElementById("available1").checked = false;
										var url = "signalexoutput!LoadJsonBusiness.action?itemid="
												+ itemid;
										$.post(url, function(data) {
											$('#exList-1').datagrid("loadData",
													data);
										});
									}
								}
							} ],*/
							pagination : false, //包含分页   
							rownumbers : false,
							singleSelect : true
						});

		var url = "signalexoutput!LoadJsonList.action?SIGID=" + SIGID
				//+ "&isvms=" + 1;
		//alert(url);
		$.post(url, function(data) {
			$('#exList').datagrid("loadData", data);
		});
		var lastIndex;
		$('#exList-1').datagrid(
				{
					nowrap : true,
					striped : true,
					rownumbers : true,
					width : 440,
					height : 330,
					columns : [ [
						{title:'开启时间',colspan:3},
						{title:'关闭时间',colspan:3}
					],[  
							{
								field : 'starthour',
								title : '时',
								align : 'right',
								width : 68,
								editor : {
									type : 'numberbox',
									options : {
										min : 0,
										max : 23,
										value : 0
									}
								}
							}, {
								field : 'startminute',
								title : '分',
								align : 'right',
								width : 68,
								editor : {
									type : 'numberbox',
									options : {
										min : 0,
										max : 60,
										value : 0
									}
								}
							}, {
								field : 'startsecond',
								title : '秒',
								align : 'right',
								width : 68,
								editor : {
									type : 'numberbox',
									options : {
										min : 0,
										max : 60,
										value : 0
									}
								}
							},

							{
								field : 'endhour',
								title : '时',
								align : 'right',
								width : 68,
								editor : {
									type : 'numberbox',
									options : {
										min : 0,
										max : 23,
										value : 0
									}
								}
							}, {
								field : 'endminute',
								title : '分',
								align : 'right',
								width : 68,
								editor : {
									type : 'numberbox',
									options : {
										min : 0,
										max : 60,
										value : 0
									}
								}
							}, {
								field : 'endsecond',
								title : '秒',
								align : 'right',
								width : 68,
								editor : {
									type : 'numberbox',
									options : {
										min : 0,
										max : 60,
										value : 0
									}
								}
							} ] ],
					toolbar : [
							{

								iconCls : 'icon-add',
								handler : function() {
									$('#exList-1').datagrid('endEdit',
											lastIndex);
									$('#exList-1').datagrid('appendRow', {
										starthour : '',
										startminute : '',
										startsecond : '',
										endhour : '',
										endminute : '',
										endsecond : ''
									});
									lastIndex = $('#exList-1').datagrid(
											'getRows').length - 1;
									$('#exList-1').datagrid('selectRow',
											lastIndex);
									$('#exList-1').datagrid('beginEdit',
											lastIndex);
								}
							},
							'-',
							{

								iconCls : 'icon-remove',
								handler : function() {
									var row = $('#exList-1').datagrid(
											'getSelected');
									if (row) {
										var index = $('#exList-1').datagrid(
												'getRowIndex', row);
										$('#exList-1').datagrid('deleteRow',
												index);
									}
								}
							}, '-', {

								iconCls : 'icon-save',
								handler : function() {
									$('#exList-1').datagrid('acceptChanges');
								}
							}, '-', {

								iconCls : 'icon-undo',
								handler : function() {
									$('#exList-1').datagrid('rejectChanges');
								}
							} ],
					onBeforeLoad : function() {
						$(this).datagrid('rejectChanges');
					},
					onClickRow : function(rowIndex) {
						//if (lastIndex != rowIndex) {
							$('#exList-1').datagrid('endEdit', lastIndex);
							$('#exList-1').datagrid('beginEdit', rowIndex);
						//}
						//lastIndex = rowIndex;
					},
					pagination : false, //包含分页   
					rownumbers : false,
					singleSelect : true
				});
	}
    /*
	function loadtable2() {
		$('#tt2')
				.datagrid(
						{
							nowrap : true,//是否只显示一行，即文本过多是否省略部分。   
							striped : true,
							height : 436,

							sortName : 'code',
							sortOrder : 'desc',
							idField : 'itemid',
							frozenColumns : [ [ {
								field : 'ck',
								checkbox : false
							} ] ],
							columns : [ [ {
								field : 'code',
								title : '扩展模块',
								width : 70,
								sortable : true
							}, {
								field : 'available',
								title : '激活',
								width : 70,
							    formatter:ableFormatter, 
								sortable : true
							},
							{
								field : 'edit',
								title : '操作',
								width : 60,
							    formatter:editFormatter2, 
								sortable : false
							}
							 ] ],*/
							/*toolbar : [ {
								text:'扩展模块时间表设置',
								iconCls : 'icon-edit',
								handler : function() {
									var row = $('#tt2').datagrid('getSelected');
									if (row) {
										var itemid = row.itemid;
										document.getElementById("itemid2").value = itemid;
										if (row.available == 1)
											document
													.getElementById("available2").checked = true;
										else
											document
													.getElementById("available2").checked = false;
										var url = "signalexoutput!LoadJsonBusiness.action?itemid="
												+ itemid;
										$.post(url, function(data) {
											$('#tt2-1').datagrid("loadData",
													data);
										});
									}
								}
							} ],*/
							/*pagination : false, //包含分页   
							rownumbers : false,
							singleSelect : true
						});

		var lastIndex;
		$('#tt2-1').datagrid( {
			nowrap : true,
			striped : true,
			rownumbers : true,
			width : 440,
			height : 330,
			columns : [ [
			{title:'开启时间',colspan:3},{title:'关闭时间',colspan:3}
					],[  
					{
						field : 'starthour',
						title : '时',
						align : 'right',
						width : 68,
						editor : {
							type : 'numberbox',
							options : {
								min : 0,
								max : 23,
								value : 0
							}
						}
					}, {
						field : 'startminute',
						title : '分',
						align : 'right',
						width : 68,
						editor : {
							type : 'numberbox',
							options : {
								min : 0,
								max : 60,
								value : 0
							}
						}
					}, {
						field : 'startsecond',
						title : '秒',
						align : 'right',
						width : 68,
						editor : {
							type : 'numberbox',
							options : {
								min : 0,
								max : 60,
								value : 0
							}
						}
					},

					{
						field : 'endhour',
						title : '时',
						align : 'right',
						width : 68,
						editor : {
							type : 'numberbox',
							options : {
								min : 0,
								max : 23,
								value : 0
							}
						}
					}, {
						field : 'endminute',
						title : '分',
						align : 'right',
						width : 68,
						editor : {
							type : 'numberbox',
							options : {
								min : 0,
								max : 60,
								value : 0
							}
						}
					}, {
						field : 'endsecond',
						title : '秒',
						align : 'right',
						width : 68,
						editor : {
							type : 'numberbox',
							options : {
								min : 0,
								max : 60,
								value : 0
							}
						}
					} ] ],
			toolbar : [ {

				iconCls : 'icon-add',
				handler : function() {
					$('#tt2-1').datagrid('endEdit', lastIndex);
					$('#tt2-1').datagrid('appendRow', {
						starthour : '',
						startminute : '',
						startsecond : '',
						endhour : '',
						endminute : '',
						endsecond : ''
					});
					lastIndex = $('#tt2-1').datagrid('getRows').length - 1;
					$('#tt2-1').datagrid('selectRow', lastIndex);
					$('#tt2-1').datagrid('beginEdit', lastIndex);
				}
			}, '-', {

				iconCls : 'icon-remove',
				handler : function() {
					var row = $('#tt2-1').datagrid('getSelected');
					if (row) {
						var index = $('#tt2-1').datagrid('getRowIndex', row);
						$('#tt2-1').datagrid('deleteRow', index);
					}
				}
			}, '-', {

				iconCls : 'icon-save',
				handler : function() {
					$('#tt2-1').datagrid('acceptChanges');
				}
			}, '-', {

				iconCls : 'icon-undo',
				handler : function() {
					$('#tt2-1').datagrid('rejectChanges');
				}
			} ],
			onBeforeLoad : function() {
				$(this).datagrid('rejectChanges');
			},
			onClickRow : function(rowIndex) {
				if (lastIndex != rowIndex) {
					$('#tt2-1').datagrid('endEdit', lastIndex);
					$('#tt2-1').datagrid('beginEdit', rowIndex);
				}
				lastIndex = rowIndex;
			},
			pagination : false, //包含分页   
			rownumbers : false,
			singleSelect : true
		});
	}
	function LoadData2() {

		$('#tt2').datagrid(
						{
							nowrap : true,//是否只显示一行，即文本过多是否省略部分。   
							striped : true,
							height : 436,

							sortName : 'code',
							sortOrder : 'desc',
							idField : 'itemid',
							frozenColumns : [ [ {
								field : 'ck',
								checkbox : false
							} ] ],
							columns : [ [ {
								field : 'code',
								title : '扩展模块',
								width : 70,
								sortable : true
							}, {
								field : 'available',
								title : '激活',
								width : 70,
							    formatter:ableFormatter, 
								sortable : true
							},
							{
								field : 'edit',
								title : '操作',
								width : 60,
							    formatter:editFormatter2, 
								sortable : false
							} ] ],*/
							/*toolbar : [ { 
								text:'扩展模块时间表设置',
								iconCls : 'icon-edit',
								handler : function() {
									var row = $('#tt2').datagrid('getSelected');
									if (row) {
										var itemid = row.itemid;
										document.getElementById("itemid2").value = itemid;
										if (row.available == 1)
											document
													.getElementById("available2").checked = true;
										else
											document
													.getElementById("available2").checked = false;
										var url = "signalexoutput!LoadJsonBusiness.action?itemid="
												+ itemid;
										$.post(url, function(data) {
											$('#tt2-1').datagrid("loadData",
													data);
										});
									}
								}
							} ],*/
							/*pagination : false, //包含分页   
							rownumbers : false,
							singleSelect : true
						});
		
		var url = "signalexoutput!LoadJsonList.action?SIGID=" + SIGID
				+ "&isvms=" + 0;
		//alert(url);
		$.post(url, function(data) {
			$('#tt2').datagrid("loadData", data);
		});
		var lastIndex;
		$('#tt2-1').datagrid( {
			nowrap : true,
			striped : true,
			rownumbers : true,
			width : 440,
			height : 330,
			columns : [ [
				{title:'开启时间',colspan:3},
				{title:'关闭时间',colspan:3}
			],[  
					{
						field : 'starthour',
						title : '时',
						align : 'right',
						width : 68,
						editor : {
							type : 'numberbox',
							options : {
								min : 0,
								max : 23,
								value : 0
							}
						}
					}, {
						field : 'startminute',
						title : '分',
						align : 'right',
						width : 68,
						editor : {
							type : 'numberbox',
							options : {
								min : 0,
								max : 60,
								value : 0
							}
						}
					}, {
						field : 'startsecond',
						title : '秒',
						align : 'right',
						width : 68,
						editor : {
							type : 'numberbox',
							options : {
								min : 0,
								max : 60,
								value : 0
							}
						}
					},

					{
						field : 'endhour',
						title : '时',
						align : 'right',
						width : 68,
						editor : {
							type : 'numberbox',
							options : {
								min : 0,
								max : 23,
								value : 0
							}
						}
					}, {
						field : 'endminute',
						title : '分',
						align : 'right',
						width : 68,
						editor : {
							type : 'numberbox',
							options : {
								min : 0,
								max : 60,
								value : 0
							}
						}
					}, {
						field : 'endsecond',
						title : '秒',
						align : 'right',
						width : 68,
						editor : {
							type : 'numberbox',
							options : {
								min : 0,
								max : 60,
								value : 0
							}
						}
					} ] ],
			toolbar : [ {
				iconCls : 'icon-add',
				handler : function() {
					$('#tt2-1').datagrid('endEdit', lastIndex);
					$('#tt2-1').datagrid('appendRow', {
						starthour : '',
						startminute : '',
						startsecond : '',
						endhour : '',
						endminute : '',
						endsecond : ''
					});
					lastIndex = $('#tt2-1').datagrid('getRows').length - 1;
					$('#tt2-1').datagrid('selectRow', lastIndex);
					$('#tt2-1').datagrid('beginEdit', lastIndex);
				}
			}, '-', {
				iconCls : 'icon-remove',
				handler : function() {
					var row = $('#tt2-1').datagrid('getSelected');
					if (row) {
						var index = $('#tt2-1').datagrid('getRowIndex', row);
						$('#tt2-1').datagrid('deleteRow', index);
					}
				}
			}, '-', {
				iconCls : 'icon-save',
				handler : function() {
					$('#tt2-1').datagrid('acceptChanges');
				}
			}, '-', {
				iconCls : 'icon-undo',
				handler : function() {
					$('#tt2-1').datagrid('rejectChanges');
				}
			} ],
			onBeforeLoad : function() {
				$(this).datagrid('rejectChanges');
			},
			onClickRow : function(rowIndex) {
				if (lastIndex != rowIndex) {
					$('#tt2-1').datagrid('endEdit', lastIndex);
					$('#tt2-1').datagrid('beginEdit', rowIndex);
				}
				lastIndex = rowIndex;
			},
			pagination : false, //包含分页   
			rownumbers : false,
			singleSelect : true
		});
	}*/

	function saveSetting1() {
		var tdata = $('#exList-1').datagrid('getData');
		var jsonObjects = '{"exoutputtime":[';
		for ( var i = 0; i < tdata.rows.length; i++) {
			if (i == 0) {
				jsonObjects += '{';
			} else {
				jsonObjects += ',{';
			}
			jsonObjects += '"starthour":"' + tdata.rows[i].starthour + '",';
			jsonObjects += '"startminute":"' + tdata.rows[i].startminute + '",';
			jsonObjects += '"startsecond":"' + tdata.rows[i].startsecond + '",';

			jsonObjects += '"endhour":"' + tdata.rows[i].endhour + '",';
			jsonObjects += '"endminute":"' + tdata.rows[i].endminute + '",';
			jsonObjects += '"endsecond":"' + tdata.rows[i].endsecond + '" ';

			jsonObjects += '}';
		}
		jsonObjects += ']}';

		var vavailable ;
		if(document.getElementById("available1").checked == true)
			vavailable=1;
		else
			vavailable=0;
		var vitemid = document.getElementById("itemid1").value;
		//alert(jsonObjects);
		var url = 'signalexoutput!Update.action?itemid=' + vitemid;
		var params = {
			jsonObjects : jsonObjects,
			savailable : vavailable
		};
		$.post(url, params);
		
		LoadData();
	}

	/*function saveSetting2() {
		var tdata = $('#tt2-1').datagrid('getData');
		var jsonObjects = '{"exoutputtime":[';
		for ( var i = 0; i < tdata.rows.length; i++) {
			if (i == 0) {
				jsonObjects += '{';
			} else {
				jsonObjects += ',{';
			}

			jsonObjects += '"starthour":"' + tdata.rows[i].starthour + '",';
			jsonObjects += '"startminute":"' + tdata.rows[i].startminute + '",';
			jsonObjects += '"startsecond":"' + tdata.rows[i].startsecond + '",';

			jsonObjects += '"endhour":"' + tdata.rows[i].endhour + '",';
			jsonObjects += '"endminute":"' + tdata.rows[i].endminute + '",';
			jsonObjects += '"endsecond":"' + tdata.rows[i].endsecond + '" ';
			
			jsonObjects += '}';
		}
		jsonObjects += ']}';
		var vavailable ;
		if(document.getElementById("available2").checked == true)
			vavailable=1;
		else
			vavailable=0;
		var vitemid = document.getElementById("itemid2").value;
		var url = 'signalexoutput!Update.action?itemid=' + vitemid;
		var params = {
			jsonObjects : jsonObjects,
			savailable : vavailable
		};
		$.post(url, params);
		
		LoadData2();
	}*/

	var setIndex = 0;

	function readInfo(){	  
	    var jsonObjects; 
        var postPbjects;
        var url = 'communication!ReadExpand.action?SIGID='+SIGID ;        
        var params = {
            jsonObjects: postPbjects
        };
        $.post(url, params,function (data) {
        	if(data.success=="ok"){
	           if( $('#exList').datagrid('getSelected')!=null)
	            	exListEdit();
	           if( $('#tt2').datagrid('getSelected')!=null)
	            	tt2Edit();
	        }      	
			var result = (data.success=="ok"?"读取信号机成功":"读取信号机失败");
			alert(result);
        });
	}
	function exListEdit() {
		var row = $('#exList').datagrid('getSelected');
		if (row) {
			var itemid = row.itemid;
			document.getElementById("itemid1").value = itemid;
			if (row.available == 1)
				document.getElementById("available1").checked = true;
			else
				document.getElementById("available1").checked = false;
			var url = "signalexoutput!LoadJsonBusiness.action?itemid="+ itemid;
			$.post(url, function(data) {
				$('#exList-1').datagrid("loadData",data);
			});
		}
	}
	
	/*function tt2Edit() {
		var row = $('#tt2').datagrid('getSelected');
		if (row) {
			var itemid = row.itemid;
			document.getElementById("itemid2").value = itemid;
			if (row.available == 1)
				document.getElementById("available2").checked = true;
			else
				document.getElementById("available2").checked = false;
			var url = "signalexoutput!LoadJsonBusiness.action?itemid="+ itemid;
			$.post(url, function(data) {
				$('#tt2-1').datagrid("loadData",data);
			});
		}
	}*/
	
	
	function sendInfo(){  
	    var jsonObjects; 
        var postPbjects;
        var url = 'communication!WriteExpand.action?SIGID='+SIGID;
        var params = {
            jsonObjects: postPbjects
        };
        $.post(url, params,function (data) {             	
			var result = (data.success=="ok"?"写入信号机成功":"写入信号机失败");
			alert(result);
        });
	}
</script>
</html>