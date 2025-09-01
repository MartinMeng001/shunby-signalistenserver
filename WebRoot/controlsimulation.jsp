<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>


<%
	String path = request.getContextPath();
	String basePath = request.getScheme() + "://"
			+ request.getServerName() + ":" + request.getServerPort()
			+ path + "/";
%>

<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
	<head>
		<title>路口仿真</title>
		<link rel="stylesheet" href="jeasyui/thems/default/easyui.css"
			type="text/css"></link>
		<link rel="stylesheet" href="jeasyui/thems/icon.css" type="text/css"></link>
		<link rel="stylesheet" href="CSS/jeasyui.css" type="text/css"></link>
		<script type="text/javascript" src="jeasyui/jquery-1.7.2.min.js"></script>
		<script type="text/javascript" src="jeasyui/jquery.easyui.min.js"></script>
		<script type="text/javascript">

	
	function simu(){
		var url = 'controlsimulate!Simulate.action';
		var elblock = '0';
		var edblock = '0';
    	var nlblock = '0';
    	var ndblock = '0';
    	var slblock = '0';
    	var sdblock = '0';
    	var wlblock = '0';
    	var wdblock = '0';
    	
    	var tdata = $('#ttsim').datagrid('getData');
	    ndblock = tdata.rows[0].ck;
	    nlblock = tdata.rows[1].ck;
	    edblock = tdata.rows[2].ck;
	    elblock = tdata.rows[3].ck;
	    sdblock = tdata.rows[4].ck;
	    slblock = tdata.rows[5].ck;
	    wdblock = tdata.rows[6].ck;
	    wlblock = tdata.rows[7].ck;
	   
    	
		var params = {
	  		elblock:elblock,
			edblock:edblock,
	    	nlblock:nlblock,
	    	ndblock:ndblock,
	    	slblock:slblock,
	    	sdblock:sdblock,
	    	wlblock:wlblock,
	    	wdblock:wdblock
		};

		$.post(url, params, function(data) {
			//alert(JSON.stringify(data));
			//alert(data.edlight); 东直行   值 0,1,2分别表示红、绿、黄
			//alert(data.ellight); 东左转
			//alert(data.sdlight);
			//alert(data.sllight);
			//alert(data.wdlight);
			//alert(data.wllight);
			//alert(data.ndlight);
			//alert(data.nllight);
		
		});
	}	

	var mytimerVar;
	function startSimulation(){
	    mytimerVar = setInterval(function(){simu()},3000);		
	}
	function stopSimulation()
	{
		clearInterval(mytimerVar);
	}
	
</script>

	</head>

	<body>
		<div>
		
				<a href="javascript:startSimulation()" class="button" style="width: 70px"><span
				class="cross icon"></span>开启路口仿真</a>
				<a href="javascript:stopSimulation()" class="button" style="width: 70px"><span
				class="cross icon"></span>停止路口仿真</a>
		</div>
		<div>
			<table id="ttsim" style="width: 300px; height: 450px">
			</table>
		</div>
	
	</body>

	<script type="text/javascript">
	var initdata ;                                                   


	function ableFormatter(value){  
        	var s;
      		if(value=='1')
           {
			s ='<img src="../../../Image/Enable32.png" height="24px" width="24px" />';
           }
           else
           {
             	s ='<img src="../../../Image/Disable32_1.png" height="24px" width="24px" />';
           }
           return s;
       }
       
	var lastIndex = 0;
	//定义下来列表数据
	
	$(function() {
	$('#ttsim').datagrid({
				title:'前方堵塞方向',
				width:300,
				height:450,
				singleSelect:true,
				rownumbers: true,
							
				columns:[[
					{
						            	field:'direction',
						            	title:'阻塞方向',
						            	width:120
					},	       
					{
						            	field:'ck',
						            	title:'阻塞',
						            	width:30,
						            	formatter:ableFormatter,  
							            editor:{
							            	type:'checkbox',
							            	options:{
							            		on:'1',
							            		off:'0'
							            	}
							            }
						            }
				]],
				onClickRow : function(rowIndex, rowData) {
					$('#ttsim').treegrid('endEdit', lastIndex);
					$('#ttsim').treegrid('beginEdit', rowIndex);
					lastIndex = rowIndex;
				}
			});
			
	initdata+= '{       ';                                               
	initdata+= ' "total":"8", ';                                                      
	initdata+= ' "rows":[   ';                                                        
	initdata+= ' 	{"direction":"北直行","ck":"0"},';          
	initdata+= ' 	{"direction":"北左转","ck":"0"}, ';         
	initdata+= ' 	{"direction":"东直行","ck":"0"}, ';         
	initdata+= ' 	{"direction":"东左转","ck":"0"}, ';           
	initdata+= ' 	{"direction":"南直行","ck":"0"},  ';           
	initdata+= ' 	{"direction":"南左转","ck":"0"}, ';             
	initdata+= ' 	{"direction":"西直行","ck":"0"},  ';            
	initdata+= ' 	{"direction":"西左转","ck":"0"}  ';           
		 
	initdata+= ' ] } ';     	
	   $('#ttsim').datagrid("loadData", initdata);
	
	

	})
	
	
	
</script>

</html>
