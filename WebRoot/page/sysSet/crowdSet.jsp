<%@ page language="java" import="java.util.*;import com.smp.sysSet.domain.BasTrafficjams" pageEncoding="utf-8"%>
<%@ taglib prefix="s" uri="/struts-tags" %>
<%
	String path = request.getContextPath();
	String basePath = request.getScheme() + "://"
			+ request.getServerName() + ":" + request.getServerPort()
			+ path + "/";
%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
	<head>
		<title>拥堵级别</title>
		<meta http-equiv="pragma" content="no-cache">
		<meta http-equiv="cache-control" content="no-cache">
		<meta http-equiv="expires" content="0">
		<meta http-equiv="keywords" content="keyword1,keyword2,keyword3">
		<meta http-equiv="description" content="This is my page">
		<link rel="stylesheet" href="../../jeasyui/thems/gray/easyui.css"
			type="text/css"></link>
		<link rel="stylesheet" href="../../jeasyui/thems/icon.css"
			type="text/css"></link>
		<link rel="stylesheet" href="../../CSS/jeasyui.css" type="text/css"></link>
		<link rel="stylesheet" href="../../CSS/Common.css" type="text/css"></link>
		<link rel="stylesheet" href="../../CSS/PublicUI.css"
			type="text/css"></link>
		<link rel="stylesheet" href="../../CSS/ListPageStyle.css"
			type="text/css"></link>
		<link rel="stylesheet" href="../../jeasyui/thems/default/easyui.css"
			type="text/css"></link>
		<script type="text/javascript" src="../../jeasyui/jquery-1.7.2.min.js"></script>
		<script type="text/javascript"
			src="../../jeasyui/jquery.easyui.min.js"></script>
		<script type="text/javascript"
			src="../../jeasyui/datagrid-scrollview.js"></script>
		<SCRIPT src="../../js/common.js" type="text/javascript"></SCRIPT>
		<SCRIPT src="../../js/clolorSelect.js" type="text/javascript"></SCRIPT>
		<SCRIPT src="../../js/addtablerow.js" type="text/javascript"></SCRIPT>
		<link rel="stylesheet" type="text/css"
			href="../../CSS/stylesheets/css3buttons.css">
	</head>

	<body style="margin: 0; padding: 0;">
		<form action="Jams!Add.action" method="post" name="crowdfrom">
		<div id="WinDiv" class="giswindow" title="拥堵级别设置"
			style="width: 1000px; vertical-align: top;">
			<div class="gisTitle">
				拥堵级别设置
			</div>
			<img alt="" src="../../Image/right-close.png"
				style="float: right; cursor: pointer;" onclick="CloseWinAndFooter('crowd');"/>
			<div style="clear: both;"></div>
			<div id="winpage" class="alldiv">
				<input type="hidden" id="inputcolor" />
				<table border="1" cellpadding="0" cellspacing="0" 
					id="edittable_color" style="margin: 0; padding: 0; width: 100%;" 
					 data-options="  
		                singleSelect: true,  
		                onClickRow: onClickRow  
            		">
					<tr>
						<td colspan="4">
							<a href="javascript:MoveUp()" class="button" style="width: 40px;"><span
						class="layout-button-up"></span>上移</a>
							<a href="javascript:MoveDown()" class="button" style="width: 40px;"><span
						class="layout-button-down"></span>下移</a>
					</td>
						<td>
							<a href="javascript:addRow('edittable_color','yes')"
								class="button" title="增加"
								style="border: none; width: 10px; background-color: #ffffff; left: 0px;"><span
								class="plus icon"></span> </a>
						</td>
					</tr>
					<tr>
						<td style="width: 60px;">
							级别
						</td>
						<td style="width: 340px;">
							拥堵描述
						</td>
						<td style="width: 200px;">
							显示色
						</td>
						<td style="width: 300px;">
							交通流区间
