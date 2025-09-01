<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<%
	String path = request.getContextPath();
%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
	<head>
		<title></title>
	</head>
	<body>
	<div style="background:white">
		<div style="width: 970px; height: 480px;padding:20px">
			<a class="button"  href="javascript:openSelect()" style="width:100px;valign:left;">
			<span class="CallSpecialplan icon"></span>选择特殊时段</a>
			<div class="emptyRowHeight"></div>
			<table id="ttdayplan" title="特殊时段调度表"
				style="width: 970px; height: 460px;"></table>
		</div>
		
		<div class="bottomButton">
        <div style="float: left;">
            <a href="javascript:save()" class="button" style="width: 70px;"><span
                class="book icon"></span>保&nbsp;&nbsp;存</a> 
        </div>
        <div style="float: left;padding-left:25px;">
			<img src="../../../Image/groupLine.png" alt=""/>
		</div>
		<div style="float: left;margin-left:-15px">
            <a href="javascript:read()" class="button" style="width: 70px;"><span class="ReadSignal icon">
            </span>读&nbsp;&nbsp;取</a> <a href="javascript:write()" class="button" style="width: 70px;">
                <span class="CallSend icon"></span>下&nbsp;&nbsp;发</a>
        </div>
    </div>

							
		</div>
		<div id="winSelect">
		</div>
		</div>
	</body>
	<script type="text/javascript">
	var sigid=<%=request.getParameter("SIGID")%>;
		$(function(){ 
		   
			GetForselectdata();
		   
		}); 
	var emptyIndex=0;
	function openSelect()
	{	
	    schemes = $('#ttdayplan').datagrid('getRows');
		for ( var i = 0; i < schemes.length; i++) {
			if (schemes[i].startmonth===""){
			    emptyIndex =i;
			    break;
			    }
		}
		openWin('#winSelect', '选择特殊时段', 800, 500, '../../Control/SignalControl/SepcialSelect.jsp');					
	}
	
	function write(){
        var url = 'communication!WriteSpecialSchdule.action?SIGID='+sigid;
        $.post(url, function (data) {
			if (data.success=="ok"){
            	alert('写入信号机特殊时段调度成功！');
            }else{
				alert('写入信号机特殊时段调度失败！');	            
            }
        });
	}
	
	function read(){

        var url = 'communication!ReadSpecialSchdule.action?SIGID='+sigid;     
        $.post(url, function (data) {
            if (data.success=="ok"){
            	alert('读取信号机特殊时段调度成功！');
            }else{
				alert('读取信号机特殊时段调度失败！');	            
            }
        });
  
	}
	function SetDayplan(index,filedname,value)
	{
	   
	    $('#ttdayplan').datagrid('beginEdit', index);	
	    var ed1 = $('#ttdayplan').datagrid('getEditor', {
														index : index,
														field : filedname
		 });
		$(ed1.target).numberbox('setValue',value)
		$('#ttdayplan').datagrid('getRows')[index][filedname] = $(
									'getValue');
	    $('#ttdayplan').datagrid('acceptChanges');
	}
	function setNotEdit(index,filedname,value)
	{
	   $('#ttdayplan').datagrid('getRows')[index][filedname]=value;
	}
	function load() {
		var url = "Signalperiodschedule!LoadJsonList.action?SIGID=" + sigid;
		$.post(url, function(data) {
			$('#ttdayplan').datagrid("loadData", data);
		});

	}

	function save() {
		var tdata = $('#ttdayplan').datagrid('getData');

		var jsonObjects = '{"schedule":[';
		for ( var i = 0; i < tdata.rows.length; i++) {
			var index = i+1;
			if (i == 0) {
				jsonObjects += '{';
			} else {
				jsonObjects += ',{';
			}
			
			tdata.rows[i].startsecond="00";
			tdata.rows[i].endsecond="00";
						
			if (tdata.rows[i].available==1){
				if (tdata.rows[i].startmonth==""||tdata.rows[i].startday==""||tdata.rows[i].starthour==""||tdata.rows[i].startminute==""||tdata.rows[i].startsecond==""){
					if (tdata.rows[i].endmonth==""||tdata.rows[i].endday==""||tdata.rows[i].endhour==""||tdata.rows[i].endminute==""||tdata.rows[i].endsecond==""||tdata.rows[i].schemeid==""){
						alert("第"+index+"行数据不能为空！");
						return;
					}
				}
			}
			
			jsonObjects += '"itemid":"' + tdata.rows[i].itemid + '",';
			jsonObjects += '"available":"' + tdata.rows[i].available + '",';
			jsonObjects += '"name":"' + tdata.rows[i].name + '",';
			jsonObjects += '"startmonth":"' + tdata.rows[i].startmonth + '",';
			jsonObjects += '"startday":"' + tdata.rows[i].startday + '",';
			jsonObjects += '"starthour":"' + tdata.rows[i].starthour + '",';
			jsonObjects += '"startminute":"' + tdata.rows[i].startminute + '",';
			jsonObjects += '"startsecond":"' + tdata.rows[i].startsecond + '",';
			jsonObjects += '"endmonth":"' + tdata.rows[i].endmonth + '",';
			jsonObjects += '"endday":"' + tdata.rows[i].endday + '",';
			jsonObjects += '"endhour":"' + tdata.rows[i].endhour + '",';
			jsonObjects += '"endminute":"' + tdata.rows[i].endminute + '",';
			jsonObjects += '"endsecond":"' + tdata.rows[i].endsecond + '",';
			jsonObjects += '"schemeid":"' + tdata.rows[i].schemeid + '"';
			jsonObjects += '}';

		}
		jsonObjects += ']}';

		//alert(jsonObjects);
		var url = 'Signalperiodschedule!Update.action?SIGID=' + sigid;
		var params = {
			jsonObjects : jsonObjects

		};

		$.post(url, params,function(){
	
		});
		
		
		WinClose();

	}

	var schemes;
	function GetForselectdata() {
		$.post("Signalscheme!selectscheme.action?SIGID=" + sigid,
				function(data) {
					schemes = data.rows;
					CreateTable();
					load();
				});
	}

	function schemeFormatter(value) {
		schemes = $('#ttdayplan').datagrid('getRows');
		for ( var i = 0; i < schemes.length; i++) {
			if (schemes[i].id == value)
				return schemes[i].name;
		}
		return value;
	}
	function ableFormatter(value){
		var s;
       	if(value=='1') {
			s ='<img src="../../../Image/Enable32.png" height="24px" width="24px" />';
        } else {
           s ='<img src="../../../Image/Disable32_1.png" height="24px" width="24px" />';
        }
        return s;
     }
	function CreateTable() {
		var lastIndex;
		$('#ttdayplan')
				.datagrid(
						{
						rownumbers:true,
						singleSelect:true,
							columns : [ [ {
								field : 'itemid',
								title : 'itemid',
								rowspan : 2,
								width : 0,
								hidden : true
							}, {
								field : 'available',
								title : '激活',
								rowspan : 2,
								width : 50,
							    formatter:ableFormatter,  							            
								editor : {
									type : 'checkbox',
									options : {
										on : '1',
										off : ''
									}
								}
							}, {
								field : 'name',
								title : '名称',
								rowspan : 2,
								width : 120
							},

							{
								title : '开始时间',
								colspan : 5
							}, {
								title : '结束时间',
								colspan : 5
							}, /*{
								field : 'schemeid',
								title : 'vid',
								rowspan : 2,
								width : 40,
								hidden : true
							}, */{
								field : 'schemeid',
								title : '方案',
								rowspan : 2,
								width : 140,
								formatter : schemeFormatter,
								editor : {
									type : 'combobox',
									options : {
										valueField : 'id',
										textField : 'name',
										data : schemes
									}
								}
							} ], [ {
								field : 'startmonth',
								title : '月',
								align : 'right',
								width : 60,
								editor : {
									type : 'numberbox',
									options : {
										min : 1,
										max : 12,
										value : 1
									}
								}
							}, {
								field : 'startday',
								title : '日',
								align : 'right',
								width : 60,
								editor : {
									type : 'numberbox',
									options : {
										min : 1,
										max : 21,
										value : 1
									}
								}
							}, {
								field : 'starthour',
								title : '时',
								align : 'right',
								width : 60,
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
								width : 60,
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
								hidden:true,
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
								field : 'endmonth',
								title : '月',
								align : 'right',
								width : 60,
								editor : {
									type : 'numberbox',
									options : {
										min : 1,
										max : 12,
										value : 1
									}
								}
							}, {
								field : 'endday',
								title : '日',
								align : 'right',
								width : 60,
								editor : {
									type : 'numberbox',
									options : {
										min : 1,
										max : 21,
										value : 1
									}
								}
							}, {
								field : 'endhour',
								title : '时',
								align : 'right',
								width : 60,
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
								width : 60,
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
								hidden:true,
								editor : {
									type : 'numberbox',
									options : {
										min : 0,
										max : 60,
										value : 0
									}
								}
							},

							] ],
							toolbar : [
									{

										iconCls : 'icon-save',
										handler : function() {

											var ed2 = $('#ttdayplan').datagrid(
													'getEditor', {
														index : lastIndex,
														field : 'schemeid'
													});
											$('#ttdayplan').datagrid('getRows')[lastIndex]['schemeid'] = $(
													ed2.target).combobox(
													'getValue');

											$('#ttdayplan').datagrid(
													'acceptChanges');
										}
									},
									'-',
									{

										iconCls : 'icon-undo',
										handler : function() {
											$('#ttdayplan').datagrid(
													'rejectChanges');
										}
									} ],
							onBeforeLoad : function() {
								$(this).datagrid('rejectChanges');
							},
							onClickRow : function(rowIndex) {
								
								if (lastIndex != rowIndex) {
									$('#ttdayplan').datagrid('endEdit',
											lastIndex);
									if (rowIndex!=0){
										var rows = $('#ttdayplan').datagrid('getRows');
										if (rows[rowIndex-1].available!=1){
											alert("前面数据未激活，请检查！");
											return;
										}
									}  
									$('#ttdayplan').datagrid('beginEdit',
											rowIndex);
								}
								lastIndex = rowIndex;
							}
						});

	}
	function WinClose(){
    	$('#winEdit').window('close');
    }
    
    
	function readInfo(){
	/*
	   $.post("Signalscheme!selectscheme.action?SIGID=" + sigid,
				function(data) {
					schemes = data.rows;
					CreateTable();
				});
		var url = "Signalperiodschedule!LoadJsonList.action?SIGID=" + sigid;
		//alert(url);
		$.post(url, function(data) {
			$('#ttdayplan').datagrid("loadData", data);
		});
		*/
	}
	function sendInfo(){
	/*
	   var tdata = $('#ttdayplan').datagrid('getData');

		var jsonObjects = '{"schedule":[';
		for ( var i = 0; i < tdata.rows.length; i++) {
			if (i == 0) {
				jsonObjects += '{';
			} else {
				jsonObjects += ',{';
			}
			jsonObjects += '"itemid":"' + tdata.rows[i].itemid + '",';
			jsonObjects += '"available":"' + tdata.rows[i].available + '",';
			jsonObjects += '"name":"' + tdata.rows[i].name + '",';
			jsonObjects += '"startmonth":"' + tdata.rows[i].startmonth + '",';
			jsonObjects += '"startday":"' + tdata.rows[i].startday + '",';
			jsonObjects += '"starthour":"' + tdata.rows[i].starthour + '",';
			jsonObjects += '"startminute":"' + tdata.rows[i].startminute + '",';
			jsonObjects += '"startsecond":"' + tdata.rows[i].startsecond + '",';
			jsonObjects += '"endmonth":"' + tdata.rows[i].endmonth + '",';
			jsonObjects += '"endday":"' + tdata.rows[i].endday + '",';
			jsonObjects += '"endhour":"' + tdata.rows[i].endhour + '",';
			jsonObjects += '"endminute":"' + tdata.rows[i].endminute + '",';
			jsonObjects += '"endsecond":"' + tdata.rows[i].endsecond + '",';
			jsonObjects += '"schemeid":"' + tdata.rows[i].schemeid + '"';
			jsonObjects += '}';
		}
		jsonObjects += ']}';
		//alert(jsonObjects);
		var url = 'Signalperiodschedule!Update.action?SIGID=' + sigid;
		var params = {
			jsonObjects : jsonObjects
		};
		$.post(url, params);
		*/
	}
</script>
</html>
