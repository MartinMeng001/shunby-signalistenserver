<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<%
	String path = request.getContextPath();
	String basePath = request.getScheme() + "://"
			+ request.getServerName() + ":" + request.getServerPort()
			+ path + "/";
%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=UTF-8" />
		<title>信号机预设配置</title>
		<link rel="stylesheet" href="../../../jeasyui/thems/gray/easyui.css"
			type="text/css"></link>
		<link rel="stylesheet" href="../../../jeasyui/thems/icon.css"
			type="text/css"></link>
		<link rel="stylesheet" href="../../../CSS/jeasyui.css" type="text/css"></link>
		<link rel="stylesheet" type="text/css" href="../../../js/arcgis/claro.css" />
		<link rel="stylesheet" type="text/css"
			href="../../../CSS/PublicUI.css">
		<link rel="stylesheet" type="text/css"
			href="../../../CSS/stylesheets/css3buttons.css">
		<link rel="stylesheet" href="../../../CSS/Common.css" type="text/css"></link>
		<link rel="stylesheet"
			href="../../../CSS/ui-lightness/jquery-ui-1.8.2.custom.css"
			type="text/css"></link>
	</head>
	<body class="claro">
	<div style="background:white">
		<div class="contentareafull">
			<div class="toptitleareafull" id="WinDiv" title="信号机预设配置">
				&nbsp;&nbsp;系统-->信号机预设配置
			</div>
			<table cellpadding="0" cellspacing="0" border="0" class="listtable">
				<tr>
					<td class="mapArea">
						<div id="map">
						</div>
					</td>
					<td class="operatelistarea" valign="top">
						<div class="operatetitleList">
							&nbsp;&nbsp;信号机操作
						</div>
						<div class="operatebutton" >
							<br />
							<a class="button" href="javascript:vmsSet()"><span
								class="cog icon"></span>诱导信息预设</a>
							<br />
							<br />
							<a class="button" href="javascript:PhaseSet()"><span
								class="fork icon"></span>预设相位&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</a>
							<br />
							<br />
							<a class="button" href="javascript:PrecedenceSet()"><span
								class="move icon"></span>控制优先顺序</a>
							<br />
							<br />
						</div>
						<div class="operatetitleList">
							&nbsp;&nbsp;信号机列表
						</div>
						<div class="operatelist">
							  <table id="tt" >
						  		</table>
						</div>
					</td>
				</tr>
			</table>
		</div>
		<div id="winEdit">
		</div>
		<div id="hideData">
			<input name="sigid" type="hidden" id="sigid" value="" />
		</div>
		</div>
	</body>
	<script type="text/javascript"
		src="../../../jeasyui/jquery-1.7.2.min.js"></script>
	<script type="text/javascript"
		src="../../../jeasyui/jquery.easyui.min.js"></script>
	<SCRIPT src="../../../js/common.js" type="text/javascript"></SCRIPT>
	<script src="../../../js/checkRegex.js" type="text/javascript"></script>
	<script src="../../../js/fineTuning.js" type="text/javascript"></script>
	<script type="text/javascript" src="../../../js/arcgis/arcgis.js"></script>
	<script type="text/javascript"
		src="../../../js/MapElement.js"></script>
	<script type="text/javascript">
	dojo.require("dijit.layout.BorderContainer");
	dojo.require("dijit.layout.ContentPane");
	dojo.require("esri.map");
	dojo.require("esri.layers.agstiled");
	dojo.require("esri.toolbars.draw");
    dojo.require("esri.geometry");
    
	function init() {
		initPageStyle();
		$.post("mapgeo!LoadJsonObjByID.action?id="+mapid,function(data)
        {
            InitMap(data);
    
            dojo.connect(map, "onLoad", initToolbar);
            dojo.connect(map, "onLoad", showGraphic);
       	});
        
	}
   function initToolbar(map) {
	    dojo.connect(map.graphics, "onClick", function(evt) {
           SetDefaultStyle(map.graphics.graphics,defaultSymbol);
           dojo.stopEvent(evt);
           evt.graphic.setSymbol(highlightAnnunciatorSymbol);
           $("#sigid").val(evt.graphic.attributes.sigid);
          
        });
	}

    function showGraphic() {
      
       ShowSingleList();
       ShowSingleOnMap();
	}
	function ShowSingleList()
	{
	    $.post("cross!LoadJsonWithSignal.action",function(data)
           {
            
             $('#tt').datagrid({
						width:300,
						heigth:150,
						fitColumns:true,
						rownumbers:true,
						singleSelect:true,
						columns:[[  
						            {field:'crossid',title:'ID',width:100,hidden:true},
						            {field:'sigid',title:'sigid',width:100,hidden:true}, 
        							{field:'name',title:'路口名称',width:100},  
        							{field:'scode',title:'信号机编码',width:100}
    							]],
						onClickRow: function(rowIndex, rowData)
    				        {
    				           $("#sigid").val(rowData.sigid);
    				           dojo.forEach(map.graphics.graphics,function(graphic){ 
           							   if(graphic.attributes.sigid==rowData.sigid)
           							   {
           							      graphic.setSymbol(highlightAnnunciatorSymbol);
           							      map.centerAndZoom(graphic.geometry,3);
           							   }
           							   else{
           							      graphic.setSymbol(defaultSymbol);
           							    }
           							});
    				           
    				        }
						});
            
			  $('#tt').datagrid("loadData",data);
           });
	}
	function ShowSingleOnMap()
	{
	     $.post("cross!LoadJsonWithSignal.action",function(data)
           {
             for(var i = 0;i < data.rows.length;i++)
             {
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
                         
				    var  graphic = CreateMapPic(data.rows[i].name,ShowWindonBase,myPoint,defaultSymbol);
				    graphic.setAttributes({"sigid":data.rows[i].sigid});
					map.graphics.add(graphic);
		
             }
       
           });
	}
	function initPageStyle() {
		$("#map").height($(document).height() - 50);
	}
	
	dojo.addOnLoad(init);


	function vmsSet()
	{  
	  if ($("#sigid").val() != "") {
	 		var SIGNALID= $("#sigid").val();
      		openWin('#winEdit','VMS设置',650,450,"Signal!Vmspage.action?SIGID='"+SIGNALID+"'");	
      }else {
			alert('请选择要配置的信号机。');
	  } 	
	}
	function PhaseSet()
	{           
		  if ($("#sigid").val() != "") {
		 		var SIGNALID= $("#sigid").val();
	      		openWin('#winEdit','预设相位',1000,$(document).height(),"Signal!Prephasepage.action?SIGID='"+SIGNALID+"'");	
	      }else {
				alert('请选择要配置的信号机。');
		  } 		
	}
	function PrecedenceSet()
	{       
		  if ($("#sigid").val() != "") {
	 		var SIGNALID= $("#sigid").val();
      		openWin('#winEdit','优先控制模块',620,480,"signalcontrolseq!PrecedenceSet.action?SIGID='"+SIGNALID+"'");	
	     	$("#winEdit").style.height="0"+"px"; //设定定高
			$("#winEdit").style.width="0"+"px"; //设定定高         
	      }else {
				alert('请选择要配置的信号机。');
		  } 	                       
   
	}
</script>
</html>