<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<%
	String path = request.getContextPath();
%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
	<head>
		<title>路口渠化</title>
		<meta http-equiv="pragma" content="no-cache">
		<meta http-equiv="cache-control" content="no-cache">
		<meta http-equiv="expires" content="0">
		<meta http-equiv="keywords" content="keyword1,keyword2,keyword3">
		<meta http-equiv="description" content="This is my page">

	</head>
	<body>
		<table width="100%" border="0" cellspacing="0" cellpadding="0">
			<tr>
				<td class="emptyRowHeight" colspan="2">
				</td>
			</tr>
			<tr>
			    <td width="30px"></td>
				<td>
						<div>
							路口名称：
							<input id="txtCrossName" name="crossname" type="text"
								readonly="readonly" />
						</div>
				</td>
			</tr>
			<tr>
				<td class="emptyRowHeight" colspan="2">
				
				</td>
			</tr>
			<tr>
			    <td width="30px"></td>
				<td>
					<table id="tbrouteRelate">
					 
				    </table>
				</td>
			</tr>
		</table>
		<div id="win">
			<table id="tbchannel">			 
		    </table>
		</div> 
		<div class="bottomButton">
			<a href="javascript:save()" class="button" style="width:70px;"><span class="book icon"></span>保&nbsp;&nbsp;存</a>
    		<a href="javascript:close()" class="button" style="width:70px;"><span class="cross icon"></span>取&nbsp;&nbsp;消</a>
		</div>
	</body>
