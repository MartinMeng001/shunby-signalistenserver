<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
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

		<title>交通辖区</title>

		<link rel="stylesheet" href="../../../jeasyui/thems/gray/easyui.css"
			type="text/css"></link>
		<link rel="stylesheet" href="../../../jeasyui/thems/icon.css"
			type="text/css"></link>
		<link rel="stylesheet" href="../../../CSS/jeasyui.css" type="text/css"></link>
		<link rel="stylesheet" type="text/css" href="../../../js/arcgis/claro.css" />
		<link rel="stylesheet" type="text/css"
			href="../../../CSS/PublicUI.css">
		<link rel="stylesheet" href="../../../CSS/Common.css" type="text/css"></link>
		<link rel="stylesheet" type="text/css"
			href="../../../CSS/stylesheets/css3buttons.css">
		<link rel="stylesheet" href="../../../CSS/jquery.multiselect2side.css" />

	</head>

	<body  class="claro">
	<div style="background:white">
		<div class="contentareafull" id="WinDiv" title="交通辖区">
			<div class="toptitleareafull">
				&nbsp;&nbsp;<span style="float:left;">系统-->交通辖区&nbsp;&nbsp;&nbsp;&nbsp;</span>
				
				<span class="mapStateUnSelected" id="mapeditmany">编辑多选</span>
				<span class="mapStateUnSelected" id="mapeditsigle">编辑单选</span>
				<span class="mapStateSelected" id="mapview">浏览状态</span>
			</div>
			<table cellpadding="0" cellspacing="0" border="0" class="listtable">
				<tr>
					<td class="mapArea">
						<div id="map">
						</div>
					</td>
					<td class="operatelistarea" valign="top">
						<div class="operatetitleList">
							&nbsp;&nbsp;辖区操作
						</div>
						<div class="operatebutton">
							<br />
							<a href="javascript:enter()" class="button"><span class="Register icon"></span>登&nbsp;&nbsp;记</a>
							<br />
							<br />
							<a href="javascript:edit()"  class="button"><span class="Edit icon"></span>修&nbsp;&nbsp;改</a>
							<br />
							<br />
							<a href="javascript:DeleteRegion()" class="button"><span class="Del icon"></span>删&nbsp;&nbsp;除</a>
							<br />
							<br />
						</div>
						<div class="operatetitleList">
							&nbsp;&nbsp;辖区列表
						</div>
						<div class="operatelist">
							<br />
							辖区：
							<input id="cc" name="region" value="请选择"   style="width:150px;" >  
							<br />
							<br />
							<div class="operatelist" id="operatelist">
							<table id="tt">
							</table>
						</div>
						</div>
					</td>
				</tr>
			</table>
		</div>
		<div id="hideData">
			<input name="regionid" type="hidden" id="regionid" value="" />
		</div>
		<div id="winEdit"></div>
		</div>
	</body>
	<script type="text/javascript"
		src="../../../jeasyui/jquery-1.7.2.min.js"></script>
	<script type="text/javascript"
		src="../../../jeasyui/jquery.easyui.min.js"></script>
	<script type="text/javascript"
		src="../../../jeasyui/datagrid-scrollview.js"></script>
	<SCRIPT src="../../../js/common.js" type="text/javascript"></SCRIPT>
	<script type="text/javascript"
		src="../../../js/jquery.multiselect2side.js"></script>
	<script src="../../../js/checkRegex.js" type="text/javascript"></script>
	<script type="text/javascript" src="../../../js/arcgis/arcgis.js"></script>
    <script type="text/javascript"
		src="../../../js/MapElement.js"></script>
	<script type="text/javascript">
		function enter() {
		     if(mapState=="edit"){
		    // alert(markGeomerty);
			$.getJSON("region!Addpage.action", function(data) {
				if (data.pass == "false")
					alert("对不起，您没有此权限，请联系管理员！");
				else
					openWin('#winEdit', '交通辖区', 550, 350, 'AreaEnter.jsp?otype="add"');
			});
			}else
			{
		  	 $.messager.alert("提示","请在编辑状态下进行操作。");
			}
		}
		function edit()
		{ 
		       if(mapState=="edit"){
		           
			       if ($("#regionid").val() != "") {
						   openWin('#winEdit','交通辖区',550,350,'AreaEnter.jsp');
						} else {
								alert('请选择要编辑的数据。');
						}
	
		     
				}else
				{
			   		$.messager.alert("提示","请在编辑状态下进行操作。");
				}
		  
		}
		
		function DeleteRegion()
	    {       
	            //  if(mapState=="edit"){
	      		if ($("#regionid").val() != "") {
					   $.messager.confirm('信息', '您确定删除吗?', function(r) {
						 if (r) {
									DelData( $("#regionid").val());//del
								   
								}
						 });
					} else {
							alert('请选择要删除的数据。');
					}
				//}//else
		//	{
		 //  $.messager.alert("提示","请在编辑状态下进行操作。");
		//	}
									
	    }
	    function DelData(id)
	      {
	                var url = 'region!Del.action';
	                var params = {
	                            id:id            
	                       };
	                $.post(url, params,bindRegionList, 'json');
	       }
	</script>
	<script type="text/javascript">
	dojo.require("dijit.layout.BorderContainer");
	dojo.require("dijit.layout.ContentPane");
	dojo.require("esri.map");
	dojo.require("esri.layers.agstiled");
	dojo.require("esri.toolbars.draw");
    dojo.require("esri.geometry");
    
	var markGeomerty;
    var results = []; 
    var mapState="view";
	function init() {
		initPageStyle();
		MapStateClick();
		$.post("mapgeo!LoadJsonObjByID.action?id="+mapid,function(data)
        {
            InitMap(data);
			dojo.connect(map, "onLoad", showGraphic);
			dojo.connect(map, "onLoad", initToolbar);
			bindRegionList();
       	});
	}
   
	function initToolbar(map) {  
	     dojo.connect(map.graphics, "onClick", function(evt) {
	       dojo.stopEvent(evt);
	       if(evt.graphic.attributes.ck==0)
             { 
                results.push(evt.graphic.attributes.crossid.toString());
                evt.graphic.setSymbol(GetHighCrossShap(evt.graphic.attributes.shap));
               	evt.graphic.attributes.ck=1;
             }else
             {
                results.remove(evt.graphic.attributes.crossid.toString());
                evt.graphic.setSymbol(GetCommonCrossShap(evt.graphic.attributes.shap));
              	evt.graphic.attributes.ck=0;
             } 
        });
	 
		tb = new esri.toolbars.Draw(map);
	}
	function initToolbarSelect() { 
        dojo.connect(tb, "onDrawEnd", findPointsInExtent); 
        tb.activate(esri.toolbars.Draw.EXTENT); 
     }
     function cancelSelect()
     {	   
           SetDefaultCrossStyle(map.graphics.graphics);
           tb.deactivate();
           results = [];
     }
     function findPointsInExtent(extent) { 
       
        dojo.forEach(map.graphics.graphics,function(graphic){ 
          if (extent.contains(graphic.geometry)) { 
             graphic.setSymbol(GetHighCrossShap(graphic.attributes.shap)); 
             results.push(graphic.attributes.crossid.toString());
          } 
        
        }); 
     } 
     function showGraphic()
     {
      
       $.post("cross!LoadJsonList.action",function(data)
           {
               map.graphics.clear();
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
					var MyinfoTemplate = new esri.InfoTemplate();
					MyinfoTemplate.setTitle(data.rows[i].name);
					MyinfoTemplate.setContent(ShowWindonBase);

					var graphic = new esri.Graphic(myPoint);
					graphic.setSymbol(GetCommonCrossShap(data.rows[i].shap));
					if( mapState=="view"){
					  graphic.setInfoTemplate(MyinfoTemplate);
					}
					graphic.setAttributes( {"ptype":"cross","ck":"0","crossid":data.rows[i].crossid,"shap":data.rows[i].shap});
					map.graphics.add(graphic);
		
             }
       
           });
     }
    function showCrossByRID(id) {
       SetDefaultStyle(map.graphics.graphics,crossSymbol);
       $.post("cross!findByRegionID.action?rid="+id,function(data)
           {
             $('#tt').datagrid({
						width:300,
						heigth:450,
						fitColumns:true,
						rownumbers:true,
						singleSelect:true,
						columns:[[  
						            {field:'crossid',title:'ID',hidden:true}, 
        							{field:'name',title:'路口名称',width:150},  
        							{field:'shap',title:'路口形状',width:150,formatter:formatsharp}
    							]],
						onClickRow: function(rowIndex, rowData)
    				        {	    
    				             results = [];       
    				        	 dojo.forEach(map.graphics.graphics,function(graphic){ 
           							   if(graphic.attributes.crossid==rowData.crossid)
           							   {
           							     	graphic.setSymbol(GetHighCrossShap(graphic.attributes.shap));
           							      	map.centerAndZoom(graphic.geometry,3);
           							   }
           							   else{
           							       graphic.setSymbol(GetCommonCrossShap(graphic.attributes.shap));
           							    }
           							});
    				        }
						});
            
		  	 $('#tt').datagrid("loadData",data);
             for(var i = 0;i < data.rows.length;i++)
             {
               		 dojo.forEach(map.graphics.graphics,function(graphic){ 
                        if(graphic.attributes.crossid==data.rows[i].crossid)
                        {
                           graphic.setSymbol(GetHighCrossShap(graphic.attributes.shap));
                           //results.push(graphic);
                           markGeomerty=graphic.geometry;
                        }
                     }); 
             }
       
            map.centerAndZoom(markGeomerty,2);
         });
	}
	function  bindRegionList()
	{
	    $('#cc').combobox({  
    		url:'region!findRegionForCombox.action',  
    		valueField:'id',  
    		textField:'name' ,
    		onSelect: function(rec)
    		{
    		   results = []; 
    		   $("#regionid").val(rec.id);
    		   showCrossByRID(rec.id)
    		} 
		}); 
		
		//$.post('region!findRegionForCombox.action',function(data)
       	//	{
       	//	    $('#cc').datagrid("loadData",data);
       	//});
       		 
	}
	function view()
	{
	  tb.deactivate();
	}
	
	function MapStateClick()
	{
	   $("#mapeditmany").click(function() {
	   			initToolbarSelect();
	   			mapState="edit";
	   			showGraphic() 
	   			$("#mapeditmany").removeClass();
	            $("#mapeditmany").addClass("mapStateSelected");
	            $("#mapview").addClass("mapStateUnSelected");
	            $("#mapeditsigle").addClass("mapStateUnSelected");
	   });
	   $("#mapeditsigle").click(function() {
	   			view();
	   			mapState="edit";
	   			showGraphic()
	   			$("#mapeditsigle").removeClass();
	            $("#mapeditsigle").addClass("mapStateSelected");
	            $("#mapview").addClass("mapStateUnSelected");
	            $("#mapeditmany").addClass("mapStateUnSelected");
	   });
	   $("#mapview").click(function() {
	      
	       cancelSelect(); 
	       mapState="view";
	       showGraphic()
	       $("#mapview").removeClass();
	       $("#mapview").addClass("mapStateSelected");
	       $("#mapeditmany").addClass("mapStateUnSelected");
	       $("#mapeditsigle").addClass("mapStateUnSelected");
	      });
	}
	function initPageStyle() {
		$("#map").height($(document).height() - 50);
	}
	
	dojo.addOnLoad(init);
</script>
</html>
