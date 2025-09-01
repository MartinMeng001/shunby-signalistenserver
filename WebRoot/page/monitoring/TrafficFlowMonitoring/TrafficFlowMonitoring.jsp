<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<%
	String path = request.getContextPath();
%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8" />
    <title>交通流监控</title>
    <link rel="stylesheet" type="text/css" href="../../../CSS/PublicUI.css">
    <link href="../../../CSS/nav.css" rel="stylesheet" type="text/css" />
    <link href="../../../CSS/MasterCss.css" rel="stylesheet" type="text/css" />
    <link rel="stylesheet" href="../../../CSS/css3buttons.css" type="text/css"></link>
    <link rel="stylesheet" href="../../../CSS/commanTable.css" type="text/css"></link>
    <link rel="stylesheet" href="../../../CSS/dropable.css" type="text/css"></link>
    <link rel="stylesheet" href="../../../CSS/stylesheets/simulation.css" type="text/css"/>
   	<link rel="stylesheet" type="text/css" href="../../../js/arcgis/claro.css" />
    <link rel="stylesheet" href="../../../jeasyui/thems/gray/easyui.css" type="text/css"/>
    <link rel="stylesheet" href="../../../jeasyui/thems/icon.css" type="text/css"></link>
     <link rel="stylesheet" href="../../../CSS/Common.css" type="text/css"></link>
    <style type="text/css">
        .trrafficstatebg
        {
            -webkit-border-radius: 6px;
            float: right;
            margin-right: 400px;
            padding: 0px;
            border: 1px solid #515661;
            height: 20px;
        }
        
    </style>
