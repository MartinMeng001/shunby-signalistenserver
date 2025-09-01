<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<%
String path = request.getContextPath();
session.setAttribute("moduleName", "module.user.log");
%>
<%@page import="com.smp.common.constant.*"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
	<head>
		<title>系统日志管理</title>
		<meta http-equiv="pragma" content="no-cache">
		<meta http-equiv="cache-control" content="no-cache">
		<meta http-equiv="expires" content="0">
		<link rel="stylesheet" href="../../jeasyui/thems/gray/easyui.css"
			type="text/css"></link>
		<link rel="stylesheet" href="../../jeasyui/thems/icon.css"
			type="text/css"></link>
		<link rel="stylesheet" href="../../CSS/jeasyui.css" type="text/css"></link>
		<link rel="stylesheet" href="../../CSS/Common.css" type="text/css"></link>
		<link rel="stylesheet"
			href="../../CSS/stylesheets/css3buttonslist.css" type="text/css"></link>
		<link rel="stylesheet" href="../../CSS/PublicUI.css" type="text/css"></link>
		<link rel="stylesheet" href="../../CSS/ListPageStyle.css"
			type="text/css" />
		<script type="text/javascript" src="../../jeasyui/jquery-1.7.2.min.js"></script>
		<script type="text/javascript"
			src="../../jeasyui/jquery.easyui.min.js"></script>
		<script type="text/javascript"
			src="../../jeasyui/datagrid-scrollview.js"></script>
		<SCRIPT src="../../js/common.js" type="text/javascript"></SCRIPT>


		<style type="text/css">
body,html {
	margin: 0;
	padding: 0;
}