<script type="text/javascript">
   $(function(){    
     intiBaseInfo();
     LoadTabelInfo();
   });
   function intiBaseInfo()
   {
      $("#txtCrossName").val(crossname);
   }
  
   function isOut(val,row)
   {
     	 if(val==0)
		  {
			  return '<span>出口</span>';
		  }
		  if(val==1)
		  {
			  return '<span>入口 </span>';
		  }
		  
   }
   function formatdirectionInPage(val,row)
	{
		  if(val==1)
		  {
			  return '<span>北  </span>';
		  }
		  if(val==4)
		  {
			  return '<span>东 </span>';
		  }
		  if(val==7)
		  {
			  return '<span>南</span>';
		  }
		  if(val=='A')
		  {
			  return '<span>西 </span>';
		  }
		 
    }
	var direction = [
		    {direction:'1',name:'北'},
		    {direction:'4',name:'东'},
		    {direction:'7',name:'南'},
		    {direction:'A',name:'西'}
		];
	function directionFormatter(value){			
			for(var i=0; i<direction.length; i++){
				if (direction[i].direction == value) return direction[i].name;
			}
			
			return value;
		}
	
	var channl;
	function GetChannlData(shap,dir,isin){	
	    if (isin=='0'){
	    	channl = [
						    {channlid:'1',channlname:'直行'}
					
					];
	    }
	    else{			
			switch(shap){
				case "1": //十字路口
					channl = [
						    {channlid:'1',channlname:'直行'},
						    {channlid:'2',channlname:'左转'},
						    {channlid:'3',channlname:'右转'},
						    {channlid:'4',channlname:'掉头'},
						    {channlid:'5',channlname:'行人'},
						    {channlid:'6',channlname:'非机动车'},
						    {channlid:'A',channlname:'直行+左转'},						  
						    {channlid:'B',channlname:'直行+左转+掉头'},
						    {channlid:'C',channlname:'直行+右转'}
					];
				break;
				case "2": //南丁
					switch(dir){
						case 1:			
							channl = [
							    {channlid:'2',channlname:'左转'},
							    {channlid:'3',channlname:'右转'},
							    {channlid:'4',channlname:'掉头'},
							    {channlid:'5',channlname:'行人'},
							    {channlid:'6',channlname:'非机动车'}
							];
						break;
						case 4:
							channl = [
							    {channlid:'1',channlname:'直行'},
							    {channlid:'3',channlname:'右转'},
							    {channlid:'4',channlname:'掉头'},
							    {channlid:'5',channlname:'行人'},
							    {channlid:'6',channlname:'非机动车'},
							    {channlid:'C',channlname:'直行+右转'},
							    
							];
						break;
						case "A":
							channl = [
							    {channlid:'1',channlname:'直行'},
							    {channlid:'2',channlname:'左转'},
							    {channlid:'4',channlname:'掉头'},
							    {channlid:'5',channlname:'行人'},
							    {channlid:'6',channlname:'非机动车'},
							    {channlid:'A',channlname:'直行+左转'},
							    {channlid:'B',channlname:'直行+左转+掉头'}
							];
						break;
						case 7:
							channl = [];
						break;
					}					
				break;
				case "5": //西丁
					switch(dir){
						case 1:
							channl = [
							    {channlid:'1',channlname:'直行'},
							    {channlid:'2',channlname:'左转'},
							    {channlid:'4',channlname:'掉头'},
							    {channlid:'5',channlname:'行人'},
							    {channlid:'6',channlname:'非机动车'},
							    {channlid:'A',channlname:'直行+左转'},
							    {channlid:'B',channlname:'直行+左转+掉头'}
							];
						break;
						case 4:
							channl = [
							    {channlid:'2',channlname:'左转'},
							    {channlid:'3',channlname:'右转'},
							    {channlid:'4',channlname:'掉头'},
							    {channlid:'5',channlname:'行人'},
							    {channlid:'6',channlname:'非机动车'}
							];
						break;
						case 7:
							channl = [
							    {channlid:'1',channlname:'直行'},
							    {channlid:'3',channlname:'右转'},
							    {channlid:'4',channlname:'掉头'},
							    {channlid:'5',channlname:'行人'},
							    {channlid:'6',channlname:'非机动车'},
							    {channlid:'C',channlname:'直行+右转'},
							];
						break;
						case "A":
							channl = [];
						break;
					}			
				break;
				case "3": //北丁
					switch(dir){
						case 4:
							channl = [
							    {channlid:'1',channlname:'直行'},
							    {channlid:'2',channlname:'左转'},
							    {channlid:'4',channlname:'掉头'},
							    {channlid:'5',channlname:'行人'},
							    {channlid:'6',channlname:'非机动车'},
							    {channlid:'A',channlname:'直行+左转'},
							    {channlid:'B',channlname:'直行+左转+掉头'}
							];
						break;
						case 7:
							channl = [
							    {channlid:'2',channlname:'左转'},
							    {channlid:'3',channlname:'右转'},
							    {channlid:'4',channlname:'掉头'},
							    {channlid:'5',channlname:'行人'},
							    {channlid:'6',channlname:'非机动车'}
							];
						break;
						case "A":
							channl = [
							    {channlid:'1',channlname:'直行'},
							    {channlid:'3',channlname:'右转'},
							    {channlid:'4',channlname:'掉头'},
							    {channlid:'5',channlname:'行人'},
							    {channlid:'6',channlname:'非机动车'},
							    {channlid:'C',channlname:'直行+右转'},
							];
						break;
						case 1:
							channl = [];
						break;
					}		
				break;
				case "4": //东丁
					switch(dir){
						case 1:
							channl = [
							    {channlid:'1',channlname:'直行'},
							    {channlid:'3',channlname:'右转'},
							    {channlid:'4',channlname:'掉头'},
							    {channlid:'5',channlname:'行人'},
							    {channlid:'6',channlname:'非机动车'},
							    {channlid:'C',channlname:'直行+右转'},
							];
						break;
						case 7:
							channl = [
							    {channlid:'1',channlname:'直行'},
							    {channlid:'2',channlname:'左转'},
							    {channlid:'4',channlname:'掉头'},
							    {channlid:'5',channlname:'行人'},
							    {channlid:'6',channlname:'非机动车'},
							    {channlid:'A',channlname:'直行+左转'},
							    {channlid:'B',channlname:'直行+左转+掉头'}
							];
						break;
						case "A":
							channl = [
							    {channlid:'2',channlname:'左转'},
							    {channlid:'3',channlname:'右转'},
							    {channlid:'4',channlname:'掉头'},
							    {channlid:'5',channlname:'行人'},
							    {channlid:'6',channlname:'非机动车'}
							];
						break;
						case 4:
							channl = [];
						break;
					}		
				break;
				case "6": //东西行人
					switch(dir){						
						case 1:
							channl = [
							    {channlid:'1',channlname:'直行'},
							    {channlid:'4',channlname:'掉头'},
							    {channlid:'5',channlname:'行人'},
							    {channlid:'6',channlname:'非机动车'}
							];
						break;
						case "A":
							channl = [
							    {channlid:'1',channlname:'直行'},
							    {channlid:'4',channlname:'掉头'},
							    {channlid:'5',channlname:'行人'},
							    {channlid:'6',channlname:'非机动车'}
							];
						break;
					}		
				break;
				case "7": //南北形容呢
					switch(dir){						
						case 4:
							channl = [
							    {channlid:'1',channlname:'直行'},
							    {channlid:'4',channlname:'掉头'},
							    {channlid:'5',channlname:'行人'},
							    {channlid:'6',channlname:'非机动车'}
							];
						break;
						case 7:
							channl = [
							    {channlid:'1',channlname:'直行'},
							    {channlid:'4',channlname:'掉头'},
							    {channlid:'5',channlname:'行人'},
							    {channlid:'6',channlname:'非机动车'}
							];
						break;
					}		
				break;
				default: break;
			}
		}	
		return channl;
	}
		      	   
	function channlFormatter(value){
			for(var i=0; i<channl.length; i++){
				if (channl[i].channlid == value) return channl[i].channlname;
			}
			return value;
		}
	var editIndex = undefined;
	var editchanelIndex = undefined;
	var editeflag="save";
	var editechanelflag="save";
	var jsonObjects="";
	var jsonarr="";
    var lasteditid= undefined;
    function LoadTabelInfo()
    {    
	  var params = {
            crossid:$("#crossid").val(),
            shape:$("#shap").val()
         }; 
      	$.post("cross!LoadJsonInit.action",params,function(data)
        {    
            $('#tbrouteRelate').datagrid({
						width:550,
						heigth:330,
						fitColumns:true,
						rownumbers:true,
						singleSelect:true,
						sortName:'direction',          
                        sortOrder:'desc', 
                        remoteSort: false,
						columns:[[  
									{field:'routeid',hidden:true}, 
						            {field:'itemid',title:'ID',width:100,hidden:true}, 
						            {field:'direction',title:'方向',width:150,formatter:directionFormatter ,
										  sorter:function(a,b){
										     return (a<b?1:-1);										   
										}},
        						   /* {
										field : 'direction',
									    title : '方向',
									    width : 150,
										formatter:directionFormatter,
										editor:{
												type:'combobox',
												options:{
												valueField:'direction',
												textField:'name',
												data:direction
												
												}
									     }
									},*/
        							{
	        							field:'isIn',
	        							title:'出入口',
	        							width:100,
	        							formatter:isOut/*,
	        							editor:{type:'checkbox',options:{on:'1',off:'0'}}*/
        							},
        							{
	        							field:'lenthtocenter',
	        							title:'距中心距离',
	        							width:100,
	        							editor:{
		        							type:'numberbox',
		        							options:{precision:1}
	        							}
        							},
        							{
	        							field:'lanenum',
	        							title:'车道数',
	        							width:100,
	        							editor:{
	        								type:'numberbox',
	        								options: {
					                			min:1,
					                			max:7
					            			}
	        							}	        							
        							},
        							{
	        							field:'inchannel',
	        							title:'通道',
	        							width:100,
	        							formatter: function(val,row)
						                {            
						                   return '<input name="btnchannel" type="button"  value="配置"/>';                         
						                }
        							}
        							
    							]],
							
 			                onClickCell: function(index,field,value){ 			                        
                                     if(field=='inchannel')
                                     {
                                         $('#tbrouteRelate').datagrid('acceptChanges');
						  				 editeflag="save";
                                         $('#tbrouteRelate').datagrid('selectRow', index);
                                         var row = $('#tbrouteRelate').datagrid('getSelected');
                                         editIndex = index; 
                                                                                  
										if(row.lanenum>0){
											$('#win').window({  
											 width:250,  
											 height:250, 
											 title:'通道',
											 modal:true,
											 draggable: false,
											 minimizable:false,
											 maximizable:false,
											 resizable:false,
											 collapsible:false  
										 }); 
											
										$('#tbchannel').datagrid({
											width:230,
										    heigth:230,
											fitColumns:true,
											rownumbers:true,
											singleSelect:true,
											columns:[[  
			                                        {field:'chanelidex',title:'ID',width:100,hidden:true}, 
				        						    {
														field : 'channlid',
													    title : '方向',
													    width : 220,
														formatter:channlFormatter,
														editor:{
																type:'combobox',
																options:{
																	valueField:'channlid',
																	textField:'channlname',
																	data:GetChannlData(data.shap,row.direction,row.isIn)														
																}
													 	}
													}
					    					]],
											onClickRow : function(rowIndex, rowData) {
													       		$('#tbchannel').datagrid('beginEdit', rowIndex);
											
															},
													
						 			               
													toolbar : [  {
											iconCls : 'icon-save',
											handler : function() {
											   $('#tbchannel').datagrid('acceptChanges');
												   editechanelflag="save";
												   $('#tbrouteRelate').datagrid('beginEdit', editIndex);		
												   $('#tbrouteRelate').datagrid('getRows')[editIndex]['inchannel'] = setchannel(); 
												   $('#tbrouteRelate').datagrid('acceptChanges');
				 								   editeflag="save";
											}
										}, '-', {
											iconCls : 'icon-undo',
											handler : function() {
												$('#tbchannel').datagrid('rejectChanges');
											}
										}
										]
									});		
									var channels = value;
					
										if ((row.isIn =='0') ){
		                                  
										    for (var i=0;i< row.lanenum;i++)
											{
												if (i==0){
													channels='1';
												}else{
													channels = channels + '1';
												}
											}
										}
								
										loadLocal(channels,row.lanenum,row.isIn,data.shap,row.direction);
									}else
									{
									   alert("请先设置通道数");
									}							 
											
                                }else
                                {
                                  	if(lasteditid!=index){
										editIndex = index;
					
										$('#tbrouteRelate').datagrid('endEdit', lasteditid)
										lasteditid =index;
										$('#tbrouteRelate').datagrid('beginEdit', index);
									}					
                                }
                                    
                                }
                                 ,
							toolbar : [  {
					iconCls : 'icon-save',
					handler : function() {
					    $('#tbrouteRelate').datagrid('acceptChanges');
						  editeflag="save";
					}
				}, '-', {
					iconCls : 'icon-undo',
					handler : function() {
						$('#tbrouteRelate').datagrid('rejectChanges');
						editeflag="save";
						editIndex = undefined;  
					}
				}

				]
			});
            $('#tbrouteRelate').datagrid("loadData",data);
        });
    }
    
