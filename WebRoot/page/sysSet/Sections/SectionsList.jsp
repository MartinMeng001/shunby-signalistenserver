<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<%
	String path = request.getContextPath();
	session.setAttribute("moduleName", "module.system");
%>

<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
	<head>

		<title>路段登记</title>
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
		<div class="contentareafull" id="WinDiv" title="路段登记">
			<div class="toptitleareafull">
				&nbsp;&nbsp;<span style="float:left;">系统-->路段登记 &nbsp;&nbsp;&nbsp;&nbsp;</span>
				<span class="mapStateUnSelected" id="mapedit">编辑状态</span>
				<span class="mapStateSelected" id="mapview">浏览状态</span>
			</div>
			<table cellpadding="0" cellspacing="0" border="0" class="listtable">
				<tr>
					<td class="mapArea" valign="top">
						<div id="map">
						</div>
					</td>
					<td class="operatelistarea" valign="top">
						<div class="operatetitleList">
							&nbsp;&nbsp;路段操作
						</div>
						<div class="operatebutton">
							<br />
							<a href="javascript:enter()" class="button"><span
								class="Register icon"></span>登&nbsp;&nbsp;记</a>
							<br />
							<br />
							<a href="javascript:update()" class="button"><span
								class="Edit icon"></span>修&nbsp;&nbsp;改</a>
							<br />
							<br />
							<a href="javascript:DeleteRoute()" class="button"><span class="Del icon"></span>删&nbsp;&nbsp;除</a>
							<br />
							<br />
							<!--<a href="javascript:reDraw()" class="button"><span
								class="reload icon"></span>重&nbsp;&nbsp;绘</a>
							<br />
							<br />
							--><a href="javascript:inOut()" class="button"><span
								class="InOut icon"></span>出入口设置</a>
							<br />
							<br />
						<!-- <a href="javascript:addMap()" class="button"><span
								class="cog icon"></span>专属图映射</a>	
							<br />
							<br />-->
						</div>
						<div class="operatetitleList">
							&nbsp;&nbsp;路段列表
						</div>
						<div class="operatelist" id="operatelist">
							<table id="tt" cellpadding="0" cellspacing="0" border="0" style="widht:300px" >
								<thead>
									<tr>
										<th field="name" >
											路段名称
										</th>
										<th field="length">
											路段长度
										</th>
									</tr>
								</thead>
							</table>
						</div>
					</td>
				</tr>
			</table>
		</div>
		<div id="winEdit"></div>
		<div id="hideData">
		    <input name="routeid" type="hidden" id="routeid" />
			<input name="path" type="hidden" id="path" />
		
		</div>
		<input id="msg" type="hidden" value="<s:property value ="%{msg}" />" />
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
    
    var mapState="view";
	function init() {
		initPageStyle();
		MapStateClick();
		$.post("mapgeo!LoadJsonObjByID.action?id="+mapid,function(data)
        {
          	InitMap(data);
            
            dojo.connect(map, "onLoad", showGraphic);
			dojo.connect(map, "onLoad", initToolbar);
		

      	});
	}
	function initToolbar(map) {
		dojo.connect(map.graphics, "onClick", function(evt) {
            if(evt.graphic.attributes.ptype=="route"){
				dojo.forEach(map.graphics.graphics, function(graphic) {
					if(graphic.attributes.ptype=="route"){
						graphic.setSymbol(routeSymbol);
					}
				});
	
				
				evt.graphic.setSymbol(highrouteSymbol);
				$("#path").val("");
	            $("#path").val(evt.graphic.toJson().geometry.paths);
	            $("#routeid").val(evt.graphic.attributes.routeid);
            }
		});
		tb = new esri.toolbars.Draw(map);
		dojo.connect(tb, "onDrawEnd", addGraphic);
	}
	function showRoute()
	{
	   $.post("route!LoadJsonList.action",function(data)
           {
              map.graphics.clear();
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

					ShowWindonBase =showRouteInfo(data.rows[i]);
					var MyinfoTemplate = new esri.InfoTemplate();
					MyinfoTemplate.setTitle(data.rows[i].name);
					MyinfoTemplate.setContent(ShowWindonBase);

					var graphic = new esri.Graphic(path);
						graphic.setSymbol(routeSymbol);
					if( mapState=="view"){ 
						graphic.setInfoTemplate(MyinfoTemplate);
					}
					graphic.setAttributes( {"ptype":"route","ck":"0","routeid":data.rows[i].routeid});
					map.graphics.add(graphic);
		
             }
       
           });
	}
	function showRouteList()
	{
	    $.post("route!LoadJsonList.action",function(data)
           {
            $('#tt').datagrid({
						width:300,
						fitColumns:true,
						rownumbers:true,
						singleSelect:true,
						columns:[[  
						            {field:'routeid',title:'ID',width:10,hidden:true}, 
        							{field:'name',title:'路段名称',width:100},  
        							{field:'length',title:'路段长度',width:60}
    							]],
						onClickRow: function(rowIndex, rowData)
    				        {      
    				        	   $("#routeid").val(rowData.routeid);
    				               // SetDefaultStyle(map.graphics.graphics,routeSymbol);
    				         		dojo.forEach(map.graphics.graphics, function(graphic) {
    				         		     if(graphic.attributes.ptype=="route"){
	    				         			   if(graphic.attributes.routeid==$("#routeid").val()){
												 graphic.setSymbol(highrouteSymbol);
											    //markCenter = graphic.geometry;
												}else
												{
												   graphic.setSymbol(routeSymbol);
												}
										 }
											
									});
								   
								  // MayObject.markpoint(markCenter);
    				        }
						});
            
			 $('#tt').datagrid("loadData",data);
           });
	}
    function showGraphic() {
       showRouteList();
       showRoute();
       showCross();
	}
	function addGraphic(geometry) {
		
		var type = geometry.type;
		if (type === "polyline") {
			symbol = tb.lineSymbol;
		}
		var graphic = new esri.Graphic(geometry, routeSymbol);
		map.graphics.add(graphic);
		
	   $("#path").val(graphic.toJson().geometry.paths);
	   
	    if($("#routeid").val()=="")
	    {
	       enter();
	    }
	}
	 function DeleteRoute()
    {       
            if(mapState=="edit"){
      		if ($("#routeid").val() != "") {
				   $.messager.confirm('信息', '您确定删除吗?', function(r) {
					 if (r) {
								DelData( $("#routeid").val());//del
							   
							}
					 });
				} else {
						alert('请选择要删除的数据。');
				}
		}else
		{
		   $.messager.alert("提示","请在编辑状态下进行操作。");
		}		
								
    }
	function DelData(id)
      {
                var url = 'route!Del.action';
                var params = {
                           routeid:id             
                       };
                $.post(url, params,showGraphic, 'json');
       }
    function view()
	{
	  tb.deactivate();
	}
	function drawRoute()
	{
	     tb.activate(esri.toolbars.Draw.POLYLINE);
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
					var MyinfoTemplate = new esri.InfoTemplate();
					MyinfoTemplate.setTitle(data.rows[i].name);
					MyinfoTemplate.setContent(ShowWindonBase);

					var graphic = new esri.Graphic(myPoint);
					graphic.setSymbol(GetCommonCrossShap(data.rows[i].shap));
					if( mapState=="view"){
						graphic.setInfoTemplate(MyinfoTemplate);
					}
					graphic.setAttributes( {"ptype":"cross","ck":"0","crossid":data.rows[i].crossid,"shap":data.rows[i].shap});
					map.graphics.add(graphic);
		
             }
       
           });
	}
	function MapStateClick()
	{
	   $("#mapedit").click(function() {
	   			drawRoute(); 
	   			//$("#routeid").val("");
	   			mapState="edit";
	   			showGraphic();
	   			$("#mapedit").removeClass();
	            $("#mapedit").addClass("mapStateSelected");
	            $("#mapview").addClass("mapStateUnSelected");
	   });
	   $("#mapview").click(function() {
	       view();
	       mapState="view";
	       showGraphic();
	       $("#mapview").removeClass();
	       $("#mapview").addClass("mapStateSelected");
	       $("#mapedit").addClass("mapStateUnSelected");
	      });
	}
	function initPageStyle() {
		$("#map").height($(document).height()-33);
	}
	dojo.addOnLoad(init);
