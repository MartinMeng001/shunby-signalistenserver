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
		<title>路口登记</title>
		<link rel="stylesheet" href="jeasyui/thems/default/easyui.css"
			type="text/css"></link>
		<link rel="stylesheet" href="jeasyui/thems/icon.css" type="text/css"></link>
		<link rel="stylesheet" href="CSS/jeasyui.css" type="text/css"></link>
		<script type="text/javascript" src="jeasyui/jquery-1.7.2.min.js"></script>
		<script type="text/javascript" src="jeasyui/jquery.easyui.min.js"></script>
		<script src="js/jquerydatagridheader.js.js" type="text/javascript"></script>
		<script type="text/javascript"><!--
	
	function read() {
		a15();
	}

	function write(){
		//signalwrite();sunday
		//w19();
		w27();
		
	}
	
	function w27(){
		var jsonObjects;
		//写信号机重启模式
        var url = 'communication!GetFaultInfo.action?SIGID=61&StartIndex=1&QueryCount=3000';
        var params = {
            jsonObjects: jsonObjects
        };
        alert(jsonObjects);
        $.post(url, params,function (data) {
            alert(JSON.stringify(data));

        });
	}
	
	function w26(){
		//var jsonObjects;
		var jsonObjects= '{"eip":"192.168.0.96","sip":"192.168.0.76"';
			jsonObjects+=',"gateway":"192.168.0.1","serverip":"192.168.0.41"';
			jsonObjects+=',"wip":"192.168.0.48","mask":"255.255.255.0","portno":"'+ 1111 +'"';
			jsonObjects+=',"nip":"192.168.0.48","serverportno":"'+2222+'"';
			jsonObjects+=',"ip":"192.168.0.9"}';
		//写入IP地址及端口号
        var url = 'communication!WriteSignalIPandPort.action?SIGID=3&checkmode=0';
        var params = {
            jsonObjects: jsonObjects
        };
        $.post(url, params,function (data) {
            alert(JSON.stringify(data));

        });
	}
	
	function a26(){
		var jsonObjects;
		//获取IP地址及端口号
        var url = 'communication!ReadSignalIPandPort.action?SIGID=3';
        var params = {
            jsonObjects: jsonObjects
        };
        $.post(url, params,function (data) {
            alert(JSON.stringify(data));

        });
	}
	
	function w25(){
		var jsonObjects;
		//写入行人灯检测
        var url = 'communication!WriteSignalPersonLightCheck.action?SIGID=3&checkmode=0';
        var params = {
            jsonObjects: jsonObjects
        };
        alert(jsonObjects);
        $.post(url, params,function (data) {
            alert(JSON.stringify(data));

        });
	}
	
	function a25(){
		var jsonObjects;
		//获取行人灯检测
        var url = 'communication!ReadSignalPersonLightCheck.action?SIGID=3';
        var params = {
            jsonObjects: jsonObjects
        };
        alert(jsonObjects);
        $.post(url, params,function (data) {
            alert(JSON.stringify(data));

        });
	}
	
	
	function w24(){
		var jsonObjects;
		//写入诊断调试模式
        var url = 'communication!WriteSignalDebugMode.action?SIGID=3&debugmode=2';
        var params = {
            jsonObjects: jsonObjects
        };
        alert(jsonObjects);
        $.post(url, params,function (data) {
            alert(JSON.stringify(data));

        });
	}
	
	function a24(){
		var jsonObjects;
		//获取诊断调试模式
        var url = 'communication!ReadSignalDebugMode.action?SIGID=3';
        var params = {
            jsonObjects: jsonObjects
        };
        alert(jsonObjects);
        $.post(url, params,function (data) {
            alert(JSON.stringify(data));

        });
	}
	
	function w23(){
		var jsonObjects;
		//写入信号机有效期
        var url = 'communication!WriteSignalExpireday.action?SIGID=3&expireday=2012';
        var params = {
            jsonObjects: jsonObjects
        };
        alert(jsonObjects);
        $.post(url, params,function (data) {
            alert(JSON.stringify(data));

        });
	}
	
	function a23(){
		var jsonObjects;
		//获取信号机有效期
        var url = 'communication!ReadSignalExpireday.action?SIGID=3';
        var params = {
            jsonObjects: jsonObjects
        };
        alert(jsonObjects);
        $.post(url, params,function (data) {
            alert(JSON.stringify(data));

        });
	}
	
	function w22(){
		var jsonObjects;
		//设置驻相控制
        var url = 'communication!WriteSignalPhasechangetype.action?SIGID=3&keep=1';
        var params = {
            jsonObjects: jsonObjects
        };
        alert(jsonObjects);
        $.post(url, params,function (data) {
            alert(JSON.stringify(data));

        });
	}
	
	function w21(){
		var jsonObjects;
		//取消信号机指定相位控制
        var url = 'communication!CancelSignalPhase.action?SIGID=3';
        var params = {
            jsonObjects: jsonObjects
        };
        alert(jsonObjects);
        $.post(url, params,function (data) {
            alert(JSON.stringify(data));

        });
	}
	
	function w20(){
		var jsonObjects;
		//设置信号机指定相位控制
        var url = 'communication!WriteSignalPhase.action?SIGID=3&phaseno=1';
        var params = {
            jsonObjects: jsonObjects
        };
        alert(jsonObjects);
        $.post(url, params,function (data) {
            alert(JSON.stringify(data));

        });
	}
	
	
	function w19(){
		var jsonObjects;
		//写特勤路线信息  
        var url = 'communication!WriteSpecialline.action?SIGID=3&lineid=1';
        var params = {
            jsonObjects: jsonObjects
        };
        alert(jsonObjects);
        $.post(url, params,function (data) {
            alert(JSON.stringify(data));

        });
	}
	
	function w18(){
		var jsonObjects;
		//写特殊时段信息
        var url = 'communication!WriteSpecialSchdule.action?SIGID=3';
        var params = {
            jsonObjects: jsonObjects
        };
        alert(jsonObjects);
        $.post(url, params,function (data) {
            alert(JSON.stringify(data));

        });
	}
	
	function a18(){
	    var SIGID = 3;
		var jsonObjects; 
		//获取特殊时段信息
        var postPbjects;
        var url = 'communication!ReadSpecialSchdule.action?SIGID=3' ;
        var params = {
            jsonObjects: postPbjects
        };
        $.post(url, params,function (data) {
            alert(JSON.stringify(data));
        });
  
	}
	
	
	function w17(){
		var jsonObjects;
		//写周日调度信息
        var url = 'communication!WriteWeekSchdule.action?SIGID=3';
        var params = {
            jsonObjects: jsonObjects
        };
        alert(jsonObjects);
        $.post(url, params,function (data) {
            alert(JSON.stringify(data));

        });
	}
	
	function a17(){
	    var SIGID = 3;
		//alert("获取日计划");   
		var jsonObjects; 
		//获取周日调度信息
        var postPbjects;
        var url = 'communication!ReadWeekSchdule.action?SIGID=3' ;
        var params = {
            jsonObjects: postPbjects
        };
        $.post(url, params,function (data) {
            alert(JSON.stringify(data));
        });
  
	}
	
	//路口渠化有问题 ////////
	function w16(){
		var jsonObjects;
		//写路口渠化信息
        var url = 'communication!WriteCrossChannel.action?SIGID=1001';
        var params = {
            jsonObjects: jsonObjects
        };
        alert(jsonObjects);
        $.post(url, params,function (data) {
            alert(JSON.stringify(data));

        });
	}
	
	function a16(){
	    var SIGID = 3;
		//alert("获取日计划");   
		var jsonObjects; 
		//获取路口渠化信息
        var postPbjects;
        var url = 'communication!ReadCrossChannel.action?SIGID=1001' ;
        var params = {
            jsonObjects: postPbjects
        };
        $.post(url, params,function (data) {
            alert(JSON.stringify(data));
        });
  
	}
	
	function w15(){
		
		//写信号机方案
		var jsonObjects='{"signallithts":[';
  		for(var i=0;i<8;i++)
		{
			var id=i+1;
			if(i==0) 
	 		{					 	
	 			jsonObjects+='{"stageid":"'+id+'","nlight":"'+1+'"';
		 	}					 
        	else 
        	{
        		jsonObjects+=',{"stageid":"'+id+'","nlight":"'+1+'"';
        	}	
        	
        	jsonObjects+=',"elight":"'+1
	 				+'","slight":"'+0+'","wlight":"'+0+'","seq":"'+0+'"';
	 		
		    jsonObjects+=',"greentime":"'+1+'","greenflashtime":"'+1+
	 				'","yellowtime":"'+0+'","allredtime":"'+1+
	 				'","pedgreen":"'+0+'","pedgreenflash":"'+1+'","pedearlyend":"'+1+
	 				'","peddalay":"'+0+'","maxgreen":"'+1+'","mingreen":"'+0+'","iscoor":"'+1+'","senseinterval":"'+0+'"}';
	        
	        
		
		}
		jsonObjects+='],"name":"test","strategytitle":"title","shape":"'+2+'","controlmode":"'+1+'"}';
        var url = 'communication2!WriteScheme.action?SIGID=700&SCHEMEID=6000';
        var params = {
            jsonObjects: jsonObjects
        };
        //alert(jsonObjects);
        $.post(url, params,function (data) {
            alert(JSON.stringify(data));

        });
	}
	
	function a15(){
	    var SIGID = 3;
		alert("信号机方案");   
		var jsonObjects; 
		//获取信号机日方案
        var postPbjects;
        var url = 'communication2!ReadScheme.action?SIGID=61&SCHEMEID=302023' ;
        var params = {
            jsonObjects: postPbjects
        };
        $.post(url, params,function (data) {
            alert(JSON.stringify(data));
        });
  
	}
	
	function w14(){
		var jsonObjects;
		//写信号机日计划
        var url = 'communication!WriteDayplan.action?SIGID=700&DAYPLANID=900';
        var params = {
            jsonObjects: jsonObjects
        };
        alert(jsonObjects);
        $.post(url, params,function (data) {
            alert(JSON.stringify(data));

        });
	}
	
	function a14(){
	    var SIGID = 3;
		alert("获取日计划");   
		var jsonObjects; 
		//获取信号机日计划
        var postPbjects;
        var url = 'communication!ReadDayplan.action?SIGID=700&DAYPLANID=900' ;
        var params = {
            jsonObjects: postPbjects
        };
        $.post(url, params,function (data) {
            alert(JSON.stringify(data));
        });
  
	}
	
	function w13(){
		//写信号机扩展输出
		var jsonObjects;
        var url = 'communication!WriteExpand.action?SIGID=3';
        var params = {
            jsonObjects: jsonObjects
        };
        alert(jsonObjects);
        $.post(url, params,function (data) {
            alert(JSON.stringify(data));

        });
	}
	
	function a13(){
	    var SIGID = 3;
		alert("获取扩展输出");   
		var jsonObjects; 
		//获取信号机扩展输出
        var postPbjects;
        var url = 'communication!ReadExpand.action?SIGID=3' ;
        var params = {
            jsonObjects: postPbjects
        };
        $.post(url, params,function (data) {
            alert(JSON.stringify(data));
        });
  
	}
	
	function w12(){
	        var jsonObjects = '{"signallithts":[';
            for (var i = 0; i < 8; i++) {
                if (i == 0) {
                    jsonObjects += '{';
                }
                else {
                    jsonObjects += ',{';
                }
                jsonObjects += '"itemid":"' + i + '",';
                jsonObjects += '"phasename":"' + "" + '",';
                jsonObjects += '"phaseno":"' + i + '",';
                
                if (i ==7){
	                jsonObjects += '"nlight":"' + "000000000000" + '",';
	                jsonObjects += '"elight":"' + "000000000000" + '",';
	                jsonObjects += '"slight":"' + "000000000000"  + '",';
	                jsonObjects += '"wlight":"' + "000000000000"  + '",';
                
                }else{
	                jsonObjects += '"nlight":"' + "111111000000" + '",';
	                jsonObjects += '"elight":"' + "111111000000" + '",';
	                jsonObjects += '"slight":"' + "111111000000"  + '",';
	                jsonObjects += '"wlight":"' + "111111000000"  + '",';
                }
                jsonObjects += '"available":"1",';
                jsonObjects += '"haswrite":"1"';
                jsonObjects += '}';

            }
            jsonObjects += ']}';

            var url = 'communication!WritePrephases.action?SIGID=3';
            var params = {
                jsonObjects: jsonObjects
            };
            $.post(url, params,function (data) {
                alert(JSON.stringify(data));

            });
	}
	
	function a12(){
	        var jsonObjects = '{"signallithts":[';
            for (var i = 0; i < 8; i++) {
                if (i == 0) {
                    jsonObjects += '{';
                }
                else {
                    jsonObjects += ',{';
                }
                jsonObjects += '"itemid":"' + i + '",';
                jsonObjects += '"phasename":"' + "" + '",';
                jsonObjects += '"phaseno":"' + i + '",';
                jsonObjects += '"nlight":"' + "111111000000" + '",';
                jsonObjects += '"elight":"' + "100000000000" + '",';
                jsonObjects += '"slight":"' + "010000000000"  + '",';
                jsonObjects += '"wlight":"' + "100000000000"  + '",';
                jsonObjects += '"available":"1",';
                jsonObjects += '"haswrite":"1"';
                jsonObjects += '}';

            }
            jsonObjects += ']}';
            alert(jsonObjects);
            var url = 'communication!ReadPrephases.action?SIGID=3';
            var params = {
                jsonObjects: jsonObjects
            };
            $.post(url, params,function (data) {
                alert(JSON.stringify(data));

            });
	}
	function w11(){
	
	    var SIGID = 3;
	alert("写VMS");    
	var postPbjects;
		postPbjects = '{ "vms":' + '['
	
		postPbjects += '{"content": "B4","available":"1" }'
		postPbjects += ',{"content":"A5","available":"1"  }'
		postPbjects += ',{"content": "B6","available":"1"  }'
		
		postPbjects += ']' + '}';
            var url = 'communication!WriteVMS.action?SIGID=3' ;
            var params = {
                jsonObjects: postPbjects
            };
            $.post(url, params,function (data) {
                alert(JSON.stringify(data));

            });
  
	}
					
	
	function a11(){
	
	    var SIGID = 3;
	alert("获取VMS");    
	//获取信号机冲突规则表

           	var postPbjects;
		postPbjects = '{ "vms":' + '['
	
		postPbjects += '{"content": "B4","available":"1" }'
		postPbjects += ',{"content":"A5","available":"1"  }'
		postPbjects += ',{"content": "B6","available":"1"  }'
		
		postPbjects += ']' + '}';
      
      
            
            var url = 'communication!ReadVMS.action?SIGID=3' ;
            var params = {
                jsonObjects: postPbjects
            };
            $.post(url, params,function (data) {
                alert(JSON.stringify(data));

            });
  
	}
	
