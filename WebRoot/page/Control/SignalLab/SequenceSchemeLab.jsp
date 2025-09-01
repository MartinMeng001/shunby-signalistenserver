<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>


<%
	String path = request.getContextPath();
	String basePath = request.getScheme() + "://"
			+ request.getServerName() + ":" + request.getServerPort()
			+ path + "/";
%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
	<head>
		<title>信号机方案库</title>	
	<SCRIPT src="../../../js/PhaseFormatter80.js" type="text/javascript"></SCRIPT>
	<style type="text/css">
			.noborder {
				border:none;
			}
			.noborder td{
				border:none;
			}
			.noborder tr{
				border:none;
			}
		</style>
	</head>
	<body style="margin: 0; padding: 0;">	
			<div  id="div1" class="easyui-tabs"
				style="width: 980px; height: 400px;">
				<div  style="padding: 20px" title="信号机方案库">
					<table width="800px" border="0" cellspacing="0" cellpadding="0"
						style="padding-left: 10px">
							<tr>
								<td>
									方案库名:
								</td>
								<td colspan="3">
									<input type="text" id="name" name="name"/>
								</td>
							</tr>
					   		<tr>
								<td colspan="2" class="emptyRowHeight"></td>
							</tr>
							<tr>
								<td>
									路口形状:
								</td>
								<td colspan="3">
									    <input type="radio" checked="checked" name="shape" value="1" id="shape1"/>
									    <img src="../../../Image/Intersection/lukou_01.jpg"/>											
										<input type="radio" name="shape" value="2" id="shape2"/><img src="../../../Image/Intersection/lukou_02.jpg"/>
										<input type="radio" name="shape" value="3" id="shape3"/><img src="../../../Image/Intersection/lukou_03.jpg"/>											
										<input type="radio" name="shape" value="4" id="shape4"/><img src="../../../Image/Intersection/lukou_04.jpg"/>	
										<input type="radio" name="shape" value="5" id="shape5"/><img src="../../../Image/Intersection/lukou_05.jpg"/>											
										<input type="radio" name="shape" value="6" id="shape6"/><img src="../../../Image/Intersection/lukou_06.jpg"/>
										<input type="radio" name="shape" value="7" id="shape7"/><img src="../../../Image/Intersection/lukou_07.jpg"/>		
								</td>
							</tr>
								<tr>
								<td class="emptyRowHeight" colspan="2"></td>
							</tr>
							<tr>
								<td>
									控制策略:
								</td>
								<td colspan="3">
									<input type="text" id="strategyTitle" name="strategyTitle"/>
								</td>
							</tr>
							<tr>
								<td class="emptyRowHeight" colspan="2"></td>
							</tr>
							<tr>
							    <td>控制模式：</td>
								<td>
								   <table width="100%" border="0" cellspacing="0" cellpadding="0">
			                       		<tr>
			                              <td><input name="controlmode" id="controlmode1" type="radio" value="1" checked="checked" onchange="controlmodechange(this.value)"/>定时</td>
			                              <td><input name="controlmode" id="controlmode2" type="radio" value="2" onchange="controlmodechange(this.value)"/>感应</td>
			                              <td><input name="controlmode" id="controlmode5" type="radio" value="5" onchange="controlmodechange(this.value)"/>自适应</td>
			                              <td><input name="controlmode" id="controlmode3" type="radio" value="3" onchange="controlmodechange(this.value)"/>干线</td>
			                              <td><input name="controlmode" id="controlmode4" type="radio" value="4" onchange="controlmodechange(this.value)"/>区域协调</td>                       
			                        	</tr>
						          	</table>
								</td>
							</tr>
					</table>
				</div>
				<div  style="padding: 20px" title="相位相序表">
					<div class="annunciatorPhase_show" id="divselect">
					      <span>相位相序表：
					       		<select style="width:120px" id="selStagetable">	
					       			<option value="-1">请选择</option>				      
					       		</select>					                     
					      </span>
					</div>
					<br>
					
					<div id="divtt">
						<table id="ttdlist">
						</table>
					</div>
				</div>
			</div>
			<br>
			<div class="bottomButton">
				<a href="javascript:save()" class="button" style="width: 70px;"><span
					class="book icon"></span>保&nbsp;&nbsp;存</a>
				<a href="javascript:CloseWin()" class="button" style="width: 70px;"><span class="cross icon"></span>取&nbsp;&nbsp;消</a>
				<div class="emptyRowHeight"></div>
			</div>
			
		<!-- </div> -->
	</body>
