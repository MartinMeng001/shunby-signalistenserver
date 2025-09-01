<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<%
	String path = request.getContextPath();
%>


<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
	<head>
		<title></title>
		<meta http-equiv=”Content-Type” content=”text/html; charset=utf-8>
		<link rel="stylesheet" type="text/css"
			href="../../../CSS/PublicUI.css">
		<link rel="stylesheet" type="text/css"
			href="../../../CSS/stylesheets/css3buttons.css" />
		<script type="text/javascript" src="../../../js/common.js"></script>
		
		<script type="text/javascript"
			src="../../../jeasyui/jquery.easyui.min.js"></script>
		<SCRIPT src="../../../js/PhaseFormatter80.js" type="text/javascript"></SCRIPT>
		<style type="text/css">
.noborder {
	border: none;
}

.noborder td {
	border: none;
}

.noborder tr {
	border: none;
}
</style>
	</head>
	<body>
		<div style="background: white">
			<input type="hidden" id="txtSchemeid" />
			<input type="hidden" id="flag" />
			<!-- <input type="hidden" id="txtSchemename" /> -->
			<table cellpadding="0" cellspacing="0" border="0" width="985px">
				<tr>
					<td class="windownLeftArea" valign="top">

						<table border="0" cellspacing="0" cellpadding="0" width="705px"
							style="padding-left: 10px;font-size:12px;">
							<tr>
								<td colspan="2" class="emptyRowHeight"></td>
							</tr>
							<tr>
								<td width="80px">
									方案名称：
								</td>
								<td>
									<input name="schemeName" type="text" id="txtSchemename" />
								</td>
								<td></td>
							</tr>
							<tr>
								<td colspan="3" class="emptyRowHeight"></td>
							</tr>
							<tr>
								<td width="80px">
									控制模式：
								</td>
								<td>
									<table width="100%" border="0" cellspacing="0" cellpadding="0" style="font-size:12px;">
										<tr>
											<td>
												<input name="rd1" type="radio" value="1" readonly="readonly"
													disabled="disabled" />
												定时
											</td>
											<td>
												<input name="rd1" type="radio" value="2" readonly="readonly"
													disabled="disabled" />
												感应
											</td>
											<td>
												<input name="rd1" type="radio" value="3" readonly="readonly"
													disabled="disabled" />
												自适应
											</td>
											<td>
												<input name="rd1" type="radio" value="4" readonly="readonly"
													disabled="disabled" />
												干线
											</td>
											<td>
												<input name="rd1" type="radio" value="5" readonly="readonly"
													disabled="disabled" />
												区域协调
											</td>
											<td>
												<input name="rd1" type="radio" value="7" readonly="readonly"
													disabled="disabled" />
												黄闪
											</td>
											<td>
												<input name="rd1" type="radio" value="6" readonly="readonly"
													disabled="disabled" />
												灭灯
											</td>
										</tr>
									</table>
								</td>
								<td width="10"></td>
							</tr>
							<tr>
								<td colspan="3" class="emptyRowHeight"></td>
								<td></td>
							</tr>

							<tr>								
								<td>
									<!-- <select id="personpassmode" name="personpassmode"
										disabled="disabled">
										<option value="">
											请选择
										</option>
										<option value="0">
											无
										</option>
										<option value="1">
											行人过街
										</option>
										<option value="2">
											行人二次过街
										</option>
									</select>-->
									<a class="button" href="javascript:openSelect()"
										style="width: 90px;" id="btnPhase"> <span
										class="Select1 icon"></span>选择相序表</a>
								</td>
								<td>

								</td>

							</tr>
							<tr>
								<td colspan="3" class="emptyRowHeight"></td>
							</tr>
							<tr>
								<td colspan="2" class="emptyRowHeight">
									<div id="divtt">
										<table id="objlist">
										</table>
									</div>
								</td>
								<td></td>
							</tr>
						</table>

					</td>
					<td class="operatelistarea" valign="top">
						<div class="operatetitle" style="width: 275px">
							方案操作
						</div>
						<div>
							<br />
							<a class="button" href="javascript:Add('1')" style="width:110px;"><span
								class="Configuration icon"></span>增加定时方案 </a>
							
							<a class="button" href="javascript:Add('2')" style="width:110px;"><span
								class="Configuration icon"></span>增加感应方案 </a>
							<br />
							<br />
							<!-- <a class="button" href="javascript:Add('3')" style="width:115px;"><span
								class="Configuration icon"></span>增加自适应方案 </a> -->
							
							<a class="button" href="javascript:Add('4')" style="width:110px;"><span
								class="Configuration icon"></span>增加干线方案 </a>
							<a class="button" href="javascript:Add('5')" style="width:110px;"><span
								class="Configuration icon"></span>增加区域方案 </a>
							<br />
							<br />
							
							
							<a class="button" href="javascript:rightSet()" style="width:110px;"><span
								class="Configuration icon"></span>修改当前方案 </a>
							<br />
							<br />
							<a class="button" href="javascript:readscheme()" style="width:110px;"><span
								class="ReadScheme icon"></span>读取信号机方案</a>
						
							<a class="button" href="javascript:writescheme()" style="width:110px;"><span
								class="WriteScheme icon"></span>&nbsp;下发当前方案</a>
							<br />
							<br />
	
						</div>
						<div class="operatetitle" style="width: 275px">
							方案列表
						</div>
						<div class="operatelist">
							<table cellpadding="0" cellspacing="0" border="0"
								class="operatelisttable" id="fangan_right_tt">
							</table>
						</div>
					</td>
				</tr>
			</table>
			<div class="bottomButton">
				<a href="javascript:save()" class="button" style="width: 70px;"><span
					class="book icon"></span>保&nbsp;&nbsp;存</a>
			
			</div>
			<div id="winSelect">
			</div>
		</div>
	</body>
	<script type="text/javascript"> 
