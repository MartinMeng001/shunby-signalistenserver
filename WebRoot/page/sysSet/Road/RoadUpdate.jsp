<%@ page language="java" contentType="text/html;charset=utf-8"%>
<%@ taglib prefix="s" uri="/struts-tags" %>
<%
String path = request.getContextPath();
String basePath = request.getScheme()+"://"+request.getServerName()+":"+request.getServerPort()+path+"/";
%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
  <head>
    <base href="<%=basePath%>">
    
    <title>My JSP 'specialIntervalUpdate.jsp' starting page</title>
    
	<meta http-equiv="pragma" content="no-cache">
	<meta http-equiv="cache-control" content="no-cache">
	<meta http-equiv="expires" content="0">    
	<meta http-equiv="keywords" content="keyword1,keyword2,keyword3">
	<meta http-equiv="description" content="This is my page">
	<!--
	<link rel="stylesheet" type="text/css" href="styles.css">
	-->

  </head>
  
  <body>
  <form action="road!Update.action" method="post" name="roadfrom">
  <input type="hidden" name="roadid" value="<s:property value ="%{basRoad.id}" />"/>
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
										<input type="radio" name="roadType" value="1" checked="checked"/><span>快速路</span>
										<input type="radio" name="roadType" value="2" /><span>主干</span>
										<input type="radio" name="roadType" value="3" /><span>次干</span>
										<input type="radio" name="roadType" value="4" /><span>支路</span>
										    </td>
									</tr>
									<tr><td colspan="2" class="emptyRowHeight"></td></tr>
									<tr>
										<td >
											道路开始方向：
										</td>
										<td>
									
										<input type="radio" name="roadDirect" value="1" checked="checked"/><span>东</span>
										<input type="radio" name="roadDirect" value="2" /><span>西</span>
										<input type="radio" name="roadDirect" value="3" /><span>南</span>
										<input type="radio" name="roadDirect" value="4" /><span>北</span>
										</td>
										
										
									</tr>
									<tr>
										<td colspan="2" class="emptyRowHeight"></td>
									</tr>
									<tr>
									
										<td colspan="2">
											<div>
											<table class="operatelisttable" id="road_table">
						
											<tr><td>编号</td><td>入口</td><td>路段</td><td>出口</td></tr>
											<tr><td>1</td><td>路口1</td><td>路段1</td><td>路口2</td></tr>
											<tr><td>2</td><td>路口2</td><td>路段2</td><td>路口3</td></tr>
											<tr><td>3</td><td>路口3</td><td>路段3</td><td>路口1</td></tr>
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
			<a href="javascript:SubmitFrom()" class="button" style="width: 70px;"><span class="book icon"></span>保&nbsp;&nbsp;存</a>
				<a href="javascript:CloseWin()" class="button" style="width: 70px;"><span
					class="cross icon"></span>取&nbsp;&nbsp;消</a><!--
    		<a href="#" class="button"><span class="cross icon"></span>取消</a>
			--></div>
    </form>d
  </body>
<script type="text/javascript">
  var geo_seq;
  var road_indirection;
  var road_name;
  var road_outdirection;
  
//遍历道路表格
function viewRoad_table() 
{  
    var no;
    var rukou;
    var luduan;
    var chukou;
    var road_table = document.getElementById("road_table");

    for(var i=1; i<road_table.rows.length; i++) {
                         
    	    no = road_table.rows.item(i).cells.item(0).innerHTML;
    	    rukou = road_table.rows.item(i).cells.item(1).innerHTML; 
    	    luduan =  road_table.rows.item(i).cells.item(2).innerHTML; 
    	    chukou =  road_table.rows.item(i).cells.item(3).innerHTML; 
    	              
    	    if(i==1)
    	    {
    	    	geo_seq=no;
    	    	road_indirection = rukou;
    	    	road_name = luduan;   
    	    	road_outdirection = chukou;    	    	
    	    }
    	    else
   	    	{
   	    		geo_seq=geo_seq+","+no;
    	    	road_indirection = road_indirection+","+rukou;
    	    	road_name = road_name+","+luduan;  
    	    	road_outdirection = road_outdirection+","+chukou;
   	    	}        	
        
    }
}

  function SubmitFrom(){
  		if(document.getElementById("txtroadName").value=="") 
	      {
	          alert("道路名称不能为空！");
	          return;
	      }
	      
	      else
	      {	    
	        viewRoad_table();	     
	        document.getElementById("geo_seq").value=geo_seq;
	        document.getElementById("road_indirection").value=road_indirection;
	        document.getElementById("road_name").value=road_name;
	        document.getElementById("road_outdirection").value=road_outdirection;
	        document.roadfrom.submit();
        }
       // $('#winEdit').window('close');
  }
  function CloseWin()
	{
		$('#winEdit').window('close');
	}
  
  </script>
</html>
