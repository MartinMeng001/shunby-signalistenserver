<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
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
		<title>中心控制</title>
		<link rel="stylesheet" href="../../../jeasyui/thems/gray/easyui.css"
			type="text/css" />
		<link rel="stylesheet" href="../../../jeasyui/thems/icon.css"
			type="text/css" />
		<link rel="stylesheet" href="../../../CSS/jeasyui.css" type="text/css" />
		<link rel="stylesheet" type="text/css"
			href="../../../js/arcgis/claro.css" />
		<link rel="stylesheet" type="text/css"
			href="../../../CSS/PublicUI.css" />
		<link rel="stylesheet" type="text/css"
			href="../../../CSS/stylesheets/css3buttons.css" />
		<link rel="stylesheet" href="../../../CSS/Common.css" type="text/css" />
		<link rel="stylesheet"
			href="../../../CSS/ui-lightness/jquery-ui-1.8.2.custom.css"
			type="text/css" />
		<script src="../../../js/common.js" type="text/javascript"></script>
		<script type="text/javascript"
			src="../../../jeasyui/jquery-1.7.2.min.js"></script>
		<script type="text/javascript"
			src="../../../jeasyui/jquery.easyui.min.js"></script>
		<script type="text/javascript"
			src="../../../jeasyui/datagrid-scrollview.js"></script>

		<script type="text/javascript"
			src="../../../js/jquery.multiselect2side.js"></script>
		<script src="../../../js/checkRegex.js" type="text/javascript"></script>
		<script type="text/javascript" src="../../../js/MapElement.js"></script>

		<style type="text/css">
.tabul {
	
}

