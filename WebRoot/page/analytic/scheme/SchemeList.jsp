<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
	<head>
		<title>控制方案对比</title>
		<meta http-equiv="pragma" content="no-cache">
		<meta http-equiv="cache-control" content="no-cache">
		<meta http-equiv="expires" content="0">
		<meta http-equiv="keywords" content="keyword1,keyword2,keyword3">
		<meta http-equiv="description" content="This is my page">
		<link rel="stylesheet" href="../../../jeasyui/thems/gray/easyui.css"
			type="text/css"></link>
		<link rel="stylesheet" href="../../../jeasyui/thems/icon.css"
			type="text/css"></link>
		<link rel="stylesheet" href="../../../CSS/jeasyui.css" type="text/css"></link>
		<link rel="stylesheet" href="../../../CSS/PublicUI.css"
			type="text/css"></link>
		<link rel="stylesheet" href="../../../CSS/css3buttons.css"
			type="text/css"></link>
		<script type="text/javascript"
			src="../../../jeasyui/jquery-1.7.2.min.js"></script>
		<script type="text/javascript"
			src="../../../jeasyui/jquery.easyui.min.js"></script>
	    <script type="text/javascript" src="../../../js/highcharts/highcharts.js"></script>
	    <script type="text/javascript" src="../../../js/highcharts/exporting.js"></script>
		<script type="text/javascript">
		function enter() {
			$('#winEdit').window( {
				title : '分析',
				width : 300,
				height : 200,
				modal : true,
				shadow : false,
				closable : true				
			});
			$('#winEdit').load('SignalEnter.jsp');
		}
		</script>

		<script type="text/javascript">		
		
		//验证时间格式   onChange="isdatecheck(this.value,this)"
		function isdatecheck(val,thiname)  
		{
			 v = val; 
			 n = thiname;
			 if (val != "")  //如果值不为空
			 {
				var reg = /^([0-1]?[0-9]|2[0-3]):([0-5][0-9]):([0-5][0-9])$/;//时间格式验证
				if (reg.test(val))
				 { 
					 //alert("对的时间!");
					 //return true;
				 }
				else 
				 {
					 alert(val+"为错误的时间!\n请重新输入正确的时间!\n正确的格式：00:00:00");				
					 window.event.returnValue=false;
					 n.focus();
					 n.select();				
				 }
			 }
		} 
		
		//开始时间和结束时间比较大小
		function datecompare(id1,id2,obj)
		{			
			var datevalue1=document.getElementById(id1).value;
			var datevalue2=document.getElementById(id2).value;
			//alert("id1-1="+beginTi);
			if (datevalue1 != "" && datevalue2 != "")//如果开始时间和终止时间均不为空，才进行时间比较
			{	 
				if (datevalue1>=datevalue2)
				{
					alert(" 请检查您输入的时间：\n 终止时间先于或等于开始时间"); 
					window.event.returnValue=false;  
					obj.focus();
					obj.select();
					return false;
				}
				return true;
			}		 
		}
		
		
		function loadData(){
			$('#selScheme').combobox({
				url:'combobox_data.json',
				valueField:'id',
				textField:'text'
			});
		}
		function setValue(){
			$('#selScheme').combobox('setValue','CO');
		}
		function getValue(){
			var val = $('#selScheme').combobox('getValue');
			alert(val);
		}
		
		
		var j=0;
		function addAnalytic()
		{
			//添加列表部分
			addAnalyticRow();
			//添加图表部分
			addChartDiv();
			
			j++;	
		}	
	
		 function addAnalyticRow(){ 
			$('#tbAnalyticList tr:last').after(				
				"<tr><td>"+
					"测试数据，这里应该是分析后的数据"+j+
				"</td>"+
				"<td >"+
					"<a id="+j+" href='javascript:checkListDel("+j+")' class='negative button'><span	class='cross icon'></span> </a>"+
				"</td></tr>"							
			);
       	} 		
       	
		function addChartDiv(){		
			var newDiv= document.createElement('div');
			newDiv.id="wholeDiv"+j; 
			newDiv.width="310px"; 
			newDiv.height="287px"; 														
			newDiv.style.styleFloat="left"; //在IE下代码			
			//newDiv.style.cssFloat="left";//在Firefox代码			
			newDiv.style.border="1px solid #D3D3D3";								
			newDiv.style.backgroundColor="#f2f2f2";	
			newDiv.style.margin="8px"; 	
			newDiv.style.marginRight="20px";
			
			var topDiv= document.createElement('div');
			topDiv.style.margin="4px";
			topDiv.innerHTML = "<table border='0' cellspacing='0' cellpadding='0' width='100%'><tr>"+
									"<td style='width:80px;'>控制方案对比"+j+"</td>"+
									"<td style='text-align:right;'>"+
										"<input height='20' width='20' type='image' id="+j+" alt='关闭' src='../../../Image/left.png' onclick='checkChartDel(this)'></td></tr></table>";	
			newDiv.appendChild(topDiv);
			
			var contentDiv= document.createElement('div');
			contentDiv.width="300px"; 
			contentDiv.height="260px"; 							
			contentDiv.style.border="1px solid #D3D3D3";								
			contentDiv.style.backgroundColor="#FFFFFF"; 	
			contentDiv.style.margin="4px";			
			addChart(contentDiv);
			newDiv.appendChild(contentDiv);
			
			document.getElementById('container').appendChild(newDiv);				
		}
			
		function checkChartDel(obj)
		{    			
			//删除列表部分
			var tbList=document.getElementById('tbAnalyticList');					
			for(var j=0;j<tbList.rows.length;j++){
				if(obj.id==tbList.rows[j].id){
					tbAnalyticList.deleteRow(j);
				}
			}
			//删除图表部分  
			var wholeDiv=obj.parentNode.parentNode.parentNode.parentNode.parentNode.parentNode;
			//                     td       tr       tbody      table     topDiv      newDiv 
			document.getElementById('container').removeChild(wholeDiv);
		}
		
		function checkListDel(index)
		{    			
			//删除列表部分
			var tbList=document.getElementById('tbAnalyticList');					
			for(var j=0;j<tbList.rows.length;j++){
				if(index==tbList.rows[j].id){
					tbAnalyticList.deleteRow(j);
				}
			}
			
			//删除图表部分document.getElementById(v).childNodes  
			for(var i=0;i<document.getElementById('container').childNodes.length;i++){
				if(index==document.getElementById('container').childNodes[i].id.substr(8)){
					var chartDiv=document.getElementById('wholeDiv'+index);
					document.getElementById('container').removeChild(chartDiv);
				}
			}
		}
  		
		</script>
		<script type="text/javascript">
	        function addChart(divID) {
			    var chart;
			    $(document).ready(function() {
			        chart = new Highcharts.Chart({
			            chart: {
			                renderTo: divID,
			                type: 'column',//'line',//'pie'
			                marginRight: 8,
			                marginBottom: 5,
			                width:300,
			                height:260
			            },
			            title: {
			                text: 'Monthly Average Temperature',
			                x: -20 //center
			            },
			            subtitle: {
			                text: 'Source: WorldClimate.com',
			                x: -20
			            },
			            xAxis: {
			                categories: ['Jan', 'Feb', 'Mar', 'Apr', 'May', 'Jun',
			                    'Jul', 'Aug', 'Sep', 'Oct', 'Nov', 'Dec']
			            },
			            yAxis: {
			                title: {
			                    text: 'Temperature (°C)'
			                },
			                plotLines: [{
			                    value: 0,
			                    width: 1,
			                    color: '#808080'
			                }]
			            },
			            tooltip: {
			                formatter: function() {
			                        return '<b>'+ this.series.name +'</b><br/>'+
			                        this.x +': '+ this.y +'°C';
			                }
			            },
			            legend: {
			                layout: 'vertical',
			                align: 'right',
			                verticalAlign: 'top',
			                x: -10,
			                y: 100,
			                borderWidth: 0
			            },
			            series: [{
			                name: 'Tokyo',
			                data: [7.0, 18.2, 20.5, 25.2, 26.5, 18.3, 13.9, 9.6]
			            }, {
			                name: 'New York',
			                data: [-0.2, 11.3, 22.0, 24.8, 24.1, 14.1, 8.6, 2.5]
			            }, {
			                name: 'London',
			                data: [3.9, 4.2, 5.7, 17.0, 16.6, 14.2, 6.6, 4.8]
			            }]
			        });
			    });		    
			}	       
	    </script>
	</head>
	<body>
		<div class="contentarea">
			<div class="toptitlearea">
				&nbsp;&nbsp;分析统计-->控制方案对比
			</div>
			<table cellpadding="0" cellspacing="0" border="0" class="listtable">
				<tr>
					<td class="workspace">
						<div id="container" style="width:100%;height:100%;">
    						<!-- <div style="width:310px;height:287px;background-color: #f2f2f2;border:1px solid #D3D3D3;">	
								<div style="margin:4px;">
									<table border="0" cellspacing="0" cellpadding="0" width="100%">
									<tr>
										<td style="width:80px;">控制方案对比"+j+"</td>
										<td style="text-align:right;">
											<input height="20" width="20" type="image" id="+j+" alt="关闭" src="../../../Image/left.png" onclick="delAnalytic(this)">
										</td>
									</tr>
								</table>	
								</div>		
								<div style="width:300px;height:260px;margin:4px;border:1px solid #D3D3D3;background-color:#FFFFFF; ">
									柱状图
								</div>
							</div> -->
    					</div>
					</td>
					<td class="operatelistarea">
						<div class="operatetitle">
							&nbsp;&nbsp;分析条件
						</div>
						<div class="operatebutton">
							<div>
								选择路口
								<br />
								<select name="selCrossing" id="selCrossing" style="width: 80px">
									<option value="路口1">
										路口1
									</option>
									<option value="路口2">
										路口2
									</option>
									<option value="路口3">
										路口3
									</option>
								</select>
							</div>
							<br />
							<div>
								选择时段
								<br />
								<input type="text" name="beginT" maxlength="8" size="8"
									value="00:00:00"
									onchange="isdatecheck(this.value,this);datecompare(this.property,'endT',this)"
									onclick="this.select()" />
								-
								<input type="text" name="endT" maxlength="8" size="8"
									value="00:00:00"
									onchange="isdatecheck(this.value,this);datecompare('beginT',this.property,this)"
									onclick="this.select()" />
							</div>
							<br />
							<div>
								对比方案
								<br />																
								<select name="selScheme" class="easyui-combobox" id="selScheme" style="width: 200px" data-options="required:true,multiple:true">
								<option value="方案1">方案1</option>
								<option value="方案2">方案2</option>
								<option value="方案3">方案3</option>
								<option value="方案4">方案4</option>
								<option value="方案5">方案5</option>
								</select>								
								
							</div>
							<br />
							<a href="javascript:addAnalytic()" class="button"><span
								class="plus icon"></span>分&nbsp;&nbsp;析</a>
						</div>
						<div class="operatetitle">
							&nbsp;&nbsp;分析历史
						</div>
						<div class="operatelist">
							<table cellpadding="0" cellspacing="0" border="0" width="100%"
								id="tbAnalyticList" class="operatelisttable">
								<tr style="display:none"><td></td><td style="width:30px"></td></tr>
							</table>
						</div>
					</td>
				</tr>
			</table>
		</div>
		<div id="winEdit">
		</div>
	</body>
</html>