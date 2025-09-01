<%@ page contentType="text/html; charset=gb2312"%>
<%@ page language="java" import="java.util.*" pageEncoding="gb2312"%>
<%
	String path = request.getContextPath();
	session.setAttribute("moduleName", "module.login");
%>
<!DOCTYPE html>
<html>
	<head>
		<title></title>
		<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
		<link rel="stylesheet" href="jeasyui/thems/default/easyui.css"
			type="text/css"></link>
		<link rel="stylesheet" href="jeasyui/thems/icon.css" type="text/css"></link>
		<link rel="stylesheet" href="CSS/jeasyui.css" type="text/css"></link>
		<script type="text/javascript" src="jeasyui/jquery-1.7.2.min.js"></script>
		<script type="text/javascript" src="jeasyui/jquery.easyui.min.js"></script>
		<script type="text/javascript" src="js/md5.js"></script>
		<script type="text/javascript">
		window.onload = function() {
			$("#tdLeft").width(($(document).width() - 1000) / 2);
			$("#tdRight").width(($(document).width() - 1000) / 2);
			//tdMiddle1
			$("#tdTop").height($(document).height() - 750);
		}
	</script>
		<script type="text/javascript">
	function Login() {
		if (document.getElementById("txtUserName").value == "") {
			alert("用户名不能为空");
			return;
		} else if (document.getElementById("txtPasswd").value == "") {
			alert("密码不能为空");
			return;
		} else {
			submit();
		}
	}

	function submit() {
				//md5();
				var url = 'loginaction!LoginMethod.action';
				var params = {
					loginname : $('#txtUserName').attr('value'),
					pwd : hex_md5($('#txtPasswd').attr('value'))
				};	
				//alert($('#txtPasswd').attr('value'));			
				$.post(url, params,function (data) {
					if(data.msg=="success")
					 window.location.href="page/frame/frameIndex.jsp";			
					else if(data.msg=="error")
					alert("用户名或密码错误！");	
					
            	});
			}

document.onkeydown = function(e){
        if(!e) e = window.event;
        if((e.keyCode || e.which) == 13){
            Login();
        }
    }
</script>
	</head> 
	<body id="login" style="margin: 0; padding: 0;">
       
		<table border="0" cellspacing="0" cellpadding="0">
			<tr>
				<td colspan="3"
					style="background: #4198d8;"
					id="tdTop"> 
					&nbsp;
				</td>
			</tr>
			<tr>
				<td style="background: url(Image/Login/Login_bg.png) repeat-x;"
					id="tdLeft">
					&nbsp;
				</td>
				<td
					style="background: url(Image/Login/Login.png) no-repeat; width: 1000px; height: 600px;"
					id="tdMiddle">
					<table border="0" cellspacing="0" cellpadding="0"
						style="width: 1000px; height: 600px;">
						<tr>
							<td style="width: 565px;"></td>
							<td>
								<table border="0" cellspacing="0" cellpadding="0"
									style="width: 100%; height: 100%;">
									<tr>
										<td colspan="2" style="height: 354px;">
											&nbsp;
										</td>
									</tr>
									<tr>
										<td>
											<div><input id="txtUserName" name="logingName" type="text" maxlength="60"/></div>
											<div style="padding-top:8px"><input id="txtPasswd" name="pwd" type="password" maxlength="60"/></div>
										</td>
										<td style="width: 73px; background: url(Image/Login/LoginBtn.png) no-repeat;" onclick="javascript:Login()">
										</td>
									</tr>
									<tr>
										<td colspan="2" style="height: 185px;">
											&nbsp;
										</td>
									</tr>
								</table>
							</td>
							<td style="width: 220px;"></td>
						</tr>
					</table>
				</td>
				<td style="background: url(Image/Login/Login_bg.png) repeat-x;"
					id="tdRight">
					&nbsp;
				</td>
			</tr>
		</table>
	</body>
</html>
