<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>

<%
	String path = request.getContextPath();
	session.setAttribute("moduleName", "module.control");
	String basePath = request.getScheme() + "://"
			+ request.getServerName() + ":" + request.getServerPort()
			+ path + "/";
%>

<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
	<head>
		<title>信号机方案库</title>
		<link rel="stylesheet" href="../../../jeasyui/thems/gray/easyui.css"
			type="text/css"></link>
		<link rel="stylesheet" href="../../../jeasyui/thems/icon.css"
			type="text/css"></link>
		<link rel="stylesheet" href="../../../CSS/jeasyui.css" type="text/css"></link>
		<link rel="stylesheet" href="../../../CSS/Common.css" type="text/css"></link>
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

		<SCRIPT src="../../../js/common.js"  type="text/javascript"></SCRIPT>	
		<script type="text/javascript">
		
    var operatingState="";
    var senderid;
    
	function LoaddataPhase() {	
			$('#treett2').treegrid({
				title:'相位相序库',
				width:700,
				height:$(document).height() - 105,
				rownumbers: true,
				animate:true,
				//collapsible:true,
				fitColumns:true,
				idField:'id',
				treeField:'name',
				showFooter:true,				
				columns:[[
				    {field:'id',title:'ID',width:100,hidden:true},
				    {field:'_parentId',title:'_parentId',hidden:true},
	                {title:'相位相序名称',field:'name',width:100},
					{field:'strategytitle',title:'策略标题',width:80,iconCls:'icon-ok'},
				]]
	
			});	
		var url = 'stagetablelab!LoadJsonList.action';
		var params = {
		};
		$.post(url, params, function(data) {
			$('#treett2').treegrid("loadData", data);			
		});

	}
	
	function LoaddataScheme()
	{
		$('#treett3').treegrid({
				title:'信号机方案库',
				width:700,
				height:$(document).height() - 105,
				rownumbers: true,
				animate:true,
				singleSelect:true,
				//collapsible:true,
				fitColumns:true,
				idField:'id',
				treeField:'name',
				showFooter:true,				
				columns:[[
				    {field:'id',title:'ID',width:100,hidden:true}, 
	                {title:'信号机方案名称',field:'name',width:100},
					{field:'strategytitle',title:'策略标题',width:80}
				
					//{field:'controlmode',title:'控制模式',width:80},
					//{field:'shape',title:'形状',width:80}
				]]
				
			});
	   var url = 'signalschemelab!LoadJsonList.action';
		var params = {};
		$.post(url, params, function(data) {
			$('#treett3').treegrid("loadData", data);
			
		});	
	}
	
	function add() {

		var tab = $('#labdiv').tabs('getSelected'); 
    	var index = $('#labdiv').tabs('getTabIndex', tab); 
    	
    	 
    	if(index==0)
    	{
    	   openWin('#winEdit', '相位相序库 ', 750, 500, 'Signalphaselab.jsp?LABID=-1&type=add');	
    	   LoaddataPhase();	
    	}
    	if(index==1)
    	{
			$.getJSON("signalschemelab!Addpage.action", function(data){
				if (data.pass == "false")//
						alert("对不起，您没有此权限，请联系管理员！")
	
					else
					    operatingState="add";
						openWin('#winEdit', '信号机方案库', 1000, 500, 'SequenceSchemeLab.jsp');	
						LoaddataScheme();				
	
			});
		}

	}
	function edit()
	{
	   //alert("ddddd");
	    var tab = $('#labdiv').tabs('getSelected'); 
    	var index = $('#labdiv').tabs('getTabIndex', tab);  
    	//alert(index);
    	if(index==0)
    	{
    	    var rows = $('#treett2').treegrid('getSelections');
    	    if(rows.length>0){
				var labid=rows[0].id;
			
	    	   	openWin('#winEdit', '相位相序库', 750, 500, 'Signalphaselab.jsp?LABID='+labid);
	    	   	LoaddataPhase();	
    	   	}else{
    	   	  alert('请选择要编辑的数据');
    	   	}
    	}
    	if(index==1)
    	{
		    var rows = $('#treett3').treegrid('getSelections');
		    if(rows.length>0){
				var labid=rows[0].id;
				senderid = rows[0].id;
				operatingState="edit";
				var url= "signalschemelab!Editpage.action?labid='"+labid+"'" ;
				openWin('#winEdit', '信号机方案库',1000, 500, "SequenceSchemeLab.jsp");
				LoaddataScheme();
			}else{
    	   	  alert('请选择要编辑的数据');
    	   	}
		}	
	}
	
	function DeleteLib()
    {
    	var tab = $('#labdiv').tabs('getSelected'); 
    	var index = $('#labdiv').tabs('getTabIndex', tab);  
   
      	if(index==0)
    	{
    		var rows = $('#treett2').treegrid('getSelections');
			var labid=rows[0].id;
		   	if (labid!= "") {
			   	$.messager.confirm('信息', '您确定删除吗?', function(r) {
				 	if(r){
							var url = 'stagetablelab!Del.action?LABID='+labid;
				        	$.post(url,'json');
				        	 LoaddataPhase();	
						}
				 });
				 
				 
			} 
			else {
				alert('请选择要删除的数据。');
			}
        	
        }
        if	(index==1)
    	{
    		var rows = $('#treett3').treegrid('getSelections');
			var labid=rows[0].id;
		   	if (labid!= "") {
			   	$.messager.confirm('信息', '您确定删除吗?', function(r) {
				 if (r) {
							var url = 'signalschemelab!Del.action?LABID='+labid;
				        	$.post(url,'json');
				        	LoaddataScheme();				        	
				        	
						}
				 });
			} 
			else {
				alert('请选择要删除的数据。');
			}
			
        }
      
    }
	
