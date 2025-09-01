<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
    <title>通道设置</title>
    <meta http-equiv="pragma" content="no-cache" />
    <meta http-equiv="cache-control" content="no-cache" />
    <meta http-equiv="expires" content="0" />
    <meta http-equiv="keywords" content="keyword1,keyword2,keyword3" />
    <meta http-equiv="description" content="This is my page" />
    <style type="text/css">
    	#ISTD img{
    		width:20px;
    		height:20px;
    	}
    </style>
    <style type="text/css">
    .aReadOnly{
		display: inline-block;
		padding: 5px;
	    font-family:微软雅黑;
		font-size: 12px;
		color: #3C3C3D;
		text-shadow: 1px 1px 0 #FFFFFF;
		white-space: nowrap;
		overflow: visible;
		cursor: pointer;
		text-decoration: none;
		border: 1px solid #CACACA;
		-webkit-border-radius: 2px;
		-moz-border-radius: 2px;
		border-radius: 2px;
		outline: none;
		position: relative;
		zoom: 1;
		line-height: 1.11;
		display: inline;
		vertical-align: middle;
		width:70px;
		left:20px;
		background-color: #ECECEC;
    }
	.spanRead{
		display: inline-block;
		width: 14px;
		height: 14px;
		margin: auto 7px auto auto;
		position: relative;
		top: 0;
		top: 0px;
		background-image: url('../../../CSS/images/ReadSignal.png');
		background-repeat: no-repeat;
	}
	.spanWrite{
		display: inline-block;
		width: 14px;
		height: 14px;
		margin: auto 7px auto auto;
		position: relative;
		top: 0;
		top: 0px;
		background-image: url('../../../CSS/images/CallSend.png');
		background-repeat: no-repeat;
	}
	.spanSave{
		display: inline-block;
		width: 14px;
		height: 14px;
		margin: auto 7px auto auto;
		position: relative;
		top: 0;
		top: 0px;
		background-image: url('../../../CSS/images/css3buttons_icons.png');
		background-position: 0 0;
		background-repeat: no-repeat;
	}
	.spanClose{
		display: inline-block;
		width: 14px;
		height: 14px;
		margin: auto 7px auto auto;
		position: relative;
		top: 0;
		top: 0px;
		background-image: url('../../../CSS/images/css3buttons_icons.png');
		background-position: 0 -204px;
		background-repeat: no-repeat;
	}
    </style>
    
    <script type="text/javascript">
        function ableFormatter(value) {
            var s;
            if (value == '1') {
                s = '<img src="../../../Image/Enable32.png" style="width:24px;height:24px;"/>';
            }
            else {
                s = '<img src="../../../Image/Disable32_1.png" style="width:24px;height:24px;"/>';
            }
            return s;
        }
        
        var lastIndex = 0;
        var sigid;
        $(function () {
            sigid =<%=request.getParameter("SIGID")%>     
            var isreadonly =  <%=request.getParameter("READONLY")%>        
           
            if(isreadonly==null){          
            	aSave.style.display = "none";
            	aClose.style.display = "none";
            	aRead.style.display = "none";
            	aWrite.style.display = "none";
            	Separator.style.display = "none";       	
            	/*aSave.className="aReadOnly";
            	aClose.className="aReadOnly";
            	aRead.className="aReadOnly";
            	aWrite.className="aReadOnly"; 
            	 
            	spanSave.className="spanSave";
            	spanClose.className="spanClose";
            	spanRead.className="spanRead";
            	spanWrite.className="spanWrite";  */
            }
            SignalLightsload();

			LoadDataByDatabase();
        });
        var ISectiontype;
        
        function RefreshManBicycle(){
         /*  var nshow = 0;
           var eshow = 0;
           var sshow = 0;
           var wshow = 0;
        		
									
           switch(ISectiontype){
            	case "1": nshow = 1;eshow = 1;sshow = 1;wshow = 1;break;
            	case "2": nshow = 1;eshow = 1;sshow = 0;wshow = 1;break;
            	case "3": nshow = 0;eshow = 1;sshow = 1;wshow = 1;break;
            	case "4": nshow = 1;eshow = 0;sshow = 1;wshow = 1;break;
            	case "5": nshow = 1;eshow = 1;sshow = 0;wshow = 1;break;
            	case "6": nshow = 0;eshow = 1;sshow = 0;wshow = 1;break;
            	case "7": nshow = 1;eshow = 0;sshow = 1;wshow = 0;break;
            } 
          if (nshow = 1) {
	          $("#nfootman").show();
	          $("#nbicycle").show();
          }
           if (eshow = 1) {
	          $("#efootman").show();
	          $("#ebicycle").show();
          }
           if (sshow = 1) {
	          $("#sfootman").show();
	          $("#sbicycle").show();
          }
           if (wshow = 1) {
	          $("#wfootman").show();
	          $("#wbicycle").show();
          }*/
        
        }
        function LoadDataByDatabase(){
        	var params = {crossid:$("#crossid").val()}; 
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
		
	            var nroadcountin = 0;
	            var nroadcountout = 0;
	            var eroadcountin = 0;
	            var eroadcountout = 0;
	            var sroadcountin = 0;
	            var sroadcountout = 0;
	            var wroadcountin = 0;
	            var wroadcountout = 0;
	            
	            for(var i=0;i<data.rows.length;i++){
	            	if(data.rows[i].direction=="north"){
	            		if(data.rows[i].isin=="1"){
	            			nroadcountin = data.rows[i].northNum;
	            			
	            			/*for(var j=0;j<data.rows[i].channel.length;j++){
	            				if(data.rows[i].channel[j]==undefined)break;
                               	
								switch(data.rows[i].channel[j]){
									case "1": $("#nstraight").show(); break;
									case "2": $("#nleft").show(); break;
									case "3": $("#nright").show(); break;
									case "4": $("#nfootman").show(); break;
									case "5": $("#nbicycle").show(); break;									
									case "6": $("#ntrun").show(); break;
								}
                            }*/
	            		}else{
	            			nroadcountout = data.rows[i].northNum;
	            		}
	            	}
	            	if(data.rows[i].direction=="east"){
	            		if(data.rows[i].isin=="1"){
	            			eroadcountin = data.rows[i].eastNum;
	            			
	            			/*for(var j=0;j<data.rows[i].channel.length;j++){
	            				if(data.rows[i].channel[j]==undefined)break;
                               	
								switch(data.rows[i].channel[j]){
									case "1": $("#estraight").show(); break;
									case "2": $("#eleft").show(); break;
									case "3": $("#eright").show(); break;
									case "4": $("#efootman").show(); break;
									case "5": $("#ebicycle").show(); break;									
									case "6": $("#etrun").show(); break;
								}
                            }*/
	            		}else{
	            			eroadcountout = data.rows[i].eastNum;
	            			
	            		}
	            	}
	            	if(data.rows[i].direction=="south"){
	            		if(data.rows[i].isin=="1"){
	            			sroadcountin = data.rows[i].southNum;
	            			/*for(var j=0;j<data.rows[i].channel.length;j++){
	            				if(data.rows[i].channel[j]==undefined)break;
                               	
								switch(data.rows[i].channel[j]){
									case "1": $("#sstraight").show(); break;
									case "2": $("#sleft").show(); break;
									case "3": $("#sright").show(); break;	
									case "4": $("#sfootman").show(); break;
									case "5": $("#sbicycle").show(); break;								
									case "6": $("#strun").show(); break;
								}
                            }*/
	            		}else{
	            			sroadcountout = data.rows[i].southNum;	            			
	            		}
	            	}
	            	if(data.rows[i].direction=="west"){
	            		if(data.rows[i].isin=="1"){
	            			wroadcountin = data.rows[i].westNum;
	            			/*for(var j=0;j<data.rows[i].channel.length;j++){
	            				if(data.rows[i].channel[j]==undefined)break;
                               	
								switch(data.rows[i].channel[j]){
									case "1": $("#wstraight").show(); break;
									case "2": $("#wleft").show(); break;
									case "3": $("#wright").show(); break;
									case "4": $("#wfootman").show(); break;
									case "5": $("#wbicycle").show(); break;
									case "6": $("#wtrun").show(); break;
								}
                            }*/
	            		}else{
	            			wroadcountout = data.rows[i].westNum;	            			
	            		}
	            	}
	            }	  
	            //单独刷新行人和非机动车
	            RefreshManBicycle();          
	            
	            if((nroadcountin==0)&&(nroadcountout==0)){
	            	$("#NorthTD").html("");
	            	$("#toptd4").html("");
	            }
	            if((eroadcountin==0)&&(eroadcountout==0)){
	            	$("#EastTD").html("");
	            	$("#righttd4").html("");
	            }
	            if((sroadcountin==0)&&(sroadcountout==0)){
	            	$("#SouthTD").html("");
	            	$("#bottomtd4").html("");
	            }
	            if((wroadcountin==0)&&(wroadcountout==0)){
	            	$("#WestTD").html("");
	            	$("#lefttd4").html("");
	            }	              
	           
	            PaintRoad(nroadcountin,nroadcountout, eroadcountin, eroadcountout,sroadcountin,sroadcountout, wroadcountin,wroadcountout, ISectiontype, urlPrefix);	
		    });
        }
        
        function SignalRead() {
            var postPbjects;
            var rows = $("#channel_tt").datagrid("getRows");
            postPbjects = '{ "signallithts":' + '['
            for (var i = 0; i < rows.length; i++) {
             	if (i> 0){
			       postPbjects += ',';
			    }
                postPbjects += '{"itemid": "' + rows[i].itemid + '", "code": "' + rows[i].code
				+ '","seq": "' + rows[i].seq + '", "lights":"' + rows[i].lights + '", "direction":"' + rows[i].direction
				+ '" ,"haswrite":"' + rows[i].haswrite + '", "available":"' + rows[i].available + '"}';
            }
            postPbjects += ']' + '}';
            
            var url = 'communication!LoadLights.action?SIGID=' + sigid;
            var params = {
                jsonObjects: postPbjects
            };
            $.post(url, params,function (data) {
                $('#channel_tt').datagrid("loadData", data);
				var result = (data.rows.length>0 ?"读取信号机成功":"读取信号机失败");
				alert(result);
            });
        }
        
		function signalwrite(){
		//通道配置写入/
 			var url = 'communication!WriteLights.action?SIGID='+sigid ; 			
 			
 			var postPbjects;
            var rows = $("#channel_tt").datagrid("getRows");
            postPbjects = '{ "signallithts":' + '['
            for (var i = 0; i < rows.length; i++) {
            	
            	if(i>0){
            		postPbjects += ',';
            	}
            	
                postPbjects += '{"itemid": "' + rows[i].itemid + '", "code": "' + rows[i].code
				+ '","seq": "' + rows[i].seq + '", "lights":"' + rows[i].lights + '", "direction":"' + rows[i].direction
				+ '" ,"haswrite":"' + rows[i].haswrite + '", "available":"' + rows[i].available + '"}';
            }  
            
            postPbjects += ']' + '}';          
            
            var params = {
            	jsonObjects : postPbjects
            };

            $.post(url, params,function(data){            	
				var result = (data.success=="ok"?"写入信号机成功":"写入信号机失败");
				alert(result);
            });
		}
		
        function SignalLightssubmit() {
            
            var postPbjects;
            var rows = $("#channel_tt").datagrid("getRows");
            postPbjects = '{ "signallithts":' + '['
            for (var i = 0; i < rows.length; i++) {
                postPbjects += '{"itemid": "' + rows[i].itemid + '", "code": "' + rows[i].code
		+ '","seq": "' + rows[i].seq + '", "lights":"' + rows[i].lights + '", "direction":"' + rows[i].direction
		+ '" ,"haswrite":"' + rows[i].haswrite + '", "available":"' + rows[i].available + '"},';
            }
            postPbjects += ']' + '}';
            
            var url = 'signallights!Update.action?SIGID=' + sigid;
            var params = {
                jsonObjects: postPbjects
            };
            $.post(url, params);

			CloseWin();
        }
	
        function SignalLightsload() {
            var url = 'signallights!LoadJsonList.action?SIGID=' + sigid;
            
            $.post(url, function (data) {
                $('#channel_tt').datagrid(
			{
			    width: 350,
			    fitColumns: false,
			    rownumbers: false,
			    singleSelect: true,
			    columns: [[{
			        field: 'itemid',
			        title: 'ID',
			        hidden: true
			    }, {
			        field: 'seq',
			        hidden: true
			    }, {
			        field: 'haswrite',
			        hidden: true
			    }, {
			        field: 'code',
			        title: '通道号',
			        width: 60
			    }, {
			        field: 'direction',
			        title: '方向',
			        width: 100,
			        formatter:function (val,row)
					{
						if(val==1) { return '<span>北</span>'; }
						if(val==2) { return '<span>东北</span>';}
						if(val==4) { return '<span>东</span>';}
						if(val==5) { return '<span>东南</span>';}
						if(val==7) { return '<span>南</span>';}
						if(val==8) { return '<span>西南</span>'; }
						if(val=='A') { return '<span>西</span>';}
						if(val=='B') { return '<span>西北</span>';}
					  
					  return '';
					}/*,
			        editor: {
			            type: 'combobox',
			            options: {
			                valueField: 'directionid',
			                textField: 'name',
			                data: directions
			            }
			        }*/
			    }, {
			        field: 'lights',
			        title: '放行',
			        width: 100,
			        formatter: productFormatter1/*,
			        editor: {
			            type: 'combobox',
			            options: {
			                valueField: 'lightsid',
			                textField: 'name',
			                data: lightss
			            }
			        }*/
			    }, {
			        field: 'available',
			        title: '激活',
			        align: 'center',
			        width: 60,
			        formatter: ableFormatter
			        //,editor: {
			        //    type: 'checkbox',
			        //    options: {
			        //        on: '1',
			        //        off: '0'
			        //    }
			        //}
			    }
				]],
			    onClickRow: function (rowIndex,rowData) {
	
			        $('#channel_tt').datagrid('endEdit',
							lastIndex);
			        $('#channel_tt').datagrid('beginEdit',
							rowIndex);
			        lastIndex = rowIndex;

			        var _rowdatas = rowData["itemid"]
							+ ","
							+ rowData["code"]
							+ ","
							+ rowData["seq"]
							+ ","
							+ rowData["lights"]
							+ ","
							+ rowData["direction"]
							+ ","
							+ rowData["haswrite"]
							+ ","
							+ rowData["available"];

			        document.getElementById("selectrowvalue").value = _rowdatas;
							
					document.getElementById("HasSelectRow").value = rowIndex;
					
					ShowLights(rowData["direction"],rowData["lights"]);
			    }
			});

                $('#channel_tt').datagrid("loadData", data);

            });
        }

        function SetList(dir, lig) {
            $('#channel_tt').datagrid('getRows')[lastIndex]['direction']=dir;
            $('#channel_tt').datagrid('getRows')[lastIndex]['lights']=lig;
            $('#channel_tt').datagrid('getRows')[lastIndex]['available']="1";
            $('#channel_tt').datagrid('refreshRow', lastIndex);
        }        
        
       	var beforeimgid = "";
		function SetLights(obj){	
		    return;//2013-1-9 改为不允许设置通道	
			if(document.getElementById("HasSelectRow").value==""){
				alert("请选择通道！");
				return;
			}
			
			if(beforeimgid!=""){
				var beforeimg  = document.getElementById(beforeimgid);
				var beforeurl = beforeimg.src.substring(beforeimg.src.indexOf('Image'),beforeimg.src.lastIndexOf('_'));
				beforeimg.src="../../../"+beforeurl+"_gray.png";
			}
					
			var imgurl = obj.src.substring(obj.src.indexOf('Image'),obj.src.lastIndexOf('_'));
			
			if(obj.src.substring(obj.src.lastIndexOf('_')+1,obj.src.lastIndexOf('.'))=="gray")
			{
				obj.src="../../../"+imgurl+"_green.png";
			}else{
				obj.src="../../../"+imgurl+"_gray.png";
			}		
			
			var dir = imgurl.split('/')[imgurl.split('/').length-1].split('_')[0];
			var lig = imgurl.split('/')[imgurl.split('/').length-1].split('_')[1];
			
			
			var dirval = "";
			switch(dir){
				case "north":dirval="1"; break;
				case "east":dirval="4"; break;
				case "south":dirval="7"; break;
				case "west":dirval="A"; break;
			}
			var ligval = "";
			switch(lig){
				case "straight":ligval="1"; break;
				case "left":ligval="2"; break;
				case "right":ligval="3"; break;
				case "footman":ligval="4"; break;
				case "bicycle":ligval="5"; break;
				case "trun":ligval="6"; break;
			}
			
			SetList(dirval,ligval);
			
			beforeimgid = obj.id;
		}
		
		var imgobj;
		function findimgobject(direction, light){	
		//北
		    if (direction =='1'){
		       switch (light){
		           case '1': imgobj= document.getElementById("nstraight");
		            break;
		           case '2': imgobj= document.getElementById("nleft");
		            break; 
		           case '3': imgobj= document.getElementById("nright");
		            break;
		           case '4': imgobj= document.getElementById("nfootman");
		            break;
		           case '5': imgobj= document.getElementById("nbicycle");
		            break;
		           case '6': imgobj= document.getElementById("ntrun");
		            break;    
		       }
		    }
		//东
		    if (direction =='4'){
		        switch (light){
		           case '1': imgobj= document.getElementById("estraight");
		            break;
		           case '2': imgobj= document.getElementById("eleft");
		            break; 
		           case '3': imgobj= document.getElementById("eright");
		            break;
		           case '4': imgobj= document.getElementById("efootman");
		            break;
		           case '5': imgobj= document.getElementById("ebicycle");
		            break;
		           case '6': imgobj= document.getElementById("etrun");
		            break;    
		       }
		    }
	    //南
		    if (direction =='7'){
		        switch (light){
		           case '1': imgobj= document.getElementById("sstraight");
		            break;
		           case '2': imgobj= document.getElementById("sleft");
		            break; 
		           case '3': imgobj= document.getElementById("sright");
		            break;
		           case '4': imgobj= document.getElementById("sfootman");
		            break;
		           case '5': imgobj= document.getElementById("sbicycle");
		            break;
		           case '6': imgobj= document.getElementById("strun");
		            break;    
		       }
		    }
		 //西
		    if (direction =='A'){
		        switch (light){
		           case '1': imgobj= document.getElementById("wstraight");
		            break;
		           case '2': imgobj= document.getElementById("wleft");
		            break; 
		           case '3': imgobj= document.getElementById("wright");
		            break;
		           case '4': imgobj= document.getElementById("wfootman");
		            break;
		           case '5': imgobj= document.getElementById("wbicycle");
		            break;
		           case '6': imgobj= document.getElementById("wtrun");
		            break;    
		       }
		    }        
		}
		
		function ShowLights(direction, light){			
			//因为只能选择一个通道，所以需要清除以前选择的通道		
		
			if(beforeimgid!=""){
				var beforeimg  = document.getElementById(beforeimgid);
				var beforeurl = beforeimg.src.substring(beforeimg.src.indexOf('Image'),beforeimg.src.lastIndexOf('_'));
					
				beforeimg.src="../../../"+beforeurl+"_gray.png";
			}
				
			if(direction!=""&&light!=""){
				findimgobject(direction, light);
				var obj = imgobj;	
				var imgurl = obj.src.substring(obj.src.indexOf('Image'),obj.src.lastIndexOf('_'));
				
				if(obj.src.substring(obj.src.lastIndexOf('_')+1,obj.src.lastIndexOf('.'))=="gray")
				{
					obj.src="../../../"+imgurl+"_green.png";
				}else{
					obj.src="../../../"+imgurl+"_gray.png";
				}		
			
				beforeimgid = obj.id;
			}
		}
        
        var directions = [{
            directionid: '1',
            name: '北'
        }, {
            directionid: '2',
            name: '东北'
        }, {
            directionid: '4',
            name: '东'
        }, {
            directionid: '5',
            name: '东南'
        }, {
            directionid: '7',
            name: '南'
        }, {
            directionid: '8',
            name: '西南'
        }, {
            directionid: 'A',
            name: '西'
        }, {
            directionid: 'B',
            name: '西北'
        }, ];

        function productFormatter(value) {
            for (var i = 0; i < directions.length; i++) {
                if (directions[i].directionid == value)
                    return directions[i].name;
            }
            return value;
        }

        var lightss = [{
            lightsid: '1',
            name: '直行'
        }, {
            lightsid: '2',
            name: '左转'
        }, {
            lightsid: '3',
            name: '右转'
        }, {
            lightsid: '4',
            name: '行人'
        }, {
            lightsid: '5',
            name: '非机动车'
        }, {
            lightsid: '6',
            name: '掉头'
        }];
        
        function productFormatter1(value) {
            for (var i = 0; i < lightss.length; i++) {
                if (lightss[i].lightsid == value)
                    return lightss[i].name;
            }
            return value;
        }      

        function PaintRoad(nroadcountin,nroadcountout, eroadcountin, eroadcountout,
        sroadcountin,sroadcountout, wroadcountin,wroadcountout, ISectiontype, urlPrefix){

            var vendhtml = "</tr></table>";
            var aendhtml = "</table>";
            // top
            if ((ISectiontype == "3")||(ISectiontype == "7")) {
                document.getElementById("topCenterTD").innerHTML = "<div style='width:180px;height:90px;'>&nbsp;</div>";                              
            }else{
            	var tchtml = "<table id=\"toptable\" style=\"height:90px;width:180px;border-collapse: collapse;\" cellpadding=\"0\" " +
                "align=\"center\" cellspacing=\"0\" border=\"0\"><tr>";
                
                var tdwidth = "width:"+ (180/(nroadcountin+nroadcountout))+"px;";

                var borderright = "border-right:2px solid White;";
                for (var i = 0; i < nroadcountin; i++) {    
                		if(i==(nroadcountin-1))borderright="border-right:2px solid yellow;";  
                     	tchtml = tchtml
						+ "<td style=\"border-bottom:2px solid White;"+borderright+tdwidth+"\">&nbsp;</td>";
				}
				
                for (var i = 0; i < nroadcountout; i++) { 
                		borderright="border-right:2px solid White;"       
                		if(i==(nroadcountout-1))borderright="border-right:none;"; 		                			
                        tchtml = tchtml
						+ "<td style=\""+borderright+tdwidth+"\">&nbsp;</td>";     
                }

                document.getElementById("topCenterTD").innerHTML = tchtml + vendhtml;  
            } 

            // bottom
            if ((ISectiontype == "2")||(ISectiontype == "7")) {
            	document.getElementById("bottomCenterTD").innerHTML = "<div style='width:180px;height:90px;'>&nbsp;</div>";           
            }else{
            	var tbhtml = "<table id=\"bottomtable\" style=\"height:90px;width:180px;border-collapse: collapse;\" " +
                "align=\"center\" cellpadding=\"0\" cellspacing=\"0\" border=\"0\"><tr>";

                var tdwidth = "width:"+ (180/(sroadcountin+sroadcountout))+"px;";

                var borderright = "border-right:2px solid White;";     
                for (var i = 0; i < sroadcountout; i++) {                
                		if(i==(sroadcountout-1)) borderright="border-right:2px solid yellow;"; 
                     	tbhtml = tbhtml
						+ "<td style=\""+borderright+tdwidth+"\">&nbsp;</td>";					
                }
                for (var i = 0; i < sroadcountin; i++) {    
                		borderright="border-right:2px solid White;"
                		if(i==(sroadcountin-1))borderright="border-right:none;"; 		                			
                        tbhtml = tbhtml
						+ "<td style=\"border-top:2px solid White;"+borderright+tdwidth+"\">&nbsp;</td>";             
                }     
                
                document.getElementById("bottomCenterTD").innerHTML = tbhtml + vendhtml; 
            }
            
            // left
            if ((ISectiontype == "5")||(ISectiontype == "6")) {
            	document.getElementById("centerLeftTD").innerHTML = "<div style='width:90px;height:180px;'>&nbsp;</div>";             
            }else{
            	var clhtml = "<table id=\"lefttable\" style=\"width:90px;height:180px;border-collapse: collapse;\" cellpadding=\"0\" cellspacing=\"0\" border=\"0\">";                 
                var tdheight = "height:"+ (180/(wroadcountin+wroadcountout))+"px;";          
                      
                var borderright = "border-bottom:2px solid White;";
                
                 for (var i = 0; i < wroadcountout; i++) {  
                		if(i==(wroadcountout-1)) borderright="border-bottom:2px solid yellow;"; 
                     	clhtml = clhtml
						+ "<tr><td style=\""+borderright+tdheight+"\">&nbsp;</td></tr>";
                }
                for (var i = 0; i < wroadcountin; i++) {  
                		borderright="border-bottom:2px solid White;"
                		if(i==(wroadcountin-1))borderright="border-bottom:none;"; 	                			
                        clhtml = clhtml
						+ "<tr><td style=\"border-right:2px solid White;"+borderright+tdheight+"\">&nbsp;</td></tr>";      
                }
                document.getElementById("centerLeftTD").innerHTML = clhtml + aendhtml;   
            } 

            // reight
            if ((ISectiontype == "4")||(ISectiontype == "6")) {
            	document.getElementById("centerRightTD").innerHTML = "<div style='width:90px;height:180px;'>&nbsp;</div>";
            }else{
            	var crhtml = "<table id=\"righttable\" style=\"width:90px;height:180px;border-collapse: collapse;\" cellpadding=\"0\" cellspacing=\"0\" border=\"0\">";
                
                var tdheight = "height:"+ (180/(eroadcountin+eroadcountout))+"px;";        

				var borderright = "border-bottom:2px solid White;";

                 for (var i = 0; i < eroadcountin; i++) {               
                		if(i==(eroadcountin-1))	borderright="border-bottom:2px solid yellow;";
                     	crhtml = crhtml
						+ "<tr><td style=\"border-left:2px solid White;"+borderright+tdheight+"\">&nbsp;</td></tr>";
                }
                for (var i = 0; i < eroadcountout; i++) {     	
                		borderright="border-bottom:2px solid White;"                
                		if(i==(eroadcountout-1)) borderright="border-bottom:none;"; 	                			
                        crhtml = crhtml
						+ "<tr><td style=\""+borderright+tdheight+"\">&nbsp;</td></tr>";     
                }
                
                document.getElementById("centerRightTD").innerHTML = crhtml + aendhtml;
            }
		}
    </script>
