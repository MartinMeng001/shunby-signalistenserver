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
				<td class="emptyRowHeight" ></td>
				</tr>
			<tr>
				<td >
				   <div class="Simulation_header_bg">
					<table width="100%" border="0" cellspacing="0" cellpadding="0"
						align="center">
						<tr>
							<td width="100%" align="left">
								<div class="Simulation_header_inbg">
									干线协调方案仿真<br/>
									 干线路口：A路口，B路口 <br/>
									  绿波带速度：450KM/H，方向：西向东
								</div>
							</td>
						</tr>
					</table>
				</div>
				</td>
			</tr>
			<tr>
				<td class="emptyRowHeight" ></td>
				</tr>
			<tr>
				<td>
				  &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp;  &nbsp;<span class="redHeaderTitle">第一次仿真</span>
				   <span class="redHeaderTitle">第二次仿真</span>
				   <span class="redHeaderTitle">第三次仿真</span>
				   <span class="redHeaderTitle">第四次仿真</span>			  
				</td>
			</tr>
			<tr>
			  <td align="left"><div id="container" style="width: 500px; height: 300px;"></div></td>
			</tr>
			</table>
			<table width="780" border="0" cellspacing="0" cellpadding="0"
				class="botomTable">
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
    $(document).ready(function() {
        chart = new Highcharts.Chart({
            chart: {
                renderTo: 'container',
                type: 'column'
            },
            title: {
                text: ''
            },
            xAxis: {
                categories: ['第一次仿真', '第二次仿真', '第三次仿真', '第四次仿真', '第五次仿真']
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
                name: '400KM/H',
                data: [50, 100, 150, 200, 201]
            }, {
                name: '350KM/H',
                data: [50, 80, 120, 250, 241]
            }, {
                name: '200KM/H',
               data: [50, 140, 150, 250, 281]
            }]
        });
    });
    
});
		</script>
</html>
