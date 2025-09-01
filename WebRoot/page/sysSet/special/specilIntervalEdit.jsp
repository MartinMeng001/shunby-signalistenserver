<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<%
	String path = request.getContextPath();
	String basePath = request.getScheme() + "://"
			+ request.getServerName() + ":" + request.getServerPort()
			+ path + "/";
			
%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
	<head>

		<title>特殊时段设置</title>

		<meta http-equiv="pragma" content="no-cache">
		<meta http-equiv="cache-control" content="no-cache">
		<meta http-equiv="expires" content="0">
		<meta http-equiv="keywords" content="keyword1,keyword2,keyword3">
		<meta http-equiv="description" content="This is my page">
		<link rel="stylesheet" href="../../../CSS/jeasyui.css" type="text/css"></link>
		<link rel="stylesheet" href="../../../CSS/Common.css" type="text/css"></link>
		<link rel="stylesheet"
			href="../../../CSS/stylesheets/css3buttonsedit.css" type="text/css"></link>
		<script type="text/javascript"
			src="../../../jeasyui/jquery.easyui.min.js"></script>
	</head>

	<body>
		<form method="post" name="speicialform">
			<input type="hidden" id="specialperiodid" name="specialperiodid"
				value="<s:property value ="%{basSpeial.specialperiodid}" />" />

			<div title="特殊时段编辑" style="padding: 20px">
				<table width="400" border="0" cellspacing="0" cellpadding="0"
					style="padding-left: 20px">
					<tr>
						<td width="100"></td>
						<td id="lbCheckField" style="color: red"></td>
					</tr>
					<tr>
						<td style="width: 100px">
							特殊时段：
						</td>
						<td>
							<input id="txtspePeriod" name="specialperiodtitle" type="text"
								 maxlength="60" style="width:127px;"
								value="<s:property value ="%{basSpeial.specialperiodtitle}" />" />
						</td>
					</tr>
					<tr>
						<td colspan="2" class="emptyRowHeight"></td>
					</tr>
					<tr>
						<td>
							月份：
						</td>
						<td>
							<input class="easyui-numberspinner"
								data-options="min:1,max:12,required:true" id="cmbMonth"
								name="month" width="130px"
								onchange="DoDateChange('Month','Day')"
								value="<s:property value ="%{basSpeial.month}" />">
						</td>
					</tr>
					<tr>
						<td colspan="2" class="emptyRowHeight"></td>
					</tr>
					<tr>
						<td>
							日期：
						</td>
						<td>
							<input class="easyui-numberspinner"
								data-options="min:1,max:31,required:true" id="cmbDay" name="day"
								width="130px" value="<s:property value ="%{basSpeial.day}" />">
						</td>
					</tr>
					<tr>
						<td colspan="2" class="emptyRowHeight"></td>
					</tr>
					<tr>
						<td>
							开始时间：
						</td>
						<td>
							<input id="txtstartTime" class="easyui-timespinner"
								data-options="showSeconds:true" style="width: 127px;"
								onblur="checkTimePeriod(this.value,this)"></input>
							<input id="txtStartHour" name="day" type="hidden"
								value="<s:property value ="%{basSpeial.starthour}" />" />
							<input id="txtStartMinute" name="day" type="hidden"
								value="<s:property value ="%{basSpeial.startminute}" />" />
							<input id="txtStartSecond" name="day" type="hidden"
								value="<s:property value ="%{basSpeial.startsecond}" />" />
						</td>
					</tr>
					<tr>
						<td colspan="2" class="emptyRowHeight"></td>
					</tr>
					<tr>
						<td>
							截止时间：
						</td>
						<td>
							<input id="txtendTime" class="easyui-timespinner"
								data-options="showSeconds:true" style="width: 127px;"
								onblur="checkTimePeriod(this.value,this);"></input>
							<input id="txtEndHour" name="day" type="hidden"
								value="<s:property value ="%{basSpeial.endhour}" />" />
							<input id="txtEndMinute" name="day" type="hidden"
								value="<s:property value ="%{basSpeial.endminute}" />" />
							<input id="txtEndSecond" name="day" type="hidden"
								value="<s:property value ="%{basSpeial.endsecond}" />" />
						</td>
					</tr>
				</table>
			</div>

			<div class="bottomButton">
				<a href="javascript:save()" class="button" style="width: 70px;"><span
					class="book icon"></span>保&nbsp;&nbsp;存</a>
				<a href="javascript:SPE_CloseWin()" class="button" style="width: 70px;"><span
					class="cross icon"></span>退&nbsp;&nbsp;出</a>
			</div>
		</form>
	</body>
	<script type="text/javascript">
	//加载
	$("document").ready(function() {
		selectObj("cmbMonth", "txtMonth");
		selectObj("cmbDay", "txtDay");
		if(document.getElementById("specialperiodid").value!="")
			setTime();
	});

	//赋值 
	function selectObj(selId, hiddenId) {
		var SelectObj = document.getElementById(selId);
		for ( var i = 0; i < SelectObj.length; i++) {//SelectObj.options.length
			if (document.getElementById(hiddenId).value == SelectObj.options[i].value) {
				SelectObj.options[i].selected = true;
			}
		}
	}
	function setTime(){
		document.getElementById("txtstartTime").value=Format("txtStartHour")+":"+Format("txtStartMinute")+":"+Format("txtStartSecond");
		document.getElementById("txtendTime").value=Format("txtEndHour")+":"+Format("txtEndMinute")+":"+Format("txtEndSecond");
		
	}
	function Format(txtId){
		if(document.getElementById(txtId).value.length==1)
			return document.getElementById(txtId).value="0"+document.getElementById(txtId).value;
		else
			return document.getElementById(txtId).value;
	}
	function save() {
		if (document.getElementById("txtspePeriod").value == "") {
			alert("特殊时段不能为空");
			return;
		} else if (document.getElementById("txtstartTime").value == "") {
			alert("开始时间不能为空");
			return;
		} else if (document.getElementById("txtendTime").value == "") {
			alert("截止时间不能为空");
			return;
		}  else if (document.getElementById("txtstartTime").value != ""&&document.getElementById("txtendTime").value != "") {
			var startTime =document.getElementById("txtstartTime").value;
			var endTime =document.getElementById("txtendTime").value;
			if (startTime>=endTime){
				alert("请检查您的输入时间：终止时间先于或等于开始时间"); 					
				return;
			}
		}
		submit();					
		//CloseWin();
	}

	function submit() {
		var id = <%=request.getParameter("id")%>;
		var url = "speriod!Add.action";
		if (id != null ){
		   if (id != "") {
			url = "speriod!Update.action?id="+id;
			} else{id = 0;}
		}else{id = 0;}
		var params = {
			specialperiodid:id,
			specialperiodtitle : $('#txtspePeriod').attr('value'),
			month : $('#cmbMonth').attr('value'),
			day : $('#cmbDay').attr('value'),
			starthour : $('#txtstartTime').attr('value').split(":")[0],
			startminute : $('#txtstartTime').attr('value').split(":")[1],
			startsecond : $('#txtstartTime').attr('value').split(":")[2],
			endhour : $('#txtendTime').attr('value').split(":")[0],
			endminute : $('#txtendTime').attr('value').split(":")[1],
			endsecond : $('#txtendTime').attr('value').split(":")[2],
			isactive : 1
		};
		
			$.post('speriod!IsUnique.action', params, function(data) {
		      
			   var passcheck = (data.unique=="1");
 
          	   if (passcheck==false)
		       {
		    	   alert("特殊时段名称必须唯一");
		            return;
		        }
		        else{
					$.post(url, params);
					alert("特殊时段保存成功"); 	
					}
					
			});
		
		
	}
	
	function SPE_CloseWin() {
	    LoadData();
		$('#winEdit').window('close');
		
	}
</script>
</html>
