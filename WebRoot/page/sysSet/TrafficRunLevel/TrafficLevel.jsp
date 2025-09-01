<%@ page language="java" import="java.util.*;" pageEncoding="utf-8"%>
<%@ taglib prefix="s" uri="/struts-tags" %>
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
		<title>道路级别</title>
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
		<link rel="stylesheet" href="../../../CSS/stylesheets/css3buttons.css"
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
	</head>

	<body style="margin: 0; padding: 0;">
		<div id="WinDiv" class="giswindow" title="拥堵级别设置"
			style="width: 1000px; vertical-align: top;">
			<div class="gisTitle">
				道路拥堵级别设置
			</div>
			<img alt="" src="../../../Image/right-close.png"
				style="float: right; cursor: pointer;" onclick="CloseWinAndFooter('crowd');"/>
			<div style="clear: both;"></div>
			<div id="winpage" class="alldiv">
				<table id ="tb_trafficlevel" >
				</table>
				<div class="bottomButton">
					<a href="javascript:save()" class="button" style="width: 70px;"><span
						class="book icon"></span>保&nbsp;&nbsp;存</a>
					<a href="#" class="button" style="width: 70px;"><span class="cross icon"></span>取&nbsp;&nbsp;消</a>
				</div>
				<div id="colorpane"
					style="Z-INDEX: 999; position: absolute; display: none;"></div>
			</div>
		</div>
	</body>
	
	<script type="text/javascript"><!--
	$(function() {
		$("#winpage").height($(document).height() - 35);
		createtable();
		loaddata();
	});

	function createtable(){
		var lastIndex;
		
		$('#tb_trafficlevel').datagrid({
			fitColumns:true,
			rownumbers:true,
			singleSelect:true,
			height:500,
			columns:[[
					{
		            	field:'roadid',
		            	title:'ID',
		            	width:80,
		            	hidden:true
		            },{
		            	field:'roadname',
		            	title:'道路类型',
		            	width:80
		            },{
		            	field:'runlevel',
		            	title:'拥堵级别',
		            	width:120
		            },{
		            	field:'min',
		            	title:'拥堵级别的最小平均行驶速度km/h',
		            	width:80,
		            	editor:{
		            		type:'numberbox'
		            	}
		            },{
		            	field:'max',
		            	title:'拥堵级别的最大平均行驶速度km/h',
		            	width:80,
		            	editor:{
		            		type:'numberbox'
		            	}
		            }
	        ]],
			//toolbar: [{
	      	// 	iconCls: 'icon-save',
		  	// 	handler: function(){
		  	// 	    SetNextLevelValue();
			//  	 	$('#tb_trafficlevel').datagrid('acceptChanges');
			//  	 	mergecell();
		  	// 	}
		    //},'-',{
	      	// 	iconCls: 'icon-undo',
		  	// 	handler: function(){$('#tb_trafficlevel').datagrid('rejectChanges');mergecell();}
		   //	}],
		   	onClickRow: function(rowIndex, rowData){
	          	$('#tb_trafficlevel').datagrid('endEdit', lastIndex);
     			$('#tb_trafficlevel').datagrid('beginEdit', rowIndex);
     			//if (rowIndex!=0&&rowIndex!=5&&rowIndex!=10){
 	    			//var min = $('#tb_trafficlevel').datagrid('getEditor',{index:rowIndex,field:'min'});
 	    			//var rows = $('#tb_trafficlevel').datagrid('getRows');
 	    			//alert(rows[rowIndex-1].max);
     				//$(min.target).numberbox('setValue', rows[rowIndex-1].max);
     			//}
	          	lastIndex = rowIndex;
	          	SetNextLevelValue();
	          	mergecell();
	        }/*,
	        onAfterEdit:function (rowIndex, rowData){
		   		if (rowData.min>rowData.max){
		   			alert('最小值不能大于最大值！');
		   			alert(lastIndex);
		   			setTimeout("$('#tb_trafficlevel').datagrid('endEdit', lastIndex);",500);
		   			$('#tb_trafficlevel').datagrid('selectRow', rowIndex);
		   			$('#tb_trafficlevel').datagrid('beginEdit', rowIndex);
		   			lastIndex = rowIndex;
		   		}
		   		mergecell();
	        }*/
		});
	}	
	
	function loaddata() {
    	$.post("trafficlevel!Read.action",
			function (data) {
				$('#tb_trafficlevel').datagrid("loadData", data);
				mergecell();
		});
    }
    
    function mergecell(){
    	var merges = [{  
	                index: 0,  
	                rowspan: 5  
           		},{  
	                index: 5,  
	                rowspan: 5  
            	},{  
	                index: 10,  
	                rowspan: 5  
            	}];  
        for(var i=0; i<merges.length; i++){ 
            $('#tb_trafficlevel').datagrid('mergeCells',{  
            	index: merges[i].index,  
                field: 'roadname',  
                rowspan: merges[i].rowspan
                //colspan:null 
            });  
        }  
    }
    
      function SetNextLevelValue(){
        var rowspliter = 0;
        var message ="";
        var tdata = $('#tb_trafficlevel').datagrid('getData');
        for (var i = 0;i<tdata.rows.length;i++)
        {
           if (tdata.rows[i].min ==""||tdata.rows[i].max==""){
           		message = "等级区间必须非空！";
           		break;
           }
        }
        for (var i = 0;i<tdata.rows.length;i++)
        {
           if ((i>0 && i<5)||(i>5 && i<10)||(i>10 && i<15)){
           		tdata.rows[i].max = tdata.rows[i-1].min;
           }
        }
        
       // $('#tb_trafficlevel').datagrid('acceptChanges');
    }
    
    function check(){
        var rowspliter = 0;
        var message ="";
        var tdata = $('#tb_trafficlevel').datagrid('getData');
        for (var i = 0;i<tdata.rows.length;i++)
        {
           if (tdata.rows[i].min ==""||tdata.rows[i].max==""){
           		message = "等级区间必须非空！";
           		break;
           }
        }
        for (var i = 0;i<tdata.rows.length;i++)
        {
           if ((i>0 && i<5)||(i>5 && i<10)||(i>10 && i<15)){
           		tdata.rows[i].max = tdata.rows[i-1].min;
           }
        }
        
        
        rowspliter = 0;
        for (var i = 0+rowspliter;i<5+rowspliter;i++){
			if (tdata.rows[i].min >=tdata.rows[i].max){
				message = "每一个等级区间的最大值必须大于最小值！";
				break;
			}else if(i > 0+rowspliter){
				if (tdata.rows[i].max > tdata.rows[i-1].min){
					message = "等级区间的值必须递减！";
					break;
				}
			
			}
			
		}
        
        
        
        
        rowspliter = 0;
        for (var i = 0+rowspliter;i<5+rowspliter;i++){
			if (tdata.rows[i].min >=tdata.rows[i].max){
				message = "每一个等级区间的最大值必须大于最小值！";
				break;
			}else if(i > 0+rowspliter){
				if (tdata.rows[i].max > tdata.rows[i-1].min){
					message = "等级区间的值必须递减！";
					break;
				}
			
			}
			
		}
		rowspliter = 5;
        for (var i = 0+rowspliter;i<5+rowspliter;i++){
			if (tdata.rows[i].min >=tdata.rows[i].max){
				message = "每一个等级区间的最大值必须大于最小值！";
				break;
			}else if(i > 0+rowspliter){
				if (tdata.rows[i].max > tdata.rows[i-1].min){
					message = "等级区间的值必须递减！";
					break;
				}
			
			}
			
		}
		rowspliter = 10;
        for (var i = 0+rowspliter;i<5+rowspliter;i++){
			if (tdata.rows[i].min >=tdata.rows[i].max){
				message = "每一个等级区间的最大值必须大于最小值！";
				break;
			}else if(i > 0+rowspliter){
				if (tdata.rows[i].max > tdata.rows[i-1].min){
					message = "等级区间的值必须递减！";
					break;
				}
			
			}
			
		}	    
    }
	
	function save() {
	    $('#tb_trafficlevel').datagrid('acceptChanges');
		var rowspliter = 0;
        var message ="";
        var tdata = $('#tb_trafficlevel').datagrid('getData');
         
        rowspliter = 0;
        for (var i = 0+rowspliter;i<5+rowspliter;i++){
			if (tdata.rows[i].min >=tdata.rows[i].max){
				message =message + "行" + i + "：每一个等级区间的最大值必须大于最小值！";
				break;
			}else if(i > 0+rowspliter){
				if (tdata.rows[i].max > tdata.rows[i-1].min){
					message =message + "行" + i + "：等级区间的值必须递减！";
					break;
				}
			
			}
			
		}
		rowspliter = 5;
        for (var i = 0+rowspliter;i<5+rowspliter;i++){
			if (tdata.rows[i].min >=tdata.rows[i].max){
				message = message +"行" + i + "：每一个等级区间的最大值必须大于最小值！";
				break;
			}else if(i > 0+rowspliter){
				if (tdata.rows[i].max > tdata.rows[i-1].min){
					message =message + "行" + i + "：等级区间的值必须递减！";
					break;
				}
			
			}
			
		}
		rowspliter = 10;
        for (var i = 0+rowspliter;i<5+rowspliter;i++){
			if (tdata.rows[i].min >=tdata.rows[i].max){
				message =message + "行" + i + "：每一个等级区间的最大值必须大于最小值！";
				break;
			}else if(i > 0+rowspliter){
				if (tdata.rows[i].max > tdata.rows[i-1].min){
					message = message +"行" + i + "：等级区间的值必须递减！";
					break;
				}
			
			}
			
		}	
		if (message!=""){
			alert(message);
			return;
		}
        var jsonObjects = '{"trafficlevel":' + '[';
       	for (var i = 0; i < tdata.rows.length; i++) {
        	if (i == 0) {
            	jsonObjects += '{';
            }
            else {
                jsonObjects += ',{';
            }
            var seq = i+1;
            jsonObjects += '"roadid":"' + tdata.rows[i].roadid + '",';
            jsonObjects += '"roadname":"' + tdata.rows[i].roadname + '",';
            jsonObjects += '"runlevel":"' + tdata.rows[i].runlevel + '",';
            jsonObjects += '"max":"' + tdata.rows[i].max + '",';
            jsonObjects += '"min":"' + tdata.rows[i].min + '"';
            jsonObjects += '}';
        }
        jsonObjects += ']}';
        var url = 'trafficlevel!Write.action';
        var params = {
            jsonObjects:jsonObjects
        };
        $.post(url, params);
        alert('保存成功！');
        setTimeout("loaddata();",500);
	}
--></script>
</html>
