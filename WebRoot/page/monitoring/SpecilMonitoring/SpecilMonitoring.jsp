<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<%
	String path = request.getContextPath();
%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=UTF-8" />
		<title>特勤任务监控</title>
		<link rel="stylesheet" type="text/css"
			href="../../../CSS/PublicUI.css">
		<link href="../../../CSS/nav.css" rel="stylesheet" type="text/css" />
		<link href="../../../CSS/MasterCss.css" rel="stylesheet"
			type="text/css" />
		<link rel="stylesheet" href="../../../CSS/Common.css" type="text/css"></link>
		<link rel="stylesheet" type="text/css"
			href="../../../CSS/stylesheets/css3buttons.css">
		<link rel="stylesheet" href="../../../CSS/commanTable.css"
			type="text/css"></link>
		<link rel="stylesheet" href="../../../CSS/dropable.css"
			type="text/css"></link>
		<link rel="stylesheet" href="../../../CSS/stylesheets/simulation.css"
			type="text/css"></link>
		<link rel="stylesheet" type="text/css" href="../../../js/arcgis/claro.css" />
		<link rel="stylesheet" href="../../../jeasyui/thems/gray/easyui.css"
			type="text/css"></link>
        <link rel="stylesheet"
			href="../../../jeasyui/thems/default/easyui.css" type="text/css"></link>
		<link rel="stylesheet" href="../../../jeasyui/thems/icon.css"
			type="text/css"></link>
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
									<table cellpadding="0" cellspacing="0" border="0"
										width="100%" >
										<tr>
											<td style="width:100%">
												  <table id="tt">
												 </table>
											</td>
										</tr>
										<tr>
										    <td style="padding-left:125px">
										 	 <a href="javascript:moniter()" class="button"><span class="StartListen icon"></span>监&nbsp;&nbsp;控</a>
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
	<script type="text/javascript"
		src="../../../jeasyui/jquery-1.7.2.min.js"></script>
	<script type="text/javascript" src="../../../js/slide.js"></script>
	<script type="text/javascript"
		src="../../../jeasyui/jquery.easyui.min.js"></script>
     <SCRIPT src="../../../js/common.js" type="text/javascript" charset="utf-8"></SCRIPT>
    <script type="text/javascript"
		src="../../../js/MapElement.js"></script>
	<script type="text/javascript">
	var djConfig = {
		parseOnLoad : true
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

	
	var trunkLines=[];
	var phaseArr = [];
	var timeContArr =[];
	var baseArr=[];
	var markCenter;
	var crossids;
	var lineid;
	var timercount;
	var timer;
	var isMoiter=0;
	function init() {
		initPageStyle();
	    $.post("mapgeo!LoadJsonObjByID.action?id="+mapid,function(data)
         {
            InitMap(data);
			dojo.connect(map, "onLoad", showGraphic);
			dojo.connect(map, "onLoad", showBaseInfo);
			dojo.connect(map, "onLoad", function(){MayObject.disableMapZoom()});
			dojo.connect(map, "onLoad", function(){MayObject.setcenter()});
       	});
	 }

	function moniter()
	{
	   var rows = $('#tt').datagrid('getSelections');
	   if(rows.length!=0){
	     lineid = rows[0].sid;
	     $.post("speciallinemanage!LoadJsonBusiness.action?LINEID="+rows[0].sid,function(data){
       					 var clossid='';
       		 			 for(var i=0;i<data.rows.length;i++)
       		 			 	{
       		 			 	    if(data.rows[i].crossid!=""){
       		 						clossid+=data.rows[i].crossid+",";
       		 					}
       		 				}
	       		 	     clossid = clossid.substring(0,clossid.length-1);
		   				 crossids = clossid;
	                  	 LoadBasePic();
                  });
	   }else
	   {
	      alert("请选择特勤路线进行监控。")
	   }
	   
	 //  map.graphics.clear();

	} 
	var flag=0;
    function Monitorlinesignalphase()
    {
    
       var phasetype;
       var url="Monitor!Monitorspecialline.action?refresh=0&lineid="+lineid+"&corssids="+crossids;
      
       $.ajax({  
                type: 'POST',
				async: false,
				url: url,
				success: function(data){//1  
				            removeGraphics(phaseArr);
				            for(var i=0;i<data.cross.length;i++)
				            {
				                phasetype = data.cross[i].direction;
			                	$.ajax({
							            type: 'POST',
							            url: "cross!GetCrossByid.action?id="+data.cross[i].crossid,
							            async: false,
							            success: function (data){
										    var myPoint2 =createPoint(data.longtitude ,data.latitude+0.018) ;
										    
										    for(var m=0;m<phasetype.length;m++){
										      direction =phasetype[m].direction;
										      switch(phasetype[m].direction)
										      {
										         case 0:
										           myPoint = createPoint(data.longtitude-0.003,data.latitude+0.054);
										           break;
										         case 1:
										           myPoint = createPoint(data.longtitude+0.003,data.latitude+0.054);
										           break;
										         case 2:
										           myPoint = createPoint(data.longtitude+0.008,data.latitude+0.048);
										           break;
										         case 3:
										           myPoint = createPoint(data.longtitude+0.008,data.latitude+0.037);
										           break;
										         case 4:
										           myPoint = createPoint(data.longtitude+0.002,data.latitude+0.033);
										           break;
										         case 5:
										           myPoint = createPoint(data.longtitude-0.004,data.latitude+0.033);
										           break;
										         case 6:
										           myPoint = createPoint(data.longtitude-0.012,data.latitude+0.040);
										           break;
										         case 7:
										           myPoint = createPoint(data.longtitude-0.012,data.latitude+0.048);
										           break;
										        }
										   	    var graphic = CreateMapPic("",ShowWindonBase,myPoint,GetPhaseSymbole(direction+"_"+phasetype[m].directionpass));
													map.graphics.add(graphic);
													phaseArr.push(graphic);
											}
						                    if(flag==0){
										    var graphic3 = new esri.Graphic(myPoint2);
							  			    textSymbol =  new esri.symbol.TextSymbol().setColor( 
						           			new dojo.Color([255,0,0])).setFont(
						           			new esri.symbol.Font("8pt").setWeight(esri.symbol.Font.WEIGHT_BOLD)) ;
							   			   	graphic3.setSymbol(textSymbol);
							   			  	
							   			  	map.graphics.add(graphic3);
							   			  	
						  				  	timeContArr.push(graphic3);
						  				  	}
							            },
							            dataType: 'json'
							        });
				            }//for	
				          flag=1;
				}//1
		});
    }
    function Monitorlinesignallefttime()
    {       
       		removeGraphics(timeContArr);
            for(var i=0;i<timeContArr.length;i++)
            {
               	timeContArr[i].symbol.setText("      "+lefttimeArr[i]+"秒");
               	map.graphics.add(timeContArr[i]);
               	if(lefttimeArr[i]>0){
               		lefttimeArr[i]--;
               	}
           }  
    }
    var lefttimeArr = [];
    function  LoadBasePic()
    {  
        flag=0;
        timeContArr=[];
        removeGraphics(baseArr);
        removeGraphics(timeContArr);
        removeGraphics(phaseArr);
         $.ajax({
            type: 'POST',
            url: "Monitor!Monitorspecialline.action?refresh=1&lineid="+lineid+"&corssids="+crossids,
            async: false,
            success: function (data) {
               lefttimeArr =[];
	           for(var i=0;i<data.cross.length;i++)
	           {   
	                lefttimeArr.push(data.cross[i].interval);
	                $.ajax({
					            type: 'POST',
					            url: "cross!GetCrossByid.action?id="+data.cross[i].crossid,
					            async: false,
					            success: function (data){
						               var myPoint3 = createPoint(data.longtitude,data.latitude+0.035); 
							           var graphic5 = new esri.Graphic(myPoint3);
							  		   if (data.shap=="1"){graphic5.setSymbol(crossCountZeroSymbol1);}
							           else if (data.shap=="2"){graphic5.setSymbol(crossCountZeroSymbol2);}
							           else if (data.shap=="3"){graphic5.setSymbol(crossCountZeroSymbol3);}
							           else if (data.shap=="4"){graphic5.setSymbol(crossCountZeroSymbol4);}
							           else if (data.shap=="5"){graphic5.setSymbol(crossCountZeroSymbol5);}
							           else if (data.shap=="6"){graphic5.setSymbol(crossCountZeroSymbol6);}
							           else if (data.shap=="7"){graphic5.setSymbol(crossCountZeroSymbol7);}
							  		   map.graphics.add(graphic5);
							  	       baseArr.push(graphic5);
					            },
					            dataType: 'json'
					        });
	  	       }
            },
            dataType: 'json'
        });
        timer= setInterval(Monitorlinesignalphase,500);//moniter 
        timercount=setInterval(Monitorlinesignallefttime,1000);
        isMoiter =1;
    }
    function formatdirectionInPage(val,row)
	{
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
    function showGraphic() {
	       $.post("speciallinemanage!LoadJsonList.action",function(data)
           {
                $('#tt').datagrid({
						
						fitColumns:true,
						singleSelect:true,
						columns:[[  
						            {field:'sid',title:'ID',width:100,hidden:true}, 
						            {field:'name',title:'名称',width:100},
        							{field:'direction',title:'方向',width:100,formatter:formatdirectionInPage}
    							]],
    				    onClickRow: function(rowIndex, rowData)
    				        {
    				             if(isMoiter==1){
		    				          clearInterval(timer);
		    				          clearInterval(timercount);
		    				          removeGraphics(baseArr);
		         					  removeGraphics(phaseArr);
		         					  removeGraphics(timeContArr);
         					  	}
    				            SetDefault();
    				            $.post("speciallinemanage!LoadJsonBusiness.action?LINEID="+rowData.sid,function(data)
       								{
       		 							  for(var i=0;i<data.rows.length;i++)
       		 							  {
       		 							      dojo.forEach(map.graphics.graphics,function(graphic){ 
              									 if(data.rows[i].crossid==graphic.attributes.crossid)
       		 							      		{    
       		 							      		    // ids+=data.rows[i].crossid+",";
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
	/********base road info (cross and route)************/
	function showBaseInfo()
	{
	   showRoute();
	   showCross();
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
					graphic.setAttributes( {"ptype":"route","ck":"0","routeid":data.rows[i].routeid,"dircetion":"1"});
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

					ShowWindonBase =showCrossInfo(data.rows[i]);
                    
					var  graphic = CreateMapPic(data.rows[i].name,ShowWindonBase,myPoint,GetCommonCrossShap(data.rows[i].shap));
					graphic.setAttributes( {"ptype":"cross","ck":"0","crossid":data.rows[i].crossid,"shap":data.rows[i].shap});
					map.graphics.add(graphic);
		
             }
       
           });
	}
	function initPageStyle() {
	    $("#map").height($(document).height());
         var tbsigleHeight=$(document).height();
		$("#tt").datagrid({height:tbsigleHeight-30,width:300});
	}
	dojo.addOnLoad(init);
</script>
</html>