.datagrid-header-rownumber,.datagrid-cell-rownumber {
	width: 40px;
}
</style>
	</head>
	<body style="margin: 0; padding: 0;">
		<div id="WinDiv" class="giswindow" title="系统日志"
			style="width: 1000px; vertical-align: top;">
			<div
				style="height: 20px; line-height: 20px; text-align: left; font-size: 12px; font-weight: bold; widht: 300px; float: left;">
				系统日志
			</div>
			<img alt="" src="../../Image/right-close.png"
				style="float: right; cursor: pointer;" onclick="CloseWinAndFooter('log');" />
			<div style="clear: both;"></div>
			<div id="winpage" class="alldiv">
				<table cellpadding="0" cellspacing="0" border="0"
					style="width: 100%;">
					<tr valign="top">
						<td>
							<div>
								<table style="width: 780px;" border="0" cellpadding="0"
									cellspacing="0">
									<tr style="height:30px;">
										<td>
											<input type=radio name=eventType value="A" checked>
											登录日志
											<input type=radio name=eventType value="B">
											操作日志
											<input type=radio name=eventType value="C">
											错误日志
											<input type=radio name=eventType value="D">
											产品注册日志
										</td>
									</tr>
									<tr>
										<td class="emptyRowHeight"></td>
									</tr>
									<tr>
										<td>
											<table id="tbLog" style="border: 1px solid #D3D3D3;" cellpadding="0"
								cellspacing="0"></table>
										</td>
									</tr>
									<tr style="height:160px;">
										<td style="padding-top:10px" valign="top">
											
											<div style="padding:4">详细记录</div>
											<textarea id="eventDetail" name="eventDetail" class="textArea" style="height:127px;resize:none;"></textarea>
										</td>
									</tr>
								</table>
							</div>
						</td>
						<td class="operatearea" style="width: 150px;">
							<table style="width: 141px;" border="0" cellpadding="0"
								cellspacing="0">
								<tr>
									<td valign="top">
										<div class="operatetitle">
											系统日志管理操作
										</div>
										<br />
										<a href="javascript:Del()" class="button"><span
											class="Del icon"></span>日志删除</a>
									</td>
								</tr>
							</table>
						</td>
					</tr>
				</table>
			</div>
		</div>
	</body>

	<script type="text/javascript">
	$(function(){
	
		$("#tbLog").height($(document).height() - 235);
		
		LoadData();			
		$("input[name='eventType']").change(function(){
			LoadData();
		});          
       });   
	</script>
	<script type="text/javascript">	   
	function Del() {
		$.getJSON("logList!getLogByType.action",function(data) {
						//if(!data.EVENTDEL) alert("对不起，您没有此权限，请联系管理员！");
						//else 
						//{
							var row = $('#tbLog').datagrid('getSelected');
							if (row) {
								$.messager.confirm('信息', '您确定永久删除该日志吗?', function(r) {
									if (r) {//alert("-------"+row.ID);
										DelData(row.ID);//del
										$('#eventDetail').val("");
									}
								});
							} else {
								alert('请选择要删除的数据。');
							}
					  //}
					});
	}
	  
            function DelData(ID)
            {
                var url = 'DelLog.action';
                var params = {
                            ID:ID
	            
                       };
               $.post(url, params,LoadData, 'json');
               //$('#tbLog').datagrid({loadFilter:pagerFilter}).datagrid('loadData', getData(data)); 
            } 
            
            function LoadData()
            {  
	              $('#tbLog').datagrid({   
	                 title:'系统日志',//表格标题    
	                 nowrap: true,//是否只显示一行，即文本过多是否省略部分。   
	                 striped: true,
	                 width:848,
	                 url:'logList!getLogByType.action',
                     queryParams :{
					Type:$("input[name='eventType']:checked").val()
				   },  
				    pageList: [20, 30, 50 ],	                 
					loadMsg:'数据加载中......',               
	                sortName: 'EventTime',   
	                sortOrder: 'desc',   
	                idField:'ID',  
	                onClickRow: function() { 
		                var selected = $('#tbLog').datagrid('getSelected');
		                if (selected){ 
		                	document.getElementById("eventDetail").value=selected.EventDetail;
	                 }} ,                        
	                
	                columns:[[    
	                    {field:'EventType',title:'类型',width:100,sortable:true},   
	                    {field:'EventTime',title:'日期时间',width:160,sortable:true},
	                    {field:'EventID',title:'事件编号',width:100,sortable:true},   
	                    {field:'EventUser',title:'发起人',width:100,sortable:true},  
	                    {field:'EventSource',title:'发起源',width:120,sortable:true,hidden:true},   
	                    {field:'EventBussiness',title:'操作',width:120,sortable:true,hidden:true},   
	                    {field:'UserIP',title:'用户IP',width:120,sortable:true}    
	                ]],  
	                fitColumns:false, 
	                pagination:true, //包含分页   
	                rownumbers:true,   
	                singleSelect:true,
                	pageSize:20
	            });     
	            
	         	$('#tbLog').datagrid('getPager').pagination({  
			        pageSize: 20,//每页显示的记录条数，默认为10  
			        beforePageText: '第',//页数文本框前显示的汉字  
			        afterPageText: '页    共 {pages} 页',  
			        displayMsg: '当前显示 {from} - {to} 条记录   共 {total} 条记录'
			    });
            }       
            
           /* function GetDataByURL(){
            	 var url = 'logList!getLogByType.action';
			
				var queryParams = {
					Type:$("input[name='eventType']:checked").val()
				};
				
				$.post(url, queryParams, function(data) {
				
					$('#tbLog').datagrid("loadData", data);
					//$('#tbLog').datagrid({loadFilter:pagerFilter}).datagrid('loadData', getData(data)); 			    
				});	   
            }*/
            
           /*function getData(data){ 
            var nrows = [];  
            for(var i=0; i<data.rows.length; i++){  
                nrows.push({  
                    EventType: data.rows[i].EventType,  
                    EventTime: data.rows[i].EventTime, 
                    EventID: data.rows[i].EventID,
                    EventUser: data.rows[i].EventUser,  
                    EventSource: data.rows[i].EventSource,  
                    EventBussiness: data.rows[i].EventBussiness,  
                    UserIP: data.rows[i].UserIP  
                });  
            }  
            return nrows;  
        }  */
          
        /*function pagerFilter(data){  
            if (typeof data.length == 'number' && typeof data.splice == 'function'){    // is array  
                data = {  
                    total: data.length,  
                    rows: data  
                }  
            }  
            var dg = $(this);  
            var opts = dg.datagrid('options');  
            var pager = dg.datagrid('getPager');  
            pager.pagination({  
           		pageSize: opts.pageSize,//每页显示的记录条数，默认为10         
		        beforePageText: '第',//页数文本框前显示的汉字  
		        afterPageText: '页    共 {pages} 页',  
		        displayMsg: '当前显示 {from} - {to} 条记录   共 {total} 条记录', 
                onSelectPage:function(pageNum, pageSize){  
                    opts.pageNumber = pageNum;  
                    opts.pageSize = pageSize;  
                    pager.pagination('refresh',{  
                        pageNumber:pageNum,  
                        pageSize:pageSize 
                    });  
                    dg.datagrid('loadData',data);  
                }  
            });  
            if (!data.originalRows){  
                data.originalRows = (data.rows); 
            }  
            var start = (opts.pageNumber-1)*parseInt(opts.pageSize);  
            var end = start + parseInt(opts.pageSize);  
            data.rows = (data.originalRows.slice(start, end));  
            return data;  
        }  */
	</script>
</html>