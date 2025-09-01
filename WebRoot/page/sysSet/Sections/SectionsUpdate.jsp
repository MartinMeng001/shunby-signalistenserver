<%@ page language="java" contentType="text/html;charset=utf-8" import="java.util.*;import com.smp.sysSet.domain.BasRoutegeograph;" %>
<%@ taglib prefix="s" uri="/struts-tags" %>

<html>
     <script type="text/javascript"><!--
        $(function () {
           
            
            });
// --></script>

    <script type="text/javascript" src="../../../jeasyui/jquery.easyui.min.js"></script> 
    
  <body>
   <form action="route!Update.action" method="post" name="routefrom">
   <input type="hidden" name="routeid" value="<s:property value ="%{route.routeid}" />" id="txtRouteid"/>
    <table width="100%" border="0" cellspacing="0" cellpadding="0">
				<tr>
					<td class="emptyRowHeight">		
					</td>
				</tr>
				<tr>
					<td>
							<div title="路段登记" style="padding: 20px">
								<table width="100%" border="0" cellspacing="0" cellpadding="0">
								<tr><td width="100"></td><td id="lbCheckField" style="color:red"></td></tr>
									<tr>
										<td style="width: 100px">
											路段名称：
										</td>
										<td>
											<input id="txtName" name="name" type="text" value="<s:property value ="%{route.name}" />"/>
										</td>
									</tr>
									<tr><td colspan="2" class="emptyRowHeight"></td></tr>
								<!-- 	<tr>
										<td style="width: 100px">
											编号：
										</td>
										<td>
										    <input id="txtCode" name="code" type="text" maxlength="20" value="<s:property value ="%{route.code}" />"/>
										</td>
									</tr>
									<tr><td colspan="2" class="emptyRowHeight"></td></tr>
									-->
									<tr>
										<td style="width: 100px">
											车道数：
										</td>
										<td>
										<input id="txtLanenum" name="lanenum" class="easyui-numberspinner" data-options="min:1,max:7,required:true" value="<s:property value ="%{route.lanenum}" />"
        style="width: 120px;" />
    <span>条 </span>
										   <!--  <div style="float:left" id="txtLanenum"></div><div style="float:left;padding-left:20px">(条)	</div>									  
									-->	</td>
									</tr>
									<tr><td colspan="2" class="emptyRowHeight"></td></tr>
									<tr>
										<td style="width: 100px">
											长度：
										</td>
										<td>
										   <input id="txtLength" name="length" type="text" onblur="checkNumber(this.value,this.id)" value="<s:property value ="%{route.length}"/>"/>(米)
										</td>
									</tr>									
									<tr><td colspan="2" class="emptyRowHeight"></td></tr>
									<tr valign="top">
									    <td>路径：</td>
										<td>
											<div>
											<table class="operatelisttable" id="geo_table">						
											<tr><th>编号</th><th>经度</th><th>纬度</th></tr>
											<%
											   List<BasRoutegeograph> geolist = (List<BasRoutegeograph>)request.getAttribute("geolist");         
										       for(int i=0;i<geolist.size();i++){
							                     BasRoutegeograph wlst=(BasRoutegeograph)geolist.get(i);                    
							         		%>
											<tr><td><%=wlst.getId().getSeq() %></td><td><%=wlst.getLatitude() %></td><td><%=wlst.getLongtitude()%></td></tr>
											<%} %>
											</table>
											</div>
										</td>
									</tr>
									<tr><td>
						
									</td></tr>
								</table>
							</div>
		
					</td>
				</tr>				
			</table>
			
			<div class="bottomButton">
			<a href="javascript:SubmitFrom()" class="button" style="width:70px"><span class="book icon"></span>保  存</a>
    		<a href="javascript:CloseWin()" class="button" style="width:70px"><span class="cross icon"></span>取  消</a>
			</div>
			</form>
  </body>
 <script type="text/javascript">

  function SubmitFrom(){
       
        if(document.getElementById("txtName").value=="") 
	      {
	          alert("路段不能为空！");
	          return;
	      }
	      else
	      {
	      
	        var params = {
            routeid:$('#txtRouteid').attr('value') ,
            name:$('#txtName').attr('value')           
         	};
	  		$.post('route!IsUnique.action',params,function (data) {
	          passcheck = (data.unique=="1");
	          
	          if (passcheck==false)
			   {
			    	alert("路段名称不能重复");
			        return;
			   }     
			   else if(document.getElementById("txtLanenum").value=="") 
		      {
		          alert("车道数不能为空!");
		          return;
		      }
		       else if(document.getElementById("txtLength").value=="") 
		      {
		          alert("长度不能为空!");
		          return;
		      }
		      else
		      {    
		        document.routefrom.submit();
	          }
	          });
		     
		  }

    
  }
  
  </script>
</html>
