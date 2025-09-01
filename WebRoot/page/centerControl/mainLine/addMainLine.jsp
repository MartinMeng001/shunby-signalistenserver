<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<%
String path = request.getContextPath();
%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
	<head>
		<title>增加干线</title>
		<meta http-equiv="pragma" content="no-cache">
		<meta http-equiv="cache-control" content="no-cache">
		<meta http-equiv="expires" content="0">
		<meta http-equiv="keywords" content="keyword1,keyword2,keyword3">
		<meta http-equiv="description" content="This is my page">
		<link rel="stylesheet" href="../../../CSS/stylesheets/css3buttonsedit.css" type="text/css"></link>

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
						<div title="增加干线" style="padding: 20px">
							<table width="100%" border="0" cellspacing="0" cellpadding="0">
								<tr>
									<td width="100"></td>
								</tr>
								<tr>
									<td style="width:80px">
										名称：
									</td>
									<td>
										<input id="txtName" name="name" type="text" />
									</td>
								</tr>
<!--								<tr>-->
<!--									<td colspan="2" class="emptyRowHeight"></td>-->
<!--								</tr>-->
<!--								<tr>-->
<!--									<td>-->
<!--										绿波速度：-->
<!--									</td>-->
<!--									<td>-->
<!--										<input id="txtSpeed" name="speed" type="text"-->
<!--											onblur="checkDecimal(this.value,this.id,12,4)" />-->
<!--										(米/秒)-->
<!--									</td>-->
<!--								</tr>-->
								<tr>
									<td colspan="2" class="emptyRowHeight"></td>
								</tr>
								<!--<tr>
									<td>
										方向：
									</td>
									<td>
										<input type="radio" checked="checked" name="direction"
											value="1" id="direction1" />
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
									<td colspan="2">
										<div>
											<table id="tcrossAndRoute">
			 								</table>						
											</div>
									</td>
								</tr>
							</table>
						</div>
					</td>
				</tr>
			</table>

			<div class="bottomButton">
				<a href="javascript:save()" class="button" style="width:70px">
				<span class="book icon"></span>保&nbsp;&nbsp;存</a>
				<a href="javascript:close()" class="button" style="width:70px">
				<span class="cross icon"></span>取&nbsp;&nbsp;消</a>
			</div>

		</s:form>
	</body>
<script type="text/javascript"><!--
   var type;
   var lineid;
   var crossids;
   var jsonObjects='';
   var jsonarr;
   var indirection;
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
       lineid=<%=request.getParameter("cid")%>;
       crossids=<%=request.getParameter("crossids")%>;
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
           
           $.post("coordinationlinemanage!LoadJsonBusiness.action?LINEID="+lineid,function(data)
       		{
       		   $('#txtName').val(data.name);
             //  $('#txtSpeed').val(data.speed);
               $('#tcrossAndRoute').datagrid("loadData",data);
  
               for(var i=0;i<data.rows.length;i++){
               jsonObjects+="{'seq':"+data.rows[i].seq+",'crossid':"+data.rows[i].crossid+",'routeid':"+data.rows[i].routeid;
               jsonObjects+=",'indirection':"+data.rows[i].indirection+",'outdirection':"+data.rows[i].outdirection+"},";
               }
               jsonObjects=jsonObjects.substring(0,jsonObjects.length-1);
               jsonObjects+="]}";
               jsonarr="{'coordinationcorss': ["+jsonObjects;
               
       		}); 
        }else
        {
            var params = {
		   		 jsonObjects:GetCrossidOfJoson()        
     		};
            $.post("coordinationlinemanage!PrepareCrossRoute.action",params,function(data)
       		{      
       		    indirection =  data.rows[0].indirection;
       		    $('#tcrossAndRoute').datagrid("loadData",data);
       		});
           // jsonarr=GetCrossidOfJoson();
           // alert(jsonarr);
           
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
    	var url = 'coordinationlinemanage!Add.action';
     	var params = {
            name:$('#txtName').attr('value'),     
			direction:indirection,
		    jsonObjects:jsonarr            
     	};
     }else
     {
       	var url = 'coordinationlinemanage!Update.action?LINEID='+lineid;
     	var params = {
            name:$('#txtName').attr('value'),   
			//direction:$("input[type='radio']:checked").val(),
			jsonObjects:jsonarr                    
     	};
     }
     $.post(url, params,showRouteList, 'json');
     $('#winEdit').window('close');
	}
function close()
{
   $('#winEdit').window('close');
}
--></script>
</html>
