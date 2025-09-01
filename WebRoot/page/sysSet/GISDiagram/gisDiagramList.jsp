<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<%
	String path = request.getContextPath();
	session.setAttribute("moduleName", "module.system");
%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
	<head>
		<meta http-equiv="pragma" content="no-cache">
		<meta http-equiv="cache-control" content="no-cache">
		<meta http-equiv="expires" content="0">
		<meta http-equiv="keywords" content="keyword1,keyword2,keyword3">
		<meta http-equiv="description" content="This is my page">
		<link rel="stylesheet" href="../../../jeasyui/thems/gray/easyui.css"
			type="text/css" />
		<link rel="stylesheet" href="../../../jeasyui/thems/icon.css"
			type="text/css" />
		<link rel="stylesheet" href="../../../CSS/Common.css" type="text/css" />
		<link rel="stylesheet"
			href="../../../CSS/stylesheets/css3buttonslist.css" type="text/css" />
		<link rel="stylesheet" href="../../../CSS/PublicUI.css"
			type="text/css" />
		<link rel="stylesheet" href="../../../CSS/ListPageStyle.css"
			type="text/css" />
		<script type="text/javascript"
			src="../../../jeasyui/jquery-1.7.2.min.js"></script>
		<script type="text/javascript"
			src="../../../jeasyui/jquery.easyui.min.js"></script>
		<script type="text/javascript"
			src="../../../jeasyui/datagrid-scrollview.js"></script>
		<SCRIPT src="../../../js/common.js" type="text/javascript"></SCRIPT>

		<style type="text/css">
.datagrid-header-rownumber,.datagrid-cell-rownumber {
	width: 40px;
}
</style>
	</head>
	<body style="margin: 0; padding: 0;">
		<div id="WinDiv" class="giswindow" title="GIS专属图"
			style="width: 1000px; vertical-align: top;">
			<div class="gisTitle">
				GIS专属图设置
			</div>
			<img alt="" src="../../../Image/right-close.png"
				style="float: right; cursor: pointer;" onclick="CloseWinAndFooter('gisDiagram');" />
			<div style="clear: both;"></div>
			<div id="winpage" class="alldiv">
				<table cellpadding="0" cellspacing="0" border="0"
					style="margin: 0; padding: 0; width: 100%;">
					<tr>
						<td valign="top" align="left">
							<table id="tbMap"
								style="width: 848px; border: 1px solid #D3D3D3;" cellpadding="0"
								cellspacing="0"></table>
						</td>
						<td class="operatearea" style="width: 150px;" align="left"
							valign="top">
							<table style="width: 141px;" cellpadding="0" cellspacing="0"
								border="0">
								<tr>
									<td valign="top">
										<div class="operatetitle">
											专属图操作
										</div>
										<br />
										<a href="javascript:add()" class="button"><span
											class="Add icon"></span>增 加</a>
										<br />
										<br />
										<a href="javascript:edit()" class="button"><span
											class="Edit icon"></span>修 改</a>
										<br />
										<br />
										<a href="javascript:deletegis()" class="button">
										<span class="Del icon"></span>删 除</a>
										<br />
										<br />
										<a href="javascript:gisEnable()" class="button">
										<span class="enable icon"></span>启 用</a>
										<br />
										<br />
									</td>
								</tr>
							</table>
						</td>
					</tr>
				</table>
			</div>
			<div id="winEdit">
			</div>
		</div>
		<input type="hidden" id="hidGISID" />
	</body>
	<script type="text/javascript">
	$(function() {
		$("#winpage").height($(document).height() - 35);
		$('#tbMap').height($(document).height() - 35);
		LoadData();
	});

	