</head>
<body>
    <table cellpadding="0" cellspacing="0" border="0" width="100%">
        <tr>
            <td class="emptyRowHeight">
            </td>
        </tr>
        <tr>
            <td style="width: 6px; font-size: 1px;">
            </td>
            <td valign="top">
                <div style="margin: 0; padding: 0; width: 350px;">
                    <table id="channel_tt" style="margin: 0; padding: 0; height: 400px">
                    </table>
                </div>
            </td>
            <td valign="top" align="center">
                <table id="ISTD" cellpadding="0" cellspacing="0" border="0" align="center" style="width: 400px;
                    height: 400px;">
                    <tr>
                        <td>
                        </td>
                        <td id="topCenterTD" align="left" valign="top">
                        </td>
                        <td>
                        </td>
                    </tr>
                    <tr>
                        <td id="centerLeftTD" align="right" valign="middle">
                        </td>
                        <td id="centercenterTD">
                            <table cellpadding="0" cellspacing="0" border="0">
                                <tr>
                                    <td>
                                    </td>
                                    <td id="toptd4" height="21px" align="center" valign="middle">
                                        <img id="nfootman" onclick="SetLights(this)" alt="" src="../../../Image/lights/north_footman_gray.png"
                                            style="cursor: pointer; display: block;" />
                                    </td>
                                    <td>
                                    </td>
                                </tr>
                                <tr>
                                    <td id="lefttd4" width="21px" align="center" valign="middle">
                                        <img id="wfootman" onclick="SetLights(this)" alt="" src="../../../Image/lights/west_footman_gray.png"
                                            style="cursor: pointer; display: block;" />
                                    </td>
                                    <td style="width: 180px; height: 180px;" valign="top">
                                        <table class="PhaseTable" border="0" cellpadding="0" cellspacing="0" style="width: 100%;
                                            height: 180px;">
                                            <tr>
                                            	<td valign="top" align="left">
                                                <div id="NorthTD" style="height:35px;" align="center">
                                                    <div style="width:100px;" align="center">
                                                    <img id="nbicycle" onclick="SetLights(this)" alt="" src="../../../Image/lights/north_bicycle_gray.png"
                                                        style="cursor: pointer; display: block;float:left;" />
                                                    <img id="nright" onclick="SetLights(this)" alt="" src="../../../Image/lights/north_right_gray.png"
                                                        style="cursor: pointer; display: block;float:left;" />
                                                    <img id="nstraight" onclick="SetLights(this)" alt="" src="../../../Image/lights/north_straight_gray.png"
                                                        style="cursor: pointer; display: block;float:left;" />
                                                    <img id="nleft" onclick="SetLights(this)" alt="" src="../../../Image/lights/north_left_gray.png"
                                                        style="cursor: pointer; display: block;float:left;" />
                                                    <img id="ntrun" onclick="SetLights(this)" alt="" src="../../../Image/lights/north_trun_gray.png"
                                                        style="cursor: pointer; display: block;" />
                                                    </div>
                                                </div>
                                                <div id="WestTD" style="width:20px;float:left;">
                                                    <img id="wtrun" onclick="SetLights(this)" alt="" src="../../../Image/lights/west_trun_gray.png"
                                                        style="cursor: pointer; display: block;" />
                                                    <div>
                                                    </div>
                                                    <img id="wleft" onclick="SetLights(this)" alt="" src="../../../Image/lights/west_left_gray.png"
                                                        style="cursor: pointer; display: block;" />
                                                    <div>
                                                    </div>
                                                    <img id="wstraight" onclick="SetLights(this)" alt="" src="../../../Image/lights/west_straight_gray.png"
                                                        style="cursor: pointer; display: block;" />
                                                    <div>
                                                    </div>
                                                    <img id="wright" onclick="SetLights(this)" alt="" src="../../../Image/lights/west_right_gray.png"
                                                        style="cursor: pointer; display: block;" />
                                                    <div>
                                                    </div>
                                                    <img id="wbicycle" onclick="SetLights(this)" alt="" src="../../../Image/lights/west_bicycle_gray.png"
                                                        style="cursor: pointer; display: block;" />
                                                </div>
                                                <div id="EastTD" style="width:20px;float:right;">
                                                    <img id="ebicycle" onclick="SetLights(this)" alt="" src="../../../Image/lights/east_bicycle_gray.png"
                                                        style="cursor: pointer; display: block;" />
                                                    <div>
                                                    </div>
                                                    <img id="eright" onclick="SetLights(this)" alt="" src="../../../Image/lights/east_right_gray.png"
                                                        style="cursor: pointer; display: block;" />
                                                    <div>
                                                    </div>
                                                    <img id="estraight" onclick="SetLights(this)" alt="" src="../../../Image/lights/east_straight_gray.png"
                                                        style="cursor: pointer; display: block;" />
                                                    <div>
                                                    </div>
                                                    <img id="eleft" onclick="SetLights(this)" alt="" src="../../../Image/lights/east_left_gray.png"
                                                        style="cursor: pointer; display: block;" />
                                                    <div>
                                                    </div>
                                                    <img id="etrun" onclick="SetLights(this)" alt="" src="../../../Image/lights/east_trun_gray.png"
                                                        style="cursor: pointer; display: block;" />
                                                </div>
                                                <div style="height:124px;">&nbsp;</div>
                                                <div id="SouthTD" style="height:20px;" align="center">
                                                    <div style="width:100px;" align="center">
                                                    <img id="strun" onclick="SetLights(this)" alt="" src="../../../Image/lights/south_trun_gray.png"
                                                        style="cursor: pointer; display: block;float:left;" />
                                                    <img id="sleft" onclick="SetLights(this)" alt="" src="../../../Image/lights/south_left_gray.png"
                                                        style="cursor: pointer; display: block;float:left;" />
                                                    <img id="sstraight" onclick="SetLights(this)" alt="" src="../../../Image/lights/south_straight_gray.png"
                                                        style="cursor: pointer; display: block;float:left;" />
                                                    <img id="sright" onclick="SetLights(this)" alt="" src="../../../Image/lights/south_right_gray.png"
                                                        style="cursor: pointer; display: block;float:left;" />
                                                    <img id="sbicycle" onclick="SetLights(this)" alt="" src="../../../Image/lights/south_bicycle_gray.png"
                                                        style="cursor: pointer; display: block;" />
                                                    </div>
                                                </div>
                                                </td>
                                            </tr>
                                        </table>
                                    </td>
                                    <td id="righttd4" width="21px" align="center" valign="middle">
                                        <img id="efootman" onclick="SetLights(this)" alt="" src="../../../Image/lights/east_footman_gray.png"
                                            style="cursor: pointer; display: block;" />
                                    </td>
                                </tr>
                                <tr>
                                    <td>
                                    </td>
                                    <td id="bottomtd4" height="21px" align="center" valign="middle">
                                        <img id="sfootman" onclick="SetLights(this)" alt="" src="../../../Image/lights/south_footman_gray.png"
                                            style="cursor: pointer; display: block;" />
                                    </td>
                                    <td>
                                    </td>
                                </tr>
                            </table>
                        </td>
                        <td id="centerRightTD" align="left" valign="middle">
                        </td>
                    </tr>
                    <tr>
                        <td>
                        </td>
                        <td id="bottomCenterTD" align="center" valign="top">
                        </td>
                        <td>
                        </td>
                    </tr>
                </table>
                <input id="hidselecttd" type="hidden" />
            </td>
            <td style="width: 6px; font-size: 1px;">
            </td>
        </tr>
    </table>
    <div class="bottomButton">
        <div style="float: left;">
            <a id="aSave" href="javascript:SignalLightssubmit()" class="button" style="width: 70px;"><span
                id="spanSave" class="book icon"></span>保&nbsp;&nbsp;存</a> 
            <a id="aClose" href="javascript:CloseWin()" class="button"
                    style="width: 70px;"><span id="spanClose" class="cross icon"></span>取&nbsp;&nbsp;消</a>
        </div>
        <div id="Separator" style="float: left;padding-left:25px;">
					<img src="../../../Image/groupLine.png" alt=""/>
				</div>
        <div style="float: left;margin-left:-15px">
            <a id="aRead" href="javascript:SignalRead()" class="button" style="width: 70px;"><span id="spanRead" class="ReadSignal icon">
            </span>读&nbsp;&nbsp;取</a>
            <a id="aWrite" href="javascript:signalwrite()" class="button" style="width: 70px;"><span id="spanWrite" class="CallSend icon">
            </span>下&nbsp;&nbsp;发</a>
        </div>
    </div>
    <input type="hidden" id="selectrowvalue" />
    <input type="hidden" id="HasSelectRow" />
    
</body>
</html>