function w10(){
	
	    var SIGID = 3;
	alert("写风扇加热器温度");    
	//
var postPbjects;
		postPbjects = '{ "hightemperature": "75","lowtemperature":"-20"}';
            
            var url = 'communication!WriteTemperature.action?SIGID=3' ;
            var params = {
                jsonObjects: postPbjects
            };
            $.post(url, params,function (data) {
                alert(JSON.stringify(data));

            });
  
	}
					
	
	function a10(){
	
	    var SIGID = 3;
	alert("获取风扇加热器温度");    
	//获取信号机冲突规则表

            var postPbjects;
      
      
            
            var url = 'communication!ReadTemperature.action?SIGID=3' ;
            var params = {
                jsonObjects: postPbjects
            };
            $.post(url, params,function (data) {
                alert(JSON.stringify(data));

            });
  
	}
	
function w9(){
	
	    var SIGID = 3;
	alert("写检测器");    
	//
var postPbjects;
		var postPbjects;
		postPbjects = '{ "cycle":"5", "detector":' + '['
		postPbjects += '{"ip":"192.168.0.2","portno":"1521","itemid": "1", "code": "101","seq": "1", "type":"2", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"ip":"192.168.0.1","portno":"1521","itemid": "2", "code": "103","seq": "2", "type":"3", "feature":"2","direction":"2" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"2", "available":"1"}';
		postPbjects += ',{"ip":"","portno":"","itemid": "3", "code": "103","seq": "3", "type":"4", "feature":"3","direction":"3" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"4", "available":"1"}';


		postPbjects += ']' + '}';
            
            var url = 'communication!WriteDetectors.action?SIGID=3' ;
            var params = {
                jsonObjects: postPbjects
            };
            $.post(url, params,function (data) {
                alert(JSON.stringify(data));

            });
  
	}
					
