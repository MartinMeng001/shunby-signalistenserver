<%@ page language="java" import="java.util.*" pageEncoding="gb2312"%>
<%
	String path = request.getContextPath();
%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=gb2312" />
    <title>干线绿波监控</title>
    <link rel="stylesheet" href="../../../jeasyui/thems/gray/easyui.css" type="text/css" />
    <link rel="stylesheet" href="../../../jeasyui/thems/icon.css" type="text/css" />
    <link rel="stylesheet" href="../../../CSS/jeasyui.css" type="text/css" />
   <link rel="stylesheet" type="text/css" href="../../../js/arcgis/claro.css" />
    <link rel="stylesheet" type="text/css" href="../../../CSS/PublicUI.css" />
    <link rel="stylesheet" href="../../../CSS/Common.css" type="text/css" />
    <link rel="stylesheet" type="text/css" href="../../../CSS/stylesheets/css3buttons.css" />
    <link rel="stylesheet" href="../../../CSS/jquery.multiselect2side.css" />
    <link href="../../../CSS/nav.css" rel="stylesheet" type="text/css" />
    <link href="../../../CSS/MasterCss.css" rel="stylesheet" type="text/css" />
    <link rel="stylesheet" href="../../../CSS/Common.css" type="text/css" />
    <link rel="stylesheet" href="../../../CSS/css3buttons.css" type="text/css" />
    <link rel="stylesheet" href="../../../CSS/commanTable.css" type="text/css" />
    <link rel="stylesheet" href="../../../CSS/dropable.css" type="text/css" />
    <link rel="stylesheet" href="../../../CSS/stylesheets/simulation.css" type="text/css" />
</head>
<body class="claro">
<div style="background:white">
    <div class="contentareafull">
        <table cellpadding="0" cellspacing="0" border="0" class="listtable">
            <tr>
                <td class="mapArea">
                    <div id="map">
                    </div>
                </td>
                <td class="operatelistarea" valign="top">
                    <div class="operatelist">
                        <table cellpadding="0" cellspacing="0" border="0" width="100%">
                            <tr>
                                <td style="width: 100%">
                                   <div class="operatelist" style="height:200px">
                                    <table width="95%" border="0" cellspacing="0" cellpadding="0" class="mainTrafficTable"
                                        id="mainTrafficTable">
                                    </table>
                                    </div>
                                    <div class="operatelist" id="operatelist">
                                        <table id="tt">
                                        </table>
                                    </div>
                                </td>
                            </tr>
                        </table>
                    </div>
                </td>
            </tr>
        </table>
    </div>
    <div id="winEdit">
    </div>
    </div>
