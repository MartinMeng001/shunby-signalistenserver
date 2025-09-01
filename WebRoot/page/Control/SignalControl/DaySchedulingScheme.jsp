<%@ page language="java" import="java.util.*;import com.smp.sysSet.domain.Signaldayplan;import com.smp.sysSet.domain.Signaldayschedule" pageEncoding="UTF-8"%>
<%
	String path = request.getContextPath();
%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
<head>
    <title></title>
    <link rel="stylesheet" href="../../../jeasyui/thems/gray/easyui.css" type="text/css" />
    <link rel="stylesheet" href="../../../jeasyui/thems/icon.css" type="text/css" />
    <link rel="stylesheet" href="../../../CSS/jeasyui.css" type="text/css" />
    <link rel="stylesheet" href="../../../CSS/Common.css" type="text/css" />
    <link rel="stylesheet" href="../../../CSS/stylesheets/css3buttonsedit.css" type="text/css" />

    <script type="text/javascript" src="../../../jeasyui/datagrid-scrollview.js"></script>
    <script src="../../../js/common.js" type="text/javascript"></script>
    <script type="text/javascript" src="../../../js/dropable.js"></script>
    <style type="text/css">
        .right
        {
            width: 100%;
        }
        
        .right table
        {
            width: 100%;
        }
        
        .right td
        {
            text-align: center;
        }
        
        .right td.drop
        {
            width: 80px;
            height: 12px;
        }
        
        .right td.over
        {
            background: #fbec88;
        }
        
        .item
        {
            text-align: center;
            border: 1px solid #499B33;
            width: 80px;
        }
        
        .assigned
        {
            border: 1px solid #499B33;
        }
    </style>
</head>
<body>
    <!--  <div class="easyui-window" title="周日调度表"
				data-options="modal: true,shadow: false,closable: true,
	draggable: false,minimizable:false,maximizable:false,resizable:false,collapsible:false"
				style="width: 1024; height: 600">-->
    <br /> 
    	<input type="hidden" id="txtDaySel" />
    <table width="700px" border="0" cellspacing="0" cellpadding="0"  style="margin-left:10px">      
        <tr>
        	<td style="width:80px;"></td>
            <td style="width: 80px;" id="mon" onclick="setSelect(this,'mon');">
               <div style="margin:8px;"><img src="../../../Image/festivalDate/mon.png"></img></div> 
            </td>
            <td style="width: 80px;" id="Tues" onclick="setSelect(this,'Tues');">
               <div style="margin:8px;"> <img src="../../../Image/festivalDate/Tues.png"></img></div>
            </td>
            <td style="width: 80px;" id="Wed" onclick="setSelect(this,'Wed');">
               <div style="margin:8px;"> <img src="../../../Image/festivalDate/Wed.png"></img></div>
            </td>
            <td style="width: 80px;" id="Thur" onclick="setSelect(this,'Thur');">
               <div style="margin:8px;"> <img src="../../../Image/festivalDate/Thur.png"></img></div>
            </td>
            <td style="width: 80px;" id="Fri" onclick="setSelect(this,'Fri');">
                <div style="margin:8px;"><img src="../../../Image/festivalDate/Fri.png"></img></div>
            </td>
            <td style="width: 80px;" id="Sat" onclick="setSelect(this,'Sat');">
                <div style="margin:8px;"><img src="../../../Image/festivalDate/Sat.png"></img></div>
            </td>
            <td style="width: 80px;" id="Sun" onclick="setSelect(this,'Sun');">
               <div style="margin:8px;"> <img src="../../../Image/festivalDate/Sun.png"></img></div>
            </td>
        </tr>        
         <tr>
            <td style="height: 30px" colspan="8">
            </td>
        </tr>
        <tr>
        <td></td>
            <%
				   List<Signaldayschedule> weeklist = (List<Signaldayschedule>)request.getAttribute("weekList");         
			       for(int i=0;i<weeklist.size();i++){
                     Signaldayschedule wlst=(Signaldayschedule)weeklist.get(i);                    
            %>
            <td>
                <input type="hidden" id="week_<%=i+1%>" value="<%=wlst.getItemid()%>" />
            </td>
            <%} %>
        </tr>
        <tr class="right" valign="top" style="height:40px">
        <td align="left">
           <span class="headerTitle">日计划</span>
         </td>
            <% for(int i=0;i<weeklist.size();i++){
                     Signaldayschedule wlst=(Signaldayschedule)weeklist.get(i);                    
            %>
            <td class="drop" id="plan_<%=i+1%>" >
                <%if(wlst.getSignaldayplan()!=null) {%>
                <div class="item">
                    <input type="hidden" value="<%=wlst.getSignaldayplan().getDayplanid()%>" />
                    	日计划号：<%=wlst.getSignaldayplan().getName()%>
                </div>
                <%} %>
            </td>
            <%} %>
        </tr>
    </table> 
    
  <div style="height:230px;">&nbsp;</div>
    <table border="0" cellspacing="0" cellpadding="0">
        <tr>
            <td class="emptyRowHeight">
            </td>
        </tr>
        <tr>
            <td>
            	<input id="txtsigid" type="text" hidden="true"><div style="float: left;">
                <a class="button" href="javascript:save()" style="width: 70px;"><span class="book icon"></span>保&nbsp;&nbsp;存</a> 
                <a class="button" href="javascript:WinClose()"  style="width: 70px;"><span class="cross icon"></span>退&nbsp;&nbsp;出</a> 
                </div>
							<div style="float: left; padding-left: 25px;">
								<img src="../../../Image/groupLine.png" alt="" />
							</div>
							<div style="float: left; margin-left: -15px">
								<a href="javascript:readInfo()" class="button"
									style="width: 70px;"><span class="ReadSignal icon"></span>读&nbsp;&nbsp;取</a>
								<a href="javascript:sendInfo()" class="button"
									style="width: 70px;"><span class="CallSend icon"></span>下&nbsp;&nbsp;发</a>
							</div>
            </td>
        </tr>
    </table>
    <div id="box" >
        <div id="arrow" class="arrow" style="width:110px;text-align:center;line-height:30px;cursor:default;" onclick="DisplayRight()">
            	&nbsp;设置日计划&nbsp;
        </div><div style="clear:both;"></div>
        <div id="col_box" style="display:none;z-index:9999;overflow:auto;width:110px;height:380px;">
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
                                <input type="hidden" id="<%=alst.getDayplanid()%>" value="<%=alst.getDayplanid()%>" />
                                	日计划号：<%=alst.getName()%>
                            </div>
                        </td>
                    </tr>
                    <%} %>
                </table>                 
            </div>            
        </div>      
    </div>
    <table id="tt">
    </table>
