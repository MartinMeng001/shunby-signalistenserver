<%@ page language="java"
	import="java.util.*;import com.smp.sysSet.domain.*;"
	pageEncoding="UTF-8"%>
<%
	String path = request.getContextPath();
%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
	<head>
		<title></title>
		<meta http-equiv="Content-Type" content="text/html; charset=UTF-8" />
		<link rel="stylesheet" href="../../../jeasyui/thems/gray/easyui.css"
			type="text/css" />
		<link rel="stylesheet" href="../../../jeasyui/thems/icon.css"
			type="text/css" />
		<link rel="stylesheet" href="../../../CSS/jeasyui.css" type="text/css" />
		<link rel="stylesheet" href="../../../CSS/Common.css" type="text/css" />
		<link rel="stylesheet"
			href="../../../CSS/stylesheets/css3buttonsedit.css" type="text/css" />
		<link rel="stylesheet" href="../../../CSS/dropable.css"
			type="text/css" />
		<script type="text/javascript"
			src="../../../jeasyui/datagrid-scrollview.js"></script>
		<script src="../../../js/common.js" type="text/javascript"></script>
		<script type="text/javascript" src="../../../js/dropable.js"></script>
		<style type="text/css">
.right {
	width: 100%;
}

.right table {
	width: 100%;
}

.right td {
	text-align: center;
}

.right td.drop {
	
}

.right td.over {
	background: #FBEC88;
}

.item {
	text-align: center;
	border: 1px solid #499B33;
	width: 78px;
}

.item1 {
	text-align: center;
	width: 78px;
}

.assigned {
	text-align: center;
	border: 1px solid #499B33;
	width: 78px;
}

.right1 {
	width: 100%;
}

.right1 table {
	width: 100%;
}

.right1 td {
	text-align: center;
}

.right1 td.drop1 {
	
}

