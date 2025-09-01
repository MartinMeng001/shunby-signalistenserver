<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<%
	String path = request.getContextPath();
	session.setAttribute("moduleName", "module.system");
	String basePath = request.getScheme() + "://"
			+ request.getServerName() + ":" + request.getServerPort()
			+ path + "/";
%>

<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
	<head>
		<title>道路登记</title>
		<link rel="stylesheet" href="../../../jeasyui/thems/gray/easyui.css" type="text/css"></link>
		<link rel="stylesheet" href="../../../jeasyui/thems/icon.css" type="text/css"></link>
		<link rel="stylesheet" href="../../../CSS/jeasyui.css" type="text/css"></link>
		<script type="text/javascript" src="../../../jeasyui/jquery-1.7.2.min.js"></script>
		<script type="text/javascript" src="../../../jeasyui/jquery.easyui.min.js"></script>
		<link rel="stylesheet" type="text/css" href="../../../CSS/PublicUI.css">
		<link rel="stylesheet" href="../../../CSS/Common.css" type="text/css"></link>
		<link rel="stylesheet" type="text/css"
			href="../../../CSS/stylesheets/css3buttons.css">
	  <link rel="stylesheet" type="text/css" href="../../../js/arcgis/claro.css" />
	</head>
	<body class="claro">
	<div style="background:white">
		<div class="contentareafull" id="WinDiv" title="道路登记">
			<div class="toptitleareafull" >
				&nbsp;&nbsp;<span style="float:left;">系统-->道路登记 &nbsp;&nbsp;&nbsp;&nbsp;</span>
					<span class="mapStateUnSelected" id="mapedit" >编辑状态</span>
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
							&nbsp;&nbsp;道路操作
						</div>
						<div class="operatebutton">
							<br />
							<a href="javascript:enter()" class="button"><span class="Register icon"></span>登&nbsp;&nbsp;记</a>
							<br />
							<br />
							<a href="javascript:edit()" class="button"><span class="Edit icon"></span>修&nbsp;&nbsp;改</a>
							<br />
							<br />
							<a href="javascript:Deleteline()" class="button"><span class="Del icon"></span>删&nbsp;&nbsp;除</a>
							<br />
							<br />
						</div>
						<div class="operatetitleList">
							&nbsp;&nbsp;道路列表
						</div>
						<div class="operatelist">
							 <table id="tt" width="300px",height="330px">
							 </table>
						</div>
					</td>
				</tr>
			</table>
		</div>
		<div id="winEdit"></div>
		<div id="hideData">
			<input name="roadid" type="hidden" id="roadid" value="" />
		</div>
		</div>
	</body>
	<SCRIPT src="../../../js/common.js"  type="text/javascript"></SCRIPT>
	<script type="text/javascript"
		src="../../../jeasyui/jquery-1.7.2.min.js"></script>
	<script type="text/javascript"
		src="../../../jeasyui/jquery.easyui.min.js"></script>
	<script type="text/javascript"
		src="../../../jeasyui/datagrid-scrollview.js"></script>
	<SCRIPT src="../../../js/common.js" type="text/javascript" charset="utf-8"></SCRIPT>
	<script type="text/javascript"
		src="../../../js/jquery.multiselect2side.js"></script>
	<script src="../../../js/checkRegex.js" type="text/javascript"></script>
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

	var markGeomerty;
	var crossArr=[];
	var routeArr=[];
	var mapState="view";
	function init() {
		initPageStyle();
		MapStateClick();
		$.post("mapgeo!LoadJsonObjByID.action?id="+mapid,function(data)
        {
            InitMap(data);
           // dojo.connect(map, "onLoad", showroadList);
			dojo.connect(map, "onLoad", showGraphic);
			dojo.connect(map, "onLoad", initToolbar);
       	});
	}
	function initToolbar(map) {
		dojo.connect(map.graphics, "onClick", function(evt) {
           if(evt.graphic.attributes.ptype=="cross")
           {
             if(evt.graphic.attributes.ck==0)
             { 
                crossArr.push(evt.graphic.attributes.crossid.toString());
                evt.graphic.setSymbol(GetHighCrossShap(evt.graphic.attributes.shap));
               	evt.graphic.attributes.ck=1;
             }else
             {
                crossArr.remove(evt.graphic.attributes.crossid.toString());
                evt.graphic.setSymbol(GetCommonCrossShap(evt.graphic.attributes.shap));
              	evt.graphic.attributes.ck=0;
             }
             
           } 
		});
	}
	
	function SetDefault()
	{
	    dojo.forEach(map.graphics.graphics,function(graphic){ 
             if(graphic.attributes.ptype=="cross"){
                graphic.setSymbol(GetCommonCrossShap(graphic.attributes.shap)); 
             }else
             {
                graphic.setSymbol(routeSymbol); 
             }
           });
	}
	function showGraphic()
	{
		    map.graphics.clear();
		    showroadList();
		    showCross();
		    showRoute();
		    crossArr=[];
	}
    function Deleteline()
    {
      		if ($("#roadid").val() != "") {
				   $.messager.confirm('信息', '您确定删除吗?', function(r) {
					 if (r) {
								DelData( $("#roadid").val());//del
							   
							}
					 });
				} else {
						alert('请选择要删除的数据。');
				}
								
    }
	function DelData(id)
      {
                var url = 'road!Del.action';
                var params = {
                            id:id             
                       };
                $.post(url, params,showGraphic, 'json');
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
    function showroadList()
    {
       $.post("road!LoadJsonList.action",function(data)
           {
            
             $('#tt').datagrid({
						width:300,
						heigth:500,
						fitColumns:true,
						rownumbers:true,
						singleSelect:true,
						columns:[[  
						            {field:'id',title:'ID',width:100,hidden:true}, 
        							{field:'name',title:'道路名称',width:100},  
        							{field:'orientation',title:'道路方向',width:100,formatter:formatdirectionInPage}
    							]],
						onClickRow: function(rowIndex, rowData)
    				        {
    				           $("#roadid").val(rowData.id);
    				           SetDefault();
    				           $.post("road!LoadJsonBusiness.action?ROADID="+rowData.id,function(data)
       								{
       		 							  for(var i=0;i<data.rows.length;i++)
       		 							  {
       		 							    dojo.forEach(map.graphics.graphics,function(graphic){ 
       		 							        if(graphic.attributes.ptype=="cross"){
              									 if(data.rows[i].crossid==graphic.attributes.crossid)
       		 							      		{
       		 							       		    graphic.setSymbol(GetHighCrossShap(graphic.attributes.shap)); 
       		 							       		    markGeomerty=graphic.geometry
       		 							     	    }
       		 							     	 }else{
            									  if(data.rows[i].routeid==graphic.attributes.routeid)
       		 							      		{
       		 							       			 graphic.setSymbol(highrouteSymbol); 
       		 							     	    }
       		 							     	   }	
            								 });
       		 							  }
       		 							  map.centerAndZoom(markGeomerty,3);
       							    });
    				        }
						});
			  $('#tt').datagrid("loadData",data);
           })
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
						 var graphic;
                    	if( mapState=="view"){ 
							 graphic = CreateMapPic(data.rows[i].name,ShowWindonBase,myPoint,GetCommonCrossShap(data.rows[i].shap));
						}else
						{   
					  	    graphic = CreateMapPicWithoutInfo(myPoint,GetCommonCrossShap(data.rows[i].shap));
						}
					graphic.setAttributes( {"ptype":"cross","ck":"0","crossid":data.rows[i].crossid,"shap":data.rows[i].shap});
					map.graphics.add(graphic);
		
             }
       
           });
	}
	
	function GetCrossidOfJoson()
	{
	   var  jsonObjects="";
	   for(var i=0;i<crossArr.length;i++)
            {
                jsonObjects+="{'crossid':"+crossArr[i]+"},";
            }
            jsonObjects=jsonObjects.substring(0,jsonObjects.length-1);
            jsonObjects+="]}";
            jsonarr="{'crossids': ["+jsonObjects;
            
       return jsonarr;
	}
	function MapStateClick()
	{
	   $("#mapedit").click(function() {
	   			mapState="edit";
	   			$("#roadid").val("");
	   			showGraphic();
	   			$("#mapedit").removeClass();
	            $("#mapedit").addClass("mapStateSelected");
	            $("#mapview").addClass("mapStateUnSelected");
	   });
	   $("#mapview").click(function() {
	       
	       mapState="view";
	       showGraphic();
	       $("#mapview").removeClass();
	       $("#mapview").addClass("mapStateSelected");
	       $("#mapedit").addClass("mapStateUnSelected");
	      });
	}
	function initPageStyle() {
		$("#map").height($(document).height() - 50);
		var tbsigleHeight=$(document).height()-305;
        document.getElementById("tt").style.height=tbsigleHeight+"px";
		//$("#map").width($(document).width() - 310);
	}
	
	dojo.addOnLoad(init);
