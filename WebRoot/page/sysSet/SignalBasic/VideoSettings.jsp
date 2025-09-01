<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
	<head>
		<title>视频设置</title>
		<meta http-equiv="pragma" content="no-cache">
		<meta http-equiv="cache-control" content="no-cache">
		<meta http-equiv="expires" content="0">
		<meta http-equiv="keywords" content="keyword1,keyword2,keyword3">
		<meta http-equiv="description" content="This is my page">	
		
		<script src="../../../js/common.js" type="text/javascript"></script>
	<!-- 	<script type="text/javascript"
			src="../../../jeasyui/jquery-1.7.2.min.js"></script> -->
		<script type="text/javascript"
			src="../../../jeasyui/jquery.easyui.min.js"></script>
		<script type="text/javascript">
		var SIGID;
		$(function() {	
			
			SIGID = <%=request.getParameter("SIGNALID")%>;	
			$.post("signalvideo!LoadJsonList.action?SIGID=" + SIGID,
				function(data) {				  
					var selDriveWayID;
					var txtIPID ;
					//var txtMACID;

					for(var i=0;i<data.rows.length;i++){			
						selDriveWayID = "selDriveWay"+i;
						txtIPID = "txtIP"+i;
						//txtMACID = "txtMAC"+i;						
						//document.getElementById(selDriveWayID).value = data.rows[i].direction;	
						var selDriveWay=document.getElementById(selDriveWayID);
						for ( var j = 0; j < selDriveWay.length; j++) {						
							if (data.rows[i].direction==selDriveWay[j].value) {
								selDriveWay[j].selected=true;
								break;
							}
						}				
						document.getElementById(txtIPID).value = data.rows[i].ip;
						//document.getElementById(txtMACID).value = data.rows[i].mac;					
					}			
				});		
		});

	//赋值 日期控件
	function save() {
		submit();	//document.formSignal.submit(); //submit();	
		CloseWin();//$('#winEdit').window('close');
	}
	function submit() {

		var txtIPID ;
		//var txtMACID;
		var selDriveWayID;		
        var postPbjects;  
            
		postPbjects = '{ "video":'+'['
		for(var i=0;i<4;i++){
			txtIPID = "txtIP"+i;
			txtMACID = "txtMAC"+i;				
			selDriveWayID = "selDriveWay"+i;
			//alert("------selDriveWayID-------"+document.getElementById(selDriveWayID).value);
			// "mac": "'+document.getElementById(txtMACID).value+'",
			if(i==0)
				postPbjects += '{"ip": "'+document.getElementById(txtIPID).value+'", "direction":"'+document.getElementById(selDriveWayID).value+'" }'
			else
				postPbjects += ',{"ip": "'+document.getElementById(txtIPID).value+'", "direction":"'+document.getElementById(selDriveWayID).value+'" }'
		}
		postPbjects += ']'+'}';
		
		var url = 'signalvideo!Update.action?SIGID='+ SIGID;
		var params = {
			jsonObjects: postPbjects
		};

		$.post(url, params);
	}	
	
	function readinfo()
	{
	
	  //document.getElementById("thmac").style.display="none"
	  var jsonObjects;
        var url = 'communication!ReadSignalIPandPort.action?SIGID='+SIGID;
        var params = {
            jsonObjects: jsonObjects
        };
        $.post(url, params,function (data) {
        
        document.getElementById("selDriveWay0").selectedIndex=0;
        document.getElementById("selDriveWay1").selectedIndex=2;
        document.getElementById("selDriveWay2").selectedIndex=4;
        document.getElementById("selDriveWay3").selectedIndex=6;
        
        document.getElementById("txtIP0").value=data.nip;       
        document.getElementById("txtIP1").value=data.eip;        
        document.getElementById("txtIP2").value=data.sip;
        document.getElementById("txtIP3").value=data.wip;
        
        
        if(data.success=="ok")alert("读取成功！");
        else alert("读取失败！");

        });
	}
	
	</script>

	</head>
	<body>
		<table id="tbList" cellpadding="0" cellspacing="0" border="0"
			class="operatelisttable" style="padding: 4px">
			<tr>
				<th style="width: 100px" data-options="editor:{type:'combobox'}">
					视频
				</th>
				<th style="width: 100px">
					方向
				</th>
				<th>
					IP
				</th>
				<!-- <th id="thmac">
					MAC
				</th> -->		
			</tr>
			<tr>
				<td align="center">
					<img alt='img' width='60px' height='45px'
						src='../../../Image/Video.png' />
				</td>
				<td align="center">
					<select name='selDriveWay' id='selDriveWay0' style='width: 70px' class='editInput'>
						<option value='1'>
							北
						</option>
						<option value='2'>
							东北
						</option>
						<option value='4'>
							东
						</option>
						<option value='5'>
							东南
						</option>
						<option value='7'>
							南
						</option>
						<option value='8'>
							西南
						</option>
						<option value='A'>
							西
						</option>
						<option value='B'>
							西北
						</option>
					</select>
				</td>
				<td align="center">
					<input type='text' class='editInput' size='15' name='txtIP' id="txtIP0">
				</td>
				<!-- <td align="center">
					<input type='text' class='editInput' size='17' name='txtMAC' id="txtMAC0">
				</td> -->
			</tr>
			<tr>
				<td align="center">
					<img alt='img' width='60px' height='45px'
						src='../../../Image/Video.png' />
				</td>
				<td align="center"> 
					<select name='selDriveWay' id='selDriveWay1' style='width: 70px' class='editInput' >
						<option value='1'>
							北
						</option>
						<option value='2'>
							东北
						</option>
						<option value='4'>
							东
						</option>
						<option value='5'>
							东南
						</option>
						<option value='7'>
							南
						</option>
						<option value='8'>
							西南
						</option>
						<option value='A'>
							西
						</option>
						<option value='B'>
							西北
						</option>
					</select>
				</td>
				<td align="center">
					<input type='text' class='editInput' size='15' name='txtIP' id="txtIP1">
				</td>
				<!--<td align="center">
					<input type='text' class='editInput' size='17' name='txtMAC' id="txtMAC1">
				</td>  -->			
			</tr>
			<tr>
				<td align="center">
					<img alt='img' width='60px' height='45px'
						src='../../../Image/Video.png' />
				</td>
				<td align="center">
					<select name='selDriveWay' id='selDriveWay2' style='width: 70px' class='editInput'>
						<option value='1'>
							北
						</option>
						<option value='2'>
							东北
						</option>
						<option value='4'>
							东
						</option>
						<option value='5'>
							东南
						</option>
						<option value='7'>
							南
						</option>
						<option value='8'>
							西南
						</option>
						<option value='A'>
							西
						</option>
						<option value='B'>
							西北
						</option>
					</select>
				</td>
				<td align="center">
					<input type='text' class='editInput' size='15' name='txtIP' id="txtIP2">
				</td>
				<!--  <td align="center">
					<input type='text' class='editInput' size='17' name='txtMAC' id="txtMAC2">
				</td>-->
			
			</tr>
			<tr>
				<td align="center">
					<img alt='img' width='60px' height='45px'
						src='../../../Image/Video.png' />
				</td>
				<td align="center">
					<select name='selDriveWay' id='selDriveWay3' style='width: 70px' class='editInput'>
						<option value='1'>
							北
						</option>
						<option value='2'>
							东北
						</option>
						<option value='4'>
							东
						</option>
						<option value='5'>
							东南
						</option>
						<option value='7'>
							南
						</option>
						<option value='8'>
							西南
						</option>
						<option value='A'>
							西
						</option>
						<option value='B'>
							西北
						</option>
					</select>
				</td>
				<td align="center">
					<input type='text' class='editInput' size='15' name='txtIP' id="txtIP3">
				</td>
				<!--  <td align="center">
					<input type='text' class='editInput' size='17' name='txtMAC' id="txtMAC3">
				</td>-->			
			</tr>
		</table>
		<div class="bottomButton">
			<div style="float: left">
				<a href="javascript:save()" class="button" style="width: 70px;"><span
					class="book icon"></span>保&nbsp;&nbsp;存</a>
				<a href="javascript:CloseWin()" class="button" style="width: 70px;"><span
					class="cross icon"></span>取&nbsp;&nbsp;消</a>
			</div>
			<div style="float: left;padding-left:25px;">
				<img src="../../../Image/groupLine.png" alt=""/>
			</div>
		
 			<div style="float: left;margin-left:-15px">
				<a href="javascript:readinfo()" class="button" style="width: 70px;"><span class="ReadSignal icon"></span>读&nbsp;&nbsp;取</a>
			</div>
		</div>
		
		
	</body>
</html>