.right1 td.over1 {
	background: #FBEC88;
}
</style>
	</head>
	<body>
		<!--  <div class="easyui-window" title="节假日调度表"
				data-options="modal: true,shadow: false,closable: true,
	draggable: false,minimizable:false,maximizable:false,resizable:false,collapsible:false"
				style="width: 1024px; height:800px">-->
		<br />
		<table border="0" cellspacing="0" cellpadding="0">
			<tr>
				<td colspan="9" style="height: 10px">
				</td>
			</tr>
			<%
				   List<Signaldayschedule> holidayList = (List<Signaldayschedule>)request.getAttribute("holidayList");         
			       int count =holidayList.size();
        %>
			<tr class="right1">
				<td style="width: 60px;" align="left">
					节假日
				</td>
				<%
			       for(int i=0;i<8;i++){
                     Signaldayschedule wlst=(Signaldayschedule)holidayList.get(i);                    
            %>
            <td align="left" class="drop1" id="holi_<%=i+1%>" style="background: url(../../../Image/festivalDate/festival11.png) no-repeat center;
                width: 78px; height: 74px;padding: 8px;" onclick="setSelect(this);">
                <div class="item1" style="height: 74px">				
						<span title="<%=wlst.getName()%>" style="line-height: 27px;">
							<%=wlst.getName()%></span>
						<br />
						<%if(wlst.getMonth()!=null && wlst.getDay()!=null && wlst.getTomonth()!=null && wlst.getToday()!=null) {%>
						<span title="<%=wlst.getMonth()%>"> <%=wlst.getMonth()%></span>月
						<span title="<%=wlst.getDay()%>"><%=wlst.getDay()%></span>日
						<br />
						<span title="<%=wlst.getTomonth()%>"> <%=wlst.getTomonth()%></span>月
						<span title="<%=wlst.getToday()%>"><%=wlst.getToday()%></span>日
						<%} %>

					</div>
				</td>
				<input type="hidden" id="holiday_<%=i+1%>"
					value="<%=wlst.getItemid()%>" />
				<%} %>
			</tr>
			<tr>
				<td colspan="9" style="height: 10px"></td>
			</tr>
			<tr class="right" valign="top" style="height: 40px">
				<td>
					日计划
				</td>
				<% for(int i=0;i<8;i++){
                     Signaldayschedule wlst=(Signaldayschedule)holidayList.get(i);                    
            %>
				<td class="drop" id="plan_<%=i+1%>"
					style="width: 60px; height: 12px;">
					<%if(wlst.getSignaldayplan()!=null) {%>
					<div class="item">
						<input type="hidden"
							value="<%=wlst.getSignaldayplan().getDayplanid()%>" />
						日计划号：<%=wlst.getSignaldayplan().getName()%>
					</div>
					<%} %>
				</td>
				<%} %>
			</tr>
			<tr>
				<td colspan="9" style="height: 20px">
				</td>
			</tr>
			<tr class="right1">
				<td>
					节假日
				</td>
				<%
			       for(int i=8;i<holidayList.size();i++){
                     Signaldayschedule wlst=(Signaldayschedule)holidayList.get(i);                    
            %>
             <td align="left" class="drop1" id="holi_<%=i+1%>" style="background: url(../../../Image/festivalDate/festival11.png) no-repeat center;             
                width: 78px; height: 74px; padding: 8px;" onclick="setSelect(this);">
                <div class="item1" style=" height: 74px">
                	<span title="<%=wlst.getName()%>" style="line-height: 27px;">
							<%=wlst.getName()%></span>
						<br />
						<%if(wlst.getMonth()!=null && wlst.getDay()!=null && wlst.getTomonth()!=null && wlst.getToday()!=null) {%>
						<span title="<%=wlst.getMonth()%>"> <%=wlst.getMonth()%></span>月
						<span title="<%=wlst.getDay()%>"><%=wlst.getDay()%></span>日
						<br />
						<span title="<%=wlst.getTomonth()%>"> <%=wlst.getTomonth()%></span>月
						<span title="<%=wlst.getToday()%>"><%=wlst.getToday()%></span>日
						<%} %>
					</div>
				</td>
				<input type="hidden" id="holiday_<%=i+1%>"
					value="<%=wlst.getItemid()%>" />
				<%} %>
			</tr>
			<tr>
				<td colspan="9" style="height: 10px"></td>
			</tr>
			<tr class="right" valign="top" style="height: 40px">
				<td>
					日计划
				</td>
				<% for(int i=8;i<holidayList.size();i++){
                     Signaldayschedule wlst=(Signaldayschedule)holidayList.get(i);                    
            %>
				<td class="drop" id="plan_<%=i+1%>"
					style="width: 60px; height: 12px;">
					<%if(wlst.getSignaldayplan()!=null) {%>
					<div class="item">
						<input type="hidden"
							value="<%=wlst.getSignaldayplan().getDayplanid()%>" />
						日计划号：<%=wlst.getSignaldayplan().getName()%>
					</div>
					<%} %>
				</td>
				<%} %>
			</tr>
		</table>
		<div style="clear: both; height: 70px;"></div>
		<table border="0" cellspacing="0" cellpadding="0">
			<tr>
				<td class="emptyRowHeight">
				</td>
			</tr>
			<tr>
				<td class="emptyRowHeight">
				</td>
			</tr>
			<tr>
				<td class="emptyRowHeight">
				</td>
			</tr>
			<tr>
				<td class="emptyRowHeight">
				</td>
			</tr>
			<tr>
				<td>
					<input id="txtsigid" type="text" hidden="true"><div style="float: left;">
					
					<a class="button" href="javascript:save()" style="width: 70px;"><span
						class="book icon"></span>保&nbsp;&nbsp;存</a>
					<a class="button" href="javascript:WinClose()" style="width: 70px;"><span
						class="cross icon"></span>退&nbsp;&nbsp;出</a>
						</div>
							<div style="float: left; padding-left: 25px;">
								<img src="../../../Image/groupLine.png" alt="" />
							</div>
							<div style="float: left; margin-left: -15px">
								<a href="javascript:read()" class="button"
									style="width: 70px;"><span class="ReadSignal icon"></span>读&nbsp;&nbsp;取</a>
								<a href="javascript:write()" class="button"
									style="width: 70px;"><span class="CallSend icon"></span>下&nbsp;&nbsp;发</a>
							</div>
				</td>
			</tr>
		</table>
		<div id="box">
			<div id="arrow1" onclick="DisplayRight('col_box1')" 
				style="width: 110px; text-align: center; line-height: 30px; cursor: default; float: right;">
				&nbsp;激活节假日&nbsp;
			</div>
			<div style="clear: both; height: 2px; font-size: 2px;">
				&nbsp;
			</div>
			<div id="arrow" onclick="DisplayRight('col_box')" class="arrow"
				style="width: 110px; text-align: center; line-height: 30px; cursor: default; float: right;">
				&nbsp;设置日计划&nbsp;
			</div>
			<div>
				<div id="col_box"
					style="display: none; z-index: 9999; overflow: auto; width: 110px; height: 340px;" class="col_box">
					<div class="left">
						<table>
							<%
	List<Signaldayplan> panlist = (List<Signaldayplan>)request.getAttribute("dayPlanList");         
	   for(int i=0;i<panlist.size();i++){
	              Signaldayplan alst=(Signaldayplan)panlist.get(i);                    
	                             %>
							<tr>
								<td>
									<div class="item" onclick="addDayPlan(this);">
										<input type="hidden" value="<%=alst.getDayplanid()%>" />
										日计划号：<%=alst.getName()%>
									</div>
								</td>
							</tr>
							<%} %>
						</table>
					</div>
				</div>
				<div id="col_box1" 
					style="display: none; z-index: 9999; overflow: auto; width: 110px; height: 340px;" class="col_box">
					<div class="left1"><!-- onclick="DisplayRight(this)" -->
						<table>
							<%
	List<BasHoliday> basHolidaylist = (List<BasHoliday>)request.getAttribute("basHolidayList");         
	   for(int i=0;i<basHolidaylist.size();i++){
	              BasHoliday alst=(BasHoliday)basHolidaylist.get(i);                    
	                             %>
							<tr>
								<td>
									<div class="item" style="height: 74px;" onclick="addHoliPlan(this);">
										<input type="hidden" value="<%=alst.getHolidayid()%>" />
										<span title="<%=alst.getHolidayname()%>"
											style="line-height: 27px;"> <%=alst.getHolidayname()%></span>
										<br />
										<span title="<%=alst.getFrommonth()%>"> <%=alst.getFrommonth()%></span>月
										<span title="<%=alst.getFromdate()%>"><%=alst.getFromdate()%></span>日
										<br />
										<span title="<%=alst.getTomonth()%>"> <%=alst.getTomonth()%></span>月
										<span title="<%=alst.getTodate()%>"><%=alst.getTodate()%></span>日
									</div>
								</td>
							</tr>
							<%} %>
						</table>
					</div>
				</div>
			</div>
		</div>
		<input type="hidden" id="txtDaySel" />
	</body>
	<script type="text/javascript"> 
	var sigid=<%=request.getParameter("SIGID")%>
	$(function(){ 
		document.getElementById("txtsigid").value = sigid;
	});
