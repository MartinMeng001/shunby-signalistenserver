<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<%
	String path = request.getContextPath();
	String basePath = request.getScheme() + "://"
			+ request.getServerName() + ":" + request.getServerPort()
			+ path + "/";
%>

<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
	<head>

		<title>信号机登记</title>
 		<link rel="stylesheet" href="../../../jeasyui/thems/gray/easyui.css"
			type="text/css"></link>
		<link rel="stylesheet" href="../../../jeasyui/thems/icon.css"
			type="text/css"></link>
		<link rel="stylesheet" href="../../../CSS/jeasyui.css" type="text/css"></link>
		<link rel="stylesheet" type="text/css" href="../../../js/arcgis/claro.css" />
		<link rel="stylesheet" type="text/css"
			href="../../../CSS/PublicUI.css">
		<link rel="stylesheet" type="text/css"
			href="../../../CSS/stylesheets/css3buttons.css">
		<link rel="stylesheet" href="../../../CSS/Common.css" type="text/css"></link>
		<link rel="stylesheet"
			href="../../../CSS/ui-lightness/jquery-ui-1.8.2.custom.css"
			type="text/css"></link>
	</head>

	<body class="claro">	
	<div style="background:white">
		<div class="contentareafull" id="WinDiv" title="信号机登记">
			<div class="toptitleareafull">
				&nbsp;&nbsp;系统-->信号机登记
			</div>
			<table cellpadding="0" cellspacing="0" border="0" class="listtable">
				<tr>
					<td class="mapArea">
						<div id="map">
					   </div>
					</td>
					<td class="operatelistarea" valign="top">
						<div class="operatetitleList">
							&nbsp;&nbsp;信号机操作
						</div>
						<div class="operatebutton">
							<br />   
							<a class="button" href="javascript:edit()" ><span class="Register icon"></span>登&nbsp;&nbsp;记</a>
							<br />
							<br />
							<a href="javascript:configuration()" class="button"><span class="Configuration icon"></span>配&nbsp;&nbsp;置</a>
							<br />
							<br />
						</div>
						<div class="operatetitleList">
							&nbsp;&nbsp;信号机列表
						</div>
						<div class="operatelist">
							  <table id="tt" style="width:300px;height:250px">
						  </table>
						</div>
					</td>
				</tr>
			</table>
		</div>
		 <div id="winEdit" >	
		</div>
		<div id="hideData">
			<input name="sigid" type="hidden" id="sigid" value="" />
		</div>
		</div>
	</body>
	<SCRIPT src="../../../js/common.js"  type="text/javascript"></SCRIPT>
	<script type="text/javascript"
		src="../../../jeasyui/jquery-1.7.2.min.js"></script>
	<script type="text/javascript"
		src="../../../jeasyui/jquery.easyui.min.js"></script>
	<SCRIPT src="../../../js/common.js" type="text/javascript"></SCRIPT>
	<script src="../../../js/checkRegex.js" type="text/javascript"></script>
	<script src="../../../js/fineTuning.js" type="text/javascript"></script>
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
    
	function init() {
		initPageStyle();
		$.post("mapgeo!LoadJsonObjByID.action?id="+mapid,function(data)
        {
            InitMap(data);
    
            dojo.connect(map, "onLoad", initToolbar);
            dojo.connect(map, "onLoad", showGraphic);
       	});
        
	}
   function initToolbar(map) {
	    dojo.connect(map.graphics, "onClick", function(evt) {
           SetDefaultStyle(map.graphics.graphics,defaultSymbol);
           dojo.stopEvent(evt);
           evt.graphic.setSymbol(highlightAnnunciatorSymbol);
           $("#sigid").val(evt.graphic.attributes.sigid);
          
        });
	}
    function DeleteSignal()
    {
      		if ($("#sigid").val() != "") {
				   $.messager.confirm('信息', '您确定删除吗?', function(r) {
					 if (r) {
					           
								DelData( $("#sigid").val());//del
							   
							}
					 });
				} else {
						alert('请选择要删除的数据。');
				}
								
    }
	function DelData(id)      {
                var url = 'Signal!Del.action';
                var params = {
                            sigid:id             
                       };
                $.post(url, params,showGraphic, 'json');
       }
       
    function showGraphic() {
      
       ShowSingleList();
       ShowSingleOnMap();
	}
	function ShowSingleList()
	{
	    $.post("cross!LoadJsonWithSignal.action",function(data)
           {
            //信号机复制
             $('#tt').datagrid({
						width:300,
						heigth:150,
						fitColumns:true,
						rownumbers:true,
						singleSelect:true,
						columns:[[  
						            {field:'crossid',title:'ID',width:100,hidden:true},
						            {field:'sigid',title:'sigid',width:100,hidden:true}, 
        							{field:'name',title:'路口名称',width:100},  
        							{field:'scode',title:'信号机编码',width:100}
    							]],
						onClickRow: function(rowIndex, rowData)
    				        {
    				           $("#sigid").val(rowData.sigid);
    				           dojo.forEach(map.graphics.graphics,function(graphic){ 
           							   if(graphic.attributes.sigid==rowData.sigid)
           							   {
           							      graphic.setSymbol(highlightAnnunciatorSymbol);
           							      map.centerAndZoom(graphic.geometry,3);
           							   }
           							   else{
           							      graphic.setSymbol(defaultSymbol);
           							    }
           							});
    				           
    				        }
						});
            
			  $('#tt').datagrid("loadData",data);
           });
	}
	function ShowSingleOnMap()
	{
	     $.post("cross!LoadJsonWithSignal.action",function(data)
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

					ShowWindonBase = showSingleInfo(data.rows[i]);
                         
					var  graphic = CreateMapPic(data.rows[i].name,ShowWindonBase,myPoint,defaultSymbol);
				    graphic.setAttributes({"sigid":data.rows[i].sigid});
					map.graphics.add(graphic);
		
             }
       
           });
	}
	function initPageStyle() {
		$("#map").height($(document).height() - 50);
	}
	
	dojo.addOnLoad(init);
</script>
	<script type="text/javascript">
	function configuration()
	{
	   alert("配置完成");
	   //todo:do something configuration work
	}
	function enter()
	{   
	    
	    if($("#sigid").val()!="" &&  $("#sigid").val()!=null)
	    {    
	            var sigid=$("#sigid").val();
	            
	            $.getJSON("Signal!Add.action?sigid="+sigid,
				function(data) {
				alert(data.msg);
				
		});
	    }
	    else
	    {
	       alert("请选择信号机！");
	    }
	    
	}
	
	function edit()
	{          
	    if($("#sigid").val()!="" &&  $("#sigid").val()!=null)
	    {                             
	    openWin('#winEdit','信号机登记',450,320,'SignalEnter.jsp');
	    }
	    else
	    {
	       alert("请选择信号机！");
	    }
	}
	</script>
</html>