</script>
	<script type="text/javascript">
	function formatisbitmap(val,row){
		if(val==0){
			return '地图文件';
		}else{
			return '矢量图';
		}
	}
	function LoadData() {		
        $.post("mapgeo!LoadJsonList.action",function(data) {
        	var imgurl = "../../../Image/small.gif";
        	var tbhtml = "<tr style='height:150px;'>";
        	var emptytd = "<td style='width:10px;font-size:1px;'>&nbsp;</td>";
        	
			for(var i=0;i<data.rows.length;i++){	
				//var imgsrc = imgurl +data.rows[i]["screenshotfile"];
				//imgsrc = (imgsrc==imgurl?"":imgsrc);
				tbhtml +=emptytd;
                tbhtml +='<td valign="top">';  	
                tbhtml +='<table onclick="SelectGIS(this.id)" id="'+data.rows[i]["gisid"]+'" border="0" cellpadding="0" cellspacing="0" style="font-size: 12px; width: 270px;" align="left">';
        		tbhtml +='<tr><td colspan="2" style="background-color: #F0F0F0; text-align: left; line-height: 30px;font-weight: bold;">&nbsp;';
				tbhtml +=data.rows[i]["name"];
            	tbhtml +='</td></tr><tr><td rowspan="4" style="width: 130px; height: 120px;">';
                tbhtml +='<img src="'+imgurl+'" alt="" style="width: 130px; height: 120px;" /></td>';
                tbhtml +='<td style="height:30px;">';
               	tbhtml +='&nbsp;坐标系：'+ data.rows[i]["coordinatesys"];
            	tbhtml +='</td></tr><tr><td style="height:30px;">';
				tbhtml +='&nbsp;格式：'+ formatisbitmap(data.rows[i]["isbitmap"]);
            	tbhtml +='</td></tr><tr><td style="height:30px;">';
                tbhtml +='&nbsp;GIS服务器：'+data.rows[i]["gisserver"];
            	tbhtml +='</td></tr><tr><td style="height:30px;">';
                tbhtml +='&nbsp;GIS发布：'+data.rows[i]["gispublish"];
            	tbhtml +='</td></tr></table>';  
                tbhtml +='</td>'; 
                tbhtml +=emptytd;
                			                
                if((i+1)<= (data.rows.length-1)){     
                	tbhtml +=emptytd;           
                	tbhtml +='<td valign="top">';  
	                tbhtml +='<table onclick="SelectGIS(this.id)" id="'+data.rows[i+1]["gisid"]+'" border="0" cellpadding="0" cellspacing="0" style="font-size: 12px; width: 270px;" align="left">';
	        		tbhtml +='<tr><td colspan="2" style="background-color: #F0F0F0; text-align: left; line-height: 30px;font-weight: bold;">&nbsp;';
					tbhtml +=data.rows[i+1]["name"];
	            	tbhtml +='</td></tr><tr><td rowspan="4" style="width: 130px; height: 120px;">';
	                tbhtml +='<img src="'+imgurl+'" alt="" style="width: 130px; height: 120px;" /></td>';
	                tbhtml +='<td style="height:30px;">';
	               	tbhtml +='&nbsp;坐标系：'+ data.rows[i+1]["coordinatesys"];
	            	tbhtml +='</td></tr><tr><td style="height:30px;">';
					tbhtml +='&nbsp;格式：'+ formatisbitmap(data.rows[i+1]["isbitmap"]);
	            	tbhtml +='</td></tr><tr><td style="height:30px;">';
	                tbhtml +='&nbsp;GIS服务器：'+data.rows[i+1]["gisserver"];
	            	tbhtml +='</td></tr><tr><td style="height:30px;">';
	                tbhtml +='&nbsp;GIS发布：'+data.rows[i+1]["gispublish"];
	            	tbhtml +='</td></tr></table>';  
	                tbhtml +='</td>';
	                tbhtml +=emptytd;  
                }
                
                if((i+2)<= (data.rows.length-1)){
                	tbhtml +=emptytd;
                	tbhtml +='<td valign="top">';  
	                tbhtml +='<table onclick="SelectGIS(this.id)" id="'+data.rows[i+2]["gisid"]+'" border="0" cellpadding="0" cellspacing="0" style="font-size: 12px; width: 270px;" align="left">';
	        		tbhtml +='<tr><td colspan="2" style="background-color: #F0F0F0; text-align: left; line-height: 30px;font-weight: bold;">&nbsp;';
					tbhtml +=data.rows[i+2]["name"];
	            	tbhtml +='</td></tr><tr><td rowspan="4" style="width: 130px; height: 120px;">';
	                tbhtml +='<img src="'+imgurl+'" alt="" style="width: 130px; height: 120px;" /></td>';
	                tbhtml +='<td style="height:30px;">';
	               	tbhtml +='&nbsp;坐标系：'+ data.rows[i+2]["coordinatesys"];
	            	tbhtml +='</td></tr><tr><td style="height:30px;">';
					tbhtml +='&nbsp;格式：'+ formatisbitmap(data.rows[i+2]["isbitmap"]);
	            	tbhtml +='</td></tr><tr><td style="height:30px;">';
	                tbhtml +='&nbsp;GIS服务器：'+data.rows[i+2]["gisserver"];
	            	tbhtml +='</td></tr><tr><td style="height:30px;">';
	                tbhtml +='&nbsp;GIS发布：'+data.rows[i+2]["gispublish"];
	            	tbhtml +='</td></tr></table>';  
	                tbhtml +='</td>';  
	                tbhtml +=emptytd;
                }
                
                i=i+3;
                tbhtml+='</tr><tr><td colspan="5" style="height:8px;"></td></tr>';
			}		
			var emptytr = '<tr><td colspan="5" style="height:8px;"></td></tr>';
			document.getElementById("tbMap").innerHTML=emptytr+tbhtml+'<tr><td colspan="5"></td></tr>';
        });
        
	}