.tabul li {
	float: left;
	list-style-type: none;
	padding: 5px;
	cursor: default;
}
#signaliframeDiv{	
	position: absolute;	
	display:none;
	background:rgba(204, 204, 204, 0.4) none repeat scroll 0 0 !important;
	top:30px;
	left:0;
}
#signaliframe{
	width:750px;
	height:520px;
	position: relative;	
}
</style>
	</head>
	<body class="claro">
		<input type="hidden" id="tabdiv" value="Register" />
		<div style="background: white">
			<div class="contentareafull" id="WinDiv" title="信号机控制">
				<div class="toptitleareafull">
					<div>
						&nbsp;&nbsp;控制-->中心控制
					</div>
				</div>
				<table cellpadding="0" cellspacing="0" border="0" class="listtable">
					<tr>
						<td class="mapArea">
							<div id="map">
							</div>
						</td>
						<td class="operatelistarea" valign="top">
							<div class="operatetitleList">
								&nbsp;&nbsp;中心控制操作
							</div>	
							<div class="operatebutton" style="height: 339px;">
								<br />
								<a class="button" href="javascript:call()"><span
									class="Register icon"></span>中心控制</a>
								<br />
								<br />
							
							</div>

							<div class="operatetitleList">
								&nbsp;&nbsp;信号机列表
							</div>
							<div class="operatelist">
								<table id="tbsigle" style="width: 300px; height: 100px">
								</table>
							</div>
						</td>
					</tr>
				</table>
			</div>
			<div id="winEdit">				
			</div>
			<div id="signaliframeDiv">
				<iframe id="signaliframe" src="" frameborder="0" ></iframe>
			</div>
			<input id="sigid" type="hidden" />
			<input id="crossid" type="hidden" />
		</div>
	</body>
	<script type="text/javascript" src="../../../js/arcgis/arcgis.js"></script>
	<script type="text/javascript"><!--
	dojo.require("dijit.layout.BorderContainer");
	dojo.require("dijit.layout.ContentPane");
	dojo.require("esri.map");
	dojo.require("esri.layers.agstiled");
	dojo.require("esri.toolbars.draw");
	dojo.require("esri.geometry");

	var crossname;
	var siglename;
	function init() {
		initPageStyle();
		$.post("mapgeo!LoadJsonObjByID.action?id=" + mapid, function(data) {
			InitMap(data);

			dojo.connect(map, "onLoad", initToolbar);
			dojo.connect(map, "onLoad", showGraphic);
		});
		var tbsigleHeight = $(document).height() - 430;
		document.getElementById("tbsigle").style.height = tbsigleHeight + "px";
	}

	function initToolbar(map) {
		dojo.connect(map.graphics, "onClick", function(evt) {
			SetDefaultStyle(map.graphics.graphics, defaultSymbol);
			dojo.stopEvent(evt);
			evt.graphic.setSymbol(highlightAnnunciatorSymbol);
			$("#sigid").val(evt.graphic.attributes.sigid);
			for ( var i = 0; i < dataGrid.rows.length; i++) {
				if (dataGrid.rows[i].sigid == evt.graphic.attributes.sigid) {
					$('#tbsigle').datagrid("selectRow", i);
				}
			}
		});
	}
	var dataGrid;
	function showGraphic() {
		$.post("cross!LoadJsonWithSignal.action", function(data) {
			dataGrid = data;
			map.graphics.clear();
			$('#tbsigle').datagrid( {
				fitColumns : true,
				rownumbers : true,
				singleSelect : true,
				columns : [ [ {
					field : 'crossid',
					title : 'ID',
					width : 100,
					hidden : true
				}, {
					field : 'sigid',
					title : 'sigid',
					width : 100,
					hidden : true
				}, {
					field : 'name',
					title : '路口名称',
					width : 90
				}, {
					field : 'ip',
					title : '信号机IP',
					width : 90
				}, {
					field : 'scode',
					title : '信号机编码',
					width : 90
				} ] ],
				onClickRow : function(rowIndex, rowData) {
					$("#sigid").val(rowData.sigid);
					$("#crossid").val(rowData.crossid);
					siglename = rowData.scode;
					crossname = rowData.name;
					dojo.forEach(map.graphics.graphics, function(graphic) {
						if (graphic.attributes.sigid == rowData.sigid) {
							graphic.setSymbol(highlightAnnunciatorSymbol);
							map.centerAt(graphic.geometry);
						} else {
							graphic.setSymbol(defaultSymbol);
						}
					});
				}
			});

			$('#tbsigle').datagrid("loadData", data);
			for ( var i = 0; i < data.rows.length; i++) {
				var myPoint = {
					"geometry" : {
						"x" : data.rows[i].longtitude,
						"y" : data.rows[i].latitude,
						"spatialReference" : {
							"wkid" : "WGS84"
						}
					}
				}

				ShowWindonBase = showSingleInfo(data.rows[i]);

				var graphic = CreateMapPic(data.rows[i].name, ShowWindonBase,
						myPoint, defaultSymbol);
				graphic.setAttributes( {
					"sigid" : data.rows[i].sigid
				});
				map.graphics.add(graphic);
			}
		});
	}
	function initPageStyle() {
		$("#map").height($(document).height() - 50);
		$("#signaliframeDiv").height($(document).height() -50);
		$("#signaliframeDiv").width($(document).width());

		document.getElementById("signaliframe").style.top = (($(document).height()-520)/2)+"px";
		document.getElementById("signaliframe").style.left = (($(document).width()-750)/2)+"px";
	}

	dojo.addOnLoad(init);
	
	function call() {
		if ($("#sigid").val() != "" && $("#sigid").val() != null) {
			document.getElementById("signaliframeDiv").style.display="block";
			document.getElementById("signaliframe").src = '../../centerControl/integrade/workbench.jsp?SIGID='+$("#sigid").val();
			/*openWin('#winEdit', '中心监控', 742, 514,
					'../../centerControl/integrade/workbench.jsp?SIGID='+$("#sigid").val());*/
		} else {
			alert("请选择信号机！");
		}
	}
	

--></script>
</html>