</body>
<script type="text/javascript" src="../../../jeasyui/jquery-1.7.2.min.js"></script>
<script type="text/javascript" src="../../../jeasyui/jquery.easyui.min.js"></script>
<script type="text/javascript" src="../../../jeasyui/datagrid-scrollview.js"></script>
<script src="../../../js/common.js" type="text/javascript" charset="utf-8"></script>
<script type="text/javascript" src="../../../js/jquery.multiselect2side.js"></script>
<script src="../../../js/checkRegex.js" type="text/javascript"></script>
<script type="text/javascript" src="../../../js/arcgis/arcgis.js"></script>
<script type="text/javascript" src="../../../js/MapElement.js"></script>
<script type="text/javascript">
    dojo.require("dijit.layout.BorderContainer");
    dojo.require("dijit.layout.ContentPane");
    dojo.require("esri.map");
    dojo.require("esri.layers.agstiled");
    dojo.require("esri.toolbars.draw");
    dojo.require("esri.geometry");

    var textSymbol;
    var time = 1;
    var timerhander;
    var arrayTextSymbol = [];

    var longtitude = 0, latitude = 0;
    var timeContArr = [];
    var markCenter;
    var routeids;
    var routeShow = '<tr><td colspan="3" class="empty_tr"></td></tr>';
    function init() {
        initPageStyle();
         $.post("mapgeo!LoadJsonObjByID.action?id="+mapid,function(data) {
            InitMap(data);
            dojo.connect(map, "onLoad", showBaseInfo);
            // dojo.connect(map, "onLoad", showGraphic);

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
    function Monitorlinetraffictime() {
        removeGraphics(timeContArr);

        $.ajax({
            type: 'POST',
            url: 'Monitor!Monitorlinetraffictime.action?routeids='+routeids,
            async: false,
            success: function (data) {
                for (var i = 0; i < data.route.length; i++) {
                    $.ajax({
                        type: 'POST',
                        url: 'route!GetRouteByid.action?id=' + data.route[i].routeid,
                        async: false,
                        success: function (data) {
                            longtitude = 0;
                            latitude = 0;
                            for (var j = 0; j < data.routegraph.length; j++) {
                                longtitude += data.routegraph[j].longtitude;
                                latitude += data.routegraph[j].latitude;
                            }

                        },
                        dataType: 'json'
                    });
                    var myPoint2
                    if (data.route[i].leftorrignt = 1) {
                        myPoint2 = {
                            "geometry": {
                                "x": longtitude / 2 + 0.025,
                                "y": latitude / 2,
                                "spatialReference": {
                                    "wkid": "WGS84"
                                }
                            }
                        }
                    } else {
                        myPoint2 = {
                            "geometry": {
                                "x": longtitude / 2 - 0.25,
                                "y": latitude / 2,
                                "spatialReference": {
                                    "wkid": "WGS84"
                                }
                            }
                        }
                    }

                    $("#route_" + data.route[i].routeid).empty();
                    $("#route_" + data.route[i].routeid).append(data.route[i].traveltime + "秒");


                    var graphic4 = new esri.Graphic(myPoint2);
                    graphic4.setSymbol(coutdownSymbol);
                    map.graphics.add(graphic4);


                    var graphic3 = new esri.Graphic(myPoint2);
                    textSymbol = new esri.symbol.TextSymbol("      " + data.route[i].traveltime + "秒").setColor(
           			new dojo.Color([255, 0, 0])).setFont(
           			new esri.symbol.Font("12pt").setWeight(esri.symbol.Font.WEIGHT_BOLD));
                    graphic3.setSymbol(textSymbol);
                    map.graphics.add(graphic3);
                    timeContArr.push(graphic3);
                    timeContArr.push(graphic4);


                }
            },
            dataType: 'json'
        });
    }
  /*  function showGraphic() {

        $.post("Monitor!Monitorlineprepare.action", function (data) {
            //do somthing repare work;
            //timerhander= setInterval(Monitorlinetraffictime, 10000);
        });

    }*/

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
    function showTrunkList() {
        $.post("coordinationlinemanage!LoadJsonList.action", function (data) {
            $('#tt').datagrid({
                fitColumns: true,
                singleSelect: true,
                columns: [[
						            { field: 'cid', title: 'ID', width: 100, hidden: true },
						            { field: 'name', title: '名称', width: 100 },
        							{ field: 'direction', title: '方向', width: 100, formatter: formatdirectionInPage }
    							]],
                onClickRow: function (rowIndex, rowData) {
                
                      $.post("coordinationlinemanage!LoadJsonBusiness.action?LINEID=" + rowData.cid,function(data)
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
                    routeShow = "";
                    $.post("coordinationlinemanage!LoadRoute.action?LINEID=" + rowData.cid, function (data) {
                         var routeidsArray='';
                        for (var i = 0; i < data.rows.length; i++) {
                             if(data.rows[i].id!=""){
       		 					routeidsArray+=data.rows[i].id+",";
       		 				}
                            if (i % 2 == 0) {
                                routeShow += '<tr><td style="width: 5px"></td>';
                            }
                            routeShow += '<td><span class="greenCross">' + data.rows[i].name + '<br/>' + formatdirectionInPage(data.rows[i].indirection);
                            routeShow += '-' + formatdirectionInPage(data.rows[i].outdirection) + '</td><td>旅行时间<br /><span style="color:green" id="route_' + data.rows[i].id + '" ></span><td>';

                            if (i % 2 == 1) {
                                routeShow += '</tr><tr><td colspan="3" class="empty_tr"></td></tr>';
                            }
                        }
                        routeidsArray = routeidsArray.substring(0,routeidsArray.length-1);
                        routeids = routeidsArray;
                        $("#mainTrafficTable").empty();
                        $("#mainTrafficTable").append(routeShow);
                        timerhander = setInterval(Monitorlinetraffictime, 10000);
                    });
                }
            });

            $('#tt').datagrid("loadData", data);

        });
    }
    function initPageStyle() {
        $("#map").height($(document).height()-2);
        var tbsigleHeight=$(document).height();
		$("#tt").datagrid({height:tbsigleHeight-205,width:300});
    }
    /********base road info (cross and route)************/
    function showBaseInfo() {
        showRoute();
        showCross();
        showTrunkList();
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
    dojo.addOnLoad(init);
</script>
</html>
