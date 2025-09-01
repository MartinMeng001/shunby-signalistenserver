<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<%@ taglib prefix="s" uri="/struts-tags" %>
<%
String path = request.getContextPath();
String basePath = request.getScheme()+"://"+request.getServerName()+":"+request.getServerPort()+path+"/";
%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
  <head>
    
    <title>路段登记</title>
    
	<meta http-equiv="pragma" content="no-cache">
	<meta http-equiv="cache-control" content="no-cache">
	<meta http-equiv="expires" content="0">    
	<meta http-equiv="keywords" content="keyword1,keyword2,keyword3">
	<meta http-equiv="description" content="This is my page">
  </head>
  <script type="text/javascript" src="../../../jeasyui/jquery.easyui.min.js"></script> 
   <script type="text/javascript"><!--
        $(function () {        
                       
       var geodata=$("#path").val();
       var str;
       var geodataArray= new Array(); //定义一数组
       geodataArray = geodata.split(",");
       for(var i=0;i<geodataArray.length;i++) 
       {
	       if(i%2==0)
	       {
	       str='<tr><td>'+(i/2+1)+'</td><td>'+geodataArray[i]+'</td><td>'+geodataArray[i+1]+'</td></tr>';
	       $("#geo_table").append(str);
	       }
       }
            
            
            
            });
// --></script>
  
  <body>
   <form action="route!Add.action" method="post" name="routefrom">	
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
											<input id="txtName" name="name" type="text"  value="路段1"/>
										</td>
									</tr>
									<tr><td colspan="2" class="emptyRowHeight"></td></tr>
								<!-- 	<tr>
										<td style="width: 100px">
											编号：
										</td>
										<td>
										    <input id="txtCode" name="code" type="text" maxlength="20"/>
										</td>
									</tr>
									<tr><td colspan="2" class="emptyRowHeight"></td></tr>
									-->
									<tr>
										<td style="width: 100px">
											车道数：
										</td>
										<td>
											<input id="txtLanenum" name="lanenum" class="easyui-numberspinner" data-options="min:1,max:7,required:true" value="1"
        style="width: 120px;" />
    <span>条 </span>										</td>
									</tr>
									<tr><td colspan="2" class="emptyRowHeight"></td></tr>
									<tr>
										<td style="width: 100px">
											长度：
										</td>
										<td>
										   <input id="txtLength" name="length" type="text" onblur="checkNumber(this.value,this.id)" />(米)
										</td>
									</tr>									
									<tr><td colspan="2" class="emptyRowHeight"><br><br></td></tr>
									<tr valign="top">
									    <td>路径：</td>
										<td>
											<div>
											<table class="operatelisttable" id="geo_table">						
											<tr><th>编号</th><th>经度</th><th>纬度</th></tr>
											</table>
											</div>
										</td>
									</tr>
									<tr><td>
									
									<input name="geo_seq" id="geo_seq" type="hidden"/>
									<input name="geo_longtitude" id="geo_longtitude" type="hidden"/>
									<input name="geo_latitude" id="geo_latitude" type="hidden"/>
									
									</td></tr>
								</table>
							</div>
		
					</td>
				</tr>				
			</table>
			
			<div class="bottomButton">
			<a href="javascript:SubmitFrom()" class="button" style="width:70px"><span class="book icon"></span>保&nbsp;&nbsp;存</a>
    		<a href="javascript:CloseWin()" class="button" style="width:70px"><span class="cross icon"></span>取&nbsp;&nbsp;消</a>
			</div>
			</form>
  </body>
 <script type="text/javascript">
  var geo_seq;
  var geo_longtitude;
  var geo_latitude;

                      

  
//遍历经纬度表格
function viewGeo_table() 
{  
    var no;
    var jingdu;
    var weidu;
    var geo_table = document.getElementById("geo_table");

    for(var i=1; i<geo_table.rows.length; i++) {
                         
    	    no = geo_table.rows.item(i).cells.item(0).innerHTML;
    	    jingdu = geo_table.rows.item(i).cells.item(1).innerHTML; 
    	    weidu =  geo_table.rows.item(i).cells.item(2).innerHTML; 
    	              
    	    if(i==1)
    	    {
    	    	geo_seq=no;
    	    	geo_longtitude = jingdu;
    	    	geo_latitude = weidu;    	    	
    	    }
    	    else
   	    	{
   	    		geo_seq=geo_seq+","+no;
    	    	geo_longtitude = geo_longtitude+","+jingdu;
    	    	geo_latitude = geo_latitude+","+weidu;  
   	    	}        	
        
    }
}

  function SubmitFrom(){
  		if(document.getElementById("txtName").value=="") 
	      {
	          alert("路段不能为空！");
	          return;
	      }
	      else
	      {
		      var params = {
	            routeid:0 ,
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
				        viewGeo_table();	     
				        document.getElementById("geo_seq").value=geo_seq;
				        document.getElementById("geo_longtitude").value=geo_longtitude;
				        document.getElementById("geo_latitude").value=geo_latitude;
				        document.routefrom.submit();
			          }
		          });
	      }
	      
  }
  
  </script>
</html>
