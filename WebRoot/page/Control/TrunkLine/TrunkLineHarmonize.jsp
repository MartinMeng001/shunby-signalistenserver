<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<%
	String path = request.getContextPath();
%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
	<head>
		<title></title><link rel="stylesheet" href="../../../jeasyui/thems/gray/easyui.css"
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
			<table cellpadding="0" cellspacing="0" border="0"  width="100%">
				<tr>
					<td class="emptyRowHeight" colspan="3"></td>
				</tr>
				<tr>
				    <td valign="top"><div class="navLeft" id="navLeft"></div></td>
					<td align="center" class="road" valign="top">
					   <table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
						<tr id="crossroad">
						
						</tr>
					  </table>
					</td>
					<td valign="top"><div class="navRight" id="navRight"></div></td>
				</tr>
				<tr>
					<td class="emptyRowHeight" colspan="3"></td>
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
					<td class="emptyRowHeight" colspan="3"></td>
				</tr>
				<tr>
					<td align="center" colspan="3" valign="top">
					 <div id="tttab" class="easyui-tabs" style="width: 900px; height: 320px;">
							<div title="周日调度" style="padding: 5px">
							   	 <div id="tabweek" class="easyui-tabs" style="width: 800; height: 270px;">
									<div title="周一" style="padding: 5px">
										<table id="tbweek1">
										</table>
										<table width="650px" border="0" cellspacing="0"
											cellpadding="0" style="margin-top: 20px">
											<tr>
												<td align="right" style="padding-right: 50px">
													<a href="javascript:SaveWeekData(1)" class="button"
														style="width: 70px"><span class="book icon"></span>保&nbsp;&nbsp;存</a>
												</td>
											</tr>
										</table>

									</div>
									<div title="周二" style="padding: 20px">
									  <table id="tbweek2" style="width:300px;">
									 </table>
									 <table width="650px" border="0" cellspacing="0"
											cellpadding="0" style="margin-top: 20px">

											<tr>
												<td align="right" style="padding-right: 50px">
													<a href="javascript:SaveWeekData(2)" class="button"
														style="width: 70px"><span class="book icon"></span>保&nbsp;&nbsp;存</a>
												</td>
											</tr>
										</table>
									</div>
									<div title="周三" style="padding: 20px">
									  <table id="tbweek3" style="width:300px;">
									 </table>
									 <table width="650px" border="0" cellspacing="0"
											cellpadding="0" style="margin-top: 20px">

											<tr>
												<td align="right" style="padding-right: 50px">
													<a href="javascript:SaveWeekData(3)" class="button"
														style="width: 70px"><span class="book icon"></span>保&nbsp;&nbsp;存</a>
												</td>
											</tr>
										</table>
									</div>
									<div title="周四 " style="padding: 20px">
									  <table id="tbweek4" style="width:300px;">
									 </table>
									 <table width="650px" border="0" cellspacing="0"
											cellpadding="0" style="margin-top: 20px">

											<tr>
												<td align="right" style="padding-right: 50px">
													<a href="javascript:SaveWeekData(4)" class="button"
														style="width: 70px"><span class="book icon"></span>保&nbsp;&nbsp;存</a>
												</td>
											</tr>
										</table>
									</div>
									<div title="周五" style="padding: 20px">
									  <table id="tbweek5" style="width:300px;">
									 </table>
									 <table width="650px" border="0" cellspacing="0"
											cellpadding="0" style="margin-top: 20px">

											<tr>
												<td align="right" style="padding-right: 50px">
													<a href="javascript:SaveWeekData(5)" class="button"
														style="width: 70px"><span class="book icon"></span>保&nbsp;&nbsp;存</a>
												</td>
											</tr>
										</table>
									</div>
									<div title="周六" style="padding: 20px">
									  <table id="tbweek6" style="width:300px;">
									 </table>
									 <table width="650px" border="0" cellspacing="0"
											cellpadding="0" style="margin-top: 20px">

											<tr>
												<td align="right" style="padding-right: 50px">
													<a href="javascript:SaveWeekData(6)" class="button"
														style="width: 70px"><span class="book icon"></span>保&nbsp;&nbsp;存</a>
												</td>
											</tr>
										</table>
									</div>
									<div title="周日" style="padding: 20px">
									  <table id="tbweek7" style="width:300px;">
									 </table>
									 <table width="650px" border="0" cellspacing="0"
											cellpadding="0" style="margin-top: 20px">

											<tr>
												<td align="right" style="padding-right: 50px">
													<a href="javascript:SaveWeekData(7)" class="button"
														style="width: 70px"><span class="book icon"></span>保&nbsp;&nbsp;存</a>
												</td>
											</tr>
										</table>
									</div>
								</div>
							</div>
								<div title="节假日调度" style="padding: 20px">
								     <div style="width:85%;text-align:left;padding-left:40px"><span style="margin-left: 5px">节假日：</span><input id="cc" name="holiday" value="请选择" width="120px"></div>  
								     <div style="height:5px"></div>
								     <table id="tbweek8" style="width:300px;">
									 </table>
									 <table width="650px" border="0" cellspacing="0"
											cellpadding="0" style="margin-top: 20px">
											<tr>
												<td align="right" style="padding-right: 50px" id="holidaySave">
													<a href="javascript:SaveHolidayData()" class="button"
														style="width: 70px"><span class="book icon"></span>保&nbsp;&nbsp;存</a>
												</td>
											</tr>
										</table>
								</div>
								<div title="特殊时段调度" style="padding: 20px">
								  <table id="tbsepcial" style="width:300px;">
									 </table>
									 <table width="650px" border="0" cellspacing="0"
											cellpadding="0" style="margin-top: 20px">

											<tr>
												<td align="right" style="padding-right: 50px">
													<a href="javascript:SaveSpecialPeriod()" class="button"
														style="width: 70px"><span class="book icon"></span>保&nbsp;&nbsp;存</a>
												</td>
											</tr>
										</table>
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
		</div>
	</body>
	
	<script type="text/javascript" src="../../../jeasyui/jquery-1.7.2.min.js"></script>
	<script type="text/javascript" src="../../../js/slide.js"></script>
	<script type="text/javascript" src="../../../jeasyui/jquery.easyui.min.js"></script>
    <script src="../../../js/common.js" type="text/javascript"></script>
    <script type="text/javascript" src="../../../jeasyui/datagrid-scrollview.js"></script>
	<script type="text/javascript">
   
    var week1dekdata="0";
    var week2dekdata="0";
    var week3dekdata="0";
    var week4dekdata="0";
    var week5dekdata="0";
    var week6dekdata="0";
    var week7dekdata="0";
    
    var week8dekdata="0";
    
   	var lastIndex=0;
   	var selectIndex=0;
   	var lineid;
   	var navIndex=1;
   	var navIndexMax = 1;
   	var offset=6;
    $(function(){
            lineid=<%=request.getParameter("cid")%>;
            $("#holidaySave").hide();
      		initTrunkLineInfo();
      		loadWeekData();
      		loadhoilayData();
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
    			   // loadHolidayData();
    			    loadHolidayDatacomp();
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
      var page = 1;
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
	   function SaveWeekData(weekday)
	   {
	       var tdata = $('#tbweek'+weekday).datagrid('getData');
	       var jsonObjects ="{'coordinationperiod':[";
	       var index;
	       for(var i=0;i<tdata.rows.length;i++)
	       {	       
	           index=i+1;
	           tdata.rows[i].startsecond="00";
	           tdata.rows[i].endsecond="00";
	           if (parseInt(tdata.rows[i].starthour)>parseInt(tdata.rows[i].endhour)){
	           		alert("第"+index+"行开始时间不能大于结束时间！");
	           		return;
	            	}else if (tdata.rows[i].starthour==tdata.rows[i].endhour){
	           		if (parseInt(tdata.rows[i].startminute)>parseInt(tdata.rows[i].endminute)){
	           			alert("第"+index+"行开始时间不能大于结束时间！");
	           			return;
	           		}/*else if (parseInt(tdata.rows[i].startminute)==parseInt(tdata.rows[i].endminute)){
	           			if (parseInt(tdata.rows[i].startsecond)>parseInt(tdata.rows[i].endsecond)){
		           			alert("第"+index+"行开始时间不能大于结束时间！");
		           			return;
		           		}
	           		}*/
	           		}
	           		
	       	if(i>0){jsonObjects+=",";
	       		if (tdata.rows[i].starthour<tdata.rows[i-1].endhour){
	           			alert("第"+index+"行时间不能小于之前时间！");
	           			return;
	           		}else if (tdata.rows[i].starthour==tdata.rows[i-1].endhour){
	           			if (tdata.rows[i].startminute<tdata.rows[i-1].endminute){
	           				alert("第"+index+"行时间不能小于之前时间！");
	           				return;
	           			}/*else if (tdata.rows[i].startminute==tdata.rows[i-1].endminute){
	           				if (tdata.rows[i].startsecond<tdata.rows[i-1].endsecond){
		           				alert("第"+index+"行时间不能小于之前时间！");
		           				return;
		           			}
	           			}*/
	           		}
	       	}
	         var itemid="flag";
	         if(typeof(tdata.rows[i].itemid)=="undefined")
	         { jsonObjects+="{'itemid':'',";}
	         else
	         { 
	         jsonObjects+="{'itemid':"+tdata.rows[i].itemid+",";};
	         jsonObjects+="'seq':"+i+",";
	         jsonObjects+="'starthour':"+tdata.rows[i].starthour+",";
	         jsonObjects+="'startminute':"+tdata.rows[i].startminute+",";
	         jsonObjects+="'startsecond':"+tdata.rows[i].startsecond+",";
	         jsonObjects+="'endhour':"+tdata.rows[i].endhour+",";
	         jsonObjects+="'endminute':"+tdata.rows[i].endminute+",";
	         jsonObjects+="'endsecond':"+tdata.rows[i].endsecond+",";
	         jsonObjects+="'speed':"+tdata.rows[i].speed+"}";
	       }

           jsonObjects+="]}";
            var ddekdata="";
           switch (weekday){
							        case 1:ddekdata=week1dekdata; break;
							        case 2:ddekdata=week2dekdata; break;
							        case 3:ddekdata=week3dekdata ; break;
							        case 5:ddekdata=week5dekdata ; break;
							        case 6:ddekdata=week6dekdata ; break;
							        case 7:ddekdata=week7dekdata ; break;
							        case 8:ddekdata=week8dekdata ; break;
							    
							    }
							    
            var params = {jsonObjects:jsonObjects, delitemids:ddekdata};
           $.post("coordinationlineperiod!SaveWeekperiod.action?LINEID="+lineid+"&week="+weekday,params,function(data)
           {
               alert("保存干线协调时段");
           
           });
           switch (weekday){
							        case 1:week1dekdata = "0"; break;
							        case 2:week2dekdata = "0"; break;
							        case 3:week3dekdata = "0"; break;
							        case 5:week5dekdata = "0"; break;
							        case 6:week6dekdata = "0"; break;
							        case 7:week7dekdata = "0"; break;
							        case 8:week8dekdata = "0"; break;
							    
							    }
	   }
	   function prepareweekdata(index)
	   {  
	      resetValues();
	      $.post("coordinationlineperiod!LoadJsonPeriodByWeek.action?LINEID="+lineid+"&dayweek="+index,function(data)
           {
                $('#tbweek'+index).datagrid({
						width:640,
						heigth:500,
						fitColumns:true,
						rownumbers:true,
						singleSelect:true,
						columns:[[  
    							{field:'itemid',title:'Item ID',rowspan:2,width:80,hidden:true},  
    							{field:'seq',title:'编号',rowspan:2,width:80,hidden:true}, 
    							{field:'speed',title:'绿波速度',rowspan:2,width:80,editor:{type:'numberbox',options:{precision:2,value:0}}},  
    							{title:'开始时间',colspan:2},{title:'结束时间',colspan:2}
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
    				            if (lastIndex != rowIndex){
								$('#tbweek'+selectIndex).datagrid('endEdit', lastIndex);
								$('#tbweek'+selectIndex).datagrid('beginEdit', rowIndex);
							}
							lastIndex = rowIndex;
    				        },
    				    toolbar: [{
								  iconCls: 'icon-add',
								  handler: function(){insertrow();}
								},'-',{
						      	 iconCls: 'icon-remove',
							  	 handler: function(){remove();}
							   },'-',{
						      	 iconCls: 'icon-save',
							  	 handler: function(){accept();}
							   },'-',{
						      	 iconCls: 'icon-undo',
							  	 handler: function(){reject();}
							   }
							    ,'-',
						{
				text:'上移',
				iconCls:'layout-button-up',
				handler:function(){
				  var row = $('#tbweek'+selectIndex).datagrid('getSelected');
				  var rowRows=$('#tbweek'+selectIndex).datagrid('getRows');
					if (row){
							flag=1;
							var index = $('#tbweek'+selectIndex).datagrid('getRowIndex', row);
							if (index!=0){
							
							/******************************/						
							if (parseInt(row.starthour)>parseInt(rowRows[index-1].endhour)){
		           			alert("不允许上移，结束时间不能大于下一行的开始时间！");
		           			return;
			           		}else if (row.starthour==rowRows[index-1].endhour){
			           			if (parseInt(row.startminute)>parseInt(rowRows[index-1].endminute)){
			           				alert("不允许上移，结束时间不能大于下一行的开始时间！");
			           				return;
			           			}/*else if (row.startminute==rowRows[index-1].endminute){
			           				if (parseInt(row.startsecond)>parseInt(rowRows[index-1].endsecond)){
				           				alert("不允许上移，结束时间不能大于下一行的开始时间！");
				           				return;
				           			}
			           			}*/
			           		}
		           		  /******************************/
							delindex = index+1;
							index=index-1;
							$('#tbweek'+selectIndex).datagrid('insertRow',
							{
								index: index,	// index start with 0
								row: {
									itemid:row.itemid,
									seq:row.seq,
									speed:row.speed,
									starthour:row.starthour,
									startminute:row.startminute,
									startsecond:row.startsecond,
									endhour:row.endhour,
									endminute:row.endminute,
									endsecond:row.endsecond
								}
							});
							lastIndex = index;
							$('#tbweek'+selectIndex).datagrid('deleteRow', delindex);
							$('#tbweek'+selectIndex).datagrid('selectRow',index);						
						}
						else{
							alert('第一行不允许上移！');
						}
					}				
				}
			},'-',{
				text:'下移',
				iconCls:'layout-button-down',
				handler:function(){
					var row = $('#tbweek'+selectIndex).datagrid('getSelected');
					if (row){
						var index = $('#tbweek'+selectIndex).datagrid('getRowIndex', row);
						var rows=$('#tbweek'+selectIndex).datagrid('getData');
						var rowRows=$('#tbweek'+selectIndex).datagrid('getRows');
						if (index!=rows.total-1){
						/******************************/
						
						if (parseInt(row.starthour)<parseInt(rowRows[index+1].endhour)){
	           			alert("不允许下移，开始时间不能小于下一行的结束时间！");
	           			return;
		           		}else if (row.starthour==rowRows[index+1].endhour){
		           			if (parseInt(row.startminute)<parseInt(rowRows[index+1].endminute)){
		           				alert("不允许下移，开始时间不能小于下一行的结束时间！");
		           				return;
		           			}/*else if (row.startminute==rowRows[index+1].endminute){
		           				if (parseInt(row.startsecond)<parseInt(rowRows[index+1].endsecond)){
			           				alert("不允许下移，开始时间不能小于下一行的结束时间！");
			           				return;
			           			}
		           			}*/
		           		}
						
						/*****************************/
							delindex = index;
							index=index+2;
							$('#tbweek'+selectIndex).datagrid('insertRow',
							{
								index: index,	// index start with 0
								row: {
									itemid:row.itemid,
									seq:row.seq,
									speed:row.speed,
									starthour:row.starthour,
									startminute:row.startminute,
									startsecond:row.startsecond,
									endhour:row.endhour,
									endminute:row.endminute,
									endsecond:row.endsecond
								}
							});
							lastIndex = index;
							$('#tbweek'+selectIndex).datagrid('deleteRow', delindex);
							$('#tbweek'+selectIndex).datagrid('selectRow', lastIndex-1);
						}
						else{
							alert('最后一行不允许下移！');
						}
					}
				}
			}
				
							   
							   ]
						});
                if(data.rows!=undefined){
			    	$('#tbweek'+selectIndex).datagrid("loadData",data);
			    }

		    });
		 
	  	 }
	  	   function insertrow()
		    {           
		    			if( lastIndex==0){
		     	          
						//	$('#tbweek'+selectIndex).datagrid('endEdit', lastIndex);
							$('#tbweek'+selectIndex).datagrid('insertRow',{index:lastIndex,row:{
								
							}});
							$('#tbweek'+selectIndex).datagrid('selectRow', lastIndex);
							$('#tbweek'+selectIndex).datagrid('beginEdit', lastIndex);
		    
		    			}else{
			    			$('#tbweek'+selectIndex).datagrid('endEdit', lastIndex);
							$('#tbweek'+selectIndex).datagrid('insertRow',{index:lastIndex+1,row:{
								
							}});
							$('#tbweek'+selectIndex).datagrid('selectRow', lastIndex+1);
							$('#tbweek'+selectIndex).datagrid('beginEdit', lastIndex+1);
		    			   
		    			}		    			
		
		    }
		   function accept(){  
            	$('#tbweek'+selectIndex).datagrid('acceptChanges');
       
        	}  
      	  function reject(){  
           	 $('#tbweek'+selectIndex).datagrid('rejectChanges');
        		}   
	  	function remove(){ 
	  	   var row = $('#tbweek'+selectIndex).datagrid('getSelected');
						if (row){
							var index = $('#tbweek'+selectIndex).datagrid('getRowIndex', row);
							if ((row.itemid!="")&& (row.itemid!=null)){
							    switch (selectIndex){
							        case 1:week1dekdata = week1dekdata + ","+row.itemid ; break;
							        case 2:week2dekdata = week2dekdata + ","+row.itemid ; break;
							        case 3:week3dekdata = week3dekdata + ","+row.itemid ; break;
							        case 4:week4dekdata = week4dekdata + ","+row.itemid ; break;
							        case 5:week5dekdata = week5dekdata + ","+row.itemid ; break;
							        case 6:week6dekdata = week6dekdata + ","+row.itemid ; break;
							        case 7:week7dekdata = week7dekdata + ","+row.itemid ; break;
							        case 8:week8dekdata = week8dekdata + ","+row.itemid ; break;
							    
							    }
								
							}
							
							$('#tbweek'+selectIndex).datagrid('deleteRow', index);
						}
        }  
        
      /********节假日**********/
      var holidayname;
      var holidayid;
    /*  function loadHolidayData()
      {
           resetValues();
           $.post("coordinationlineperiod!LoadJsonInitHoliday.action",function(data)
        	{
        	    $('#tbholiday').datagrid({
						width:100,
						heigth:300,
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
    				           $("#holidaySave").show();
    				        }
						});
            
			   		 $('#tbholiday').datagrid("loadData",data); 
        	});
      }*/
      function loadHolidayDatacomp()
	  {
	    resetValues();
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
      function SaveHolidayData()
      {
         
          var tdata = $('#tbweek8').datagrid('getData');
	       var jsonObjects ="{'coordinationperiod':[";
	       var index;
	       for(var i=0;i<tdata.rows.length;i++)
	       {
	           if(tdata.rows[i].speed==""||tdata.rows[i].starthour==""||
	           	  tdata.rows[i].startminute==""||tdata.rows[i].endhour==""||
	           	  tdata.rows[i].endminute=="")
	           {
	              alert("请检查数据，速度、开始时间、结束时间不能包含空值");
	              return;
	           }
	           index=i+1;
	           tdata.rows[i].startsecond="00";
	           tdata.rows[i].endsecond="00";
	           if (parseInt(tdata.rows[i].starthour)>parseInt(tdata.rows[i].endhour)){
	           		alert("第"+index+"行开始时间不能大于结束时间！");
	           		return;
	            	}else if (tdata.rows[i].starthour==tdata.rows[i].endhour){
	           		if (parseInt(tdata.rows[i].startminute)>parseInt(tdata.rows[i].endminute)){
	           			alert("第"+index+"行开始时间不能大于结束时间！");
	           			return;
	           		}/*else if (parseInt(tdata.rows[i].startminute)==parseInt(tdata.rows[i].endminute)){
	           			if (parseInt(tdata.rows[i].startsecond)>parseInt(tdata.rows[i].endsecond)){
		           			alert("第"+index+"行开始时间不能大于结束时间！");
		           			return;
		           		}
	           		}*/
	           		}
	           		
	       	 if(i>0){jsonObjects+=",";
	       	 		if (tdata.rows[i].starthour<tdata.rows[i-1].endhour){
	           			alert("第"+index+"行时间不能小于之前时间！");
	           			return;
	           		}else if (tdata.rows[i].starthour==tdata.rows[i-1].endhour){
	           			if (tdata.rows[i].startminute<tdata.rows[i-1].endminute){
	           				alert("第"+index+"行时间不能小于之前时间！");
	           				return;
	           			}/*else if (tdata.rows[i].startminute==tdata.rows[i-1].endminute){
	           				if (tdata.rows[i].startsecond<tdata.rows[i-1].endsecond){
		           				alert("第"+index+"行时间不能小于之前时间！");
		           				return;
		           			}
	           			}*/
	           		}
	       	 }
	         var itemid="flag";
	         if(typeof(tdata.rows[i].itemid)=="undefined")
	         { jsonObjects+="{'itemid':'',";}
	         else
	         { 
	         jsonObjects+="{'itemid':"+tdata.rows[i].itemid+",";};
	         jsonObjects+="'seq':"+i+",";
	         jsonObjects+="'starthour':"+tdata.rows[i].starthour+",";
	         jsonObjects+="'startminute':"+tdata.rows[i].startminute+",";
	         jsonObjects+="'startsecond':"+tdata.rows[i].startsecond+",";
	         jsonObjects+="'endhour':"+tdata.rows[i].endhour+",";
	         jsonObjects+="'endminute':"+tdata.rows[i].endminute+",";
	         jsonObjects+="'endsecond':"+tdata.rows[i].endsecond+",";
	         jsonObjects+="'speed':"+tdata.rows[i].speed+"}";
	       }
           jsonObjects+="]}";
            var params = {jsonObjects:jsonObjects, delitemids:week8dekdata};
           $.post("coordinationlineperiod!SaveHolidayperiod.action?LINEID="+lineid+"&holidayid="+holidayid,params,function(data)
           {alert("保存干线协调时段成功。");});
           week8dekdata = "0"; 
      }
      
      function preparehoildaydata(hoildayid)
	   {  
	      $.post("coordinationlineperiod!LoadJsonPeriodByHoliday.action?LINEID="+lineid+"&holidayid="+hoildayid,function(data)
           {
                $('#tbweek8').datagrid({
						width:480,
						heigth:500,
						fitColumns:true,
						rownumbers:true,
						singleSelect:true,
						columns:[[  
    							{field:'itemid',title:'Item ID',rowspan:2,width:80,hidden:true},  
    							{field:'seq',title:'编号',rowspan:2,width:80,hidden:true}, 
    							//{field:'holidayname',title:'假日名称',rowspan:2,width:80}, 
    							{field:'speed',title:'绿波速度',rowspan:2,width:80,editor:{type:'numberbox',options:{precision:2,value:0}}},  
    							{title:'开始时间',colspan:2},{title:'结束时间',colspan:2}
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
    				            //if (lastIndex != rowIndex){
								$('#tbweek8').datagrid('endEdit', lastIndex);
								$('#tbweek8').datagrid('beginEdit', rowIndex);
							//}
							//lastIndex = rowIndex;
    				        },
    				    toolbar: [{
								  iconCls: 'icon-add',
								  handler: function(){insertrow();}
								},'-',{
						      	 iconCls: 'icon-remove',
							  	 handler: function(){remove();}
							   },'-',{
						      	 iconCls: 'icon-save',
							  	 handler: function(){accept();}
							   },'-',{
						      	 iconCls: 'icon-undo',
							  	 handler: function(){reject();}
							   },
							   	{
				text:'上移',
				iconCls:'layout-button-up',
				handler:function(){
				  var row = $('#tbweek8').datagrid('getSelected');
				  var rowRows=$('#tbweek'+selectIndex).datagrid('getRows');
					if (row){
							flag=1;
							var index = $('#tbweek8').datagrid('getRowIndex', row);
							if (index!=0){
							/******************************/						
							if (parseInt(row.starthour)>parseInt(rowRows[index-1].endhour)){
		           			alert("不允许上移，结束时间不能大于下一行的开始时间！");
		           			return;
			           		}else if (row.starthour==rowRows[index-1].endhour){
			           			if (parseInt(row.startminute)>parseInt(rowRows[index-1].endminute)){
			           				alert("不允许上移，结束时间不能大于下一行的开始时间！");
			           				return;
			           			}/*else if (row.startminute==rowRows[index-1].endminute){
			           				if (parseInt(row.startsecond)>parseInt(rowRows[index-1].endsecond)){
				           				alert("不允许上移，结束时间不能大于下一行的开始时间！");
				           				return;
				           			}
			           			}*/
			           		}
							delindex = index+1;
							index=index-1;
							$('#tbweek8').datagrid('insertRow',
							{
								index: index,	// index start with 0
								row: {
									itemid:row.itemid,
									seq:row.seq,
									speed:row.speed,
									holidayname:row.holidayname,
									starthour:row.starthour,
									startminute:row.startminute,
									startsecond:row.startsecond,
									endhour:row.endhour,
									endminute:row.endminute,
									endsecond:row.endsecond
								}
							});
							lastIndex = index;
							$('#tbweek8').datagrid('deleteRow', delindex);
							$('#tbweek8').datagrid('selectRow',index);						
						}
						else{
							alert('第一行不允许上移！');
						}
					}				
				}
			},'-',{
				text:'下移',
				iconCls:'layout-button-down',
				handler:function(){
					var row = $('#tbweek8').datagrid('getSelected');
					if (row){
						var index =$('#tbweek8').datagrid('getRowIndex', row);
						var rows=$('#tbweek8').datagrid('getData');
						var rowRows=$('#tbweek'+selectIndex).datagrid('getRows');
						if (index!=rows.total-1){
						
						/******************************/
						
						if (parseInt(row.starthour)<parseInt(rowRows[index+1].endhour)){
	           			alert("不允许下移，开始时间不能小于下一行的结束时间！");
	           			return;
		           		}else if (row.starthour==rowRows[index+1].endhour){
		           			if (parseInt(row.startminute)<parseInt(rowRows[index+1].endminute)){
		           				alert("不允许下移，开始时间不能小于下一行的结束时间！");
		           				return;
		           			}/*else if (row.startminute==rowRows[index+1].endminute){
		           				if (parseInt(row.startsecond)<parseInt(rowRows[index+1].endsecond)){
			           				alert("不允许下移，开始时间不能小于下一行的结束时间！");
			           				return;
			           			}
		           			}*/
		           		}
						
						/*****************************/
						
							delindex = index;
							index=index+2;
							$('#tbweek8').datagrid('insertRow',
							{
								index: index,	// index start with 0
								row: {
									itemid:row.itemid,
									seq:row.seq,
									speed:row.speed,
									holidayname:row.holidayname,
									starthour:row.starthour,
									startminute:row.startminute,
									startsecond:row.startsecond,
									endhour:row.endhour,
									endminute:row.endminute,
									endsecond:row.endsecond
								}
							});
							lastIndex = index;
							$('#tbweek8').datagrid('deleteRow', delindex);
							$('#tbweek8').datagrid('selectRow', lastIndex-1);
						}
						else{
							alert('最后一行不允许下移！');
						}
					}
				}
			}
							   
							   ]
						});
                
			     if(data.rows!=undefined){
                	$('#tbweek8').datagrid("loadData",data);
                    week8dekdata = "0"; 	                	
                }

		    });
		 
	  	 }
	 
        
       function resetValues()
       {
         	 lastIndex=0;
       }
       /************特殊时段***********************/
      function checkFormatter(value){  
         	var s;
       		if(value=='1')
            {  
				s ='使用';
            }
            else
            {
              	s ='';
            }
            return s;
        } 
       
      function loadSpecialData()
      {
          resetValues();
	      $.post("coordinationlineperiod!LoadJsonPeriodBySpecial.action?LINEID="+lineid+"&control=0",function(data)
           {
           	    
                $('#tbsepcial').datagrid({
						width:760,
						heigth:500,
						fitColumns:true,
						rownumbers:true,
						singleSelect:true,
						columns:[[ 
    							{field:'itemid',title:'Item ID',rowspan:2,width:80,hidden:true},  
    							{field:'specialperiodid',title:'specialperiodid',rowspan:2,width:80,hidden:true}, 
    							{field:'month',title:'月份',rowspan:2,width:80},  
    							{field:'day',title:'日期',rowspan:2,width:80},  
    							{field:'speed',title:'绿波速度',rowspan:2,width:80,editor:{type:'numberbox',options:{precision:2,value:0}}}, 
    							{title:'开始时间',colspan:2},{title:'结束时间',colspan:3},
    							{field:'checked',title:'确认使用',rowspan:2,width:60,formatter:checkFormatter, editor: {
							            type: 'checkbox',
							            options: {
							                on: '1',
							                off: '0'
							            }							       
							        }}
										],[  
    							{field:'starthour',title:'时',width:80},  
   							  	{field:'startminute',title:'分',width:80},
    							{field:'startsecond',title:'秒', hidden:true}, 
    							
    							{field:'endhour',title:'时' ,width:80},  
   							    {field:'endminute',title:'分',width:80},
    							{field:'endsecond',title:'秒', hidden:true},  
    							]],
    				   		  onClickRow: function(rowIndex, rowData){
    				       		$('#tbsepcial').datagrid('endEdit', lastIndex);
								$('#tbsepcial').datagrid('beginEdit', rowIndex);
    				          },
    				          rowStyler:function(index,row){
									if (row.checked==1){
										return 'background-color:#6293BB;color:#fff;font-weight:bold;';
									}
								},
    				          toolbar: [{
						      	 iconCls: 'icon-save',
							  	 handler: function(){$('#tbsepcial').datagrid('acceptChanges');}
							   }
							   ,
							    '-',
						{
				text:'上移',
				iconCls:'layout-button-up',
				handler:function(){
				  var row = $('#tbsepcial').datagrid('getSelected');
					if (row){
							flag=1;
							var index = $('#tbsepcial').datagrid('getRowIndex', row);
							if (index!=0){
							delindex = index+1;
							index=index-1;
							$('#tbsepcial').datagrid('insertRow',
							{
								index: index,	// index start with 0
								row: {
									itemid:row.itemid,
									speed:row.speed,
									month:row.month,
									day:row.day,
									checked:row.checked,
									specialperiodid:row.specialperiodid,
									starthour:row.starthour,
									startminute:row.startminute,
									startsecond:row.startsecond,
									endhour:row.endhour,
									endminute:row.endminute,
									endsecond:row.endsecond
								}
							});
							lastIndex = index;
							$('#tbsepcial').datagrid('deleteRow', delindex);
							$('#tbsepcial').datagrid('selectRow',index);						
						}
						else{
							alert('第一行不允许上移！');
						}
					}				
				}
			},'-',{
				text:'下移',
				iconCls:'layout-button-down',
				handler:function(){
					var row = $('#tbsepcial').datagrid('getSelected');
					if (row){
						var index =$('#tbsepcial').datagrid('getRowIndex', row);
						var rows=$('#tbsepcial').datagrid('getData');
						if (index!=rows.total-1){
							delindex = index;
							index=index+2;
							$('#tbsepcial').datagrid('insertRow',
							{
								index: index,	// index start with 0
								row: {
									itemid:row.itemid,
									speed:row.speed,
									month:row.month,
									day:row.day,
									checked:row.checked,
									specialperiodid:row.specialperiodid,
									starthour:row.starthour,
									startminute:row.startminute,
									startsecond:row.startsecond,
									endhour:row.endhour,
									endminute:row.endminute,
									endsecond:row.endsecond
								}
							});
							lastIndex = index;
							$('#tbsepcial').datagrid('deleteRow', delindex);
							$('#tbsepcial').datagrid('selectRow', lastIndex-1);
						}
						else{
							alert('最后一行不允许下移！');
						}
					}
				}
			}
			
							   ]
						});
            
			    $('#tbsepcial').datagrid("loadData",data);
 
		    });
      }
      function SaveSpecialPeriod()
      { 
           var deldata="0";
           var saveindex = 0;
           var canSave=false;
           var rows = $('#tbsepcial').datagrid('getRows');
         
	       var jsonObjects ="{'coordinationperiod':[";
	       for(var i=0;i<rows.length;i++)
	       {
	          rows[i].startsecond="00";
	          rows[i].endsecond="00";
			  if (rows[i].checked=="1"){
		       
		       		 if(saveindex>0){jsonObjects+=",";}
					 if(rows[i].itemid==""||rows[i].itemid=="-1"||rows[i].itemid=="0")
			         { 
					    jsonObjects+="{'itemid':'',";
					 }
			         else
			         { 
				         jsonObjects+="{'itemid':"+rows[i].itemid+",";		
			       	 } 

			       	 jsonObjects+="'seq':"+i+",";
			         jsonObjects+="'specialperiodid':"+rows[i].specialperiodid+",";
			         jsonObjects+="'starthour':"+rows[i].starthour+",";
			         jsonObjects+="'startminute':"+rows[i].startminute+",";
			         jsonObjects+="'startsecond':"+rows[i].startsecond+",";
			         jsonObjects+="'endhour':"+rows[i].endhour+",";
			         jsonObjects+="'endminute':"+rows[i].endminute+",";
			         jsonObjects+="'endsecond':"+rows[i].endsecond+",";
			         jsonObjects+="'speed':"+rows[i].speed+"}";
	       	  saveindex = saveindex +1;
		       }else{
		            if(rows[i].itemid==""){}
		            else{
		       			deldata = deldata+","+rows[i].itemid;
		       		}
		       }

	         
		   }
           jsonObjects+="]}";

           var params = {jsonObjects:jsonObjects, delitemids:deldata};
           $.post("coordinationlineperiod!SaveSpecialperiod.action?LINEID="+lineid,params,function(data)
           {
           		alert('保存干线协调时段成功。');
           });
      }
	</script>
</html>
