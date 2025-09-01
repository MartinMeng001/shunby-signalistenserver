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

		<title>节假日设置</title>

		<meta http-equiv="pragma" content="no-cache">
		<meta http-equiv="cache-control" content="no-cache">
		<meta http-equiv="expires" content="0">
		<meta http-equiv="keywords" content="keyword1,keyword2,keyword3">
		<meta http-equiv="description" content="This is my page">
		<link rel="stylesheet" href="../../../CSS/jeasyui.css" type="text/css"></link>
		<link rel="stylesheet" href="../../../CSS/Common.css" type="text/css"></link>
		<link rel="stylesheet" href="../../../CSS/stylesheets/css3buttonsedit.css" type="text/css"></link>
		<script type="text/javascript"
			src="../../../jeasyui/jquery.easyui.min.js"></script>
	</head>
	<body>
		<form action="UpdateHoliday.action" method="post" name="formHoliday">
			<input type="hidden" id="holidayid" name="holidayid"
				value="<s:property value ="%{basHoliday.holidayid}" />" />
			<table width="100%" border="0" cellspacing="0" cellpadding="0">
				<tr>
					<td class="emptyRowHeight">
					</td>
				</tr>
				<tr>
					<td>
						<input type="hidden" name="holidayid" value="129" />
						<div title="节假日编辑" style="padding: 20px">
							<table width="400" border="0" cellspacing="0" cellpadding="0">
								<tr>
									<td width="100"></td>
									<td id="lbCheckField" style="color: red"></td>
								</tr>
								<tr>
									<td style="width: 100px">
										节假日名称：
									</td>
									<td>
										<input id="txtholidayName" name="holidayname" type="text"
											maxlength="40" style="width: 100%"
											value="<s:property value ="%{basHoliday.holidayname}" />" />
									</td>
								</tr>
								<tr>
									<td colspan="2" class="emptyRowHeight"></td>
								</tr>
								<tr>
									<td>
										开始月份：
									</td>
									<td>
										<input class="easyui-numberspinner" data-options="min:1,max:12,required:true"
											id="frommonth" name="frommonth" width="130px" onchange="DoDateChange('frommonth','fromdate')"
											onblur="monthcompare(this.id,'tomonth',this)" 
											value="<s:property value ="%{basHoliday.frommonth}" />" >
<!--										<select class="selSelect" name="frommonth" id="frommonth"-->
<!--											onchange="DoDateChange('frommonth','fromdate')"-->
<!--											onblur="monthcompare(this.id,'tomonth',this)">-->
<!--											<option value="1">-->
<!--												1-->
<!--											</option>-->
<!--											<option value="2">-->
<!--												2-->
<!--											</option>-->
<!--											<option value="3">-->
<!--												3-->
<!--											</option>-->
<!--											<option value="4">-->
<!--												4-->
<!--											</option>-->
<!--											<option value="5">-->
<!--												5-->
<!--											</option>-->
<!--											<option value="6">-->
<!--												6-->
<!--											</option>-->
<!--											<option value="7">-->
<!--												7-->
<!--											</option>-->
<!--											<option value="8">-->
<!--												8-->
<!--											</option>-->
<!--											<option value="9">-->
<!--												9-->
<!--											</option>-->
<!--											<option value="10">-->
<!--												10-->
<!--											</option>-->
<!--											<option value="11">-->
<!--												11-->
<!--											</option>-->
<!--											<option value="12">-->
<!--												12-->
<!--											</option>-->
<!--										</select>-->
<!--										<input id="txtfrommonth" name="frommonth" type="hidden"-->
<!--											value="<s:property value ="%{basHoliday.frommonth}" />" />-->
									</td>
								</tr>
								<tr>
									<td colspan="2" class="emptyRowHeight"></td>
								</tr>
								<tr>
									<td>
										开始日期：
									</td>
									<td>
										<input class="easyui-numberspinner" data-options="min:1,max:31,required:true"
											id="fromdate" name="fromdate" width="130px" onblur="date1compare('frommonth',this.id,'tomonth','todate',this)"
											value="<s:property value ="%{basHoliday.fromdate}" />">
<!--										<select class="selSelect" name="fromdate" id="fromdate"-->
<!--											onblur="date1compare('frommonth',this.id,'tomonth','todate',this)">-->
<!--										</select>-->
<!--										<input id="txtfromdate" name="fromdate" type="hidden"-->
<!--											value="<s:property value ="%{basHoliday.fromdate}" />" />-->
									</td>
								</tr>
								<tr>
									<td colspan="2" class="emptyRowHeight"></td>
								</tr>
								<tr>
									<td>
										截止月份：
									</td>
									<td>
										<input class="easyui-numberspinner" data-options="min:1,max:12,required:true"
											id="tomonth" name="tomonth" width="130px" onchange="DoDateChange('tomonth','todate')"
											onblur="monthcompare('frommonth',this.id,this)"
											value="<s:property value ="%{basHoliday.tomonth}" />" >