</script>

<!--说明：写编辑页面的注意：路段id:  $("#routeid").val(),经纬度： $("#path").val(),ex[[[123,123],[123,123]]] -->
<script type="text/javascript">
	function enter() {
	    if(mapState=="edit"){
	    if($("#path").val()!="" &&  $("#path").val()!=null)
	    {
		  openWin('#winEdit', '路段登记', 600, 420, 'SectionsEnter.jsp');
		}
		else
		{
		    alert('请选择未登记的路段');
		}
		}else
		{
		   $.messager.alert("提示","请在编辑状态下进行操作。");
		}		
					
	}
	function update(id) {
	   if(mapState=="edit"){
		var id = $("#routeid").val();
		
		if	(id!=null&&id!="")
		{
			openWin('#winEdit', '路段修改', 600, 420, 'route!init.action?routeid=' + id);
		}
		else
		{
			alert('您未选择路段或者您选择的路段未登记，请选择要修改的路段');
		}
		}else
		{
		   $.messager.alert("提示","请在编辑状态下进行操作。");
		}	
	}
	function addMap() {

		openWin('#winEdit', '专属图映射', 800, 400, 'diagramMap.jsp');
	}
	var longtitude="";
	var lattitude="";
	function reDraw() {
	    var id = $("#routeid").val();
	   
		if	(id!=null&&id!="")
		{
		    var gisloc = $("#path").val().split(",");
	
		    for(var i=0; i<gisloc.length;i++)
		    {
		       var h=i%2;
		      
		       if(h==0)
		       {
		         longtitude+=gisloc[i]+",";
		        }else
		        {
		          lattitude+=gisloc[i]+",";
		        }
		    }
		     longtitude=longtitude.substring(0,longtitude.length-1);
		     lattitude=lattitude.substring(0,lattitude.length-1);
		    var url = 'route!Repain.action';
       	 	var params = {
           	 routeid:$("#routeid").val(),
           	 geo_longtitude:longtitude,
           	 geo_latitude:lattitude
            }
            $.post(url, params,showRoute, 'json');
		}
		else
		{
			alert('您未选择路段或者您选择的路段未登记，请选择要重绘的路段');
		}
	}
	function inOut() {
		var id = $("#routeid").val();
		if	(id!=null&&id!="")
		{
			openWin('#winEdit', '出入口设置', 600, 300,
				'route!crossInit.action?routeid=' + id);
		}
		else
		{
			alert('您未选择路段或者您选择的路段未登记，请选择要修改的路段');
		}

	}
</script>
</html>
