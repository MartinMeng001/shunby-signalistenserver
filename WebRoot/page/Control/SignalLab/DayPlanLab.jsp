<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<%
	String path = request.getContextPath();
%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
	<head>
		<title></title>
		<link rel="stylesheet" href="../../../jeasyui/thems/gray/easyui.css"
			type="text/css"></link>
		<link rel="stylesheet" href="../../../jeasyui/thems/icon.css"
			type="text/css"></link>
		<link rel="stylesheet" href="../../../CSS/jeasyui.css" type="text/css"></link>
		<link rel="stylesheet" href="../../../CSS/Common.css" type="text/css"></link>
		<link rel="stylesheet" href="../../../CSS/css3buttons.css"
			type="text/css"></link>
		<script type="text/javascript"
			src="../../../jeasyui/jquery-1.7.2.min.js"></script>
		<script type="text/javascript"
			src="../../../jeasyui/jquery.easyui.min.js"></script>
		<script type="text/javascript"
			src="../../../jeasyui/datagrid-scrollview.js"></script>
		<SCRIPT src="../../../js/common.js" type="text/javascript"></SCRIPT>
	</head>
	<body>
	<div style="background:white">
		<input type="hidden" id="SIGID" value="1" />
		<table cellpadding="0" cellspacing="0" border="0"
			style="height: 100% ;width : 100%">
			<tr>
				<td class="windownLeftArea" valign="top">
					<table width="500" border="0" cellspacing="0" cellpadding="0"
						style="padding-left: 10px">
						<tr>
							<td colspan="2" style="height: 10px"></td>
						</tr>
						<tr>
							<td style="width: 90px">
								日计划方案库名：
							</td>
							<td>
								<input name="name" type="text" id="name" />
							</td>
						</tr>
						<tr>
							<td colspan="2" class="emptyRowHeight"></td>
						</tr>
						<tr>
							<td>
								路口形状:
							</td>
							<td colspan="3">
								<input type="radio" checked="checked" name="shape" value="1"
									id="shape1" />
								<img src="../../../Image/Intersection/lukou_01.jpg" />
								<input type="radio" name="shape" value="2" id="shape2" />
								<img src="../../../Image/Intersection/lukou_02.jpg" />
								<input type="radio" name="shape" value="3" id="shape3" />
								<img src="../../../Image/Intersection/lukou_03.jpg" />
								<input type="radio" name="shape" value="4" id="shape4" />
								<img src="../../../Image/Intersection/lukou_04.jpg" />
								<input type="radio" name="shape" value="5" id="shape5" />
								<img src="../../../Image/Intersection/lukou_05.jpg" />
								<input type="radio" name="shape" value="6" id="shape6" />
								<img src="../../../Image/Intersection/lukou_06.jpg" />
								<input type="radio" name="shape" value="7" id="shape7" />
								<img src="../../../Image/Intersection/lukou_07.jpg" />
							</td>
						</tr>
						<tr>
							<td class="emptyRowHeight" colspan="2"></td>
						</tr>
						<tr>
							<td>
								控制策略:
							</td>
							<td colspan="3">
								<input type="text" id="strategyTitle" name="strategyTitle" />
							</td>
						</tr>
						<tr>
							<td class="emptyRowHeight" colspan="2"></td>
						</tr>
						<tr>
							<td colspan="2" style="height: 10px"></td>
						</tr>
						<tr>
							<td style="width: 90px">
								类型：
							</td>
							<td>
								<input name="type" type="text" id="type" />
							</td>
						</tr>
						<tr>
							<td colspan="2">
								时段：
							</td>
						</tr>
						<tr>
							<td colspan="2" style="height: 10px"></td>
						</tr>
						<tr>
							<td colspan="2">

								<table border=1 id="table6" width="500" border="0"
									cellspacing="0" cellpadding="0" class="showTable">
									<tr>
										<th>
											开始时间
										</th>
										<th>
											方案ID
										</th>
										<th>
											&nbsp;
										</th>
									</tr>
									<tbody id="tbody6">
										<tr class="template repeat" >
											<td class="txtTimeSpan">
												<input name="objid" type="hidden" />
												<input name="objperiod" type="text" />
											</td>
											<td class="txtPlan">
												<input name="objplan" type="text" />
											</td>
											<td>
												<div class="del" style="float: left; display: block">
													<img src="../../../Image/del.png"></img>
												</div>
												<div id="add6" class="add6"
													style="float: left; display: block">
													<img src="../../../Image/add.png"></img>
												</div>
											</td>
										</tr>
									</tbody>

								</table>


							</td>
						</tr>
					</table>
					<table width="580" border="0" cellspacing="0" cellpadding="0"
						class="botomTable">
						<tr>
							<td align="right" style="padding-right: 10px" colspan="5">
								<a href="javascript:save()" class="button"><span
									class="book icon"></span>保 存</a>
								<a class="button"><span class="cross icon"></span>取 消</a>
							</td>
						</tr>
					</table>
				</td>
			</tr>
		</table>
		</div>
	</body>
	<script type="text/javascript"> 
	var Otype=<%=request.getParameter("type")%>
	   //var t_id=new Array(); 
	
		$(function(){ 
		if(Otype=="edit")
		editInit();
		addTableEvent();//第六个表格的删除按钮事件绑定			
		})
		
		
		function addTableEvent()
		{
		    $("#tbody6 .del").click(function() {
				$(this).parents(".repeat").remove();
			});
			//第六个表格的添加按钮事件绑定 
			$(".add6").click(
					function() {
						$(this).parents(".repeat").after(
								$("#tbody6>.template")
										//连同事件一起复制 
										.clone(true)
										//去除模板标记 
										.removeClass("template")
										);

					});
		}
   
      function editInit()
      {
         var id=<%=request.getParameter("id")%>
         var m_period,m_scheme;
		  var tbody6 = document.getElementById('tbody6');
		  var allinputs = tbody6.getElementsByTagName('input');
		 
		 $.post("signaldayplanlab!LoadJsonBusiness.action?LABID="+id,function(data)
           {   
               document.getElementById("name").value = data.name;
               document.getElementById("strategyTitle").value = data.strategytitle;
               document.getElementById("type").value = data.type;
               $('#shape'+data.shape).attr("checked","checked");
				
               for(var i=0;i<data.rows.length;i++)
               {
                  //t_id[i] = data.rows[i].period;
                  if(i==0) 
                  {
                      allinputs[0].value=data.rows[i].period;
	                  allinputs[1].value=data.rows[i].starthour+":"+
	                  data.rows[i].startminute+":"+data.rows[i].startsecond;
	                  allinputs[2].value = data.rows[i].schemeid;
                  }
                  else
                  {
                      m_period=data.rows[i].starthour+":"+
	                  data.rows[i].startminute+":"+data.rows[i].startsecond;
	                  m_scheme = data.rows[i].schemeid;
	                  
                        var str='<tr class="template repeat" ><td class="txtTimeSpan">'+
                            '<input name="objid" type="hidden" value="'+data.rows[i].period+'"/>'+
							'<input name="objperiod" type="text" value="'+m_period+'"/></td><td class="txtPlan">'+
							'<input name="objplan" type="text" value="'+m_scheme+'"/></td><td>'+
							'<div class="del" style="float:left;display:block">'+
							'<img src="../../../Image/del.png"></img></div>'+
							'<div id="add6" class="add6" style="float:left;display:block">'+
							'<img src="../../../Image/add.png"></img></div></td></tr>';
					  //alert(str);	
                      $("#tbody6").append(str);
                       //ToDo:追加行，显示后面的记录
                       addTableEvent();
                  }
                  
               }
               
           });
		 
      }
      
      function save()
      {

        var name =document.getElementById("name").value;
	    var strategyTitle =document.getElementById("strategyTitle").value;
	    var type =document.getElementById("type").value;
        var shape = $("input[name='shape']:checked").val();
        if(name=="") 
        {
	        alert("日计划方案库不能为空！")
	        return;
        }
        else if(strategyTitle=="")
        {
           alert("控制策略不能为空！")
	       return;
        }
         else if(type=="")
        {
           alert("类型不能为空！")
	       return;
        }
        else
        {
	        var jsonvar='{"signaldayplanitem":[';
		    var tbody6 = document.getElementById('tbody6');
		    var alltr = tbody6.getElementsByTagName('tr');
		    var trClassName;
		    var allinputs;
		    for(var q=0;q<alltr.length;q++)
		    {
		        allinputs = alltr[q].getElementsByTagName('input');
		        trClassName=alltr[q].className;		        
		        /////////
		         for(var i = 0; i < allinputs.length; i++){
		        if(allinputs[i].name == 'objid'){		       
		           if(allinputs[i].value!=null && allinputs[i].value!="")
		           {  
		                if(trClassName!="repeat")
		                {
			            	if(q==0) jsonvar+='{"myperiodid":"'+allinputs[i].value+'"';
			                else jsonvar+=',{"myperiodid":"'+allinputs[i].value+'"';
		                }
		                else
		                {
		                    if(q==0) jsonvar+='{"myperiodid":"none"';
			                else jsonvar+=',{"myperiodid":"none"';
		                }
		            }
		            else
		                {
		                    if(q==0) jsonvar+='{"myperiodid":"none"';
			                else jsonvar+=',{"myperiodid":"none"';
		                }           
		             
		        }
		        else if(allinputs[i].name == 'objperiod'){
		            if(allinputs[i].value=="")
		             	jsonvar+=',"myperiod":"none"';
		             else
		             {
		                jsonvar+=',"myperiod":"'+allinputs[i].value+'"';		
		                
		             }		            
		           
		        }
		        else if(allinputs[i].name == 'objplan'){
		            if(allinputs[i].value=="")
		             	jsonvar+=',"myscheme":"none"}';
		            else
		             {	                
		                jsonvar+=',"myscheme":"'+allinputs[i].value+'"}';

		             }	
		        }
		    } 
		    ///////////////
		    }
		    
		   
		    jsonvar+='],"name":"'+name+'","strategytitle":"'+strategyTitle+'","shape":"'+shape+'","type":"'+type+'"}';
		    alert(jsonvar);
		   var url;
		   
		   if(Otype=="edit")
		   {
		      var id=<%=request.getParameter("id")%>   
		      url = 'signaldayplanlab!Update.action?LABID='+id; 
		   }
		   else
		   {
		   url = 'signaldayplanlab!Add.action';
		   }
		   alert(url);
	       var params = {
	            jsonObjects:jsonvar
	         };
	       $.post(url, params);
       }
               
      }
</script>
</html>