</script>
	</head>
	<body  style="margin: 0; padding: 0;">
		<div id="WinDiv" class="giswindow" title="方案库"
			style="width: 1000px; vertical-align: top;">
			<div class="gisTitle">
				&nbsp;&nbsp;控制-->信号机方案库
			</div>
			<img alt="" src="../../../Image/right-close.png"
				style="float: right; cursor: pointer;" onclick="CloseWinAndFooter('lab');"/>
			<div style="clear: both;"></div>
			<div id="winpage" class="alldiv">
			<table cellpadding="0" cellspacing="0" border="0" style="height:480px;width:900px">
				<tr>
					<td class="windownLeftArea">
						<div id="labdiv" class="easyui-tabs" style="width: 850px;">							
							<div  style="padding: 20px" title="相位相序库">
								<table id="treett2">
								</table>
							</div>
							<div  style="padding: 20px" title="信号机方案库">
								<table id="treett3">
								</table>
							</div>							
						</div>
					</td>
					<td class="operatearea" valign="top">
						<div class="operatetitle">
							&nbsp;&nbsp;操作区域
						</div>
						<div class="operatebutton">
							<br />
							<a href="javascript:add()" class="button" style="width: 70px;"><span
								class="Add icon"></span>增&nbsp;&nbsp;加</a>
							<br />
							<br />
							<a href="javascript:edit()" class="button" style="width: 70px;"><span
								class="Edit icon"></span>修&nbsp;&nbsp;改</a>
							<br />
							<br />
							<a href="javascript:DeleteLib()" class="button" style="width: 70px;"><span
								class="Del icon"></span>删&nbsp;&nbsp;除</a>
							<br />
							<br /> 
						</div>
<!--						<div>-->
<!--							<a href="javascript:gettreeselectrowdata()" class="button" style="width: 70px"><span-->
<!--								class="cross icon"></span>获取选择行数据</a>		-->
<!--						</div>-->
					</td>
				</tr>
			</table>
			</div>
		</div>
			<div id="winEdit">
			</div>
	</body>
	<script type="text/javascript">
		var lastIndex = 0;
		$(function() {
			LoaddataPhase();
			LoaddataScheme();
			
			$("#winpage").height($(document).height() - 35);
		});	
	</script>

</html>
