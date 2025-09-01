<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<%
	String path = request.getContextPath();
%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=UTF-8" />
		<title>信号机状态、故障监控</title>
		<link rel="stylesheet" type="text/css"
			href="../../../CSS/PublicUI.css">
		<link href="../../../CSS/nav.css" rel="stylesheet" type="text/css" />
		<link href="../../../CSS/MasterCss.css" rel="stylesheet"
			type="text/css" />
		<link rel="stylesheet" href="../../../CSS/Common.css" type="text/css"></link>
		<link rel="stylesheet" href="../../../CSS/css3buttons.css"
			type="text/css"></link>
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
	<body  class="claro">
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
										<div id="tt2" class="easyui-tabs">
											<div title="故障路口" style="padding: 10px;">
												<table id="tt">
												</table>
											</div>
										</div>
										<div id="tttab" class="easyui-tabs">
											<div title="信号机" style="padding: 10px;">
												<table id="tt1">
												</table>
											</div>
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
	<script type="text/javascript"
		src="../../../jeasyui/jquery-1.7.2.min.js"></script>
	<script type="text/javascript" src="../../../js/slide.js"></script>
	<script type="text/javascript"
		src="../../../jeasyui/jquery.easyui.min.js"></script>
	<script type="text/javascript">
	var djConfig = {
		parseOnLoad : true
	};
   </script>
	<script type="text/javascript" src="../../../js/arcgis/arcgis.js"></script>
   <SCRIPT src="../../../js/common.js" type="text/javascript"></SCRIPT>
   <script type="text/javascript"
		src="../../../js/MapElement.js"></script>
	<script type="text/javascript">
	dojo.require("dijit.layout.BorderContainer");
	dojo.require("dijit.layout.ContentPane");
	dojo.require("esri.map");
	dojo.require("esri.layers.agstiled");
	dojo.require("esri.toolbars.draw");
	dojo.require("esri.geometry");
	dojo.require("esri.dijit.InfoWindow");

	
	var time;
	var connectstatus=[];
	function init() {
		initPageStyle();
	   	$.post("mapgeo!LoadJsonObjByID.action?id="+mapid,function(data)
         {
            InitMap(data);
			dojo.connect(map, "onLoad", showList);
			
			
       	});
	}
	function ClearGraphicsByID(id)
	{
	    for(var i=0; i<map.graphics.graphics.length;i++)
        {
              if(map.graphics.graphics[i].attributes.crossid==id){
                map.graphics.remove(map.graphics.graphics[i]);
                break;
         	}
        }
	}
	function Reflash(indata)
	{
	  	return function()
	  	{
		  	   $.ajax({  
						async: false,
						url: "cross!GetCrossByid.action?id="+indata.crossid+"&connectstatus="+indata.connectstatus,
						success: function(data){//2  		
			                    var myPoint = {
									"geometry" : {
									"x" : data.longtitude,
									"y" : data.latitude,
									"spatialReference" : {
										"wkid" : "WGS84"
													}
											}
										}
								ShowWindonBase = showCrossInfo(data);
								var MyinfoTemplate = new esri.InfoTemplate();
								MyinfoTemplate.setTitle(data.name);
								MyinfoTemplate.setContent(ShowWindonBase);
			                   
								var graphic = new esri.Graphic(myPoint);
								
								if(data.connectstatus!=0)
								{
								  	graphic.setSymbol(errorSymbol);
								}else{
									graphic.setSymbol(defaultSymbol);
								}
								graphic.setInfoTemplate(MyinfoTemplate);
								graphic.setAttributes( {"crossid":data.crossid});
							
								ClearGraphicsByID(data.crossid);
								map.graphics.add(graphic);
						
						}//2
	        });
	  	}
	}
	
    function Monitorsignalevent()
    {  

       $.ajax({  
               
				async: false,
				url: "Monitor!Monitorsignalevent.action",
				success: function(data){//1  
				     for(var i=0;i<data.cross1.length;i++)
           			 {//for 	
           			       
							if(i%5==0)
							{
							  var reflash=Reflash(data.cross1[i])
							  setTimeout(reflash, 1000);
							}else
							{
							   Reflash(data.cross1[i])();
							  	
							}
				     }//for

				    $('#tt').datagrid({
						fitColumns:true,
						rownumbers:true,
						singleSelect:true,
						columns:[[  
						            {field:'crossid',title:'ID',width:100,hidden:true}, 
        							{field:'crossname',title:'路口名称',width:80},  
        							{field:'connectstatus',title:'路口状态',width:70,formatter:function(val,row)
        							 {
        							   if (val!=0){  
                								return '<span style="color:red;">故障</span>';  
            									} else {  
               									 return '<span style="color:green;">连接</span>'; 
           									    }  
        							 }
        							},
        							{field:'eventno',title:'故障内容',width:80}
    							]]
						});
            
			   			$('#tt').datagrid("loadData",data.cross1);
				}//1
		});
    }
    
	function showList() {
	      $.post("cross!LoadJsonList.action",function(data)
           {
             $('#tt1').datagrid({
						fitColumns:true,
						rownumbers:true,
						singleSelect:true,
						columns:[[  
						            {field:'crossid',title:'ID',width:60,hidden:true}, 
        							{field:'name',title:'路口名称',width:70},  
        							{field:'shap',title:'路口形状',width:70,formatter:formatsharp
        							}
    							]],
						onClickRow: function(rowIndex, rowData)
    				        {
    				          
    				        }
						});
            
			  $('#tt1').datagrid("loadData",data);
			  });
			 Monitorsignalevent();
             timer= setInterval(Monitorsignalevent, 10000);
	}
	function initPageStyle() {
	   $("#map").height($(document).height());
        var tbsigleHeight=$(document).height();
		$("#tt2").tabs({height:300,width:300});
		$("#tttab").tabs({height:tbsigleHeight-310,width:300});
	    document.getElementById("tt").style.height=240+"px";
        document.getElementById("tt1").style.height=tbsigleHeight-365+"px";
        

	}
	
	dojo.addOnLoad(init);
</script>
</html>