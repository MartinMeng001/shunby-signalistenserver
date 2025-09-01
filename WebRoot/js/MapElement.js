var map, tb,defaultSymbol, highlightSymbol,defaultLine,highlightLine;
var coutdownSymbol,errorSymbol,wightbg,singleSymbol,phaseSysmbol;

var mapurl;
var wkid;
var mapid=2;
var maplaver= 3;

var xmin=115.2694675,xmax=117.4693025;
var ymin =39.3329715,ymax=41.16597849999999;
/*********绿通信号机定义**********************/
var annunciatorSymbol,highlightAnnunciatorSymbol;
var crossSymbol,highlightCrossSymbol;
var routeSymbol,highlightSymbol;
var roadSymbol,trunkSymbol,guardSymbol,crossCountZeroSymbol,crossPhaseSymbol,shap1map,shap2map,shap3map,shap4map,shap5map,shap6map,shap7map;
var crossSymbol1,crossSymbol2,crossSymbol3,crossSymbol4,crossSymbol5,crossSymbol6,crossSymbol7;
var highlightCrossSymbol1,highlightCrossSymbol2,highlightCrossSymbol3,highlightCrossSymbol4,highlightCrossSymbol5,highlightCrossSymbol6,highlightCrossSymbol7; 

var crossInfo,roadInfo,singleInfo;
var markCenter=undefined;
function InitMap(data)
{

	mapurl="http://"+data.gisserver+"/arcgis/rest/services/"+data.gispublish+"/MapServer";
	wkid=data.coordinatesys.toString();
	var initExtent = new esri.geometry.Extent( {
		"xmin" : xmin,
		"ymin" : ymin,
		"xmax" : xmax,
		"ymax" : ymax,
		"spatialReference" : {
		"wkid" : wkid
		}
	});
	map = new esri.Map("map", {
			extent : initExtent,
			isPan : true,
			logo : false
		});
	
	var basemap = new esri.layers.ArcGISTiledMapServiceLayer(
		mapurl);
	map.addLayer(basemap);
	
	errorSymbol = MayObject.CreatePointSymbole("../../../Image/mapico/errorSignal.png",16,16);
	coutdownSymbol = MayObject.CreatePointSymbole("../../../Image/mapico/timepiece.png",20,41);
	defaultSymbol = MayObject.CreatePointSymbole("../../../Image/signal_normal_32.png",16,16);  
	highSignal=MayObject.CreatePointSymbole("../../../Image/mapico/highSignal.png",16,16); 
	annunciatorSymbol= MayObject.CreatePointSymbole("../../../Image/mapico/annunciatorView.png",40,40);   
	highlightAnnunciatorSymbol=MayObject.CreatePointSymbole("../../../Image/mapico/annunciatorView_s.png",40,40);  
    
	crossSymbol= MayObject.CreatePointSymbole("../../../Image/crossAndSignal/roadshape1.png",20,20); //
	crossSymbol1= MayObject.CreatePointSymbole("../../../Image/crossAndSignal/roadshape1.png",20,20); 
	crossSymbol2= MayObject.CreatePointSymbole("../../../Image/crossAndSignal/roadshape_2.png",20,20);
	crossSymbol3= MayObject.CreatePointSymbole("../../../Image/crossAndSignal/roadshape_3.png",20,20);
	crossSymbol4= MayObject.CreatePointSymbole("../../../Image/crossAndSignal/roadshape_4.png",20,20);
	crossSymbol5= MayObject.CreatePointSymbole("../../../Image/crossAndSignal/roadshape_5.png",20,20);
	crossSymbol6= MayObject.CreatePointSymbole("../../../Image/crossAndSignal/roadshape_6.png",20,20);
	crossSymbol7= MayObject.CreatePointSymbole("../../../Image/crossAndSignal/roadshape_7.png",20,20);

	highlightCrossSymbol= MayObject.CreatePointSymbole("../../../Image/crossAndSignal/roadshape11.png",20,20); //
	highlightCrossSymbol1= MayObject.CreatePointSymbole("../../../Image/crossAndSignal/roadshape11.png",20,20); 
	highlightCrossSymbol2= MayObject.CreatePointSymbole("../../../Image/crossAndSignal/roadshape_2-1.png",20,20); 
	highlightCrossSymbol3= MayObject.CreatePointSymbole("../../../Image/crossAndSignal/roadshape_3-1.png",20,20); 
	highlightCrossSymbol4= MayObject.CreatePointSymbole("../../../Image/crossAndSignal/roadshape_4-1.png",20,20); 
	highlightCrossSymbol5= MayObject.CreatePointSymbole("../../../Image/crossAndSignal/roadshape_5-1.png",20,20);
	highlightCrossSymbol6= MayObject.CreatePointSymbole("../../../Image/crossAndSignal/roadshape_6-1.png",20,20); 
	highlightCrossSymbol7= MayObject.CreatePointSymbole("../../../Image/crossAndSignal/roadshape_7-1.png",20,20); 
	
	crossCountZeroSymbol=MayObject.CreatePointSymbole("../../../Image/mapico/crossCountZero.png",61,41);

	crossPhaseSymbol = MayObject.CreatePointSymbole("../../../Image/mapico/cross40.png",40,40);

	shap1map= MayObject.CreatePointSymbole("../../../Image/mapico/cross1.png",40,40);
	shap2map= MayObject.CreatePointSymbole("../../../Image/mapico/cross2.png",40,40);
	shap3map= MayObject.CreatePointSymbole("../../../Image/mapico/cross3.png",40,40);
	shap4map= MayObject.CreatePointSymbole("../../../Image/mapico/cross4.png",40,40);
	shap5map= MayObject.CreatePointSymbole("../../../Image/mapico/cross5.png",40,40);
	shap6map= MayObject.CreatePointSymbole("../../../Image/mapico/cross6.png",40,40);
	shap7map= MayObject.CreatePointSymbole("../../../Image/mapico/cross7.png",40,40);
	
	
	crossCountZeroSymbol1=MayObject.CreatePointSymbole("../../../Image/mapico/crossCountZero1.png",61,41);
	crossCountZeroSymbol2=MayObject.CreatePointSymbole("../../../Image/mapico/crossCountZero2.png",61,41);
	crossCountZeroSymbol3=MayObject.CreatePointSymbole("../../../Image/mapico/crossCountZero3.png",61,41);
	crossCountZeroSymbol4=MayObject.CreatePointSymbole("../../../Image/mapico/crossCountZero4.png",61,41);
	crossCountZeroSymbol5=MayObject.CreatePointSymbole("../../../Image/mapico/crossCountZero5.png",61,41);
	crossCountZeroSymbol6=MayObject.CreatePointSymbole("../../../Image/mapico/crossCountZero6.png",61,41);
	crossCountZeroSymbol7=MayObject.CreatePointSymbole("../../../Image/mapico/crossCountZero7.png",61,41);
		
	routeSymbol=MayObject.CreateLineSymbole(102, 202, 152, 3.5);
	highrouteSymbol=MayObject.CreateLineSymbole(61, 108, 218, 3.5);
	
	roadSymbol = MayObject.CreateLineSymbole(0, 0, 255, 3.5);
	trunkSymbol =MayObject.CreateLineSymbole(0, 165, 35, 3.5);
	guardSymbol = MayObject.CreateLineSymbole(255, 0, 0, 3.5);
	
	dojo.connect(map, "onLoad", function(){MayObject.setcenter()});
	
}
function GetCommonCrossShap(shap)
{
	
	switch(Number(shap))
	{
	   case 1:
		   return crossSymbol1;
	   case 2:
		   return crossSymbol2;
	   case 3:
		   return crossSymbol3;
	   case 4:
		   return crossSymbol4;
	   case 5:
		   return crossSymbol5;
	   case 6:
		   return crossSymbol6;
	   case 7:
		   return crossSymbol7;
	   default:
		   return crossSymbol1;
	}
	
}
function GetHighCrossShap(shap)
{
	switch(Number(shap))
	{
	   case 1:
		   return highlightCrossSymbol1;
	   case 2:
		   return highlightCrossSymbol2;
	   case 3:
		   return highlightCrossSymbol3;
	   case 4:
		   return highlightCrossSymbol4;
	   case 5:
		   return highlightCrossSymbol5;
	   case 6:
		   return highlightCrossSymbol6;
	   case 7:
		   return highlightCrossSymbol7;
	   default:
		   return highlightCrossSymbol1;
	}
	
}
function showCrossInfo(data)
{
	  var ShowWindonBase = "<table width='220' border='0' cellspacing='0' cellpadding='0'>"+
			  " <tr>"+
			  "<td  width='80px'>路口名称：</td>"+
			  "<td width='80px'>"+data.name+"</td><td align='right' class='infobgSingle' rowspan='4'><td>"+
			  "</tr>"+
			  "<tr>"+
              "<td class='emptyRowHeight'>&nbsp;</td>"+
              "<td></td>"+
              "</tr>"+
			  "<tr>"+
			  "<td>路口编号:</td>"+
			  "<td>"+data.code+"</td>"+
			  "</tr>"+
			  "<tr>"+
			  "<td>&nbsp;</td>"+
			  "<td></td>"+
			  "</tr>"+
			  "</table>";
	  return ShowWindonBase;
}
function showRouteInfo(data)
{
		var ShowWindonBase = "<table width='220' border='0' cellspacing='0' cellpadding='0'>"+
			    "<tr>"+
			    "<td  width='80px'>路段名称：</td>"+
			     "<td width='80px'>"+data.name+"</td><td align='right' class='infobgSingle' rowspan='4'><td>"+
			    "</tr>"+
			    "<tr>"+
			    "<td class='emptyRowHeight'>&nbsp;</td>"+
			    "<td></td>"+
			    "</tr>"+
			    "<tr>"+
			    "<td>路段长度:</td>"+
			    "<td>"+data.length+"(米)</td>"+
			    "</tr>"+
			    "<tr>"+
			    "<td>&nbsp;</td>"+
			    "<td></td>"+
			    "</tr>"+
			    "</table>";
		return ShowWindonBase;
}
function showSingleInfo(data)
{
	 ShowWindonBase = "<table width='220' border='0' cellspacing='0' cellpadding='0'>"+
		     " <tr>"+
		     "<td  width='40px'>编号：</td>"+
		     "<td width='60px'>"+data.scode+"</td><td align='right' class='infobgSingle' rowspan='6'><td>"+
		     "</tr>"+
		     "<tr>"+
		     "<td class='emptyRowHeight'>&nbsp;</td>"+
		     "<td></td>"+
		     "</tr>"+
		     "<tr>"+
		     "<td>IP:</td>"+
		     "<td>"+data.ip+"</td>"+
		     "</tr>"+
		    
		     "<tr>"+
		     "<td class='emptyRowHeight'>&nbsp;</td>"+
		     "<td></td>"+
		     "</tr>"+
		     "<tr>"+
		     "<td>MAC:</td>"+
		     "<td>"+data.mac+"</td>"+
		     "</tr>"+
		     "<tr>"+
		     "<td>&nbsp;</td>"+
		     "<td></td>"+
		     "</tr>"+
		     "</table>";
		return ShowWindonBase;
}
function CreateMapPic(title,infowindow,geometry,styleType)
{
	var MyinfoTemplate = new esri.InfoTemplate();
	MyinfoTemplate.setTitle(title);
	MyinfoTemplate.setContent(infowindow);

	var graphic = new esri.Graphic(geometry);
	graphic.setSymbol(styleType);
	graphic.setInfoTemplate(MyinfoTemplate);
	
	return graphic;
	
}
function CreateMapPicWithoutInfo(geometry,styleType)
{
	
	var graphic = new esri.Graphic(geometry);
	graphic.setSymbol(styleType);
	return graphic;
	
}
function CreateSimpleMapPic(geometry,styleType)
{
	var graphic = new esri.Graphic(geometry);
	graphic.setSymbol(styleType);	
	return graphic;
}
function SetDefaultStyle(graphicsResult, styleType)
{
	dojo.forEach(graphicsResult,function(graphic){ 
        graphic.setSymbol(styleType); 
    });
}
function SetDefaultCrossStyle(graphicsResult)
{
	dojo.forEach(graphicsResult,function(graphic){ 
        graphic.setSymbol(GetCommonCrossShap(graphic.attributes.shap)); 
    });
}
function removeGraphics(graphicsResult)
{
	dojo.forEach(graphicsResult,function(graphic){ 
		 map.graphics.remove(graphic);
    });
}
function createPoint(x,y)
{
	var myPoint = {
			"geometry" : {
			"x" : x,
			"y" :y,
			"spatialReference" : {
				"wkid" : "WGS84"
							}
					}
				}
    return myPoint;
}
function SetDefault()
{
    dojo.forEach(map.graphics.graphics,function(graphic){ 
   	      if(graphic.attributes.ptype=="route")
   		 		 {
   		 			 graphic.setSymbol(defaultLine); 
   		 		  }else
   		   {
   		 	  graphic.setSymbol(defaultSymbol); 
   		   }
          								
     });
}
function GetPhaseSymbole(type)
{
	var phaseSymbole;
	var url='';
	 switch(type)
	 {
	   case "0_1":
	        url= "../../../Image/PhaseImage/North/north_straight_red.png";
	    	break;
	    case "0_2":
	        url= "../../../Image/PhaseImage/North/north_straight_yellow.png";
	    	break;
	    case "0_4":
    	    url= "../../../Image/twinkle/North-s/north_straight_yellow.gif";
    		break;
	    case "0_3":
	    	 url= "../../../Image/PhaseImage/North/north_straight_green.png";
    		break;
	    case "0_5":
	        url= "../../../Image/twinkle/North-s/north_straight_green.gif";
	    	break;
	    
	    case "1_1":
	        url= "../../../Image/PhaseImage/North/north_left_red.png";
	    	break;
	    case "1_2":
	        url= "../../../Image/PhaseImage/North/north_left_yellow.png";
	    	break;
	    case "1_4":
    	    url= "../../../Image/twinkle/North-s/north_left_yellow.gif";
    		break;
	    case "1_3":
	    	 url= "../../../Image/PhaseImage/North/north_left_green.png";
    		break;
	    case "1_5":
	        url= "../../../Image/twinkle/North-s/north_left_green.gif";
	    	break;
	   
	    case "2_1":
	        url= "../../../Image/PhaseImage/East/east_straight_red.png";
	    	break;
	    case "2_2":
	        url= "../../../Image/PhaseImage/East/east_straight_yellow.png";
	    	break;
	    case "2_4":
    	    url= "../../../Image/twinkle/East-s/east_straight_yellow.gif";
    		break;
	    case "2_3":
	    	 url= "../../../Image/PhaseImage/East/east_straight_green.png";
    		break;
	    case "2_5":
	        url= "../../../Image/twinkle/East-s/east_straight_green.gif";
	    	break;
	    
	    case "3_1":
	        url= "../../../Image/PhaseImage/East/east_left_red.png";
	    	break;
	    case "3_2":
	        url= "../../../Image/PhaseImage/East/east_left_yellow.png";
	    	break;
	    case "3_4":
    	    url= "../../../Image/twinkle/East-s/east_left_yellow.gif";
    		break;
	    case "3_3":
	    	 url= "../../../Image/PhaseImage/East/east_left_green.png";
    		break;
	    case "3_5":
	        url= "../../../Image/twinkle/East-s/east_left_green.gif";
	    	break;
	   
	    case "4_1":
	        url= "../../../Image/PhaseImage/South/south_straight_red.png";
	    	break;
	    case "4_2":
	        url= "../../../Image/PhaseImage/South/south_straight_yellow.png";
	    	break;
	    case "4_4":
    	    url= "../../../Image/twinkle/South-s/south_straight_yellow.gif";
    		break;
	    case "4_3":
	    	 url= "../../../Image/PhaseImage/South/south_straight_green.png";
    		break;
	    case "4_5":
	        url= "../../../Image/twinkle/South-s/south_straight_green.gif";
	    	break;
	    
	    case "5_1":
	        url= "../../../Image/PhaseImage/South/south_left_red.png";
	    	break;
	    case "5_2":
	        url= "../../../Image/PhaseImage/South/south_left_yellow.png";
	    	break;
	    case "5_4":
    	    url= "../../../Image/twinkle/South-s/south_left_yellow.gif";
    		break;
	    case "5_3":
	    	 url= "../../../Image/PhaseImage/South/south_left_green.png";
    		break;
	    case "5_5":
	        url= "../../../Image/twinkle/South-s/south_left_green.gif";
	    	break;
	    
	    case "6_1":
	        url= "../../../Image/PhaseImage/West/west_straight_red.png";
	    	break;
	    case "6_2":
	        url= "../../../Image/PhaseImage/West/west_straight_yellow.png";
	    	break;
	    case "6_4":
    	    url= "../../../Image/twinkle/West-s/west_straight_yellow.gif";
    		break;
	    case "6_3":
	    	 url= "../../../Image/PhaseImage/West/west_straight_green.png";
    		break;
	    case "6_5":
	        url= "../../../Image/twinkle/West-s/west_straight_green.gif";
	    	break;
	    
	    case "7_1":
	        url= "../../../Image/PhaseImage/West/west_left_red.png";
	    	break;
	    case "7_2":
	        url= "../../../Image/PhaseImage/West/west_left_yellow.png";
	    	break;
	    case "7_4":
    	    url= "../../../Image/twinkle/West-s/west_left_yellow.gif";
    		break;
	    case "7_3":
	    	 url= "../../../Image/PhaseImage/West/west_left_green.png";
    		break;
	    case "7_5":
	        url= "../../../Image/twinkle/West-s/west_left_green.gif";
	    	break;
	    	
	 }
	 phaseSymbole =  new esri.symbol.PictureMarkerSymbol({
			"url":url,
			"height":12,
			"width":12,
			"type":"esriPMS"
		});
	 return phaseSymbole;
}
function SetAllPicDefault()
{
   dojo.forEach(map.graphics.graphics,function(graphic){ 
         graphic.setSymbol(defaultSymbol); 
       });
}
var MayObject={
   InitLever:3,
   CreatePointSymbole:function(url,height,width){
	return new esri.symbol.PictureMarkerSymbol({
	   	 "url":url,
	     "height":height,
	     "width":width,
	     "type":"esriPMS"
	 });},
   CreateLineSymbole:function(r,g,b, width){
	 return new esri.symbol.SimpleLineSymbol(
				esri.symbol.SimpleLineSymbol.STYLE_SOLID, new dojo.Color( [
				                                           				r, g, b ]), width);
	 
	},
	disableMapZoom :function()
	{
	    map.disableScrollWheelZoom();
        map.disableDoubleClickZoom();
        map.disableShiftDoubleClickZoom();
        map.hideZoomSlider();
	},
	setcenter:function()
	{
		var x =(xmin+xmax)/2+0.01895837160189;
		var y = (ymin+ymax)/2-0.36070845856431;
		var centerMpoint= createPoint(116.46099424872448 ,39.911591537172086);
		var cnterPoint=  new esri.Graphic(centerMpoint);
		map.setLevel(this.InitLever);
		map.centerAt(cnterPoint.geometry);
		
	},
	markpoint: function(point)
	{
		 if(point!=undefined)
			 map.centerAndZoom(point, 3);
	}
}
