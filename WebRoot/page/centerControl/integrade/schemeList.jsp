<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<%
	String path = request.getContextPath();
	session.setAttribute("moduleName", "module.control");
    String basePath = request.getScheme()+"://"+request.getServerName()+":"+request.getServerPort()+path+"/";
%>

<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
	<head>
		<title>集成控制</title>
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
		<script src="../../../js/common.js" type="text/javascript"></script>
		<script type="text/javascript"
			src="../../../jeasyui/jquery-1.7.2.min.js"></script>
		<script type="text/javascript"
			src="../../../jeasyui/jquery.easyui.min.js"></script>
		<script type="text/javascript"
			src="../../../jeasyui/datagrid-scrollview.js"></script>
		
		<script type="text/javascript"
			src="../../../js/jquery.multiselect2side.js"></script>
		<script src="../../../js/checkRegex.js" type="text/javascript"></script>
		<script type="text/javascript" src="../../../js/MapElement.js"></script>
		
		<script type="text/javascript">
		function SelectTab(obj,objli){
			if($("#tabdiv").val()!=""){
				$("#"+$("#tabdiv").val()).hide();
			}
			
			$("#"+obj).show();
			
			$(".tabs-selected").removeClass("tabs-selected");
			
			$(objli).addClass("tabs-selected");
			
			$("#tabdiv").val(obj);
		}
		</script>
		
		<style type="text/css">
			.tabul{
				
			}
			
			.tabul li{
				float:left;
				list-style-type:none;
				padding:5px;
				cursor:default;
			}
		</style>
	</head>
	<body class="claro">
	<input type="hidden" id="tabdiv" value="BasicConfiguration"/>
		<div style="background: white">
			<div class="contentareafull" id="WinDiv" title="修改信号机">
				<div class="toptitleareafull">
					<div>
						&nbsp;&nbsp;控制-->信号机<!-- 控制 -->
						<!-- <a href="javascript:quickClick(1)">方案</a>
						<a href="javascript:quickClick(2)"> 干线</a>
						<a href="javascript:quickClick(3)">区域</a>
						<a href="javascript:quickClick(4)"> 特勤</a>
						<a href="javascript:quickClick(5)">活动</a>
						<a href="javascript:quickClick(6)"> 中心</a>  -->
					</div>
				</div>
				<table cellpadding="0" cellspacing="0" border="0" class="listtable">
					<tr>
						<td class="mapArea">
							<div id="map">
							</div>
						</td>
						<td class="operatelistarea" valign="top">
							<div id="labdiv" style="width: 300px; height:370px;">	
							<div class="tabs-header" style="width: 298px;">
							<div class="tabs-scroller-left" style="display: none;">
					        </div>
					        <div class="tabs-scroller-right" style="display: none;">
					        </div>
					        <div class="tabs-wrap" style="margin-left: 0px; margin-right: 0px; left: 0px; width: 298px;">
								<ul class="tabs">
									<li class="tabs-selected"  onclick="SelectTab('BasicConfiguration',this)">
										<a href="javascript:void(0)" class="tabs-inner">基本配置</a>
									</li>
									<li onclick="SelectTab('DefaultConfiguration',this)">
										<a href="javascript:void(0)" class="tabs-inner">预设配置</a>
									</li>
									<li onclick="SelectTab('Control',this)">
										<a href="javascript:void(0)" class="tabs-inner">控制</a>
									</li>
								</ul>	
							</div>	
							</div>	
							<div class="tabs-panels" style="height: 339px; width: 298px;">	
							 
								<div id="BasicConfiguration" class="panel" style="display: block; width: 298px;">
            					<div  style="padding: 20px; width: 258px; height: 299px;" title="" class="panel-body panel-body-noheader panel-body-noborder">
								
									<div class="operatebutton">	
										<a href="javascript:setCarChannel()" class="button"><span
											class="CarChannelSet icon"></span>查看车道设置</a>
										<br />
										<br />									
										<a href="javascript:setChannel()" class="button"><span
											class="ChannelSet icon"></span>查看通道设置</a>
										<br />
										<br />
										<a href="javascript:setRules()" class="button"><span
											class="RulesSet icon"></span>冲突规则表</a>
										<br />
										<br />
										<a href="javascript:setDetector()" class="button"><span
											class="DetectorSet icon"></span>检测器设置</a>
										<br />
										<br />
										<a href="javascript:setVideo()" class="button"><span
											class="VideoSet icon"></span>视频检测器设置</a>
										<br />
										<br />
										<!--  <a href="javascript:setExOutput()" class="button"><span
											class="ExOutputSet icon"></span>交通标识输出</a>
										<br />
										<br />
										-->
										<a href="javascript:setT()" class="button"><span
											class="Tset icon"></span>温控设置</a>
										<br />
									</div>
									
								</div></div>
								<div id="DefaultConfiguration"  class="panel" style="display: none; width: 298px;">
            					<div style="padding: 20px; width: 258px; height: 299px;" title="" class="panel-body panel-body-noheader panel-body-noborder">
								
									<div class="operatebutton">										
										<a class="button" href="javascript:vmsSet()"><span
											class="VmsSet icon"></span>诱导信息预设</a>
										<br />
										<br />
										<a class="button" href="javascript:PhaseSet()"><span
											class="PhaseSet icon"></span>预设相位&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</a>
										<br />
										<br />
										<a class="button" href="javascript:PrecedenceSet()"><span
											class="PrecedenceSet icon"></span>控制优先顺序</a>
										<br />
										<br />
									</div>
								
								</div></div>
								<div id="Control"  class="panel" style="display: none; width: 298px;">
            					<div style="padding: 20px; width: 258px; height: 299px;" title="" class="panel-body panel-body-noheader panel-body-noborder">
								
									<div class="operatebutton">
										<a class="button" href="javascript:callPhasetable()"><span
											class="CallPhasetable icon"></span>相位相序表 </a>
										<br />
										<br />
										<a class="button" href="javascript:callScheme()"><span
											class="CallScheme icon"></span>配时方案</a>
										<br />
										<br />
										<a class="button" href="javascript:callDayplan()"><span
											class="CallDayplan icon"></span>日计划</a>
										<br />
										<br />
										<a class="button" href="javascript:callWeekplan()"><span
											class="CallWeekplan icon"></span>周日调度</a>
										<br />
										<br />
										<a class="button" href="javascript:callHolidayplan()"><span
											class="CallHolidayplan icon"></span>节假日调度</a>
										<br />
										<br />
										<a class="button" href="javascript:callSpecialplan()"><span
											class="CallSpecialplan icon"></span>特殊时段调度</a>
										<br />
										<br />
										<!--<a class="button" href="javascript:callSend()"><span
											class="CallSend icon"></span>下发</a>
										<br />
										<br />
									--></div>
								
								</div>		
								</div></div>		
							</div>		
							<div class="operatetitleList">
								&nbsp;&nbsp;信号机列表
							</div>
							<div class="operatelist">
								<table id="tbsigle" style="width: 300px; height: 100px">
								</table>
							</div>
						</td>
					</tr>
				</table>
			</div>
			<div id="winEdit">
			</div>
			<input id="sigid" type="hidden" />
			<input id="crossid" type="hidden" />
		</div>
	</body>
	<script type="text/javascript" src="../../../js/arcgis/arcgis.js"></script>
	<script type="text/javascript">
    dojo.require("dijit.layout.BorderContainer");
    dojo.require("dijit.layout.ContentPane");
    dojo.require("esri.map");
    dojo.require("esri.layers.agstiled");
    dojo.require("esri.toolbars.draw");
    dojo.require("esri.geometry");

    var crossname;
    var siglename;
    function init() {
        initPageStyle();
        $.post("mapgeo!LoadJsonObjByID.action?id=" + mapid, function (data) {
            InitMap(data);

            dojo.connect(map, "onLoad", initToolbar);
            dojo.connect(map, "onLoad", showGraphic);
        });
        var tbsigleHeight=$(document).height()-430;
        document.getElementById("tbsigle").style.height=tbsigleHeight+"px";
    }
	
    function initToolbar(map) {
		dojo.connect(map.graphics, "onClick", function(evt) {
			SetDefaultStyle(map.graphics.graphics,defaultSymbol);
           	dojo.stopEvent(evt);
           	evt.graphic.setSymbol(highlightAnnunciatorSymbol);
           	$("#sigid").val(evt.graphic.attributes.sigid);           
          	for(var i=0; i<dataGrid.rows.length;i++){
           		if(dataGrid.rows[i].sigid==evt.graphic.attributes.sigid){
           			$('#tbsigle').datagrid("selectRow",i);
           		}
           	}
        });
    }
 var dataGrid;
    function showGraphic() {
        $.post("cross!LoadJsonWithSignal.action", function (data) {
        	dataGrid=data;
            map.graphics.clear();
            $('#tbsigle').datagrid({
                fitColumns: true,
                rownumbers: true,
                singleSelect: true,
                columns: [[
						            { field: 'crossid', title: 'ID', width: 100, hidden: true },
						            { field: 'sigid', title: 'sigid', width: 100, hidden: true },
        							{ field: 'name', title: '路口名称', width: 90 },
        							{ field: 'ip', title: '信号机IP', width: 90 },
        							{ field: 'scode', title: '信号机编码', width: 90 }
    							]],
                onClickRow: function (rowIndex, rowData) {
                    $("#sigid").val(rowData.sigid);
                    $("#crossid").val(rowData.crossid);
                    siglename = rowData.scode;
                    crossname = rowData.name;
                    dojo.forEach(map.graphics.graphics, function (graphic) {
                        if (graphic.attributes.sigid == rowData.sigid) {
                            graphic.setSymbol(highlightAnnunciatorSymbol);
                            map.centerAt(graphic.geometry);
                        }
                        else {
                            graphic.setSymbol(defaultSymbol);
                        }
                    });
                }
            });

            $('#tbsigle').datagrid("loadData", data);
            for (var i = 0; i < data.rows.length; i++) {
                var myPoint = {
                    "geometry": {
                        "x": data.rows[i].longtitude,
                        "y": data.rows[i].latitude,
                        "spatialReference": {
                            "wkid": "WGS84"
                        }
                    }
                }

                ShowWindonBase = showSingleInfo(data.rows[i]);

                var graphic = CreateMapPic(data.rows[i].name, ShowWindonBase, myPoint, defaultSymbol);
                graphic.setAttributes({ "sigid": data.rows[i].sigid });
                map.graphics.add(graphic);
            }
        });
    }
    function initPageStyle() {
        $("#map").height($(document).height() - 50);
    }

    function callPhasetable() {
        if ($("#sigid").val() != "") {
            openWin('#winEdit', '相位相序表', 1000, 530, "signalcontrol!callphasetable.action?SIGID=" + $("#sigid").val());
        } else {
            $.messager.alert("提示", "请您选择要配置的信号机");
        }
    }
    function callScheme() {
        if ($("#sigid").val() != "") {
            openWin('#winEdit', '信号机配时方案', 1000, 530, "signalcontrol!callscheme.action?SIGID=" + $("#sigid").val());
        } else {
            $.messager.alert("提示", "请您选择要配置的信号机");
        }
    }
    function callDayplan() {
        var SIGNALID = $("#sigid").val();
        if (SIGNALID == null || SIGNALID == "")
            $.messager.alert("提示", "请您选择要配置的信号机");
        else
            openWin('#winEdit', '信号机日计划', 1000, 530, "signalcontrol!calldayplan.action?SIGID=" + SIGNALID);
    }
    function callWeekplan() {
        var SIGNALID = $("#sigid").val();
        if (SIGNALID == null || SIGNALID == "")
            $.messager.alert("提示", "请您选择要配置的信号机");
        else
            openWin('#winEdit', '信号机周日调度方案', 850, 500, "SignalWeekschedule!Load.action?SIGID=" + SIGNALID);
    }
    function callHolidayplan() {
        var SIGNALID = $("#sigid").val();
        if (SIGNALID == null || SIGNALID == "")
            $.messager.alert("提示", "请您选择要配置的信号机");
        else
            openWin('#winEdit', '信号机节假日调度方案', 940, 530, "SignalHolidayschedule!Load.action?SIGID=" + SIGNALID+"&isholiday=1");
    }
    function callSpecialplan() {
        var SIGNALID = $("#sigid").val();
        if (SIGNALID == null || SIGNALID == "")
            $.messager.alert("提示", "请您选择要配置的信号机");
        else
            openWin('#winEdit', '信号机特殊时段调度方案', 1000, 530, "signalcontrol!callspecialplan.action?SIGID=" + SIGNALID);
    }
    function callSend() {
        var SIGNALID = $("#sigid").val();
        if (SIGNALID == null || SIGNALID == ""){
            $.messager.alert("提示", "请您选择要配置的信号机");}
        else{
           //TO DO  send all info to single
          //  openWin('#winEdit', '信号机方案下发', 1000, 530, "signalcontrol!callsend.action?SIGID=" + SIGNALID);
          }
    }

    dojo.addOnLoad(init);
    function WinClose() {
        $('#winEdit').window('close');
    }

   
    function signalCopy() {
            openWin('#winEdit', '信号机复制', 970, 530, '../../sysSet/AnnunciatorPreSet/SigalCopy.jsp');   
    }
    

    function setChannel() {
        if ($("#sigid").val() != "") {
            var SIGNALID = $("#sigid").val();
            
            openWin('#winEdit', '查看通道设置', 800, 520, "Signal!Channelpage.action?SIGID='" + SIGNALID + "'");
        } else {
            alert('请选择要配置的信号机。');
        }
    }
    function setRules() {
        if ($("#sigid").val() != "") {
            var SIGNALID = $("#sigid").val();
            openWin('#winEdit', '冲突规则表', 1000, 530, "Signal!Conflictpage.action?SIGID='" + SIGNALID + "'");
        } else {
            alert('请选择要配置的信号机。');
        }
    }
    function setDetector() {
        if ($("#sigid").val() != "") {
            var SIGNALID = $("#sigid").val();
            openWin('#winEdit', '检测器设置', 800, 600, "Signal!Detector.action?SIGID='" + SIGNALID + "'");
        } else {
            alert('请选择要配置的信号机。');
        }
    }
    function setVideo() {
        if ($("#sigid").val() != "") {
            var SIGNALID = $("#sigid").val();
            openWin('#winEdit', '视频检测器设置', 600, 350, "Signal!Videopage.action?SIGNALID='" + SIGNALID + "'");
        } else {
            alert('请选择要配置的信号机。');
        }
    }
    function setExOutput() {
        if ($("#sigid").val() != "") {
            var SIGNALID = $("#sigid").val();
            openWin('#winEdit', '交通标识输出设置', 800, 530, "Signal!ExpandedOutPutpage.action?SIGID='" + SIGNALID + "'");
        } else {
            alert('请选择要配置的信号机。');
        }
    }
    function setT() {
        if ($("#sigid").val() != "") {
            var SIGNALID = $("#sigid").val();
            openWin('#winEdit', "温控设置", 650, 400, "Signal!Theropage.action?SIGNALID='" + SIGNALID + "'");
        } else {
            alert('请选择要配置的信号机。');
        }
    }

    function vmsSet() {
        if ($("#sigid").val() != "") {
            var SIGNALID = $("#sigid").val();
            openWin('#winEdit', 'VMS设置', 650, 450, "Signal!Vmspage.action?SIGID='" + SIGNALID + "'");
        } else {
            alert('请选择要配置的信号机。');
        }
    }
    function setCarChannel() {
        if ($("#sigid").val() != "") {
            var SIGNALID = $("#sigid").val();
            openWin('#winEdit', '查看车道设置', 850, 400, "../../sysSet/SignalBasic/CrossChannelSettings.jsp?SIGID='" + SIGNALID + "'");
        } else {
            alert('请选择要配置的信号机。');
        }
    }
    
    function PhaseSet() {
        if ($("#sigid").val() != "") {
            var SIGNALID = $("#sigid").val();
            openWin('#winEdit', '预设相位', 1000, 530, "Signal!Prephasepage.action?SIGID='" + SIGNALID + "'");
        } else {
            alert('请选择要配置的信号机。');
        }
    }
    function PrecedenceSet() {
        if ($("#sigid").val() != "") {
            var SIGNALID = $("#sigid").val();
            openWin('#winEdit', '优先控制模块', 620, 480, "signalcontrolseq!PrecedenceSet.action?SIGID='" + SIGNALID + "'");
            $("#winEdit").style.height = "0" + "px"; //设定定高
            $("#winEdit").style.width = "0" + "px"; //设定定高         
        } else {
            alert('请选择要配置的信号机。');
        }
    }		
</script>
</html>
