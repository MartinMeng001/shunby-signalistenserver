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

		<title>新建信号机</title>

		<meta http-equiv="pragma" content="no-cache"/>
		<meta http-equiv="cache-control" content="no-cache"/>
		<meta http-equiv="expires" content="0"/>
		<meta http-equiv="keywords" content="keyword1,keyword2,keyword3"/>
		<meta http-equiv="description" content="This is my page"/>

		<link rel="stylesheet" href="../../../jeasyui/thems/gray/easyui.css" type="text/css" />
		<link rel="stylesheet" href="../../../jeasyui/thems/icon.css" type="text/css" />
		<link rel="stylesheet" href="../../../CSS/Common.css" type="text/css" />
		<link rel="stylesheet" href="../../../CSS/stylesheets/css3buttonslist.css" type="text/css" />
		<link rel="stylesheet" href="../../../CSS/PublicUI.css" type="text/css" />
		<link rel="stylesheet" href="../../../CSS/ListPageStyle.css" type="text/css" />
		<script type="text/javascript" src="../../../jeasyui/jquery-1.7.2.min.js"></script>
		<script type="text/javascript" src="../../../jeasyui/jquery.easyui.min.js"></script>
		<script type="text/javascript" src="../../../jeasyui/datagrid-scrollview.js"></script>
		<SCRIPT type="text/javascript" src="../../../js/common.js"></SCRIPT>
		 
		<script type="text/javascript">
		    var SIGNALID;
			function LoadArea() {
		        $('#signalul').tree({
		            url: 'region!LoadSignalAndRegionTree.action',
		            animate: true,
		            iconCls: 'tree-area',
		            //checkbox: true,
		            //cascadeCheck:false,
		            onlyLeafCheck:true,
		            //onlyLeafCheck: $(this).is(':checked'),
		            
		            onCheck: function (row, value) {
		               	//SIGNALID = row.id.split(':')[0];
		               	alert("ddddd");
		            },
		            onClick:function(id, text, attributes,target){
		               var signalidstr = $('#signalul').tree('getSelected').id.toString();
				    	if(signalidstr.indexOf(':')!=-1){
				    		SIGNALID = signalidstr.split(':')[0];
				    		checknewsignal();
				    	}
		            
		            }
		        });
		    }
		    
		    $(function () {
		        LoadArea();   
		        
		        $("#winpage").height($(document).height() - 75);  
		         
		        $("#signalul").height($(document).height() - 205);     
		    });
		    
		    function CheckSignal(){
		    	if($('#signalul').tree('getSelected')==null){
		    		alert("请选择信号机");
		    		return false;
		    	}
		    	
		    	var signalidstr = $('#signalul').tree('getSelected').id.toString();
		    	
		    	if(signalidstr.indexOf(':')!=-1){
		    		SIGNALID = signalidstr.split(':')[0];
		    		
		    		$("#sigid").val(signalidstr.split(':')[0]);
		    		$("#crossid").val(signalidstr.split(':')[1]);
		    	}
		    			    	
		    	if(SIGNALID==null||SIGNALID==""){
		    		alert("请选择信号机");
		    		return false;
		    	}else{
		    	  		
		                if (cancheck==1){
			    	    if( channelcheck =="0"){
				    	    alert("请先到路口设置中设置相关路口的渠化信息！");
				    		return false;
			    	    }else if (lightcheck=="0"){
			    	    	alert("请先设置信号机的灯组通道配置信息！");
				    		return false;
			    	    }else if (lightrulecheck=="0"){
			    	    	alert("请先设置信号机的灯组冲突规则信息！");
				    		return false;
			    	    }else if (schemecheck=="0"){
			    	    	alert("请先设置信号机的方案信息！");
				    		return false;
			    	    }else if (dayplancheck==""){
			    	    	alert("请先设置信号机的日计划信息！");
				    		return false;
			    	    }else if (schedulecheck==""){
			    	    	alert("请先设置信号机的周日调度信息！");
				    		return false;
			    	    }
		    	    }
		
		    	}
		    	
		    	return true;
		    }
		    
		    function setCarChannel() {
				if(!CheckSignal())return;
						    	
		        openWin('#winEdit', '车道设置', 850, 400, "../../sysSet/SignalBasic/CrossChannelSettings.jsp?READONLY=0&SIGID='" + SIGNALID + "'");
		        checknewsignal();
		    }
	        function setChannel() {
		        if(!CheckSignal())return;
		        
		        openWin('#winEdit', '通道配置', 800, 520, "Signal!Channelpage.action?READONLY=0&SIGID='" + SIGNALID + "'");
		        checknewsignal();
		      
		    }
		    function setRules() {
		       if(!CheckSignal())return;

		       openWin('#winEdit', '冲突规则表', 1000, 530, "Signal!Conflictpage.action?SIGID='" + SIGNALID + "'");
		       checknewsignal();
		       
		    }
		    function callPhasetable() {
		        if(!CheckSignal())return;
		        
		        openWin('#winEdit', '相位相序表', 1000, 530, "signalcontrol!callphasetable.action?SIGID=" + SIGNALID);
		        checknewsignal();
		       
		    }
		    function callScheme() {
		        if(!CheckSignal())return;
		        
		        openWin('#winEdit', '信号机配时方案', 1000, 530, "signalcontrol!callscheme.action?SIGID=" + SIGNALID);
		        checknewsignal();
		     
		    }
		    function callDayplan() {
		        if(!CheckSignal())return;
		        
		        openWin('#winEdit', '信号机日计划', 1000, 530, "signalcontrol!calldayplan.action?SIGID=" + SIGNALID);
		        checknewsignal();
		    }
		    function callWeekplan() {
		        if(!CheckSignal())return;
		        
		        openWin('#winEdit', '信号机周日调度方案', 850, 500, "SignalWeekschedule!Load.action?SIGID=" + SIGNALID);
		        checknewsignal();
		    }
		    function callHolidayplan() {
		        if(!CheckSignal())return;
		        
		        openWin('#winEdit', '信号机节假日调度方案', 940, 530, "SignalHolidayschedule!Load.action?SIGID=" + SIGNALID);

		    }
		    function callSpecialplan() {
		        if(!CheckSignal())return;
		        
		        openWin('#winEdit', '信号机特殊时段调度方案', 1000, 530, "signalcontrol!callspecialplan.action?SIGID=" + SIGNALID);
		    }
		    
		    function CallSendSignal() {		
		    	if(!CheckSignal())return;		    	
		    	
		    	if(!CanWriteSignal($('#signalul').tree('getSelected').text))return;
		    	
		     	var params = {SIGID:SIGNALID}; 
		    	$.post("communication!WriteAllSignal.action",params,function(data){  
		    		var result = (data.success=="ok"?"信号机下发成功":"信号机下发失败");
					alert(result);
				});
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
		    	//	alert("信号机 "+stext+" 没有配置IP，无法完成下发操作，请检查");
		    	//	return false;
		    	//}	
		    	
		    	return true;	    	
		    }
			function CallSendMultiple() {
			
		    	var signalarr = $('#signalul').tree('getChecked');
		    	
		    	if(!CheckSignalOfMultiple(signalarr))return;
		    	
		    	var result = "";
		    	for(var i=0;i<signalarr.length;i++){
		    			    	
		    		if(!CanWriteSignal(signalarr[i].text))return;
		    		
		    		var sid = signalarr[i].id.split(':')[0];
		    	
		    		var params = {SIGID:sid}; 
		    		$.ajax({  
						async: false,
						url: "communication!WriteAllSignal.action",
						data:params,
						success: function(data){  			    	 
				    		result = data.success;
				    	}					
					});
					
					if(result!="ok")break;
		    	}
		    	
		    	result = (result=="ok"?"选择信号机下发成功":"选择信号机下发失败");				
			}
		
	 	var channelcheck;
    	var lightcheck;
		var lightrulecheck;	
		var stagecheck;		
		var schemecheck;			
		var dayplancheck;
		var schedulechec;
		var cancheck = 0;		
	   function checknewsignal(){
	      cancheck = 0;
	      $.post("Signal!NewSignalCheck.action?SIGID="+SIGNALID,function(data){  
		    	 channelcheck = data.channelcheck;
		    	 lightcheck= data.lightcheck;
				 lightrulecheck=data.lightrulecheck;	
				 stagecheck = data.stagecheck;		
				 schemecheck= data.schemecheck;			
				 dayplancheck=data.dayplancheck;
				 schedulecheck=data.schedulecheck;
	             cancheck = 1;
	      });
	  }		
		</script>
	</head>


	<body style="margin: 0; padding: 0;">
		<div id="WinDiv" class="giswindow" title="新建信号机"
			style="width: 1000px; vertical-align: top;">
			<div class="gisTitle">
				新建信号机
			</div>
			<img alt="" src="../../../Image/right-close.png" style="float: right; cursor: pointer;"
				onclick="CloseWinAndFooter('newsignal');" />	
			<div style="clear: both;"></div>
			<div id="winpage" class="alldiv"><div style="padding: 20px;">
				<table cellpadding="0" cellspacing="0" border="0"
					style="margin: 0; padding: 0; width: 95%;">
					<tr>
						<td valign="top" align="left" style="width:340px;">
						<div title="信号机" style="width:340px;border:1px solid #d3d3d3;">
		                     <ul class="easyui-tree" id="signalul">
		                     </ul>
		                     <br/>
		                     <br/>
		                    <hr style="width:98%;" align="center" />	
							<a class="button" href="javascript:CallSendSignal()" style="width:80px;">
							<span class="CallSend icon"></span>下发</a>	
							<!--  <a class="button" href="javascript:CallSendMultiple()" style="width:80px;">
							<span class="CallSend icon"></span>下发选中</a>	-->
							<div style="clear:both;height:8px;">&nbsp;</div>
		                </div>
	               		</td>
	               		<td style="width:30px;"></td>
	               		<td align="left" valign="top">	
	               			<div>第一步：准备路口车道设置。	</div>               		
		                	<a href="javascript:setCarChannel()" class="button">
		                	<span class="CarChannelSet icon"></span>车道设置</a>
							<br />
							<br />	
							<div>第二步：准备信号机通道设置。	</div>						
							<a href="javascript:setChannel()" class="button">
							<span class="ChannelSet icon"></span>通道配置</a>
							<br />
							<br />
							<div>第三步：准备信号机通道冲突表设置。	</div>
							<a href="javascript:setRules()" class="button">
							<span class="RulesSet icon"></span>冲突规则表</a>
							<br />
							<br />
							<div>第四步：准备信号机方案所用的相位相序设置。	</div>
							<a class="button" href="javascript:callPhasetable()">
							<span class="CallPhasetable icon"></span>相位相序表 </a>
							<br />
							<br />
							<div>第五步：准备信号机方案设置。	</div>
							<a class="button" href="javascript:callScheme()">
							<span class="CallScheme icon"></span>配时方案</a>
							<br />
							<br />
							<div>第六步：准备信号机日计划时段设置。	</div>
							<a class="button" href="javascript:callDayplan()">
							<span class="CallDayplan icon"></span>日计划</a>
							<br />
							<br />
							<div>第七步：准备信号机周日调度设置，以及节假日调度、特殊时段调度。	</div>
							<a class="button" href="javascript:callWeekplan()">
							<span class="CallWeekplan icon"></span>周日调度</a>

							<a class="button" href="javascript:callHolidayplan()">
							<span class="CallHolidayplan icon"></span>节假日调度</a>

							<a class="button" href="javascript:callSpecialplan()">
							<span class="CallSpecialplan icon"></span>特殊时段调度</a>	
							<br />
							<br />										              
	                	</td>
                	</tr>
                </table>
			</div></div>
		</div>
		<div id="winEdit">
		</div>
		<input id="sigid" type="hidden" />
		<input id="crossid" type="hidden" />
	</body>
</html>