</head>
<body class="claro">
<div style="background:white">
    <div class="contentareafull">
        <table cellpadding="0" cellspacing="0" border="0" class="listtable">
            <tr>
                <td class="mapArea" valign="top">
                    <div id="map" style="width:100%">
                        <div style="padding-top: 0px;padding-right:302px;  position: absolute; right:0; z-index: 4;">
                		<span class="unblocked" style="-webkit-border-radius: 6px 0px 0px 6px;" id="unblocked">畅通</span>
                		<span class="baseunblocked" id="baseunblocked">基本畅通</span> <span class="lesscrowded" id="lesscrowded">轻度拥堵</span> 
                		<span class="basecrowded" id="basecrowded">中度拥堵</span> <span class="crowded" id="crowded">严重拥堵</span> 
                		<span class="nodata"
                   		 style="-webkit-border-radius: 0px 6px 6px 0px;">暂无数据</span>
            			</div>
                    </div>
                </td>
                <td class="operatelistarea" valign="top">
                    <table cellpadding="0" cellspacing="0" border="0" width="100%">
                        <tr>
                            <td style="width: 100%">
                                <table width="95%" border="0" cellspacing="0" cellpadding="0" class="mainTrafficTable">
                                    <tr>
                                        <td colspan="4" class="empty_tr">
                                        </td>
                                    </tr>
                                    <tr>
                                        <td style="width: 5px">
                                        </td>
                                        <td colspan="3" class="mainTrafficTittle">
                                         	   快速路，主干道，路况
                                        </td>
                                    </tr>
                                    <tr>
                                        <td colspan="4" class="empty_tr">
                                        </td>
                                    </tr>
                                    <tr>
                                        <td style="width: 5px">
                                        </td>
                                        <td>
                                            <span class="unblocked" id="mainunblocked">畅通</span>
                                        </td>
                                        <td>
                                            <span class="baseunblocked" id="mainbaseunblocked">基本畅通</span>
                                        </td>
                                        <td>
                                            <span class="lesscrowded" id="mainlesscrowded">轻度拥堵</span>
                                        </td>
                                     </tr>
                                     <tr>
                                        <td colspan="4" class="empty_tr">
                                        </td>
                                    </tr>
                                    <tr>
                                        <td style="width: 5px">
                                        </td>
                                        <td>
                                            <span class="unblockedtxt" id="mainunblockednum">0</span>
                                        </td>
                                        <td>
                                            <span class="baseunblockedtxt" id="mainbaseunblockednum">0</span>
                                        </td>
                                        <td>
                                            <span class="lesscrowdedtxt" id="mainlesscrowdednum">0</span>
                                        </td>
                                      </tr>
                                     <tr>
                                        <td colspan="4" class="empty_tr">
                                        </td>
                                    </tr>
                                    <tr>
                                        <td style="width: 5px">
                                        </td>
                                        <td>
                                            <span class="basecrowded" id="mainbasecrowded">中度拥堵</span>
                                        </td>
                                        <td>
                                            <span class="crowded" id="maincrowded">严重拥堵</span>
                                        </td>
                                        <td></td>
                                        
                                    </tr>
                                    <tr>
                                        <td colspan="4" class="empty_tr">
                                        </td>
                                    </tr>
                                    
                                    <tr>
                                        <td style="width: 5px">
                                        </td>
                                        <td>
                                            <span class="basecrowdedtxt" id="mainbasecrowdednum">0</span>
                                        </td>
                                        <td>
                                            <span class="crowdedtxt" id="maincrowdednum">0</span>
                                        </td>
                                        <td></td>
                                    </tr>
                                    <tr>
                                        <td colspan="4" class="empty_tr">
                                        </td>
                                    </tr>
                                    <tr>
                                        <td style="width: 5px">
                                        </td>
                                        <td colspan="3" class="mainTrafficTittle">
                                          	  次干道，支路，路况
                                        </td>
                                    </tr>
                                    <tr>
                                        <td colspan="4" class="empty_tr">
                                        </td>
                                    </tr>
                                    <tr>
                                        <td style="width: 5px">
                                        </td>
                                        <td>
                                            <span class="unblocked" id="secondaryUnblocked">畅通</span>
                                        </td>
                                        <td>
                                            <span class="baseunblocked" id="secondaryBaseunblocked">基本畅通</span>
                                        </td>
                                        <td>
                                            <span class="lesscrowded" id="secondaryLesscrowded">轻度拥堵</span>
                                        </td>
                                      </tr>
                                       <tr>
                                        <td colspan="4" class="empty_tr">
                                        </td>
                                    </tr>
                                      <tr>
                                        <td style="width: 5px">
                                        </td>
                                        <td>
                                            <span class="unblockedtxt" id="secondaryunblockednum">0</span>
                                        </td>
                                        <td>
                                            <span class="baseunblockedtxt" id="secondarybaseunblockednum">0</span>
                                        </td>
                                        <td>
                                            <span class="lesscrowdedtxt" id="secondarylessscrowdednum">0</span>
                                        </td>
                                      </tr>
                                    <tr>
                                        <td colspan="4" class="empty_tr">
                                        </td>
                                    </tr>
                                    <tr>
                                        <td style="width: 5px">
                                        </td>
                                         <td>
                                            <span class="basecrowded" id="secondaryBasecrowded">中度拥堵</span>
                                        </td>
                                        <td>
                                            <span class="crowded" id="secondaryCrowded">严重拥堵</span>
                                        </td>
                                        <td></td>
                                    </tr>
                                    <tr>
                                        <td colspan="4" class="empty_tr">
                                        </td>
                                    </tr>
                                    
                                    <tr>
                                        <td style="width: 5px">
                                        </td>
                                        <td>
                                            <span class="basecrowdedtxt" id="secondarybasecrowdednum">0</span>
                                        </td>
                                        <td>
                                            <span class="crowdedtxt" id="secondarycrowdednum">0</span>
                                        </td>
                                        <td></td>
                                    </tr>
                                    <tr>
                                        <td colspan="4" class="empty_tr">
                                        </td>
                                    </tr>
                                </table>
                                <div id="tt" class="easyui-tabs" style="width: 300px; height: 250px;">
                                    <div title="道路" style="padding: 20px;">
                                        <table id="tt">
                                        </table>
                                    </div>
                                </div>
                            </td>
                        </tr>
                    </table>
                </td>
            </tr>
        </table>
    </div>
    </div>
