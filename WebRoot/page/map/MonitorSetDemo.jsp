<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<%
	String path = request.getContextPath();
%>

<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<html xmlns="http://www.w3.org/1999/xhtml">
	<head>
		<title>监控</title>
		<meta http-equiv="Content-Type" content="text/html; charset=gb2312" />
        <link rel="stylesheet" type="text/css"
			href="http://serverapi.arcgisonline.com/jsapi/arcgis/3.1/js/dojo/dijit/themes/claro/claro.css"/>
		<style>
		.esriScalebar {padding: 20px 20px; }
        #map {padding: 0;}
       </style>
        
	</head>
	<body class="claro">
	   <table>
		<tr>
			<td width="100%" colspan="2">
				<table width="100%" border="0" cellspacing="0" cellpadding="0">
					<tr>
						<td id="mainMap" style="border: 1px solid #036aaf;">
							<table width="100%" border="0" cellspacing="0" cellpadding="0">
								<tr>
									<td align="left"
										style="font: 16px '微软雅黑'; font-weight: bold; color: #db0f04; background-color: #c9eafd"
										height="35px">
										&nbsp;&nbsp;&nbsp;&nbsp;监控-->交通监控
										&nbsp;&nbsp;&nbsp;&nbsp;<span> <button onclick=initToolbarPoint()>信号机</button> 
		                             <button onclick=initToolbarSelect()>选区</button>                 
		                             <button onclick=initToolbarPointLine()>Polyline</button> 
		                             <button onclick=initToolbarPolyGon()>Polygon</button> 
		                              <button onclick=tb.deactivate();>Deactivate</button>
		                             </span>
									</td>
									<td style="background-color: #c9eafd;" align="right">
										<table width="240" border="0" cellspacing="0" cellpadding="0">
											<tr>
												<td align="center" bgcolor="#1e4f94" height="25px"
													style="font: 16px '微软雅黑'; font-weight: bold; color: #f89923;">
													监控图层
												</td>
												<td width="3px"></td>
												<td align="center" bgcolor="#1e4f94"
													style="font: 14px '微软雅黑'; font-weight: bold; color: #f89923;">
													专属图层
												</td>
												<td width="3px"></td>
											</tr>
										</table>

									</td>
								</tr>
								<tr>
									<td colspan="2" id="mapArea">
										<div id="map" style="width:800px;height:600px">
										</div>
									</td>
								</tr>
							</table>
						</td>
						<td style="width: 300px" valign="top">
							<br />
							<b># of points in extent = <span id="inextent">0</span>
							</b>
							<div id="results"
								style="width: 300px; height: 200px; overflow: auto;">
							</div>
						</td>
					</tr>
				</table>

			</td>
		</tr>
		 </table>
	</body>
<script type="text/javascript">
	var djConfig = {
		parseOnLoad : true
	};
