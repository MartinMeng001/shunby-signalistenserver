<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<%@ taglib prefix="s" uri="/struts-tags" %>
<%
	String path = request.getContextPath();
%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
	<head>
		<title>辖区登记</title>
		<meta http-equiv="pragma" content="no-cache">
		<meta http-equiv="cache-control" content="no-cache">
		<meta http-equiv="expires" content="0">
		<meta http-equiv="keywords" content="keyword1,keyword2,keyword3">
		<meta http-equiv="description" content="This is my page">
	</head>

	<body>
	    <input type="hidden"  id="id" value="<s:property value ="%{basRegion.id}" />"/>
		<table width="100%" border="0" cellspacing="0" cellpadding="0">
			<tr>
				<td class="emptyRowHeight">
				</td>
			</tr>
			<tr>
				<td>
					<div title="辖区登记" style="padding: 20px">
						<table width="100%" border="0" cellspacing="0" cellpadding="0">
							<tr>
								<td width="100"></td>
								<td id="lbCheckField" style="color: red"></td>
							</tr>
							<tr>
								<td style="width: 100px">
									辖区名称：
								</td>
								<td>
									<input id="txtareaName" name="areaName" type="text"
										maxlength="60" value="<s:property value ="%{basRegion.name}" />"/>
								</td>
							</tr>
							<tr>
								<td colspan="2" class="emptyRowHeight"></td>
							</tr>
							<tr>
								<td>
									信号机：
								</td>
								<td>
									<div>
										<table id="cross" style="width: 380px; height: 200px">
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
			<a href="javascript:save()" class="button" style="width:70px;"><span
				class="book icon"></span>保&nbsp;&nbsp;存</a>
			<a href="javascript:close()" class="button" style="width:70px;"><span class="cross icon"></span>退&nbsp;&nbsp;出</a>
		</div>
	</body>
	<script type="text/javascript">
	 var type;
     $(function(){
       type=<%=request.getParameter("otype")%>;
       $('#cross').datagrid({
						width:380,
						heigth:200,
						fitColumns:true,
						singleSelect:true,
						columns:[[  
						            {field:'crossid',title:'ID',width:100,hidden:true}, 
        							{field:'name',title:'路口名称',width:100},  
        							{field:'shap',title:'路口形状',width:100,formatter:formatsharp}
    							]],
		});
        if(type!="add")
        {  
           $.post("region!LoadBusiness.action?id="+$("#regionid").val(),function(data)
       		{
       		    
       		    $('#txtareaName').val(data.regionname);
               
                //$('#cross').datagrid("loadData",data);
              
       		}); 
       		var params = {
		    	crossids:getCrossids()       
     		};
		    
            
            $.post("cross!GetCrossByCrossids.action",params,function(data)
       		{
       		    $('#cross').datagrid("loadData",data);
       		});
        }else
        {
            
		    var params = {
		    	crossids:getCrossids()       
     		};
		    
            
            $.post("cross!GetCrossByCrossids.action",params,function(data)
       		{
       		    $('#cross').datagrid("loadData",data);
       		});
        }
     
     })
     function getCrossids()
     {
        var crossids="";
            for(var i=0; i<results.length;i++)
		    {
		        crossids+=results[i]+",";
		    }
		crossids=crossids.substring(0,crossids.length-1);
		 return crossids;
     }
	function save() {
		if (document.getElementById("txtareaName").value == "") {
			alert("辖区名称不能为空");
			return;
		} else {
			submit();
		}
	}
	
	function submit() {
	    var id=$("#regionid").val();
	    if (id==null||id==""){
	       id = "0";
	    }
	    var url = 'region!Add.action';
	    
	    if((id==""||id=="0")&&type=="add"){
		    
		    var params = {
				name : $('#txtareaName').attr('value'),
				isactive : 1,
				objcrossID:getCrossids()
			};
	    }else{
	        url='region!Update.action?id='+id;
			var params = {
				name : $('#txtareaName').attr('value'),
				TableID:id,
				isactive : 1,
				objcrossID:getCrossids()
			};
		}

		$.post('region!IsUnique.action?id='+id, params,function (data) {
          
          passcheck = (data.unique=="1");
          
          if (passcheck==false)
		   {
		    	alert("辖区名称不能重复");
		        return;
		   }  else{

		     $.post(url, params,bindRegionList,'json');
		     alert("保存辖区");
		 	//$('#winEdit').window('close');
		 	
		 	bindRegionList();
		 	}

    	});    
		

	}
	function close()
	{
	   bindRegionList();
	   $('#winEdit').window('close');
	}
</script>
</html>