</body>
<script type="text/javascript">
var daySel;
var sigid=<%=request.getParameter("SIGID")%>
	$(function(){ 
			document.getElementById("txtsigid").value = sigid;
		});
function setSelect(obj,day){
	//obj.style.border="1px solid red";
	obj.style.background="#fbec88"; 
	daySel=document.getElementById("txtDaySel").value;	
	if(daySel!="")
		document.getElementById(daySel).style.background="white"; 
	
	document.getElementById("txtDaySel").value=day;
}
function addDayPlan(obj){
	if(obj.innerHTML.indexOf("日计划号：")!=-1){
		var content=obj.innerHTML.substring(obj.innerHTML.indexOf("日计划号："),obj.innerHTML.length-1);
		var planId;
		switch(document.getElementById("txtDaySel").value){
			case "mon":planId="plan_1";break;
			case "Tues":planId="plan_2";break;
			case "Wed":planId="plan_3";break;
			case "Thur":planId="plan_4";break;
			case "Fri":planId="plan_5";break;
			case "Sat":planId="plan_6";break;
			case "Sun":planId="plan_7";break;
			default:alert('请选择一天！');break;
		}
		document.getElementById(planId).innerHTML ="<div class='item'>"+obj.innerHTML+"</div>"; 
	}
}


	
	function DisplayRight(){
		if(document.getElementById("col_box").style.display=="block"){
			document.getElementById("col_box").style.display = "none";
		}else{
			document.getElementById("col_box").style.display = "block";
		}
	}

    function save() {
        var week_id;
        var plan_id;
        var plan;
        var textinputs
        var jsonvar = '{"schedule":[';
        for (var i = 1; i <= 7; i++) {

            week_id = document.getElementById("week_" + i).value;
            plan = document.getElementById("plan_" + i);
            textinputs = plan.getElementsByTagName("input");
            if (textinputs.length==0){
            	alert("每天的日计划都不能为空！");
            	return;
            }
            if(textinputs.length>0)
            	plan_id = textinputs[0].value;
            else plan_id = "none";
            if (i == 1)
                jsonvar += '{"itemid:":' + week_id + ', "planid":"' + plan_id + '"}'
            else jsonvar += ',{"itemid:":' + week_id + ', "planid":"' + plan_id + '"}'
        }
        jsonvar += ']}';
        var url = 'SignalWeekschedule!Update.action?SIGID=' + sigid;
        var params = {
            jsonObjects: jsonvar
        };
        $.post(url, params);
        $.post('SignalWeekschedule!UpdatePhaseCode.action?SIGID=' + sigid);
        alert("保存调度成功");
           //TODO UPDATE SCHEMENO
     	//$('#winEdit').window('close');	
    }
    
    function WinClose(){
    	$('#winEdit').window('close');
    }
    
    function sendInfo(){
    	var SIGID = document.getElementById("txtsigid").value;
		var jsonObjects;
		//写周日调度信息
        var url = 'communication!WriteWeekSchdule.action?SIGID='+SIGID;
        alert(url);
        var params = {
            jsonObjects: jsonObjects
        };
        //alert(jsonObjects);
        $.post(url, params,function (data) {
            //alert(JSON.stringify(data));
			if (data.success=="ok"){
			     save();
            	alert('写入信号机日调度成功！');
            }else{
				alert('写入信号机日调度失败！');	            
            }
        });
	}
	
	function readInfo(){
		var SIGID = document.getElementById("txtsigid").value;
		var jsonObjects; 
		//获取周日调度信息
        var postPbjects;
        var url = 'communication!ReadWeekSchdule.action?SIGID='+SIGID ;
        var params = {
            jsonObjects: jsonObjects
        };
        $.post(url, params,function (data) {
            //alert(JSON.stringify(data));
            if (data.success=="ok"){
            	alert('读取信号机日调度成功！');
            }else{
				alert('读取信号机日调度失败！');	            
            }
        });
	}
</script>
</html>

