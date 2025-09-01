<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<%
	String path = request.getContextPath();
%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
	<head>
		<title></title>
	<link rel="stylesheet" href="../../../jeasyui/thems/gray/easyui.css" type="text/css"></link>
	<link rel="stylesheet" href="../../../jeasyui/thems/icon.css" type="text/css"></link>
	<link rel="stylesheet" href="../../../CSS/jeasyui.css" type="text/css"></link>
    <link rel="stylesheet" href="../../../CSS/Common.css" type="text/css"></link>
    <link rel="stylesheet" type="text/css"
			href="../../../CSS/PublicUI.css">
	<link rel="stylesheet" type="text/css"
			href="../../../CSS/stylesheets/css3buttons.css">
	<link rel="stylesheet" href="../../../CSS/commanTable.css" type="text/css"></link>
	<link rel="stylesheet" href="../../../CSS/stylesheets/simulation.css" type="text/css"></link>
	<script type="text/javascript" src="../../../js/slide.js"></script>	
    <script src="../../../js/common.js" type="text/javascript"></script>
    <script type="text/javascript" src="../../../jeasyui/datagrid-scrollview.js"></script>
    <script type="text/javascript" src="../../../jeasyui/jquery.easyui.min.js"></script>
    <style type="text/css">
			.datagrid-header-inner{
			width:0px;
			clear:both;
			}
		</style>
	</head>
	<body>
	 <div style="background:white">
		<div class="contentarea" id="contentarea" style="width:1000px;" > 
	
			<table cellpadding="0" cellspacing="0" border="0" width="100%" >
				<tr>
					<td class="emptyRowHeight"></td>
				</tr>
				<tr>
				    <td valign="top"><div class="navLeft" id="navLeft"></div></td>
					<td align="center" class="roadforscheme" valign="top">
					   <table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
						<tr id="crossroad">
						
						</tr>
					  </table>
					</td>
					<td valign="top"><div class="navRight" id="navRight"></div></td>
				</tr>
				<tr>
					<td class="emptyRowHeight"></td>
				</tr>
				<tr>
				    <td width="25px" valign="top"></td>
					<td align="center" valign="top">
					  <table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
						<tr id="crossinfo">
						
						</tr>
					  </table>
					</td>
					<td width="25px" valign="top"></td>
				</tr>
				<tr>
					<td class="emptyRowHeight"></td>
				</tr>
				<tr>
					<td align="center" colspan="3" valign="top">
					 <div id="tttab" class="easyui-tabs" style="width: 900px; height: 320px;">
							<div title="周日调度" style="padding: 5px">
							   	 <div id="tabweek" class="easyui-tabs" style="width: 800; height: 270px;">
									<div title="周一" style="padding: 5px">
										<table id="tbweek1">
										</table>
										<div id="w1" class="easyui-window" title="方案设置"
											style="width: 660px; height: 300px;"
											data-options="modal:false,closed:true,draggable: false,minimizable:false,maximizable:false,resizable:false,collapsible:false">
											<table id="tbweekScheme1">
											</table>
											<div style="height: 5px"></div>
											<table width="630px" border="0" cellspacing="0"
												cellpadding="0" style="margin-top: 20px">
												<tr>
													<td align="right" style="padding-right: 50px">
														<a href="javascript:SaveData(1)" class="button"
															style="width: 50px"><span class="cog icon"></span>保存</a>
													</td>
												</tr>
											</table>
										</div>
									</div>
									<div title="周二" style="padding: 20px">
										 <table id="tbweek2">
										</table>
										<div id="w2" class="easyui-window" title="方案设置"
											style="width: 660px; height: 300px;"
											data-options="modal:false,closed:true,draggable: false,minimizable:false,maximizable:false,resizable:false,collapsible:false">
											<table id="tbweekScheme2">
											</table>
											<div style="height: 5px"></div>
											<table width="630px" border="0" cellspacing="0"
												cellpadding="0" style="margin-top: 20px">
												<tr>
													<td align="right" style="padding-right: 50px">
														<a href="javascript:SaveData(2)" class="button"
															style="width: 50px"><span class="cog icon"></span>保存</a>
													</td>
												</tr>
											</table>
										</div>
									</div>
									<div title="周三" style="padding: 20px">
									   <table id="tbweek3">
										</table>
										<div id="w3" class="easyui-window" title="方案设置"
											style="width: 660px; height: 300px;"
											data-options="modal:false,closed:true,draggable: false,minimizable:false,maximizable:false,resizable:false,collapsible:false">
											<table id="tbweekScheme3">
											</table>
											<div style="height: 5px"></div>
											<table width="630px" border="0" cellspacing="0"
												cellpadding="0" style="margin-top: 20px">
												<tr>
													<td align="right" style="padding-right: 50px"
														>
														<a href="javascript:SaveData(3)" class="button"
															style="width: 50px"><span class="cog icon"></span>保存</a>
													</td>
												</tr>
											</table>
										</div>
									</div>
									<div title="周四 " style="padding: 20px">
									   <table id="tbweek4">
										</table>
										<div id="w4" class="easyui-window" title="方案设置"
											style="width: 660px; height: 300px;"
											data-options="modal:false,closed:true,draggable: false,minimizable:false,maximizable:false,resizable:false,collapsible:false">
											<table id="tbweekScheme4">
											</table>
											<div style="height: 5px"></div>
											<table width="630px" border="0" cellspacing="0"
												cellpadding="0" style="margin-top: 20px">
												<tr>
													<td align="right" style="padding-right: 50px"
														>
														<a href="javascript:SaveData(4)" class="button"
															style="width: 50px"><span class="cog icon"></span>保存</a>
													</td>
												</tr>
											</table>
										</div>
									</div>
									<div title="周五" style="padding: 20px">
									  <table id="tbweek5">
										</table>
										<div id="w5" class="easyui-window" title="方案设置"
											style="width: 660px; height: 300px;"
											data-options="modal:false,closed:true,draggable: false,minimizable:false,maximizable:false,resizable:false,collapsible:false">
											<table id="tbweekScheme5">
											</table>
											<div style="height: 5px"></div>
											<table width="630px" border="0" cellspacing="0"
												cellpadding="0" style="margin-top: 20px">
												<tr>
													<td align="right" style="padding-right: 50px"
														>
														<a href="javascript:SaveData(5)" class="button"
															style="width: 50px"><span class="cog icon"></span>保存</a>
													</td>
												</tr>
											</table>
										</div>
									</div>
									<div title="周六" style="padding: 20px">
									  <table id="tbweek6">
										</table>
										<div id="w6" class="easyui-window" title="方案设置"
											style="width: 660px; height: 300px;"
											data-options="modal:false,closed:true,draggable: false,minimizable:false,maximizable:false,resizable:false,collapsible:false">
											<table id="tbweekScheme6">
											</table>
											<div style="height: 5px"></div>
											<table width="630px" border="0" cellspacing="0"
												cellpadding="0" style="margin-top: 20px">
												<tr>
													<td align="right" style="padding-right: 50px"
														>
														<a href="javascript:SaveData(6)" class="button"
															style="width: 50px"><span class="cog icon"></span>保存</a>
													</td>
												</tr>
											</table>
										</div>
									</div>
									<div title="周日" style="padding: 20px">
									    <table id="tbweek7">
										</table>
										<div id="w7" class="easyui-window" title="方案设置"
											style="width: 660px; height: 300px;"
											data-options="modal:false,closed:true,draggable: false,minimizable:false,maximizable:false,resizable:false,collapsible:false">
											<table id="tbweekScheme7">
											</table>
											<div style="height: 5px"></div>
											<table width="630px" border="0" cellspacing="0"
												cellpadding="0" style="margin-top: 20px">
												<tr>
													<td align="right" style="padding-right: 50px"
														>
														<a href="javascript:SaveData(7)" class="button"
															style="width: 50px"><span class="cog icon"></span>保存</a>
													</td>
												</tr>
											</table>
										</div>
									</div>
								</div>
							</div>
								<div title="节假日调度" style="padding: 20px">
								<div style="width: 85%; text-align: left; padding-left: 40px">
									<span style="margin-left: 5px">节假日：</span>
									<input id="cc" name="holiday" value="请选择">
								</div>
								<div style="height: 5px"></div>
								<table id="tbweek8">
								</table>
                                <div style="height: 5px"></div>
                               <div id="w" class="easyui-window" title="方案设置"
								style="width: 660px; height: 300px"
								data-options="modal:false,closed:true,draggable: false,minimizable:false,maximizable:false,resizable:false,collapsible:false">
								<table id="tbweekScheme8">
								</table>
                                <div style="height: 5px"></div>
								<table width="630px" border="0" cellspacing="0" cellpadding="0"
									style="margin-top: 20px">
									<tr>
										<td align="right" style="padding-right: 50px" id="holidaySave">
											<a href="javascript:SaveData(8)" class="button"
												style="width: 50px"><span class="cog icon"></span>保存</a>
										</td>
									</tr>
								</table>
								</div>
							</div>
								<div title="特殊时段调度" style="padding: 20px">
								
								      <table id="tbsepcial">
										</table>
										<div id="w9" class="easyui-window" title="方案设置"
											style="width: 660px; height: 300px"
											data-options="modal:false,closed:true,draggable: false,minimizable:false,maximizable:false,resizable:false,collapsible:false">
											<table id="tbweekScheme9">
											</table>
											<div style="height: 5px"></div>
											<table width="630px" border="0" cellspacing="0"
												cellpadding="0" style="margin-top: 20px">
												<tr>
													<td align="right" style="padding-right: 50px"
														id="holidaySave">
														<a href="javascript:SaveData(9)" class="button"
															style="width: 50px"><span class="cog icon"></span>保存</a>
													</td>
												</tr>
											</table>
										</div>
								</div>
                          </div>
					</td>
				</tr>
			</table>
			  <table width="100%" border="0" cellspacing="0" cellpadding="0"
				class="botomTable">
				<tr>
					<td class="emptyRowHeight" colspan="5"  style="width:800px"></td>
				</tr>
				<br />
							<br />
	

				<tr>
				   <a href="javascript:WriteRegionScheme()" class="button" style="width: 100px"><span class="Scheme icon"></span>确认协调方案</a>
				 
				</tr>
			</table>
		</div>

		

		<div id="VwinEdit"></div>
		</div>
	</body>
    
	<script type="text/javascript">
     
    var perioedid="";
    var lineid;
    var navIndex=0;
   	var offset=6;
   	var schemeWinIndex;
   	var SIGID='1';
   	var schemes ;
    $(function(){
            lineid=<%=request.getParameter("cid")%>;
      		initTrunkLineInfo();
      	    loadWeekData();
      	   	loadhoilayData();
      	   	loadHolidayDatacomp();
      	   	loadSpecialData();      	 
      	   	
      	   	loadWeekData();
      	   	loadhoilayData();
      	   	loadHolidayDatacomp();
      	   	loadSpecialData();
      	   	
       		BindNextOrLastEvent();
       		GetForselectdata();
      });
      function BindNextOrLastEvent()
      {
         $("#navLeft").click(function(){
             if(navIndex>0)
             {
                navIndex--;
             }else
             {
                navIndex=0;
             }
             initTrunkLineInfo();
         })
         
         $("#navRight").click(function(){

             navIndex++;
             initTrunkLineInfo();
         })
      }
      function loadWeekData()
      {
        $('#tabweek').tabs({     
    			onSelect:function(title,index){ 
    			 selectIndex = index+1;
       			 prepareweekdata(index+1);  
       			 if(index==0)
       			 {
       			   prepareweekdata(index+1); 
       			 }     
    		}    
			});  
      }
      function loadhoilayData()
      {
        $('#tttab').tabs({     
    			onSelect:function(title,index){ 
    			 switch(index)
    			 {
    			    case 0:selectIndex=1;
    			    break;
    			    case 1:selectIndex=8;
    			    $("#holidaySave").hide(); 			    
    			    break;
    			    case 2:selectIndex=9;
    			   
    			    break;
    			 }
    		}    
			});  
      }
	  function initTrunkLineInfo()
	   {
	       $.post("coorregionperiodcontrol!LoadJsonInit.action?REGIONID="+lineid,function(data)
        	{
        	    if(navIndex< data.coordinationarea.length){
        	     $("#crossroad").empty();
        	     $("#crossinfo").empty();
        	     var tbCrossRoad='<table width="820px" border="0" cellspacing="0" cellpadding="0" align="center"><tr>';
   				 var tbCrossInfo='<table width="820px" border="0" cellspacing="0" cellpadding="0" align="center"><tr>';
        	     var count=0;
        	    for(var i=navIndex; i<data.coordinationarea.length;i++)
        	     {            
        	       tbCrossRoad+='<td align="left" style="width: 50px"><div class="annunciator"></div></td>';
        	       tbCrossInfo+='<td align="left" style="width: 50px">'
        	       tbCrossInfo+= '<div style="padding-left: 0px;" id="intersection_'+i+'"> 路口:'+data.coordinationarea[i].crossname+'</div></td>'; 
        	       count++;
        	       if(count==6)
        	       {
        	          break;
        	       }
        	     }
        	      $("#crossroad").append(tbCrossRoad);
        		  $("#crossinfo").append(tbCrossInfo);
        	     }
        	});
        	
	   }
	   
	   
      function GetForselectdata(){
           // alert(SIGID);
      		$.post("Signalscheme!selectAllregioncoorscheme.action",function(data)
	           {   
	             schemes = data.rows;	            
	       }); 	 
	       //alert(schemes);     
      }
      
	  
	   /********周日计划 **********/
	  function prepareweekdata(index)
	  {

	  	  var lastIndex;
	      schemeWinIndex=index;
	      $.post("coorregionperiodcontrol!LoadJsonPeriodByWeek.action?REGIONID="+lineid+"&dayweek="+index,function(data)
           {
                $('#tbweek'+index).datagrid({
						width:560,
						heigth:300,
						fitColumns:true,
						rownumbers:true,
						singleSelect:true,
						columns:[[  
    							{field:'itemid',title:'Item ID',rowspan:2,width:80,hidden:true},  
    							{field:'seq',title:'编号',rowspan:2,width:80,hidden:true}, 
    							{title:'开始时间',colspan:2,width:240},{title:'结束时间',colspan:2,width:240}
										],[  
    							{field:'starthour',title:'时',width:80,editor:{type:'numberbox',options:{min:0,max:23,value:0}}},  
   							  	{field:'startminute',title:'分',width:80,editor:{type:'numberbox',options:{min:0,max:59,value:0}}},
    							{field:'startsecond',title:'秒', width:0,editor:{type:'numberbox',options:{min:0,max:59,value:0}},hidden:true}, 
    							
    							{field:'endhour',title:'时' ,width:80,editor:{type:'numberbox',options:{min:0,max:23,value:0}}},  
   							    {field:'endminute',title:'分',width:80,editor:{type:'numberbox',options:{min:0,max:59,value:0}}},
    							{field:'endsecond',title:'秒',width:0,editor:{type:'numberbox',options:{min:0,max:59,value:0}},hidden:true},  
    							]],
    				    onClickRow: function(rowIndex, rowData)
    				        {
    				        	for (var i = 0;i<10;i++){
    				              $('#w'+index).window('open');
    				             
    				            $.post("coorregionperiodcontrol!LoadJsonBusiness.action?REGIONID="+lineid+"&periodid="+rowData.itemid,function(data)
           						{
    				           		 $('#tbweekScheme'+index).datagrid({
										width:640,
										heigth:200,
										fitColumns:true,
										rownumbers:true,
										singleSelect:true,
										columns:[[  
    											{field:'signalid',title:'signalid',width:80,hidden:true}, 
    											{field:'signalname',title:'信号机',width:80}, 
    											{field:'schemeno',title:'方案编号',width:80,
    											formatter:schemeFormatter,
												editor:{
													type:'combobox',
													options:{
														valueField:'id',
														textField:'name',
														data:schemes
													}
												}
    												
    											}
    											//{field:'basescheno',title:'基础方案编号',width:80,formatter:function(val,row){return '<span>151</span>';}}, 
    											//{field:'schemeno',title:'方案编号',width:80,
    											//	editor:{type:'numberbox',options:{min:201,max:250,value:201}} //内部约定的区域方案号范围
    											//}
    											
    										]],
    										
										
										onBeforeLoad:function(){
												$('#tbweekScheme'+index).datagrid('rejectChanges');
											},

    										
    									onClickRow:function(rowIndex){
											if (lastIndex != rowIndex){
												$('#tbweekScheme'+index).datagrid('endEdit', lastIndex);
												$('#tbweekScheme'+index).datagrid('beginEdit', rowIndex);
											}
											lastIndex = rowIndex;
																				
										}
										/*		,
    									/*onClickCell: function(index,field,value){    									     
		                                     if(field=='schemeno')
		                                     {
		                                       $('#tbweekScheme'+schemeWinIndex).datagrid('selectRow', index);
		                                       var row = $('#tbweekScheme'+schemeWinIndex).datagrid('getSelected');
		                                       SIGID = row.signalid;
		                                       GetForselectdata();
		                                       
		                                       //var row = $('#tbweekScheme'+schemeWinIndex).datagrid('getSelected');
		                                       
		                                       //SIGID = row.signalid;
		                                       //openWin('#VwinEdit','相序表查看',1024,300,"../../Control/TrunkLine/SchemeView.jsp");
		                                     }
		                                   }*/
    								 }); 
    								  $('#tbweekScheme'+index).datagrid("loadData",data);
    							 });
    							 }
    							 perioedid = rowData.itemid;
    				        }
						});
                
			    $('#tbweek'+selectIndex).datagrid("loadData",data);

		    });
	  }
	  
	
    				 
	  function schemeFormatter(value){
	        
			for(var i=0; i<schemes.length; i++){
				if (schemes[i].id == value) return schemes[i].name;
			}
			return value;
		}
	  
	  function SaveData(index)
	   {
	   	   $('#tbweekScheme'+index).datagrid('acceptChanges');
	       var tdata = $('#tbweekScheme'+index).datagrid('getData');
	       var jsonObjects ='{"coorregionperiodcontrol":[';
	
	       for(var i=0;i<tdata.rows.length;i++)
	       {	         
	         if(i>0){
	         	jsonObjects+=',';
	         }
	         jsonObjects+='{"schemeno":"'+tdata.rows[i].schemeno+'",';
	         jsonObjects+='"signalname":"'+tdata.rows[i].signalname+'",';	         
	         jsonObjects+='"sigid":"'+tdata.rows[i].signalid+'"}';
	       }
           jsonObjects+=']}';
         
            var params = {jsonObjects:jsonObjects};
           if(perioedid!=""){
               $.post("coorregionperiodcontrol!Check.action?REGIONID="+lineid+"&periodid="+perioedid,params,function(data){
                  if (data.msg=="")
                  {
	                  $.post("coorregionperiodcontrol!Add.action?REGIONID="+lineid+"&periodid="+perioedid,params,function(data)
			           {   
			           		perioedid="";
			           	});
				        alert("保存成功！");
			      }else{
			            alert(data.msg);
			      }
               
               });
	           
           }else
           {
              alert("请选择时段。");
           }
           
	   }
      /********节假日**********/
      var holidayname;
      var holidayid;
     /* function loadHolidayData()
      {
           $.post("coorregionperiodcontrol!LoadJsonInitHoliday.action",function(data)
        	{
        	    $('#tbholiday').datagrid({
						width:100,
						heigth:500,
						fitColumns:true,
						singleSelect:true,
						columns:[[  
						            {field:'holidayid',title:'ID',width:100,hidden:true}, 
						            {field:'holidayname',title:'假日名称',width:100}
    							]],
    				    onClickRow: function(rowIndex, rowData)
    				        {
    				           holidayname =rowData.holidayname;
    				           holidayid =  rowData.holidayid;
    				           preparehoildaydata(rowData.holidayid);
    				        }
						});
            
			   		 $('#tbholiday').datagrid("loadData",data); 
        	});
      }*/
      function loadHolidayDatacomp()
	  {
	    $('#cc').combobox({  
    		url:'coordinationlineperiod!LoadJsonInitHolidayForCombox.action',  
    		valueField:'holidayid',  
    		textField:'holidayname' ,
    		onSelect: function(rec)
    		{
    		    holidayname =rec.holidayname;
                holidayid = rec.holidayid;
    			preparehoildaydata(rec.holidayid);
    		    $("#holidaySave").show();
    		} 
		});  
	  }
      function preparehoildaydata(hoildayid)
	   {  
	   	  var lastIndex;
	      $.post("coorregionperiodcontrol!LoadJsonPeriodByHoliday.action?REGIONID="+lineid+"&holidayid="+hoildayid,function(data)
           {
                $('#tbweek8').datagrid({
						width:640,
						heigth:300,
						fitColumns:true,
						rownumbers:true,
						singleSelect:true,
						columns:[[  
    							{field:'itemid',title:'Item ID',rowspan:2,width:80,hidden:true},  
    							{field:'seq',title:'编号',rowspan:2,width:80,hidden:true}, 
    							{field:'holidayname',title:'假日名称',rowspan:2,width:80}, 
    							{title:'开始时间',colspan:2},{title:'结束时间',colspan:2}
										],[  
    							{field:'starthour',title:'时',width:80,editor:{type:'numberbox',options:{min:0,max:23,value:0}}},  
   							  	{field:'startminute',title:'分',width:80,editor:{type:'numberbox',options:{min:0,max:59,value:0}}},
    							{field:'startsecond',title:'秒', width:80,editor:{type:'numberbox',options:{min:0,max:59,value:0}},hidden:true}, 
    							
    							{field:'endhour',title:'时' ,width:80,editor:{type:'numberbox',options:{min:0,max:23,value:0}}},  
   							    {field:'endminute',title:'分',width:80,editor:{type:'numberbox',options:{min:0,max:59,value:0}}},
    							{field:'endsecond',title:'秒',width:80,editor:{type:'numberbox',options:{min:0,max:59,value:0}},hidden:true},  
    							]],
    				    onClickRow: function(rowIndex, rowData)
    				        {   
    				            $('#w').window('open');
    				            $.post("coorregionperiodcontrol!LoadJsonBusiness.action?REGIONID="+lineid+"&periodid="+rowData.itemid,function(data)
           						{
    				           		 $('#tbweekScheme8').datagrid({
										width:640,
										heigth:200,
										fitColumns:true,
										rownumbers:true,
										singleSelect:true,
										columns:[[  
    											{field:'signalid',title:'signalid',width:80,hidden:true}, 
    											{field:'signalname',title:'信号机',width:80}, 
    											{field:'basescheno',title:'基础方案编号',width:80,formatter:function(val,row){return '<span>151</span>';}}, 
    											{field:'schemeno',title:'方案编号',width:80,
    											formatter:schemeFormatter,
												editor:{
													type:'combobox',
													options:{
														valueField:'id',
														textField:'name',
														data:schemes
													}
												}
    												
    											}
    											//{field:'schemeno',title:'方案编号',width:80,editor:{type:'numberbox',options:{min:201,max:250,value:201}}}
    										]],
    									onClickRow:function(rowIndex){
											if (lastIndex != rowIndex){
												$('#tbweekScheme8').datagrid('endEdit', lastIndex);
												$('#tbweekScheme8').datagrid('beginEdit', rowIndex);
											}
											lastIndex = rowIndex;
										}
										/*,
    									onClickCell: function(index,field,value){
		                                     if(field=='schemeno')
		                                     {
		                                       $('#tbweekScheme8').datagrid('selectRow', index);
		                                       var row = $('#tbweekScheme8').datagrid('getSelected');	                    
		                                       SIGID = row.signalid;
		                                       //GetForselectdata();
		                                       //openWin('#VwinEdit','相序表查看',1024,300,"../../Control/TrunkLine/SchemeView.jsp");
		                                     }
		                                     
		                                   }*/
    								 }); 
    								  $('#tbweekScheme8').datagrid("loadData",data);
    							 });
    							 perioedid = rowData.itemid;
    				        }
						});
            
			    $('#tbweek8').datagrid("loadData",data);

		    });
		 
	  	 }
     
       /************特殊时段***********************/
      function loadSpecialData()
      {
          var lastIndex;
	      $.post("coorregionperiodcontrol!LoadJsonPeriodBySpecial.action?REGIONID="+lineid,function(data)
           {
             
                $('#tbsepcial').datagrid({
						width:680,
						heigth:300,
						fitColumns:true,
						rownumbers:true,
						singleSelect:false,
						columns:[[ 
    							{field:'itemid',title:'Item ID',rowspan:2,width:80,hidden:true},  
    							{field:'specialperiodid',title:'specialperiodid',rowspan:2,width:80,hidden:true}, 
    							{field:'month',title:'月份',rowspan:2,width:80},  
    							{field:'day',title:'日期',rowspan:2,width:80},  
    							{title:'开始时间',colspan:2},{title:'结束时间',colspan:2}
										],[  
    							{field:'starthour',title:'时',width:80},  
   							  	{field:'startminute',title:'分',width:80},
    							{field:'startsecond',title:'秒', width:80,hidden:true}, 
    							
    							{field:'endhour',title:'时' ,width:80},  
   							    {field:'endminute',title:'分',width:80},
    							{field:'endsecond',title:'秒',width:80,hidden:true},  
    							]],
    				   		 onClickRow: function(rowIndex, rowData){
    				   		    if(rowData.itemid!=""&&rowData.itemid!="0"&&rowData.itemid!="-1"){
    				   		     $('#w9').window('open');
    				       		$.post("coorregionperiodcontrol!LoadJsonBusiness.action?REGIONID="+lineid+"&periodid="+rowData.itemid,function(data)
           						{
    				           		 $('#tbweekScheme9').datagrid({
										width:640,
										heigth:200,
										fitColumns:true,
										rownumbers:true,
										singleSelect:true,
										columns:[[  
    											{field:'signalid',title:'signalid',width:80,hidden:true}, 
    											{field:'signalname',title:'信号机',width:80}, 
    											{field:'basescheno',title:'基础方案编号',width:80,formatter:function(val,row){return '<span>151</span>';}}, 
    											{field:'schemeno',title:'方案编号',width:80,
    											formatter:schemeFormatter,
												editor:{
													type:'combobox',
													options:{
														valueField:'id',
														textField:'name',
														data:schemes
													}
												}
    												//editor:{type:'numberbox',options:{min:201,max:250,value:201}}
    											}
    										]],
    									onClickRow:function(rowIndex){
											if (lastIndex != rowIndex){
												$('#tbweekScheme9').datagrid('endEdit', lastIndex);
												$('#tbweekScheme9').datagrid('beginEdit', rowIndex);
											}
											lastIndex = rowIndex;
										}
										/*,
    									onClickCell: function(index,field,value){
		                                     if(field=='schemeno')
		                                     {
		                                       $('#tbweekScheme9').datagrid('selectRow', index);
		                                       var row = $('#tbweekScheme9').datagrid('getSelected');	                    
		                                       SIGID = row.signalid;
		                                       GetForselectdata();
		                                       //openWin('#VwinEdit','相序表查看',1024,300,"../../Control/TrunkLine/SchemeView.jsp");
		                                     }
		                                   }*/
    								 }); 
    								  $('#tbweekScheme9').datagrid("loadData",data);
    							 });
    						   perioedid = rowData.itemid;
    						   }
    						   else
    						   {
    						      alert("对不起，还没设置方案。");
    						   }
    				        }
						});
            
			    	$('#tbsepcial').datagrid("loadData",data);

		    });
      }
      
      function WriteRegionScheme(){
	      	 $.post("coorregionperiodcontrol!CreateScheme.action?REGIONID="+lineid,function()
	           {
	        		 alert('生成方案并修改日计划、调度成功！');
	           });
      }
	</script>
</html>
