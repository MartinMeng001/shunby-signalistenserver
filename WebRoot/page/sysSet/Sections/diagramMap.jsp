<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<%
String path = request.getContextPath();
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
	
	<link rel="stylesheet" href="../../../jeasyui/multiselect2side/jquery.multiselect2side.css" />
	<script type="text/javascript"
		src="../../../jeasyui/multiselect2side/jquery.multiselect2side.js"></script>
	</head>
  
  <body>
  <form action="MapList!AddMaping.action?routeid=13" method="post" name="mapfrom">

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
											路段名称：
										</td>
										<td>
											<input id="txtroadName" name="name" type="text" readonly="readonly" value="路段1"/>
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
			</table>
			<div class="bottomButton">
			<a href="javascript:save()" class="button" style="width:70px"><span class="book icon"></span>保  存</a>
    		<a href="javascript:close()" class="button" style="width:70px"><span class="cross icon"></span>取  消</a>
			</div>
			  <input type="hidden" id="gisIDList" name="gisIDList"/>
			</form>
  </body>
  <script type="text/javascript">
  $(function(){   
	       GetModel();                         
            });  
  function GetModel() {
	  jQuery("#sel").empty();
	  $.post("MapList!MapList.action",function(data)
           {
              var optionList="<select name='liOption[]' id='liOption' multiple='multiple' size='8'>";
   
            for(var i = 0;i < data.length;i++)
             {
               if(data[i].select=="0")
               {
               		optionList+="<option id="+data[i].gisid+ " value="+data[i].gisid+" >"+data[i].name+"</option>";
               	}
               	else
               	{
               		optionList+="<option id="+data[i].gisid+ " value="+data[i].gisid+" selected=true >"+data[i].name+"</option>";
               	}
             }
            optionList+="</select>";
           $(optionList).appendTo($("#sel"));
           $("#liOption").multiselect2side( {
			selectedPosition : 'left',
			moveOptions : false,
			labelsx : '映射',
			labeldx : '备选'
		});
		
		
       });
     
	}

   function save()
   {
     var idlist="";
      $("#liOption").find("option:selected").each(function(i, selected){
                     if(idlist=="") idlist=$(selected).val();
                     else idlist+=idlist+","+$(selected).val();
                });
    
     document.getElementById("gisIDList").value=idlist;
     document.mapfrom.submit();
   }
   
    function close()
	{
   		$('#winEdit').window('close');
	}
   </script>
</html>

