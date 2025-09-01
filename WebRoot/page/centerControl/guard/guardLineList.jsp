<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<%
	String path = request.getContextPath();
	session.setAttribute("moduleName", "module.control");
%>

<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
  <head>
    <title>特勤线路</title>
    <meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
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

	<body class="claro">
	<div style="background:white">
		<div class="contentareafull" id="WinDiv" title="特勤线路">
			<div class="toptitleareafull">
				&nbsp;&nbsp;<span style="float:left;">控制-->特勤线路&nbsp;&nbsp;&nbsp;&nbsp;</span>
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
							&nbsp;&nbsp;特勤线路操作
						</div>
						<div class="operatebutton">
							<br />
							<a href="javascript:Add()" class="button"><span class="Add icon"></span>增&nbsp;&nbsp;加</a>
							<br />
							<br />
							<a  href="javascript:Edit()" class="button"><span class="Edit icon"></span>修&nbsp;&nbsp;改</a>
							<br />
							<br />
							<a  href="javascript:Deleteline()"  class="button"><span class="Del icon"></span>删&nbsp;&nbsp;除</a>
							<br />
							<br />
							<a  href="javascript:Hand()"  class="button"><span class="Hand icon"></span>手工配置</a>
							<br />
							<br />
							<a  href="javascript:SepcialScheme()" class="button"><span class="SepcialScheme icon"></span>特勤方案</a>
						    <br />
						    <br />
						    <a href="javascript:WriteToSignal()" class="button"><span class="CallSend icon"></span>下发特勤方案</a>
							<br />
							<br />
						  <!-- <a href="javascript:RepainLine()" class="button"><span class="tag icon"></span>重&nbsp;&nbsp;画</a>
						    <br /><br /> -->   
						</div>
						<div class="operatetitleList">
							&nbsp;&nbsp;特勤线路列表
						</div>
						<div class="operatelist" id="operatelist">
							<table id="tt" width="300px",height="330px">
							</table>
						</div>
					</td>
				</tr>
			</table>
		</div>
		<div id="winEdit"></div>
		<div id="hideData">
			<input name="lineid" type="hidden" id="lineid" />
		</div>
		</div>
	</body>
	<script src="../../../js/checkRegex.js" type="text/javascript"></script> 
	<script type="text/javascript" src="../../../jeasyui/jquery-1.7.2.min.js"></script>
	<script type="text/javascript" src="../../../js/slide.js"></script>
	<script type="text/javascript" src="../../../jeasyui/jquery.easyui.min.js"></script>
	<script type="text/javascript" src="../../../jeasyui/locale/easyui-lang-zh_CN.js"></script>
	<script type="text/javascript" src="../../../js/arcgis/arcgis.js"></script>
    <script src="../../../js/common.js" type="text/javascript" charset="utf-8"></script>
     <script type="text/javascript" src="../../../js/MapElement.js"></script>
    <script type="text/javascript">
		var djConfig = {
			parseOnLoad : true
		};
   </script>
   <script type="text/javascript">
	dojo.require("dijit.layout.BorderContainer");
	dojo.require("dijit.layout.ContentPane");
	dojo.require("esri.map");
	dojo.require("esri.layers.agstiled");
	dojo.require("esri.toolbars.draw");
    dojo.require("esri.geometry");
    
	
	var crossArr=[];
	var mapState="view";
	var markCenter;
	function init() {
		initPageStyle();
		MapStateClick();
		$.post("mapgeo!LoadJsonObjByID.action?id="+mapid,function(data)
        {
            InitMap(data);
           // dojo.connect(map, "onLoad", showRouteList);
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
	function Deleteline()
    {
      		if ($("#lineid").val() != "") {
				   $.messager.confirm('信息', '您确定删除吗?', function(r) {
					 if (r) {
								DelData( $("#lineid").val());//del
							   
							}
					 });
				} else {
						alert('请选择要删除的数据。');
				}
								
    }
	function DelData(id)
      {
                var url = 'speciallinemanage!Del.action?LINEID='+$("#lineid").val();
                var params = {
                            sid:id             
                       };
                $.post(url, params,showRouteList, 'json');
       }
	function showGraphic()
	{
		  	map.graphics.clear();
		    showCross();
		    showRoute();
		    showRouteList();
		    crossArr=[];
	}
	function showRouteList()
	{
	    $.post("speciallinemanage!LoadJsonList.action",function(data)
           {
                $('#tt').datagrid({
						width:300,
						fitColumns:true,
						singleSelect:true,
						columns:[[  
						            {field:'sid',title:'ID',hidden:true}, 
						            {field:'name',title:'名称',width:150},
        							{field:'direction',title:'方向',width:150,formatter:formatdirectionInPage}
    							]],
    				    onClickRow: function(rowIndex, rowData)
    				        {
    				           $("#lineid").val(rowData.sid);
    				            $.post("speciallinemanage!LoadJsonBusiness.action?LINEID="+rowData.sid,function(data)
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
    				        }
						});
            
			    $('#tt').datagrid("loadData",data);

		    });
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
	function RepainLine()
	{
	  if ($("#lineid").val() != "") {
				   $.messager.confirm('信息', '您确定重新绘制吗?', function(r) {
					 if (r) {
								repain( $("#lineid").val());//repaint
							   
							}
					 });
				} else {
						alert('请选择要重绘的数据。');
				}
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
            jsonarr="{'coordinationcorss': ["+jsonObjects;
            
       return jsonarr;
	}
	function repain(lineid)
	{
	     	var url = 'speciallinemanage!Repaint.action?LINEID='+lineid;
     		var params = {
			jsonObjects: GetCrossidOfJoson() 
     		};
     		$.post(url, params,showRouteList, 'json');
	}
	function SetDateControl(id)
   	{
       $('#'+id).datetimebox({  
    		required:true 
    		/*formatter:function(date)
    		{
    		   var y = date.getFullYear();
			   var m = date.getMonth()+1;
			   var d = date.getDate();
			   return y+'-'+m+'-'+d;
    		}*/
		}); 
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
		var tbsigleHeight=$(document).height()-355;
        document.getElementById("tt").style.height=tbsigleHeight+"px";
	}
	dojo.addOnLoad(init);
</script>
	<script type="text/javascript">
	function Add()
	{   
	    if(mapState=="edit"){
	    if (crossArr.length != 0) {
              var params = {
		    						jsonObjects:GetCrossidOfJoson()        
     							};
            $.post("speciallinemanage!PrepareCrossRoute.action",params,function(data)
			       		{
			       		  if (data.message!=""){
			       		    alert(data.message);
			       		  }else{
			       		 	openWin('#winEdit','警卫线路及警卫任务',800,450,'speciallinemanage!Addpage.action?otype="add"');	
			       		  }
			       		});
			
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
	  	if($("#lineid").val()!=""){
	    openWin('#winEdit','修改警卫线路',800,450,'speciallinemanage!Editpage.action?cid='+$("#lineid").val());	
	    }else
	    {
	         alert('请选择特勤路线。');
	    }}
		else
		{
		    $.messager.alert("提示","请在编辑状态下进行操作。");
		}
	}
	function Hand()
	{  
	   //if($("#lineid").val()!=""){
	  	 openWin('#winEdit','手动设置特勤路线',800,450,'speciallinemanage!HandEdit.action');
	   // }else
	   // {
	    //    alert('请选择特勤路线。');
	   // }	
	}
	function SepcialScheme()
	{
	    if($("#lineid").val()!=""){
	      openWin('#winEdit','特勤线路方案生成',1024,500,'../../Control/SecretService/SecretServiceMission1.jsp?cid='+$("#lineid").val());
	    }else
	    {
	         alert('请选择特勤路线。');
	    }
	}
	
	  //将特勤调度方案下发到信号机

    function WriteToSignal(){
 		if($("#lineid").val()!=""){
	    	$.post("communication!WriteSpecialline.action?lineid="+$("#lineid").val(),function(data){  
    		var result = (data.success=="ok"?"特勤方案下发成功":"特勤方案下发失败");
			alert(result);
			});	    
		}else
	    {
	       alert('请选择干线。');
	    }
    	
     }
	</script>
</html>