</script>
<script type="text/javascript">
	function enter() 
	{
	    if(mapState=="edit"){
		$.getJSON("road!Addpage.action", function(data) 
		{
			if (data.pass == "false")
				$.messager.alert("提示","对不起，您没有此权限，请联系管理员！");
			else
			    if(crossArr.length>0){
			        var params = {
		    						jsonObjects:GetCrossidOfJoson()        
     							};
           		   $.post("road!PrepareCrossRoute.action",params,function(data)
			       		{
			       		  if (data.message!=""){
			       		    alert(data.message);
			       		  }else{
			       		 	 openWin('#winEdit','道路登记',600,400,'RoadEnter.jsp?otype="add"');
			       		  }
			       		});
					
				}else
				{
				    $.messager.alert("提示","对不起，请选择路口！");
				}
		});}
		else
		{
		    $.messager.alert("提示","请在编辑状态下进行操作。");
		}
	}
	function edit()
		{
		    if(mapState=="edit"){
		   $.getJSON("road!Editpage.action",function(data)
		   {
				var row = $('#tt').datagrid('getSelected');
				if (row)
				{
					id=row.id;
					$("#roadid").val(id);							   							    
					if(data.pass =="false")
						$.messager.alert("提示","对不起，您没有此权限，请联系管理员！");					  
					else 
						{
							
							openWin('#winEdit','道路登记',600,400,'RoadEnter.jsp');
						}
				}
				else 
				{
				  	$.messager.alert("提示",'请选择数据。');
			    }
			});	}
			else
			{
			    $.messager.alert("提示","请在编辑状态下进行操作。");
			}	  
		}    
	</script>
</html>