function setSelect(obj){
	obj.style.background="#fbec88 url(../../../Image/festivalDate/festival11.png) no-repeat center";
	var daySel=document.getElementById("txtDaySel").value;	
	if(daySel!="")
		document.getElementById(daySel).style.background="url(../../../Image/festivalDate/festival11.png) no-repeat center"; 	
	document.getElementById("txtDaySel").value=obj.id;	
}

function addHoliPlan(obj){
	var holiId=document.getElementById("txtDaySel").value;	
	if (holiId==""){
		alert('请选择节假日！');
		return;
	}
	document.getElementById(holiId).innerHTML ="<div class='item1' style='height: 74px'>"+obj.innerHTML+"</div>"; 
}

function addDayPlan(obj){
	var index=document.getElementById("txtDaySel").value.substring(5,obj.innerHTML.length-1);
	if (index==""){
		alert('请选择节假日！');
		return;
	}
	if(obj.innerHTML.indexOf("日计划号：")!=-1){
		var content=obj.innerHTML.substring(obj.innerHTML.indexOf("日计划号："),obj.innerHTML.length-1);
		var index=document.getElementById("txtDaySel").value.substring(5,obj.innerHTML.length-1);
		var planId="plan_"+index;
		document.getElementById(planId).innerHTML ="<div class='item'>"+obj.innerHTML+"</div>"; 
	}
}	
	
	function DisplayRight(obj){
		if(obj=="col_box"){
			if(document.getElementById("col_box").style.display=="block"){
				document.getElementById("col_box").style.display = "none";
			}else{
				document.getElementById("col_box").style.display = "block";
			}
			document.getElementById("col_box1").style.display = "none";
		}else{
			if(document.getElementById("col_box1").style.display=="block"){
				document.getElementById("col_box1").style.display = "none";
			}else{
				document.getElementById("col_box1").style.display = "block";
			}
			document.getElementById("col_box").style.display = "none";
		}
	}

	var sigid=<%=request.getParameter("SIGID")%>
	function save()
	{
	   var holiday_id,name,month,day,tomonth,today;
	   var isday,isplan;
	   var plan_id;
	   var count = <%=count%>;
	   var jsonvar='{"schedule":[';
	   var spans,inputs,holis,plans;

	   for(var i=1;i<=count;i++)
	   {
	        spans = document.getElementById("holi_"+i);
	        holis = spans.getElementsByTagName("span");	     
	        if(holis.length!=0)
	        {
	           name = holis[0].title;
	           if(holis.length>1)
	           month = holis[1].title;
	           else month = "none";
	           if(holis.length>2)
	           day = holis[2].title;
	           else day = "none";
	           if(holis.length>3)
	           tomonth = holis[3].title;
	           else tomonth = "none";
	           if(holis.length>4)
	           today = holis[4].title;
	           else today = "none";
	        }
	        else
	        {
	            name="none";
	   		    month = "none";
	   			day = "none";
	   			tomonth = "none";
	   			today = "none";
	   		}
	        
	   		holiday_id = document.getElementById("holiday_"+i).value; 
	   		inputs = document.getElementById("plan_"+i);
	   		plans = inputs.getElementsByTagName("input");
	   		if(plans.length!=0)
	   		    plan_id = plans[0].value;
	   		else plan_id="none"; 	
	   		if (holis.length>1&&plan_id=="none"){
	   			alert(name+"无对应的日计划！");
	   			return;
	   		}	
	   		if(i==1)
	   		{
	   			jsonvar+='{"itemid":'+holiday_id+',"name":"'+name+'","month":"'+month+'","day":"'+day+'","tomonth":"'+tomonth+'","today":"'+today+'","planid":"'+plan_id+'"}';	 
	   		}  		
	   		else 
	   		{
	   			jsonvar+=',{"itemid":'+holiday_id+',"name":"'+name+'","month":"'+month+'","day":"'+day+'","tomonth":"'+tomonth+'","today":"'+today+'","planid":"'+plan_id+'"}';
	   		}
	   }
	   jsonvar+=']}';
	   
	   var url = 'SignalHolidayschedule!Update.action?SIGID='+sigid;
       var params = {
            jsonObjects:jsonvar
         };
       $.post(url, params);
       alert("保存调度成功");
       
		//$('#winEdit').window('close');	
    }
    
    function WinClose(){
    	$('#winEdit').window('close');
    }
    
    function write(){
    	var SIGID = document.getElementById("txtsigid").value;
		var jsonObjects;
        var url = 'communication!WriteHolidaySchdule.action?SIGID='+SIGID;
        var params = {
            jsonObjects: jsonObjects
        };
        $.post(url, params,function (data) {
            //alert(JSON.stringify(data));
			if (data.success=="ok"){
            	alert('写入信号机节假日调度成功！');
            }else{
				alert('写入信号机节假日调度失败！');	            
            }
        });
	}
	
	function read(){
		var SIGID = document.getElementById("txtsigid").value;
        var jsonObjects;
        var url = 'communication!ReadHolidaySchdule.action?SIGID='+SIGID;
        var params = {
            jsonObjects: jsonObjects
        };
        $.post(url, params,function (data) {
            //alert(JSON.stringify(data));
            if (data.success=="ok"){
            	alert('读取信号机节假日调度成功！');
            }else{
				alert('读取信号机节假日调度失败！');	            
            }
        });
  
	}
</script>
</html>