function w8(){
	
	    var SIGID = 3;
	alert("写冲突表");    
	//
var postPbjects;
		postPbjects = '{ "signallithts":' + '[';
		postPbjects += '{"lights":"1","direction":"1","validlights":"3","validdirection":"1","haswrite":"1" ,"lightno":"1","vlightno":"2"},';
		postPbjects += '{"lights":"1","direction":"4","validlights":"3","validdirection":"4","haswrite":"1" ,"lightno":"1","vlightno":"2"}';
		

		postPbjects += ']' + '}';
            
            var url = 'communication!WriteConflictRules.action?SIGID=3' ;
            var params = {
                jsonObjects: postPbjects
            };
            $.post(url, params,function (data) {
                alert(JSON.stringify(data));

            });
  
	}
					
	
	function a8(){
	
	    var SIGID = 3;
	alert("获取信号机冲突规则表");    
	//获取信号机冲突规则表

            var postPbjects;
      
      
            
            var url = 'communication!ReadConflictRules.action?SIGID=3' ;
            var params = {
                jsonObjects: postPbjects
            };
            $.post(url, params,function (data) {
                alert(JSON.stringify(data));

            });
  
	}
	
	function a2(){
	
	    var SIGID = 1;
	alert("获取信号机的通道");    
	//获取信号机的输出通道

            var postPbjects;
      
            postPbjects = '{ "signallithts":' + '['
            for (var i = 0; i < 32; i++) {
            	if(i>0){postPbjects +=',';}
                postPbjects += '{"itemid": "1", "code": "1","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}';
            }
            postPbjects += ']' + '}';
            
            var url = 'communication!LoadLights.action?SIGID=1' ;
            var params = {
                jsonObjects: postPbjects
            };
            $.post(url, params,function (data) {
                alert(JSON.stringify(data));

            });
  
	}

	function a1() {
	    var SIGID = 1;
	alert("获取信号机的编码");    
	//获取信号机的编码
 			var url = 'communication!ReadSignal.action?SIGID=' + SIGID;
 			var jsonObjects;
 			jsonObjects= '{"ip":';
 			jsonObjects +=' "192.168.0.10"';//jsonObjects+=   document.getElementById("ip").value;
 			jsonObjects +='}';
            var params = {
            	jsonObjects : jsonObjects
            };
			alert("");	
            $.post(url, params,function (data) {
				alert(JSON.stringify(data));
				//  document.getElementById("txtCode").value = data.code;
				//  document.getElementById("mac").value = data.mac;
				
            });
     }
     
     function a5() {
	    var SIGID = 1;
      
    //获取灯色
    alert("获取灯色");
    var url = 'communication!ReadLightcolors.action?SIGID=1' ;
 			var jsonObjects;
            var params = {
            	jsonObjects : jsonObjects
            };

            $.post(url, params,function (data) {
				alert(JSON.stringify(data));
					
            });     
       }  
         function signalread1() {   
	//检测器
	alert("读检测器");
 			var url = 'communication!ReadDetectors.action?SIGID=3' ;
 			var postPbjects;
 			postPbjects = '{ "detector":' + '['
			for (var i=0;i<32;i++)
			{
			    if (i> 0){
			       postPbjects += ',';
			    }
				postPbjects += '{"itemid": "0", "code": "0","seq": "0", "type":"", "feature":"","direction":"" ,"lengthtocross":"", "available":"0"}';
			}
			postPbjects += ']' + '}';
			
            var params = {
            	jsonObjects : postPbjects
            };

            $.post(url, params,function (data) {
				alert(JSON.stringify(data));
				//加载检测周期  document.getElementById("cycle").value = data.cycle;
				//加载检测器表格   $('#tbList').datagrid("loadData",data);
				
            });            
	}

	function signalwrite(){
		//通道配置写入
 			var url = 'communication!WriteLights.action?SIGID=1' ;
 
 			
 			
 			var postPbjects;
            //var rows = $("#channel_tt").datagrid("getRows");
    //        postPbjects = '{ "signallithts":' + '['
            //for (var i = 0; i < rows.length; i++) {
    //            postPbjects += '{"itemid": "' + rows[i].itemid + '", "code": "' + rows[i].code
	//	+ '","seq": "' + rows[i].seq + '", "lights":"' + rows[i].lights + '", "direction":"' + rows[i].direction
	//	+ '" ,"haswrite":"' + rows[i].haswrite + '", "available":"' + rows[i].available + '"},';
    //        }  
   //         postPbjects +=
    //        postPbjects += ']' + '}';
            
            
        var postPbjects;
		postPbjects = '{ "signallithts":' + '['
		postPbjects += '{"itemid": "1", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "2", "code": "101","seq": "1", "lights":"2", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "3", "code": "101","seq": "1", "lights":"3", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "4", "code": "101","seq": "1", "lights":"4", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "5", "code": "101","seq": "1", "lights":"5", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "6", "code": "101","seq": "1", "lights":"6", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "7", "code": "101","seq": "1", "lights":"7", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "8", "code": "101","seq": "1", "lights":"8", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "9", "code": "101","seq": "1", "lights":"1", "direction":"4" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "10", "code": "101","seq": "1", "lights":"2", "direction":"4" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "11", "code": "101","seq": "1", "lights":"3", "direction":"4" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "12", "code": "101","seq": "1", "lights":"4", "direction":"4" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "13", "code": "101","seq": "1", "lights":"5", "direction":"4" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "14", "code": "101","seq": "1", "lights":"6", "direction":"4" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "15", "code": "101","seq": "1", "lights":"7", "direction":"4" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "16", "code": "101","seq": "1", "lights":"8", "direction":"4" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "17", "code": "101","seq": "1", "lights":"1", "direction":"7" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "18", "code": "101","seq": "1", "lights":"2", "direction":"7" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "19", "code": "101","seq": "1", "lights":"3", "direction":"7" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "20", "code": "101","seq": "1", "lights":"4", "direction":"7" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "21", "code": "101","seq": "1", "lights":"5", "direction":"7" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "22", "code": "101","seq": "1", "lights":"6", "direction":"7" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "23", "code": "101","seq": "1", "lights":"7", "direction":"7" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "24", "code": "101","seq": "1", "lights":"8", "direction":"7" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "25", "code": "101","seq": "1", "lights":"1", "direction":"A" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "26", "code": "101","seq": "1", "lights":"2", "direction":"A" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "27", "code": "101","seq": "1", "lights":"3", "direction":"A" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "28", "code": "101","seq": "1", "lights":"4", "direction":"A" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "29", "code": "14","seq": "1", "lights":"5", "direction":"A" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "30", "code": "103","seq": "1", "lights":"6", "direction":"A" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "31", "code": "102","seq": "1", "lights":"7", "direction":"A" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "32", "code": "102","seq": "1", "lights":"8", "direction":"A" ,"haswrite":"1", "available":"1"}'
		postPbjects += ']' + '}';
            
            
            var params = {
            	jsonObjects : postPbjects
            };

            $.post(url, params,function (data) {
				alert(JSON.stringify(data));
				//  document.getElementById("txtCode").value = data.code;
				//  document.getElementById("mac").value = data.mac;
				
            });
	}
		
		
		
		
		
	function postdata() {
		alert("js path ia valid");
		SignalDetectorsubmit();
	}

	function Loaddata() {
		alert("js path ia valid");
		signalexoutputload();
	}

	function signalexoutputload() {
		var url = 'signalexoutput!LoadJsonList.action?SIGID=2';
		alert(url);
		$.post(url, function(data) {
			alert(data);
		});
	}

	function SignalDetectorload() {
		var url = 'signaldetector!LoadJsonList.action?SIGID=2';
		alert(url);
		$.post(url, function(data) {
			alert(data);
		});
	}
	function SignalDetectorsubmit() {
		var postPbjects;
		postPbjects = '{ "detector":' + '['
		postPbjects += '{"itemid": "1", "code": "101","seq": "1", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "2", "code": "102","seq": "2", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "3", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "4", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "5", "code": "102","seq": "2", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "6", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "7", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "8", "code": "102","seq": "2", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "9", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "10", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "11", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "12", "code": "102","seq": "2", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "13", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "14", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "15", "code": "102","seq": "2", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "16", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "17", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "18", "code": "102","seq": "2", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "19", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "20", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "21", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "22", "code": "102","seq": "2", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "23", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "24", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "25", "code": "102","seq": "2", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "26", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "27", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "28", "code": "102","seq": "2", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "29", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "30", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "31", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "32", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';

		postPbjects += ']' + '}';

		alert(postPbjects);
		var url = 'signaldetector!Update.action?SIGID=2';
		var params = {
			jsonObjects : postPbjects
		};
		$.post(url, params);
	}

	function SignalLightsload() {
		var url = 'signallights!LoadJsonList.action?SIGID=2';
		alert(url);
		$.post(url, function(data) {
			alert(data);
		});
	}
	function SignalLightssubmit() {
		var postPbjects;
		postPbjects = '{ "signallithts":' + '['
		postPbjects += '{"itemid": "1", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "2", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "3", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "4", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "5", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "6", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "7", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "8", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "9", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "10", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "11", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "12", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "13", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "14", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "15", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "16", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "17", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "18", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "19", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "20", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "21", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "22", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "23", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "24", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "25", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "26", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "27", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "28", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "29", "code": "14","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "30", "code": "103","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "31", "code": "102","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "32", "code": "102","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ']' + '}';

		var url = 'signallights!Update.action?SIGID=2';
		var params = {
			jsonObjects : postPbjects
		};
		$.post(url, params);
	}

	function SignalVideoload() {
		var url = 'signalvideo!LoadJsonList.action?SIGID=1';
		alert(url);
		var params = {

		};
		$.post(url, params, function(data) {
			alert(data);
		});
	}

	function SignalVideosubmit() {
		var postPbjects;
		postPbjects = '{ "video":' + '['
		postPbjects += '{"ip": "192.168.0.11", "mac": "AS-DF-FG", "direction":"1" }'
		postPbjects += ',{"ip": "192.168.0.211", "mac": "AS-DF-FG1", "direction":"2" }'
		postPbjects += ',{"ip": "192.168.0.31", "mac": "AS-DF-FG2", "direction":"3" }'
		postPbjects += ',{"ip": "192.168.0.41", "mac": "AS-DF-FG3", "direction":"4" }'
		postPbjects += ']' + '}';

		alert(postPbjects);
		var url = 'signalvideo!Update.action?SIGID=1';
		var params = {
			jsonObjects : postPbjects
		};
		$.post(url, params);
	}
