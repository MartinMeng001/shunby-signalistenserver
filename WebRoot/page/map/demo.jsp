<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<%
String path = request.getContextPath();
%>

<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<html xmlns="http://www.w3.org/1999/xhtml">
	<head>
		<title>map demo</title>
	 <link rel="stylesheet" type="text/css" href="http://serverapi.arcgisonline.com/jsapi/arcgis/3.2/js/dojo/dijit/themes/claro/claro.css"/> 
    <link rel="stylesheet" type="text/css" href="http://serverapi.arcgisonline.com/jsapi/arcgis/3.2/js/esri/css/esri.css" /> 
     
    <style> 
      html, body { height: 100%; width: 100%; margin: 0; padding: 0; } 
      #map{padding:0;} 
    </style> 
    <script type="text/javascript">var djConfig = {parseOnLoad: true};</script> 
    <script type="text/javascript" src="http://serverapi.arcgisonline.com/jsapi/arcgis/?v=3.2"></script> 
    <script type="text/javascript"> 
      dojo.require("dijit.layout.BorderContainer"); 
      dojo.require("dijit.layout.ContentPane"); 
      dojo.require("esri.map"); 
      dojo.require("esri.dijit.InfoWindow"); 
      var map; 
 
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
        //Add the terrain service to the map. View the ArcGIS Online site for services http://arcgisonline/home/search.html?t=content&f=typekeywords:service     
        var basemap = new esri.layers.ArcGISDynamicMapServiceLayer(
				"http://192.168.0.193:6080/arcgis/rest/services/peking/MapServer");
		map.addLayer(basemap); 
         
        dojo.connect(map, 'onLoad', function(map) { 
          //resize the map when the browser resizes 
          dojo.connect(dijit.byId('map'), 'resize', map,map.resize); 
          map.infoWindow.resize(450, 350);
        });
        dojo.connect(map,"onLoad",drawSymbol); 
      } 
      function drawSymbol()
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
				"x" : 116.78723095754372,
				"y" : 39.90921207616627,
				"spatialReference" : {
					"wkid" : "WGS84"
				}
			}
		   }
            var symbol =  new esri.symbol.PictureMarkerSymbol({
                "url":"../../Image/annunciator.png",
                 "height":29,
                 "width":17,
                  "type":"esriPMS"
               });
               
        var MyinfoTemplate = new esri.InfoTemplate();
		MyinfoTemplate.setTitle("信号机");
		MyinfoTemplate.setContent("<b>名称: </b>1号信号机"
				+ "<b>描述: </b>信号机<br/><hr/>");
	    
	     var MyinfoTemplate2 = new esri.InfoTemplate();
		MyinfoTemplate2.setTitle("信号机2");
		MyinfoTemplate2.setContent("<b>名称: </b>1号信号机2"
				+ "<b>描述: </b>信号机2<br/><hr/>");	
				
        var graphic = new esri.Graphic(myPoint);
		graphic.setSymbol(symbol);
	    graphic.setInfoTemplate(MyinfoTemplate);
		map.graphics.add(graphic);
		
		var graphic2 = new esri.Graphic(myPoint2);
		graphic2.setSymbol(symbol);
	    graphic2.setInfoTemplate(MyinfoTemplate2);
		map.graphics.add(graphic2);
            
      }
      dojo.addOnLoad(init); 
    </script>
	</head>
	<body class="claro">
	   <div dojotype="dijit.layout.BorderContainer" design="headline" gutters="false" 
    style="width: 100%; height: 100%; margin: 0;"> 
      <div id="map" dojotype="dijit.layout.ContentPane" region="center" style="overflow:hidden;"> 
      </div> 
    </div> 
	 
	</body>
	
	
</html>
