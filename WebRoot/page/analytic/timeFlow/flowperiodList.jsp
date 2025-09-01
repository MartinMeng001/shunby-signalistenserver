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
    <title>交通流时段划分</title>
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
    	var chart;
       	var SplitLine = new Array(); //Y轴分割线
		var Xdata = new Array(); //X轴坐标
		var ChartData = new Array(); //图标的值
		var Direction = new Array(); //方向的数组

        var j = 0;

        $(function () {
            $("#container").height($(window).height() - 120);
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

            LoadIntersection();
        });
        function addAnalytic() {
        
            var _selContent = $("#selContent").combobox('getValues');
            
            if (_selContent == "")
            { alert("请选择路口。"); return; }

            if (!DateCompare()) return;

            GetChartData();
            j++;

        }
        //应 提出 公共 方法  设置 日期格式
        function formatD(date) {
            return date.getFullYear() + "-" + (date.getMonth() + 1) + "-" + date.getDate();
        }
        function LoadIntersection() {
            var url = 'analysisperiod!GetAnalysisObject.action';

            var postPbjects = '{ "type":"6"}';
            var params = {
                jsonObjects: postPbjects
            };
           
            $.post(url, params, function (data) { 
                 $("#selContent").combobox('clear');
                 $('#selContent').combobox({
                    data: data.rows,
                    valueField: 'itemid',
                    textField: 'name'
                });
            }); 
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

      
        function GetChartData() {

            var type = "6"; //分析对象类型 1路口，2干线，3道路，4区域，5辖区		
            var selectContent = $("#selContent").combobox('getValues');
            var grouptype = $("#selFlow").val(); //方向
            var fromdate = $("#dtStart").datebox("getValue");
            var todate = $("#dtEnd").datebox("getValue");
 
            var url = 'flowperiod!LoadJsonList.action';
 
            var params = {
                sigids: ""+selectContent+"",
                fromdate: fromdate,
                todate: todate
            };
 
            var _hour = 0;
            var _minute = 0;
            for (var i = 0; i < 24; i++) {
                if (i < 10)
                    _hour = "0" + i;
                else
                    _hour = i;
                for (var j = 0; j < 60; j++) {
                    if (j % 5 == 0) {
                        if (j < 10)
                            _minute = "0" + j;
                        else
                            _minute = j;
                        Xdata.push(_hour + ":" + _minute);
                    }
                }
            }
                Xdata.push("23:59");

            $.post(url, params, function (data) {
            	
                $.each(data.rows, function(n) {
			 	 	SplitLine.push(parseInt(data.rows[n].periodtime));  //获取 分割线			 	 	 
			 	 });
			 	 
           	 	addChartDiv();
           	 	
           	 	//生成 分割线 
      			for (var k = 0; k < SplitLine.length; k++) { 
							chart.xAxis[0].addPlotLine({
								value: SplitLine[k],
								color: 'silver',
								width: 1
							});
			 	}  	 
	            if(data.flowA!="")
	            	chart.addSeries({ name: "flowA",data: ConvertToDataType(data.flowA) });
	            if(data.flowB!="")
	            	chart.addSeries({ name: "flowB",data: ConvertToDataType(data.flowB) });
	            if(data.flow1!="")
	            	chart.addSeries({ name: "flow1",data: ConvertToDataType(data.flow1) });
	            if(data.flow2!="") 
	            	chart.addSeries({ name: "flow2",data: ConvertToDataType(data.flow2) });            
	            if(data.flow4!="")
	            	chart.addSeries({ name: "flow4",data: ConvertToDataType(data.flow4) });
	            if(data.flow5!="")
	            	chart.addSeries({ name: "flow5",data: ConvertToDataType(data.flow5) });
	            if(data.flow6!="")
	            	chart.addSeries({ name: "flow6",data: ConvertToDataType(data.flow6) });
	            if(data.flow7!="")
	            	chart.addSeries({ name: "flow7",data: ConvertToDataType(data.flow7) });
	            if(data.flow8!="")
	            	chart.addSeries({ name: "flow8",data: ConvertToDataType(data.flow8) });
	            
           });
        }
        function ConvertToDataType(datastr)
        {
        	var temp= datastr.split(','); 
        	var ret=  new Array(); 
         	$.each(temp, function(i) {
			 	ret.push(parseInt(temp[i].replace(/[ ]/g,"").replace('[','').replace(']','')));  //获取Y轴的值
			});
			 // ret.push(null);
            return ret;     	 
        }
        function addChartDiv() {

            var _selObjectdetailText = $("#selContent").combobox('getText'); 
           
			
            var _selFlowText = $("#selFlow").find("option:selected").text();
            var datevalue1 = $("#dtStart").datebox("getValue");
            var datevalue2 = $("#dtEnd").datebox("getValue");
 
            var tdcontent = "路口：" + _selObjectdetailText + "；统计方向：" + _selFlowText +
            "；分析开始时间：" + datevalue1 + "；分析结束时间：" + datevalue2;

            $('#container .dialog:last').after("<div id=\"dialog" + j + "\" class=\"dialog\" title=\"第" + j +
            "次查询\"><table id=\"table" + j +
            "\" border=\"0\" width=\"100%\" height=\"350px\" cellpadding=\"0\" cellspacing=\"0\"><tr ><td><div id=\"chart" + j +
             "\" style=\"width: 100%; height: 320px; border: solid 1px silver; overflow-y: auto;\">" +
             "</div></td></tr><tr style=\" height: 30px;\" ><td><div style=\"overflow-y: auto; line-height: 30px; \">" + tdcontent +
             "</div></td></tr></table></div>");

            $("#dialog" + j + "").dialog({
                height: 400,
                width: 900,
                resizable: false               
            });
    
            addDayChart("chart" + j + "", j);

        }
    
    </script>
    <script type="text/javascript">
        function addDayChart(divID, index) {  
         chart = new Highcharts.Chart({
            chart: {
                renderTo: divID,
                zoomType: 'x',
                spacingRight: 20,
					showAxes: true,
					type: 'spline',
					events: {
								// listen to the selection event on the master chart to update the
								// extremes of the detail chart
								  selection: function (event) {
								// 	var extremesObject = event.xAxis[0],
	                            //     min = extremesObject.min,
	                            //     max = extremesObject.max,
	                                 
	                             //    xAxis = this.xAxis[0];
								// 	xAxis.tickInterval=1;
								   
								 }
							}
            },
            title: {
                text: '交通流时段自动划分'
            },
           	xAxis: {
					categories:Xdata,
					tickInterval: 12, 
					endOnTick:true,
					labels:
					{
						rotation:45
					} 
				},
				credits: {
					enabled: false
				},
				exporting: {
					enabled: false
				},
				yAxis: {
						title: {
							text: ' '
						} 
					// tickInterval: 12
				}, 
				series: []
        }); 
        } 
    </script>
    <style type="text/css">
        #container
        {
            position: relative;
            overflow: auto;
            width: 1000px;
            height: 500px;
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
	<div id="WinDiv" class="giswindow" title="交通流时段划分" style="width: 1000px; vertical-align: top;">	
		<div class="gisTitle">
			&nbsp;&nbsp;分析统计--&gt;交通流时段划分
		</div>
		<img alt="" src="../../../Image/right-close.png"
			style="float: right; cursor: pointer;" onclick="CloseWinAndFooter('analysiscreateperiod');"/>
		<div style="clear: both;"></div>
        <div class="operatetitle" style="width:995px">
            &nbsp;&nbsp;分析条件
        </div>
        <div class="operatebutton" style="width:995px">
            <table border="0" cellpadding="0" cellspacing="0" style="margin: 4px;">
                <tr>
                    <td style="width: 40px;">
                                                                  路口：
                    </td>
                    <td style="width: 150px;">
                        <select name="selContent" id="selContent" style="width: 128px" class="easyui-combobox" data-options="multiple:true,editable:false"> 
                        </select>
                    </td>
                    <td style="width: 40px;">
                      	  方向：
                    </td>
                    <td style="width: 150px;">
                        <select name="selFlow" id="selFlow" style="width: 128px" class="easyui-combobox" data-options="editable:false">
                            <option value="">所有方向</option>	
                            <option value="1">北</option>		
                            <option value="4">东</option>		
                            <option value="7">南</option>		
                            <option value="A">西</option>		
                        </select>
                    </td>
                    <td style="width: 90px;">
                        	分析时间范围：
                    </td>
                    <td>
                        <input id="dtStart" type="text" class="easyui-datebox" />
                    </td>
                    <td style="width: 20px;" align="center">
                        -
                    </td>
                    <td>
                        <input id="dtEnd" type="text" class="easyui-datebox"  />
                    </td>
                    <td style="width: 120px;">
                        &nbsp;
                    </td>
                    <td>
                        <a href="javascript:addAnalytic()" class="button"><span class="SimulationAnalysis icon"></span>分&nbsp;&nbsp;析</a>
                    </td>
                </tr>
            </table>
        </div>
        <div class="operatetitle" style="width:995px">
            &nbsp;&nbsp;分析历史
        </div>
        <div id="container">
            <div id="dialog" class="dialog" title="Basic dialog">
            </div>
        </div>
    </div>
</body>
</html>