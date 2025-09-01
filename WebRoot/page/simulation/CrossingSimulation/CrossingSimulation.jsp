<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
	<head>
		<title></title>
		<link rel="stylesheet" href="../../../jeasyui/thems/gray/easyui.css"
			type="text/css"></link>
        <link rel="stylesheet"
			href="../../../jeasyui/thems/default/easyui.css" type="text/css"></link>
		<link rel="stylesheet" href="../../../jeasyui/thems/icon.css"
			type="text/css"></link>
	</head>
	<body>
		<table cellpadding="0" cellspacing="0" border="0" style="height:100%;width:100%">
			<tr>
				<td valign="top">
			    <table width="300">
					<tr>
						<td>
						  <div id="tt" class="easyui-tabs" style="width: 300px; height: 458px;">
							<div title="仿真方案" style="padding: 20px">
										<table width="100%" border="0" cellspacing="0" cellpadding="0">
											<tr>
												<td class="greenCrossTittle">
                                                   	选择路口类型
												</td>
											</tr>
											<tr>
												<td class="emptyRowHeight"></td>
											</tr>
											<tr>
												<td>
                                                  <input name="rd" type="radio" value="" />相邻路口之间满溢度控制
												</td>
											</tr>
											<tr>
												<td class="emptyRowHeight"></td>
											</tr>
											<tr>
												<td>
                                                  <input name="rd" type="radio" value="" />单个路口的堵塞控制
												</td>
											</tr>
											<tr>
												<td class="emptyRowHeight"></td>
											</tr>
											<tr>
												<td class="greenCrossTittle">
                                                   	选择路口机代理
												</td>
											</tr>
											<tr>
												<td class="emptyRowHeight"></td>
											</tr>
											<tr>
												<td>
                                                  <input name="rd" type="radio" value="" />感应控制
												</td>
											</tr>
										</table>
									</div>
							<div title="仿真分析" style="padding: 20px">
							  	<table width="100%" border="0" cellspacing="0" cellpadding="0">
											<tr>
												<td>
                                                  <div id="container" style="width: 260px; height: 200px; margin: 0 auto"></div>
												</td>
											</tr>
								</table>
							</div>
						  </div>
						</td>
					</tr>
				</table>
				</td>
				<td style="width:500px">
					<table width="300px" border="0" cellspacing="0" cellpadding="0">
					    <tr>
					       <td class="emptyRowHeight" ></td>
				        </tr>
						<tr>
	                        <td width="20"></td>
							<td>
								<div class="annunciator_show">
								</div>
								<div class="annunciatorlock_show">
                                      <span style="padding-left:30px">剩余时间：100s</span>
								</div>
								<div class="annunciatorlockbotom_show"></div>
							</td>
							
							<td valign="bottom"  align="left">
								<span>相序</span><br/>
								<span>排队长度</span><br/>
								<span>车流量</span>
							</td>
							
						</tr>
						<tr>
					       <td class="emptyRowHeight" ></td>
				        </tr>
						<tr>
						    <td width="20"></td>
							<td>
								<div class="annunciator_show">
								</div>
								<div class="annunciatorlock_show">
                                      <span style="padding-left:30px">剩余时间：100s</span>
								</div>
								<div class="annunciatorlockbotom_show"></div>
							</td>
							<td valign="bottom"  align="left">
								<span>相序</span><br/>
								<span>排队长度</span><br/>
								<span>车流量</span>
							</td>
						</tr>
					</table>
				</td>	
			</tr>
		</table>
	</body>
	<script type="text/javascript"
		src="../../../jeasyui/jquery-1.7.2.min.js"></script>
	<script type="text/javascript"
		src="../../../jeasyui/jquery.easyui.min.js"></script>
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
                categories: ['1', '2', '3', '4', '5', '6', '7', '8']
            },
            yAxis: {
                min: 0,
                title: {
                    text: '单位：米'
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
                data: [2, 5, 2, 2, 3,6,4,2]
            }]
        });
    });
    
});
		</script>
</html>
