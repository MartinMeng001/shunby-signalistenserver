<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<%
	String path = request.getContextPath();
%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=UTF-8" />
		<title>信号机相序监控</title>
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
	<body class="claro" >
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
		src="../../../js/MapElement.js"></script>
	<script type="text/javascript"
		src="../../../jeasyui/jquery-1.7.2.min.js"></script>
	<script type="text/javascript" src="../../../js/slide.js"></script>
	<script type="text/javascript"
		src="../../../jeasyui/jquery.easyui.min.js"></script>
     <SCRIPT src="../../../js/common.js" type="text/javascript"></SCRIPT>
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
	var crossids;
	var phaseArr = [];
	var baseArr =[];
	var timer;
	var isMoiter=0;
	function init() {
		initPageStyle();
	  	$.post("mapgeo!LoadJsonObjByID.action?id="+mapid,function(data)
         {
            InitMap(data);
			dojo.connect(map, "onLoad", InitBaseInfo);
			dojo.connect(map, "onLoad", function(){MayObject.disableMapZoom()});
			dojo.connect(map, "onLoad", function(){MayObject.setcenter()});
		   
       	});

	}
	function moniter()
	{
	   var rows = $('#tt').datagrid('getSelections');
	   if(rows.length<=8){
	   var clossid='';
	   for(var i=0;i<rows.length;i++)
	   {
	      clossid+=rows[i].crossid+",";
	   }
	    clossid = clossid.substring(0,clossid.length-1);
	    crossids = clossid;
	    LoadBasePic();
	   }else
	   {
	       alert("请选择小于8个路口进行监控。")
	   }
	 //  map.graphics.clear();
	}
	
    function Monitorlinesignalphase()
    {
       var phasetype;
       var url= "Monitor!Monitorsignalphase.action?refresh=0&corssids="+crossids;
       $.ajax({  
        	async: false,
	        url: url,
	        success: function(data){  
                       		 removeGraphics(phaseArr);
					            for(var i=0;i<data.cross.length;i++)
					            {
					                phasetype = data.cross[i].direction;
					                $.ajax({  
									        	async: false,
										        url: "cross!GetCrossByid.action?id="+data.cross[i].crossid,
										        success: function(data){  
									                    var myPoint;
									                    var direction;
													    for(var m=0;m<phasetype.length;m++){
													      direction =phasetype[m].direction;
													      switch(phasetype[m].direction)
													      {
													         case 0:
													           myPoint = createPoint(data.longtitude-0.003,data.latitude+0.036);
													           break;
													         case 1:
													           myPoint = createPoint(data.longtitude+0.003,data.latitude+0.036);
													           break;
													         case 2:
													           myPoint = createPoint(data.longtitude+0.008,data.latitude+0.030);
													           break;
													         case 3:
													           myPoint = createPoint(data.longtitude+0.008,data.latitude+0.020);
													           break;
													         case 4:
													           myPoint = createPoint(data.longtitude+0.002,data.latitude+0.015);
													           break;
													         case 5:
													           myPoint = createPoint(data.longtitude-0.004,data.latitude+0.015);
													           break;
													         case 6:
													           myPoint = createPoint(data.longtitude-0.012,data.latitude+0.020);
													           break;
													         case 7:
													           myPoint = createPoint(data.longtitude-0.012,data.latitude+0.030);
													           break;
													      }
													   	   var 	graphic = CreateMapPic("",ShowWindonBase,myPoint,GetPhaseSymbole(direction+"_"+phasetype[m].directionpass));
																map.graphics.add(graphic);
																phaseArr.push(graphic);
														} 		
																								
															
															}///3
											});
					                
					            }//2
						}//1
		});

    }
    function  LoadBasePic()
    {
         removeGraphics(baseArr);
         removeGraphics(phaseArr);
         $.ajax({
            type: 'POST',
            url:  "Monitor!Monitorsignalphase.action?refresh=1&corssids="+crossids,
            async: false,
            success: function (data) {
	           for(var i=0;i<data.cross.length;i++)
	           {   
	                $.ajax({
					            type: 'POST',
					            url: "cross!GetCrossByid.action?id="+data.cross[i].crossid,
					            async: false,
					            success: function (data){
						               var myPoint3 = createPoint(data.longtitude,data.latitude+0.025); 
							           var graphic5 = new esri.Graphic(myPoint3);
							           graphic5.setSymbol(crossPhaseSymbol);
		
							           if (data.shap=="1"){graphic5.setSymbol(shap1map);}
							           else if (data.shap=="2"){graphic5.setSymbol(shap2map);}
							           else if (data.shap=="3"){graphic5.setSymbol(shap3map);}
							           else if (data.shap=="4"){graphic5.setSymbol(shap4map);}
							           else if (data.shap=="5"){graphic5.setSymbol(shap5map);}
							           else if (data.shap=="6"){graphic5.setSymbol(shap6map);}
							           else if (data.shap=="7"){graphic5.setSymbol(shap7map);}
							           
							  		   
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
        isMoiter =1;
    }
    function InitBaseInfo()
    {
       showCrossList();
       showCross();
    }
    function showCrossList() {
        $('#tt').treegrid({
				rownumbers: true,
				animate:true,
				collapsible:true,
				fitColumns:true,
				url:'region!LoadCross.action',
				idField:'id',
				treeField:'name',
			    checkbox: false,
				singleSelect:false,
				columns:[[ 
					{field:'name',title:'路口名称',width:180,align:'left'},
					{field:'crossid',title:'',width:40,hidden:true},
					{field:'ck',title:'',width:40,checkbox:false},
					{field:'_parentId',title:'',width:40,hidden:true}
				]],
				onClickRow: function(row)
    				        {
    				           if(row._parentId==undefined){
    				             alert("根节点不能被选择");
    				             $('#tt').treegrid('unselect', row.id); 
    				           }else{
    				             if(isMoiter==1){
		    				         clearInterval(timer);
		    				         HighShowSelectedSingnal();
		    				         alert('重新选择信号机后，请点击"监听"按钮，进行监听');
	       					  	}else
	       					  	 {
	       					  	      HighShowSelectedSingnal();
	       					  	 }

    				           }
    				        }
			});
	     /* $.post("cross!LoadJsonList.action",function(data)
           {
             $('#tt').datagrid({
						width:300,
						heigth:150,
						fitColumns:true,
						rownumbers:true,
						//singleSelect:true,
						columns:[[  
						            {field:'crossid',title:'ID',width:100,hidden:true}, 
        							{field:'name',title:'路口名称',width:100},  
        							{field:'shap',title:'路口形状',width:70,formatter:formatsharp
        							},
        							{field:'ck',title:'',width:40,checkbox:true}
    							]],
						onClickRow: function(rowIndex, rowData)
    				        {
    				           crossids.put(rowData.crossid);
    				        }
						});
            
			  $('#tt').datagrid("loadData",data);
			  });*/
     
	}
	function HighShowSelectedSingnal()
	{
	     removeGraphics(baseArr);
         removeGraphics(phaseArr);
	     SetDefaultStyle(map.graphics.graphics,defaultSymbol);
	     var rows = $('#tt').datagrid('getSelections');
	     for(var i = 0;i < rows.length;i++)
             {       
                dojo.forEach(map.graphics.graphics,function(graphic){ 
                   if(graphic.attributes.crossid==rows[i].crossid)
                     {
                        graphic.setSymbol(highSignal);
                     }
                }); 
             }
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
                    
					var graphic = CreateMapPic(data.rows[i].name,ShowWindonBase,myPoint,defaultSymbol);
					graphic.setAttributes( {"ptype":"cross","ck":"0","crossid":data.rows[i].crossid});
					map.graphics.add(graphic);
		
             }
       
           });
	}
	function initPageStyle() {
	   $("#map").height($(document).height());
         var tbsigleHeight=$(document).height();
		$("#tt").treegrid({height:tbsigleHeight-30,width:300});
	}
	dojo.addOnLoad(init);
</script>
</html>