</script>
	<script type="text/javascript"
		src="http://serverapi.arcgisonline.com/jsapi/arcgis/?v=3.1"></script>
	<script type="text/javascript">
	dojo.require("dijit.layout.BorderContainer");
	dojo.require("dijit.layout.ContentPane");
	dojo.require("esri.map");
	dojo.require("esri.layers.agstiled");
	dojo.require("esri.toolbars.draw");
    dojo.require("esri.geometry");
    
	var map, tb,defaultSymbol, highlightSymbol;
    var handl=null;
    var handl1 =null;
	function init() {
	
		var initExtent = new esri.geometry.Extent( {
			"xmin" : 115.2694675,
			"ymin" : 39.3329715,
			"xmax" : 117.4693025,
			"ymax" : 41.165978499999994,
			"spatialReference" : {
				"wkid" : "WGS84"
			}
		});
		map = new esri.Map("map", {
			extent : initExtent,
			isPan : true,
			logo:false
		});
        
       var style={"color":[255,255,0,128],"size":15,"angle":0,"xoffset":0,"yoffset":0,"type":"esriSMS","style":"esriSMSDiamond",
	                   "outline":{"color":[0,0,0,255],"width":0.75,"type":"esriSLS","style":"esriSLSSolid"}};
        defaultSymbol = new esri.symbol.SimpleMarkerSymbol(style); 
        highlightSymbol = new esri.symbol.SimpleMarkerSymbol().setColor(new dojo.Color([255,0,0])); 
        
        
		dojo.connect(map, "onLoad", initToolbar);
		dojo.connect(map,"onLoad",showGraphic);
		dojo.connect(map, "onClick", function(evt) {
            dojo.forEach(map.graphics.graphics,function(graphic){ 
              graphic.setSymbol(defaultSymbol); 
            });
        });
		var basemap = new esri.layers.ArcGISTiledMapServiceLayer(
				"http://suyq-d:8399/arcgis/rest/services/peking/MapServer");
		map.addLayer(basemap);

	}
   function findPointsInExtent(extent) { 
        var results = []; 
        dojo.forEach(map.graphics.graphics,function(graphic){ 
          if (extent.contains(graphic.geometry)) { 
            graphic.setSymbol(highlightSymbol); 
            results.push(graphic.getContent()); 
          } 
          //else if point was previously highlighted, reset its symbology 
          else if (graphic.symbol == highlightSymbol) { 
            graphic.setSymbol(defaultSymbol); 
          } 
        }); 
         //display number of points in extent 
        dojo.byId("inextent").innerHTML = results.length; 
 
        //display list of points in extent 
        dojo.byId("results").innerHTML = "<table><tbody>" + results.join("") + "</tbody></table>"; 
        
        }
    
	function initToolbar(map) {
	    
	    dojo.connect(map.graphics, "onClick", function(evt) {
          dojo.stopEvent(evt);
           evt.graphic.setSymbol(highlightSymbol); 
        });
		tb = new esri.toolbars.Draw(map);
		handl=dojo.connect(tb, "onDrawEnd", addGraphic);
	}
	
	function initToolbarPoint() { 
	   DisActive();
        handl=dojo.connect(tb, "onDrawEnd", addGraphic);
        tb.activate(esri.toolbars.Draw.POINT); 
      } 
     function initToolbarPointLine() { 
         DisActive();
        handl=dojo.connect(tb, "onDrawEnd", addGraphic);
        tb.activate(esri.toolbars.Draw.POLYLINE);
      } 
       function initToolbarPolyGon() { 
          DisActive();
        handl=dojo.connect(tb, "onDrawEnd", addGraphic);
        tb.activate(esri.toolbars.Draw.POLYGON);
      } 
	function initToolbarSelect() { 
      //  var tb = new esri.toolbars.Draw(map);
        DisActive();
        handl1=dojo.connect(tb, "onDrawEnd", findPointsInExtent); 
        tb.activate(esri.toolbars.Draw.EXTENT); 
      } 
	function DisActive()
	{
	    if(handl!=null){ 
          dojo.disconnect(handl);
        }
        if(handl1!=null){
          dojo.disconnect(handl1);
        }
	}
    function showGraphic()
    {
        
	var myPoint = {
			"geometry" : {
				"x" : 116.38723095754372,
				"y" : 39.90921207616627,
				"spatialReference" : {
					"wkid" : "WGS84"
				}
			}
		}

		var myPoint2 = {
			"geometry" : {
				"x" : 116.39853339732141,
				"y" : 39.89939679951722,
				"spatialReference" : {
					"wkid" : "WGS84"
				}
			}
		}
		var path = {
			"geometry" : {
				"paths" : [ [ [ 116.62636678862967, 40.00676997740531 ],
						[ 116.621607866618, 39.996062402879076 ],
						[ 116.59424406505096, 39.96512940980328 ],
						[ 116.59424406505096, 39.95561156577996 ],
						[ 116.5978132565597, 39.93419641672749 ],
						[ 116.6049516395772, 39.919919650692506 ],
						[ 116.61684894460634, 39.90207369314878 ],
						[ 116.63350517164716, 39.88303800510214 ],
						[ 116.65016139868797, 39.871140700072985 ],
						[ 116.67395600874627, 39.86043312554675 ],
						[ 116.70607873232498, 39.85924339504383 ],
						[ 116.74771929992701, 39.86995096957007 ],
						[ 116.78817013702613, 39.88184827459922 ],
						[ 116.79173932853487, 39.89255584912546 ],
						[ 116.79292905903779, 39.910401806669185 ],
						[ 116.78935986752904, 39.92705803371 ],
						[ 116.7857906760203, 39.937765608236234 ],
						[ 116.76556525747074, 39.96274994879745 ],
						[ 116.7227349593658, 39.988924019861585 ],
						[ 116.70250954081624, 39.998441863884906 ],
						[ 116.68585331377542, 40.00201105539365 ],
						[ 116.67157654774044, 40.00676997740531 ],
						[ 116.66205870371712, 40.01033916891406 ],
						[ 116.6525408596938, 40.01033916891406 ],
						[ 116.64302301567048, 40.00676997740531 ],
						[ 116.63350517164716, 40.00320078589657 ],
						[ 116.62755651913258, 40.00795970790823 ] ] ],
				"spatialReference" : {
					"wkid" : "WGS84"
				}
			}
		}

		var path2 = {
			"geometry" : {
				"paths" : [ [ [ 116.34559038994169, 39.86816637381568 ],
						[ 116.34291349631013, 39.86638177806131 ],
						[ 116.34529295731596, 39.86608434543558 ],
						[ 116.34767241832179, 39.865489480184124 ],
						[ 116.35005187932762, 39.864894614932666 ],
						[ 116.35243134033345, 39.86429974968121 ],
						[ 116.35481080133928, 39.86429974968121 ],
						[ 116.35778512759657, 39.86429974968121 ],
						[ 116.3601645886024, 39.86429974968121 ],
						[ 116.36284148223396, 39.864894614932666 ],
						[ 116.36522094323979, 39.865192047558395 ],
						[ 116.36789783687135, 39.865489480184124 ],
						[ 116.37027729787718, 39.86608434543558 ],
						[ 116.37414392201165, 39.8672740759385 ],
						[ 116.37801054614613, 39.86846380644141 ],
						[ 116.38039000715196, 39.86846380644141 ],
						[ 116.38276946815779, 39.867571508564225 ],
						[ 116.38514892916362, 39.86638177806131 ],
						[ 116.38752839016945, 39.86578691280985 ],
						[ 116.38990785117528, 39.865489480184124 ],
						[ 116.39139501430392, 39.86311001917829 ],
						[ 116.39198987955538, 39.86073055817246 ],
						[ 116.3931796100583, 39.85835109716663 ],
						[ 116.3931796100583, 39.855674203535074 ],
						[ 116.3931796100583, 39.852699877277786 ],
						[ 116.3931796100583, 39.850320416271955 ],
						[ 116.3931796100583, 39.84704865738894 ],
						[ 116.3931796100583, 39.84437176375738 ],
						[ 116.3931796100583, 39.84110000487436 ],
						[ 116.3931796100583, 39.83872054386853 ],
						[ 116.3931796100583, 39.8363410828627 ],
						[ 116.39347704268402, 39.83396162185687 ],
						[ 116.39347704268402, 39.83158216085104 ],
						[ 116.39347704268402, 39.82920269984521 ],
						[ 116.39377447530975, 39.82682323883938 ],
						[ 116.39407190793548, 39.82384891258209 ],
						[ 116.39436934056121, 39.82146945157626 ],
						[ 116.39466677318694, 39.81908999057043 ],
						[ 116.3952616384384, 39.8167105295646 ],
						[ 116.39645136894131, 39.81433106855877 ],
						[ 116.39793853206996, 39.8167105295646 ],
						[ 116.39793853206996, 39.81938742319616 ],
						[ 116.39823596469568, 39.82265918207918 ],
						[ 116.39764109944423, 39.82503864308501 ],
						[ 116.39764109944423, 39.82741810409084 ],
						[ 116.39764109944423, 39.82979756509667 ],
						[ 116.39704623419277, 39.8321770261025 ],
						[ 116.39704623419277, 39.83455648710833 ],
						[ 116.39704623419277, 39.83693594811416 ],
						[ 116.39704623419277, 39.83931540911999 ],
						[ 116.39704623419277, 39.84169487012582 ],
						[ 116.39704623419277, 39.84407433113165 ],
						[ 116.39674880156704, 39.84675122476321 ],
						[ 116.39645136894131, 39.84913068576904 ],
						[ 116.39645136894131, 39.85151014677487 ],
						[ 116.39645136894131, 39.8538896077807 ],
						[ 116.39615393631558, 39.85626906878653 ],
						[ 116.39615393631558, 39.85864852979236 ],
						[ 116.39615393631558, 39.86102799079819 ],
						[ 116.39615393631558, 39.86340745180402 ],
						[ 116.39615393631558, 39.86578691280985 ],
						[ 116.39585650368985, 39.86816637381568 ],
						[ 116.39496420581267, 39.87054583482151 ],
						[ 116.3931796100583, 39.87292529582734 ],
						[ 116.39080014905246, 39.8735201610788 ],
						[ 116.38425663128643, 39.8735201610788 ],
						[ 116.3818771702806, 39.87411502633026 ],
						[ 116.37890284402331, 39.87411502633026 ],
						[ 116.37444135463738, 39.87381759370453 ],
						[ 116.37206189363155, 39.87381759370453 ],
						[ 116.36760040424562, 39.87322272845307 ],
						[ 116.36522094323979, 39.87292529582734 ],
						[ 116.36194918435677, 39.872627863201615 ],
						[ 116.35956972335094, 39.87203299795016 ],
						[ 116.35719026234511, 39.87203299795016 ],
						[ 116.35481080133928, 39.87173556532443 ],
						[ 116.35243134033345, 39.87084326744724 ],
						[ 116.35005187932762, 39.870248402195784 ],
						[ 116.34767241832179, 39.8693561043186 ],
						[ 116.34529295731596, 39.86876123906714 ],
						[ 116.34350836156159, 39.8672740759385 ] ] ],
				"spatialReference" : {
					"wkid" : "WGS84"
				}
			}
		}

		var style = {
			"color" : [ 255, 255, 0, 128 ],
			"size" : 15,
			"angle" : 0,
			"xoffset" : 0,
			"yoffset" : 0,
			"type" : "esriSMS",
			"style" : "esriSMSDiamond",
			"outline" : {
				"color" : [ 0, 0, 0, 255 ],
				"width" : 0.75,
				"type" : "esriSLS",
				"style" : "esriSLSSolid"
			}
		};
		MySymbol = new esri.symbol.SimpleMarkerSymbol(style);

		var MyinfoTemplate = new esri.InfoTemplate();
		MyinfoTemplate.setTitle("信号机");
		MyinfoTemplate.setContent("<b>名称: </b>1号信号机"
				+ "<b>描述: </b>信号机<br/><hr/>");

		var MyinfoTemplateRoad = new esri.InfoTemplate();
		MyinfoTemplateRoad.setTitle("解放路");
		MyinfoTemplateRoad.setContent("<b>名称: </b>解放路"
				+ "<b>描述: </b>解放路全长2km<br/><hr/>");

		var graphic = new esri.Graphic(myPoint);
		graphic.setSymbol(MySymbol);
		graphic.setInfoTemplate(MyinfoTemplate);

		map.graphics.add(graphic);

		var graphic2 = new esri.Graphic(myPoint2);
		graphic2.setSymbol(MySymbol);
		graphic2.setInfoTemplate(MyinfoTemplate);
		map.graphics.add(graphic2);

		var graphicpath = new esri.Graphic(path);
		graphicpath.setSymbol(MySymbol);
		graphicpath.setInfoTemplate(MyinfoTemplate);
		map.graphics.add(graphicpath);

		var graphicpath2 = new esri.Graphic(path2);
		graphicpath2.setSymbol(MySymbol);
		graphicpath2.setInfoTemplate(MyinfoTemplateRoad);
		map.graphics.add(graphicpath2);

	}
	function addGraphic(geometry) {
		var symbol = new esri.symbol.SimpleMarkerSymbol(
				esri.symbol.SimpleMarkerSymbol.STYLE_DIAMOND, 20,
				new esri.symbol.SimpleLineSymbol(
						esri.symbol.SimpleLineSymbol.STYLE_SOLID,
						new dojo.Color( [ 0, 0, 0 ]), 1), new dojo.Color( [
						255, 255, 0, 0.5 ]));
						
		
	   	var type = geometry.type; 
          if (type === "line" || type === "polyline") { 
            symbol = tb.lineSymbol; 
          } 
          if (type === "polygon") { 
            symbol = tb.fillSymbol; 
          } 
 
        var graphic = new esri.Graphic(geometry, symbol);
        var graphicStr=dojo.toJson(graphic.toJson());
        var arr=eval('('+graphicStr.toString()+')');
        
        var infoTemplate = new esri.InfoTemplate(); 
        infoTemplate.setTitle("路口"); 
        infoTemplate.setContent("<b>名称: </b>路口1<br/>" 
        + "<b>形状: </b>十字路口<br/><b>经度:</b>"+graphicStr+"<br/><b>纬度:</b>"+arr.geometry.y+"<br/>"); 
        graphic.setInfoTemplate(infoTemplate);

		map.graphics.add(graphic);
	}
	dojo.addOnLoad(init);
</script>

</html>
