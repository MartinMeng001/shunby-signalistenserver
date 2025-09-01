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
			<!--<tr>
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
			--><tr>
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
			  <td align="left"><div id="container" style="width: 800px; height: 300px;"></div></td>
			</tr>
			</table>
			<table width="880px" border="0" cellspacing="0" cellpadding="0"
				class="botomTable">
				<tr>
					<td align="right" style="padding-right: 10px" colspan="5">
						<a href="javascript:close()" class="button" style="width:70px"><span
								class="cross icon"></span>取&nbsp;&nbsp;消</a>
					</td>
				</tr>
			</table>
	</body>
	<script type="text/javascript"
		src="../../../js/highLight/highcharts.js"></script>
	<script type="text/javascript"
		src="../../../js/highLight/modules/exporting.js"></script>
	<script src="../../../js/common.js" type="text/javascript"></script>
	<script type="text/javascript">
	 var chart;
$(function () {
   
    InitChart();
    SetSeries();
});
function InitChart()
{
  chart = new Highcharts.Chart({
            chart: {
                renderTo: 'container',
                type: 'column'
            },
            title: {
                text: ''
            },
            xAxis: {
                categories: ['第一次仿真', '第二次仿真', '第三次仿真', '第四次仿真']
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
            series:[]
        });
}
function SetSeries()
{
   $.post("coordinationLinesim!LoadJsonsim.action?LINEID="+$("#lineid").val(),function(data)
     {  
          		   
              		var datavalue=[];
               		for(var i=0;i<data.sim.length;i++)
               		{  
               		   datavalue.push(data.sim[i].simvalue)
               		   datavalue.push(data.sim[i].simvalue1)
               		   datavalue.push(data.sim[i].simvalue2)
               		   datavalue.push(data.sim[i].simvalue3)
               		   chart.addSeries({ name: data.sim[i].speed ,data: datavalue });
                 	  
              	    }
      });
}
function close()
{
    
   $('#winEdit').window('close');
}
</script>
</html>
