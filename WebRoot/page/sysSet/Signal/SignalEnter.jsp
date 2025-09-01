<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<%
	String path = request.getContextPath();
%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
	<head>
		<title>信号机登记</title>

		<meta http-equiv="pragma" content="no-cache">
		<meta http-equiv="cache-control" content="no-cache">
		<meta http-equiv="expires" content="0">
		<meta http-equiv="keywords" content="keyword1,keyword2,keyword3">
		<meta http-equiv="description" content="This is my page">
		<script src="../../../js/checkRegex.js" type="text/javascript"></script>
	</head>

	<body>
		<form name="myform">
			<table width="100%" border="0" cellspacing="0" cellpadding="0">
				<tr>
					<td class="emptyRowHeight">
					</td>
				</tr>
				<tr>
					<td width="280px">
						<div title="信号机登记" style="padding: 20px">
							<table width="100%" border="0" cellspacing="0" cellpadding="0">
								<tr>
									<td style="width: 150px">
										路口：
									</td>
									<td>
										<input id="crossname" name="crossname" type="text"
											readonly="readonly" style="border: none" />
									</td>
								</tr>
								<tr>
									<td colspan="2" class="emptyRowHeight"></td>
								</tr>
								<tr>
									<td style="width: 150px">
										编码：
									</td>
									<td>
										<input id="txtCode" name="code" type="text"
											readonly="readonly" style="border: none" />
									</td>
								</tr>
								<tr>
									<td colspan="2" class="emptyRowHeight"></td>
								</tr>
								<tr>
									<td>
										IP：
									</td>
									<td>
										<input id="txtIP" name="ip" type="text" maxlength="20" />
									</td>
								</tr>
								<tr>
									<td colspan="2" class="emptyRowHeight"></td>
								</tr>
								<tr>
									<td style="width: 150px">
										Port：
									</td>
									<td>
										<input id="txtPort" name="port" type="text" maxlength="4" />
									</td>
								</tr>
								<tr>
									<td colspan="2" class="emptyRowHeight"></td>
								</tr>
								<tr>
									<td style="width: 150px">
										Server IP：
									</td>
									<td>
										<input id="txtServerIP" name="serverip" type="text" maxlength="20" />
									</td>
								</tr>
								<tr>
									<td colspan="2" class="emptyRowHeight"></td>
								</tr>
								<tr>
									<td style="width: 150px">
										Server Port：
									</td>
									<td>
										<input id="txtServerPort" name="serverport" type="text" maxlength="4" />
									</td>
								</tr>
								<tr>
									<td colspan="2" class="emptyRowHeight"></td>
								</tr>
								<tr>
									<td>
										MAC地址：
									</td>
									<td>
										<input id="txtMac" name="mac" type="text" maxlength="20" readOnly="readonly"/>
									</td>
								</tr>
								<tr>
									<td colspan="2" class="emptyRowHeight"></td>
								</tr>
								<tr>
									<td>
										协议：
									</td>
									<td>
										<select id="ntcip" name="ntcip" style="width:130px">
											<option value="-1">
												请选择
											</option>
											<option value="0">
												自存
											</option>
											<option value="1">
												国标
											</option>
											<option value="2">
												NTCIP
											</option>
										</select>
									</td>
								</tr>
								<tr>
									<td colspan="2" class="emptyRowHeight">
										<br>
										<br>
									</td>
								</tr>
								</td>
							</table>
						</div>

					</td>
					<td>
					    <div id="ReadSignalResult" style="border:1px solid #d3d3d3;width:200px;overflow:auto;">							
						</div>		
						<div id="divsiginfo" style="display:none">
							<table>
							   <tr>
									<td colspan="2">
									 <img alt="" src="">
									</td>
								</tr>
								<tr>
									<td colspan="2" style="font-weight:bold">信号机信息：</td>
								</tr>
								<tr>
									<td style="width: 100px">
										IP地址：
									</td>
									<td>
										<input id="infoIP" type="text"
											readonly="readonly" style="border: none" />
									</td>
								</tr>
								<tr>
									<td style="width: 100px">
										子网掩码：
									</td>
									<td>
										<input id="infomask" type="text"
											readonly="readonly" style="border: none" />
									</td>
								</tr>
								<tr>
									<td style="width: 100px">
										网关：
									</td>
									<td>
										<input id="infogate" type="text"
											readonly="readonly" style="border: none" />
									</td>
								</tr>
								<tr>
									<td style="width: 100px">
										端口号：
									</td>
									<td>
										<input id="infoport" type="text"
											readonly="readonly" style="border: none" />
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
				<a href="javascript:GetCode()" class="button" style="width: 140px;"><span class="ReadSignal icon"></span>连接并读取信号机</a>
			    <a href="javascript:SetCode()" class="button" style="width: 70px;"><span class="ReadSignal icon"></span>设置IP</a>
			    
			</div>
		</form>
	</body>
	<script type="text/javascript">
	var oldip="";
	$(function() {
		$.post("Signal!LoadJsonBusiness.action?SIGNALID=" + $("#sigid").val(),
				function(data) {
					$('#crossname').val(data.name), 
					$('#txtCode').val(data.code), 
					$('#txtIP').val(data.ip), 
					oldip= data.ip;
					$('#txtPort').val(data.port), 
					$('#txtServerIP').val(data.serverip), 
					$('#txtServerPort').val(data.serverport), 
					$('#txtMac').val(data.mac), 
					$('#ntcip').val(data.ntcip);
					
					if(data.readtimestr!=""){					
						var divstr = "最后一次读取信号机记录时间："+ data.readtimestr + "...<br/><br/>";
					    $("#ReadSignalResult").html(divstr);
					}
				});
			readtime="";	

	});

	function save() {
		//document.myform.submit();
		submit();
	}
    var readtime;
	function submit() {
	    var url = 'Signal!IsUnique.action';
		var params = {
			sigid : $("#sigid").val(),
			ip : $('#txtIP').attr('value'),
			port:$('#txtPort').attr('value'),
			serverip:$('#txtServerIP').attr('value'),
			serverport:	$('#txtServerPort').attr('value'),
			mac : $('#txtMac').attr('value'),
			ntcip : $('#ntcip').attr('value'),
			readtimestr: readtime,			
			code : $('#txtCode').attr('value')

		};
		$.post(url, params, function(data) {
		   
			 passcheck = (data.unique=="1");
 
          	if (passcheck==false)
		   {
		    	alert("IP不能重复");
		        return;
		   } else  if ($('#txtIP').attr('value')=='') {
		   
		   		alert("必须设置IP");
		        return;
		   }    else{
		   
		   		url = 'Signal!Update.action';		
				$.post(url, params, showGraphic, 'json');
				alert("信号机登记成功");
		   		
		   
		   }
		});
		
				
	}

	function CloseWin() {
		$('#winEdit').window('close');
	}
	
	function GetCode() {
			var url = 'communication!ReadSignal.action';
 			var jsonObjects;
 			jsonObjects= '{"ip":';
 			jsonObjects+= document.getElementById("txtIP").value;
 			jsonObjects +='}';
 			//alert(url);
            var params = {
            	jsonObjects : jsonObjects
            };
            var success ='';
           
            $.post(url, params,function (data) {
				document.getElementById("txtCode").value = data.code;		
           	    document.getElementById("txtMac").value = data.mac;
           	    oldip = document.getElementById("txtIP").value;
				success = data.success;	
				 //alert(success);
				 if (success=='ok'){	  
		            alert("连接信号机成功！");
		            submit();
		            
		            
		            $("#ReadSignalResult").html($("#ReadSignalResult").html()+"开始读取信号机的信息，上传到中心服务器。读取中，请等待！");
		    	    $.post("communication!ReadAllSignal.action?SIGID="+$("#sigid").val(),function(data){  
		    		    var result = (data.success=="ok"?"读取信号机成功":"读取信号机失败!"+data.errormsg);
					
					    var divstr = result + "...<br/><br/>";
					    $("#ReadSignalResult").html(divstr);
					    readtime = TimeHelper.format(date) ;
		            	 submit();	  
		            	 readtime="";  
				    });
		            
		            
			    	//var SIGID = SIGID;
					//获取信号机的编码
		 			var url = 'communication!ReadSignalIPandPort.action?SIGID=' + $("#sigid").val()+'&IP='+document.getElementById("txtIP").value;
		 			var jsonObjects;
		 			//jsonObjects= '{"ip":';
		 			//jsonObjects +=' "192.168.0.10"';
		 			//jsonObjects+= document.getElementById("ip").value;
		 			//jsonObjects +='}';
		 			//alert(url);
		            var params = {
		            	jsonObjects : jsonObjects
		            };
		            $.post(url, params,function (data) {
		                 if (data.success=="ok"){	
			            	 document.getElementById("txtIP").value = data.ip;		
			            	 document.getElementById("infoIP").value = data.ip;
			            	 document.getElementById("infomask").value = data.mask;
			            	 document.getElementById("infogate").value = data.gateway;
			            	 document.getElementById("infoport").value = data.portno;
			            	 document.getElementById("divsiginfo").style.display="block";
			            	 
			            	 
			            	 $('#txtPort').val(data.portno);
							 $('#txtServerIP').val(data.serverip); 
							 $('#txtServerPort').val(data.serverportno); 
		            	 }	
       
			
		            });
	            }else{
	            	alert("连接信号机失败，请确认IP！");
	            }
					
            });
	       
     	}
     	
     	function SetCode(){
     		
		 			var url = 'communication!WriteSignalIPandPort.action?SIGID=' + $("#sigid").val()+'&IP='+oldip;
		 			var jsonObjects;

		 			jsonObjects= '{"ip":"' + $('#txtIP').attr('value')+ '",';
		 			jsonObjects +=' "portno":"' + $('#txtPort').attr('value') + '",';
		 			jsonObjects +=' "serverip":"' + $('#txtServerIP').attr('value') + '",';
		 			jsonObjects +=' "serverportno":"' + $('#txtServerPort').attr('value') + '"}';
		            var params = {
		            	jsonObjects : jsonObjects
		            };
		            $.post(url, params,function (data) {		                
		            	 alert(data.success=="ok"?"设置信号机IP成功":"设置信号机IP失败");	           
			
		            });
	           
     	
     	}
</script>
</html>
