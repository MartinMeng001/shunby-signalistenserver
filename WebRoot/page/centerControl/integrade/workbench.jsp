<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<%
	String path = request.getContextPath();
%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
	<head>
		<title>工作台</title>
		<meta http-equiv="pragma" content="no-cache" />
		<meta http-equiv="cache-control" content="no-cache" />
		<meta http-equiv="expires" content="0" />
		<meta http-equiv="keywords" content="keyword1,keyword2,keyword3" />
		<meta http-equiv="description" content="workbench" />
		<link rel="stylesheet" href="../../../jeasyui/thems/default/easyui.css"
			type="text/css" />
		<link rel="stylesheet" href="../../../jeasyui/thems/icon.css"
			type="text/css" />
		<link rel="stylesheet" href="../../../CSS/jeasyui.css" type="text/css" />
		<link rel="stylesheet" type="text/css" href="../../../CSS/PublicUI.css" />
		<link rel="stylesheet" type="text/css"
			href="../../../CSS/stylesheets/css3buttons.css" />
		<link rel="stylesheet" type="text/css" href="../../../CSS/Common.css" />
		<script type="text/javascript" src="../../../jeasyui/jquery-1.7.2.min.js"></script>
		<script type="text/javascript"
			src="../../../jeasyui/jquery.easyui.min.js"></script>
		<script type="text/javascript" src="../../../js/common.js"></script>
		<style type="text/css">
.tdwidth {
	width: 19px;
}

.light {
	
}

.img {
	
}

.datagrid-mask {
	opacity: 0;
	filter: alpha(opacity = 0);
}

.datagrid-mask-msg {
	opacity: 0;
	filter: alpha(opacity = 0);
}

.noborder td {
	border: none;
}

.NSTable {
	border-collapse: collapse;
}

.NSTable td {
	border-left: 2px solid #ffffff;
	border-right: 2px solid #ffffff;
	text-align: center;
}

.WETable {
	border-collapse: collapse;
}

.WETable td {
	border-top: 2px solid #ffffff;
	border-bottom: 2px solid #ffffff;
	text-align: center;
}
</style>
		<style type="text/css">
.pic {
	
}

.textfont {
	font-family: 黑体;
	font-size: 16;
}

.signalfont {
	color: Blue;
	font-family: 黑体;
	font-size: 16;
}

.leftTableBg {
	width: 100%;
	border-right: solid 1px black;
	background-color: #F2F2F0;
	height:400px;
}

