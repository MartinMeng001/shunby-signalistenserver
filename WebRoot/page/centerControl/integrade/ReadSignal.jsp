<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<%
	String path = request.getContextPath();
	session.setAttribute("moduleName", "module.control");
	String basePath = request.getScheme() + "://"
			+ request.getServerName() + ":" + request.getServerPort()
			+ path + "/";
%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
	<head>

		<title>读取信号机</title>

		<meta http-equiv="pragma" content="no-cache"/>
		<meta http-equiv="cache-control" content="no-cache"/>
		<meta http-equiv="expires" content="0"/>
		<meta http-equiv="keywords" content="keyword1,keyword2,keyword3"/>
		<meta http-equiv="description" content="This is my page"/>

		<link rel="stylesheet" href="../../../jeasyui/thems/gray/easyui.css"
			type="text/css" />
		<link rel="stylesheet" href="../../../jeasyui/thems/icon.css"
			type="text/css" />
		<link rel="stylesheet" href="../../../CSS/Common.css" type="text/css" />
		<link rel="stylesheet"
			href="../../../CSS/stylesheets/css3buttonslist.css" type="text/css" />
		<link rel="stylesheet" href="../../../CSS/PublicUI.css"
			type="text/css" />
		<link rel="stylesheet" href="../../../CSS/ListPageStyle.css"
			type="text/css" />
		<script type="text/javascript"
			src="../../../jeasyui/jquery-1.7.2.min.js"></script>
		<script type="text/javascript"
			src="../../../jeasyui/jquery.easyui.min.js"></script>
		<script type="text/javascript"
			src="../../../jeasyui/datagrid-scrollview.js"></script>
		<SCRIPT src="../../../js/common.js" type="text/javascript"></SCRIPT>
		
		<script type="text/javascript"><!--
			var SIGNALID;
			function LoadArea() {
		        $('#signalul').tree({
		            url: 'region!LoadSignalAndRegionTree.action',
		            animate: true,
		            iconCls: 'tree-area',
		            checkbox: false,
		            onlyLeafCheck: $(this).is(':checked')/*,
		            onCheck: function (row, value) {
		               	var signalid = row.id.split(':')[0];
		            }*/
		        });
		    }
		    
		    $(function () {
		        LoadArea();   
		        		        
		        $("#winpage").height($(document).height() - 75);  
		         
		        $("#signalul").height($(document).height() - 115);   
		        
		        $("#ReadSignalResult").height($(document).height() - 163);    
		    });
		    
		    function CheckSignal(){
		    
		    	var signalidstr = $('#signalul').tree('getSelected').id.toString();
		    	if(signalidstr.indexOf(':')!=-1){
		    		SIGNALID = signalidstr.split(':')[0];
		    	}
		    			    	
		    	if(SIGNALID==null||SIGNALID==""){
		    		alert("请选择信号机");
		    		return false;
		    	}
		    	
		    	return true;
		    }
		    
		    function CheckSignalOfMultiple(signalarr){
		    		    	
		    	if(signalarr==null||signalarr.length<=0){
		    		alert("请选择信号机");
		    		return false;
		    	}
		    	
		    	return true;
		    }
		    
		    function CanWriteSignal(stext){
		    	
		    	//if((stext.indexOf('(')==-1)&&(stext.indexOf(')')==-1)){
		    	//	alert("信号机 "+stext+" 没有配置IP，请先登记IP");
		    	//	return false;
		    	//}	
		    	
		    	return true;	    	
		    }
		        
		    function ReadSignal() {
		    	if(!CheckSignal())return;
		    			    	
		    	if(!CanWriteSignal($('#signalul').tree('getSelected').text))return;
		    	$("#ReadSignalResult").html($("#ReadSignalResult").html()+"开始读取信号机的信息，上传到中心服务器。读取中，请等待！");
		     	//var params = {SIGID:SIGNALID}; 
		    	$.post("communication!ReadAllSignal.action?SIGID="+SIGNALID,function(data){  
		    		var result = (data.success=="ok"?"读取信号机成功":"读取信号机失败!"+data.errormsg);
					
					var divstr = result + "...<br/><br/>";
					$("#ReadSignalResult").html(divstr);
				});
			}
			
			function ReadMultiple() {
		    	var signalarr = $('#signalul').tree('getChecked');
		    	
		    	if(!CheckSignalOfMultiple(signalarr))return;
		    			    	
		    	for(var i=0;i<signalarr.length;i++){
		    			    	
		    		if(!CanWriteSignal(signalarr[i].text))return;
		    		
		    		var sid = signalarr[i].id.split(':')[0];
		    	
		    		var params = {SIGID:sid}; 
		    		$.ajax({  
						async: false,
						url: "communication!ReadAllSignal.action",
						data:params,
						success: function(data){  
				    		var result = (data.success=="ok"?"读取'"+data.text+"'信号机成功":"读取'"+data.text+"'信号机失败");
					
							var divstr = result + "...<br/><br/>";
							$("#ReadSignalResult").html($("#ReadSignalResult").html()+divstr);
				    	}					
					});
		    	}	
			}
		--></script>
	</head>


	<body style="margin: 0; padding: 0;">
		<div id="WinDiv" class="giswindow" title="读取信号机"
			style="width: 1000px; vertical-align: top;">
			<div class="gisTitle">
				读取信号机
			</div>
			<img alt="" src="../../../Image/right-close.png" style="float: right; cursor: pointer;"
				onclick="CloseWinAndFooter('readsignal');" />	
			<div style="clear: both;"></div>
			<div id="winpage" class="alldiv"><div style="padding: 20px;">
				<table cellpadding="0" cellspacing="0" border="0"
					style="margin: 0; padding: 0; width: 96%;">
					<tr>
						<td valign="top" align="left" style="width:340px;">
						<div title="信号机" style="width:340px;border:1px solid #d3d3d3;">
		                     <ul class="easyui-tree" id="signalul">
		                     </ul>
		                </div>
	               		</td>
	               		<td style="width:30px;"></td>
	               		<td align="left" valign="top">		

							<br />	               		
							<a class="button" href="javascript:ReadSignal()" style="width:80px;">
							<span class="ReadSignal icon"></span>读取</a>	

							<br />	
							<br/>
							<div id="ReadSignalResult" style="border:1px solid #d3d3d3;width:100%;overflow:auto;">							
							</div>			              
	                	</td>
                	</tr>
                </table>
			</div>
		</div></div>
	</body>
</html>
