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
		<title>GIS专属图编辑</title>
		<meta http-equiv="pragma" content="no-cache">
		<meta http-equiv="cache-control" content="no-cache">
		<meta http-equiv="expires" content="0">
		<meta http-equiv="keywords" content="keyword1,keyword2,keyword3">
		<meta http-equiv="description" content="This is my page">
		<link rel="stylesheet" href="../../../CSS/Common.css" type="text/css"></link>

	</head>

	<body style="margin: 0; padding: 0;">
		<form action="mapgeo!Save.action" method="post" name="myform">
			<input type="hidden" id="gisid" name="gisid"
				value="<s:property value ="%{basMapgeograph.gisid}" />" />
			<table width="100%" border="0" cellspacing="0" cellpadding="0">
				<tr>
					<td class="emptyRowHeight">
					</td>
				</tr>
				<tr>
					<td>
						<div title="GIS专属图编辑" style="padding: 20px">
							<table width="400px" border="0" cellspacing="0" cellpadding="0"
								style="font-size: 12px;">
								<tr>
									<td width="100"></td>
									<td id="lbCheckField" style="color: red"></td>
								</tr>
								<tr>
									<td style="width: 100px">
										专属图名称：
									</td>
									<td>
										<input id="txtDiagramName" name="name" type="text"
											style="width: 270px;" maxlength="60"
											value="<s:property value ="%{basMapgeograph.name}" />" />
									</td>
								</tr>
								<tr>
									<td colspan="2" class="emptyRowHeight"></td>
								</tr>
								<tr>
									<td>
										坐标系：
									</td>
									<td>
										<input id="txtcoord" name="coordinatesys" type="text"
											style="width: 270px;" maxlength="10"
											value="<s:property value ="%{basMapgeograph.coordinatesys}" />" />
									</td>
								</tr>
								<tr>
									<td colspan="2" class="emptyRowHeight"></td>
								</tr>
								<tr>
									<td>
										格式：
									</td>
									<td>
										<input id="GISbit0" type="radio" value="0" name="isbitmap"
											checked="checked" />
										地图文件
										<input id="GISbit1" type="radio" value="1" name="isbitmap" />
										矢量图
									</td>
								</tr>
								<tr>
									<td colspan="2" class="emptyRowHeight"></td>
								</tr>
								<tr>
									<td>
										GIS服务器：
									</td>
									<td>
										<input id="txtgisServer" name="gisserver" type="text"
											style="width: 270px;" maxlength="60"
											value="<s:property value ="%{basMapgeograph.gisserver}" />" />
									</td>
								</tr>
								<tr>
									<td colspan="2" class="emptyRowHeight"></td>
								</tr>
								<tr>
									<td>
										GIS发布：
									</td>
									<td>
										<input id="txtgisPublish" name="gispublish" type="text"
											style="width: 270px;" maxlength="60"
											value="<s:property value ="%{basMapgeograph.gispublish}" />" />
									</td>
								</tr>
								<tr>
									<td colspan="2" class="emptyRowHeight"></td>
								</tr>
								<tr>
									<td>
										GIS用户：
									</td>
									<td>
										<input id="txtgisUser" name="gisuser" type="text"
											style="width: 270px;" maxlength="60"
											value="<s:property value ="%{basMapgeograph.gisuser}" />" />
									</td>
								</tr>
								<tr>
									<td colspan="2" class="emptyRowHeight"></td>
								</tr>
								<tr>
									<td>
										密码：
									</td>
									<td>
										<input id="txtpass" name="gispassword" type="password"
											style="width: 270px;" maxlength="60"
											value="<s:property value ="%{basMapgeograph.gispassword}" />" />
									</td>
								</tr>
								<tr>
									<td colspan="2" class="emptyRowHeight"></td>
								</tr>
								<tr>
									<td>
										默认显示级别：
									</td>
									<td>
										<select id="gislevel" class="selSelect" name="gislevel"
											style="width: 270px;">
											<option value="1" selected>
												1级
											</option>
											<option value="2">
												2级
											</option>
										</select>
									</td>
								</tr>
								<tr>
									<td colspan="2" class="emptyRowHeight"></td>
								</tr>
								<!--<tr>
									<td>
										缩略图：
									</td>
									<td>
										<input id="smallImage" name="screenshotfile" type="File"
											style="width: 270px;" />
									</td>
								</tr>
								<tr>
									<td colspan="2" class="emptyRowHeight"></td>
								</tr>
								--><tr>
									<td valign="top">
										备注：
									</td>
									<td>
										<textarea id="txtRemark" name="remark"
											style="height: 50px; width: 270px; text-align: left; vertical-align: top;">
											<s:property value="%{basMapgeograph.remark}" />
										</textarea>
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
				<a href="javascript:EditCloseWin()" class="button" style="width: 70px;"><span
					class="cross icon"></span>取&nbsp;&nbsp;消</a>
			</div>
			<input type="hidden" id="radiocheck"
				value="<s:property value ="%{basMapgeograph.isbitmap}" />" />
			<input type="hidden" id="selectlevel"
				value="<s:property value ="%{basMapgeograph.gislevel}" />" />
		</form>
	</body>
	<script type="text/javascript">
	$(function() {
		$('#GISbit' + $('#radiocheck').val()).attr("checked", "checked");
		$('#gislevel').val($('#selectlevel').val());
	});

	function save() {
	     var id = document.getElementById("gisid").value;
	     if (id==""){id="0";}
	     var params = {
            	name:document.getElementById("txtDiagramName").value				
     	         };
	     $.post('mapgeo!IsUnique.action?ID='+id, params,function (data) {
          
          passcheck = (data.unique=="1");
 
          if (passcheck==false)
		   {
		    	alert("专属图名称不能重复");
		        return;
		   }  else   
		   
		if (document.getElementById("txtDiagramName").value == "") {
			alert("专属图名称不能为空");
		} else if (document.getElementById("txtcoord").value == "") {
			alert("坐标位不能为空");
		} else if (document.getElementById("txtgisServer").value == "") {
			alert("GIS服务器不能为空");
		} else if (document.getElementById("txtgisPublish").value == "") {
			alert("GIS发布不能为空");
		} else if (document.getElementById("txtgisUser").value == "") {
			alert("GIS用户不能为空");
		} else if (document.getElementById("txtpass").value == "") {
			alert("密码不能为空");
		} else {
			var id = document.getElementById("gisid").value;
			if (id != "0") {
				document.myform.action = "mapgeo!Update.action";
			}
			document.myform.submit();
		}
		});
	}

	function EditCloseWin() {
		$('#winEdit').window('close');
	}
</script>
</html>
