<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<%@ taglib prefix="s" uri="/struts-tags" %>
<%
String path = request.getContextPath();
%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
  <head>
    <title>路口登记编辑</title>
    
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
							<div title="路口登记" style="padding: 20px">
								<table width="500" border="0" cellspacing="0" cellpadding="0">
								<tr><td width="100"></td><td id="lbCheckField" style="color:red"></td></tr>
									<tr>
										<td style="width: 80px">
											名称：
										</td>
										<td>
											<input id="txtName" name="name" type="text"  maxlength="60" value="路口1"/>
										</td>
									</tr>
									<tr>
										<td colspan="2" class="emptyRowHeight"></td>
									</tr>
									<tr>
										<td>
											编码：
										</td>
										<td>
											<input id="txtcode" name="code" type="text" />
										</td>
									</tr>
									<tr>
										<td colspan="2" class="emptyRowHeight"></td>
									</tr>
									<tr>
										<td>
											形状：
										</td>
										<td>
											<input type="radio" checked="checked" name="shape" value="1" id="shape1"/><img src="../../../Image/Intersection/lukou_01.jpg"/>											
											<input type="radio" name="shape" value="2" id="shape2"/><img src="../../../Image/Intersection/lukou_02.jpg"/>
											<input type="radio" name="shape" value="3" id="shape3"/><img src="../../../Image/Intersection/lukou_03.jpg"/>											
											<input type="radio" name="shape" value="4" id="shape4"/><img src="../../../Image/Intersection/lukou_04.jpg"/>	
											<input type="radio" name="shape" value="5" id="shape5"/><img src="../../../Image/Intersection/lukou_05.jpg"/>											
											<input type="radio" name="shape" value="6" id="shape6"/><img src="../../../Image/Intersection/lukou_06.jpg"/>
											<input type="radio" name="shape" value="7" id="shape7"/><img src="../../../Image/Intersection/lukou_07.jpg"/>			
										</td>
									</tr>
								
									<tr>
										<td colspan="2" class="emptyRowHeight"></td>
									</tr>
									<tr>
										<td>
											经度：
										</td>
										<td>
											<input id="txtlongitude" name="longitude" type="text" 
											onblur="checkDecimal(this.value,this.id,18,15)"/>
										</td>
									</tr>
									<tr>
										<td colspan="2" class="emptyRowHeight"></td>
									</tr>
									<tr>
										<td>
											纬度：
										</td>
										<td>
											<input id="txtlatitude" name="latitude" type="text" />
										</td>
									</tr>
									<tr>
										<td colspan="2" class="emptyRowHeight"></td>
									</tr>
									<tr>
										<td>
											路口直径：
										</td>
										<td>
											<input id="txtLength" name="length" type="text" maxlength="3" onblur="checkNumber(this.value,this.id)"/>
										</td>
									</tr>
								</table>
							</div>
					</td>
				</tr>			
			</table>
			<div class="bottomButton">
			<a href="javascript:save()" class="button" style="width:70px"><span class="book icon"></span>保&nbsp;&nbsp;存</a>
    		<a href="javascript:close()" class="button" style="width:70px"><span class="cross icon"></span>取&nbsp;&nbsp;消</a>
			</div>
			</s:form>
			
  </body>
 <script type="text/javascript">
   var crossid;
   var type;
   $(function(){
       type=<%=request.getParameter("otype")%>
       crossid=<%=request.getParameter("crossid")%>
       if(type=="edit")
     {
       var params = {
            crossid:<%=request.getParameter("crossid")%>
         }; 
      $.post("cross!LoadJsonInit.action",params,function(data)
       {
         $('#txtName').val(data.name);
         $('#txtcode').val(data.code);
         $('#txtlongitude').val(data.longtitude);
         $('#txtlatitude').val(data.latitude);
         $('#txtLength').val(data.length);
         $('#shape'+data.shap).attr("checked","checked");
       })
       }else
       {
          $("#txtlongitude").val(<%=request.getParameter("longlat")%>);
          $("#txtlatitude").val(<%=request.getParameter("lattitude")%>);
       }
     
   })   
function save()
{
	var params;
	var url;
	var passcheck = false;
    if(type=="add")
     {
	     url = 'cross!Add.action';
	     params = {
	     		crossid:0,
	            name:$('#txtName').attr('value'),
	            code:$('#txtcode').attr('value'),      
				shape:$("input[type='radio']:checked").val(),
	            longtitude:$('#txtlongitude').attr('value'),
	            latitude:$('#txtlatitude').attr('value'),
	            length :$('#txtLength').attr('value')                          
	     };
     }else
     {
        url = 'cross!Update.action';
        params = {
            crossid:crossid,
            name:$('#txtName').attr('value'),
            code:$('#txtcode').attr('value'),      
			shape:$("input[type='radio']:checked").val(),
            longtitude:$('#txtlongitude').attr('value'),
            latitude:$('#txtlatitude').attr('value'),
            length :$('#txtLength').attr('value')
         };
     }
   
    if(document.getElementById("txtName").value=="")
		    {
		        alert("请填写路口名称");
		        return;
	}  else{
	    $.post('cross!IsUnique.action', params,function (data) {
	          
	          passcheck = (data.unique=="1");
	          
	          if (passcheck==false)
			   {
			    	alert("路口名称不能重复");
			        return;
			   }   
			   
			    else if(document.getElementById("txtcode").value=="")
			    {
			        alert("请填写编码");
			        return;
			    }
			   else if(document.getElementById("txtlongitude").value=="")
			    {
			        alert("请填写经度");
			        return;
			    }
			     else if(document.getElementById("txtlatitude").value=="")
			    {
			        alert("请填写纬度");
			        return;
			    }
			    else if(document.getElementById("txtLength").value=="")
			    {
			        alert("请填写直径");
			        return;
			    }
			 
			     $.post(url, params,showGraphic, 'json');
			     $('#winEdit').window('close');
	
	    });
    }
  
}
function close()
{
   $('#winEdit').window('close');
}
</script>
</html>