</script>
	<script type="text/javascript">
	function add() {
		$.getJSON("mapgeo!Addpage.action",
				function(data) {
					if (data.pass == "false")
						alert("对不起，您没有此权限，请联系管理员！")

					else
						openWin('#winEdit', 'GIS专属图编辑', 500, 480,
								'gisDiagramEdit.jsp');
		});
	}

	function edit() {
		$.getJSON("mapgeo!Editpage.action", function(data) {
			//var row = $('#tbMap').datagrid('getSelected');
			var gisid = document.getElementById("hidGISID").value;
			if (gisid!="") {
				//id = row.gisid;
				if (data.pass == "false")
					alert("对不起，您没有此权限，请联系管理员！")

				else {
					openWin('#winEdit', 'GIS专属图编辑', 500, 480,
							'mapgeo!LoadBusiness.action?id=' + gisid);
					return;
				}

			} else {
				//openWin('#winEdit', 'GIS专属图编辑', 600, 480,
				//	'mapgeo!LoadBusiness.action?id=6');
				alert('请选择数据。');
			}
		});
	}
	
	function deletegis() {
		var gisid = document.getElementById("hidGISID").value;
		
			if (gisid!="") {
				$.messager.confirm('信息', '您确定删除吗?', function(r) {
					if (r) {
					
					     var url = 'mapgeo!Del.action';
                var params = {
                           id:gisid            
                       };
                $.post(url, params, 'json');  
                LoadData();			   
					}           
				});
			}
			else {
				alert('请选择要删除的数据。');
			}
	}
	
	function gisEnable(){	
		var gisid = document.getElementById("hidGISID").value;
		if (gisid!="") {			
			var url = 'mapgeo!SetDefault.action';
            var params = {
            	id:gisid            
            };
            $.post(url,params,function(data){    
				var result = (data.success=="ok"?"启用的GIS专属图成功":"启用的GIS专属图失败");
				alert(result);
				 
            	if(data.success=="ok"){
            		var urlread = 'mapgeo!LoadJsonObjByID.action';
		            var paramsread = {
		            	id:gisid            
		            };
		            $.post(urlread,paramsread,function(dataread){
		            	
						window.parent.document.getElementById("cityname").innerText = dataread.name;	
		            });
            	}       	
            });
		} else {				
			alert('请选择要启用的GIS专属图。');
		}
	}
	
	function SelectGIS(objid){	
		if(document.getElementById("hidGISID").value!=""){
			document.getElementById(document.getElementById("hidGISID").value).style.background="#ffffff";
		}
			
		document.getElementById(objid).style.background="#fbec88";
		document.getElementById("hidGISID").value = objid;
	}
</script>
</html>