</body>
<script type="text/javascript" src="../../../jeasyui/jquery-1.7.2.min.js"></script>
<script type="text/javascript" src="../../../js/slide.js"></script>
<script type="text/javascript" src="../../../jeasyui/jquery.easyui.min.js"></script>
<script type="text/javascript" src="../../../js/MapElement.js"></script>
<script type="text/javascript">
    var djConfig = {
        parseOnLoad: true
    };
</script>
<script type="text/javascript" src="../../../js/arcgis/arcgis.js"></script>
<script type="text/javascript">
    dojo.require("dijit.layout.BorderContainer");
    dojo.require("dijit.layout.ContentPane");
    dojo.require("esri.map");
    dojo.require("esri.layers.agstiled");
    dojo.require("esri.toolbars.draw");
    dojo.require("esri.geometry");
    dojo.require("esri.dijit.InfoWindow");

    var markGeom;
    function init() {
        initPageStyle();
        	$.post("mapgeo!LoadJsonObjByID.action?id="+mapid,function(data) {
            InitMap(data);
            dojo.connect(map, "onLoad", initToolbar);

            dojo.connect(map, "onLoad", InitMonitor);

            dojo.connect(map, "onLoad", showBaseInfo);

        });
       // Monitorlineprepare();
    }
    function InitMonitor()
    {
        timer = setInterval(Monitortrafficfollow, 10000);
    }
    function initToolbar(map) {
        tb = new esri.toolbars.Draw(map);

    }
    function Monitortrafficfollowsum(data) {
            $("#mainunblockednum").html(data.road1[0].num);
            $("#mainbaseunblockednum").html(data.road1[1].num);
            $("#mainlesscrowdednum").html(data.road1[2].num);
            $("#mainbasecrowdednum").html(data.road1[3].num);
            $("#maincrowdednum").html(data.road1[4].num);

            $("#secondaryunblockednum").html(data.road2[0].num);
            $("#secondarybaseunblockednum").html(data.road2[1].num);
            $("#secondarylessscrowdednum").html(data.road2[2].num);
            $("#secondarybasecrowdednum").html(data.road1[3].num);
            $("#secondarycrowdednum").html(data.road1[4].num);
    }
    var trafficStatus;
    function Monitortrafficfollow() {
        $.post("Monitor!Monitortrafficfollow", function (data) {
            for (var i = 0; i < data.route.length; i++) {
                dojo.forEach(map.graphics.graphics, function (graphic) {
                    if (graphic.attributes.ptype == "route") {
                        if (graphic.attributes.routeid == data.route[i].routeid)

                            if (data.route[i].leftorrignt == 1) {
                                if (graphic.attributes.dircetion == "1") {
                                    trafficStatus = new esri.symbol.SimpleLineSymbol(
									esri.symbol.SimpleLineSymbol.STYLE_SOLID, new dojo.Color(data.route[i].colorrgb), 3.5);
                                    graphic.setSymbol(trafficStatus);
                                }
                            } else {
                                if (graphic.attributes.dircetion == "0") {
                                    trafficStatus = new esri.symbol.SimpleLineSymbol(
									esri.symbol.SimpleLineSymbol.STYLE_SOLID, new dojo.Color(data.route[i].colorrgb), 3.5);
                                    graphic.setSymbol(trafficStatus);
                                }
                            }
                    }
                });
            }
            Monitortrafficfollowsum(data);

        });

       
    }
    function formatdirectionInPage(val, row) {
        if(val==1)
		  {
			  return '<span>北  </span>';
		  }
		  if(val==4)
		  {
			  return '<span>东 </span>';
		  }
		  if(val==7)
		  {
			  return '<span>南</span>';
		  }
		  if(val=='A')
		  {
			  return '<span>西 </span>';
		  }
    }
    /*function showGraphic() {
        var initJosonSender = "{'mapid':1,'lpointx':115.2694675,'lpointy' :39.3329715,'rpointx':117.4693025,'rpointy':41.165978499999994}";
        var params = {
            jsonObjects: initJosonSender
        }
        $.post("Monitor!Monitortrafficfollowprepare", params, function (data) {
            //do somthing repare work;
            timer = setInterval(Monitortrafficfollow, 10000);

        });
        /*$.post("Monitor!Monitortrafficfollowsumprepare", params, function (data) {

        });
    }*/

   /* function Monitorlineprepare() {
         var params = {
            jsonObjects: initJosonSender
        }
        $.post("Monitor!Monitorlineprepare", params, function (data) {
            //do somthing repare work;


        });
    }*/
    function initPageStyle() {
       	$("#map").height($(document).height()-2);
        	var tbsigleHeight=$(document).height();
		$("#tt").datagrid({height:tbsigleHeight-285,width:300});
    }

    /********base road info (cross and route)************/
    function showBaseInfo() {
        showRoute();
        showCross();
        showroadList();
        SetTrafficColor();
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
    function showroadList() {
        $.post("road!LoadJsonList.action", function (data) {

            $('#tt').datagrid({
               
                fitColumns: true,
                rownumbers: true,
                singleSelect: true,
                columns: [[
						            { field: 'id', title: 'ID', width: 100, hidden: true },
        							{ field: 'name', title: '道路名称', width: 100 },
        							{ field: 'orientation', title: '道路方向', width: 100 ,formatter: formatdirectionInPage}
    							]],
                onClickRow: function (rowIndex, rowData) {

                    $.post("road!LoadJsonBusiness.action?ROADID=" + rowData.id, function (data) {
                        SetDefault();
                        for (var i = 0; i < data.rows.length; i++) {
                            dojo.forEach(map.graphics.graphics, function (graphic) {

                                if (data.rows[i].crossid == graphic.attributes.crossid) {
                                    graphic.setSymbol(GetHighCrossShap(graphic.attributes.shap)); 
                                    markGeom = graphic.geometry;
                                }
                                if (data.rows[i].routeid == graphic.attributes.routeid) {
                                    graphic.setSymbol(highlightLine);
                                }
                            });
                        }
                        map.centerAt(markGeom);
                    });
                }
            });

            $('#tt').datagrid("loadData", data);

        })
    }
    function showRoute() {
        $.post("route!LoadJsonList.action", function (data) {
            for (var i = 0; i < data.rows.length; i++) {
                var pathStr = "[[";
                for (var j = 0; j < data.rows[i].geograph.length; j++) {
                    pathStr += "[" + data.rows[i].geograph[j].longtitude;
                    pathStr += "," + data.rows[i].geograph[j].latitude + "],";
                }
                pathStr = pathStr.substring(0, pathStr.length - 1);
                pathStr += "]]";
                var jsonStr = jQuery.parseJSON(pathStr);
                var path = {
                    "geometry": {
                        "paths": jsonStr,
                        "spatialReference": {
                            "wkid": "WGS84"
                        }
                    }
                }

                var pathStr2 = "[[";
                for (var j = 0; j < data.rows[i].geograph.length; j++) {
                    var longtitude = data.rows[i].geograph[j].longtitude - 0.004;
                    pathStr2 += "[" + longtitude;
                    pathStr2 += "," + data.rows[i].geograph[j].latitude + "],";
                }
                pathStr2 = pathStr2.substring(0, pathStr2.length - 1);
                pathStr2 += "]]";

                var jsonStr2 = jQuery.parseJSON(pathStr2);

                var path2 = {
                    "geometry": {
                        "paths": jsonStr2,
                        "spatialReference": {
                            "wkid": "WGS84"
                        }
                    }
                }

                ShowWindonBase = showRouteInfo(data.rows[i]);

                var graphic = CreateMapPic(data.rows[i].name, ShowWindonBase, path, routeSymbol);
                graphic.setAttributes({ "ptype": "route", "ck": "0", "routeid": data.rows[i].routeid, "dircetion": "1" });
                map.graphics.add(graphic);

                var graphic2 = CreateMapPic(data.rows[i].name, ShowWindonBase, path2, routeSymbol);
                graphic2.setAttributes({ "ptype": "route", "ck": "0", "routeid": data.rows[i].routeid, "dircetion": "0" });
                map.graphics.add(graphic2);

            }

        });
    }
    function showCross() {
        $.post("cross!LoadJsonList.action", function (data) {
            for (var i = 0; i < data.rows.length; i++) {
                var myPoint = {
                    "geometry": {
                        "x": data.rows[i].longtitude,
                        "y": data.rows[i].latitude,
                        "spatialReference": {
                            "wkid": "WGS84"
                        }
                    }
                }

                ShowWindonBase = showCrossInfo(data.rows[i]);

                var graphic =CreateMapPic(data.rows[i].name,ShowWindonBase,myPoint,GetCommonCrossShap(data.rows[i].shap));
                graphic.setAttributes( {"ptype":"cross","ck":"0","crossid":data.rows[i].crossid,"shap":data.rows[i].shap});
                map.graphics.add(graphic);

            }

        });
    }
    
    function SetTrafficColor()
	{
    	$.ajax({
	        url: "../../../Resources/GIS/TrafficLevel.xml",
	        dataType: 'xml',
	        type: 'GET',
	        timeout: 2000,
	        error: function(xml)
	        {
	            alert("加载XML 文件出错！");
	        },
	        success: function(xml)
	        {
	            $(xml).find("trafficlevel").each(function(i)
	            {
	               var id=$(this).children("level").text();
	               if(id==1)
	               {
	               	   $("#unblocked").css("background-color",$(this).children("color").text());
	                   $("#mainunblocked").css("background-color",$(this).children("color").text());
	                   $("#mainunblockednum").css("color",$(this).children("color").text());
	                   $("#secondaryUnblocked").css("background-color",$(this).children("color").text());
	                   $("#secondaryunblockednum").css("color",$(this).children("color").text());
	               }if(id==2)
	               {
	               	   $("#baseunblocked").css("background-color",$(this).children("color").text());
	                   $("#mainbaseunblocked").css("background-color",$(this).children("color").text());
	                   $("#mainbaseunblockednum").css("color",$(this).children("color").text());
	                   $("#secondaryBaseunblocked").css("background-color",$(this).children("color").text());
	                   $("#secondarybaseunblockednum").css("color",$(this).children("color").text());
	               }
	               if(id==3)
	               {
	               	   $("#lesscrowded").css("background-color",$(this).children("color").text());
	                   $("#mainlesscrowded").css("background-color",$(this).children("color").text());
	                   $("#mainlesscrowdednum").css("color",$(this).children("color").text());
	                   $("#secondaryLesscrowded").css("background-color",$(this).children("color").text());
	                   $("#secondarylessscrowdednum").css("color",$(this).children("color").text());
	               }
	               if(id==4)
	               {
	               	  $("#basecrowded").css("background-color",$(this).children("color").text());
	                   $("#mainbasecrowded").css("background-color",$(this).children("color").text());
	                   $("#mainbasecrowdednum").css("color",$(this).children("color").text());
	                   $("#secondaryBasecrowded").css("background-color",$(this).children("color").text());
	                   $("#secondarybasecrowdednum").css("color",$(this).children("color").text());
	               }
	                if(id==5)
	               {     
	               	   $("#crowded").css("background-color",$(this).children("color").text());
	                   $("#maincrowded").css("background-color",$(this).children("color").text());
	                   $("#maincrowdednum").css("color",$(this).children("color").text());
	                   $("#secondaryCrowded").css("background-color",$(this).children("color").text());
	                   $("#secondarycrowdednum").css("color",$(this).children("color").text());
	               }
	            });
	        }
    });
}
    dojo.addOnLoad(init);
</script>
</html>
