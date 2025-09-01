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
		<title>路口登记</title>
		<link rel="stylesheet" href="../../../jeasyui/thems/gray/easyui.css"
			type="text/css" />
		<link rel="stylesheet" href="../../../jeasyui/thems/icon.css"
			type="text/css" />
		<link rel="stylesheet" href="../../../CSS/jeasyui.css" type="text/css" />
		<link rel="stylesheet" type="text/css"
			href="../../../js/arcgis/claro.css" />
		<link rel="stylesheet" type="text/css"
			href="../../../CSS/PublicUI.css" />
		<link rel="stylesheet" type="text/css"
			href="../../../CSS/stylesheets/css3buttons.css" />
		<link rel="stylesheet" href="../../../CSS/Common.css" type="text/css" />
		<link rel="stylesheet"
			href="../../../CSS/ui-lightness/jquery-ui-1.8.2.custom.css"
			type="text/css" />
		
		

	</head>

	<body class="claro">
	<div style="background:white">
		<div class="contentareafull" id="WinDiv" title="路口登记">
			<div class="toptitleareafull">
				&nbsp;&nbsp;<span style="float:left;">系统-->路口登记 &nbsp;&nbsp;&nbsp;&nbsp;</span>
					<span class="mapStateUnSelected" id="mapedit">编辑状态</span>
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
							&nbsp;&nbsp;路口操作
						</div>
						<div class="operatebutton">
							<br />
							<a href="javascript:add()" class="button"><span
								class="Register icon"></span>登&nbsp;&nbsp;记</a>
							<br />
							<br />
							<a href="javascript:edit()" class="button"><span
								class="Edit icon"></span>修&nbsp;&nbsp;改</a>
							<br />
							<br />
							<a href="javascript:DeleteCross()" class="button"><span class="Del icon"></span>删&nbsp;&nbsp;除</a>
							<br />
							<br />
							<!--  <a href="javascript:addMap()" class="button"><span
								class="cog icon"></span>专属图映射</a>
							<br />
							<br />-->
							<a href="javascript:canalise()" class="button"><span
								class="Canalise icon"></span>路口渠化</a>
							<br />
							<br />
							<a href="javascript:relateSect()" class="button"><span
								class="RelateSect icon"></span>关联路段</a>
							<br />
							<br />
						</div>
						<div class="operatetitleList">
							&nbsp;&nbsp;路口列表
						</div>
						<div class="operatelist" id="operatelist">
							<table id="tt" width="300px",height="330px">
							</table>
						</div>
					</td>
				</tr>
			</table>
		</div>
		<div id="winEdit">
		</div>
		<div id="hideData">
			<input name="longtitude" type="hidden" id="longtitude" />
			<input name="latitude" type="hidden" id="latitude" />
			<input name="crossid" type="hidden" id="crossid" value="flag" />
			<input name="shap" type="hidden" id="shap"  />
		</div>
		</div>
	</body>
	<script src="../../../js/common.js" type="text/javascript"></script>
		<script type="text/javascript"
			src="../../../jeasyui/jquery-1.7.2.min.js"></script>
		<script type="text/javascript"
			src="../../../jeasyui/jquery.easyui.min.js"></script>
		<script type="text/javascript"
			src="../../../jeasyui/datagrid-scrollview.js"></script>
		<script src="../../../js/common.js" type="text/javascript"
			charset="utf-8"></script>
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
    
    var crossArr=[];
    var mapState="view";
    var crossname;
	function init() {
		initPageStyle();
		MapStateClick();
	  	$.post("mapgeo!LoadJsonObjByID.action?id="+mapid,function(data)
        {   
            InitMap(data);
		    dojo.connect(map, "onLoad", initToolbar);
	    	dojo.connect(map,"onLoad",showGraphic);
		});

	}
   
	function initToolbar(map) {
	    dojo.connect(map.graphics, "onClick", function(evt) {
           SetDefaultCrossStyle(map.graphics.graphics);
           dojo.stopEvent(evt);
           evt.graphic.setSymbol(GetHighCrossShap(evt.graphic.attributes.shap));

           $("#crossid").val(evt.graphic.attributes.crossid);
           $("#longtitude").val(evt.graphic.geometry.x);
           $("#latitude").val(evt.graphic.geometry.y);

        });
	    
		tb = new esri.toolbars.Draw(map);
		dojo.connect(tb, "onDrawEnd", addGraphic);
	}
	
	function initToolbarPoint() { 
        tb.activate(esri.toolbars.Draw.POINT); 
      } 
    function DeleteCross()
    {         
            if(mapState=="edit"){
      		if ($("#crossid").val() != "") {
				   $.messager.confirm('信息', '您确定删除吗?', function(r) {
					 if (r) {
								DelData( $("#crossid").val());//del
							}
					 });
				} else {
					$.messager.alert("提示",'请选择要删除的数据。');
				}
			}else
		{
		   $.messager.alert("提示","请在编辑状态下进行操作。");
		}					
    }
	function DelData(id)
      {
                var url = 'cross!Del.action';
                var params = {
                            crossid:id             
                       };
                $.post(url, params,showGraphic, 'json');
       }
    
    function showGraphic() {
      
       $.post("cross!LoadJsonList.action",function(data)
           {
             map.graphics.clear();
             crossArr=[];
             $('#tt').datagrid({
						fitColumns:true,
						rownumbers:true,
						singleSelect:true,
						columns:[[  
						            {field:'crossid',title:'ID',width:100,hidden:true}, 
        							{field:'name',title:'路口名称',width:100},  
        							{field:'shap',title:'路口形状',width:100,formatter:formatsharp}
    							]],
						onClickRow: function(rowIndex, rowData)
    				        {
    				          $("#crossid").val(rowData.crossid);
    				          $("#shap").val(rowData.shap);
    				          crossname = rowData.name;
    				            dojo.forEach(crossArr,function(graphic){ 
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
					crossArr.push(graphic);
		
             }
       
           });
	}
	function addGraphic(geometry) {
	   
	    SetDefaultCrossStyle(crossArr);
        var graphic = new esri.Graphic(geometry, highlightCrossSymbol);
		map.graphics.add(graphic);
		crossArr.push(graphic);
		
		//$("#crossid").val("");
	    $("#longtitude").val(graphic.geometry.x);
        $("#latitude").val(graphic.geometry.y);
        
     /*   if($("#crossid").val() =="flag")
        {
          	 $("#crossid").val("");
         	 add();
        }*/
        if($("#crossid").val() =="")
        {
             add();
        }
        
	}
	function view()
	{
	  tb.deactivate();
	}
	function MapStateClick()
	{
	   $("#mapedit").click(function() {
	   			initToolbarPoint(); 
	   			mapState="edit";
	   			$("#crossid").val("");
	   			showGraphic();
	   			$("#mapedit").removeClass();
	            $("#mapedit").addClass("mapStateSelected");
	            $("#mapview").addClass("mapStateUnSelected");
	   });
	   $("#mapview").click(function() {
	       view();
	       mapState="view";
	       showGraphic();
	       $("#mapview").removeClass();
	       $("#mapview").addClass("mapStateSelected");
	       $("#mapedit").addClass("mapStateUnSelected");
	      });
	}
	function initPageStyle() {
		$("#map").height($(document).height()-33);
		var tbsigleHeight=$(document).height()-355;
        document.getElementById("tt").style.height=tbsigleHeight+"px";
	}
	
	dojo.addOnLoad(init);
</script>
<script type="text/javascript">
	
	function add() {
	    if(mapState=="edit"){
		if ($("#crossid").val() == ""&&$("#crossid").val() !="flag") {
			openWin('#winEdit', '路口登记', 600, 400,
					"IntersectionEdit.jsp?otype='add'&&longlat="
							+ $("#longtitude").val() + "&&lattitude="
							+ $("#latitude").val() + "");
		} else {
			$.messager.alert("提示","您选择的路口已登记或者未选择路口，请选择未登记的路口");
		}}else
		{
		   $.messager.alert("提示","请在编辑状态下进行操作。");
		}
	}
	function edit() {
	    if(mapState=="edit"){
		if ($("#crossid").val() != ""&&$("#crossid").val() !="flag") {
			openWin('#winEdit', '路口登记', 600, 400,
					"IntersectionEdit.jsp?otype='edit'&&crossid="
							+ $("#crossid").val() + "");
		   //  $("#crossid").val("");
		} else {
			$.messager.alert("提示",'您未选择路口或者您选择的路口未登记，请选择要修改的路口');
		}
		}else
		{
		   $.messager.alert("提示","请在编辑状态下进行操作。");
		}
	}
	function addMap() {
		openWin('#winEdit', '专属图映射', 800, 400, 'diagramMap.jsp');
	}
	function relateSect() {
	    if ($("#crossid").val() != ""&&$("#crossid").val() !="flag") {
			openWin('#winEdit', '关联路段', 600, 400, 'relateSections.jsp');
		}else {
			$.messager.alert("提示",'请选择路口进行路段关联');
		}
	}
	function canalise() {
	    if ($("#crossid").val() != ""&&$("#crossid").val() !="flag") {
		openWin('#winEdit', '路口渠化', 650, 450, 'canalise.jsp');
		}else {
			$.messager.alert("提示",'请选择路口进行路口渠化');
		}
	}
	function repain()
	{
	    if ($("#crossid").val() != ""&&$("#crossid").val() !="flag") {
	    var url = 'cross!Repain.action';
        var params = {
            crossid:$("#crossid").val(),
            longtitude:$("#longtitude").val(),
            latitude:$("#latitude").val()
            }
         $("#crossid").val("");
            $.post(url, params,showGraphic, 'json');
	    }else
	    {
	       $.messager.alert("提示",'您未选择路口或者您选择的路口未登记，请选择要重绘的路口');
	    }
	}
</script>
</html>
