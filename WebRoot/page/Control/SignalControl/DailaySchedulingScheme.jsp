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
	
	</head>
	<body style="background:white">
		<table>
			<tr>
				<td>
				    <table width="100%" border="0" cellspacing="0" cellpadding="0" style="padding-left:10px">
						<tr>
							<td colspan="2" style="height: 10px"></td>
						</tr>
						<tr>
							<td style="width: 90px">
								日计划名称：
							</td>
							<td>
							    <input name="planID" id="txtplanID" type="hidden"/>
								<input name="planName" type="text" id="txtplan"/>
								<input id="txtsigid" type="text" hidden="true"> 
							</td>
						</tr>
						<tr>
							<td colspan="2" style="height: 10px"></td>
						</tr>
	<!--					<tr>-->
	<!--						<td colspan="2">-->
	<!--							时段：-->
	<!--						</td>-->
	<!--					</tr>-->
	<!--					<tr>-->
	<!--						<td colspan="2" style="height: 10px"></td>-->
	<!--					</tr>-->
						<tr>
							<td colspan="2">
								<table  id="ttdayplan"  title="日计划时段表" style="width:693px;height:460px"></table>
							</td>
						</tr>
					</table>
				</td>
				<td class="operatelistarea" valign="top">
					<div class="operatetitle" style="width:290px">
						日计划操作
					</div>
					<div class="operatebutton" style="width:290px">
						<br />
						<br />
						<a href="javascript:add()" class="button"><span
							class="Configuration icon"></span>增加</a>
						<br />
						<br />
						<a href="javascript:edit()" class="button"><span
							class="Configuration icon"></span>修改</a>
						<br />
						<br />
						<a href="javascript:read()" class="button"><span
							class="ReadSignal icon"></span>读取</a>
						<br />
						<br />
						<a href="javascript:write()" class="button"><span
							class="CallSend icon"></span>下发</a>
						<br />
						<br />
						<br />
						<br />
					</div>
					<div class="operatetitle" style="width:290px">
						日计划列表
					</div>
					<div class="operatelist" style="width:290px">
						<table cellpadding="0" cellspacing="0" border="0"
							class="operatelisttable" id="dayplan_list" style="height:280px;">
						</table>
					</div>
				</td>
			</tr>
		</table>
		<div class="bottomButton">
				  <a href="javascript:save()" class="button" style="width:70px">
				  <span class="book icon"></span>保 &nbsp;&nbsp;存</a>
				  <a class="button" style="width:70px"><span class="cross icon">
				  </span>取 &nbsp;&nbsp;消</a>
    	</div>
	</body>
	<script type="text/javascript"> 
	   var t_id=new Array(); 
	   var sigid=<%=request.getParameter("SIGID")%>
		$(function(){ 
            document.getElementById("txtsigid").value = sigid;
		    showAllTable();	   
			showTable();
			GetForselectdata();
			
		});
		
	   function showAllTable(){
	   
	   			$('#dayplan_list').datagrid({
						width:300,
						height:280,
						fitColumns:true,
						rownumbers:false,
						singleSelect:true,
						columns:[[  
						            {field:'dayplanid',title:'ID',width:100,hidden:true}, 						           
        							{field:'name',title:'日计划名称',width:100},
        							{field:'isAvailable',title:'配置',formatter:ableFormatter,width:40} 		
    							]]						
						});
            CreateTable();				
	   
	   }
		
	function ableFormatter(value){  
		var s;
       	if(value=='1') {
			s ='<img src="../../../Image/Enable32.png" height="24px" width="24px" />';
        } else {
           s ='<img src="../../../Image/Disable32_1.png" height="24px" width="24px" />';
        }
        return s;
     }
       function showTable() {

	       $.post("Signaldayplan!LoadJsonListEx.action?SIGID="+sigid,function(data)
	           {   

	            $('#dayplan_list').datagrid({
						width:300,
						height:278,
						fitColumns:true,
						rownumbers:false,
						singleSelect:true,
						columns:[[  
						            {field:'dayplanid',title:'ID',width:100,hidden:true}, 						          
        							{field:'name',title:'日计划名称',width:130}, 
        							{field:'isAvailable',title:'配置',formatter:ableFormatter,width:40} 	
    							]]						
						});

			  $('#dayplan_list').datagrid("loadData",data);           
	           
	           });           
           } 
      function add()
      {

      	$.post("Signaldayplan!LoadLastedDayPlan.action?SIGID="+sigid,function(data)
	    {
           $.post("Signaldayplan!LoadJsonBusiness.action?SIGNALPLANID="+data.newid,function(data)
           {   
               document.getElementById("txtplanID").value = data.dayplanid;
               document.getElementById("txtplan").value = data.name;
               $('#ttdayplan').datagrid("loadData",data);      
           });
        
        });
      
      }     
      function edit()
      {

         var id;
         var row = $('#dayplan_list').datagrid('getSelected');
         var index = $('#dayplan_list').datagrid('getRowIndex',row);
         if (index!=0){
         	var rows = $('#dayplan_list').datagrid('getRows');
         	if (rows[index-1].isAvailable!='1'){
         		alert('前面有未设置的日计划,请检查！');
         		return;
         	}
         }
		 if (row) {
		  id=row.dayplanid;
		  
		 }

		 $.post("Signaldayplan!LoadJsonBusiness.action?SIGNALPLANID="+id,function(data)
           {   
               document.getElementById("txtplanID").value = id;
               document.getElementById("txtplan").value = data.name;
               $('#ttdayplan').datagrid("loadData",data);      
           });
		 
      }
      
      function save()
      {

		$('#ttdayplan').datagrid('acceptChanges');
        var planID = document.getElementById("txtplanID").value;
        var planName = document.getElementById("txtplan").value;
        var frontavailable = '1';

        
        if(planName=="") 
        {
	        alert("日计划名称不能为空！")
	        return;
        }
        else
        {
        
        
            var tdata = $('#ttdayplan').datagrid('getData');
            
          	if (tdata.rows.length==0){
	            alert("日计划时段表表不能为空！");
	            return;
	        }
	        
	        var jsonObjects='{"periods":[';
	        for(var i=0;i<tdata.rows.length;i++)
	        {	
	        	var index=i+1;
	        	if(tdata.rows[i].schemeid==""){
	        		alert("第"+index+"行日计划方案不能为空！");
	        		//alert(tdata.rows[i].schemeid +"-" +tdata.rows[i].starthour+"-"+tdata.rows[i].startminute+"-"+tdata.rows[i].startsecond+"-"+tdata.rows[i].endhour+"-"+tdata.rows[i].endminute+"-"+tdata.rows[i].endsecond);
	            	return;
	        	}
	        	tdata.rows[i].startsecond="00";
	        	if(tdata.rows.length>1 && i!=tdata.rows.length-1)
	        	{
	        	      
	            	tdata.rows[i]["endhour"] = tdata.rows[i+1].starthour;         	
	            	tdata.rows[i]["endminute"] = tdata.rows[i+1].startminute;
	            	tdata.rows[i]["endsecond"]= tdata.rows[i+1].startsecond;
	            }
	            else 
	            {	         
	                tdata.rows[i]['endhour'] = "23";    
	                tdata.rows[i]["endminute"] = "59";
	                tdata.rows[i]["endsecond"] = "59";
	                
	            }
	        	if (parseInt(tdata.rows[i].starthour)>parseInt(tdata.rows[i].endhour)){
	           		alert("第"+index+"行时间不能大于后面行的时间！");
	           		return;
	            }else if (tdata.rows[i].starthour==tdata.rows[i].endhour){
	           		if (parseInt(tdata.rows[i].startminute)>parseInt(tdata.rows[i].endminute)){
	           			alert("第"+index+"行时间不能大于后面行的时间！");
	           			alert("bbb");
	           			return;
	           		}/*else if (parseInt(tdata.rows[i].startminute)==parseInt(tdata.rows[i].endminute)){
	           			if (parseInt(tdata.rows[i].startsecond)>parseInt(tdata.rows[i].endsecond)){
		           			alert("第"+index+"行时间不能大于后面行的时间！");
		           			alert("ccc");
		           			return;
		           		}
	           		}*/
	           	}
	           if (i==0){
	           		jsonObjects+='{';
	           	}
	           else{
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
	           		jsonObjects+=',{';
	           	}
	           jsonObjects+='"period":"",';//tdata.rows[i].period+
	           jsonObjects+='"starthour":"'+tdata.rows[i].starthour+'",';
	           jsonObjects+='"startminute":"'+tdata.rows[i].startminute+'",';
	           jsonObjects+='"startsecond":"'+tdata.rows[i].startsecond+'",';
	           jsonObjects+='"endhour":"'+tdata.rows[i].endhour+'",';
	           jsonObjects+='"endminute":"'+tdata.rows[i].endminute+'",';
	           jsonObjects+='"endsecond":"'+tdata.rows[i].endsecond+'",';
	           jsonObjects+='"schemeid":"'+tdata.rows[i].schemeid+'"';
	           jsonObjects+='}';
	           
	         }
	         //jsonObjects=jsonObjects.substring(0,jsonObjects.length-1);
             jsonObjects+=']}';
             
            
           
           //alert(jsonObjects);
		   var url = 'Signaldayplan!Update.action?SIGID='+sigid;
	       var params = {
	            jsonObjects:jsonObjects,
	            dayplanname:planName,
	            sdayplanid:planID,
	            frontavailable:frontavailable
	         };
		  
		   
	        $.getJSON(url,params,
				function(data) {
					
					alert(data.msg);
                    showTable();
				    //刷新列表的该方案记录信息
				   /* var rowright = $("#dayplan_list").datagrid("getRows"); 
					for (var i=0;i< rowright.length;i++){
						if(rowright[i].dayplanid== planID){
						    $('#dayplan_list').datagrid('beginEdit', i);
						    $("#dayplan_list").datagrid("getRows")[i].isAvailable = '1';
						    $("#dayplan_list").datagrid("getRows")[i].name = planName;					    
						    $('#dayplan_list').datagrid('endEdit', i);
							return;
						}
					}*/

				});
			
		    //$.post('Signaldayplan!UpdatePhaseCode.action?SIGID='+sigid);
	       //$('#winEdit').window('close');
       }
      	GetForselectdata();
      }

      var schemes ;
      function GetForselectdata(){
      		var SIGID = document.getElementById("txtsigid").value;
      		//alert(SIGID);
      		$.post("Signalscheme!selectscheme.action?SIGID="+SIGID,function(data)
	           {   
	             schemes = data.rows;
	             CreateTable();
	       }); 	      
      }
      
    				 
	  function schemeFormatter(value){
	        
			for(var i=0; i<schemes.length; i++){
				if (schemes[i].id == value) return schemes[i].name;
			}
			return value;
		}
		
      function CreateTable(){
      		var lastIndex;
			$('#ttdayplan').datagrid({
			   	singleSelect:true,
				rownumbers : true,
				columns : [ [ 
				
		    			{field:'period',title:'',rowspan:2,width:0,hidden:true}, 
  							
 						{title:'开始时间',colspan:3},
 						/*{title:'结束时间',colspan:3},
 						{
							field : 'schemeid',
							title : 'vid',
							rowspan:2,
							width : 40,
							hidden:true
						},*/{
							field : 'schemeid',
							title : '方案',
							rowspan:2,
							width : 120,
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
							],[  
 						{field:'starthour',title:'时',align:'right',width:60,editor:{type:'numberbox',options:{min:0,max:23,value:0}}},  
						{field:'startminute',title:'分',align:'right',width:60,editor:{type:'numberbox',options:{min:0,max:59,value:0}}},
 						{field:'startsecond',title:'秒', align:'right',hidden:true,editor:{type:'numberbox',options:{min:0,max:59,value:0}}}, 
 							
 						{field:'endhour',title:'时' ,align:'right',hidden:true,editor:{type:'numberbox',options:{min:0,max:23,value:0}}},  
						{field:'endminute',title:'分',align:'right',hidden:true,editor:{type:'numberbox',options:{min:0,max:60,value:0}}},
 						{field:'endsecond',title:'秒',align:'right',hidden:true,editor:{type:'numberbox',options:{min:0,max:60,value:0}}},
 						 
   						
			
					] ],
				toolbar:[{
					
					iconCls:'icon-add',
					handler:function(){		
					    var row = $('#ttdayplan').datagrid('getSelected');
					   // alert(row);
						if (row==null){
							
							$('#ttdayplan').datagrid('insertRow',
							{
								index: 0,	// index start with 0
								row: {
									period:'',
									starthour:'',
									startminute:'',
									startsecond:'',
									endhour:'',
									endminute:'',
									endsecond:'',
									schemeid:''
					
									
								}
							});
							lastIndex = 0;
							$('#ttdayplan').datagrid('selectRow', 0);
							$('#ttdayplan').datagrid('beginEdit', 0);
						}
						else{
						    $('#ttdayplan').datagrid('endEdit', lastIndex);
							$('#ttdayplan').datagrid('appendRow',{
								period:'',
								starthour:'',
								startminute:'',
								startsecond:'',
								endhour:'',
								endminute:'',
								endsecond:'',
								schemeid:''
							});
							lastIndex = $('#ttdayplan').datagrid('getRows').length-1;
							$('#ttdayplan').datagrid('selectRow', lastIndex);
							$('#ttdayplan').datagrid('beginEdit', lastIndex);
						}
								   
						
					}
				},'-',{
					
					iconCls:'icon-remove',
					handler:function(){
						var row = $('#ttdayplan').datagrid('getSelected');
						if (row){
							var index = $('#ttdayplan').datagrid('getRowIndex', row);
							$('#ttdayplan').datagrid('deleteRow', index);
						}
					}
				},'-',{
					
					iconCls:'icon-save',
					handler:function(){
	        
						var ed2 = $('#ttdayplan').datagrid('getEditor', {
	                        index: lastIndex,
	                        field: 'schemeid'
                        });
						$('#ttdayplan').datagrid('getRows')[lastIndex]['schemeid'] = $(ed2.target).combobox('getValue');
						//alert($('#ttdayplan').datagrid('getRows')[lastIndex]['schemeid']);
						$('#ttdayplan').datagrid('acceptChanges');
					}
				},'-',{
					
					iconCls:'icon-undo',
					handler:function(){
						$('#ttdayplan').datagrid('rejectChanges');
					},
					
					text:'上移',
				iconCls:'layout-button-up',
				handler:function(){
				  var row = $('#ttdayplan').datagrid('getSelected');
					if (row){
							flag=1;
							var index = $('#ttdayplan').datagrid('getRowIndex', row);
							if (index!=0){
							delindex = index+1;
							index=index-1;
							$('#ttdayplan').datagrid('insertRow',
							{
								index: index,	// index start with 0
								row: {
									period:row.period,
									starthour:row.starthour,
									startminute:row.startminute,
									startsecond:row.startsecond,
									endhour:row.endhour,
									endminute:row.endminute,
									endsecond:row.endsecond,
									schemeid:row.schemeid
								}
							});
							lastIndex = index;
							$('#ttdayplan').datagrid('deleteRow', delindex);
							$('#ttdayplan').datagrid('selectRow',index);						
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
					var row = $('#ttdayplan').datagrid('getSelected');
					if (row){
						var index = $('#ttdayplan').datagrid('getRowIndex', row);
						var rows=$('#ttdayplan').datagrid('getData');
						if (index!=rows.total-1){
							delindex = index;
							index=index+2;
							$('#ttdayplan').datagrid('insertRow',
							{
								index: index,	// index start with 0
								row: {
									period:row.period,
									starthour:row.starthour,
									startminute:row.startminute,
									startsecond:row.startsecond,
									endhour:row.endhour,
									endminute:row.endminute,
									endsecond:row.endsecond,
									schemeid:row.schemeid
								}
							});
							lastIndex = index;
							$('#ttdayplan').datagrid('deleteRow', delindex);
							$('#ttdayplan').datagrid('selectRow', lastIndex-1);
						}
						else{
							alert('最后一行不允许下移！');
						}
					}
				}
				}],
				onBeforeLoad:function(){
					$(this).datagrid('rejectChanges');
				},
				onClickRow:function(rowIndex){
					if (lastIndex != rowIndex){
						$('#ttdayplan').datagrid('endEdit', lastIndex);
						$('#ttdayplan').datagrid('beginEdit', rowIndex);
					}
					lastIndex = rowIndex;
				}
			});      
      }
      
	  function read(){

      		var dayplanID;
	         var row = $('#dayplan_list').datagrid('getSelected');
			 if (!row) {
			  	alert('请选择日计划！');
			  	return;
			 }
      		dayplanID=row.dayplanid;
      		var SIGID = document.getElementById("txtsigid").value;
      		var jsonObjects; 
			//获取信号机日计划
	        var postPbjects;
	        var url = 'communication!ReadDayplan.action?SIGID='+ SIGID +'&DAYPLANID='+ dayplanID ;
	        var params = {
	            jsonObjects: postPbjects
	        };
	        //alert(url);
	        $.post(url, params,function (data) {
	            //alert(JSON.stringify(data));
	            if (data.success=="ok"){
	            	alert('读取信号机日计划成功！');
						 $.post("Signaldayplan!LoadJsonBusiness.action?SIGNALPLANID="+dayplanID,function(data)
				           {   
				               document.getElementById("txtplanID").value = dayplanID;
				               document.getElementById("txtplan").value = data.name;
				               $('#ttdayplan').datagrid("loadData",data);      
				           });		
           
           
	            }else{
					alert('读取信号机日计划失败！');	            
	            }
	        });
      }
      
      function write(){
            
      		var dayplanID;
	        var row = $('#dayplan_list').datagrid('getSelected');
			if (!row) {
			  	alert('请选择日计划！');
			  	return;
			}
      		dayplanID=row.dayplanid;
      		var SIGID = document.getElementById("txtsigid").value;
      		var jsonObjects;
			//写信号机日计划
	        var url = 'communication!WriteDayplan.action?SIGID='+ SIGID +'&DAYPLANID='+ dayplanID ;
	        var params = {
	            jsonObjects: jsonObjects
	        };
	        
	        $.post(url, params,function (data) {
	            
				if (data.success=="ok"){
				    //save();
	            	alert('下发信号机日计划成功！');
	            }else{
					alert('下发信号机日计划失败！');      
	            }
	        });
      }
</script>
</html>
