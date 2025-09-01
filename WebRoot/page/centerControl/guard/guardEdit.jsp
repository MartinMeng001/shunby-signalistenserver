<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<%
String path = request.getContextPath();
%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
	<head>
		<title>特勤路线编辑</title>
		<meta http-equiv="pragma" content="no-cache">
		<meta http-equiv="cache-control" content="no-cache">
		<meta http-equiv="expires" content="0">
		<meta http-equiv="keywords" content="keyword1,keyword2,keyword3">
		<meta http-equiv="description" content="This is my page">
		<link rel="stylesheet" href="../../../jeasyui/thems/icon.css"
			type="text/css"></link>
		<link rel="stylesheet" href="../../../jeasyui/default/easyui.css"
			type="text/css"></link>
	</head>

	<body>
		<s:form>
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
									<!--<tr>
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
									--><tr>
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
										<input id="strattime" type="text" class="easyui-datetimebox" style="width:150px"></input>
					                    
									</tr>	
									<tr>
										<td colspan="2" class="emptyRowHeight"></td>
									</tr>
									<tr>
										<td style="width: 100px">
											结束时间：
										</td>
										<td>
					                      <input  name="endtime"  id="endtime" class="easyui-datetimebox"
        									 style="width:150px">  
										</td>
									</tr>									
								</table>							
							</div>
		
					</td>
					<td>
						<table id="tcrossAndRoute">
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

		</s:form>
	</body>
 <script type="text/javascript">
   var type;
   var lineid;
   var crossids;
   var jsonObjects='';
   var jsonarr;
   var indirection ;
   $(function(){
       type=<%=request.getParameter("otype")%>;
       lineid=<%=request.getParameter("cid")%>;
       crossids=<%=request.getParameter("crossids")%>;
       SetDateControl("strattime"); 
	   SetDateControl("endtime"); 
       $('#tcrossAndRoute').datagrid({
						width:380,
						heigth:130,
						fitColumns:true,
						singleSelect:true,
						columns:[[  
						            {field:'crossid',title:'ID',width:50,hidden:true}, 
						            {field:'routeid',title:'ID',width:50,hidden:true}, 
        							{field:'crossname',title:'路口名称',width:100},  
        							{field:'routename',title:'路段名称',width:100}  
    							]]
						});
       if(type!="add")
        {  
           $.post("speciallinemanage!LoadJsonBusiness.action?LINEID="+lineid,function(data)
       		{
       		   $('#txtName').val(data.name);
               $('#txtSpeed').val(data.speed);
              // $('#strattime').val(data.starttime);
              // $('#endtime').val(data.endtime);
               $('#txtPasscount').val(data.passsecond);
               
                 $('#strattime').datebox('setValue', data.starttime);	
                 $('#endtime').datebox('setValue', data.endtime);	
             
               switch(data.direction)
               {
                  case 1:
                  $('#direction4').attr("checked","checked");
                  break;
                  case 2:
                  $('#direction1').attr("checked","checked");
                  break;
                   case 3:
                  $('#direction2').attr("checked","checked");
                  break;
                   case 4:
                  $('#direction3').attr("checked","checked");
                  break;
               }
               
            
               //$("#txtSpeed").attr({ readonly: true});
              // $("#strattime").attr({ readonly: true});
               
               $('#tcrossAndRoute').datagrid("loadData",data);
               
               
               for(var i=0;i<data.rows.length;i++){
               jsonObjects+="{'seq':"+data.rows[i].seq+",'crossid':"+data.rows[i].crossid+",'routeid':"+data.rows[i].routeid;
               jsonObjects+=",'indirection':"+data.rows[i].indirection+",'outdirection':"+data.rows[i].outdirection+"},";
               }
               jsonObjects=jsonObjects.substring(0,jsonObjects.length-1);
               jsonObjects+="]}";
               jsonarr="{'specialservicecross': ["+jsonObjects;
               
       		}); 
        }else
        {
            var params = {
		   		 jsonObjects:GetCrossidOfJoson()        
     		};
            $.post("speciallinemanage!PrepareCrossRoute.action",params,function(data)
       		{      
       		    indirection =  data.rows[0].indirection;
       		    $('#tcrossAndRoute').datagrid("loadData",data);
       		});
           
        }
      
   });  
   /*function setReadOnly()
   {
       $("#txtName").attr("readonly":"readonly");
       $("#txtSpeed").attr("readonly":"readonly");
       $("#strattime").attr("readonly":"readonly");
       $("#endtime").attr("readonly":"readonly");
       $("#direction1").attr("readonly":"readonly");
       $("#direction2").attr("readonly":"readonly");
       $("#direction3").attr("readonly":"readonly");
       $("#direction4").attr("readonly":"readonly");
   }*/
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
	      
     if(type=="add")
     {

    	var url = 'speciallinemanage!Add.action';
     	var params = {
            name:$('#txtName').attr('value'),
            speed:$('#txtSpeed').attr('value'),
            _starttime:$('#strattime').datebox('getValue'),
            _endtime:$('#endtime').datebox('getValue'),
            passsecond: $('#txtPasscount').attr('value'),
			direction:indirection,
		    jsonObjects:jsonarr            
     	};
     }else
     {
       	var url = 'speciallinemanage!Update.action?LINEID='+lineid;
     	var params = {
           	name:$('#txtName').attr('value'),
            speed:$('#txtSpeed').attr('value'),
            _starttime:$('#strattime').datebox('getValue'),
            _endtime:$('#endtime').datebox('getValue'),   
            passsecond: $('#txtPasscount').attr('value'),  
			jsonObjects:jsonarr                    
     	};
     }
     $.post(url, params,showGraphic, 'json');
     	$('#winEdit').window('close');
	}
	function close()
	{
   		$('#winEdit').window('close');
	}
</script>
</html>
