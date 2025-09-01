<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<%
	String path = request.getContextPath();
	session.setAttribute("moduleName", "module.monitoring");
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
    <link rel="stylesheet" href="../../../jeasyui/thems/icon.css" type="text/css"></link>
    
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
    <div class="contentareafull" id="WinDiv" title="常规监控">
        <div class="toptitleareafull">
            	&nbsp;&nbsp;<span style="float:left;">监控--><span id="monitertitle" >常规监控&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</span></span>
			            <span style="float:left;margin-left:5px;">
			            		 <a class="easyui-linkbutton" data-options="iconCls:'icon-moniter-common',plain:true" style="width:90px;height:20px;-webkit-border-radius:5px;background: -webkit-gradient(linear, 0 0, 0 100%, from(#42a7da), to(#67d2fd)); " onclick='javascript:SetIframUrl("../../../page/monitoring/CommonMonitoring/CommonMonitoring.jsp",1)'>
								<label class="navtitlefont1">常规监控</label></a>
			             </span>
			             <span style="float:left;margin-left:5px;">
			                   <a class="easyui-linkbutton" data-options="iconCls:'icon-moniter-stream',plain:true"  style="width:100px;height:20px;-webkit-border-radius:5px;background: -webkit-gradient(linear, 0 0, 0 100%, from(#42a7da), to(#67d2fd)); " onclick='javascript:SetIframUrl("../../../page/monitoring/TrafficFlowMonitoring/TrafficFlowMonitoring.jsp",2)'>
			                   <label class="navtitlefont1">交通流监控</label></a>
			             </span>
                         <span style="float:left;margin-left:5px;">
                             <a class="easyui-linkbutton" data-options="iconCls:'icon-moniter-green',plain:true" style="width:120px;height:20px;-webkit-border-radius:5px;background: -webkit-gradient(linear, 0 0, 0 100%, from(#42a7da), to(#67d2fd)); " onclick='javascript:SetIframUrl("../../../page/monitoring/TrunkLineGreenWave/TrunkLineGreenWave.jsp",3)'>
                             <label class="navtitlefont1">干线绿波监控</label></a>
                        </span>
                        <span style="float:left;margin-left:5px;">
                           <a class="easyui-linkbutton" data-options="iconCls:'icon-moniter-error',plain:true" style="width:170px;height:20px;-webkit-border-radius:5px;background: -webkit-gradient(linear, 0 0, 0 100%, from(#42a7da), to(#67d2fd)); " onclick='javascript:SetIframUrl("../../../page/monitoring/AnnunciatorMonitoring/AnnunciatorMonitoring.jsp",4)'>
                           <label class="navtitlefont1">信号机状态、故障监控</label></a>
                        </span>
                        <span style="float:left;margin-left:5px;">
                             <a class="easyui-linkbutton" data-options="iconCls:'icon-moniter-task',plain:true" style="width:130px;height:20px;-webkit-border-radius:5px;background: -webkit-gradient(linear, 0 0, 0 100%, from(#42a7da), to(#67d2fd)); " onclick='javascript:SetIframUrl("../../../page/monitoring/AnnunciatorPhaseMonitoring/AnnunciatorPhaseMonitoring.jsp",5)'>
                             <label class="navtitlefont1">信号机相序监控</label></a>
                        </span>
                        <span style="float:left;margin-left:5px;">
                            <a class="easyui-linkbutton" data-options="iconCls:'icon-moniter-cross',plain:true" style="width:120px;height:20px;-webkit-border-radius:5px;background: -webkit-gradient(linear, 0 0, 0 100%, from(#42a7da), to(#67d2fd)); " onclick='javascript:SetIframUrl("../../../page/monitoring/TrunkCrossMonitoring/TrunkCrossMonitoring.jsp",6)'>
                           <label class="navtitlefont1">干线路口监控</label></a>
                       </span>
                         <span style="float:left;margin-left:5px;">
                             <a class="easyui-linkbutton" data-options="iconCls:'icon-control-area',plain:true" style="width:140px;height:20px;-webkit-border-radius:5px;background: -webkit-gradient(linear, 0 0, 0 100%, from(#42a7da), to(#67d2fd)); " onclick='javascript:SetIframUrl("../../../page/monitoring/RegionMonitoring/RegionMonitoring.jsp",7)'>
                            <label class="navtitlefont1">协调区域路口监控</label></a>
                        </span>
                         <span style="float:left;margin-left:5px;">
                             <a class="easyui-linkbutton" data-options="iconCls:'icon-moniter-task',plain:true" style="width:120px;height:20px;-webkit-border-radius:5px;background: -webkit-gradient(linear, 0 0, 0 100%, from(#42a7da), to(#67d2fd)); " onclick='javascript:SetIframUrl("../../../page/monitoring/SpecilMonitoring/SpecilMonitoring.jsp",8)'>
                             <label class="navtitlefont1">特勤任务监控</label></a>
                       </span>
             
            </div>
        </div>
        <table cellpadding="0" cellspacing="0" border="0" class="listtable">
            <tr>
                <td>
                    <div id="frameMoniter">
                     <iframe id="iframeMoniter" src="" width="100%" frameborder="0" ></iframe>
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
<script type="text/javascript">

    $(function(){
        initPageStyle();
        SetIframUrl("../../../page/monitoring/CommonMonitoring/CommonMonitoring.jsp",1);
    });
    
    function initPageStyle() {
        var iframHeight= $(document).height()-30;
       
        document.getElementById("iframeMoniter").style.height = iframHeight+"px";
        document.getElementById("iframeMoniter").style.width = $(document).width()-5+"px";
    }    
    function SetIframUrl(page,type)
    {
       document.getElementById("iframeMoniter").src = page;
       
       var mtitle="";
       if(type==1){mtitle="常规监控"}
       if(type==2){mtitle="交通流监控"}
       if(type==3){mtitle="干线绿波监控"}
       if(type==4){mtitle="信号机状态、故障监控"}
       if(type==5){mtitle="信号机相序监控"}
       if(type==6){mtitle="干线路口监控"}
       if(type==7){mtitle="协调区域路口监控"}
       if(type==8){mtitle="特勤任务监控"}
       $("#monitertitle").empty();
       $("#monitertitle").append(mtitle);
    }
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