<!--							警戒值-->
<!--						</td>-->
<!--						<td style="width: 150px;">-->
<!--							警戒值-->
						</td>
						<td style="width: 80px;">
							操作
						</td>
					</tr>
					 <%
				   List<BasTrafficjams> ljams = (List<BasTrafficjams>)request.getAttribute("jamsList");         
			       for(int i=0;i<ljams.size();i++){
                     BasTrafficjams alst=(BasTrafficjams)ljams.get(i);
                    
         %>
         <tr style="height:40px">
          <td><input type='text' readonly='true' class='editInput' id='<%=i+1%>_1' value='<%=alst.getLevel() %>'/></td>
					<td><input type='textarea' style='width:300px' class='editInput' id='<%=i+1%>_2' value='<%=alst.getLeveltitle() %>'/></td>
					<td><input type='text' class='editInput' id='<%=i+1%>_3' 
					 style='background-color:<%=alst.getAlertcolor() %>;width:200px;' onclick='coloropen(this.id)'
					/></td>
					<td><input type='number' style='width:100px' class='editInput' id='<%=i+1%>_4' value='<%=alst.getAlertfromvalue() %>'/>
					<input type='number' style='width:100px' class='editInput' id='<%=i+1%>_5' value='<%=alst.getAlerttovalue() %>'/></td>
            <td><a href=javascript:del(2+i,'edittable_color') class='button' title='删除' style='border:none;width:10px;background-color:#ffffff;left:0px;'><span class='cross icon'></span></a></td>
         </tr>
          <%} %>     
					
				</table>
				<div class="bottomButton">
					<a href="javascript:SubmitFrom()" class="button" style="width: 70px;"><span
						class="book icon"></span>保&nbsp;&nbsp;存</a>
					<a href="#" class="button" style="width: 70px;"><span class="cross icon"></span>取&nbsp;&nbsp;消</a>
				</div>
				<div id="colorpane"
					style="Z-INDEX: 999; position: absolute; display: none;"></div>
			</div>
			<input type="hidden" id="objlevel" name="objlevel"/>
			<input type="hidden" id="objleveltitle" name="objleveltitle"/>
			<input type="hidden" id="objalertcolor" name="objalertcolor"/>
			<input type="hidden" id="objalertfromvalue" name="objalertfromvalue"/>
			<input type="hidden" id="objalerttovalue" name="objalerttovalue"/>
		</div>
		</form>
	</body>
	
	<script type="text/javascript">
	$(function() {
		$("#winpage").height($(document).height() - 35);
	});

	var lastIndex;
	function onClickRow(rowIndex){
		if (lastIndex != rowIndex){
			$('#edittable_color').datagrid('endEdit', lastIndex);
			$('#edittable_color').datagrid('beginEdit', rowIndex);
		}
		lastIndex = rowIndex;
	}
	function MoveUp(){
	  	var row = $('#edittable_color').datagrid('getSelected');
		if (row){
				flag=1;
				var index = $('#edittable_color').datagrid('getRowIndex', row);
				if (index!=0){
				delindex = index+1;
				index=index-1;
				$('#edittable_color').datagrid('insertRow',
				{
					index: index,	// index start with 0
				row: {
				itemid:row.itemid,
				productid:row.productid,
				listprice:row.listprice,
				unitprice:row.unitprice,
				attr1:row.attr1,
				status:row.status
					}
				});
				lastIndex = index;
				$('#edittable_color').datagrid('deleteRow', delindex);
				$('#edittable_color').datagrid('selectRow',index);
			}
			else{
				alert('第一行不允许上移！');
			}
		}
	}
	function MoveDown(){
		var row = $('#edittable_color').datagrid('getSelected');
		if (row){
			var index = $('#edittable_color').datagrid('getRowIndex', row);
			var rows=$('#edittable_color').datagrid('getData');
			if (index!=rows.total-1){
				delindex = index;
				index=index+2;
				$('#edittable_color').datagrid('insertRow',
				{
					index: index,	// index start with 0
				row: {
				itemid:row.itemid,
				productid:row.productid,
				listprice:row.listprice,
				unitprice:row.unitprice,
				attr1:row.attr1,
				status:row.status
					}
				});
				lastIndex = index;
				$('#edittable_color').datagrid('deleteRow', delindex);
				$('#edittable_color').datagrid('selectRow', lastIndex-1);
			}
			else{
				alert('最后一行不允许下移！');
			}
		}
	}
	var level;
	var leveltitle;
	var alertfromvalue;
	var alerttovalue;

	function viewCrowd_table() {
		var crowd_table = document.getElementById("edittable_color");

		for ( var i = 1; i < crowd_table.rows.length-1; i++) {
			if (i == 1) {
				level = document.getElementById(i + "_" + 1).value;
				leveltitle = document.getElementById(i + "_" + 2).value;
				alertcolor = document.getElementById(i + "_" + 3).style.backgroundColor;
				alertfromvalue = document.getElementById(i + "_" + 4).value;
				alerttovalue = document.getElementById(i + "_" + 5).value;
			} else {
				level = level + ","
						+ document.getElementById(i + "_" + 1).value;
				leveltitle = leveltitle + ","
						+ document.getElementById(i + "_" + 2).value;
				alertcolor = alertcolor
						+ ";"
						+ document.getElementById(i + "_" + 3).style.backgroundColor;
				alertfromvalue = alertfromvalue + ","
						+ document.getElementById(i + "_" + 4).value;
				alerttovalue = alerttovalue + ","
						+ document.getElementById(i + "_" + 5).value;
			}
		}
	}

	function SubmitFrom() {
		viewCrowd_table();
		document.getElementById("objlevel").value = level;
		document.getElementById("objleveltitle").value = leveltitle;
		document.getElementById("objalertcolor").value = alertcolor;
		
		document.getElementById("objalertfromvalue").value = alertfromvalue;
		document.getElementById("objalerttovalue").value = alerttovalue;
		document.crowdfrom.submit();
	}
</script>
</html>
