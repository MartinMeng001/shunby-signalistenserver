<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<%
String path = request.getContextPath();
String basePath = request.getScheme()+"://"+request.getServerName()+":"+request.getServerPort()+path+"/";
%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
  <head>
    
    <title>修改密码</title>
    
	<meta http-equiv="pragma" content="no-cache">
	<meta http-equiv="cache-control" content="no-cache">
	<meta http-equiv="expires" content="0">    
	<meta http-equiv="keywords" content="keyword1,keyword2,keyword3">
	<meta http-equiv="description" content="This is my page">
	
	<link rel="stylesheet" href="../../jeasyui/thems/gray/easyui.css"
		type="text/css"></link>
	<link rel="stylesheet" href="../../jeasyui/thems/icon.css"
		type="text/css"></link>
	<link rel="stylesheet" href="../../CSS/jeasyui.css" type="text/css"></link>
	<link rel="stylesheet" href="../../CSS/Common.css" type="text/css"></link>
	<link rel="stylesheet" href="../../CSS/css3buttons.css"
		type="text/css"></link>
	<link rel="stylesheet" href="../../CSS/stylesheets/css3buttonslist.css"
		type="text/css"></link>
	<link rel="stylesheet" href="../../CSS/PublicUI.css"
		type="text/css"></link>
	<link rel="stylesheet" href="../../CSS/ListPageStyle.css"
		type="text/css"></link>
	<script type="text/javascript"
		src="../../jeasyui/jquery-1.7.2.min.js"></script>
	<script type="text/javascript"
		src="../../jeasyui/jquery.easyui.min.js"></script>
 	<script type="text/javascript"
			src="../../jeasyui/datagrid-scrollview.js"></script>
		<script src="../../js/common.js" type="text/javascript"></script>
		<script src="../../js/md5.js" type="text/javascript"></script>

  </head>
  
<body   style="margin: 0; padding: 0;">
		<div id="WinDiv" class="giswindow" title="修改密码"
			style="width: 535px; height:310px;vertical-align:middle;margin-left:250px;margin-top:100px;">
			<div class="gisTitle"> 
				修改密码
			</div>
			<img alt="" src="../../Image/right-close.png"
				style="float: right; cursor: pointer;" onclick="CloseWinAndFooter('changepwd');"/>
			<div style="clear: both;"></div>

			<div style="width: 435px; height:460px;margin-top:15px;margin-left:5px">
			<table>
			<tr><td>用户名：</td><td><input type="text" name="loginname" id="loginname" style="border:none;background: transparent;" readonly="readonly" value="<%=session.getAttribute("username") %>"/></td></tr>
			<tr><td>原密码：</td><td><input type="password" name="pwd1" id="pwd1"/></td></tr>
			<tr><td>新密码：</td><td><input type="password" name="pwd2" id="pwd2"/></td></tr>
			<tr><td>确认新密码：</td><td><input type="password" name="pwd3" id="pwd3"/></td></tr>
			</table>
			</div>	
			<div class="bottomButton">
			<a href="javascript:Save()" class="button" style="width: 70px;"><span
				class="book icon"></span>保&nbsp;&nbsp;存</a>
			<a href="javascript:reset()" class="button"
				style="width: 70px;"><span class="cross icon"></span>重&nbsp;&nbsp;置</a>
			</div>			
		
			</div>
   
  </body>
 <script type="text/javascript">
 function reset()
 {
     $('#pwd1').val("");
     $('#pwd2').val("");
     $('#pwd3').val("");
 }
function Save()
{
    var pwd1 = $('#pwd1').attr('value');
    var pwd2 = $('#pwd2').attr('value');
    var pwd3 = $('#pwd3').attr('value');
    
    if(pwd2!=pwd3)
    {
        alert("两次输入的密码不一致！");
       	return;
    }
    else if(pwd1==pwd2)
    {
        alert("原密码和新密码相同！");
       	return;
    }
    else
    {
        
 	        var url = 'loginaction!ChangePwd.action';
		    var params = {
		        loginname:$('#loginname').attr('value'),
		        pwd1:hex_md5($('#pwd1').attr('value')),
		        pwd:hex_md5($('#pwd3').attr('value'))		     
			}; 
			
			$.post(url, params,function (data) {
					if(data.msg=="success")
					 alert("修改密码成功");		
					else if(data.msg=="pwdNotExist")
					alert("原密码不正确！");	
					else 
					{
					   alert("修改密码错误！")
					}
					
            	});
	}   
}
</script>
</html>

