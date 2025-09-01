<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<%
String path = request.getContextPath();
String basePath = request.getScheme()+"://"+request.getServerName()+":"+request.getServerPort()+path+"/";
%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
  <head>
    
    <title>专属图映射</title>
    
	<meta http-equiv="pragma" content="no-cache">
	<meta http-equiv="cache-control" content="no-cache">
	<meta http-equiv="expires" content="0">    
	<meta http-equiv="keywords" content="keyword1,keyword2,keyword3">
	<meta http-equiv="description" content="This is my page">
	</head>
  
  <body>
    <table width="100%" border="0" cellspacing="0" cellpadding="0">
				<tr>
					<td class="emptyRowHeight">		
					</td>
				</tr>
				<tr>
					<td>
							<div title="专属图映射" style="padding: 20px">
								<table width="100%" border="0" cellspacing="0" cellpadding="0">
								<tr><td ></td><td id="lbCheckField" style="color:red"></td></tr>
									<tr>
										<td >
											路口名称：
										</td>
										<td>
											<input id="txtroadName" name="roadName" type="text" readonly="readonly"/>
										</td>
									</tr>
									<tr>
										<td class="emptyRowHeight"></td>
										<td>
										<span style="float:left;margin-left:40px">映射</span>										
										<span style="margin-left:240px">备选</span>
										</td>
									</tr>
									<tr><td colspan="2" class="emptyRowHeight"></td></tr>
									<tr>
										<td colspan="2">
											
											<div id="sel">									
											</div>
											
										</td>
									</tr>

								</table>
							</div>
		
					</td>
				</tr>
				<tr>
					<td>
						<a href="#" class="button" style="width:70px"><span class="book icon"></span>保&nbsp;&nbsp;存</a>
    					<a href="#" class="button" style="width:70px"><span class="cross icon"></span>取&nbsp;&nbsp;消</a>
					</td>
				</tr>
			</table>
  </body>
  <script type="text/javascript">
  $(function(){ 
	       GetModel();                         
            });  
  function GetModel() {
	  jQuery("#sel").empty();
	  $.post("MapList.action",function(data)
           {
              var optionList="<select name='liOption[]' id='liOption' multiple='multiple' size='8'>";
              for(var i = 0;i < data.length;i++)
             {
               optionList+="<option id="+data[i].mapid+ " value="+data[i].mapid+" >"+data[i].mapname+"</option>";
             }
            optionList+="</select>";
           $(optionList).appendTo($("#sel")); 
           $("#liOption").multiselect2side( {
			selectedPosition : 'left',
			moveOptions : false,
			labelsx : '',
			labeldx : ''
		});
       });
     
	}

	</script>
</html>

