<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<%
	String path = request.getContextPath();
%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
    <title>信号机预设配置</title>
    <link rel="stylesheet" href="../../../jeasyui/thems/gray/easyui.css" type="text/css" />
    <link rel="stylesheet" href="../../../jeasyui/thems/icon.css" type="text/css" />
    <link rel="stylesheet" href="../../../CSS/jeasyui.css" type="text/css" />
    <link rel="stylesheet" type="text/css" href="../../../CSS/PublicUI.css" />
    <link href="../../../CSS/nav.css" rel="stylesheet" type="text/css" />
    <link href="../../../CSS/MasterCss.css" rel="stylesheet" type="text/css" />
    <link rel="stylesheet" href="../../../CSS/Common.css" type="text/css" />
    <link rel="stylesheet" href="../../../CSS/stylesheets/css3buttons.css" type="text/css" />
    <link rel="stylesheet" href="../../../CSS/commanTable.css" type="text/css" />
    <link rel="stylesheet" href="../../../CSS/dropable.css" type="text/css" />
    <link rel="stylesheet" href="../../../CSS/stylesheets/simulation.css" type="text/css" />
  <link rel="stylesheet" type="text/css" href="../../../js/arcgis/claro.css" />
    <style type="text/css">
        #navMapLayer
        {
            width: 125px;
            word-break: break-all;
            border: 1px solid #2977b6;
            background: url('../../../Image/layerSpread.png') 0 0 no-repeat;
            overflow: hidden;
            cursor: pointer;
            position: absolute;
            -webkit-border-radius: 6px;
            display: block;
            z-index: 4;
        }
        
        #navMapLayer div
        {
            font: 12px '微软雅黑';
            padding-left: 16px;
            font-weight: bold;
            color: #f89923;
            cursor: pointer;
            word-break: break-all;
        }
    </style>
</head>
<body class="claro" >
<div style="background:white">
    <div id="WinDiv" title="常规监控">

        <table cellpadding="0" cellspacing="0" border="0" class="listtable">
            <tr>
                <td class="mapArea">
                    <div id="map">
                     <div style="float: right;padding-top: 0px;padding-right:150px;">
									<span id="navMapLayer">
										<div style="height: 25px; color: #1a73b5; font: 16px '微软雅黑'; font-weight: bold">
											&nbsp;&nbsp;&nbsp;&nbsp;图层显示
										</div>
										<div>
											<input name="ck" type="checkbox" value="5" id="cksignal"
												checked="checked" />
											信号机层
										</div>
										<div>
											<input name="ck" type="checkbox" value="1" id="ckcross"
												checked="checked" disabled="disabled" />
											路口层
										</div>
										<div>
											<input name="ck" type="checkbox" value="2" id="ckrotue"
												checked="checked" disabled="disabled" />
											路段层
										</div>
										<div>
											<input name="ck" type="checkbox" value="3" id="ckroad" />
											道路层
										</div>
										<div>
											<input name="ck" type="checkbox" value="4" id="ckregion" />
											辖区层
										</div>
										<div>
											<input name="ck" type="checkbox" value="6" id="cktrunk" />
											干线层
										</div>
										<div>
											<input name="ck" type="checkbox" value="7" id="ckharm" />
											协调区域层
										</div>
										<div>
											<input name="ck" type="checkbox" value="8" id="ckgard" />
											特勤路线层
										</div> 
								</span>
								</div>
                    </div>
                </td>
                <td class="operatelistarea" valign="top">
                    <div id="tt" class="easyui-tabs">
                        <div title="信号机" data-options="iconCls:'icon-reload'" style="padding: 10px;">
                            <div class="operatelist">
                                <table id="tbsignal" width="280px", height="500px">
                                </table>
                            </div>
                        </div>
                        <div title="路口" data-options="iconCls:'icon-reload'" style="padding: 10px;">
                            <div class="operatelist" id="tbcross">
                                <table id="tbcross" width="280px", height="500px">
                                </table>
                            </div>
                        </div>
                        <div title="路段" data-options="iconCls:'icon-reload'" style="padding: 10px;">
                            <table id="tbroadSection" width="280px", height="500px">
                            </table>
                        </div>
                        <div title="道路" data-options="iconCls:'icon-reload'" style="padding: 10px;">
                            <div class="operatelist" id="tbroad" width="280px", height="500px">
                                <table id="tbroad">
                                </table>
                            </div>
                        </div>
                        <div title="辖区" data-options="iconCls:'icon-reload'" style="padding: 10px;">
                            <div class="operatelist">
                                <table id="tbregion" width="280px", height="500px">
                                </table>
                            </div>
                        </div>
                        <div title="干线" data-options="iconCls:'icon-reload'" style="padding: 10px;">
                            <div class="operatelist">
                                <table id="tbtrunk" width="280px", height="500px">
                                </table>
                            </div>
                        </div>
                        <div title="协调区域" data-options="iconCls:'icon-reload'" style="padding: 10px;">
                            <div class="operatelist">
                                <table id="tbhamregion" width="280px", height="500px">
                                </table>
                            </div>
                        </div>
                        <div title="特勤路线" data-options="iconCls:'icon-reload'" style="padding: 10px;">
                            <div class="operatelist">
                                <table id="tbprotectline" width="280px", height="500px">
                                </table>
                            </div>
                        </div>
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
<script type="text/javascript" src="../../../js/slide.js"></script>
<script type="text/javascript" src="../../../jeasyui/jquery.easyui.min.js"></script>
<script src="../../../js/common.js" type="text/javascript" charset="utf-8"></script>
<script type="text/javascript" src="../../../js/MapElement.js"></script>
<script type="text/javascript">
    var djConfig = {
        parseOnLoad: true
    };
