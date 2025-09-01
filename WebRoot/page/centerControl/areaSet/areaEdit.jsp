<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<%@ taglib prefix="s" uri="/struts-tags" %>
<%
String path = request.getContextPath();
%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
  <head>    
    <title>增加子区</title>    
	<meta http-equiv="pragma" content="no-cache">
	<meta http-equiv="cache-control" content="no-cache">
	<meta http-equiv="expires" content="0">    
	<meta http-equiv="keywords" content="keyword1,keyword2,keyword3">
	<meta http-equiv="description" content="This is my page">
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
							<div title="增加子区" style="padding: 20px">
								<table width="100%" border="0" cellspacing="0" cellpadding="0">
								<tr><td width="100"></td><td id="lbCheckField" style="color:red"></td></tr>
									<tr>
										<td style="width: 100px">
											名称：
										</td>
										<td>
											<input id="txtName" name="name" type="text" />
										</td>
									</tr>
									<tr>
										<td colspan="2" class="emptyRowHeight"></td>
									</tr>
									<tr>
										<td style="width: 100px ;position: absolute;padding-top:6px;padding-left:2px">
											路口：
										</td>
										<td>
											<table id="tcrossAndRoute">
			 	   							</table>
										</td>
									</tr>								
								</table>							
							</div>
		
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
   function numFormatter(value){
   		return value.toFixed(6);
   }
   $(function(){
       type=<%=request.getParameter("otype")%>;
       lineid=<%=request.getParameter("cid")%>;
       crossids=<%=request.getParameter("crossids")%>;
       $('#tcrossAndRoute').datagrid({
						width:380,
						heigth:130,
						fitColumns:true,
						singleSelect:true,
						columns:[[  
						            {field:'crossid',title:'ID',width:50,hidden:true},  
        							{field:'name',title:'路口名称',width:100},
        							{field:'latitude',title:'纬度',width:90,formatter:numFormatter},
        							{field:'longtitude',title:'经度',width:90,formatter:numFormatter}
    							]]
						});
       if(type!="add")
        {  
           $.post("coorregionmanager!LoadJsonBusiness.action?AREAID="+lineid,function(data)
       		{
       		   $('#txtName').val(data.name);
       		   $('#tcrossAndRoute').datagrid("loadData",data);
             
               for(var i=0;i<data.rows.length;i++){
               jsonObjects+="{'crossid':"+data.rows[i].crossid+"},";
               }
               jsonObjects=jsonObjects.substring(0,jsonObjects.length-1);
               jsonObjects+="]}";
               jsonarr="{'coordinationarea': ["+jsonObjects;
               
       		}); 
        }else
        {
       // alert(crossids);
            crossids="";
            for(var i=0; i< crossArr.length;i++)
	        {
	           crossids += crossArr[i]+","
	        }
	        crossids=crossids.substring(0,crossids.length-1);
	    //    alert(crossArr);
	    //    alert(crossids);
            $.post("cross!GetCrossByCrossids.action?crossids="+crossids,function(data)
       		{
       		     
			   $('#tcrossAndRoute').datagrid("loadData",data);
			    
			   for(var i=0;i<data.rows.length;i++){
               jsonObjects+="{'crossid':"+data.rows[i].crossid+"},";
               }
               jsonObjects=jsonObjects.substring(0,jsonObjects.length-1);
               jsonObjects+="]}";
               jsonarr="{'coordinationarea': ["+jsonObjects;
			   
       		});
         
        }
      
   });  
   function save()
	{
  
    	if(document.getElementById("txtName").value=="") 
	      {
	          alert("名称不能为空");
	      }
     if(type=="add")
     {
     //alert("aaa");
    	var url = 'coorregionmanager!Add.action';
     	var params = {
            name:$('#txtName').attr('value'),
		    jsonObjects:jsonarr            
     	};
     }else
     {
     //alert("ddddddd");
       	var url = 'coorregionmanager!Update.action?AREAID='+lineid;
     	var params = {
            name:$('#txtName').attr('value'),
			jsonObjects:jsonarr                    
     	};
     }
     //alert($('#txtName').attr('value'));
     $.post(url, params,showRegionList, 'json');
     $('#winEdit').window('close');

	}
function close()
{
   $('#winEdit').window('close');
}
	
</script>

</html>
