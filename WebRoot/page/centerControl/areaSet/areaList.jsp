<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<%
	String path = request.getContextPath();
	session.setAttribute("moduleName", "module.control");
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
		<div class="contentareafull" id="WinDiv" title="区域设置">
			<div class="toptitleareafull">
				&nbsp;&nbsp;<span style="float:left;">控制-->交通辖区&nbsp;&nbsp;&nbsp;&nbsp;</span>
				
				<span class="mapStateUnSelected" id="mapeditmany">编辑多选</span>
				<span class="mapStateUnSelected" id="mapeditsigle">编辑单选</span>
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
							&nbsp;&nbsp;子区操作
						</div>
						<div class="operatebutton">
							<br />
							<a href="javascript:Add()" class="button"><span class="Add icon"></span>增&nbsp;&nbsp;加</a>
							<br />
							<br />
							<a href="javascript:Edit()" class="button"><span class="Edit icon"></span>修&nbsp;&nbsp;改</a>
							<br />
							<br />
							<a  href="javascript:DeleteRegion()" class="button"><span class="Del icon"></span>删&nbsp;&nbsp;除</a>
							<br />
							<br />
							<!-- <a href="javascript:RepainLine()" class="button"><span class="cross icon"></span>重&nbsp;&nbsp;画</a>
							<br />
							<br /> -->
							<a href="javascript:areaHarmSet()" class="button"><span class="AreaHarmSet icon"></span>区域协调时段设置</a>
							<br />
							<br />
							<a href="javascript:areaHarmCreate()" class="button"><span class="AreaHarmCreate icon"></span>协调区域方案</a>
							<br />
							<br />
							<a href="javascript:WriteToSignal()" class="button"><span class="CallSend icon"></span>下发区域协调方案</a>
							<br />
							<br />
						</div>
						<div class="operatetitleList">
							&nbsp;&nbsp;子区列表
						</div>
						<div class="operatelist" id="operatelist">
							<table id="tt" style="width:300px;">
							</table>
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
	dojo.require("dijit.layout.BorderContainer");
	dojo.require("dijit.layout.ContentPane");
	dojo.require("esri.map");
	dojo.require("esri.layers.agstiled");
	dojo.require("esri.toolbars.draw");
    dojo.require("esri.geometry");
    
    var crossArr = []; 
	var jsonObjects='';
	var mapState="view";
    var jsonarr;
	function init() {

		initPageStyle();
	    MapStateClick();
		$.post("mapgeo!LoadJsonObjByID.action?id="+mapid,function(data)
        {
            InitMap(data);
			dojo.connect(map, "onLoad", showGraphic);
			dojo.connect(map, "onLoad", initToolbar);
       	});
       	showRegionList();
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
	 
		tb = new esri.toolbars.Draw(map);
	}
	function initToolbarSelect() { 
        dojo.connect(tb, "onDrawEnd", findPointsInExtent); 
        tb.activate(esri.toolbars.Draw.EXTENT); 
     }
     function cancelSelect()
     {	   
           SetDefaultCrossStyle(map.graphics.graphics);
           crossArr = [];
           tb.deactivate();
     }
    
     function findPointsInExtent(extent) { 
       
        dojo.forEach(map.graphics.graphics,function(graphic){ 
          if (extent.contains(graphic.geometry)) { 
             graphic.setSymbol(GetHighCrossShap(graphic.attributes.shap)); 
             graphic.attributes.ck=1
             crossArr.push(graphic.attributes.crossid.toString());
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

					ShowWindonBase = showCrossInfo(data.rows[i]);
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
       SetDefaultCrossStyle(map.graphics.graphics);
       $.post("coorregionmanager!LoadJsonBusiness.action?AREAID="+id,function(data)
           {
             var locate;
             if(data.length==0)
             {
                alert("您选择的区域没有路口");
             }
             for(var i = 0;i < data.rows.length;i++)
             {       
               		 dojo.forEach(map.graphics.graphics,function(graphic){ 
                        if(graphic.attributes.crossid==data.rows[i].crossid)
                        {
                           graphic.setSymbol(GetHighCrossShap(graphic.attributes.shap)); 
                           locate = graphic.geometry
                        }
                     }); 
             }
             
             map.centerAt(locate);
       
           });
	}
    function showRegionList()
	{

	    $.post("coorregionmanager!LoadJsonList.action",function(data)
           {
          // alert("bbb");
                $('#tt').datagrid({
						width:300,
						heigth:220,
						fitColumns:true,
						singleSelect:true,
						columns:[[  
						            {field:'rid',title:'ID',hidden:true}, 
						            {field:'name',title:'名称',width:300}
    							]],
    				    onClickRow: function(rowIndex, rowData)
    				        {
    				           showCrossByRID(rowData.rid);
    				           crossArr=[];
    				           $("#regionid").val(rowData.rid);
    				        }
						});
            
			    $('#tt').datagrid("loadData",data);

		    });
	}
	function RepainLine()
	{
	  if ($("#regionid").val() != "") {
				   $.messager.confirm('信息', '您确定重新绘制吗?', function(r) {
					 if (r) {
								repain( $("#regionid").val());//repaint
							   
							}
					 });
				} else {
						alert('请选择要重绘的数据。');
				}
	}
	function repain(lineid)
	{
	     	var url = 'coorregionmanager!Repaint.action?AREAID='+lineid;
	     	 for(var i=0; i< crossArr.length;i++){
               jsonObjects+="{'crossid':"+crossArr[i]+"},";
               }
               jsonObjects=jsonObjects.substring(0,jsonObjects.length-1);
               jsonObjects+="]}";
               jsonarr="{'coordinationarea': ["+jsonObjects;
     		var params = {
			jsonObjects: jsonarr                     
     		};
     		$.post(url, params,showGraphic, 'json');
	}
	function DeleteRegion()
    {
      		if ($("#regionid").val() != "") {
				   $.messager.confirm('信息', '您确定删除吗?', function(r) {
					 if (r) {
								DelData( $("#regionid").val());//del
							    $("#regionid").val("");
							}
					 });
				} else {
						alert('请选择要删除的数据。');
				}
								
    }
	function DelData(id)
      {
                var url = 'coorregionmanager!Del.action?AREAID='+id;
                var params = {
                             rid:id             
                       };
                $.post(url, params,showRegionList, 'json');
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

<script type="text/javascript">
    var crossids="";
	function Add()
	{   
	    if(mapState=="edit"){
	    if (crossArr.length != 0) {
	     
			openWin('#winEdit','增加子区',500,400,'coorregionmanager!Addpage.action?otype="add"');	
		   } else {
				alert('请选择路口。');
		}}
		else
		{
		    $.messager.alert("提示","请在编辑状态下进行操作。");
		}
	    
	}
	function Edit()
	{   
	    if(mapState=="edit"){
	    if($("#regionid").val()!=""){
	    openWin('#winEdit','修改子区',500,400,'coorregionmanager!Editpage.action?cid='+$("#regionid").val());
	    }else
	    {
	       alert("请选择子区");
	    }}
		else
		{
		    $.messager.alert("提示","请在编辑状态下进行操作。");
		}
	}
	function areaHarmSet()
	{
	
	    if($("#regionid").val()!=""){
	    openWin('#winEdit','区域协调时段设置',1024,500,'../../Control/RegionConfig/RegionHarmonizeSet.jsp?cid='+$("#regionid").val());
	    }else
	    {
	       alert("请选择子区");
	    }
	}
	function areaHarmCreate()
	{
	    if($("#regionid").val()!=""){
	    openWin('#winEdit','协调区域方案',1024,500,'../../Control/RegionConfig/RegionHarmonizeScheme.jsp?cid='+$("#regionid").val());
	    }else
	    {
	       alert("请选择子区");
	    }
	}
	  //将区域方案下发到信号机

      function WriteToSignal(){
 		if($("#regionid").val()!=""){
	    	$.post("communication!WriteAreaAllSignal.action?areaid="+$("#regionid").val(),function(data){  
    		var result = (data.success=="ok"?"协调方案下发成功":"协调方案下发失败"+data.errormsg);
			alert(result);
			});	    
		}else
	    {
	       alert('请选择干线。');
	    }
    	
     }
	</script>
</html>