<script type="text/javascript"> 
	var lastIndex;
	$(function(){
	
	   $('#div1').tabs({  
    		border:false   
		}); 
		
		loadDetailTable();
		selPhaseInit();	
	 	if(operatingState=="edit")
	 	editInit();
	});
	

	
	function loadDetailTable()
	{
	$('#ttdlist').datagrid({
			title:'相位配时',
		fitColumns:false,
			rownumbers:false,
			singleSelect:true,
			width:730,
			height:420,
		
			columns:[[  
						{
						    field: 'Phasepic',
						    title: '相位图',
						    width: 96,
					
						    formatter: function (value, row, index) {
						        var retvalue = "";
								
								var imgurl = "../../../";
								var shape = $("input[name='shape']:checked").val();
								
						        retvalue = PaintHtml80(row.nlight, row.elight, row.slight, row.wlight, imgurl,shape);
						        
						        return retvalue;
						    }
						},
						{field:'stageid',title:'ID',hidden:true},
						{field:'seq',title:'序号',hidden:true} , 

						{field:'nlight',title:'北向灯组',hidden:true},
  						{field:'elight',title:'东向灯组',hidden:true},
  						{field:'slight',title:'南向灯组',hidden:true},
  						{field:'wlight',title:'西向灯组',hidden:true},  						
  						
  						{field:'greentime',title:'绿灯',width:60,editor:{type:'numberbox',options:{min:0,max:120,value:0}}}, 
		                {field:'greenflashtime',title:'绿闪',width:60,editor:{type:'numberbox',options:{min:0,max:5,value:0}}},
		                {field:'mingreen',title:'最小绿灯',width:60,editor:{type:'numberbox',options:{min:0,max:120,value:0}},hidden:true},
		                {field:'maxgreen',title:'最大绿灯',width:60,editor:{type:'numberbox',options:{min:0,max:120,value:0}},hidden:true},
		                {field:'senseinterval',title:'感应间隔',width:60,editor:'numberbox',hidden:true},
						{field:'yellowtime',title:'黄灯',width:60,editor:{type:'numberbox',options:{min:0,max:10,value:0}}},
						{field:'allredtime',title:'全红',width:60,editor:{type:'numberbox',options:{min:0,max:5,value:0}}},
						{field:'pedgreen',title:'行绿时间',width:60,editor:'numberbox',hidden:true},
						{field:'pedgreenflash',title:'行闪时间',width:60,editor:'numberbox',hidden:true},
						{field:'pedearlyend',title:'行人早断',width:60,editor:'numberbox',hidden:true},
						{field:'peddalay',title:'行人迟起',width:60,editor:'numberbox',hidden:true},						
						{field:'iscoor',title:'协调相位',width:60,editor:{type:'numberbox',options:{min:0,max:1,value:0}},hidden:true}
  						
				]],
		    toolbar:[{
		    text:'添加完成',
				iconCls:'icon-save',
				handler:function(){
					$('#ttdlist').datagrid('acceptChanges');
				}
				}],
			onBeforeLoad:function(){
				$(this).datagrid('rejectChanges');
			},
				
			onClickRow:function(rowIndex){
					//if (lastIndex != rowIndex){
					  
						$('#ttdlist').datagrid('endEdit', lastIndex);
						$('#ttdlist').datagrid('beginEdit', rowIndex);
					//}
					 lastIndex = rowIndex;
					 
					 // has person light
					 var rowsTT = $("#ttdlist").datagrid("getRows");
					 if (
					 (rowsTT[rowIndex].nlight.substring(3, 4) == "1")
					 ||(rowsTT[rowIndex].elight.substring(3, 4) == "1")
					 ||(rowsTT[rowIndex].slight.substring(3, 4) == "1")
					 ||(rowsTT[rowIndex].wlight.substring(3, 4) == "1")
					 )
				      {  	
				          $('#ttdlist').datagrid('showColumn','peddalay');
		       			  $('#ttdlist').datagrid('showColumn','pedgreen'); 
		      			  $('#ttdlist').datagrid('showColumn','pedgreenflash'); 
		       			  $('#ttdlist').datagrid('showColumn','pedearlyend');
		       			  $('#ttdlist').datagrid('showColumn','personbutton');
		       			   
				      }
				      else 
				      {
				          $('#ttdlist').datagrid('hideColumn','peddalay');
		       			  $('#ttdlist').datagrid('hideColumn','pedgreen'); 
		      			  $('#ttdlist').datagrid('hideColumn','pedgreenflash'); 
		       			  $('#ttdlist').datagrid('hideColumn','pedearlyend'); 
		       			  $('#ttdlist').datagrid('hideColumn','personbutton');
				      }
					
				}
		
		});
		
	}
	
	
	function controlmodechange(controlmodeid)
	{
		if(controlmodeid=="1")
		   {
		       $('#ttdlist').datagrid('showColumn','greentime');
		       $('#ttdlist').datagrid('showColumn','greenflashtime'); 
		       $('#ttdlist').datagrid('hideColumn','mingreen'); 
		       $('#ttdlist').datagrid('hideColumn','maxgreen'); 
		       $('#ttdlist').datagrid('hideColumn','senseinterval'); 
		       $('#ttdlist').datagrid('showColumn','yellowtime'); 
		       $('#ttdlist').datagrid('showColumn','allredtime'); 		       
			   $('#ttdlist').datagrid('hideColumn','iscoor'); 
			   $('#ttdlist').datagrid('hideColumn','coortime'); 
		   }
		   else if(controlmodeid=="2" || controlmodeid=="3" )
		   {
		       $('#ttdlist').datagrid('hideColumn','greentime');
		       $('#ttdlist').datagrid('showColumn','greenflashtime'); 
		       $('#ttdlist').datagrid('showColumn','mingreen'); 
		       $('#ttdlist').datagrid('showColumn','maxgreen'); 
		       $('#ttdlist').datagrid('showColumn','senseinterval'); 
		       $('#ttdlist').datagrid('showColumn','yellowtime'); 
		       $('#ttdlist').datagrid('showColumn','allredtime'); 		       
			   $('#ttdlist').datagrid('hideColumn','iscoor'); 
			   $('#ttdlist').datagrid('hideColumn','coortime'); 
		   }
		   else if(controlmodeid=="4")
		   {
		       $('#ttdlist').datagrid('showColumn','greentime');
		       $('#ttdlist').datagrid('showColumn','greenflashtime'); 
		       $('#ttdlist').datagrid('hideColumn','mingreen'); 
		       $('#ttdlist').datagrid('hideColumn','maxgreen'); 
		       $('#ttdlist').datagrid('hideColumn','senseinterval'); 
		       $('#ttdlist').datagrid('showColumn','yellowtime'); 
		       $('#ttdlist').datagrid('showColumn','allredtime'); 		       
			   $('#ttdlist').datagrid('showColumn','iscoor');
			   $('#ttdlist').datagrid('showColumn','coortime');  
		   }
		   else if(controlmodeid=="5")
		   {
		       $('#ttdlist').datagrid('showColumn','greentime');
		       $('#ttdlist').datagrid('showColumn','greenflashtime'); 
		       $('#ttdlist').datagrid('hideColumn','mingreen'); 
		       $('#ttdlist').datagrid('hideColumn','maxgreen'); 
		       $('#ttdlist').datagrid('hideColumn','senseinterval'); 
		       $('#ttdlist').datagrid('showColumn','yellowtime'); 
		       $('#ttdlist').datagrid('showColumn','allredtime'); 		       
			   $('#ttdlist').datagrid('hideColumn','iscoor');
			   $('#ttdlist').datagrid('hideColumn','coortime');  
		   }
	}
	
	
	function CloseWin() 
	{
		$("#WinDiv").hide();
	
	}

	
	var selStagetable = document.getElementById("selStagetable");
	
	function selPhaseInit()
	{  
		$.post("stagetablelab!LoadJsonListSelect.action",function(data)
	    {         
	    	for(var i=0;i<data.rows.length;i++)
	        {	
	        	selStagetable.options.add(new Option(data.rows[i].name,data.rows[i].id));
	            if(window.addEventListener)
	            {
	            	selStagetable.addEventListener('change',mychange,false);
	            }
	            else
	            {
	                selStagetable.attachEvent('onchange',mychange);
	            }
	        }
	    });
	}
	function mychange(){
    	var stageID = selStagetable.options[selStagetable.selectedIndex].value;
        if(stageID=='-1') return;
        else
        {
       		$.post("stagetablelab!LoadJsonBusinessSelect.action?LABID="+stageID,function(data)
	        {  
	         	
	        	$('#ttdlist').datagrid("loadData",data);  
			    var rowsTT = $("#ttdlist").datagrid("getRows"); 
				for(var i=0;i<rowsTT.length;i++){
			  		if (rowsTT[i].greentime==null){
			  			rowsTT[i].greentime="";
			  		}
			  		if (rowsTT[i].greenflashtime==null){
			  			rowsTT[i].greenflashtime="";
			  		}
			  		if (rowsTT[i].yellowtime==null){
			  			rowsTT[i].yellowtime="";
			  		}
			  		if (rowsTT[i].allredtime==null){
			  			rowsTT[i].allredtime="";
			  		}
			  		if (rowsTT[i].pedgreen==null){
			  			rowsTT[i].pedgreen="";
			  		}
			  		if (rowsTT[i].pedgreenflash==null){
			  			rowsTT[i].pedgreenflash="";
			  		}
			  		if (rowsTT[i].pedearlyend==null){
			  			rowsTT[i].pedearlyend="";
			  		}
			  		if (rowsTT[i].peddalay==null){
			  			rowsTT[i].peddalay="";
			  		}
			  		if (rowsTT[i].maxgreen==null){
			  			rowsTT[i].maxgreen="";
			  		}
			  		if (rowsTT[i].mingreen==null){
			  			rowsTT[i].mingreen="";
			  		}
			  		if (rowsTT[i].iscoor==null){
			  			rowsTT[i].iscoor="";
			  		}
			  		if (rowsTT[i].senseinterval==null){
			  			rowsTT[i].senseinterval="";
			  		}
				}
	     	}); 
		}         
    }     
   	function editInit()
   	{
		var id=senderid;
	
		$.post("signalschemelab!LoadJsonBusiness.action?LABID="+id,function(data)
        {                
        	document.getElementById("name").value = data.name;
        	document.getElementById("strategyTitle").value = data.strategytitle;
            $('#shape'+data.shape).attr("checked","checked");
            $('#controlmode'+data.controlmode).attr("checked","checked");  
           
	        if(data.rows.length>0)
	        {
			  	$('#ttdlist').datagrid("loadData",data);   
	        }  
	        controlmodechange(data.controlmode);        
        });
     }
     function CloseWin() {
		$('#winEdit').window('close');
	}
     function save()
     {   
     	var name =document.getElementById("name").value;
	 	var strategyTitle =document.getElementById("strategyTitle").value;
       	var shape = $("input[name='shape']:checked").val();
        var controlmode = $("input[name='controlmode']:checked").val();
        var url;
        if(name=="") alert("请填写方案库名");
        else if(strategyTitle=="") alert("请填写控制策略");
        
        var stageID = selStagetable.options[selStagetable.selectedIndex].value;      
        var jsonvar='{"signalstagetableitem":[';
        var rowsTT = $("#ttdlist").datagrid("getRows"); 
        var coorcount = 0;
  		for(var i=0;i<rowsTT.length;i++)
		{
		
			 			var index = i+1;
						if (rowsTT[i].nlight=="000000000000"&&rowsTT[i].elight=="000000000000"&&rowsTT[i].slight=="000000000000"&&rowsTT[i].wlight=="000000000000")
	            		{
	            			alert("第"+index+"行相位图不能为空！");
	            			return;
	            		}
						if (controlmode==1){
							if (rowsTT[i].greentime==""||rowsTT[i].greenflashtime==""||rowsTT[i].yellowtime==""||rowsTT[i].allredtime==""){
	            				alert("第"+index+"行数据不能为空！");
	            				return;
							}
						}
						if (controlmode==2||controlmode==3){
							if (rowsTT[i].greenflashtime==""||rowsTT[i].mingreen==""||rowsTT[i].maxgreen==""||rowsTT[i].senseinterval==""||rowsTT[i].yellowtime==""||rowsTT[i].allredtime==""){
								alert("第"+index+"行数据不能为空！");
	            				return;
							}
						}
						if (controlmode==4){
							if (rowsTT[i].greentime==""||rowsTT[i].greenflashtime==""||rowsTT[i].yellowtime==""||rowsTT[i].allredtime==""){
	            				alert("第"+index+"行数据不能为空！");
	            				return;
							}
							else  if (rowsTT[i].iscoor!=""&&rowsTT[i].iscoor!="0"){
								coorcount = coorcount + 1;
							}
						}
 						if (controlmode==5){
							if (rowsTT[i].greentime==""||rowsTT[i].greenflashtime==""||rowsTT[i].yellowtime==""||rowsTT[i].allredtime==""){
	            				alert("第"+index+"行数据不能为空！");
	            				return;
							}
						}
						if (controlmode!=2 &&controlmode!=3 && ((rowsTT[i].nlight.substring(3, 4) == "1")
					 ||(rowsTT[i].elight.substring(3, 4) == "1")
					 ||(rowsTT[i].slight.substring(3, 4) == "1")
					 ||(rowsTT[i].wlight.substring(3, 4) == "1"))){
							var result = parseInt(rowsTT[i].pedgreen)+parseInt(rowsTT[i].pedgreenflash)+parseInt(rowsTT[i].pedearlyend)+parseInt(rowsTT[i].peddalay);
							if (result!=rowsTT[i].greentime){
								alert("第"+index+"行绿灯时间与行人绿灯+行人绿闪+行人迟起+行人早断时间不相同！");
	            				return;
							}
						}
			if(i==0) 
	 		{					 	
	 			if(rowsTT[i].stageid=="0")
	 				jsonvar+='{"nlight":"'+rowsTT[i].nlight+'"';
	 			else
	 				jsonvar+='{"stageid":"'+rowsTT[i].stageid+'","nlight":"'+rowsTT[i].nlight+'"';
		 	}					 
        	else 
        	{
           		if(rowsTT[i].stageid=="0")
        		jsonvar+=',{"nlight":"'+rowsTT[i].nlight+'"';
        		else
        		jsonvar+=',{"stageid":"'+rowsTT[i].stageid+'","nlight":"'+rowsTT[i].nlight+'"';
        	}	
        	jsonvar+=',"elight":"'+rowsTT[i].elight
	 				+'","slight":"'+rowsTT[i].slight+'","wlight":"'+rowsTT[i].wlight+'","seq":"'+rowsTT[i].seq+'"';
		    jsonvar+=',"greentime":"'+rowsTT[i].greentime+'","greenflashtime":"'+rowsTT[i].greenflashtime
	 				+'","yellowtime":"'+rowsTT[i].yellowtime+'","allredtime":"'+rowsTT[i].allredtime+
	 				'","pedgreen":"'+rowsTT[i].pedgreen+'","pedgreenflash":"'+rowsTT[i].pedgreenflash+'","pedearlyend":"'+rowsTT[i].pedearlyend+
	 				'","peddalay":"'+rowsTT[i].peddalay+'","maxgreen":"'+rowsTT[i].maxgreen+'","mingreen":"'+rowsTT[i].mingreen+'","iscoor":"'+rowsTT[i].iscoor+'","senseinterval":"'+rowsTT[i].senseinterval+'"}';
	     
		}
		
		   jsonvar+='],"name":"'+name+'","strategytitle":"'+strategyTitle+'","shape":"'+shape+'","controlmode":"'+controlmode+'"}';
		
		if (controlmode==4){
						if (coorcount==0){
							alert("必须设置协调相位！");
		            		return;
						}else if (coorcount>1){
							alert("只能设置一个协调相位！");
	            			return;
						}
						
					}
		//alert(jsonvar);

		  if(operatingState=="add")
		  url = 'signalschemelab!Add.action';
		  else	if(operatingState=="edit")
		  {	  
	        var id=senderid;    
		    url = 'signalschemelab!Update.action?LABID='+id;
		    
		 }
	   	 var params = {
	    	jsonObjects:jsonvar
	    };
	    $.post(url, params);
	     
	    
	    CloseWin();
	    LoaddataScheme();
	}
</script>
</html>
