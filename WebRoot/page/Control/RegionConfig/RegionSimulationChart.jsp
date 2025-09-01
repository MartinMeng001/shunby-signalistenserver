<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
	<head>
		<title></title>
	<link rel="stylesheet" href="../../../CSS/stylesheets/simulation.css" type="text/css"></link>
	</head>

	<body>
	    <table width="780" border="0" cellspacing="0" cellpadding="0"
			align="center">
			<tr>
					<td class="emptyRowHeight" colspan="2"></td>
				</tr>
			<tr>
				<td class="Simulation_header_bg" colspan="2">
					 <div class="Simulation_header_bg">
					<table width="100%" border="0" cellspacing="0" cellpadding="0"
						align="center">
						<tr>
							<td width="100%" align="left">
								<div class="Simulation_header_inbg">
									区域协调方案仿真<br/>
									 干线路口：A路口，B路口 <br/>
								</div>
							</td>
						</tr>
					</table>
					</div>
				</td>
			</tr>
			<tr>
				<td class="emptyRowHeight" colspan="2"></td>
			</tr>
			<tr>
				<td colspan="2">
				    &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp;  &nbsp;<span class="redHeaderTitle">第一次仿真</span>
				   <span class="redHeaderTitle">第二次仿真</span>
				   <span class="redHeaderTitle">第三次仿真</span>
				   <span class="redHeaderTitle">第四次仿真</span>			  
				</td>
			</tr>
			<tr>
				<td class="emptyRowHeight" colspan="2"></td>
			</tr>
			<tr>
			  <td><div id="container" style="width: 350px; height: 300px; "></div></td>
			  <td><div id="containertime" style="width: 350px; height: 300px;"></div></td>
			</tr>
			</table>
			<table width="800" border="0" cellspacing="0" cellpadding="0"
				class="botomTable">
				<tr>
					<td class="emptyRowHeight" colspan="5" style="width: 800px"></td>
				</tr>
				<tr>
					<td align="right" style="padding-right: 10px" colspan="5">
						<a class="button"><span class="cog icon"></span>仿真</a>
						<a class="button"><span class="cog icon"></span>分析</a>
					</td>
				</tr>
			</table>
	</body>
	<script type="text/javascript"
		src="../../../jeasyui/jquery-1.7.2.min.js"></script>
	<script type="text/javascript"
		src="../../../js/highLight/highcharts.js"></script>
	<script type="text/javascript"
		src="../../../js/highLight/modules/exporting.js"></script>
	<script type="text/javascript">
$(function () {
    var chart;
    var chart2
    $(document).ready(function() {
        chart = new Highcharts.Chart({
            chart: {
                renderTo: 'container',
                type: 'column'
            },
            title: {
                text: '排队长度'
            },
            xAxis: {
                categories: ['第一次', '第二次', '第三次', '第四次', '第五次']
            },
            yAxis: {
                min: 0,
                title: {
                    text: '米'
                },
                stackLabels: {
                    enabled: true,
                    style: {
                        fontWeight: 'bold',
                        color: (Highcharts.theme && Highcharts.theme.textColor) || 'gray'
                    }
                }
            },
            legend: {
                align: 'right',
                x: -100,
                verticalAlign: 'top',
                y: 20,
                floating: true,
                backgroundColor: (Highcharts.theme && Highcharts.theme.legendBackgroundColorSolid) || 'white',
                borderColor: '#CCC',
                borderWidth: 1,
                shadow: false
            },
            tooltip: {
                formatter: function() {
                    return '<b>'+ this.x +'</b><br/>'+
                        this.series.name +': '+ this.y +'<br/>'+
                        'Total: '+ this.point.stackTotal;
                }
            },
            plotOptions: {
                column: {
                    stacking: 'normal',
                    dataLabels: {
                        enabled: true,
                        color: (Highcharts.theme && Highcharts.theme.dataLabelsColor) || 'white'
                    }
                }
            },
            series: [{
                name: '排队长度',
                data: [10, 20, 10, 5, 8]
            }]
        });
        
         chart2 = new Highcharts.Chart({
            chart: {
                renderTo: 'containertime',
                type: 'column'
            },
            title: {
                text: ' 平均旅行时间'
            },
            xAxis: {
                categories: ['第一次', '第二次', '第三次', '第四次', '第五次']
            },
            yAxis: {
                min: 0,
                title: {
                    text: '单位：秒'
                },
                stackLabels: {
                    enabled: true,
                    style: {
                        fontWeight: 'bold',
                        color: (Highcharts.theme && Highcharts.theme.textColor) || 'gray'
                    }
                }
            },
            legend: {
                align: 'right',
                x: -100,
                verticalAlign: 'top',
                y: 20,
                floating: true,
                backgroundColor: (Highcharts.theme && Highcharts.theme.legendBackgroundColorSolid) || 'white',
                borderColor: '#CCC',
                borderWidth: 1,
                shadow: false
            },
            tooltip: {
                formatter: function() {
                    return '<b>'+ this.x +'</b><br/>'+
                        this.series.name +': '+ this.y +'<br/>'+
                        'Total: '+ this.point.stackTotal;
                }
            },
            plotOptions: {
                column: {
                    stacking: 'normal',
                    dataLabels: {
                        enabled: true,
                        color: (Highcharts.theme && Highcharts.theme.dataLabelsColor) || 'white'
                    }
                }
            },
            series: [{
                name: '平均旅行时间',
                data: [50, 100, 150, 200, 201]
            }]
        });
    });
    
});
		</script>
</html>
