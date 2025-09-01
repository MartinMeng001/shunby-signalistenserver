<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<%@ taglib prefix="s" uri="/struts-tags" %>
<%
String path = request.getContextPath();
String basePath = request.getScheme()+"://"+request.getServerName()+":"+request.getServerPort()+path+"/";
%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
  <head>
    <title>道路登记</title>
  </head>
  
  <body>
   <table width="100%" border="0" cellspacing="0" cellpadding="0">
				<tr>
					<td class="emptyRowHeight">		
					</td>
				</tr>
				<tr>
					<td>
							<div title="道路登记" style="padding: 20px">
								<table width="100%" border="0" cellspacing="0" cellpadding="0">
								<tr><td width="100"></td><td id="lbCheckField" style="color:red"></td></tr>
									<tr>
										<td style="width: 100px">
											道路名称：
										</td>
										<td>
											<input id="txtroadName" name="roadName" type="text" value="<s:property value ="%{basRoad.roadName}" />"/>
										</td>
									</tr>
									<tr><td colspan="2" class="emptyRowHeight"></td></tr>
									<tr>
										<td >
											道路类型：
										</td>
										<td>
										<input type="radio" name="roadType" value="1" checked="checked" id="roadType1"/><span>快速路</span>
										<input type="radio" name="roadType" value="2" id="roadType2"/><span>主干</span>
										<input type="radio" name="roadType" value="3" id="roadType3"/><span>次干</span>
										<input type="radio" name="roadType" value="4" id="roadType4"/><span>支路</span>
										    </td>
									</tr>
									<tr><td colspan="2" class="emptyRowHeight"></td></tr>
									<tr>
										<td colspan="2" class="emptyRowHeight"></td>
									</tr>
									<tr>
									
										<td colspan="2">
											<div>
											<table id="tcrossAndRoute">
			 								</table>						
											</div>
										</td>
									</tr>
									
									<tr><td>							
									<input name="road_seq" id="road_seq" type="hidden"/>
									<input name="road_indirection" id="road_indirection" type="hidden"/>
									<input name="road_name" id="road_name" type="hidden"/>
									<input name="road_outdirection" id="road_outdirection" type="hidden"/>									
									</td></tr>
									
								</table>
							</div>
		
					</td>
				</tr>				
			</table>
			<div class="bottomButton">
			<a href="javascript:save()" class="button" style="width: 70px;"><span class="book icon"></span>保&nbsp;&nbsp;存</a>
			<a href="javascript:CloseWin()" class="button" style="width: 70px;"><span class="cross icon"></span>退&nbsp;&nbsp;出</a></div>
  </body>
<script type="text/javascript">
     var type;
     var indirection=null;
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
     $(function(){
       type=<%=request.getParameter("otype")%>;
       $('#tcrossAndRoute').datagrid({
						width:380,
						heigth:130,
						fitColumns:true,
						singleSelect:true,
						columns:[[  
						            {field:'crossid',title:'ID',width:50,hidden:true}, 
						            {field:'routeid',title:'ID',width:50,hidden:true}, 
        							{field:'crossname',title:'路口名称',width:100},  
        							{field:'routename',title:'路段名称',width:100},
        							{field:'indirection',title:'入口',width:100,formatter:formatdirectionInPage},
        							{field:'outdirection',title:'出口',width:100,formatter:formatdirectionInPage} 
    							]]
		});
        if(type!="add")
        {  
           $.post("road!LoadJsonBusiness.action?ROADID="+$("#roadid").val(),function(data)
       		{
       		   $('#txtroadName').val(data.name);
               $('#roadType'+data.type).attr("checked","checked");
               // $('#roadDirect'+data.type).attr("checked","checked");
              
               $('#tcrossAndRoute').datagrid("loadData",data);
  
               
               
       		}); 
        }else
        {
            var params = {
		    jsonObjects:GetCrossidOfJoson()        
     		};
            $.post("road!PrepareCrossRoute.action",params,function(data)
       		{      
       		     indirection =  data.rows[0].indirection;
       			 $('#tcrossAndRoute').datagrid("loadData",data);
       		});
        }
     
     })
     var params;
     function save()
     {
     		if(type=="add")
     		{
    			var url = 'road!Add.action';
      			params = {
            	name:$('#txtroadName').attr('value'),
				class_:   $("input[name='roadType']:checked").val(),
			    orientation:indirection,
		   	    jsonObjects:GetCrossidOfJoson() 
     	         };
    		 }else
     		 {
		       	var url = 'road!Update.action';
		        params = {
		     	    id:$("#roadid").val(),
		     	    name:$('#txtroadName').attr('value'),
		            class_:   $("input[name='roadType']:checked").val()
					// orientation:$("input[name='roadDirect']:checked").val()                
		     	};
    		 }

    	$.post('road!IsUnique.action', params,function (data) {
          
          passcheck = (data.unique=="1");
 
          if (passcheck==false)
		   {
		    	alert("路口名称不能重复");
		        return;
		   }     
		   else  if(document.getElementById("txtroadName").value=="") 
	      {
	          alert("道路名称名称不能为空");
	          return;
	      } 
	     else	     
	     {
    	     $.post(url, params,showGraphic,'json');
    	     
    	     alert("保存道路");
    	     //showGraphic();
    	     
    	     //$('#winEdit').window('close');

    	 }
    	 })
	   }
    	function CloseWin()
		{
			showGraphic();
			$('#winEdit').window('close');
		}
  
      
     </script>
</html>