</script>
<script type="text/javascript" src="../../../js/arcgis/arcgis.js"></script>
<script type="text/javascript"><!--
    dojo.require("dijit.layout.BorderContainer");
    dojo.require("dijit.layout.ContentPane");
    dojo.require("esri.map");
    dojo.require("esri.layers.agstiled");
    dojo.require("esri.toolbars.draw");
    dojo.require("esri.geometry");

    var singalResults = [], routeResults = [], crossResults = [], roadResults = [];
    var regionResults = [], trunkResults = [], harmResults = [], guardResults = [];
    var crossSession = [];
    var markGeo;
    function init() {
        initPageStyle();
        $.post("mapgeo!LoadJsonObjByID.action?id="+mapid,function(data) {
            InitMap(data);
            dojo.connect(map, "onLoad", showGraphic);
            BindCkEvent();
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
    function showRouteList() {
        $.post("route!LoadJsonList.action", function (data) {
            $('#tbroadSection').datagrid({
                width: 280,
                heigth: 440,
                fitColumns: true,
                rownumbers: true,
                singleSelect: true,
                columns: [[
						            { field: 'routeid', title: 'ID', width: 100, hidden: true },
        							{ field: 'name', title: '路段名称', width: 100 },
        							{ field: 'length', title: '路段长度', width: 100 }
    							]],
                onClickRow: function (rowIndex, rowData) {
                    dojo.forEach(routeResults, function (graphic) {
                       if (graphic.attributes.routeid == rowData.routeid) {
                                graphic.setSymbol(highrouteSymbol);
                                
                        }
                        else{
                                graphic.setSymbol(routeSymbol);
                        }
                    });
                }
            });

            $('#tbroadSection').datagrid("loadData", data);
        });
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

                ShowWindonBase = showRouteInfo(data.rows[i]);
               
                var graphic = CreateMapPic(data.rows[i].name,ShowWindonBase,path,routeSymbol);
                graphic.setAttributes({ "ptype": "route", "ck": "0", "routeid": data.rows[i].routeid });
                map.graphics.add(graphic);
                routeResults.push(graphic);

            }

        });
    }
    function showCrossList() {
        $.post("cross!LoadJsonList.action", function (data) {
            //RemoveGraphics(crossResults);
            $('#tbcross').datagrid({
                width: 260,
                heigth: 500,
                fitColumns: true,
                singleSelect: true,
                columns: [[
						            { field: 'crossid', title: 'ID', width: 100, hidden: true },
        							{ field: 'name', title: '名称', width: 100 },
        							{ field: 'shap', title: '路口形状', width: 100, formatter: formatsharp }
    							]],
                onClickRow: function (rowIndex, rowData) {
                    dojo.forEach(crossResults, function (graphic) {
                        if (graphic.attributes.crossid == rowData.crossid) {
                            graphic.setSymbol(GetHighCrossShap(graphic.attributes.shap));
                            map.centerAndZoom(graphic.geometry, 3);
                        }
                        else {
                            graphic.setSymbol(crossSymbol);
                        }
                    });
                }
            });
            $('#tbcross').datagrid("loadData", data);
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
               
                var graphic = CreateMapPic(data.rows[i].name,ShowWindonBase,myPoint,GetCommonCrossShap(data.rows[i].shap));
                graphic.setAttributes( {"ptype":"cross","ck":"0","crossid":data.rows[i].crossid,"shap":data.rows[i].shap});
                map.graphics.add(graphic);
                crossResults.push(graphic);

            }

        });
    }
    function showSignalList() {
        $.post("cross!LoadJsonWithSignal.action", function (data) {
            $('#tbsignal').datagrid({
                width: 260,
                heigth: 440,
                fitColumns: true,
                singleSelect: true,
                columns: [[
						            { field: 'sigid', title: 'ID', width: 100, hidden: true },
        							{ field: 'code', title: '编号', width: 100 },
        							{ field: 'ip', title: 'IP', width: 100 }
    							]],
                onClickRow: function (rowIndex, rowData) {
                    dojo.forEach(singalResults, function (graphic) {
                       if (graphic.attributes.sigid == rowData.sigid) {
                                graphic.setSymbol(highlightAnnunciatorSymbol);
                                map.centerAt(graphic.geometry);
                            }
                            else {
                                graphic.setSymbol(defaultSymbol);
                            }
                    });
                }
            });

            $('#tbsignal').datagrid("loadData", data);

        });
    }
    function showSignal() {
        $.post("cross!LoadJsonWithSignal.action", function (data) {
            RemoveGraphics(singalResults)
            for (var i = 0; i < data.rows.length; i++) {
                var myPoint = {
                    "geometry": {
                        "x": data.rows[i].longtitude + 0.010015,
                        "y": data.rows[i].latitude,
                        "spatialReference": {
                            "wkid": "WGS84"
                        }
                    }
                }

                ShowWindonBase = showSingleInfo(data.rows[i]);

                var graphic = CreateMapPic(data.rows[i].scode,ShowWindonBase,myPoint,defaultSymbol);
                graphic.setAttributes({ "ptype": "sigid", "ck": "0", "sigid": data.rows[i].sigid });
                map.graphics.add(graphic);
                singalResults.push(graphic);
            }

        });
    }
    function SetDefault() {
        dojo.forEach(map.graphics.graphics, function (graphic) {
            if (graphic.attributes.ptype == "cross") {
                graphic.setSymbol(GetCommonCrossShap(graphic.attributes.shap));
            } else
                if (graphic.attributes.ptype == "route") {
                    graphic.setSymbol(routeSymbol);
                }
        });
    }
    function showroadlist() {
        $.post("road!LoadJsonList.action", function (data) {

            $('#tbroad').datagrid({
                width: 280,
                heigth: 440,
                fitColumns: true,
                rownumbers: true,
                singleSelect: true,
                columns: [[
						            { field: 'id', title: 'ID', width: 100, hidden: true },
        							{ field: 'name', title: '道路名称', width: 100 },
        							{ field: 'fangxiang', title: '道路方向', width: 100 }
    							]],
                onClickRow: function (rowIndex, rowData) {
                    if ($("#ckroad").attr("checked") == "checked") {
                        $.post("road!LoadJsonBusiness.action?ROADID=" + rowData.id, function (data) {
                            SetDefault();
                            for (var i = 0; i < data.rows.length; i++) {
                                dojo.forEach(map.graphics.graphics, function (graphic) {
                                    if (data.rows[i].crossid == graphic.attributes.crossid) {
                                        graphic.setSymbol(GetHighCrossShap(graphic.attributes.shap));;
                                    }
                                    if (data.rows[i].routeid == graphic.attributes.routeid) {
                                        graphic.setSymbol(highrouteSymbol);
                                    }
                                });
                            }
                        });
                    } else {
                        $.messager.alert("提示", "请勾选道路显示层。");
                    }
                }
            });

            $('#tbroad').datagrid("loadData", data);

        })
    }
    function showRoad() {
        $.post("road!LoadJsonList.action",
   	 	 function (data) {
   	 	     for (var i = 0; i < data.rows.length; i++) {
   	 	         for (var j = 0; j < data.rows[i].crossAndRoute.length; j++) {
   	 	             dojo.forEach(map.graphics.graphics,
           		 function (graphic) {
           		     if (graphic.attributes.ptype == "cross") {
           		         if (data.rows[i].crossAndRoute[j].crossid == graphic.attributes.crossid) {
           		             	graphic.setSymbol(GetHighCrossShap(graphic.attributes.shap));
           		         }
           		     } else {
           		         if (data.rows[i].crossAndRoute[j].routeid == graphic.attributes.routeid) {
           		             graphic.setSymbol(roadSymbol);
           		         }
           		     }
           		 });
   	 	         }
   	 	     }
   	 	 });
    }
    function removeRoad() {

        $.post("road!LoadJsonList.action",
   	 	 function (data) {
   	 	     for (var i = 0; i < data.rows.length; i++) {
   	 	         for (var j = 0; j < data.rows[i].crossAndRoute.length; j++) {
   	 	             dojo.forEach(map.graphics.graphics,
           		 function (graphic) {
           		     if (graphic.attributes.ptype == "cross") {
           		         if (data.rows[i].crossAndRoute[j].crossid == graphic.attributes.crossid) {
           		             graphic.setSymbol(crossSymbol);
           		         }
           		     } else {
           		         if (data.rows[i].crossAndRoute[j].routeid == graphic.attributes.routeid) {
           		             graphic.setSymbol(routeSymbol);
           		         }
           		     }
           		 });
   	 	         }
   	 	     }
   	 	 });
    }
    var CH=[];
    function GetAreaHull(data)
    {
       var Results=[];
       for(var i=0;i<data.length;i++)
       {
         var p= new Point(data[i].longtitude,data[i].latitude);
         Results.push(p);
       }
       return Results;
    }

    var pp=[];
    function findConvexHull(P)
	{  
	    
	    var s = 0;
	    var ss="";
	    for (var i=0; i<P.length; i++){
	        ss+=P[i].x+"...."+P[i].y+",";
	        if (Compare(P[i], P[s]))
	            s = i;
	      }
	   
	    
	 
	    CH[0] = P[s];               
	    pp.push(CH[0]);
	    for (var m=1; true; m++)   
	    {
	        var next = s;
	        if (m == 1){ 
	             if((s+1)==P.length){
	               next = s-1;
	             }else
	             {
	               next = s+1;
	             }
	             
	           } 
	        for (var i=0; i<P.length; i++){
	            if (cross(CH[m-1], P[i], P[next]) < 0) {      
	                next = i;
                 }
		        
	        }
	        
	        if (next == s){ break; }  
		        CH[m] = P[next]; 
		        pp.push(P[next]);
	    }
	   
	}
    function cross(o,a,b)
	{
    	return (a.x - o.x) * (b.y - o.y) - (a.y - o.y) * (b.x - o.x);
	}
    function Compare(pa,pb)
    {
       return (pa.y<pb.y)||(pa.y==pb.y&&pa.x<pb.x)
    }
    function Point(x,y)
    {
       this.x=x;
       this.y=y;
    }
    function showRegionArea() {
        $.post("region!LoadJsonList.action",
	    function (data) {
	        for (var i = 0; i < data.rows.length; i++) {
	            pp=[];
	            CH=GetAreaHull(data.rows[i].cross);
	            findConvexHull(CH);
	           
	            var pathStr = "[[";
	            for (var j = 0; j < pp.length; j++) {
	                pathStr += "[" + pp[j].x;
	                pathStr += "," + pp[j].y + "],";
	            }
	            pathStr += "[" + pp[0].x;
	            pathStr += "," + pp[0].y + "],";
	            pathStr = pathStr.substring(0, pathStr.length - 1);
	            pathStr += "]]";
	            var jsonStr = jQuery.parseJSON(pathStr);
	            var path = {
	                "geometry": {
	                    "rings": jsonStr,
	                    "spatialReference": {
	                        "wkid": "WGS84"
	                    }
	                }
	            }
	            var style = {
	                "color": [255, 255, 0, 128],
	                "size": 15,
	                "angle": 0,
	                "xoffset": 0,
	                "yoffset": 0,
	                "type": "esriSMS",
	                "style": "esriSMSDiamond",
	                "outline": {
	                    "color": [0, 0, 255, 255],
	                    "width": 1,
	                    "type": "esriSLS",
	                    "style": "esriSLSSolid"
	                }
	            };
	            MySymbol = new esri.symbol.SimpleMarkerSymbol(style);
	            var graphic = new esri.Graphic(path);
	            graphic.setSymbol(MySymbol);
	            graphic.setAttributes({
	                "ptype": "area",
	                "ck": "0"
	            });
	            map.graphics.add(graphic);
	            regionResults.push(graphic);

	        }

	    });
    }
    /*function showregion(SysboleStyle) {
    $.post("region!LoadCross.action",
    function(data) {
    for (var i = 0; i < data.rows.length; i++) {
    dojo.forEach(map.graphics.graphics,
    function(graphic) {
    if (graphic.attributes.ptype == "cross") {
    if (data.rows[i].id == graphic.attributes.crossid) {
    graphic.setSymbol(SysboleStyle);
    }
    }
    });

    }
    });
    }
    */
    function showregionList() {
        $.post("region!LoadJsonList.action", function (data) {
            $('#tbregion').datagrid({
                width: 280,
                heigth: 440,
                fitColumns: true,
                singleSelect: true,
                columns: [[{
                    field: 'id',
                    title: 'ID',
                    width: 100,
                    hidden: true
                }, {
                    field: 'name',
                    title: '名称',
                    width: 100
                }, {
                    field: 'remark',
                    title: '描述',
                    width: 100
                }]],
                onClickRow: function (rowIndex, rowData) {
                    if ($("#ckregion").attr("checked") == "checked") {
                        $.post("cross!findByRegionID.action?rid=" + rowData.id,
      					  function (data) {
      					      for (var i = 0; i < data.rows.length; i++) {
      					          dojo.forEach(map.graphics.graphics,
               					 function (graphic) {
               					     if (graphic.attributes.ptype == "cross") {
               					         if (graphic.attributes.crossid == data.rows[i].crossid) {
               					             	graphic.setSymbol(GetHighCrossShap(graphic.attributes.shap));
               					             markGeo = graphic.geometry;
               					         } else {
               					             graphic.setSymbol(crossSymbol);
               					         }
               					     }
               					 });
      					      }
      					  });
                        map.centerAndZoom(markGeo, 3);
                    } else {
                        $.messager.alert("提示", "请勾选辖区显示层。");
                    }

                }
            });

            $('#tbregion').datagrid("loadData", data);

        });
    }

    function showTrunkList() {
        $.post("coordinationlinemanage!LoadJsonList.action", function (data) {
            $('#tbtrunk').datagrid({
                width: 280,
                heigth: 440,
                fitColumns: true,
                singleSelect: true,
                columns: [[{
                    field: 'cid',
                    title: 'ID',
                    width: 100,
                    hidden: true
                },
                {
                    field: 'name',
                    title: '名称',
                    width: 100
                },
                {
                    field: 'direction',
                    title: '方向',
                    width: 100,
                    formatter: formatdirectionInPage
                }]],
                onClickRow: function (rowIndex, rowData) {
                    if ($("#cktrunk").attr("checked") == "checked") {
                        $.post("coordinationlinemanage!LoadJsonBusiness.action?LINEID=" + rowData.cid, function (data) {
                            SetDefault();
                            for (var i = 0; i < data.rows.length; i++) {
                                dojo.forEach(map.graphics.graphics, function (graphic) {
                                    if (data.rows[i].crossid == graphic.attributes.crossid) {
                                        	graphic.setSymbol(GetHighCrossShap(graphic.attributes.shap));
                                    }
                                    if (data.rows[i].routeid == graphic.attributes.routeid) {
                                        graphic.setSymbol(highrouteSymbol);
                                    }
                                });
                            }
                        });
                    } else {
                        $.messager.alert("提示", "请勾选干线显示层。");
                    }
                }
            });

            $('#tbtrunk').datagrid("loadData", data);

        });
    }
    function showTrunk() {
        $.post("coordinationlinemanage!LoadJsonList.action",
   	 	 function (data) {
   	 	     for (var i = 0; i < data.rows.length; i++) {
   	 	         for (var j = 0; j < data.rows[i].crossAndRoute.length; j++) {
   	 	             dojo.forEach(map.graphics.graphics,
           		 function (graphic) {
           		     if (graphic.attributes.ptype == "cross") {
           		         if (data.rows[i].crossAndRoute[j].crossid == graphic.attributes.crossid) {
           		             	graphic.setSymbol(GetHighCrossShap(graphic.attributes.shap));
           		         }
           		     } else {
           		         if (graphic.attributes.ptype == "route") {
           		         if (data.rows[i].crossAndRoute[j].routeid == graphic.attributes.routeid) {
           		             graphic.setSymbol(trunkSymbol);
           		         }
           		         }
           		     }
           		 });
   	 	         }
   	 	     }
   	 	 });
    }
    function removeTrunk() {

        $.post("coordinationlinemanage!LoadJsonList.action",
   	 	 function (data) {
   	 	     for (var i = 0; i < data.rows.length; i++) {
   	 	         for (var j = 0; j < data.rows[i].crossAndRoute.length; j++) {
   	 	             dojo.forEach(map.graphics.graphics,
           		 function (graphic) {
           		     if (graphic.attributes.ptype == "cross") {
           		         if (data.rows[i].crossAndRoute[j].crossid == graphic.attributes.crossid) {
           		             graphic.setSymbol(crossSymbol);
           		         }
           		     } else {
           		         if (graphic.attributes.ptype == "route") {
           		         if (data.rows[i].crossAndRoute[j].routeid == graphic.attributes.routeid) {
           		             graphic.setSymbol(routeSymbol);
           		         }
           		         }
           		     }
           		 });
   	 	         }
   	 	     }
   	 	 });
    }
    function showRegionList() {
        $.post("coorregionmanager!LoadJsonList.action", function (data) {
            $('#tbhamregion').datagrid({
                width: 280,
                heigth: 440,
                fitColumns: true,
                singleSelect: true,
                columns: [[{
                    field: 'rid',
                    title: 'ID',
                    width: 100,
                    hidden: true
                }, {
                    field: 'name',
                    title: '名称',
                    width: 100
                }]],
                onClickRow: function (rowIndex, rowData) {
                    if ($("#ckharm").attr("checked") == "checked") {
                        $.post("coorregionmanager!LoadJsonBusiness.action?AREAID=" + rowData.id,
      					  function (data) {
      					      for (var i = 0; i < data.rows.length; i++) {
      					          dojo.forEach(map.graphics.graphics,
               					 function (graphic) {
               					     if (graphic.attributes.ptype == "cross") {
               					         if (graphic.attributes.crossid == data.rows[i].crossid) {
               					             	graphic.setSymbol(GetHighCrossShap(graphic.attributes.shap));
               					             markGeo = graphic.geometry;
               					         } else {
               					             graphic.setSymbol(crossSymbol);
               					         }
               					     }
               					 });
      					      }
      					  });
                        map.centerAndZoom(markGeo, 3);
                    } else {
                        $.messager.alert("提示", "请勾选协调区域显示层。");
                    }

                }
            });

            $('#tbhamregion').datagrid("loadData", data);

        });
    }
    function showHarmRegionArea() {
        $.post("coorregionmanager!LoadJsonList.action",
	    function (data) {
	        for (var i = 0; i < data.rows.length; i++) {
	            pp=[];
	            CH=GetAreaHull(data.rows[i].cross);
	            findConvexHull(CH);
	           var pathStr = "[[";
	            for (var j = 0; j < pp.length; j++) {
	                pathStr += "[" + pp[j].x;
	                pathStr += "," + pp[j].y + "],";
	            }
	            pathStr += "[" + pp[0].x;
	            pathStr += "," + pp[0].y + "],";
	            pathStr = pathStr.substring(0, pathStr.length - 1);
	            pathStr += "]]";
	            var jsonStr = jQuery.parseJSON(pathStr);
	            var path = {
	                "geometry": {
	                    "rings": jsonStr,
	                    "spatialReference": {
	                        "wkid": "WGS84"
	                    }
	                }
	            }
	            var style = {
	                "color": [255, 120, 0, 50],
	                "size": 15,
	                "angle": 0,
	                "xoffset": 0,
	                "yoffset": 0,
	                "type": "esriSMS",
	                "style": "esriSMSDiamond",
	                "outline": {
	                    "color": [180, 232, 0, 255],
	                    "width": 1,
	                    "type": "esriSLS",
	                    "style": "esriSLSSolid"
	                }
	            };
	            MySymbol = new esri.symbol.SimpleMarkerSymbol(style);
	            var graphic = new esri.Graphic(path);
	            graphic.setSymbol(MySymbol);
	            graphic.setAttributes({
	                "ptype": "area",
	                "ck": "0"
	            });
	            map.graphics.add(graphic);
	            harmResults.push(graphic);
	        }

	    });
    }
    function showSpecialList() {
        $.post("speciallinemanage!LoadJsonList.action", function (data) {
            $('#tbprotectline').datagrid({
                width: 280,
                heigth: 440,
                fitColumns: true,
                singleSelect: true,
                columns: [[{
                    field: 'sid',
                    title: 'ID',
                    width: 100,
                    hidden: true
                },
                {
                    field: 'name',
                    title: '名称',
                    width: 100
                },
                {
                    field: 'direction',
                    title: '方向',
                    width: 100,
                    formatter: formatdirectionInPage
                }]],
                onClickRow: function (rowIndex, rowData) {
                    if ($("#ckgard").attr("checked") == "checked") {
                        $.post("speciallinemanage!LoadJsonBusiness.action?LINEID=" + rowData.sid, function (data) {
                            SetDefault();
                            for (var i = 0; i < data.rows.length; i++) {
                                dojo.forEach(map.graphics.graphics, function (graphic) {
                                    if (data.rows[i].crossid == graphic.attributes.crossid) {
                                        graphic.setSymbol(highlightSymbol);
                                    }
                                    if (data.rows[i].routeid == graphic.attributes.routeid) {
                                        graphic.setSymbol(highrouteSymbol);
                                    }
                                });
                            }
                        });
                    } else {
                        $.messager.alert("提示", "请勾选特勤路线显示层。");
                    }
                }
            });

            $('#tbprotectline').datagrid("loadData", data);

        });
    }
    function showSpecial() {
        $.post("speciallinemanage!LoadJsonList.action",
   	 	 function (data) {
   	 	     for (var i = 0; i < data.rows.length; i++) {
   	 	         for (var j = 0; j < data.rows[i].crossAndRoute.length; j++) {
   	 	             dojo.forEach(map.graphics.graphics,
           		 function (graphic) {
           		     if (graphic.attributes.ptype == "cross") {
           		         if (data.rows[i].crossAndRoute[j].crossid == graphic.attributes.crossid) {
           		             	graphic.setSymbol(GetHighCrossShap(graphic.attributes.shap));
           		         }
           		     } else {
           		         if (data.rows[i].crossAndRoute[j].routeid == graphic.attributes.routeid) {
           		             graphic.setSymbol(guardSymbol);
           		         }
           		     }
           		 });
   	 	         }
   	 	     }
   	 	 });
    }
    function removeSpecial() {

        $.post("speciallinemanage!LoadJsonList.action",
   	 	 function (data) {
   	 	     for (var i = 0; i < data.rows.length; i++) {
   	 	         for (var j = 0; j < data.rows[i].crossAndRoute.length; j++) {
   	 	             dojo.forEach(map.graphics.graphics,
           		 function (graphic) {
           		     if (graphic.attributes.ptype == "cross") {
           		         if (data.rows[i].crossAndRoute[j].crossid == graphic.attributes.crossid) {
           		             graphic.setSymbol(crossSymbol);
           		         }
           		     } else {
           		         if (data.rows[i].crossAndRoute[j].routeid == graphic.attributes.routeid) {
           		             graphic.setSymbol(routeSymbol);
           		         }
           		     }
           		 });
   	 	         }
   	 	     }
   	 	 });
    }
    function showGraphic() {
        showCross();
        showRoute();
        showSignal();

        showCrossList();
        showRouteList();
        showSignalList();
        showroadlist();
        showregionList();
        showTrunkList();
        showRegionList();
        showSpecialList();
    }
    function CommonLayer(id, arrResult) {
        $("#" + id).click(function () {
            if ($("#" + id).attr("checked")) {

                switch (id) {
                    case "cksignal":
                        showSignal();
                        break;
                    case "ckrotue":

                        break;
                    case "ckcross":

                        break;
                    case "ckroad":
                        showRoad();
                        break;
                    case "ckregion":
                        // showregion(highlightSymbol);
                        showRegionArea();
                        break;
                    case "cktrunk":
                        showTrunk()
                        break;
                    case "ckharm":
                        showHarmRegionArea();
                        break;
                    case "ckgard":
                        showSpecial();
                        break;
                }

            } else {
                switch (id) {
                    case "cksignal":
                        RemoveGraphics(arrResult);
                        break;
                    case "ckrotue":

                        break;
                    case "ckcross":

                        break;
                    case "ckroad":
                        removeRoad();
                        break;
                    case "ckregion":

                        RemoveGraphics(regionResults);

                        break;
                    case "cktrunk":
                        removeTrunk();
                        break;
                    case "ckharm":
                        RemoveGraphics(harmResults);
                        break;
                    case "ckgard":
                        removeSpecial();
                        break;
                }

            }
        });
    }
    function BindCkEvent() {
        CommonLayer("cksignal", singalResults);
        CommonLayer("ckrotue", routeResults);
        CommonLayer("ckcross", crossResults);
        CommonLayer("ckroad", roadResults);
        CommonLayer("ckregion", regionResults);
        CommonLayer("cktrunk", trunkResults);
        CommonLayer("ckharm", harmResults);
        CommonLayer("ckgard", guardResults);
    }

    function RemoveGraphics(Results) {
        if (Results.length > 0) {
            dojo.forEach(Results, function (graphic) {
                map.graphics.remove(graphic);
            });
        }
        Results = [];
    }
    function initPageStyle() {
        $("#map").height($(document).height());
        var tbsigleHeight=$(document).height();
        
		$("#tt").tabs({height:tbsigleHeight,width:300});
	    document.getElementById("tbsignal").style.height=tbsigleHeight-55+"px";
	    document.getElementById("tbcross").style.height=tbsigleHeight-55+"px";
	    document.getElementById("tbroadSection").style.height=tbsigleHeight-55+"px";
	    document.getElementById("tbroad").style.height=tbsigleHeight-55+"px";
	    document.getElementById("tbtrunk").style.height=tbsigleHeight-55+"px";
	    document.getElementById("tbhamregion").style.height=tbsigleHeight-55+"px";
	    document.getElementById("tbprotectline").style.height=tbsigleHeight-55+"px";
	    
    }
    dojo.addOnLoad(init);
</script>
<script type="text/javascript">
    var t = true;
    var obj, a;
    function openclose(openclose) {
        var h = obj.offsetHeight;
        h += openclose * 5;
        if (h >= 240) {
            clearInterval(a);
            obj.style.height = "204px";
            t = true;
        }
        else if (h <= 25) {
            clearInterval(a);
            obj.style.height = "23px";
            t = true;
        }
        else obj.style.height = h + "px";
    }
    function getlink() {
        obj.onclick = function () {
            clearInterval(a);
            if (obj.offsetHeight >= 200)
                a = setInterval("openclose(-1)", 5);
            else
                a = setInterval("openclose(1)", 5);
        }
    }
    window.onload = function () {
        obj = document.getElementById("navMapLayer")
        obj.style.height = "23px";
        getlink();
    }
</script>
</html>