//var selpersonmode = document.getElementById("personpassmode");
	var sigid;
	var shape;
	$(function(){ 
		sigid = <%=request.getParameter("SIGID")%>   
		LoadCrossInfo(); 
		 showTable();
		 showTable();
		 tableinit();
		 tableinit();
	})
	
	var signalIP;
	var signalPort;
	var signalntcip;
	function LoadCrossInfo(){
        var url = 'Signal!LoadCrossInfo.action?SIGNALID='+sigid;
		$.post(url, function(data) {	
			
			shape = data.crosstype;
			signalIP = data.ip;
			signalPort= data.port;
			//2  NTCIP
			signalntcip = data.ntcip;
		});
	}
	
	function openSelect()
	{	  
		openWin('#winSelect', '选择相位相序', 850, 550, '../../Control/SignalControl/SchemeSelect.jsp');					
	}
	
    function clearOption()
    {      
     	document.getElementById("selStagetable").options.length = 0;
    }
    

    function Add(mode)
    {   
   
    	$.post("Signalscheme!LoadLastedScheme.action?SIGID="+sigid+"&controlmode="+mode,function(data)
	    { 
    		document.getElementById("txtSchemeid").value=data.newid;
        	edit(mode);
        
        });
    }
    function rightSet()
    {
       	var row = $('#fangan_right_tt').datagrid('getSelected');
       	var index = $('#fangan_right_tt').datagrid('getRowIndex',row);
         if (index!=0){
         	var rows = $('#fangan_right_tt').datagrid('getRows');
         	if (index!=0&&index!=50&&index!=100&&index!=150&&index!=200){
         	if (rows[index-1].isAvailable!='1'){
         		alert('前面有未设置的配时方案,请检查！');
         		return;
         	}}
         }
		 if (row) {
		  document.getElementById("txtSchemeid").value = row.schemeid;
	
		  edit(row.controlmodeid);
	     }
	     else
	     {
	        alert("请先选择数据");
	     }
						     	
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
           
	       $.post("Signalscheme!LoadJsonListEx.action?SIGID="+$("#sigid").val(),function(data)
	           {   
	            $('#fangan_right_tt').datagrid({
						width:275,
						height:240,
						fitColumns:true,
						rownumbers:false,
						singleSelect:true,
						columns:[[  
									{field:'schemeid',hidden:true},
						            {field:'writecode',title:'方案编号',width:85}, 
						            {field:'name',title:'方案名称',width:85}, 
						            {field:'controlmodeid',title:'控制模式ID',hidden:true} ,
        							{field:'controlmode',title:'控制模式',width:85} ,
        							{field:'isAvailable',title:'状态',formatter:ableFormatter,width:40}
    							]]//,    							
			 			/*onClickRow: function(){
							var row = $('#fangan_right_tt').datagrid('getSelected');
							 if (row) {
							  id=row.schemeid;
						     }
						     	edit(row.controlmodeid);
						 	}	*/					
						});
            
			  		$('#fangan_right_tt').datagrid("loadData",data);           
	           
	           });           
           } 
           
   function clear()
   {
        //清空原有数据
		            var item = $('#objlist').datagrid('getRows');
		            if (item) {
		                for (var i = item.length - 1; i >= 0; i--) {
		                    var index = $('#objlist').datagrid('getRowIndex', item[i]);
		                    $('#objlist').datagrid('deleteRow', index);
		                }
		            }
		          
		            //$('#objlist').datagrid('loadData', { total: 0, rows: [{"stageid":"0"},{},{},{}] });  
   } 
   function tableinit()
   {
            var lastIndex= "undefined";
   			$('#objlist').datagrid({			
			fitColumns:false,
			rownumbers:false,
			singleSelect:true,
			width:680,
			height:350,
			//toolbar:[{
			//    text:'添加完成',
			//		iconCls:'icon-save',
			//		handler:function(){
			//			$('#objlist').datagrid('acceptChanges');
			//		}}
			//		],
				onBeforeLoad:function(){
					$(this).datagrid('rejectChanges');
				},
				onClickRow:function(rowIndex){
					//if (lastIndex != rowIndex){
					  
						$('#objlist').datagrid('endEdit', lastIndex);
						$('#objlist').datagrid('beginEdit', rowIndex);
					//}
					 lastIndex = rowIndex;
					 
					 // has person light
					 var rowsTT = $("#objlist").datagrid("getRows");
					 if (
					 (rowsTT[rowIndex].nlight.substring(3, 4) == "1")
					 ||(rowsTT[rowIndex].elight.substring(3, 4) == "1")
					 ||(rowsTT[rowIndex].slight.substring(3, 4) == "1")
					 ||(rowsTT[rowIndex].wlight.substring(3, 4) == "1")
					 )
				      {  	
				          $('#objlist').datagrid('showColumn','peddalay');
		       			  $('#objlist').datagrid('showColumn','pedgreen'); 
		      			  $('#objlist').datagrid('showColumn','pedgreenflash'); 
		       			  $('#objlist').datagrid('showColumn','pedearlyend');
		       			  $('#objlist').datagrid('showColumn','personbutton');
		       			   
				      }
				      else 
				      {
				          $('#objlist').datagrid('hideColumn','peddalay');
		       			  $('#objlist').datagrid('hideColumn','pedgreen'); 
		      			  $('#objlist').datagrid('hideColumn','pedgreenflash'); 
		       			  $('#objlist').datagrid('hideColumn','pedearlyend'); 
		       			  $('#objlist').datagrid('hideColumn','personbutton');
				      }
					
				},
			columns:[[  
			 			{field:'phaseno',title:'相位',width:60},
			            {
						    field: 'Phasepic',
						    title: '相位图',
						    width: 96,
						    formatter: function (value, row, index) {
						        var retvalue = "";
								
								var imgurl = "../../../";
								
								if(row.nlight && row.elight && row.slight && row.wlight && shape)
						        retvalue = PaintHtml80(row.nlight, row.elight, row.slight, row.wlight, imgurl,shape);
						        
						        return retvalue;
						    }
						},
			 			{field:'phasename',title:'相位名称',hidden:true},
    					{field:'nlight',title:'北向灯组',hidden:true},
    					{field:'elight',title:'东向灯组',hidden:true},
    					{field:'slight',title:'南向灯组',hidden:true},
    					{field:'wlight',title:'西向灯组',hidden:true},
    					{field:'seq',title:'序号',hidden:true} , 
					    {field:'stageid',title:'ID',hidden:true},
		                {field:'greentime',title:'绿灯',width:60,editor:{type:'numberbox',options:{min:0,max:120,value:0}},hidden:true}, 
		                {field:'greenflashtime',title:'绿闪',width:60,editor:{type:'numberbox',options:{min:0,max:5,value:0}},hidden:true},
		                {field:'mingreen',title:'最小绿灯',width:60,editor:{type:'numberbox',options:{min:0,max:120,value:0}},hidden:true},
		                {field:'maxgreen',title:'最大绿灯',width:60,editor:{type:'numberbox',options:{min:0,max:120,value:0}},hidden:true},
		                {field:'senseinterval',title:'感应间隔',width:60,editor:'numberbox',hidden:true},
						{field:'yellowtime',title:'黄灯',width:60,editor:{type:'numberbox',options:{min:0,max:10,value:0}},hidden:true},
						{field:'allredtime',title:'全红',width:60,editor:{type:'numberbox',options:{min:0,max:5,value:0}},hidden:true},
						{field:'pedgreen',title:'行绿时间',width:60,editor:'numberbox',hidden:true},
						{field:'pedgreenflash',title:'行闪时间',width:60,editor:'numberbox',hidden:true},
						{field:'pedearlyend',title:'行人早断',width:60,editor:'numberbox',hidden:true},
						{field:'peddalay',title:'行人迟起',width:60,editor:'numberbox',hidden:true},				
						{field:'personbutton',title:'行人按钮',hidden:true,width:60,formatter:ableFormatter,editor:{type:'checkbox',options:{
		            		on:'1',
		            		off:'0'}}
		          		},	
						
						{field:'iscoor',title:'协调相位',hidden:true,width:60,formatter:ableFormatter,editor:{type:'checkbox',options:{
		            		on:'1',
		            		off:'0'}}
		          		},
						{field:'coortime',title:'相位差',width:60,editor:{type:'numberbox',options:{min:0,max:120,value:0}},hidden:true}
						]]			
    									
						});
						$('#objlist').datagrid('loadData', { total: 0, rows: [{"stageid":""}] }); 
						//$('#objlist').datagrid('loadData', { total: 0, rows: [{"stageid":"0"},{},{},{}] }); 
						
   }
   
 function ableFormatter(value){  
    	var s;
    	if(value=='1') {
			s ='<img src="../../../Image/Enable32.png" style="width:24px;height:24px;"/>';
        } else {
        	s ='<img src="../../../Image/Disable32_1.png" style="width:24px;height:24px;"/>';
        }
        return s;
    }
   function edit(controlmodeid)
   {
   		var id = document.getElementById("txtSchemeid").value;
         $("#divtt").show();
         //selpersonmode.disabled="disabled";
         document.getElementById("btnPhase").style.display="";
         var radios = document.getElementsByName("rd1");
	           for(var i = 0; i < radios.length; i++){
	                if(radios[i].value==controlmodeid){
	                   radios[i].checked = true;
	                    break;
	                }
	            }	            
	       
	      ////selStagetable.selectedIndex = 0;         
		
        $('#objlist').datagrid('loadData', { total: 0, rows: [] }); 
        var url = 'Signalscheme!LoadJsonBusiness.action';
			
			var params = {
				SIGNALSCHEMEID : id
			};
			$.post(url, params, function(data) {
			 	//document.getElementById("txtSchemeid").value = id;
	            document.getElementById("txtSchemename").value = data.name;
	            /*for(var i=0;i<selpersonmode.options.length;i++)
	            {
	                if(selpersonmode.options[i].value==data.personpassmode)
	                   selpersonmode.options[i].selected="selected";
	            }*/
	            
				$('#objlist').datagrid('loadData', data);
				
				
			});	
			
		   if(controlmodeid=="1")
		   {
		       //selpersonmode.disabled=false;
		       
		       $('#objlist').datagrid('showColumn','greentime');
		       $('#objlist').datagrid('showColumn','greenflashtime'); 
		       $('#objlist').datagrid('hideColumn','mingreen'); 
		       $('#objlist').datagrid('hideColumn','maxgreen'); 
		       $('#objlist').datagrid('hideColumn','senseinterval'); 
		       $('#objlist').datagrid('showColumn','yellowtime'); 
		       $('#objlist').datagrid('showColumn','allredtime'); 		       
			   $('#objlist').datagrid('hideColumn','iscoor'); 
			   $('#objlist').datagrid('hideColumn','coortime'); 
		   }
		   else if(controlmodeid=="2" || controlmodeid=="3" )
		   {
		       $('#objlist').datagrid('hideColumn','greentime');
		       $('#objlist').datagrid('showColumn','greenflashtime'); 
		       $('#objlist').datagrid('showColumn','mingreen'); 
		       $('#objlist').datagrid('showColumn','maxgreen'); 
		       $('#objlist').datagrid('showColumn','senseinterval'); 
		       $('#objlist').datagrid('showColumn','yellowtime'); 
		       $('#objlist').datagrid('showColumn','allredtime'); 		       
			   $('#objlist').datagrid('hideColumn','iscoor'); 
			   $('#objlist').datagrid('hideColumn','coortime'); 
		   }
		   else if(controlmodeid=="4")
		   {
		       $('#objlist').datagrid('showColumn','greentime');
		       $('#objlist').datagrid('showColumn','greenflashtime'); 
		       $('#objlist').datagrid('hideColumn','mingreen'); 
		       $('#objlist').datagrid('hideColumn','maxgreen'); 
		       $('#objlist').datagrid('hideColumn','senseinterval'); 
		       $('#objlist').datagrid('showColumn','yellowtime'); 
		       $('#objlist').datagrid('showColumn','allredtime'); 		       
			   $('#objlist').datagrid('showColumn','iscoor');
			   $('#objlist').datagrid('showColumn','coortime');  
		   }
		   else if(controlmodeid=="5")
		   {
		       $('#objlist').datagrid('showColumn','greentime');
		       $('#objlist').datagrid('showColumn','greenflashtime'); 
		       $('#objlist').datagrid('hideColumn','mingreen'); 
		       $('#objlist').datagrid('hideColumn','maxgreen'); 
		       $('#objlist').datagrid('hideColumn','senseinterval'); 
		       $('#objlist').datagrid('showColumn','yellowtime'); 
		       $('#objlist').datagrid('showColumn','allredtime'); 		       
			   $('#objlist').datagrid('hideColumn','iscoor');
			   $('#objlist').datagrid('hideColumn','coortime');  
		   }
		   if(controlmodeid!=6 && controlmodeid!=7)
		   {
		   
		       var url = 'signallights!HasPersonlights.action';
		       var params = {
				SIGID : $("#sigid").val()
			};
		       $.post(url, params, function(data) {	
		             	 	
				});	
		   }
		   else
		   {
		      $("#divtt").hide();
		      document.getElementById("btnPhase").style.display="none";
		   }
                
      }
  	    
      function save()
      {    
      		$('#objlist').datagrid('acceptChanges');
           var schemeid = document.getElementById("txtSchemeid").value;
           var schemename = document.getElementById("txtSchemename").value;
           var personpassmode = 0;//selpersonmode.options[selpersonmode.selectedIndex].value;
           //var stageID = selStagetable.options[selStagetable.selectedIndex].value;
           var radios = document.getElementsByName("rd1");
           var controlmode;
             for(var i = 0; i < radios.length; i++){
	                if(radios[i].checked==true){
	                   controlmode = radios[i].value;
	                    break;
	                }
	            }
			if (schemename==""||schemename==null){
				alert("方案名称不能为空！");
				return;
			}
			var rowsTT = $("#objlist").datagrid("getRows"); 
			if (rowsTT.length==0){
				alert("方案表不能为空！");
				return;
			}
		   var flag = document.getElementById("flag").value;
           if(controlmode!=6 && controlmode!=7)
           {       
                   var coorcount = 0;
		           var jsonvar='{"signalstagetable":['; 
		           //var rowsTT = $("#objlist").datagrid("getRows"); 
				   for(var i=0;i<rowsTT.length;i++)
					{
					    var index = i+1;
						if (rowsTT[i].nlight=="000000000000"&&rowsTT[i].elight=="000000000000"&&rowsTT[i].slight=="000000000000"&&rowsTT[i].wlight=="000000000000")
	            		{
	            			alert("第"+index+"行相位图不能为空！");
	            			return;
	            		}
						if (controlmode==1){
							if (rowsTT[i].greentime==undefined||rowsTT[i].greenflashtime==undefined||rowsTT[i].yellowtime==undefined||rowsTT[i].allredtime==undefined)//||rowsTT[i].greentime==""||rowsTT[i].greenflashtime==""||rowsTT[i].yellowtime==""||rowsTT[i].allredtime==""){
	            			{	alert("第"+index+"行数据不能为空！");
	            				return;
							}
						}
						if (controlmode==2||controlmode==3){
							if (rowsTT[i].greenflashtime==undefined||rowsTT[i].mingreen==undefined||rowsTT[i].maxgreen==undefined||rowsTT[i].senseinterval==undefined||rowsTT[i].yellowtime==undefined||rowsTT[i].allredtime==undefined )//||rowsTT[i].greenflashtime==""||rowsTT[i].mingreen==""||rowsTT[i].maxgreen==""||rowsTT[i].senseinterval==""||rowsTT[i].yellowtime==""||rowsTT[i].allredtime==""){
							{	alert("第"+index+"行数据不能为空！");
	            				return;
							}
						}
						if (controlmode==4){
							if (rowsTT[i].greentime==undefined||rowsTT[i].greenflashtime==undefined||rowsTT[i].yellowtime==undefined||rowsTT[i].allredtime==undefined )//||rowsTT[i].greentime==""||rowsTT[i].greenflashtime==""||rowsTT[i].yellowtime==""||rowsTT[i].allredtime==""){
	            			{	alert("第"+index+"行数据不能为空！");
	            				return;
							}
							else  if (rowsTT[i].iscoor!=undefined&&rowsTT[i].iscoor!=""&&rowsTT[i].iscoor!="0"){
								coorcount = coorcount + 1;
							}
						}
 						if (controlmode==5){
							if (rowsTT[i].greentime==undefined||rowsTT[i].greenflashtime==undefined||rowsTT[i].yellowtime==undefined||rowsTT[i].allredtime==undefined )//||rowsTT[i].greentime==""||rowsTT[i].greenflashtime==""||rowsTT[i].yellowtime==""||rowsTT[i].allredtime==""){
	            			{	alert("第"+index+"行数据不能为空！");
	            				return;
							}
						}
						 if ((
					 (rowsTT[i].nlight.substring(3, 4) == "1")
					 ||(rowsTT[i].elight.substring(3, 4) == "1")
					 ||(rowsTT[i].slight.substring(3, 4) == "1")
					 ||(rowsTT[i].wlight.substring(3, 4) == "1")
					 )&&( (controlmode!=2)&&(controlmode!=3)))
						{
							var result = parseInt(rowsTT[i].pedgreen)+parseInt(rowsTT[i].pedgreenflash)+parseInt(rowsTT[i].pedearlyend)+parseInt(rowsTT[i].peddalay);
							if (result!=rowsTT[i].greentime){
								alert("第"+index+"行绿灯时间与行人绿灯+行人绿闪+行人迟起+行人早断时间不相同！");
	            				return;
							}
						}
						
						 if(i==0) 
						 {				 	
						 	if(rowsTT[i].stageid==null || rowsTT[i].stageid=="")
						 	jsonvar+='{"phaseno":"'+rowsTT[i].phaseno+'"';
						 	else
						 	jsonvar+='{"phaseno":"'+rowsTT[i].phaseno+'"';
						 }					 
				         else 
				         {
				            if(rowsTT[i].stageid==null || rowsTT[i].stageid=="")
				         	jsonvar+=',{"phaseno":"'+rowsTT[i].phaseno+'"';
				         	else
				         	jsonvar+=',{"phaseno":"'+rowsTT[i].phaseno+'"';
				         }	
				         jsonvar+=',"phasename":"'+rowsTT[i].phasename
						 +'","nlight":"'+rowsTT[i].nlight+'","elight":"'+rowsTT[i].elight+'","slight":"'+rowsTT[i].slight+'","wlight":"'+rowsTT[i].wlight+'","seq":"'+rowsTT[i].seq+'"';
					
					     
					     jsonvar+=',"greentime":"'+rowsTT[i].greentime+'","greenflashtime":"'+rowsTT[i].greenflashtime
						 +'","yellowtime":"'+rowsTT[i].yellowtime+'","allredtime":"'+rowsTT[i].allredtime+
						 '","pedgreen":"'+rowsTT[i].pedgreen+'","pedgreenflash":"'+rowsTT[i].pedgreenflash+'","pedearlyend":"'+rowsTT[i].pedearlyend+'","personbutton":"'+rowsTT[i].personbutton+ 
						 '","peddalay":"'+rowsTT[i].peddalay+'","maxgreen":"'+rowsTT[i].maxgreen+'","mingreen":"'+rowsTT[i].mingreen+'","iscoor":"'+rowsTT[i].iscoor+'","coortime":"'+rowsTT[i].coortime+'","senseinterval":"'+rowsTT[i].senseinterval+'"}';
					
					     
					}
					if (controlmode==4){
						if (coorcount==0){
							alert("必须设置协调相位！");
		            		return;
						}else if (coorcount>1){
							alert("只能设置一个协调相位！");
	            			return;
						}
						
					}
				
	            jsonvar+='],"name":"'+schemename+'","isavailable":"1","personpassmode":"'+personpassmode+'"}';
			   //alert(jsonvar);
			   var url = 'Signalscheme!Update.action?SIGNALSCHEMEID='+schemeid+'&type=normal&controlmode='+controlmode;
		       var params = {
		            jsonObjects:jsonvar
		         };
	         }
	         else
	         {
	           var url = 'Signalscheme!Update.action?SIGNALSCHEMEID='+schemeid+'&type=yellowOver&controlmode='+controlmode;
		        var params = {
		       name:schemename	                      
		         };
	         }

            $.post('Signalscheme!CheckValidate.action?SIGNALSCHEMEID='+schemeid,params,function(data)
	           {   
	                if (data.pass!="")
	                {
	                    alert(data.pass);
	                }else{
			            $.getJSON(url,params,function(data) {
						    alert("方案设置成功！");
						    //刷新列表的该方案记录信息
						     showTable();						
						}); 
	                }
	           });
	       
      		//CloseWin();
      }
    function UpdateSchemNo()
    {
         var url = 'Signalscheme!updateSchemeNo.?SIGID='+SIGID
         $.post(url,function (data){
         	var rowright = $("#fangan_right_tt").datagrid("getRows"); 
			for (var i=0;i< rowright.length;i++){
				if(rowright[i].schemeid== schemeid){
				    $("#fangan_right_tt").datagrid("getRows")[i].available = '1';
					return;
				}
			}
         
         });
    }
    function writescheme(){
    	var row = $('#fangan_right_tt').datagrid('getSelected');
    	if (!row){
    		alert('请选择列表数据！');
    		return;
    	}
		document.getElementById("txtSchemeid").value = row.schemeid;
        //save();
        
		var SIGID = $("#sigid").val();
		var SCHEMEID = document.getElementById("txtSchemeid").value;
		var jsonObjects;
        var url = 'communication!WriteScheme.action?SIGID='+SIGID+'&SCHEMEID='+SCHEMEID;
        if (signalntcip=="2"){
        	url = 'communication2!WriteScheme.action?SIGID='+SIGID+'&SCHEMEID='+SCHEMEID;
        }
        var params = {
            jsonObjects: jsonObjects
        };
        $.post(url, params,function (data) {
			if (data.success=="ok"){
            	alert('下发方案成功！');
            }else{
				alert('下发方案失败！');      
            }
        });
	}
	
	function readscheme(){
		var row = $('#fangan_right_tt').datagrid('getSelected');
    	if (!row){
    		alert('请选择列表数据！');
    		return;
    	}
		document.getElementById("txtSchemeid").value = row.schemeid;
	    var SIGID = $("#sigid").val();
		var SCHEMEID = document.getElementById("txtSchemeid").value;
		var jsonObjects; 
        var url = 'communication!ReadScheme.action?SIGID='+SIGID+'&SCHEMEID='+SCHEMEID;
        if (signalntcip=="2"){
        	url = 'communication2!ReadScheme.action?SIGID='+SIGID+'&SCHEMEID='+SCHEMEID;
        }	
        var params = {
            jsonObjects: jsonObjects
        };
        $.post(url, params,function (data) {
            //alert(JSON.stringify(data));
			if (data.success=="ok"){
			    rightSet();
            	alert('读取方案成功！');
            	
            }else{
				alert('读取方案失败！');      
            }
        });
  
	}
	
	function writeallscheme(){
		var SIGID = $("#sigid").val();
		//写所有信号机方案
		var jsonObjects;
        var url = 'communication!WriteAllScheme.action?SIGID='+SIGID;
        var params = {
            jsonObjects: jsonObjects
        };
        //alert(jsonObjects);
        $.post(url, params,function (data) {
            //alert(JSON.stringify(data));
			if (data.success=="ok"){
            	alert('下发所有方案成功！');
            }else{
				alert('下发所有方案失败！');      
            }
        });
	}
	
    function readallscheme(){
    	var SIGID = $("#sigid").val();
		var jsonObjects; 
        var url = 'communication!ReadAllScheme.action?SIGID='+SIGID;
        var params = {
            jsonObjects: jsonObjects
        };
        $.post(url, params,function (data) {
            //alert(JSON.stringify(data));
			if (data.success=="ok"){
            	alert('读取所有方案成功！');
            }else{
				alert('读取所有方案失败！');      
            }
        });
    }
	</script>
</html>
