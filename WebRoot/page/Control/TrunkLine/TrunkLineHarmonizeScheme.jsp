<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<%
	String path = request.getContextPath();
%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
	<head>
		<title></title>
		<link rel="stylesheet" href="../../../jeasyui/thems/gray/easyui.css"
			type="text/css"></link>
		<link rel="stylesheet" href="../../../jeasyui/thems/icon.css"
			type="text/css"></link>
		<link rel="stylesheet" href="../../../CSS/jeasyui.css" type="text/css"></link>
		<link rel="stylesheet" type="text/css"
			href="../../../CSS/PublicUI.css">
		<link rel="stylesheet" href="../../../CSS/Common.css" type="text/css"></link>
		<link rel="stylesheet" type="text/css"
			href="../../../CSS/stylesheets/css3buttons.css">
		<link rel="stylesheet" href="../../../CSS/commanTable.css" type="text/css"></link>
		<link rel="stylesheet" href="../../../CSS/stylesheets/simulation.css" type="text/css"></link>

		<style type="text/css">
			.datagrid-header-inner{
			width:0px;
			clear:both;
			}
		</style>
	</head>
	<body>
	<div style="background:white">
		<div class="contentarea" id="contentarea" style="width:1000px">
			<table cellpadding="0" cellspacing="0" border="0" width="100%">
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
				   <td width="25px" valign="top"></td>
					<td>
					    <a href="javascript:OpenWinOfSchemBorn()" class="button"
							style="width: 100px"><span class="Scheme icon"></span>生成方案</a>
					 	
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
											style="width: 660px; height: 300px"
											data-options="modal:false,closed:true,draggable: false,minimizable:false,maximizable:false,resizable:false,collapsible:false">
											<table id="tbweekScheme1">
											</table>
											<div style="height: 5px"></div>
											<table width="630px" border="0" cellspacing="0"
												cellpadding="0" style="margin-top: 20px">
												<tr>
													<td align="right" style="padding-right: 50px">
														<a href="javascript:SaveData(1)" class="button"
															style="width: 70px"><span class="book icon"></span>保&nbsp;&nbsp;存</a>
														<a href="javascript:close('#w1')" class="button" style="width: 70px" >
														<span class="cross icon"></span>关&nbsp;&nbsp;闭</a>
													</td>
												</tr>
											</table>
										</div>

									</div>
									<div title="周二" style="padding: 20px">
									 <table id="tbweek2">
										</table>
										<div id="w2" class="easyui-window" title="方案设置"
											style="width: 660px; height: 300px"
											data-options="modal:false,closed:true,draggable: false,minimizable:false,maximizable:false,resizable:false,collapsible:false">
											<table id="tbweekScheme2">
											</table>
											<div style="height: 5px"></div>
											<table width="630px" border="0" cellspacing="0"
												cellpadding="0" style="margin-top: 20px">
												<tr>
													<td align="right" style="padding-right: 50px"
														>
														<a href="javascript:SaveData(2)" class="button"
															style="width: 70px"><span class="book icon"></span>保&nbsp;&nbsp;存</a>
														<a href="javascript:close('#w2')" class="button" style="width: 70px" >
														<span class="cross icon"></span>关&nbsp;&nbsp;闭</a>
													</td>
												</tr>
											</table>
										</div>
									</div>
									<div title="周三" style="padding: 20px">
									   <table id="tbweek3">
										</table>
										<div id="w3" class="easyui-window" title="方案设置"
											style="width: 660px; height: 300px"
											data-options="modal:false,closed:true,draggable: false,minimizable:false,maximizable:false,resizable:false,collapsible:false">
											<table id="tbweekScheme3">
											</table>
											<div style="height: 5px"></div>
											<table width="630px" border="0" cellspacing="0"
												cellpadding="0" style="margin-top: 20px">
												<tr>
													<td align="right" style="padding-right: 50px"
														>
														<a href="javascript:SaveData(3)" class="button"	style="width: 70px"><span class="book icon"></span>保&nbsp;&nbsp;存</a>
														<a href="javascript:close('#w3')" class="button" style="width: 70px" >
														<span class="cross icon"></span>关&nbsp;&nbsp;闭</a>

													</td>
												</tr>
											</table>
										</div>
									</div>
									<div title="周四 " style="padding: 20px">
									   <table id="tbweek4">
										</table>
										<div id="w4" class="easyui-window" title="方案设置"
											style="width: 660px; height: 300px"
											data-options="modal:false,closed:true,draggable: false,minimizable:false,maximizable:false,resizable:false,collapsible:false">
											<table id="tbweekScheme4">
											</table>
											<div style="height: 5px"></div>
											<table width="630px" border="0" cellspacing="0"
												cellpadding="0" style="margin-top: 20px">
												<tr>
													<td align="right" style="padding-right: 50px"
														>
														<a href="javascript:SaveData(4)" class="button"	style="width: 70px"><span class="book icon"></span>保&nbsp;&nbsp;存</a>
														<a href="javascript:close('#w4')" class="button" style="width: 70px" >
														<span class="cross icon"></span>关&nbsp;&nbsp;闭</a>

													</td>
												</tr>
											</table>
										</div>
									</div>
									<div title="周五" style="padding: 20px">
									  <table id="tbweek5">
										</table>
										<div id="w5" class="easyui-window" title="方案设置"
											style="width: 660px; height: 300px"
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
															<a href="javascript:close('#w5')" class="button" style="width: 70px" >
														<span class="cross icon"></span>关&nbsp;&nbsp;闭</a>
													</td>
												</tr>
											</table>
										</div>
									</div>
									<div title="周六" style="padding: 20px">
									  <table id="tbweek6">
										</table>
										<div id="w6" class="easyui-window" title="方案设置"
											style="width: 660px; height: 300px"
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
															<a href="javascript:close('#w6')" class="button" style="width: 70px" >
														<span class="cross icon"></span>关&nbsp;&nbsp;闭</a>
													</td>
												</tr>
											</table>
										</div>
									</div>
									<div title="周日" style="padding: 20px">
									    <table id="tbweek7">
										</table>
										<div id="w7" class="easyui-window" title="方案设置"
											style="width: 660px; height: 300px"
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
															<a href="javascript:close('#w7')" class="button" style="width: 70px" >
														<span class="cross icon"></span>关&nbsp;&nbsp;闭</a>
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
			<!--  <table width="100%" border="0" cellspacing="0" cellpadding="0"
				class="botomTable">
				<tr>
					<td class="emptyRowHeight" colspan="5"  style="width:800px"></td>
				</tr>
				<tr>
					<td align="right" style="padding-right: 50px" colspan="5">
						<a class="button"><span class="cog icon"></span>保存</a>
						<a class="button"><span class="cog icon"></span>取消</a>

						<a class="button"><span class="cog icon"></span>读取</a>
						<a class="button"><span class="cog icon"></span>下发</a>
					</td>
				</tr>
			</table>-->
		</div>

	

		<div id="VwinEdit"></div>
		
			<div id="wSchemeCreate" class="easyui-window" title="方案生成"
						style="width: 400px; height: 300px"
						data-options="modal:true,closed:true,draggable: false,minimizable:false,maximizable:false,resizable:false,collapsible:false	">
						<table width="100%" border="0" cellspacing="0" cellpadding="0">
							<tr>
								<td class="emptyRowHeight" colspan="2">
								</td>
							</tr>
							<tr>
							<td width="20px"></td>
							<td width="120px">周期范围:</td>
							<td align="left">
							    <span><input class="easyui-numberspinner" style="width:80px;" id="startPeriod" data-options="min:0,value:30"></input></span>
							    <span>&nbsp;&nbsp;~&nbsp;&nbsp;</span>
							    <span><input class="easyui-numberspinner" style="width:80px;" id="endPeriod" data-options="min:0,value:120"></input></span>
							</td>
            			    </tr>
            			    <tr>
								<td class="emptyRowHeight" colspan="3">
								</td>
							</tr>
							<tr>
							<td width="20px"></td>
							<td width="120px">最小绿灯时间:</td>
							<td align="left">
							    <input class="easyui-numberspinner" style="width:80px;" id="minGreenWaveTime"  data-options="min:0,value:20" ></input>
							</td>
            			    </tr>
            			     <tr>
								<td class="emptyRowHeight" colspan="3">
								</td>
							</tr>
							 <tr>
								<td colspan="3">
								  <table width="350px" border="0" cellspacing="0"
												cellpadding="0" style="margin-top: 20px">
												<tr>
													<td align="right" style="padding-right: 50px">
														<a href="javascript:CreateScheme()" class="button"
															style="width: 50px"><span class="cog icon"></span>生成</a>
													</td>
												</tr>
											</table>
							    </td>
							</tr>
            			 </table>
		
			</div>
	</div>
	</body>
	
	
	<script type="text/javascript" src="../../../js/slide.js"></script>
	<script type="text/javascript" src="../../../jeasyui/jquery.easyui.min.js"></script>
    <script src="../../../js/common.js" type="text/javascript"></script>
    <script type="text/javascript" src="../../../jeasyui/datagrid-scrollview.js"></script>
	<script type="text/javascript">
	
	function close(id)
	{
	$(id).window('close');
	}
	
    //var tbCrossRoad='<table width="820px" border="0" cellspacing="0" cellpadding="0" align="center"><tr>';
    //var tbCrossInfo='<table width="820px" border="0" cellspacing="0" cellpadding="0" align="center"><tr>'; 
    var perioedid="";
    var lineid;
    var navIndex=1;
    var navIndexMax = 1;
   	var offset=6;
   	var SIGID;
   	var ControlSchemeno;
   	
   	var schemeWinIndex;
    $(function(){
            lineid=<%=request.getParameter("cid")%>;
      		initTrunkLineInfo();
      		loadWeekData();
      		loadhoilayData();	
      		loadHolidayDatacomp();
      		BindNextOrLastEvent();
      		 
      });
           function BindNextOrLastEvent()
      {
         $("#navLeft").click(function(){
             if(navIndex>=2)
             {
                navIndex--;
                initTrunkLineInfo();
             }else
             {
                navIndex=1;
                alert("已经是最前面的路口了。");
             }
             
         })
         
         $("#navRight").click(function(){             
             if (navIndex< navIndexMax){
             	navIndex++;
             	initTrunkLineInfo();
             }else{
             	alert("已经是最后面的路口了。");
             }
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
    			    loadSpecialData();
    			    break;
    			 }
    		}    
			});  
      }
       var flagtext='';
      function getdirection(dirflag){
         flagtext=''; 
         if (dirflag=='1')flagtext = '北';
         if (dirflag=='4')flagtext = '东';
         if (dirflag=='7')flagtext = '南';
         if (dirflag=='A')flagtext = '西';
         
      }
	 function initTrunkLineInfo()
	   {
	
	       $.post("coordinationlineperiod!LoadJsonInit.action?LINEID="+lineid+"&page="+navIndex,function(data)
        	{  
        		
        	  if(1==1){
        	     $("#crossroad").empty();
        	     $("#crossinfo").empty();
        
        	     var tbCrossRoad='<table width="800px" border="0" cellspacing="0" cellpadding="0" align="center"><tr>';
  				 var tbCrossInfo='<table width="800px" border="0" cellspacing="0" cellpadding="0" align="center"><tr>'; 
        	     var count=0;
        	     for(var i=0; i<data.coordinationcorss.length;i++)
        	     {
     
        	       navIndexMax = data.coordinationcorss[i].navIndexMax;
        	     
        	       tbCrossRoad+='<td align="left" style="width: 50px"><div class="annunciator"></div></td>';
        	       tbCrossInfo+='<td align="left" style="width: 50px">'
        	       tbCrossInfo+= '<div style="padding-left: 0px;" id="intersection_'+i+'"> 路口:'+data.coordinationcorss[i].crossname+'</div>';
        	       tbCrossInfo+= '<div style="padding-left: 0px;" id="intersection_forward_'+i+'"> 距下一路口距离：'+data.coordinationcorss[i].tonextcrosslength+'</div>';
        	       getdirection(data.coordinationcorss[i].indirection);
        	   
        	       tbCrossInfo+= '<div style="padding-left: 0px;" id="intersection_time_'+i+'">  驶入方向：'+flagtext+'</div>';
        	       getdirection(data.coordinationcorss[i].outdirection);
        	       tbCrossInfo+= '<div style="padding-left: 0px;" id="intersection_time_'+i+'">驶入出方向：'+flagtext+'</div></td>';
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
	  
	   /********周日计划 **********/
	  function prepareweekdata(index)
	  {
	       schemeWinIndex=index;
	      $.post("coordinationlineperiodcontrol!LoadJsonPeriodByWeek.action?LINEID="+lineid+"&dayweek="+index,function(data1)
           {              
                $('#tbweek'+index).datagrid({
						width:640,
						heigth:300,
						fitColumns:true,
						rownumbers:true,
						singleSelect:true,
						columns:[[  
    							{field:'itemid',title:'Item ID',rowspan:2,width:80,hidden:true},  
    							{field:'seq',title:'编号',rowspan:2,width:80}, 
    							{field:'speed',title:'绿波速度',rowspan:2,width:80,editor:{type:'numberbox',options:{precision:2,value:0}}},  
    							{title:'开始时间',colspan:3},{title:'结束时间',colspan:3}
										],[  
    							{field:'starthour',title:'时',width:80,editor:{type:'numberbox',options:{min:0,max:23,value:0}}},  
   							  	{field:'startminute',title:'分',width:80,editor:{type:'numberbox',options:{min:0,max:59,value:0}}},
    							{field:'startsecond',title:'秒', hidden:true,editor:{type:'numberbox',options:{min:0,max:59,value:0}}}, 
    							
    							{field:'endhour',title:'时' ,width:80,editor:{type:'numberbox',options:{min:0,max:23,value:0}}},  
   							    {field:'endminute',title:'分',width:80,editor:{type:'numberbox',options:{min:0,max:59,value:0}}},
    							{field:'endsecond',title:'秒',hidden:true,editor:{type:'numberbox',options:{min:0,max:59,value:0}}},  
    							]],
    				    onClickRow: function(rowIndex, rowData)
    				        {   
    				          
    				            $('#w'+index).window('open');

    				            $.post("coordinationlineperiodcontrol!LoadJsonBusiness.action?LINEID="+lineid+"&periodid="+rowData.itemid,function(data2)
           						{
           						     
    				           		 $('#tbweekScheme'+index).datagrid({
										width:640,
										heigth:200,
										fitColumns:true,
										rownumbers:true,
										singleSelect:true,
										columns:[[  
    											{field:'signalid',title:'signalid',width:80 ,hidden:true},   
    											{field:'signalname',title:'信号机',width:80}, 
    											{field:'basescheno',title:'基础方案编号',width:80,formatter:function(val,row){return '<span>151</span>';}}, 
    											{field:'schemeno',title:'方案编号',width:80,formatter:function(val,row){return '<span style="color:#33F;cursor:pointer">'+val+'</span>'}}
    										]],
    									onClickCell: function(index,field,value){
		                                     if(field=='schemeno')
		                                     {
		                                       
		                                       $('#tbweekScheme'+schemeWinIndex).datagrid('selectRow', index);
		                                       var row = $('#tbweekScheme'+schemeWinIndex).datagrid('getSelected');	                    
		                                       SIGID = row.signalid;		                                       
		                                       ControlSchemeno= row.schemeno;	                                  
		                                       openWin('#samllEdit','相序表查看',1024,300,"../../Control/TrunkLine/prephasetest.jsp?SIGID="+SIGID+"&ControlSchemeno="+ControlSchemeno);
		                                     }
		                                   }
    								 }); 
    								   if(data2.rows!=undefined)
    								  $('#tbweekScheme'+index).datagrid("loadData",data2);
    							 });
    							 perioedid = rowData.itemid;
    				        }
						});
			  
                if(data1.rows!=undefined){
			    	$('#tbweek'+selectIndex).datagrid("loadData",data1);
			    }	

		    });
	  }
	  function SaveData(index)
	   {
	       var tdata = $('#tbweekScheme'+index).datagrid('getData');
	       var jsonObjects ="{'coordinationperiodcontrol':[";
	       for(var i=0;i<tdata.rows.length;i++)
	       {
	         
	         jsonObjects+="{'schemeno':"+tdata.rows[i].schemeno+",";
	         jsonObjects+="'sigid':"+tdata.rows[i].signalid+"},";
	       }
	       jsonObjects=jsonObjects.substring(0,jsonObjects.length-1);
           jsonObjects+="]}";
          // alert(jsonObjects);
            var params = {jsonObjects:jsonObjects};
           if(perioedid!=""){
           $.post("coordinationlineperiodcontrol!Add.action?LINEID="+lineid+"&periodid="+perioedid,params,function(data)
           {perioedid=""});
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
           $.post("coordinationlineperiodcontrol!LoadJsonInitHoliday.action",function(data)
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
	      $.post("coordinationlineperiodcontrol!LoadJsonPeriodByHoliday.action?LINEID="+lineid+"&holidayid="+hoildayid,function(data1)
           {
                $('#tbweek8').datagrid({
						width:720,
						heigth:300,
						fitColumns:true,
						rownumbers:true,
						singleSelect:true,
						columns:[[  
    							{field:'itemid',title:'Item ID',rowspan:2,width:80,hidden:true},  
    							{field:'seq',title:'编号',rowspan:2,width:80}, 
    							{field:'holidayname',title:'假日名称',rowspan:2,width:80}, 
    							{field:'speed',title:'绿波速度',rowspan:2,width:80,editor:{type:'numberbox',options:{precision:2,value:0}}},  
    							{title:'开始时间',colspan:3},{title:'结束时间',colspan:3}
										],[  
    							{field:'starthour',title:'时',width:80,editor:{type:'numberbox',options:{min:0,max:23,value:0}}},  
   							  	{field:'startminute',title:'分',width:80,editor:{type:'numberbox',options:{min:0,max:59,value:0}}},
    							{field:'startsecond',title:'秒', hidden:true,editor:{type:'numberbox',options:{min:0,max:59,value:0}}}, 
    							
    							{field:'endhour',title:'时' ,width:80,editor:{type:'numberbox',options:{min:0,max:23,value:0}}},  
   							    {field:'endminute',title:'分',width:80,editor:{type:'numberbox',options:{min:0,max:59,value:0}}},
    							{field:'endsecond',title:'秒',hidden:true,editor:{type:'numberbox',options:{min:0,max:59,value:0}}},  
    							]],
    				    onClickRow: function(rowIndex, rowData)
    				        {
    				            $('#w').window('open');
    				            $.post("coordinationlineperiodcontrol!LoadJsonBusiness.action?LINEID="+lineid+"&periodid="+rowData.itemid,function(data2)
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
    											{field:'schemeno',title:'方案编号',width:80,formatter:function(val,row){return '<span style="color:#33F;cursor:pointer">'+val+'</span>'}}
    										]],
    									onClickCell: function(index,field,value){
		                                     if(field=='schemeno')
		                                     {
		                                       $('#tbweekScheme8').datagrid('selectRow', index);
		                                       var row = $('#tbweekScheme8').datagrid('getSelected');	                    
		                                       SIGID = row.signalid;
		                                       openWin('#VwinEdit','相序表查看',1024,300,"../../Control/TrunkLine/SchemeView.jsp");
		                                     }
		                                     
		                                   }
    								 }); 
    								  if(data2.rows!=undefined)
    								  $('#tbweekScheme8').datagrid("loadData",data2);
    							 });
    							 perioedid = rowData.itemid;
    				        }
						});
                if(data1.rows!=undefined){
			    	$('#tbweek8').datagrid("loadData",data1);
			    }

		    });
		 
	  	 }
     
       /************特殊时段***********************/
      function loadSpecialData()
      {
	      $.post("coordinationlineperiodcontrol!LoadJsonPeriodBySpecial.action?LINEID="+lineid,function(data1)
           {

                $('#tbsepcial').datagrid({
						width:760,
						heigth:300,
						fitColumns:true,
						rownumbers:true,
						singleSelect:false,
						columns:[[ 
    							{field:'itemid',title:'Item ID',rowspan:2,width:80,hidden:true},  
    							{field:'specialperiodid',title:'specialperiodid',rowspan:2,width:80,hidden:true}, 
    							{field:'month',title:'月份',rowspan:2,width:80},  
    							{field:'day',title:'日期',rowspan:2,width:80},  
    							{field:'speed',title:'绿波速度',rowspan:2,width:80,editor:{type:'numberbox',options:{precision:2,value:0}}}, 
    							{title:'开始时间',colspan:3},{title:'结束时间',colspan:3}
										],[  
    							{field:'starthour',title:'时',width:80},  
   							  	{field:'startminute',title:'分',width:80},
    							{field:'startsecond',title:'秒', hidden:true}, 
    							
    							{field:'endhour',title:'时' ,width:80},  
   							    {field:'endminute',title:'分',width:80},
    							{field:'endsecond',title:'秒',hidden:true},  
    							]],
    				   		 onClickRow: function(rowIndex, rowData){
    				   		     $('#w9').window('open');
    				       		$.post("coordinationlineperiodcontrol!LoadJsonBusiness.action?LINEID="+lineid+"&periodid="+rowData.itemid,function(data2)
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
    											{field:'schemeno',title:'方案编号',width:80,formatter:function(val,row){return '<span style="color:#33F;cursor:pointer">'+val+'</span>'}}
    										]],
    									onClickCell: function(index,field,value){
		                                     if(field=='schemeno')
		                                     {
		                                       $('#tbweekScheme9').datagrid('selectRow', index);
		                                       var row = $('#tbweekScheme9').datagrid('getSelected');	                    
		                                       SIGID = row.signalid;
		                                       openWin('#VwinEdit','相序表查看',1024,300,"../../Control/TrunkLine/SchemeView.jsp");
		                                     }
		                                   }
    								 }); 
    								  if(data2.rows!=undefined)
    								  $('#tbweekScheme9').datagrid("loadData",data2);
    							 });
    						   perioedid = rowData.itemid;
    				        }
						});
            
			    	 if(data1.rows!=undefined){
			    	 	$('#tbsepcial').datagrid("loadData",data1);
			    	 }	

		    });
      }
      function CreateScheme()
      {
	      	 var params = {
				startPeriod : $("#startPeriod").numberspinner('getValue'),
				endPeriod :  $("#endPeriod").numberspinner('getValue'),
				minGreenWaveSpeed :$("#minGreenWaveTime").numberspinner('getValue')
			};
	      	 $.post("coordinationlineperiodcontrol!CreateScheme.action?LINEID="+lineid,params,function()
	           {
	        		 alert('生成方案并修改日计划、调度成功！');
	           });
      }
      function OpenWinOfSchemBorn()
      {
           
           $('#wSchemeCreate').window('open');
      } 
      
    
      
	</script>
</html>