#ISTD img{
	/*width:16px;
	height:16px;	*/
}
</style>
		<script type="text/javascript">
	    //每秒钟刷新一次
		var time_basic =500;
		var time_basic2 =2000;
		var time_basic3 =3000;
		var time_basic4 =1000;
		var time_basic5 =5000;
		var IntervalGetBaseInfo;
		var refreshtime;
        var bas2;
        var bas3;
        var bas4;
        var bas5;
     
		var CurrentTime;
		var IP = ""; 
		var SIGID = 0; //
		$(function(){ 

			SIGID = <%=request.getParameter("SIGID")%>	//参数赋值
			if(SIGID!=null){
				Init();			
			}else{
				alert("请录入要进行中心监控的信号机IP地址！");
			}			
		});
		
		function Init(){
			LoadDataByDatabase();  	//画路口 				
			GetSignalDynaInfo();	//获取一次 获取基本信息  电压和温度
			IntervalGetBaseInfo=setInterval(LoadLights, time_basic);//每间隔1秒读取一次右侧十字路口
			refreshtime=setInterval(RefreshTime, 1000);
		}
		function RefreshIP(){
		 
			IP = document.getElementById("sIP").value;
			if(IP!=""){ 
				clearInterval(IntervalGetBaseInfo);
				clearInterval(refreshtime);
				
				clearInterval(bas2);
				clearInterval(bas3);				
				clearInterval(bas4);
				clearInterval(bas5);
				
				LoadDataByIP();  	//画路口 
								
				}else{
				alert("请录入要进行中心监控的信号机IP地址！");
			}
		}
		 
	    var lightdir = new Array(33);
	    function regreshlightdir(){
	    		var url = 'signallights!LoadJsonList.action?SIGID=' + SIGID;
	            $.post(url,function(data){  
		                //将通道方向 转为界面 方向
		                for (var i=0;i<data.rows.length;i++){
		                //alert(parseInt(data.rows[i].code));
		              	// alert(data.rows[i].lights);
		              	if(data.rows[i].lights!=null||parseInt(data.rows[i].lights)>0)
		              	{ 
		                	switch(parseInt(data.rows[i].lights)){
				            	case 1: lightdir[parseInt(data.rows[i].code)]= 3;break;//直行 
				            	case 2: lightdir[parseInt(data.rows[i].code)]= 4;break;//左转
				            	case 3: lightdir[parseInt(data.rows[i].code)]= 2;break;//右转
				            	case 4: lightdir[parseInt(data.rows[i].code)]= 0;break;//行人
				            	case 5: lightdir[parseInt(data.rows[i].code)]= 1;break;//非机动车
				            	case 6: lightdir[parseInt(data.rows[i].code)]= 5;break;//掉头
			           		 } 
		           		}
	                }
	            });  
	    }
	    
	    function LoadDataByIP(){
	        IP = document.getElementById("sIP").value;	

         	var cross_id=0;
	        var url = 'Signal!LoadJsonSignalByIP.action?IP='+document.getElementById("sIP").value;
	        $.post(url,function (data) { 
	        	$("#sid").val(data.name); 
	        	SIGID = data.sigid; 
		      
			 	regreshlightdir();
		        
	            cross_id=data.crossid;   
	        	//var params = {crossid:cross_id }; 
			    //$.post("cross!GetLaneNum.action",params,function(data){  
			    alert(data.shape);
		            ISectiontype = data.shape;
		            var urlPrefix = "../../../";
		            var bgurl = "";
		   
		            switch(ISectiontype){
		            	//十字
		            	case "1": bgurl = "url(" + urlPrefix+ "Image/Intersection/16-7.png) no-repeat";break;
		            	//南丁
		            	case "2": bgurl = "url(" + urlPrefix+ "Image/Intersection/16-5.png) no-repeat";break;
		            	//北丁	            	
		            	case "3": bgurl = "url(" + urlPrefix+ "Image/Intersection/16-6.png) no-repeat";break;
		            	//东丁
		            	case "4": bgurl = "url(" + urlPrefix+ "Image/Intersection/16-3.png) no-repeat";break;
		            	//西丁
		            	case "5": bgurl = "url(" + urlPrefix+ "Image/Intersection/16-4.png) no-repeat";break;
		            	//南北行人
		            	case "6": bgurl = "url(" + urlPrefix+ "Image/Intersection/16-1.png) no-repeat";break;
		            	//东西行人
		            	case "7": bgurl = "url(" + urlPrefix+ "Image/Intersection/16-2.png) no-repeat";break;
		            }
		            document.getElementById("ISTD").style.background = bgurl;			
		            PaintRoad(6,6, 6, 6,6,6, 6,6, ISectiontype, urlPrefix);	
		            signalTime(); //时间	
		  			signalTemperate(); 	//温度
		    		signalStatus();   //0正常 1警报 2故障   //信号机状态
		   			SignalCurrentInfo();   //日计划号 、 控制模式、控制方案、相位编号	   	
		           
		            GetSignalDynaInfo();	//获取一次 获取基本信息  电压和温度
				  
					IntervalGetBaseInfo=setInterval(LoadLights, time_basic);//
					refreshtime=setInterval(RefreshTime, 1000);//每间隔1秒读取一次 
						
			
			    //});
		 	});
        }
        
		
		//画路口 
        function LoadDataByDatabase(){
       
         	var cross_id=0;
	        var url = 'Signal!LoadJsonBusiness.action?SIGNALID='+SIGID;
	        $.post(url,function (data) { 
	        	$("#sid").val(data.name); 
	        	document.getElementById("sIP").value = data.ip;
	        	IP = document.getElementById("sIP").value;	
	        	regreshlightdir();  
	            cross_id=data.crossid;   
	        	var params = {crossid:cross_id }; 
			    $.post("cross!GetLaneNum.action",params,function(data){  
		            ISectiontype = data.shap;
		            var urlPrefix = "../../../";
		     
		            var bgurl = "";
		            switch(ISectiontype){
		            	//十字
		            	case "1": bgurl = "url(" + urlPrefix+ "Image/Intersection/16-7.png) no-repeat";break;
		            	//北丁
		            	case "2": bgurl = "url(" + urlPrefix+ "Image/Intersection/16-5.png) no-repeat";break;
		            	//南丁	            	
		            	case "3": bgurl = "url(" + urlPrefix+ "Image/Intersection/16-6.png) no-repeat";break;
		            	//西丁
		            	case "4": bgurl = "url(" + urlPrefix+ "Image/Intersection/16-3.png) no-repeat";break;
		            	//东丁
		            	case "5": bgurl = "url(" + urlPrefix+ "Image/Intersection/16-4.png) no-repeat";break;
		            	//南北行人
		            	case "6": bgurl = "url(" + urlPrefix+ "Image/Intersection/16-1.png) no-repeat";break;
		            	//东西行人
		            	case "7": bgurl = "url(" + urlPrefix+ "Image/Intersection/16-2.png) no-repeat";break;
		            }
		            document.getElementById("ISTD").style.background = bgurl;			
		            PaintRoad(6,6, 6, 6,6,6, 6,6, ISectiontype, urlPrefix);	
			    });
		 	});
        }
		function PaintRoad(nroadcountin,nroadcountout, eroadcountin, eroadcountout,sroadcountin,sroadcountout, wroadcountin,wroadcountout, ISectiontype, urlPrefix)	 {
            var vendhtml = "</tr></table>";
            var aendhtml = "</table>";
            var tdwidth="";
            var tdheight="";
            var borderright=""; 
            // top
            var topSectionType;
            if ((ISectiontype == "3")||(ISectiontype == "7")) {
             	document.getElementById("topCenterTD").innerHTML = "<div style='width:180px;height:90px;'>&nbsp;</div>";
            }
            else{
           	 	
	           	var tchtml = "<table id=\"toptable\" style=\"height:90px;width:180px;border-collapse: collapse;\" cellpadding=\"0\" " +
	               "align=\"center\" cellspacing=\"0\" border=\"0\"><tr>";
	               
	            tdwidth = "width:"+ (180/(nroadcountin+nroadcountout))+"px;";
	            borderright = "border-right:2px solid White;";
	            for (var i = 0; i < nroadcountin; i++) {    
	            	if(i==(nroadcountin-1))borderright="border-right:2px solid yellow;";  
	                	tchtml = tchtml + "<td id=\"topin"+i+"\" class=\"pic\"  style=\"border-bottom:2px solid White;"+borderright+tdwidth+"\" align=\"center\" valign=\"bottom\">&nbsp;</td>";
				}
				for (var i = 0; i < nroadcountout; i++) { 
	            	borderright="border-right:2px solid White;" ;      
	               	if(i==(nroadcountout-1))borderright="border-right:none;"; 		                			
	                	tchtml = tchtml + "<td style=\""+borderright+tdwidth+"\">&nbsp;</td>";     
	            }
	            document.getElementById("topCenterTD").innerHTML = tchtml + vendhtml;  
            }
            // bottom
            var bottomSectionType;
            if ((ISectiontype == "2")||(ISectiontype == "7")) {             	
           	 	
             	document.getElementById("bottomCenterTD").innerHTML = "<div style='width:180px;height:90px;'>&nbsp;</div>";
            }
            else{
            
	       	   	var  tbhtml = "<table id=\"bottomtable\" style=\"height:90px;width:180px;border-collapse: collapse;\" " +
	               "align=\"center\" cellpadding=\"0\" cellspacing=\"0\" border=\"0\"><tr>";
				tdwidth = "width:"+ (180/(sroadcountin+sroadcountout))+"px;";
				borderright = "border-right:2px solid White;";     
	            for (var i = 0; i < sroadcountout; i++) {                
	            	if(i==(sroadcountout-1)) borderright="border-right:2px solid yellow;"; 
	                	tbhtml = tbhtml + "<td  style=\""+borderright+tdwidth+"\">&nbsp;</td>";					
	            }
	            for (var i = 0; i < sroadcountin; i++) {    
	            	borderright="border-right:2px solid White;"
	               	if(i==(sroadcountin-1))borderright="border-right:none;"; 		                			
	                	tbhtml = tbhtml + "<td id=\"bottomin"+(sroadcountin-i-1)+"\"  class=\"pic\"  style=\"border-top:2px solid White;"+borderright+tdwidth+"\" align=\"center\" valign=\"top\">&nbsp;</td>";             
	            }  
	            document.getElementById("bottomCenterTD").innerHTML = tbhtml + vendhtml;          
	        }      
            
            // left
            var leftSectionType;
            if ((ISectiontype == "5")||(ISectiontype == "6")) {
             	document.getElementById("centerLeftTD").innerHTML = "<div style='width:90px;height:180px;'>&nbsp;</div>";
            }
            else{
           	 	            
	            var clhtml = "<table id=\"lefttable\" style=\"width:90px;height:180px;border-collapse: collapse;\" cellpadding=\"0\" cellspacing=\"0\" border=\"0\">";                 
	            tdheight = "height:"+ (180/(wroadcountin+wroadcountout))+"px;";          
	            borderright = "border-bottom:2px solid White;";
	            for (var i = 0; i < wroadcountout; i++) {  
	            	if(i==(wroadcountout-1)) borderright="border-bottom:2px solid yellow;"; 
	                	clhtml = clhtml + "<tr><td style=\""+borderright+tdheight+"\">&nbsp;</td></tr>";
	            }
	            for (var i = 0; i < wroadcountin; i++) {  
	            	borderright="border-bottom:2px solid White;";
	                if(i==(wroadcountin-1))borderright="border-bottom:none;"; 	                			
	                	clhtml = clhtml + "<tr><td id=\"leftin"+(wroadcountout-i-1)+"\"   class=\"pic\"  style=\"border-right:2px solid White;"+borderright+tdheight+"\" align=\"right\" valign=\"middle\">&nbsp;</td></tr>";      
	           }
	           document.getElementById("centerLeftTD").innerHTML = clhtml + aendhtml;                   
           }

            // right
            var rightSectionType;
            if ((ISectiontype == "4")||(ISectiontype == "6")) {
            	document.getElementById("centerRightTD").innerHTML = "<div style='width:90px;height:180px;'>&nbsp;</div>";
            }
            else{
           		
	            var crhtml = "<table id=\"righttable\" style=\"width:90px;height:180px;border-collapse: collapse;\" cellpadding=\"0\" cellspacing=\"0\" border=\"0\">";
	            tdheight = "height:"+ (180/(eroadcountin+eroadcountout))+"px;";        
	 			borderright = "border-bottom:2px solid White;";
				for (var i = 0; i < eroadcountin; i++) {               
	             	if(i==(eroadcountin-1))	borderright="border-bottom:2px solid yellow;";
	                	crhtml = crhtml + "<tr><td id=\"rightin"+i+"\"  class=\"pic\" style=\"border-left:2px solid White;"+borderright+tdheight+"\" align=\"left\" valign=\"middle\">&nbsp;</td></tr>";
	            }
	            for (var i = 0; i < eroadcountout; i++) {     	
	            	borderright="border-bottom:2px solid White;"                
	                if(i==(eroadcountout-1)) borderright="border-bottom:none;"; 	                			
	                	crhtml = crhtml + "<tr><td style=\""+borderright+tdheight+"\">&nbsp;</td></tr>";     
	           	}
	            document.getElementById("centerRightTD").innerHTML = crhtml + aendhtml;   
	        }         
        }
        
		function GetSignalDynaInfo() { 
		    bas2=setInterval(signalTime, time_basic2);
		    bas3=setInterval(signalTemperate, time_basic3);
		    bas4=setInterval(signalStatus, time_basic4);
		    bas5=setInterval(SignalCurrentInfo, time_basic5);
		    
		    //var a = setTimeout(signalTime, 500);
			//signalTime(); //时间	
			//clearTimeout(a);  
				
			//var b = setTimeout(signalTemperate, 500);
		  	//signalTemperate(); 	//温度
		  	//clearTimeout(b);
		  	
		  	////signalUe(); 	//电压	
		  	//var c = setTimeout(signalStatus, 500);
		    //signalStatus();   //0正常 1警报 2故障   //信号机状态
		    //clearTimeout(c);
		    
		    //var d = setTimeout(SignalCurrentInfo, 500);
		   	//SignalCurrentInfo();   //日计划号 、 控制模式、控制方案、相位编号
		   	//clearTimeout(d);
		   	////alert(CurrentTime);
		 	////LoadLights();	 	//右侧十字路口 		 	 
		}	
		
		//读取当前信号机时间
		function signalTime(){ 
			var url = 'communication!ReadSignalCurrentTime.action?SIGID='+SIGID+'&IP='+IP;
	        $.post(url,function (data) {
	       		if(data.success ==""){  
	       		 
	       			$("#time").html("无");
	       		}
	       		else{ 
	       			$("#time").html((data.time.split(' '))[1]);  
	       			CurrentTime = (data.time.split(' '))[1];
	       		}
	       	}); 
		}
		
		//读取当前信号机温度
		function signalTemperate(){ 
		 
			var url = 'communication!ReadSignalTemperature.action?SIGID='+SIGID+'&IP='+IP;
	        $.post(url,function (data) {
	  
	      		if(data.temperature !=""){
	       			$("#temperate").html(JSON.stringify(data.temperature));
	       		}
	       		else{
	            	$("#temperate").html("无");
				}
	        });
		}
		
		//读取电压
		function signalUe(){
			//var url = 'communication!ReadSignalVoltage.action?SIGID='+SIGID+'&IP='+IP;
	       // $.post(url,function (data) {
	       // 	if(data.success==""){
	      // 			$("#Ue").html("无");
	      // 		}
	      // 		else{
	      //      	$("#Ue").html(JSON.stringify(data.value));
		//		}
	    //    });
		}
		
		//读取当前信号机状态
		function signalStatus(){ 
			var url = 'communication!ReadSignalStatus.action?SIGID='+SIGID+'&IP='+IP;
	        $.post(url,function (data) {
	      	 	if(data.success!=""){
			        if(data.status=="0"){
			        	$("#Status").attr("src","../../../Image/beanButton/rang_green.png"); 	//0 正常   
			        	$("#signalstatus").html( "信号机运行正常");
			        //} else if  (JSON.stringify(data.statusSignal)!=""){ 
			        //	$("#Status").attr("src","../../Image/beanButton/rang_gray.png");  //故障  
			        }else  {
			        	$("#Status").attr("src","../../../Image/beanButton/rang_red.png"); 	//警报 :"通讯故障:检测器故障:电力供应故障
			       		$("#signalstatus").html( data.statusCommunicate + data.statusDetector+data.statusPowerSupply+data.statusSignal+data.statusConfigurationFileErrors);
			        } 			    
			    }
			    else{
		    		$("#Status").attr("src","../../../Image/beanButton/rang_gray.png"); 	//连接故障 
		    		$("#signalstatus").html( "未能获取信号机状态");
			    }
	        });
	        
		} 

		//日计划号 、 控制模式、控制方案、相位编号
		function SignalCurrentInfo(){ 
			var url = 'communication!ReadSignalCurrentInfo.action?SIGID='+SIGID+'&IP='+IP;
	        $.post(url,function (data) { 
	        	if(data.success==""){
	       		 	$("#phaseno").html( "" );
		            $("#schemeno").html( "" );
		            $("#controlmode").html( "");
		            $("#dayplanno").html( "" ); 
	       		}
	       		else{
		            $("#phaseno").html( data.phaseno );
		            $("#schemeno").html( data.schemeno );
		            $("#controlmode").html( data.mode);
		            $("#dayplanno").html( data.dayplanno ); 
	            }
	        });

		} 
		function RefreshTime(){
			if (CurrentTime!=undefined){
				var times = [];
				times = CurrentTime.split(":");
				var hour= times[0];
				var minute=times[1];
				var second = times[2];
				if (parseInt(second)+1== 60){
					second = 0;
					if (parseInt(minute)+1== 60){
						minute = 0;
						if (parseInt(hour)+1== 24){
							hour = 0;
						}else{
							hour = parseInt(hour)+1;
						}
					}else{
						minute = parseInt(minute)+1;
					}
				}else{
					second = parseInt(second)+1;
				}
				if(parseInt(hour)<10)
					hour="0"+parseInt(hour);
				if(parseInt(minute)<10)
					minute="0"+parseInt(minute);
				if(parseInt(second)<10)
					second="0"+parseInt(second);
				CurrentTime = hour + ":" + minute+":"+second;
				$("#time").html(CurrentTime);  
			}		
		}
		
		//读取通道
		function  LoadLights(){  
		    
	       			
			var url = 'communication!ReadLightChannelByListen.action?IP='+IP;
	        $.post(url,function (data) {
	            // alert(JSON.stringify(data));
	          	PainChannel(data);
	        });
		} 
     	function PainChannel(data) {
       		var light=0;
            var lightstatus=0;
            var imgpath="";
            var flag=0;
            var tdid = "";
			$.each(data.rows, function(i) {

				light=data.rows[i].light;
				
			
            	lightstatus=data.rows[i].lightstatus;
            	var m= Math.floor((light-1)/8);

            	switch(m)
            	{
            		case 0:	imgpath="<img src='../../../Image/DirArrow/n/n-";tdid = "topin";
            		break;            	
            		case 1:	imgpath="<img src='../../../Image/DirArrow/e/e-";tdid = "rightin";
            		break;
            		case 2:	imgpath="<img src='../../../Image/DirArrow/s/s-";tdid = "bottomin";
            		break;
            		case 3:	imgpath="<img src='../../../Image/DirArrow/w/w-";tdid = "leftin";
            		break;
            		default:imgpath="";tdid="";
            		break;
            	}
				
				 
				switch(lightdir[parseInt(light)])            	
           		{          	  
           		 	case 3: imgpath += "straight"; tdid+=lightdir[parseInt(light)];break;
                    case 4: imgpath += "left";tdid+=lightdir[parseInt(light)]; break;
                    case 2: imgpath += "right";tdid+=lightdir[parseInt(light)]; break;
                    case 0: imgpath += "footman"; 
                    		if(m==0)
                    			tdid="topfootman";
                   			if(m==1)
                    			tdid="rightfootman";
                   			if(m==2)
                    			tdid="bottomfootman";
                    		if(m==3)
                    			tdid="leftfootman";
                    	break;
                    case 1: imgpath += "bicycle";tdid+=lightdir[parseInt(light)]; break;
                    case 5: imgpath += "trun";tdid+=lightdir[parseInt(light)]; break;
                    default: imgpath += "";tdid+=""; break; 
            	}	 
				 
            	//红1、黄2、绿3、黄闪4、绿闪5，关灯6
            	switch(parseInt(lightstatus))
            	{ 
            		case 1:imgpath+="-red.png";flag=1;
            	    break;
            		case 2:imgpath+="-yellow.png";flag=1;
            		break;
            		case 3:imgpath+="-green.png";flag=1;
            		break;
            		case 4:imgpath+="-yellow.gif";flag=1;
            		break;
            		case 5:imgpath+="-green.gif";flag=1;
            		break;  
            		//case 6:imgpath+="-gray.png";flag=1;
            	    //break;            		
            		case 7:imgpath+="-red.gif";flag=1;
            		break;
            		default:flag=0;
            		break;
            	}

            	imgpath+= "' />";
            	//alert(imgpath);
	           	 if(flag==1)
	           	 { 
	           	 	$("#" + tdid).html(imgpath);  
	           	 } 
	           	 else
	           	 {
	           	 	$("#" + tdid).html("&nbsp;");  
	           	 }
			}
		);  
     }
		
		function RefreshData(){
			IP = document.getElementById("sIP").value;
			if(IP!=""){ 
				GetSignalDynaInfo();
			}
			else
			{
				alert("请录入要进行中心监控的信号机IP地址！");
			}
		}
		
		 function ClosePage() {
		
			
			
			clearInterval(IntervalGetBaseInfo);
			clearInterval(refreshtime);
				
			clearInterval(bas2);
			clearInterval(bas3);				
			clearInterval(bas4);
			clearInterval(bas5);	
		 	
			$($("#signaliframeDiv", parent.document)).hide();
		 }
	 	
		function PostData(params){	
		
			if(SIGID!=null){ 				
				var schemeno="";				
				var schememode="";
				var lightlevel="";
				var prephaseno=""; 
				var url = ""; 
	
				if(params=="1")	//黄闪			  
					url='communication!WriteSignalHandcontrol.action?SIGID=' + SIGID+'&controlmode=2&close=0';			 	
				if(params=="2") //灭灯
					url='communication!WriteSignalHandcontrol.action?SIGID=' + SIGID+'&controlmode=16&close=0';				 
				if(params=="3")//全红 
				 	url='communication!WriteSignalHandcontrol.action?SIGID=' + SIGID+'&controlmode=1&close=0';			
				if(params=="4")//硬重启 
					url='communication!WriteSignalResetmode.action?SIGID=' + SIGID+'&resetmode=0'; 
				if(params=="5")//软重启
			 		url='communication!WriteSignalResetmode.action?SIGID=' + SIGID+'&resetmode=1';
			 	if(params=="6")//对时
			 		url='communication!WriteSignalCurrentTime.action?SIGID=' + SIGID;
			 	if(params=="7")//退出
				 	url='communication!WriteSignalHandcontrol.action?SIGID=' + SIGID+'&controlmode=16&close=1';
			 	if(params=="B")//锁相
				 	url='communication!WriteSignalPhasechangetype.action?SIGID=' + SIGID+'&keep=1&IP='+IP;
			 	if(params=="C")//解锁 
				 	url='communication!WriteSignalPhasechangetype.action?SIGID=' + SIGID+'&keep=0&IP='+IP;
			 	if(params=="8"){ //相位
			 	 
			 		prephaseno= $('#bot_xiangwei').numberbox('getValue');
					if(prephaseno==""){
					  	alert("请填写相位。");
					  	return;
					} 
					//相位号只能是 1，2，3，4，5，6，7，8
					if(prephaseno.Trim()!="1"&&prephaseno.Trim()!="2"&&prephaseno.Trim()!="3"&&prephaseno.Trim()!="4"&&prephaseno.Trim()!="5"&&prephaseno.Trim()!="6"&&prephaseno.Trim()!="7"&&prephaseno.Trim()!="8")
					{
					  	alert("请填写1~8的整数。");
					  	return;				
					}		  
					url='communication!WriteSignalPhase.action?SIGID=' + SIGID+'&phaseno='+prephaseno+'&IP='+IP;		
			 	} 
				if(params=="9"){//方案
				  	schemeno=$('#bot_fangan').numberbox('getValue');	
			 	    if(schemeno==""){ 
			 	   		alert("请填写方案。");
			 	  		return;
			 	  	}
			 	  	schememode=$("#bot_mode").val(); 
			 	  	url='communication!SetSignalCurrentInfo.action?SIGID=' + SIGID+'&SCHEMENO='+schemeno+'&mode='+schememode+'&IP='+IP; 
			 	}				 	
				if(params=="A"){ //亮度
				  	lightlevel=$('#bot_liangdu').val(); 
					url='communication!WriteSignalLightlevel.action?SIGID=' + SIGID+'&level='+lightlevel+'&IP='+IP;
				} 
				if(params=="D"){ //取消相位 
					$('#bot_xiangwei').numberbox('clear');
					url='communication!CancelSignalPhase.action?SIGID=' + SIGID+'&IP='+IP;
				} 
				if(params=="E"){ //取消方案 
					$('#bot_fangan').numberbox('clear');
					url='communication!SetSignalCurrentInfo.action?SIGID=' + SIGID+'&SCHEMENO=1&mode=0&IP='+IP; 
				} 
				$.post(url, function (data) {
					if(data.success ==""){  
		       			alert("执行失败。");
		       		}
		       		else{ 
		       			alert("执行成功。");
		       			
		       			if(params=="6")//对时
		       			{
		       				signalTime(); 
		       			}
		       		}
				});	
			
			}else{
				alert("请先连接要进行中心监控的信号机IP地址！");
			}			 	 			  
		} 
	 
    </script>
    <script>
    // Trim() , Ltrim() , RTrim()   
	String.prototype.Trim = function()    
	{    
	return this.replace(/(^\s*)|(\s*$)/g, "");    
	}    
	String.prototype.LTrim = function()    
	{    
	return this.replace(/(^\s*)/g, "");    
	}    
	String.prototype.RTrim = function()    
	{    
	return this.replace(/(\s*$)/g, "");    
	}
    </script>
     
	</head>
	<body>
		<div id="WinDiv" title="中心控制"> 
		
			<div id="bean_all"
				style="width: 742px; height: 514px; text-align: left; margin-left: auto;margin-right: auto;align:center;background: url(../../../Image/light/centercontrol2.png) no-repeat;">
				<table border="0" width="100%">
					<tr>
						<td colspan="3">
							<div id="bean_top">
								<input id="sid" type="text" value="" class="textfont" readonly
									style="float: left; border: 0px solid #2882c0; text-align: left; margin-top: 6px; margin-left: 8px; background-color: transparent;" />

							</div>
							<div style="float: left; text-align: left; margin-top: 2px;">IP：<input id="sIP" type="text" value="" class="textfont"  />
							
							</div><input id="changeip" type="button" onclick="RefreshIP();" 
											style="margin-top: 2px; width:57px;height:27px; float:left; background-image: url(../../../Image/beanButton/HandRefresh.png);" />
							
							<img alt="" src="../../../Image/footer/taskclose.png"
								style="float: right; cursor: pointer; margin-right: 8px; margin-top: 4px;"
								onclick="ClosePage();" />
						</td>


					</tr>
					<tr>
						<td
							style="vertical-align: top; padding-left: 6px; padding-top: 6px; width: 202px;">
							<table cellpadding="4" cellspacing="0" border="0" align="center"
								class="leftTableBg">
								<tr>
									<td style="vertical-align: middle; height: 50px;">
										<table cellpadding="0" cellspacing="0" border="0"
											align="center" width="100%">
											<tr>
												<td style="vertical-align: middle; width: 60px;">
													<div style="float: left" class="textfont">
														时间：
													</div>
												</td>
												<td style="vertical-align: middle;">
													<div id="time"
														style="text-align: center; vertical-align: middle; border: solid 1px black; padding: 4px; font-size: 24; background-color: #00FFFF; height: 30px; width: 100px;">

													</div>
												</td>
											</tr>
										</table>
									</td>
								</tr>
								<tr>
									<td style="vertical-align: middle; height: 50px;">
										<table cellpadding="0" cellspacing="0" border="0"
											align="center" width="100%">
											<tr>
												<td style="vertical-align: middle; width: 60px;">
													<div style="float: left" class="textfont">
														温度：(℃)
													</div>
												</td>
												<td style="vertical-align: middle;">
													<div id="temperate"
														style="text-align: center; vertical-align: middle; border: solid 1px black; padding: 4px; font-size: 24; background-color: #00FFFF; height: 30px; width: 100px;">

													</div>
												</td>
											</tr>
										</table>
									</td>
								</tr>
								
								<tr>
									<td
										style="vertical-align: middle; padding-left: 10px; height: 60px;">
										<table cellpadding="0" cellspacing="0" border="0"
											align="center" width="100%">
											<tr>
												<td style="vertical-align: middle; width: 100px;">
													<div style="float: left" class="signalfont">
														信号机状态：
													</div>
												</td>
												<td style="vertical-align: middle;">
													<img id="Status" width="35"
														src="../../../Image/beanButton/rang_gray.png" height="35" />
												</td>
											</tr>
										</table>
									</td>
								</tr>
								<tr>
								  	<td
													style="vertical-align: middle; text-align: right; padding-right: 10px;">
													<span id="signalstatus" class="textfont"> </span>
									</td>
									<!--<td style="vertical-align: middle; height: 50px;">
										
										<table cellpadding="0" cellspacing="0" border="0"
											align="center" width="100%">
											  <tr>
												<td style="vertical-align: middle; width: 60px;">
													<div style="float: left" class="textfont">
														电压：(V)
													</div>
												</td>
												<td style="vertical-align: middle;">
													<div id="Ue"
														style="text-align: center; vertical-align: middle; border: solid 1px black; padding: 4px; font-size: 24; background-color: #00FFFF; height: 30px; width: 100px;">

													</div>
												</td>
											</tr>
										</table>
									</td>-->
								</tr>
								<tr>
									<td style="vertical-align: middle; height: 40px;">
										<div style="float: left" class="textfont">
											路口信息
										</div>
									</td>
								</tr>
								<tr>
									<td style="vertical-align: middle; height: 30px;">
										<table cellpadding="0" cellspacing="0" border="0"
											align="center" width="100%">
											<tr>
												<td
													style="vertical-align: middle; padding-left: 10px; width: 90px;">
													<div style="float: left" class="textfont">
														日计划号：
													</div>
												</td>
												<td
													style="vertical-align: middle; text-align: right; padding-right: 10px;">
													<span id="dayplanno" class="textfont"> </span>
												</td>
											</tr>
										</table>
									</td>
								</tr>
								<tr>
									<td style="vertical-align: middle; height: 30px;">
										<table cellpadding="0" cellspacing="0" border="0"
											align="center" width="100%">
											<tr>
												<td
													style="vertical-align: middle; padding-left: 10px; width: 90px;">
													<div style="float: left" class="textfont">
														控制模式：
													</div>
												</td>
												<td
													style="vertical-align: middle; text-align: right; padding-right: 10px;">
													<span id="controlmode" class="textfont"> </span>
												</td>
											</tr>
										</table>
									</td>
								</tr>
								<tr>
									<td style="vertical-align: middle; height: 30px;">
										<table cellpadding="0" cellspacing="0" border="0"
											align="center" width="100%">
											<tr>
												<td
													style="vertical-align: middle; padding-left: 10px; width: 90px;">
													<div style="float: left" class="textfont">
														方案编号：
													</div>
												</td>
												<td
													style="vertical-align: middle; text-align: right; padding-right: 10px;">
													<span id="schemeno" class="textfont"> </span>
												</td>
											</tr>
										</table>
									</td>
								</tr>
								<tr>
									<td style="vertical-align: middle; height: 20px;">
										<table cellpadding="0" cellspacing="0" border="0"
											align="center" width="100%">
											<tr>
												<td
													style="vertical-align: middle; padding-left: 10px; width: 90px;">
													<div style="float: left" class="textfont">
														相位编号：
													</div>
												</td>
												<td
													style="vertical-align: middle; text-align: right; padding-right: 10px;">
													<span id="phaseno" class="textfont"></span>
												</td>
											</tr>
										</table>
									</td>
								</tr>
								<tr>
									<td style="vertical-align: middle; height: 34px;">
										<div style="float:right;padding-right:10px">
											<!-- 	<input id="HandRefresh" type="button" onclick="RefreshData();"
											style=" margin-top: 2px; width:57px;height:27px; background-image: url(../../../Image/beanButton/HandRefresh.png);" />
										 -->
										</div>
									</td>
								</tr>
							</table>
						</td>
						<td class="xiangweiImg"
							style="vertical-align: top; text-align: center; padding-left: 0px; padding-top: 8px;">
							<table id="ISTD" cellpadding="0" cellspacing="0" border="0"
								align="center" style="width: 400px; height: 400px;">
								<tr>
									<td>
									</td>
									<td id="topCenterTD" align="left" valign="bottom"
										style="height: 90px; width: 180px;">
									</td>
									<td>
									</td>
								</tr>
								<tr>
									<td id="centerLeftTD" align="right" valign="middle"
										style="height: 180px; width: 90px;">
									</td>
									<td id="centercenterTD">
										<table cellpadding="0" cellspacing="0" border="0">
											<tr>
												<td>
												</td>
												<td id="topfootman" class="pic" height="21px" align="center"
													valign="middle">
												</td>
												<td>
												</td>
											</tr>
											<tr>
												<td id="leftfootman" class="pic" width="21px" align="center"
													valign="middle">
												</td>
												<td style="width: 180px; height: 180px;">
												</td>
												<td id="rightfootman" class="pic" width="21px"
													align="center" valign="middle">
												</td>
											</tr>
											<tr>
												<td>
												</td>
												<td id="bottomfootman" class="pic" height="21px"
													align="center" valign="middle">
												</td>
												<td>
												</td>
											</tr>
										</table>
									</td>
									<td id="centerRightTD" align="left" valign="middle"
										style="height: 180px; width: 90px;">
									</td>
								</tr>
								<tr>
									<td>
									</td>
									<td id="bottomCenterTD" align="center" valign="top"
										style="height: 90px; width: 180px;">
									</td>
									<td>
									</td>
								</tr>
							</table>
						</td>
						<td style="vertical-align: top;">
							<div id="bean_right">
								<input id="huangshan" type="button" class="bean_rbutton"
									onclick="PostData('1');"
									style="margin-top: 0px; background-image: url(../../../Image/beanButton/huangshan.png);" />
								<input id="miedeng" type="button" class="bean_rbutton"
									onclick="PostData('2');"
									style="margin-top: 2px; background-image: url(../../../Image/beanButton/meideng.png);" />
								<input id="quanhong" type="button" class="bean_rbutton"
									onclick="PostData('3');"
									style="margin-top: 2px; background-image: url(../../../Image/beanButton/quanhong.png);" />
								<input id="fuwei" type="button" class="bean_rbutton"
									onclick="PostData('4');"
									style="margin-top: 2px; background-image: url(../../../Image/beanButton/yingchongqi.png);" />
								<input id="ruanchongqi" type="button" class="bean_rbutton"
									onclick="PostData('5');"
									style="margin-top: 2px; background-image: url(../../../Image/beanButton/ruanqi.png);" />
								<input id="duishi" type="button" class="bean_rbutton"
									onclick="PostData('6');"
									style="margin-top: 2px; background-image: url(../../../Image/beanButton/duishi.png);" />
								<input id="tuichu" type="button" class="bean_rbutton"
									onclick="PostData('7');"
									style="margin-top: 2px; background-image: url(../../../Image/beanButton/tuichu.png);" />
								<input id="tuichu" type="button" class="bean_rbutton"
									onclick="PostData('B');"
									style="margin-top: 2px; background-image: url(../../../Image/beanButton/suoxiang.png);" />
								<input id="tuichu" type="button" class="bean_rbutton"
									onclick="PostData('C');"
									style="margin-top: 2px; background-image: url(../../../Image/beanButton/jiesuo.png);" />
							</div>
						</td>
					</tr>
					<tr>
						<td colspan="3">
							<table border="0" cellspacing="6" cellpadding="0" cellspacing="0">
								<tr>
								<!--  
									<td class="bot1" style="width: 156px; height: 43px;">
										<table border="0" width="100%" cellpadding="0" cellspacing="0">
											<tr>
												<td style="width: 20px;" valign="middle">
												<input type="text" id="bot_xiangwei" name="bot_xiangwei" class="easyui-numberbox"  data-options="min:1,max:8"  style="margin-left: 88px; width:20px;border: 1px solid #2882c0;;height:23px;"></input>
											 
												</td>
												<td style="width:4px;">
												</td>
												<td valign="middle">
													<img id="xiangwei"
														src="../../../Image/beanButton/start.png"
														onclick="PostData('8');" alt="" width="16px" height="16px" style="cursor:pointer;"/>
												</td> 
												<td valign="middle">
													<img id="cancelxiangwei"
														src="../../../Image/beanButton/stop.png" width="16px" height="16px"
														onclick="PostData('D');" alt="取消相位" style="cursor:pointer;"/>
												</td>
											</tr>
										</table>
									</td>
									-->
									<td class="bot2" style="width: 236px; height: 43px;">
										<table border="0" width="100%" cellpadding="0" cellspacing="0">
											<tr>
												<td style="width: 70px;" valign="middle">
													<select id="bot_mode" class="botSel" style="width:70px;">
													    <option value="1" selected="selected">定时</option>
													    <option value="2">感应</option>
													    <option value="3">自适应</option>
													    <option value="4">线协调</option>
													    <option value="5">区域协调</option>
													</select>
												</td>
												<td style="width:4px;">
												</td>
												<td style="width:30px;" valign="middle">
													<input id="bot_fangan" name="actorname" type="text" class="easyui-numberbox"  data-options="min:1,max:64" 
														style="width:30px;height:23px;border: 1px solid #2882c0;" />
												</td>
												<td style="width:4px;">
												</td>
												<td valign="middle" align="left">
													<img id="fangan"
														src="../../../Image/beanButton/start.png" width="16px" height="16px"
														onclick="PostData('9');" alt="" style="cursor:pointer;"/>
												</td>
												<td valign="middle" align="left">
													<img id="cancelfangan"
														src="../../../Image/beanButton/stop.png" width="16px" height="16px"
														onclick="PostData('E');" alt="取消方案" style="cursor:pointer;"/>
												</td>
											</tr>
										</table>
									</td>
									<td class="bot3" style="width: 196px; height: 43px;">
										<table border="0" width="100%" cellpadding="0" cellspacing="0"
											style="margin-left: 90px;">
											<tr>
												<td style="width: 80px;">
													<input id="bot_liangdu" class="easyui-slider" width="16px" height="16px"
														style="width: 72px"
														data-options="
									min:1,
									max:8,
									showTip:true, 
									tipFormatter: function(value){
										return value;
									} " />
												</td>
												<td valign="middle" align="left">
													<img id="liangdu"
														src="../../../Image/beanButton/start.png" width="16px" height="16px"
														onclick="PostData('A');" alt="设置亮度" style="cursor:pointer;"/>
												</td>
											</tr>
										</table>
									</td>
								</tr>
							</table>
						</td>
					</tr>
				</table>
				 
			</div>
		</div>
		<div id="ShowDiv"></div>
		
		
	</body>
</html>

