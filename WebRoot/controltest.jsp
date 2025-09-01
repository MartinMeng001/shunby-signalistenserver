<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<%
String path = request.getContextPath();
String basePath = request.getScheme()+"://"+request.getServerName()+":"+request.getServerPort()+path+"/";
%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
  <head>
   <link rel="stylesheet" href="jeasyui/thems/default/easyui.css"
			type="text/css"></link>
	<link rel="stylesheet" href="jeasyui/thems/icon.css" type="text/css"></link>
	<link rel="stylesheet" href="CSS/jeasyui.css" type="text/css"></link>
	<script type="text/javascript" src="jeasyui/jquery-1.7.2.min.js"></script>
	<script type="text/javascript" src="jeasyui/jquery.easyui.min.js"></script>
	<script src="js/jquerydatagridheader.js.js" type="text/javascript"></script>
	<script type="text/javascript">
		$(function() 
		{
		  	/*signalTime();
		  	signalTemperate();
		  	signalStatus();
		  	signalUe();
		  	signalCycle();
		  	getshemeno();
		  	getChannel();*/
		  	
		  	CreateTable();
		  	LoadList();
		}
	);
	
	
	//读取当前信号机时间
	function signalTime(){
		var url = 'communication!ReadSignalCurrentTime.action?SIGID=3';
        $.post(url,function (data) {
            $("#time").val(JSON.stringify(data.Interval))

        });
	}
	
	//读取当前信号机温度
	function signalTemperate(){
		var url = 'communication!ReadSignalTemperature.action?SIGID=3';
        $.post(url,function (data) {
            $("#temperate").val(JSON.stringify(data.temperature))

        });
	}
	
	//读取当前信号机状态
	function signalStatus(){
		var url = 'communication!ReadSignalStatus.action?SIGID=3';
        $.post(url,function (data) {
            $("#status").val(JSON.stringify(data.status))

        });
	}
	
    //读取电压
	function signalUe(){
		var url = 'communication!ReadSignalVoltage.action?SIGID=3';
        $.post(url,function (data) {
            $("#Ue").val(JSON.stringify(data.value))

        });
	}
	

	
	  //读取当前周期
	function signalCycle(){
			var url = 'communication!ReadDetectors.action?SIGID=3';
        $.post(url,function (data) {
            $("#cycle").val(JSON.stringify(data.cycle))

        });
	}
	
    //读取方案号
	function getshemeno(){
		var url = 'communication!ReadSignalCurrentInfo.action?SIGID=3';
        $.post(url,function (data) {
            $("#schemeno").val(JSON.stringify(data.schemeno))

        });
	}
	
	//根据控制模式、方案号、相位号得到相位的放行通道
	function getChannel()
	{
	
	  /*
	   $.post("communication!ReadSignalPhaseStatus.action?SIGID=3",function(data)
	           {   
	            $('#tbchannel').datagrid({
						width:260,
						height:350,
						fitColumns:true,
						rownumbers:false,
						singleSelect:true,
						columns:[[  
						            {field:'direction',title:'方向',width:100}, 
						            {field:'light',title:'灯',width:100}        								
    							]]				
						});
            
			  		$('#tbchannel').datagrid("loadData",data);           
	           
	           });   */
	           var url="communication!ReadSignalPhaseStatus.action?SIGID=3";
	           var controlmode="1";
				var schemeno="3833";
				var phaseno="111";
				 
				 var postPbjects = '{ "controlmode":"'+controlmode+'","schemeno":"'+schemeno+'","phaseno":"'+phaseno+'"}';
				 var postparams = { 
				 		jsonObjects : postPbjects
				 	};
				 $.post(url,postparams,function(data){   
				    alert(data.rows.length)
				 });     
	}
	
	
	function LoadList() {
            	$.post("Stagetable!LoadJsonBusiness.action?STAGETABLEID=951",
					function (data) {					   
				    	$('#PhaseEdittt').datagrid("loadData", data);
				});	
        }
        
        
                function CreateTable() {

					            $('#PhaseEdittt').datagrid({
					                height: 465,
					                width: 818,
					                fitColumns: true,
					                rownumbers: false,
					                columns: [[
					                {
					                    field: 'stageid',
					                    title: 'stageid',
					                    width: 50,
					                    hidden: true
					                }, {
					                    field: 'phaseno',
					                    title: '相位号',
					                    width: 100
					                   
					                }, {
					                    field: 'phasename',
					                    title: '相位名称',
					                    width: 100
					                },  {
					                    field: 'nlight',
					                    title: 'nlight',
					                    width: 100
					                }, {
					                    field: 'elight',
					                    title: 'elight',
					                    width: 100
					                }, {
					                    field: 'slight',
					                    title: 'slight',
					                    width: 100
					                },
									{
									    field: 'wlight',
									    title: 'wlight',
									    width: 100
									}
								]]
					            });
					            
            
            
        }
        
        
	</script>

  </head>
  
  <body>
 时间<input type="text" id="time" /><br/>
 温度 <input type="text" id="temperate" /><br/>
 状态 <input type="text" id="status" /><br/>
 电压<input type="text" id="Ue" /><br/>
检测器<input type="text" id="Detector" /><br/>
 方案编号<input type="text" id="schemeno" /><br/>
 当前周期<input type="text" id="cycle" /><br/>
 放行通道:<table id="tbchannel"></table>
 
 XXXXXXXXXXXXXXXXXXX
 <table id="PhaseEdittt" style="width: 720px; height: 480px">
   				</table>
  </body>
</html>
