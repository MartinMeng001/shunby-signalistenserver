<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<%
	String path = request.getContextPath();
	session.setAttribute("moduleName", "module.analysis");	
%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
    <title>时段流分析</title>
    <meta http-equiv="pragma" content="no-cache">
    <meta http-equiv="cache-control" content="no-cache">
    <meta http-equiv="expires" content="0">
    <meta http-equiv="keywords" content="keyword1,keyword2,keyword3">
    <meta http-equiv="description" content="This is my page">
    <link rel="stylesheet" href="../../../jeasyui/thems/gray/easyui.css" type="text/css" />
    <link rel="stylesheet" href="../../../jeasyui/thems/icon.css" type="text/css" />
    <link rel="stylesheet" href="../../../CSS/jeasyui.css" type="text/css" />
    <link rel="stylesheet" href="../../../CSS/PublicUI.css" type="text/css" />
    <link rel="stylesheet" href="../../../CSS/css3buttons.css" type="text/css" />
    <link rel="stylesheet" href="../../../jqueryui/themes/base/jquery.ui.all.css" />
    <link rel="stylesheet" href="../../../CSS/stylesheets/css3buttonsedit.css"
			type="text/css"></link>		
	<link rel="stylesheet" href="../../../CSS/Common.css" type="text/css"></link>
	<link rel="stylesheet" href="../../../CSS/ListPageStyle.css"
			type="text/css" />
		<script src="../../../js/common.js" type="text/javascript"></script>
    <script type="text/javascript" src="../../../jeasyui/jquery-1.7.2.min.js"></script>
    <script type="text/javascript" src="../../../jeasyui/jquery.easyui.min.js"></script>
    <script type="text/javascript" src="../../../js/highcharts/highcharts.js"></script>
    <script type="text/javascript" src="../../../js/highcharts/exporting.js"></script>
    <script type="text/javascript" src="../../../jqueryui/external/jquery.bgiframe-2.1.2.js"></script>
    <script type="text/javascript" src="../../../jqueryui/ui/jquery.ui.core.js"></script>
    <script type="text/javascript" src="../../../jqueryui/ui/jquery.ui.widget.js"></script>
    <script type="text/javascript" src="../../../jqueryui/ui/jquery.ui.mouse.js"></script>
    <script type="text/javascript" src="../../../jqueryui/ui/jquery.ui.draggable.js"></script>
    <script type="text/javascript" src="../../../jqueryui/ui/jquery.ui.position.js"></script>
    <script type="text/javascript" src="../../../jqueryui/ui/jquery.ui.resizable.js"></script>
    <script type="text/javascript" src="../../../jqueryui/ui/jquery.ui.dialog.js"></script>
    <script type="text/javascript" src="../../../jeasyui/locale/easyui-lang-zh_CN.js"></script>
    <script type="text/javascript">
        var chartdata = new Array();
        var Xdata = new Array();
        var startyear;
        var startmonth;
        var startday;
        var endyear;
        var endmonth;
        var endday;
        var j = 0;

        $(function () {
            $("#container").height($(window).height() - 160);
            $("#dtStart").datebox({
                formatter: formatD,
                editable: false,
                width: 128
            });
            $("#dtEnd").datebox({
                formatter: formatD,
                editable: false,
                width: 128
            });
        });
        //应 提出 公共 方法  设置 日期格式
        function formatD(date) {
            return date.getFullYear() + "-" + (date.getMonth() + 1) + "-" + date.getDate();
        }
        var currselobj;
        function changeSelObject() {

            var _selObject = $("#selObject").val();
            if (_selObject == "-1") {
                alert("请选择分析对象。");
            }
            else {
                
                var url = 'analysisperiod!GetAnalysisObject.action';

                var postPbjects = '{ "type":"' + _selObject + '"}';
                var params = {
                    jsonObjects: postPbjects
                };
                $.post(url, params, function (data) {

                    var selId = document.getElementById('selContent');
                    selId.options.length = 0;

                    $.each(data.rows, function (i) {
                        selId.options.add(new Option(data.rows[i].name, data.rows[i].itemid));
                    });
                });
            }
        }
        function changeSelObjectdiv(value){
			var _selObject=value;
			currselobj = _selObject;
			var url = 'analysisperiod!GetAnalysisObject.action';
			var postPbjects = '{ "type":"'+_selObject+'"}';
			var params = { 
					jsonObjects : postPbjects
				};
			//alert(postPbjects);
			$.post(url,params, function (data) {

				var selId = document.getElementById('selContent');
				selId.options.length = 0;
				
				 $.each(data.rows, function(i) {
					 selId.options.add(new Option(data.rows[i].name,data.rows[i].itemid));	  
				 }); 		 
			});
			var tddetail = document.getElementById('tddetail');
			if (value=="1"){
				tddetail.innerHTML ='路口：';
				spanSelText.innerHTML ='路口';
			}
			else if (value=="2"){
				tddetail.innerHTML ='干线：';
				spanSelText.innerHTML ='干线';
			}
			else if (value=="3"){
				tddetail.innerHTML ='道路：';
				spanSelText.innerHTML ='道路';
			}
			else if (value=="4"){
				tddetail.innerHTML ='区域：';
				spanSelText.innerHTML ='区域';
			}
			else if (value=="5"){
				tddetail.innerHTML ='辖区：';
				spanSelText.innerHTML ='辖区';
			}
		}
        //开始时间和结束时间比较大小
        function DateCompare() {

            var datevalue1 = $("#dtStart").datebox("getValue");
            var datevalue2 = $("#dtEnd").datebox("getValue");

            if (datevalue1 == "") {
                alert("请输入分析时间范围的开始时间。");
                return false;
            }
            if (datevalue2 == "") {
                alert("请输入分析时间范围的结束时间。");
                return false;
            }
            if (datevalue1 != "" && datevalue2 != "")//如果开始时间和终止时间均不为空，才进行时间比较
            {
                if (Date.parse(datevalue1) > Date.parse(datevalue2)) {
                    alert("分析时间范围的开始时间不能大于结束时间。");
                    return false;
                }
                return true;
            }
        }

        function addAnalytic() {

            var _selObject = $("#selObject").val();
            if (_selObject == "-1") {
                alert("请选择分析对象类型。"); return;
            }
            var _selContent = $("#selContent").val();
            if (_selContent == "")
            { alert("请选择分析对象。"); return; }

            if (!DateCompare()) return;

            GetChartData();
            j++;

        }
        function GetChartData() {

            var type = currselobj; //分析对象类型 1路口，2干线，3道路，4区域，5辖区		
            var typeid = $("#selContent").val();
            var grouptype = $("#selTime").val(); //统计类别 1 分钟 5分钟 15分钟 1小时 1天 1周 1月 1年
            var fromdate = $("#dtStart").datebox("getValue");
            var todate = $("#dtEnd").datebox("getValue");

            var url = 'analysisperiod!AnalysisPeriod.action';
            var postPbjects = '{ "type":"' + type + '","typeid":"' + typeid + '","grouptype":"' + grouptype + '","fromdate":"' + fromdate + '","todate":"' + todate + '"}';
            var params = {
                jsonObjects: postPbjects
            };
            $.post(url, params, function (data) {

                var datastr = ""; //值
                var Xdatastr = "";   // x轴 坐标值 

                chartdata.length = 0;
                $.each(data.rows, function (i) {
                    if (datastr != "") {
                        datastr = datastr + ",";
                        Xdatastr = Xdatastr + ",";
                    }
                    datastr += data.rows[i].avgspeed;
                    Xdatastr += data.rows[i].period;
                });

                Xdata = Xdatastr.split(',');

                var temp = datastr.split(',');
                $.each(temp, function (i) {
                    chartdata.push(parseInt(temp[i].replace(/[ ]/g, "")));
                });
				//alert('aaaaaaaaa');
                //chartdata = [1, 2, 3, 4, 5, 6, 7];
                //Xdata = ['星期一', '星期二', '星期三', '星期四', '星期五', '星期六', '星期日'];
                addChartDiv();

            });
        }
        function reselTime(value){
			$("#selTime").val(value);
			var selmenu = document.getElementById('selMenu');
			if (value=="1"){
				selmenu.innerHTML ='1分钟';
			}
			else if (value=="2"){
				selmenu.innerHTML ='5分钟';
			}
			else if (value=="3"){
				selmenu.innerHTML ='15分钟';
			}else if (value=="4"){
				selmenu.innerHTML ='1小时';
			}else if (value=="5"){
				selmenu.innerHTML ='1天';
			}else if (value=="6"){
				selmenu.innerHTML ='1周';
			}else if (value=="7"){
				selmenu.innerHTML ='1月';
			}else if (value=="8"){
				selmenu.innerHTML ='1年';
			}
			//alert($("#selTime").val());
		}
        function addChartDiv() {

            //var _selObjectText = $("#selObject").find("option:selected").text();
              var _selObjectText;
	        if (currselobj=="1"){
				_selObjectText ='路口';
			}
			else if (currselobj=="2"){
				_selObjectText='干线';
			}
			else if (currselobj=="3"){
				_selObjectText ='道路';
			}
			else if (currselobj=="4"){
				_selObjectText='区域';
			}
			else if (currselobj=="5"){
				_selObjectText ='辖区';
			}
			
            var _selObjectdetailText = $("#selContent").find("option:selected").text();
            //var _selTimeText = $("#selTime").find("option:selected").text();
            var _selTimeText;
            var grouptype = $("#selTime").val();
            if (grouptype=="1"){
				_selTimeText ='1分钟';
			}
			else if (grouptype=="2"){
				_selTimeText ='5分钟';
			}
			else if (grouptype=="3"){
				_selTimeText ='15分钟';
			}
			else if (grouptype=="4"){
				_selTimeText ='1小时';
			}
			else if (grouptype=="5"){
				_selTimeText ='1天';
			}
			else if (grouptype=="6"){
				_selTimeText ='1周';
			}
			else if (grouptype=="7"){
				_selTimeText ='1月';
			}
			else if (grouptype=="8"){
				_selTimeText ='1年';
			}
			//alert(grouptype+_selTimeText);
			
            var datevalue1 = $("#dtStart").datebox("getValue");
            var datevalue2 = $("#dtEnd").datebox("getValue");


            var tdcontent = "分析对象类型：" + _selObjectText + "；明细：" + _selObjectdetailText + "；统计 时段单位：" + _selTimeText + "；分析开始时间：" + datevalue1 + "；分析结束时间：" + datevalue2 + "";

            $('#container .dialog:last').after("<div id=\"dialog" + j + "\" class=\"dialog\" title=\"第" + j + "次查询\"><table id=\"table" + j + "\" border=\"0\" width=\"100%\" height=\"320px\" cellpadding=\"0\" cellspacing=\"0\"><tr ><td><div id=\"chart" + j + "\" style=\"width: 100%; height: 100%; border: solid 1px silver; overflow-y: hidden;\"></div></td></tr><tr style=\" height: 40px;\" ><td><div style=\"overflow-y: hidden; height: 100%; \">" + tdcontent + "</div></td></tr></table></div>");
            $("#dialog" + j + "").dialog({
                height: 400,
                width: 900,
                resizable: false,
                      
                resize: function (event, ui) {

                    var tableheight = (parseInt(ui.size.height) - 40) + "px";
                    chartwidth = parseInt(ui.size.width) - 70;
                    chartheight = parseInt(ui.size.height) - 110;

                    var index = $(this)[0].id.substr($(this)[0].id.length - 1, 1);
                    $("#table" + index).attr("height", tableheight);
                    document.getElementById("chart" + index + "").innerHTML = "";

                    addDayChart("chart" + index + "", index);
                }
            });

            addDayChart("chart" + j + "", j);

        }
    </script>
    <script type="text/javascript">
        function addDayChart(divID, index) {
            var masterChart,
        detailChart;

            $(document).ready(function () {

                // create the master chart
                function createMaster() {

                    masterChart = new Highcharts.Chart({
                        chart: {
                            renderTo: 'master-container' + index,
                            reflow: false,
                            borderWidth: 0,
                            backgroundColor: null,
                            marginLeft: 50,
                            marginRight: 20,
                            zoomType: 'x',
                            events: {

                                // listen to the selection event on the master chart to update the
                                // extremes of the detail chart
                                selection: function (event) {
                                    var extremesObject = event.xAxis[0],
                                min = extremesObject.min,
                                max = extremesObject.max,
                                detailData = [],
                                xAxis = this.xAxis[0];

                                    // reverse engineer the last part of the data
                                    jQuery.each(this.series[0].data, function (i, point) {
                                        if (point.x > min && point.x < max) {
                                            detailData.push({
                                                x: point.x,
                                                y: point.y
                                            });
                                        }
                                    });

                                    // move the plot bands to reflect the new detail span
                                    xAxis.removePlotBand('mask-before');
                                    xAxis.addPlotBand({
                                        id: 'mask-before',
                                        from: max,
                                        to: min,
                                        color: 'rgba(0, 0, 0, 0.2)'
                                    });

                                    xAxis.removePlotBand('mask-after');
                                    xAxis.addPlotBand({
                                        id: 'mask-after',
                                        from: max,
                                        to: min,
                                        color: 'rgba(0, 0, 0, 0.2)'
                                    });


                                    detailChart.series[0].setData(detailData);

                                    return false;
                                }
                            }
                        },
                        title: {
                            text: null
                        },
                        xAxis: {
                            showLastTickLabel: true,
                            categories: Xdata,
                            title: {
                                text: null
                            }
                        },
                        yAxis: {
                            gridLineWidth: 0,
                            labels: {
                                enabled: false
                            },
                            title: {
                                text: null
                            },
                            min: 0.6,
                            showFirstLabel: false
                        },
                        tooltip: {
                            formatter: function () {
                                return false;
                            }
                        },
                        legend: {
                            enabled: false
                        },
                        credits: {
                            enabled: false
                        },
                        plotOptions: {
                            series: {
                                fillColor: {
                                    linearGradient: [0, 0, 0, 70],
                                    stops: [
                                [0, '#4572A7'],
                                [1, 'rgba(0,0,0,0)']
                            ]
                                },
                                lineWidth: 1,
                                marker: {
                                    enabled: false
                                },
                                shadow: false,
                                states: {
                                    hover: {
                                        lineWidth: 1
                                    }
                                },
                                enableMouseTracking: false
                            }
                        },

                        series: [{
                            type: 'area',
                            name: '',
                            data: chartdata
                        }],

                        exporting: {
                            enabled: false
                        }

                    }, function (masterChart) {
                        createDetail(masterChart)
                    });
                }

                // create the detail chart
                function createDetail(masterChart) {

                    // prepare the detail chart
                    var detailData = [],
                detailStart = 0;

                    jQuery.each(masterChart.series[0].data, function (i, point) {
                        if (point.x >= detailStart) {
                            detailData.push(point.y);
                        }
                    });

                    // create a detail chart referenced by a global variable
                    detailChart = new Highcharts.Chart({
                        chart: {
                            marginBottom: 120,
                            renderTo: 'detail-container' + index,
                            reflow: false,
                            marginLeft: 50,
                             zoomType: 'x',
                            marginRight: 20,
                            type: "column",
                            style: {
                                position: 'absolute'
                            }
                        },
                        credits: {
                            enabled: false
                        },
                        title: {
                            text: ''
                        },
                        xAxis: {
                            categories: Xdata
                        },
                        yAxis: {
                            title: {
                                text: null
                            },
                            maxZoom: 0.1
                        },
                        tooltip: {
                            formatter: function () {
                                return this.y;
                            }
                        },
                        legend: {
                            enabled: false
                        },
                        plotOptions: {
                            series: {
                                marker: {
                                    enabled: false,
                                    states: {
                                        hover: {
                                            enabled: true,
                                            radius: 3
                                        }
                                    }
                                }
                            }
                        },
                        series: [{
                            name: '天',
                            data: detailData
                        }],

                        exporting: {
                            enabled: false
                        }

                    });
                }

                // make the container smaller and add a second container for the master chart
                var $container = $('#' + divID)
            .css('position', 'relative');

                var $detailContainer = $('<div id="detail-container' + index + '">').appendTo($container);

                var $masterContainer = $('<div id="master-container' + index + '">')
            .css({ position: 'absolute', top: 300, height: 80, width: '100%' })
            .appendTo($container);

                // create master and in its callback, create the detail chart
                createMaster();
            });

        } 
    </script>
    <style type="text/css">
        #container
        {
            position: relative;
            overflow: auto;
            width: 1000px;
            height: 400px;
            background: #fafafa;
            border: 1px solid #ccc;
        }
        .parentdiv
        {
            width: 300px;
            height: 300px;
            float: left;
            border: 1px solid #D3D3D3;
            background-color: #f2f2f2;
            margin: 4px;
        }
        .topdiv
        {
            width: 300px;
            height: 300px;
            float: left;
            border: 1px solid #D3D3D3;
            background-color: #f2f2f2;
            margin: 4px;
        }
        .childdiv
        {
            width: 290px;
            height: 200px;
            border: 1px solid #D3D3D3;
            background-color: #FFFFFF;
            margin: 4px;
        }
        .dialog
        {
        }
    </style>
