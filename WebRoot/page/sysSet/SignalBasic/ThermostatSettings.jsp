<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<%
	String path = request.getContextPath();
	String basePath = request.getScheme() + "://"
			+ request.getServerName() + ":" + request.getServerPort()
			+ path + "/";
%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
	<head>
		<title>温控设置</title>
		<meta http-equiv="pragma" content="no-cache">
		<meta http-equiv="cache-control" content="no-cache">
		<meta http-equiv="expires" content="0">
		<meta http-equiv="keywords" content="keyword1,keyword2,keyword3">
		<meta http-equiv="description" content="This is my page">
		<link rel="stylesheet" href="../../../CSS/stylesheets/css3buttonsedit.css"
			type="text/css"></link>		
		<link rel="stylesheet" href="../../../CSS/jeasyui.css" type="text/css"></link>
		<link rel="stylesheet" href="../../../CSS/Common.css" type="text/css"></link>
		<!--<script type="text/javascript"
			src="../../../jeasyui/jquery-1.7.2.min.js"></script>-->
			
		<script type="text/javascript"
			src="../../../jeasyui/jquery.easyui.min.js"></script>
	</head>
		
	<body>
		<form action="Signal!SaveTemperature.action" method="post"
			name="formSignal">

			<table  border="0" cellspacing="0" cellpadding="0" style="padding:20px;width:100%;">
				<tr>
					<td width="100">
						<input type="hidden" id="sigid" name="sigid" />
						<input id="txtSIGID" name="signalid" type="hidden" />
					</td>
					<td id="lbCheckField" style="color: red"></td>
					<td colspan="3"></td>
				</tr>
				
				<tr>
					<td colspan="5" class="emptyRowHeight">
					<br></td>
				</tr>
				<tr>
					<td width="80px">
						北输出板：
					</td>
					<td width="120px">
						<select id="ntype" name="ntype" style="width:105px;" class="easyui-combobox">
						  <option value="0">未使用</option>  
       					  <option value="1">风扇</option>
       					   <option value="2">加热器</option>
						</select>
					</td>
					<td width="80px">
						温度设置：
					</td>
					<td width="180px">
						<input id="txtT_N" name="lowtemperature" 
							maxlength="40" style="width: 110px" class="easyui-numberspinner"
							onchange="changewidth()"   data-options="min:-40,max:70,disabled:true"/>
						摄氏度
					</td>
					<td width="160px">

							<div style="background:url('../../../Image/cold.png') no-repeat;">
							<table border="0" width="160px" height="15px" style="padding-left:26px;padding-top:3px">
								<tr>
									<td id="txtT_Nshow" style="background:url('../../../Image/tempre.png') repeat-x;">
									</td>
									<td>
									</td>
								</tr>
							</table>
						</div>
					</td>
				</tr>
				<tr>
					<td colspan="5" class="emptyRowHeight">
					</td>
				</tr>
				<tr>
					<td>
						东输出板：
					</td>
					<td>
						<select id="etype" name="etype" style="width:105px;" class="easyui-combobox">
						  <option value="0" selected="selected">未使用</option>  
       					  <option value="1">风扇</option>
       					   <option value="2">加热器</option>
						</select>
					</td>
					<td width="80px">
						温度设置：
					</td>
					<td width="180px">
						<input id="txtT_E" name="lowtemperature" 
							maxlength="40" style="width: 110px" class="easyui-numberspinner"
							onchange="changewidth()"   data-options="min:-40,max:70,disabled:true"/>
						摄氏度
					</td>
					<td width="160px">

							<div style="background:url('../../../Image/cold.png') no-repeat;">
							<table border="0" width="160px" height="15px" style="padding-left:26px;padding-top:3px">
								<tr>
									<td id="txtT_Eshow" style="background:url('../../../Image/tempre.png') repeat-x;">
									</td>
									<td>
									</td>
								</tr>
							</table>
						</div>
					</td>
				</tr>
				<tr>
					<td colspan="5" class="emptyRowHeight">
					</td>
				</tr>
				<tr>
					<td>
						南输出板：
					</td>
					<td>
						<select id="stype" name="stype" style="width:105px;" class="easyui-combobox">
							<option value="0">未使用</option>  
       					    <option value="1">风扇</option>
       					     <option value="2">加热器</option>
       					</select>
					</td>
					<td width="80px">
						温度设置：
					</td>
					<td width="180px">
						<input id="txtT_S" name="lowtemperature" 
							maxlength="40" style="width: 110px" class="easyui-numberspinner"
							onchange="changewidth()"   data-options="min:-40,max:70,disabled:true"/>
						摄氏度
					</td>
					<td width="160px">

							<div style="background:url('../../../Image/cold.png') no-repeat;">
							<table border="0" width="160px" height="15px" style="padding-left:26px;padding-top:3px">
								<tr>
									<td id="txtT_Sshow" style="background:url('../../../Image/tempre.png') repeat-x;">
									</td>
									<td>
									</td>
								</tr>
							</table>
						</div>
					</td>
				</tr>
				<tr>
					<td colspan="5" class="emptyRowHeight">
					</td>
				</tr>
				<tr>
					<td>
						西输出板：
					</td>
					<td>
						<select class="easyui-combobox" id="wtype" name="wtype" style="width:105px;" >
							<option value="0">未使用</option>  
       					    <option value="1">风扇</option>
       					    <option value="2">加热器</option>
       				    </select>
					</td>
					<td width="80px">
						温度设置：
					</td>
					<td width="180px">
						<input id="txtT_W" name="lowtemperature" 
							maxlength="40" style="width: 110px" class="easyui-numberspinner"
							onchange="changewidth()"   data-options="min:-40,max:70,disabled:true"/>
						摄氏度
					</td>
					<td width="160px">

							<div style="background:url('../../../Image/cold.png') no-repeat;">
							<table border="0" width="160px" height="15px" style="padding-left:26px;padding-top:3px">
								<tr>
									<td id="txtT_Wshow" style="background:url('../../../Image/tempre.png') repeat-x;">
									</td>
									<td>
									</td>
								</tr>
							</table>
						</div>
					</td>
				</tr>
				<tr>
					<td colspan="5" class="emptyRowHeight">
					<br></td>
				</tr>
			</table>
			<div class="bottomButton">
				<div style="float: left;">
					<a href="javascript:save()" class="button" style="width: 70px;"><span
						class="book icon"></span>保&nbsp;&nbsp;存</a>
					<a href="javascript:CloseWin()" class="button" style="width: 70px;"><span
						class="cross icon"></span>取&nbsp;&nbsp;消</a>					
				</div>
				<div style="float: left;padding-left:25px;">
					<img src="../../../Image/groupLine.png" alt=""/>
				</div>
				<div style="float: left;margin-left:-15px">
					<a href="javascript:SignalRead()" class="button" style="width: 70px;"><span
						class="ReadSignal icon"></span>读&nbsp;&nbsp;取</a>
					<a href="javascript:SignalWrite()" class="button" style="width: 70px;"><span
						class="CallSend icon"></span>下&nbsp;&nbsp;发</a>
				</div>
			</div>
			<input type="hidden" id="txtHighT"/>
			<input type="hidden" id="txtLowT"/>
		</form>
	</body>
	<script type="text/javascript">	
	var SIGID ;
	$(function() {
	SetAllTemEditState();	
		SIGID = <%=request.getParameter("SIGNALID")%>;
		$.post("Signal!LoadJsonBusiness.action?SIGNALID=" + SIGID, function(
				data) {
		    
			$('#txtHighT').val(data.hightemperature);  
			$('#txtLowT').val(data.lowtemperature);  
			if(data.ntype!="")
			$('#ntype').combobox('setValue',data.ntype);
			if(data.etype!="")
			$('#etype').combobox('setValue',data.etype);
			if(data.stype!="")
			$('#stype').combobox('setValue',data.stype);
			if(data.wtype!="")
			$('#wtype').combobox('setValue',data.wtype);
					
		    if(data.ntypetemp!="")
			$('#txtT_N').numberspinner('setValue',data.ntypetemp);
			if(data.etypetemp!="")
			$('#txtT_E').numberspinner('setValue',data.etypetemp);
			if(data.stypetemp!="")
			$('#txtT_S').numberspinner('setValue',data.stypetemp);
			if(data.wtypetemp!="")
			$('#txtT_W').numberspinner('setValue',data.wtypetemp);
			changewidth();	
			
			if(data.ntype=="1")
			$('#txtT_N').numberspinner('enable');
			if(data.etype=="1")
			$('#txtT_E').numberspinner('enable');
			if(data.stype=="1")
			$('#txtT_S').numberspinner('enable');
			if(data.wtype=="1")
			$('#txtT_W').numberspinner('enable');
		});
		
	});
	function SignalRead(){            
        var jsonObjects; 
        var postPbjects;
        var url = 'communication!ReadTemperature.action?SIGID=' + SIGID;
        var params = {
            jsonObjects: postPbjects
        };
        $.post(url, params,function (data) {
        	
           $('#txtHighT').val(data.hightemperature);  
			$('#txtLowT').val(data.lowtemperature);  
	
			$('#ntype').combobox('setValue',data.ntype);
			$('#etype').combobox('setValue',data.etype);
			$('#stype').combobox('setValue',data.stype);
			$('#wtype').combobox('setValue',data.wtype);
					
		    if(data.ntypetemp!="")
			$('#txtT_N').numberspinner('setValue',data.ntypetemp);
			if(data.etypetemp!="")
			$('#txtT_E').numberspinner('setValue',data.etypetemp);
			if(data.stypetemp!="")
			$('#txtT_S').numberspinner('setValue',data.stypetemp);
			if(data.wtypetemp!="")
			$('#txtT_W').numberspinner('setValue',data.wtypetemp);
			changewidth();	
			
			if(data.ntype=="1")
			$('#txtT_N').numberspinner('enable');
			if(data.etype=="1")
			$('#txtT_E').numberspinner('enable');
			if(data.stype=="1")
			$('#txtT_S').numberspinner('enable');
			if(data.wtype=="1")
			$('#txtT_W').numberspinner('enable');
			                	
			if(data.success=="ok") alert("读取信号机成功");
			else alert("读取信号机失败");
			//var result = (data.success=="ok"?"读取信号机成功":"读取信号机失败");
			
        }); 
	}
	
	//设置温度计长度
	function changeTemValue(sourceid,showid)
	{
	    var highT=0;
		highT= document.getElementById(sourceid).value;
		var highvalue=parseInt(highT);
		var tdcold=document.getElementById(showid);			
		tdcold.style.width=(41+highvalue)*116/110+"px";
	}
	function changewidth(){	
	    changeTemValue("txtT_N","txtT_Nshow");
	    changeTemValue("txtT_E","txtT_Eshow");
	    changeTemValue("txtT_S","txtT_Sshow");   
		changeTemValue("txtT_W","txtT_Wshow");
	}
	function SetAllTemEditState()
	{
	   SetEditState("ntype","txtT_N");
	   SetEditState("etype","txtT_E");
	   SetEditState("stype","txtT_S");
	   SetEditState("wtype","txtT_W");
	}
	function SetEditState(id,setid)
	{	   
	   $('#'+id).combobox({  	   
		    onSelect: function(rec){  
                if($('#'+id).combobox('getValue')==1)
                {
                   $('#'+setid).numberspinner({   
							    disabled: false  
							});  
							                   
                }else
                {
                   $('#'+setid).numberspinner({   
							    disabled: true  
							});  
                }
      		  }
		});
		
	}
	//赋值 日期控件
	function save() {
		if(!CheckUI()){return;}
		
		submit();
		//document.formSignal.submit(); //submit();	
		CloseWin();
		//$('#winEdit').window('close');
		//$("#winEdit").hide(); 
	}

	function CheckUI(){
	
			
		if((document.getElementById("txtT_N").value=="")
			&&(document.getElementById("txtT_E").value=="") && 
			(document.getElementById("txtT_S").value=="")
			&&(document.getElementById("txtT_W").value=="")){
			alert("东、西、南、北输出板温度不能都为空，请检查。");
			return false;	
		}
		//if(document.getElementById("txtHighT").value!=""){							
			if(!(($("#ntype").combobox("getValue")=="1")||($("#etype").combobox("getValue")=="1")
				||($("#stype").combobox("getValue")=="1")||($("#wtype").combobox("getValue")=="1")))
			{
				alert("必须有一个输出板是风扇，请检查");
				return false;	
			}
		//}
		//if(document.getElementById("txtLowT").value!=""){
			if(!(($("#ntype").combobox("getValue")=="2")||($("#etype").combobox("getValue")=="2")
				||($("#stype").combobox("getValue")=="2")||($("#wtype").combobox("getValue")=="2")))
			{
				alert("必须有一个输出板是加热器，请检查");
				return false;	
			}
		//}
		
		return true;
	}

	function submit() {
	    	
		var highvalue = document.getElementById("txtHighT").value;
		var lowvalue = document.getElementById("txtLowT").value;
		
		var ntype = $("#ntype").combobox("getValue");//$('#ntype').val();
		var etype =  $("#etype").combobox("getValue");//$('#etype').val();
		var stype =  $("#stype").combobox("getValue");//$('#stype').val();
		var wtype =  $("#wtype").combobox("getValue");//$('#wtype').val();
		
		var ntypetemp = document.getElementById("txtT_N").value;//$('#txtT_N').val();
		var etypetemp = document.getElementById("txtT_E").value;//$('#txtT_E').val();
		var stypetemp = document.getElementById("txtT_S").value;//$('#txtT_S').val();
		var wtypetemp = document.getElementById("txtT_W").value;//$('#txtT_W').val();

	
		var postPbjects;
		postPbjects = '{"signalid":' + SIGID;
		if(highvalue==""){
			postPbjects += ', "hightemperature":""';
		}else{
			postPbjects += ', "hightemperature":"' + highvalue+'"';
		}
		if(lowvalue==""){
			postPbjects += ', "lowtemperature":""'; 
		}else{
			postPbjects += ', "lowtemperature":"' + lowvalue+'"'; 
		}
		postPbjects += ', "ntype":"' + ntype+'"'; 
		postPbjects += ', "etype":"' + etype+'"'; 
		postPbjects += ', "stype":"' + stype+'"'; 	
		postPbjects += ', "wtype":"' + wtype+'"'; 
		
		postPbjects += ', "ntypetemp":"' + ntypetemp+'"'; ;
		postPbjects += ', "etypetemp":"' + etypetemp+'"'; ;
		postPbjects += ', "stypetemp":"' + stypetemp+'"'; ;		
		postPbjects += ', "wtypetemp":"' + wtypetemp + '"}';
		

		var url = 'Signal!SaveTemperature.action';
		var params = {
			jsonObjects : postPbjects
		};
		//alert(postPbjects);
		$.post(url, params);
	}
	function SignalWrite(){    
		if(!CheckUI()){return;}
	  
        var jsonObjects; 
        var postPbjects;
		var sigid = document.getElementById("txtSIGID").value;
		var highvalue =document.getElementById("txtHighT").value;
		var lowvalue = document.getElementById("txtLowT").value;

		var ntype = $("#ntype").combobox("getValue");//$('#ntype').val();
		var etype =  $("#etype").combobox("getValue");//$('#etype').val();
		var stype =  $("#stype").combobox("getValue");//$('#stype').val();
		var wtype =  $("#wtype").combobox("getValue");//$('#wtype').val();
		
		var ntypetemp = document.getElementById("txtT_N").value;//$('#txtT_N').val();
		var etypetemp = document.getElementById("txtT_E").value;//$('#txtT_E').val();
		var stypetemp = document.getElementById("txtT_S").value;//$('#txtT_S').val();
		var wtypetemp = document.getElementById("txtT_W").value;//$('#txtT_W').val();
	

		postPbjects = '{"signalid":' + SIGID;
		if(highvalue==""){
			postPbjects += ', "hightemperature":""';
		}else{
			postPbjects += ', "hightemperature":"' + highvalue+'"';
		}
		if(lowvalue==""){
			postPbjects += ', "lowtemperature":""'; 
		}else{
			postPbjects += ', "lowtemperature":"' + lowvalue+'"';; 
		}
		postPbjects += ', "ntype":"' + ntype+'"';;
		postPbjects += ', "etype":"' + etype+'"';;
		postPbjects += ', "stype":"' + stype+'"';;		
		postPbjects += ', "wtype":"' + wtype+'"';;
		
		postPbjects += ', "ntypetemp":"' + ntypetemp+'"';;
		postPbjects += ', "etypetemp":"' + etypetemp+'"';;
		postPbjects += ', "stypetemp":"' + stypetemp+'"';;		
		postPbjects += ', "wtypetemp":"' + wtypetemp + '"}';
		
		

		var url = 'communication!WriteTemperature.action?SIGID=' + SIGID;
		var params = {
			jsonObjects : postPbjects
		};
		
		$.post(url, params,function (data) {      	
			var result = (data.success=="ok"?"写入信号机成功":"写入信号机失败");
			alert(result);
        });        
	}
</script>
</html>