/*	function endChannelEditing() {
        if (editchanelIndex != undefined) {
                var ed = $('#tbchannel').datagrid('getEditor', {
                        index: editchanelIndex,
                        field: 'channlid'
                });
                var channlname = $(ed.target).combobox('getText');
                $('#tbchannel').datagrid('getRows')[editchanelIndex]['chanelidex'] = $(ed.target).combobox('getValue');
                $('#tbchannel').datagrid('getRows')[editchanelIndex]['channlname'] = channlname;
                $('#tbchannel').datagrid('endEdit', editchanelIndex);
                
                return true;
        }
         else {
                return false;
        }
	}*/
 function loadLocal(val,lannum,isin,shap,dir){ 
       var rows = [];  
       var data=[];
       
       if(val!="" && val!=undefined)
       {
			data = val.split("");
         	for(var i=0; i<data.length; i++){ 
	            rows.push({  
                 channlid: data[i]
             	});  
			} 
       }
 		if(lannum>data.length)
 		{    
 		     var len = lannum -data.length; 		     
 		     	     
 		     for(var i=0; i<len; i++){ 
                
                rows.push({  
                    channlid: ""
                });  
 			 }  			
 		}
 		
 		$('#tbchannel').datagrid('loadData', rows);
 		
 		if(lannum<data.length){
			if(rows.length>0){
				var len = data.length - lannum;
				
				for(var i=data.length-1;i>=lannum;i--){
					$('#tbchannel').datagrid('deleteRow', i);
				}
			}
		}
 	} 