</head>
<body>
	<div id="WinDiv" class="giswindow" title="交通流时段分析" style="width: 1000px; vertical-align: top;">	
		<div class="gisTitle">
			&nbsp; 分析统计--&gt;交通流时段分析
		</div>
		<img alt="" src="../../../Image/right-close.png"
			style="float: right; cursor: pointer;" onclick="CloseWinAndFooter('analysisperiod');"/>
		<div style="clear: both;"></div>
        <div class="operatetitle" style="width:995px;">
            &nbsp;&nbsp;分析条件
        </div>
        <div class="operatebutton" style="width:995px;">
            <table border="0" cellpadding="0" cellspacing="0" style="margin: 4px;width:990px">
                <tr>
                    <td style="width: 100px;">
                        	分析对象类型：
                    </td>
                    <td style="width: 150px;" align="left">
                    	<div class="annunciatorPhase_show" id="divselect">
								<span>
									<a href="javascript:void(0)" id="selObject" name="selObject" 
										style="width: 128px" class="easyui-menubutton" 
										data-options="menu:'#mm2',iconCls:'icon-select'">&nbsp;&nbsp;<span id="spanSelText">请选择</span></a>
								 </span>
							</div>
							
							<div id="mm2" style="width: 150px;">
							<div onclick="changeSelObjectdiv('1')">
								路口
							</div>
							<div onclick="changeSelObjectdiv('2')">
								干线
							</div>
							<div onclick="changeSelObjectdiv('3')">
								道路
							</div>
							<div onclick="changeSelObjectdiv('4')">
								区域
							</div>
							<div onclick="changeSelObjectdiv('5')">
								辖区
							</div>
							</div>
                  <!--      <select name="selObject" id="selObject" style="width: 128px" onchange="changeSelObject();">
                            <option value="-1">请选择</option>
                            <option value="1">路口 </option>
                            <option value="2">干线 </option>
                            <option value="3">道路 </option>
                            <option value="4">区域 </option>
                            <option value="5">辖区 </option>
                        </select> -->
                    </td>
                    <td style="width: 40px;" id="tddetail">
                        	明细：
                    </td>
                    <td style="width: 150px;" align="left">
                        <select name="selContent" id="selContent" style="width: 128px">
                        </select>
                    </td>
                    <td style="width: 100px;">
                        	统计时段单位：
                    </td>
                    <td style="width: 150px;" align="left">
                    	<div class="annunciatorPhase_show" id="divselect1">
								<span>
									<a href="javascript:void(0)" id="selMenu" name="selMenu" 
										style="width: 128px" class="easyui-menubutton" 
										data-options="menu:'#mm3',iconCls:'icon-select'">&nbsp;&nbsp;请选择</a>
								 </span>
							</div>
							<div id="mm3" style="width: 150px;">
							<div onclick="reselTime('1')">
								1分钟
							</div>
							<div onclick="reselTime('2')">
								5分钟
							</div>
							<div onclick="reselTime('3')">
								15分钟
							</div>
							<div onclick="reselTime('4')">
								1小时
							</div>
							<div onclick="reselTime('5')">
								1天
							</div>
							<div onclick="reselTime('6')">
								1周
							</div>
							<div onclick="reselTime('7')">
								1月
							</div>
							<div onclick="reselTime('8')">
								1年
							</div>
						</div>
						<input type="hidden" id="selTime">
                  <!--      <select name="selTime" id="selTime" style="width: 128px">
                            <option value="1">1分钟 </option>
                            <option value="2">5分钟</option>
                            <option value="3">15分钟 </option>
                            <option value="4">1小时 </option>
                            <option value="5">1天</option>
                            <option value="6">1周 </option>
                            <option value="7">1月 </option>
                            <option value="8">1年</option> 
                        </select>-->
                    </td>
                    <td style="width:300px;">
                    	&nbsp;
                    </td>
                </tr>
            </table>
            <table border="0" cellpadding="0" cellspacing="0" style="margin: 4px;width:990px">
                <tr>
                    <td style="width: 100px;">
                       	 分析时间范围 :
                    </td>
                    <td align="left" style="width:130px;">
                        <input id="dtStart" type="text" class="easyui-datebox" />
                    </td>
                    <td style="width: 20px;" align="center">
                        -
                    </td>
                    <td align="left" style="width:130px;">
                        <input id="dtEnd" type="text" class="easyui-datebox" editable="false" />
                    </td>
                    <td style="width: 495px;">
                        &nbsp;
                    </td>
                    <td style="width:110px">
                        <a href="javascript:addAnalytic()" class="button"><span class="SimulationAnalysis icon"></span>分&nbsp;&nbsp;析</a>
                    </td>
                </tr>
            </table>
        </div>
                
        <div class="operatetitle" style="width: 995px; border-left: 1px solid #ccc; border-right: 1px solid #ccc;">
            &nbsp;&nbsp;分析历史
        </div>
        <div id="container">
	        <div id="dialog" class="dialog" title="Basic dialog" style="width: 995px;">
	        </div>
    	</div>
    </div>   
</body>
</html>