--></script>

		<script type="text/javascript" src="jeasyui/jquery-1.7.2.min.js"></script>
		<script type="text/javascript" src="jeasyui/jquery.easyui.min.js"></script>
		<script type="text/javascript">
	function signalexoutputload() {
		var url = 'signalexoutput!LoadJsonList.action?SIGID=2';
		alert(url);
		$.post(url, function(data) {
			alert(data);
		});
	}

	function SignalDetectorload() {
		var url = 'signaldetector!LoadJsonList.action?SIGID=2';
		alert(url);
		$.post(url, function(data) {
			alert(data);
		});
	}
	function SignalDetectorsubmit() {
		var postPbjects;
		postPbjects = '{ "detector":' + '['
		postPbjects += '{"itemid": "1", "code": "101","seq": "1", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "2", "code": "102","seq": "2", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "3", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "4", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "5", "code": "102","seq": "2", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "6", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "7", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "8", "code": "102","seq": "2", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "9", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "10", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "11", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "12", "code": "102","seq": "2", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "13", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "14", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "15", "code": "102","seq": "2", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "16", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "17", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "18", "code": "102","seq": "2", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "19", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "20", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "21", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "22", "code": "102","seq": "2", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "23", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "24", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "25", "code": "102","seq": "2", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "26", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "27", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "28", "code": "102","seq": "2", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "29", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "30", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "31", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "32", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';

		postPbjects += ']' + '}';

		alert(postPbjects);
		var url = 'signaldetector!Update.action?SIGID=2';
		var params = {
			jsonObjects : postPbjects
		};
		$.post(url, params);
	}

	function SignalLightsload() {
		var url = 'signallights!LoadJsonList.action?SIGID=2';
		alert(url);
		$.post(url, function(data) {
			alert(data);
		});
	}
	function SignalLightssubmit() {
		var postPbjects;
		postPbjects = '{ "signallithts":' + '['
		postPbjects += '{"itemid": "1", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "2", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "3", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "4", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "5", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "6", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "7", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "8", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "9", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "10", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "11", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "12", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "13", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "14", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "15", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "16", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "17", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "18", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "19", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "20", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "21", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "22", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "23", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "24", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "25", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "26", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "27", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "28", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "29", "code": "14","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "30", "code": "103","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "31", "code": "102","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "32", "code": "102","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ']' + '}';

		var url = 'signallights!Update.action?SIGID=2';
		var params = {
			jsonObjects : postPbjects
		};
		$.post(url, params);
	}

	function SignalVideoload() {
		var url = 'signalvideo!LoadJsonList.action?SIGID=1';
		alert(url);
		var params = {

		};
		$.post(url, params, function(data) {
			alert(data);
		});
	}

	function SignalVideosubmit() {
		var postPbjects;
		postPbjects = '{ "video":' + '['
		postPbjects += '{"ip": "192.168.0.11", "mac": "AS-DF-FG", "direction":"1" }'
		postPbjects += ',{"ip": "192.168.0.211", "mac": "AS-DF-FG1", "direction":"2" }'
		postPbjects += ',{"ip": "192.168.0.31", "mac": "AS-DF-FG2", "direction":"3" }'
		postPbjects += ',{"ip": "192.168.0.41", "mac": "AS-DF-FG3", "direction":"4" }'
		postPbjects += ']' + '}';

		alert(postPbjects);
		var url = 'signalvideo!Update.action?SIGID=1';
		var params = {
			jsonObjects : postPbjects
		};
		$.post(url, params);
	}
	function SignalExoutputload() {
		var url = 'signalexoutput!LoadJsonList.action?SIGID=1';
		alert(url);
		var params = {

		};
		$.post(url, params, function(data) {
			alert(data);
		});
	}
	function SignalExoutputsubmit() {
		var postPbjects;
		postPbjects = '{ "exoutput":' + '[';
		postPbjects += '{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';
		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ']' + '}';

		alert(postPbjects);
		var url = 'signalexoutput!Update.action?SIGID=1';
		var params = {
			jsonObjects : postPbjects
		};
		$.post(url, params);
	}
	function SignalVMSContentload() {
		var url = 'signalvmscontent!LoadJsonList.action?SIGID=1';
		alert(url);
		var params = {

		};
		$.post(url, params, function(data) {
			alert(data);
		});
	}
	function SignalVMSContentsubmit() {
		var postPbjects;
		postPbjects = '{ "vms":' + '['
		postPbjects += '{"content":"A1" }'
		postPbjects += ',{"content": "B2" }'
		postPbjects += ',{"content":"A3" }'
		postPbjects += ',{"content": "B4","available":"1" }'
		postPbjects += ',{"content":"A5" }'
		postPbjects += ',{"content": "B6" }'
		postPbjects += ',{"content":"A7" }'
		postPbjects += ',{"content": "B8" }'
		postPbjects += ']' + '}';

		alert(postPbjects);
		var url = 'signalvmscontent!Update.action?SIGID=1';
		var params = {
			jsonObjects : postPbjects
		};
		$.post(url, params);
	}
	function SignalEventload_All() {
		var url = 'Signalevent!LoadAllJsonList.action?SIGID=1';
		alert(url);
		var params = {

		};
		$.post(url, params, function(data) {
			alert(data);
		});
	}
	function SignalEventload_LoadDayJsonList() {
		var url = 'Signalevent!LoadDayJsonList.action?CurrentDate="2012-11-2 08:00:00"';
		alert(url);
		var params = {

		};
		$.post(url, params, function(data) {
			alert(data);
		});
	}
	function SignalEventload_LoadConditionJsonList() {
		var url = 'Signalevent!LoadConditionJsonList.action?CurrentDate="2012-11-2 08:00:00"';
		alert(url);
		var params = {

		};
		$.post(url, params, function(data) {
			alert(data);
		});
	}
	function SignalControlSeqload() {
		var url = 'signalcontrolseq!LoadJsonList.action?SIGID=1';
		alert(url);
		var params = {

		};
		$.post(url, params, function(data) {
			alert(data);
		});
	}
	function SignalControlSeqsubmit() {
		var postPbjects;
		postPbjects = '{ "vms":' + '[';
		postPbjects += '{"itemid":"1","controltype":"1","seq":"1","isenable":"1","codeno":"a","phaseno":"b","haswrite":"1","available":"1" }';
		postPbjects += ',{"itemid":"2","controltype":"1","seq":"1","isenable":"1","codeno":"a","phaseno":"b","haswrite":"1","available":"1" }';
		postPbjects += ',{"itemid":"3","controltype":"1","seq":"1","isenable":"1","codeno":"a","phaseno":"b","haswrite":"1","available":"1" }';
		postPbjects += ',{"itemid":"4","controltype":"1","seq":"1","isenable":"1","codeno":"a","phaseno":"b","haswrite":"1","available":"1" }';
		postPbjects += ',{"itemid":"5","controltype":"1","seq":"1","isenable":"1","codeno":"a","phaseno":"b","haswrite":"1","available":"1" }';
		postPbjects += ',{"itemid":"6","controltype":"1","seq":"1","isenable":"1","codeno":"a","phaseno":"b","haswrite":"1","available":"1" }';
		postPbjects += ',{"itemid":"7","controltype":"1","seq":"1","isenable":"1","codeno":"a","phaseno":"b","haswrite":"1","available":"1" }';
		postPbjects += ',{"itemid":"8","controltype":"1","seq":"1","isenable":"1","codeno":"a","phaseno":"b","haswrite":"1","available":"1" }';
		postPbjects += ',{"itemid":"9","controltype":"1","seq":"1","isenable":"1","codeno":"a","phaseno":"b","haswrite":"1","available":"1" }';
		postPbjects += ',{"itemid":"10","controltype":"1","seq":"1","isenable":"1","codeno":"a","phaseno":"b","haswrite":"1","available":"1" }';
		postPbjects += ',{"itemid":"11","controltype":"1","seq":"1","isenable":"1","codeno":"a","phaseno":"b","haswrite":"1","available":"1" }';
		postPbjects += ',{"itemid":"12","controltype":"1","seq":"1","isenable":"1","codeno":"a","phaseno":"b","haswrite":"1","available":"1" }';
		postPbjects += ',{"itemid":"13","controltype":"1","seq":"1","isenable":"1","codeno":"a","phaseno":"b","haswrite":"1","available":"1" }';
		postPbjects += ',{"itemid":"14","controltype":"1","seq":"1","isenable":"1","codeno":"a","phaseno":"b","haswrite":"1","available":"1" }';
		postPbjects += ',{"itemid":"15","controltype":"1","seq":"1","isenable":"1","codeno":"a","phaseno":"b","haswrite":"1","available":"1" }';
		postPbjects += ',{"itemid":"16","controltype":"1","seq":"1","isenable":"1","codeno":"a","phaseno":"b","haswrite":"1","available":"1" }';

		postPbjects += ']' + '}';

		alert(postPbjects);
		var url = 'signalcontrolseq!Update.action?SIGID=1';
		var params = {
			jsonObjects : postPbjects
		};
		$.post(url, params);
	}
	function SignalPhaseload() {
		var url = 'signalphase!LoadJsonList.action?SIGID=1';
		alert(url);
		var params = {

		};
		$.post(url, params, function(data) {
			alert(data);
		});
	}
	function SignalPhasesubmit() {
		var postPbjects;
		postPbjects = '{ "signallithts":' + '[';
		postPbjects += '{"itemid":"1","phasename":"A1","phaseno":"3","nlight":"1","elight":"1","slight":"1","wlight":"1","haswrite":"1","available":"1" }';
		postPbjects += ',{"itemid":"2","phasename":"B1","phaseno":"3","nlight":"1","elight":"1","slight":"1","wlight":"1","haswrite":"1","available":"1" }';
		postPbjects += ',{"itemid":"3","phasename":"C1","phaseno":"3","nlight":"1","elight":"1","slight":"1","wlight":"1","haswrite":"1","available":"1" }';
		postPbjects += ',{"itemid":"4","phasename":"D1","phaseno":"3","nlight":"1","elight":"1","slight":"1","wlight":"1","haswrite":"1","available":"1" }';
		postPbjects += ',{"itemid":"5","phasename":"E1","phaseno":"3","nlight":"1","elight":"1","slight":"1","wlight":"1","haswrite":"1","available":"1" }';
		postPbjects += ',{"itemid":"6","phasename":"F1","phaseno":"3","nlight":"1","elight":"1","slight":"1","wlight":"1","haswrite":"1","available":"1" }';
		postPbjects += ',{"itemid":"7","phasename":"G1","phaseno":"3","nlight":"1","elight":"1","slight":"1","wlight":"1","haswrite":"1","available":"1" }';
		postPbjects += ',{"itemid":"8","phasename":"H1","phaseno":"3","nlight":"1","elight":"1","slight":"1","wlight":"1","haswrite":"1","available":"1" }';

		postPbjects += ']' + '}';

		alert(postPbjects);
		var url = 'signalphase!Update.action?SIGID=1';
		var params = {
			jsonObjects : postPbjects
		};
		$.post(url, params);
	}
	function SignallightsRuleload() {
		var url = 'signallightsrule!LoadJsonList.action?SIGID=1';
		alert(url);
		var params = {

		};
		$.post(url, params, function(data) {
			alert(data);
		});
	}
	
	function simu(){
		var url = 'controlsimulate!Simulate.action';
		var elblock = '0';
		var edblock = '0';
    	var nlblock = '0';
    	var ndblock = '0';
    	var slblock = '0';
    	var sdblock = '0';
    	var wlblock = '0';
    	var wdblock = '0';
    	
    	edblock = '0';
    	
		var params = {
	  		elblock:elblock,
			edblock:edblock,
	    	nlblock:nlblock,
	    	ndblock:ndblock,
	    	slblock:slblock,
	    	sdblock:sdblock,
	    	wlblock:wlblock,
	    	wdblock:wdblock
		};

		$.post(url, params, function(data) {
			//alert(JSON.stringify(data));
			//alert(data.edlight); 东直行   值 0,1,2分别表示红、绿、黄
			//alert(data.ellight); 东左转
			//alert(data.sdlight);
			//alert(data.sllight);
			//alert(data.wdlight);
			//alert(data.wllight);
			//alert(data.ndlight);
			//alert(data.nllight);
		
		});
	}
	
	function direFormatter(value){
			for(var i=0; i<directiondata.length; i++){
				if (directiondata[i].directionid == value) return directiondata[i].directionname;
			}
			return value;
		}
	function ableFormatter(value){  
        	var s;
      		if(value=='1')
           {
			s ='<img src="../../../Image/Enable32.png" height="24px" width="24px" />';
           }
           else
           {
             	s ='<img src="../../../Image/Disable32_1.png" height="24px" width="24px" />';
           }
           return s;
       }
	function SignallightsRulesubmit() {
		var postPbjects;
		postPbjects = '{ "signallithts":' + '[';
		postPbjects += '{"lights":"1","direction":"2","validlights":"3","validdirection":"4","haswrite":"1" }';
		postPbjects += ',{"lights":"1","direction":"2","validlights":"3","validdirection":"4","haswrite":"1" }';
		postPbjects += ',{"lights":"1","direction":"2","validlights":"3","validdirection":"4","haswrite":"1" }';
		postPbjects += ',{"lights":"1","direction":"2","validlights":"3","validdirection":"4","haswrite":"1" }';
		postPbjects += ',{"lights":"1","direction":"2","validlights":"3","validdirection":"4","haswrite":"1" }';
		postPbjects += ',{"lights":"1","direction":"2","validlights":"3","validdirection":"4","haswrite":"1" }';
		postPbjects += ',{"lights":"1","direction":"2","validlights":"3","validdirection":"4","haswrite":"1" }';
		postPbjects += ',{"lights":"1","direction":"2","validlights":"3","validdirection":"4","haswrite":"1" }';
		postPbjects += ',{"lights":"1","direction":"2","validlights":"3","validdirection":"4","haswrite":"1" }';
		postPbjects += ',{"lights":"1","direction":"2","validlights":"3","validdirection":"4","haswrite":"1" }';
		postPbjects += ',{"lights":"1","direction":"2","validlights":"3","validdirection":"4","haswrite":"1" }';

		postPbjects += ']' + '}';
		alert(postPbjects);
		var url = 'signallightsrule!Update.action?SIGID=1';
		var params = {
			jsonObjects : postPbjects
		};
		$.post(url, params);
	}
	function AAA() {
	
			

			
		var url = 'signallabphase!LoadJsonList.action';
		
		var params = {

		};
		$.post(url, params, function(data) {
			$('#treett').treegrid("loadData", data);
			
		});
		
		url = 'analysisperiod!AnalysisPeriod.action';
		var postPbjects = '{ "type":"1", "typeid":"1", "grouptype":"4","fromdate":"2012-11-09","todate":"2012-11-10"   }';
		
		alert(url);
		var params = {
			jsonObjects : postPbjects
		};
		$.post(url, params, function(data) {
			alert(data);
		});
				
		
	}
	
	function lab2load() {
		var rows = $('#treett').treegrid('getSelections');
	    var labid="";
	  	 for(var i=0;i<rows.length;i++)
	   	 {
	        labid = rows[i].id;
	   	 }	
	   	 alert(labid)	;
		var url = 'signallabphase!LoadJsonBusiness.action?LABID=4';
		alert(url);
		var params = {

		};
		$.post(url, params, function(data) {
			alert( data);
			
		});
		alert("dddd");
		
	}
	
	//获取选中行的数据
	function gettreeselectrowdata()
	{
	       var rows = $('#treett').treegrid('getSelections');
	      	var show="";
	  	 	 for(var i=0;i<rows.length;i++)
	   	 {
	        show += rows[i].id+"**************";
	   	 }	
	         alert(show);
	         lab2load();
	}
	
	function postdata() {
		
		lab2load();
	}

	function Loaddata() {
		
		AAA();
	}
	
		function load1() {
		var url = 'flowperiod!LoadJsonList.action';
		
		var params = {
			sigids : "1,2",
			fromdate : "2012-11-01",
			todate: "2012-11-10"
		};
		$.post(url, params, function(data) {
		     alert("dddddddd");
			//$('#tt2').datagrid("loadData", data);
			
		});
		
	}
	
		function load2() {
		alert("ddddddd");
		load1();
		$('#tt2').datagrid( {
				width : 300,
				heigth : 150,
				fitColumns : true,
				rownumbers : true,
				columns : [ [ 
				    {field:'ck',title:'',width:40,checkbox:true}
				    ,{
					field : 'time',
					title : 'time',
					width : 100,
					editor : 'text',
					headalign:'right',
					align:'center'
				}, {
					field : 'direction',
					title : 'direction',
					width : 100,
					editor : 'text',
					headalign:'center',
					align:'left'
				}, {
					field : 'speed',
					title : 'speed',
					width : 100,
					editor : 'text'
				}, {
					field : 'occupancy',
					title : 'occupancy',
					width : 100,
					editor : 'text'
				}, {
					field : 'density',
					title : 'density',
					width : 100,
					editor : 'text'
				}, {
					field : 'flow',
					title : 'flow',
					width : 100,
					editor : 'text'
				} ] ],
				onClickRow : function(rowIndex, rowData) {
					$('#tt2').datagrid('endEdit', lastIndex);
					$('#tt2').datagrid('beginEdit', rowIndex);
					lastIndex = rowIndex;
				}
			});
		alert("ddddddd2");
		var url = 'detectiondata!LoadJsonList.action';
		
		var params = {
			sigids : "1,2",
			fromdate : "2012-11-01",
			todate: "2012-11-10"
		};
		$.post(url, params, function(data) {
		    alert(data);
			$('#tt2').datagrid("loadData", data);
			
		});
		
	}
	var mytimerVar;
	function startSimulation(){
	    mytimerVar = setInterval(function(){simu()},3000);
	    //for(var i==0;i<100;i++){
		//	simu();		
		//}
	
	}
	function stopSimulation()
	{
		clearInterval(mytimerVar);
	}
	
	function aadd(){
	     $('#tt').datagrid('hideColumn', 'name');   

	     
	}
	