function setchannel()
{
   var data = $('#tbchannel').datagrid('getData');
   var chnnld="";
   for(var i=0;i<data.rows.length;i++)
   {
      chnnld+=data.rows[i].channlid
   }
   return chnnld;

  
}
function save()
	{
             jsonObjects="";
             jsonarr="";
      		 var data = $('#tbrouteRelate').datagrid('getData');
           
              for(var i=0;i<data.rows.length;i++){  
              
	               var routeid= (data.rows[i].routeid!="") ? data.rows[i].routeid:"";
	               
	               var itemid = (data.rows[i].itemid!="" && data.rows[i].itemid!=undefined)?data.rows[i].itemid:"";

	               var inchannel=(data.rows[i].inchannel!=""&&data.rows[i].inchannel!=undefined)?data.rows[i].inchannel:"";
	               var lenthtocenter = (data.rows[i].lenthtocenter!=""&&data.rows[i].lenthtocenter!=undefined)?data.rows[i].lenthtocenter:"";
	               
	               if(data.rows[i].lanenum>inchannel.length){
	               		var dir = "";
	               		if(data.rows[i].direction==1){
						 	dir="北";
						}
						if(data.rows[i].direction==4){
							dir="东";
						}
						if(data.rows[i].direction==7){
							dir="南";
						}
						if(data.rows[i].direction=='A'){
							dir="西";
						}
	               
	               		var isInstr = "";
	               		if(data.rows[i].isIn=="1"){
	               			isInstr = "入口";
		               		alert(dir+"方向"+isInstr+"未配置车道类型，请检查");
		               		return;
	               		}
	               }else if(data.rows[i].lanenum<inchannel.length){
	               		inchannel = inchannel.substring(0,data.rows[i].lanenum);
	               }
	               
	          
	           		if (i>0){
	                   jsonObjects+=',';
	               }
	               jsonObjects+='{"direction":"'+data.rows[i].direction+'","inchannel":"'+inchannel +'","routeid":""';
	               jsonObjects+=',"isin":"'+data.rows[i].isIn+ '","itemid":"'+itemid; 	               
	               jsonObjects+='","lanenum":"'+data.rows[i].lanenum+ '","lenthtocenter":"'+lenthtocenter+'"}'; 
	             
               }
                 
               
               jsonObjects+=']}';
               jsonarr='{"channelization": ['+jsonObjects;
    		  var url = 'cross!SetRouteLated.action';
     		  var params = {
         	 		crossid:$("#crossid").val(),
		    		jsonObjects:jsonarr            
     			};
    	     $.post(url, params);
     			$('#winEdit').window('close');//
	         }
 function close()
	{
   		$('#winEdit').window('close');
	}
</script>

	
</html>