<!--										<select class="selSelect" name="tomonth" id="tomonth"-->
<!--											onchange="DoDateChange('tomonth','todate')"-->
<!--											onblur="monthcompare('frommonth',this.id,this)">-->
<!--											<option value="1">-->
<!--												1-->
<!--											</option>-->
<!--											<option value="2">-->
<!--												2-->
<!--											</option>-->
<!--											<option value="3">-->
<!--												3-->
<!--											</option>-->
<!--											<option value="4">-->
<!--												4-->
<!--											</option>-->
<!--											<option value="5">-->
<!--												5-->
<!--											</option>-->
<!--											<option value="6">-->
<!--												6-->
<!--											</option>-->
<!--											<option value="7">-->
<!--												7-->
<!--											</option>-->
<!--											<option value="8">-->
<!--												8-->
<!--											</option>-->
<!--											<option value="9">-->
<!--												9-->
<!--											</option>-->
<!--											<option value="10">-->
<!--												10-->
<!--											</option>-->
<!--											<option value="11">-->
<!--												11-->
<!--											</option>-->
<!--											<option value="12">-->
<!--												12-->
<!--											</option>-->
<!--										</select>-->
<!--										<input id="txttomonth" name="tomonth" type="hidden"-->
<!--											value="<s:property value ="%{basHoliday.tomonth}" />" />-->
									</td>
								</tr>
								<tr>
									<td colspan="2" class="emptyRowHeight"></td>
								</tr>
								<tr>
									<td>
										截止日期：
									</td>
									<td>
										<input class="easyui-numberspinner" data-options="min:1,max:31,required:true"
											id="todate" name="todate" width="130px" onblur="date1compare('frommonth','fromdate','tomonth','todate',this)"
											value="<s:property value ="%{basHoliday.todate}" />">
<!--										<select class="selSelect" name="todate" id="todate"-->
<!--											onblur="date1compare('frommonth','fromdate','tomonth','todate',this)">-->
<!--										</select>-->
<!--										<input id="txttodate" name="todate" type="hidden"-->
<!--											value="<s:property value ="%{basHoliday.todate}" />" />-->
									</td>
								</tr>
							</table>
						</div>

					</td>
				</tr>
			</table>

			<div class="bottomButton">
				<a href="javascript:save()" class="button" style="width: 70px;"><span
					class="book icon"></span>保&nbsp;&nbsp;存</a>
				<a href="javascript:CloseWin()" class="button" style="width: 70px;"><span
					class="cross icon"></span>退&nbsp;&nbsp;出</a>
			</div>
		</form>

	</body>
	<script type="text/javascript">
	//赋值 日期控件
	$("document").ready(function() {
		//selectObj("frommonth", "txtfrommonth");
		DoDateChange("frommonth", "fromdate");
		//selectObj("fromdate", "txtfromdate");
		//selectObj("tomonth", "txttomonth");
		DoDateChange("tomonth", "todate");
		//selectObj("todate", "txttodate");
	});

	function selectObj(selId, hiddenId) {
		var SelectObj = document.getElementById(selId);
		for ( var i = 0; i < SelectObj.length; i++) {//SelectObj.options.length
			if (document.getElementById(hiddenId).value == SelectObj.options[i].value) {
				SelectObj.options[i].selected = true;
			}
		}
	}
	function save() {
		if (document.getElementById("txtholidayName").value == "") {
			alert("节假日名称不能为空");
			return;
		} else {
			//document.formHoliday.submit();
			
			var id = document.getElementById("holidayid").value;
			var url = "Holiday!Update.action?id="+id;
			var params = {
				holidayid:$('#holidayid').attr('value'),
				holidayname : $('#txtholidayName').attr('value'),
				frommonth : $('#frommonth').attr('value'),
				fromdate : $('#fromdate').attr('value'),
				tomonth : $('#tomonth').attr('value'),
				todate : $('#todate').attr('value'),
				isactive:1
			};
			
		
			$.post('IsUniqueHoliday.action', params, function(data) {
		   
			   var passcheck = (data.unique=="1");
 
          	   if (passcheck==false)
		       {
		    	   alert("节假日名称必须唯一");
		            return;
		        }
		        else{
		            $.post(url, params,'json');

					alert("保存节假日");
					
					//$('#winEdit').window('close');
					LoadData();
		        }
			});
			
			submit();
			//$('#winEdit').window('close');
		}
	}
	function CloseWin() {
	    LoadData();
		$('#winEdit').window('close');
		
	}
	
	function submit() {
		
	}
	
</script>


</html>