</script>
	</head>

	<body>
		<div>
			<a href="javascript:write()" class="button" style="width: 70px"><span
				class="book icon"></span>下发数据</a>
			<a href="javascript:read()" class="button" style="width: 70px"><span
				class="cross icon"></span>读取数据</a>
			<a href="javascript:load1()" class="button" style="width: 70px"><span
				class="cross icon"></span>交通流时段划分</a>
			<a href="javascript:load2()" class="button" style="width: 70px"><span
				class="cross icon"></span>交通流</a>
				<a href="javascript:startSimulation()" class="button" style="width: 70px"><span
				class="cross icon"></span>开启路口仿真</a>
				<a href="javascript:stopSimulation()" class="button" style="width: 70px"><span
				class="cross icon"></span>停止路口仿真</a>
		</div>
		<div>
			<table id="tt" style="width: 300px;">
			</table>
			<a href="javascript:gettabledata()" class="button" style="width: 70px"><span
				class="book icon"></span>获取table数据</a>
			<a href="javascript:gettabelselectrowdata()" class="button" style="width: 70px"><span
				class="cross icon"></span>获取选择行数据</a>
				
				<table id="tt1" style="width: 600px;">
			</table>
		</div>
		<div>
			<table id="treett" style="width: 500px;">
			</table>	
			<a href="javascript:gettreeselectrowdata()" class="button" style="width: 70px"><span
				class="cross icon"></span>获取选择行数据</a>		
		</div>
		<div>
			<table id="tt2" style="width: 500px;">
			</table>			
		</div>
	</body>
	<!-- 可编辑列表 -->
	<script type="text/javascript">
	var lastIndex = 0;
	//定义下来列表数据
	var products = [
		    {productid:'FI-SW-01',name:'Koi'},
		    {productid:'K9-DL-01',name:'Dalmation'},
		    {productid:'RP-SN-01',name:'Rattlesnake'},
		    {productid:'RP-LI-02',name:'Iguana'},
		    {productid:'FL-DSH-01',name:'Manx'},
		    {productid:'FL-DLH-02',name:'Persian'},
		    {productid:'AV-CB-01',name:'Amazon Parrot'}
		];
	//处理下来列表数据	
    function productFormatter(value){
			for(var i=0; i<products.length; i++){
				if (products[i].productid == value) return products[i].name;
			}
			return value;
		}
	$(function() {
	

	})
	//获取整个table数据
	function gettabledata()
	{
	    var tdata = $('#tt').datagrid('getData');
	    var show="";
	    for(var i=0;i<tdata.rows.length;i++)
	    {
	        show+= tdata.rows[i].name+"------------------";
	    }
	    alert(show);
	}
	//获取选中行的数据
	function gettabelselectrowdata()
	{
	       var rows = $('#tt').datagrid('getSelections');
	      	var show="";
	  	 	 for(var i=0;i<rows.length;i++)
	   	 {
	        show += rows[i].name+"**************";
	   	 }	
	         alert(show);
	         BBB();
	}
	
	
	
</script>




</html>
