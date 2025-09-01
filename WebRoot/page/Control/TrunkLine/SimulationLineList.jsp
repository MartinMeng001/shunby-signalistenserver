<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<%
	String path = request.getContextPath();
	session.setAttribute("moduleName", "module.simulation");	
%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
  <head>
    <title>干线设置</title>
		<link rel="stylesheet" href="../../../jeasyui/thems/gray/easyui.css"
			type="text/css"></link>
		<link rel="stylesheet" href="../../../jeasyui/thems/icon.css"
			type="text/css"></link>
		<link rel="stylesheet" href="../../../CSS/jeasyui.css" type="text/css"></link>
		<link rel="stylesheet" type="text/css" href="../../../js/arcgis/claro.css" />
		<link rel="stylesheet" type="text/css"
			href="../../../CSS/PublicUI.css">
		<link rel="stylesheet" href="../../../CSS/Common.css" type="text/css"></link>
		<link rel="stylesheet" type="text/css"
			href="../../../CSS/stylesheets/css3buttons.css">
		<link rel="stylesheet" href="../../../CSS/jquery.multiselect2side.css" />
  </head>
	<body class="claro">
	<div style="background:white">
		<div class="contentareafull" id="WinDiv" title="绿波带仿真">
			<div class="toptitleareafull">
				&nbsp;&nbsp;仿真-->绿波带仿真
			</div>
			<table cellpadding="0" cellspacing="0" border="0" class="listtable">
				<tr>
					<td class="mapArea">
						<div id="map">
						</div>
					</td>
					<td class="operatelistarea" valign="top">
						<div class="operatetitleList">
							&nbsp;&nbsp;干线操作
						</div>
						<div class="operatebutton">
							<br />
							<a href="javascript:Simulation()" class="button"><span class="Simulation icon"></span>仿&nbsp;&nbsp;真</a>
							<br />
							<br />
							<!--<a href="javascript:SimulationAnalysis()" class="button"><span class="SimulationAnalysis icon"></span>分&nbsp;&nbsp;析</a>
							<br />
							<br />
							
						--></div>
						<div class="operatetitleList">
							&nbsp;&nbsp;干线列表
						</div>
						<div class="operatelist" id="operatelist">
							<table id="tt" style="width:300px;">
							</table>
						</div>
					</td>
				</tr>
			</table>
		</div>
		<div id="winEdit"></div>
		<div id="hideData">
			<input name="lineid" type="hidden" id="lineid" />
		</div>
		</div>
	</body>
	<script src="../../../js/checkRegex.js" type="text/javascript"></script> 
	<script type="text/javascript" src="../../../jeasyui/jquery-1.7.2.min.js"></script>
	<script type="text/javascript" src="../../../js/slide.js"></script>
	<script type="text/javascript" src="../../../jeasyui/jquery.easyui.min.js"></script>
	<script type="text/javascript" src="../../../js/arcgis/arcgis.js"></script>
    <script src="../../../js/common.js" type="text/javascript"></script>
    <script type="text/javascript" src="../../../js/MapElement.js"></script>
    <script type="text/javascript">
		var djConfig = {
			parseOnLoad : true
		};
   </script>
   <script type="text/javascript">
	dojo.require("dijit.layout.BorderContainer");
	dojo.require("dijit.layout.ContentPane");
	dojo.require("esri.map");
	dojo.require("esri.layers.agstiled");
	dojo.require("esri.toolbars.draw");
    dojo.require("esri.geometry");
    
	var crossArr=[];
	var markCenter;
	function init() {
		initPageStyle();
	    $.post("mapgeo!LoadJsonObjByID.action?id="+mapid,function(data)
        {   
            InitMap(data);
			dojo.connect(map, "onLoad", showGraphic);
			dojo.connect(map, "onLoad", initToolbar);
       	});
	}
	function initToolbar(map) {
		dojo.connect(map.graphics, "onClick", function(evt) {
           if(evt.graphic.attributes.ptype=="cross")
           {
             if(evt.graphic.attributes.ck==0)
             { 
                crossArr.push(evt.graphic.attributes.crossid.toString());
                evt.graphic.setSymbol(GetHighCrossShap(evt.graphic.attributes.shap));
               	evt.graphic.attributes.ck=1;
             }else
             {
                crossArr.remove(evt.graphic.attributes.crossid.toString());
                evt.graphic.setSymbol(GetCommonCrossShap(evt.graphic.attributes.shap));
              	evt.graphic.attributes.ck=0;
             }
             
           }
		});
	}
	function showRoute()
	{
	   $.post("route!LoadJsonList.action",function(data)
           {
             for(var i = 0;i < data.rows.length;i++)
             {     
                    var pathStr="[[";
                    for(var j=0; j<data.rows[i].geograph.length;j++)
                    {
                         pathStr+="["+data.rows[i].geograph[j].longtitude;
                         pathStr+=","+data.rows[i].geograph[j].latitude+"],";
                    }
                    pathStr=pathStr.substring(0,pathStr.length-1);
                    pathStr+="]]";
                    var jsonStr = jQuery.parseJSON(pathStr);
               		var path = {
						"geometry" : {
						"paths" : jsonStr,
						"spatialReference" : {
							"wkid" : "WGS84"
						}
								}
						}

					ShowWindonBase = showRouteInfo(data.rows[i]);
					var graphic = CreateMapPic(data.rows[i].name,ShowWindonBase,path,routeSymbol);
					graphic.setAttributes( {"ptype":"route","ck":"0","routeid":data.rows[i].routeid});
					map.graphics.add(graphic);
		
             }
       
           });
	}
	function showCross()
	{
	   $.post("cross!LoadJsonList.action",function(data)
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

					ShowWindonBase = showCrossInfo(data.rows[i]);
					var  graphic = CreateMapPic(data.rows[i].name,ShowWindonBase,myPoint,GetCommonCrossShap(data.rows[i].shap));
					graphic.setAttributes( {"ptype":"cross","ck":"0","crossid":data.rows[i].crossid,"shap":data.rows[i].shap});
					
					map.graphics.add(graphic);
		
             }
       
           });
	}
	
	function showGraphic()
	{
		    showRouteList();
		    showCross();
		    showRoute();
	}
	function showRouteList()
	{
	    $.post("coordinationlinemanage!LoadJsonList.action",function(data)
           {
                $('#tt').datagrid({
						width:280,
						heigth:220,
						fitColumns:true,
						singleSelect:true,
						columns:[[  
						            {field:'cid',title:'ID',width:100,hidden:true}, 
						            {field:'name',title:'名称',width:100},
        							{field:'direction',title:'方向',width:100}
    							]],
    				    onClickRow: function(rowIndex, rowData)
    				        {
    				           $("#lineid").val(rowData.cid);
    				            $.post("coordinationlinemanage!LoadJsonBusiness.action?LINEID="+rowData.cid,function(data)
       								{
       								          SetDefault();
	       		 							  for(var i=0;i<data.rows.length;i++)
	       		 							  {
	       		 							      dojo.forEach(map.graphics.graphics,function(graphic){ 
	              									 if(data.rows[i].crossid==graphic.attributes.crossid)
	       		 							      		{
	       		 							       			 graphic.setSymbol(GetHighCrossShap(graphic.attributes.shap));
	       		 							       			 markCenter = graphic.geometry;
	       		 							     	     }	
	            									  if(data.rows[i].routeid==graphic.attributes.routeid)
	       		 							      		{
	       		 							       			 graphic.setSymbol(highrouteSymbol); 
	       		 							     	     }		
	            								     });
	       		 							  }
	       		 							  map.centerAndZoom(markCenter, 3);
       		 							
       							    });
    				        }
						});
            
			    $('#tt').datagrid("loadData",data);

		    });
	}
	function SetDefault()
	{
	    dojo.forEach(map.graphics.graphics,function(graphic){ 
             if(graphic.attributes.ptype=="cross"){
                graphic.setSymbol(GetCommonCrossShap(graphic.attributes.shap)); 
             }else
             if(graphic.attributes.ptype=="route"){
                graphic.setSymbol(routeSymbol); 
             }
           });
	}
	function initPageStyle() {
		$("#map").height($(document).height() - 50);
	}
	dojo.addOnLoad(init);
</script>
   
	<script type="text/javascript">
	
	function Simulation()
	{
	    if($("#lineid").val()!=""){
	    openWin('#winEdit','仿真',1024,610,'TrunkLineSimulationShow.jsp?cid='+$("#lineid").val());	
	    }else
	    {
	       alert('请选择干线。');
	    }
	}
	/*function SimulationAnalysis()
	{
	    if($("#lineid").val()!=""){
	    openWin('#winEdit','分析',1024,610,'TrunkLineSimulation.jsp?cid='+$("#lineid").val());	
	    }else
	    {
	       alert('请选择干线。');
	    }
	}*/
	</script>
</html>
