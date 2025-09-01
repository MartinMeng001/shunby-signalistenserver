<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="gb2312"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<%
	String path = request.getContextPath();
	session.setAttribute("moduleName", "module.analysis");	
%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
	<head>
		<title>交通流</title>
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
		<link rel="stylesheet" href="../../../CSS/PublicUI.css"
			type="text/css"></link>
		<link rel="stylesheet" href="../../../CSS/css3buttons.css"
			type="text/css"></link>
		<link rel="stylesheet" href="../../../CSS/ListPageStyle.css"
			type="text/css" />
		<link rel="stylesheet" href="../../../CSS/stylesheets/css3buttonsedit.css"
			type="text/css"></link>	
	    	<link rel="stylesheet" href="../../../jqueryui/themes/base/jquery.ui.all.css" />
		<script type="text/javascript"
			src="../../../jeasyui/jquery-1.8.0.min.js"></script>
		<script type="text/javascript"
			src="../../../jeasyui/jquery.easyui.min.js"></script>	
	  	<script src="../../../js/common.js" type="text/javascript"></script>    
		<script type="text/javascript" src="../../../jqueryui/external/jquery.bgiframe-2.1.2.js"></script>
		<script type="text/javascript" src="../../../jqueryui/ui/jquery.ui.core.js"></script>
		<script type="text/javascript" src="../../../jqueryui/ui/jquery.ui.widget.js"></script>
		<script type="text/javascript" src="../../../jqueryui/ui/jquery.ui.mouse.js"></script>
		<script type="text/javascript" src="../../../jqueryui/ui/jquery.ui.draggable.js"></script>
		<script type="text/javascript" src="../../../jqueryui/ui/jquery.ui.position.js"></script>
		<script type="text/javascript" src="../../../jqueryui/ui/jquery.ui.resizable.js"></script>
		<script type="text/javascript" src="../../../jqueryui/ui/jquery.ui.dialog.js"></script>	
		<script type="text/javascript" src="../../../jeasyui/locale/easyui-lang-zh_CN.js"></script>
		
	 <script type="text/javascript">
		$(function () { 
		 	$("#container").height($(window).height()-60);
		 	$("#dtStart").datebox({
				formatter:formatD,
				 editable:false,
				 width:128
			});
			$("#dtEnd").datebox({
				formatter:formatD,
				 editable:false,
				 width:128
			});
		});
		//应 提出 公共 方法  设置 日期格式
		function formatD(date){
				return date.getFullYear()+"-"+(date.getMonth()+1)+"-"+date.getDate();
			}		
		//开始时间和结束时间比较大小
		function DateCompare() {

			var datevalue1 = $("#dtStart").datebox("getValue");
			var datevalue2 = $("#dtEnd").datebox("getValue");

			if (datevalue1 == "") {
				alert("请输入开始时间。");
				return false;
			}
			if (datevalue2 == "") {
				alert("请输入结束时间。");
				return false;
			}
			if (datevalue1 != "" && datevalue2 != "")//如果开始时间和终止时间均不为空，才进行时间比较
			{
				if (Date.parse(datevalue1) > Date.parse(datevalue2)) {
					alert("开始时间不能大于结束时间。");
					return false;
				}
				return true;
			}
		}
		
		

 

		
	</script>

	<style type="text/css">
		#container
		{
			position: relative;
			overflow: auto;
			width: 500px;
			height: 800px;
			background: #fafafa;
			border: 1px solid #ccc;
		}
		.parentdiv
		{
			width: 300px;
			height: 300px;
			float: left;
			border: 1px solid #D3D3D3;
			background-color: #f2f2f2;
			margin: 4px;
		}
		.topdiv
		{
			width: 300px;
			height: 300px;
			float: left;
			border: 1px solid #D3D3D3;
			background-color: #f2f2f2;
			margin: 4px;
		}
		.childdiv
		{
			width: 290px;
			height: 200px;
			border: 1px solid #D3D3D3;
			background-color: #FFFFFF;
			margin: 4px;
		}
		.dialog
		{
		}
	</style>
	</head>
	<body>
	<div id="WinDiv" class="giswindow" title="交通流明细" style="width: 997px; vertical-align: top;">	
			<div class="gisTitle">
				&nbsp; 分析统计--&gt;交通流明细
			</div>
			<img alt="" src="../../../Image/right-close.png"
				style="float: right; cursor: pointer;" onclick="CloseWinAndFooter('analysishistory');"/>
			<div style="clear: both;"></div>
			
			
		<div  id="winpage" class="contentarea" style="width:995px">
			<table cellpadding="0" cellspacing="0" border="0" class="listtable" style="width:995px">
			<tr>
				<td class="operatelistarea" style="width:995px">
					<div class="operatebutton">
						<table border="0"  cellpadding="0" cellspacing="0" style="margin: 4px;">
							<tr>
								<td style="width: 100px;">
									选择信号机：
								</td>
								<td style="width: 130px;">
									 <select style="width:128px; height:20px" id="selSignal" name="selSignal"  >	
			      
								       </select>
								</td>
								<td style="width: 70px;">									
								</td>								
								<td>
									查询时间 ：
								</td>
								<td style="width: 130px;">
									<input id="dtStart" type="text" class="easyui-datebox"   />
								</td>
								<td style="width: 15px;" align="center">-</td>
								<td style="width: 130px;">
									<input id="dtEnd" type="text" class="easyui-datebox"   editable="false"/>
								</td>
								<td style="width: 190px;">	
									&nbsp;								
								</td>	
								<td align="right" style="width: 150px;">
									<a href="javascript:query(1,20)" class="button"><span class="Query icon"></span>查&nbsp;&nbsp;询</a>
									<a href="javascript:xlsexport()" class="button" ><span class="book icon"></span>导&nbsp;&nbsp;出</a>
									<span id="c" ><a href=""></a></span>
								</td>								
							</tr>							
						</table>
					</div>					
				</td>
			</tr>
			<tr>
				<td class="workspace">
					<div id="container" style="width: 995px;">
						<div id="dialog" class="dialog" title="Basic dialog">
						<table id="tt2"></table>
						</div>
					</div>
				</td>
			</tr>
		</table>
		</div> 
		</div>
	</body>
	<script type="text/javascript">

	$(function(){
		$("#winpage").height($(document).height() - 35);
		$("#tt2").height($(document).height() - 78);
	    SignalBind();
		load2();
	});
	
	function SignalBind(){  	
		var selSignal = document.getElementById("selSignal");
		$.post("Signal!LoadSignalSelect.action",function(data){ 
           	for(var i=0;i<data.rows.length;i++){
                  selSignal.options.add(new Option(data.rows[i].name, data.rows[i].id));
              	}
	     	$('#selSignal').combobox({	
				multiple:true
			});		
		})
	}
	
	function load2() {	  
		$('#tt2').datagrid( {
				width : 995,
				columns : [ [ 
				{
					field : 'name',
					title : '检测路口',
					width : 150,
					align:'left'
				},
				    {
					field : 'time',
					title : '检测时间',
					width : 150,
					align:'left'
				}, {
					field : 'direction',
					title : '方向',
					align:'center',
					width : 150,
			        formatter:function (val,row)
					{
						if(val==1) { return '<span>北</span>'; }
						if(val==2) {  return '<span>东北</span>';}
						if(val==4){return '<span>东</span>';}
						if(val==5){ return '<span>东南</span>';}
						if(val==7){return '<span>南</span>';}
						if(val==8) { return '<span>西南</span>'; }
						if(val=='A') {return '<span>西</span>';}
						if(val=='B')  { return '<span>西北</span>';}
					  
					  return '北';
					}
	  
				}, {
					field : 'speed',
					title : '速度(公里/小时)',
					width : 150,
					align:'right'
				}, {
					field : 'occupancy',
					title : '占有率(%)',
					width : 150,
					align:'right'
				}, {
					field : 'density',
					title : '交通密度(%)',
					width : 150,
					align:'right'
				}, {
					field : 'flow',
					title : '流量(辆/小时)',
					width : 150,
					align:'right'
				} ] ],				
				fitColumns : true,
				rownumbers : true,
				singleSelect:true, 
				pagination:true,  
                pageSize:20

			});
			
		     	$('#tt2').datagrid('getPager').pagination({  
			        pageSize: 20,//每页显示的记录条数，默认为10  
			        beforePageText: '第',//页数文本框前显示的汉字  
			        afterPageText: '页    共 {pages} 页',  
			        displayMsg: '当前显示 {from} - {to} 条记录   共 {total} 条记录',
			        onSelectPage:function(pageNumber,pageSize){   
			             query(pageNumber,pageSize);
			        }   
			    });
			 	
	}
	function query(page,rows)
	{
 		var fromdate = $("#dtStart").datebox("getValue");
		var enddate = $("#dtEnd").datebox("getValue");
		var sigid =  $('#selSignal').combobox('getValues');
		if(sigid=="")
		{ alert("请选择信号机");
		}else if(DateCompare()==true)
	    {
			var url = 'detectiondata!LoadJsonList.action?page='+page+'&rows='+rows;
			
			var params = {
				sigids : new String(sigid),
				fromdate : fromdate,
				todate: enddate
			};
		     
			$.post(url, params, function(data) {
				$('#tt2').datagrid("loadData", data);
				//$('#tt2').datagrid({loadFilter:pagerFilter}).datagrid('loadData', getData(data)); 			    
			});	
		}
	}
	
	function xlsexport()
	{
	
	   var fromdate = $("#dtStart").datebox("getValue");
		var enddate = $("#dtEnd").datebox("getValue");
		var sigid =  $('#selSignal').combobox('getValues');
		if(sigid=="")
		{ alert("请选择信号机");
		}else if(DateCompare()==true)
	    {
		var url = 'exportTrifficFlowCSVFile.action?sigids='+sigid+'&fromdate='+fromdate+'&todate='+enddate;
		
			document.getElementById("c").innerHTML="<a href="+url+" id='clink'></a>";
			
			var a = document.getElementsByTagName("a")[2];  
		      if(a.click){  
		        a.click();  
		      } else{  
		        var event = document.createEvent("MouseEvents");  
		        event.initEvent("click",true,true);  
		        a.dispatchEvent(event);  
		      } 
			}
	}
	
	/*function getData(data){ 
            var nrows = [];  
            for(var i=0; i<data.rows.length; i++){  
                nrows.push({  
                    name: data.rows[i].name,  
                    time: data.rows[i].time, 
                    direction: data.rows[i].direction,
                    speed: data.rows[i].speed,  
                    occupancy: data.rows[i].occupancy,  
                    density: data.rows[i].density,  
                    flow: data.rows[i].flow  
                });  
            }  
            return nrows;  
        }  
          
        function pagerFilter(data){  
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