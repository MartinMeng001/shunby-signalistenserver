<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<%
String path = request.getContextPath();
%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
	<head>
		<title>特勤路线编辑</title>
	
	</head>

	<body>
			 <table width="100%" border="0" cellspacing="0" cellpadding="0">
				<tr>
					<td class="emptyRowHeight">		
					</td>
				</tr>
				<tr>
					<td>
							<div title="特勤路线编辑" style="padding: 20px">
								<table width="100%" border="0" cellspacing="0" cellpadding="0">
								<tr><td width="100"></td><td id="lbCheckField" style="color:red"></td></tr>
									<tr>
										<td style="width: 100px">
											特勤任务：
										</td>
										<td>
											<input id="txtName" name="txtName" type="text" />
										</td>
									</tr>
									<tr>
										<td colspan="2" class="emptyRowHeight"></td>
									</tr>								
									<tr>
										<td >
											方向：
										</td>
										<td>
										<input type="radio" checked="checked" name="direction" value="1" id="direction1" />
											东
										<input type="radio" name="direction" value="2" id="direction2" />
											南
										<input type="radio" name="direction" value="3" id="direction3" />
											西
										<input type="radio" name="direction" value="4" id="direction4" />
											北
										</td>
									</tr>
									<tr>
										<td colspan="2" class="emptyRowHeight"></td>
									</tr>
									<tr>
										<td style="width: 100px">
											车队速度：
										</td>
										<td>
											<input id="txtSpeed" name="txtSpeed" type="text" onblur="checkDecimal(this.value,this.id,12,4)"/>(千米/小时)
										</td>
									</tr>	
									<tr>
										<td colspan="2" class="emptyRowHeight"></td>
									</tr>
									<tr>
										<td style="width: 100px">
											通过时间：
										</td>
										<td>
											<input id="txtPasscount" name="txtPasscount" type="text" onblur="checkDecimal(this.value,this.id,12,4)"/>(秒)
										</td>
									</tr>	
									<tr>
										<td colspan="2" class="emptyRowHeight"></td>
									</tr>
									<tr>
										<td style="width: 100px">
											开始时间：
										</td>
										<td>
										<input id="strattime" type="text"  style="width:150px"></input>
					                    
									</tr>	
									<tr>
										<td style="width: 100px">
											结束时间：
										</td>
										<td>
					                      <input  name="endtime"  id="endtime"
        									 style="width:150px">  
										</td>
									</tr>									
								</table>							
							</div>
		
					</td>
					<td>
						<table id="tcrossAndRoute">
							<thead>
								<tr>
								<th data-options="field:'crossid',width:100,  
                      				  formatter:function(value,row){  
                            					return row.name;  
                        					},  
                       				 editor:{  
                            					type:'combobox',  
                          					    options:{  
                               								 valueField:'crossid',  
                               								 textField:'name',  
                              							     url:'cross!GetJsonDataForCombox.action'
                           								 }  
                       			   }">路口名称</th>  
                       			   <th data-options="field:'routeid',width:100,  
                      				  formatter:function(value,row){  
                            					return row.rname;  
                        					},  
                       				 editor:{  
                            					type:'combobox',  
                          					    options:{  
                               								 valueField:'routeid',  
                               								 textField:'rname',  
                              							     url:'route!GetJsonDataForCombox.action'
                           								 }  
                       			   }">路段名称</th> 
                       			  <th data-options="field:'routeidex',width:50,hidden:true"></th>
                       			  <th data-options="field:'crossidex',width:50,hidden:true"></th>
								</tr>
							</thead>
						</table>
					</td>
				</tr>			
			</table>	

			<div class="bottomButton">
				<a href="javascript:save()" class="button" style="width:70px"><span
					class="book icon"></span>保&nbsp;&nbsp;存</a>
				<a href="javascript:close()" class="button" style="width:70px"><span
					class="cross icon"></span>取&nbsp;&nbsp;消</a>
			</div>
	</body>
 <script type="text/javascript">
   var type;
   var lineid;
   var crossids;
   var jsonObjects='';
   var jsonarr;
   	var lastIndex=0;
   	var selectIndex=0;
   	var jsonarr="";
    var jsonObjects="";
   $(function(){
       type=<%=request.getParameter("otype")%>;
       LoadTabelInfo();
	   SetDateControl("strattime"); 
	   SetDateControl("endtime"); 

   });
   
   
   function CrossFormatter(value){
           $.post("cross!LoadJsonList.action",function(data)
           {
				for(var i=0; i<data.rows.length; i++){
		  			if (data.rows[i].crossid == value) return data.rows[i].name;
				}
				return value;
		   });
	}
	function RouteFormatter(value){
	      $.post("route!LoadJsonList.action",function(data)
           {
			  for(var i=0; i<data.rows.length; i++){
				 if (data.rows[i].routeid == value) return data.rows[i].name;
			}
				return value;
		 });
	}
	var editIndex = undefined;
    function LoadTabelInfo()
    {
         $('#tcrossAndRoute').datagrid( {
				width : 400,
				heigth : 150,
				//fitColumns : true,
				rownumbers : true,
				toolbar : [ {
					iconCls: 'icon-add',
					handler: function(){
					  $('#tcrossAndRoute').datagrid('appendRow',{});
					  editIndex = $('#tcrossAndRoute').datagrid('getRows').length-1;  
              		  $('#tcrossAndRoute').datagrid('selectRow', editIndex)  
                        	.datagrid('beginEdit', editIndex);  

					}
								
				},'-', {
					iconCls : 'icon-save',
					handler : function() {
					   if (endEditing()){ 
						$('#tcrossAndRoute').datagrid('acceptChanges');
						}
					}
				}, '-', {
					iconCls : 'icon-undo',
					handler : function() {
						$('#tcrossAndRoute').datagrid('rejectChanges');
						editIndex = undefined;  
					}
				}

				]
			});
    }
    function endEditing() {
        if (editIndex == undefined) {
                return true
        }
        if ($('#tcrossAndRoute').datagrid('validateRow', editIndex)) {
                var ed = $('#tcrossAndRoute').datagrid('getEditor', {
                        index: editIndex,
                        field: 'crossid'
                });
                 var ed2 = $('#tcrossAndRoute').datagrid('getEditor', {
                        index: editIndex,
                        field: 'routeid'
                });
                var crossname = $(ed.target).combobox('getText');
                var routename = $(ed2.target).combobox('getText');
                
                $('#tcrossAndRoute').datagrid('getRows')[editIndex]['routeidex'] = $(ed2.target).combobox('getValue');
                $('#tcrossAndRoute').datagrid('getRows')[editIndex]['crossidex'] = $(ed.target).combobox('getValue');
                $('#tcrossAndRoute').datagrid('getRows')[editIndex]['name'] = crossname;
                $('#tcrossAndRoute').datagrid('getRows')[editIndex]['rname'] = routename;
                $('#tcrossAndRoute').datagrid('endEdit', editIndex);
                editIndex = undefined;
                return true;
        } else {
                return false;
        }
}
	function save()
	{
  
   	if(document.getElementById("txtName").value=="") 
	      {
	          alert("特勤任务不能为空");
	          return;
	      }
	      else if(document.getElementById("txtSpeed").value=="")
	      {
	     	  alert("车队速度不能为空");
	     	  return;
	      }
	      
      
       	 var data = $('#tcrossAndRoute').datagrid('getData');
        
         for(var i=0;i<data.rows.length;i++){  
               var crossid =  (data.rows[i].crossidex!="")?data.rows[i].crossidex:"";
               var routeid= (data.rows[i].routeidex!="")?data.rows[i].routeidex:"";
               jsonObjects+="{'seq':"+i+",'crossid':"+crossid +",'routeid':"+routeid;
               if(routeid!=""){
               			$.ajax({
 									 type: 'POST',
  									 url: 'route!GetRouteByid?id='+routeid,
  									 async:false,
  									 success: function (datap){
  									 jsonObjects+=",'indirection':"+datap.indirection+",'outdirection':"+datap.outdirection+"},";
  									  
  									  },	
  									 dataType: 'json'
							});
               
                 }else
                 {
                     jsonObjects+=",'indirection':'','outdirection':''},";
                 }
               
               }
               jsonObjects=jsonObjects.substring(0,jsonObjects.length-1);
               jsonObjects+="]}";
               jsonarr="{'specialservicecross': ["+jsonObjects;
    	var url = 'speciallinemanage!Add.action';
     	var params = {
            name:$('#txtName').attr('value'),
            speed:$('#txtSpeed').attr('value'),
            starttime:$('#strattime').datebox('getValue'),
            endtime:$('#endtime').datebox('getValue'),
            passsecond: $('#txtPasscount').attr('value'),
			direction:$("input[type='radio']:checked").val(),
		    jsonObjects:jsonarr            
     	};

     $.post(url, params,showRouteList, 'json');
     	$('#winEdit').window('close');
	}
	function close()
	{
   		$('#winEdit').window('close');
	}
</script>
</html>
