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
    <title>冲突规则表</title>
    <meta http-equiv="pragma" content="no-cache" />
    <meta http-equiv="cache-control" content="no-cache" />
    <meta http-equiv="expires" content="0" />
    <meta http-equiv="keywords" content="keyword1,keyword2,keyword3" />
    <meta http-equiv="description" content="This is my page" />
    <!-- 
		<script type="text/javascript"
			src="../../../jeasyui/jquery-1.7.2.min.js"></script> 
    <script type="text/javascript" src="../../../jeasyui/jquery.easyui.min.js"></script>-->
    <script type="text/javascript">
	function setDisplay(obj) {	
		$(obj).toggleClass("tdDelPic");
	}
	function GetDirection(value) {
		var ret="";
	 	var strValue=String(value);
	 	switch(strValue)
	 	{
	 		case "1":ret="北";
	 		break;
	 		case "2":ret="东北";
	 		break;
	 		case "3":ret="东偏北";
	 		break;
	 		case "4":ret="东";
	 		break;
	 		case "5":ret="东南";
	 		break;
	 		case "6":ret="南偏东";
	 		break;
	 		case "7":ret="南";
	 		break;
	 		case "8":ret="南西";
	 		break;
	 		case "9":ret="西偏南";
	 		break;
	 		case "A":ret="西";
	 		break;
	 		case "B":ret="西北";
	 		break;
	 		case "C":ret="北偏西";
	 		break;
	 	}
	 	return ret;
	}
	
	function GetLights(direction,lights) {
		var ret="";		
	 	var strDir=String(direction);
	 	var strValue=String(lights);
	 	if(strDir=="1"){//北 
		 	switch(strValue){
		 		case "1":ret="../../../Image/direction/direction_north_straight_green.png";//2
		 		break;
		 		case "2":ret="../../../Image/direction/direction_north_left_green.png";//3
		 		break;
		 		case "3":ret="../../../Image/direction/direction_north_right_green.png";//1
		 		break;
		 		case "4":ret="../../../Image/direction/direction_east_footman_green.png";//人 
		 		break;
		 		case "5":ret="../../../Image/direction/direction_north_non-motorized_green.png";//非机动车 
		 		break;
		 		case "6":ret="../../../Image/direction/direction_north_turn_green.png";//4
		 		break;
		 		case "7":ret="../../../Image/direction/direction_north_straight_green.png";//2
		 		break;
		 		case "8":ret="../../../Image/direction/direction_north_straight_green.png";//2
		 		break; 
		 	} 
	 	}
		 else if(strDir=="7"){//南 
		 	switch(strValue){
		 		case "1":ret="../../../Image/direction/direction_south_straight_green.png";//10
		 		break;
		 		case "2":ret="../../../Image/direction/direction_south_left_green.png";//11
		 		break;
		 		case "3":ret="../../../Image/direction/direction_south_right_green.png";//9
		 		break;
		 		case "4":ret="../../../Image/direction/direction_west_footman_green.png";//人
		 		break;
		 		case "5":ret="../../../Image/direction/direction_south_non-motorized_green.png";//非机动车 
		 		break;
		 		case "6":ret="../../../Image/direction/direction_south_turn_green.png";//12
		 		break;
		 		case "7":ret="../../../Image/direction/direction_south_straight_green.png";//10
		 		break;
		 		case "8":ret="../../../Image/direction/direction_south_straight_green.png";//10
		 		break; 
		 	} 
		}
		 else if(strDir=="A"){//西 
		 	switch(strValue){
		 		case "1":ret="../../../Image/direction/direction_west_straight_green.png";//14
		 		break;
		 		case "2":ret="../../../Image/direction/direction_west_left_green.png";//15
		 		break;
		 		case "3":ret="../../../Image/direction/direction_west_right_green.png";//13
		 		break;
		 		case "4":ret="../../../Image/direction/direction_south_footman_green.png";//人
		 		break;
		 		case "5":ret="../../../Image/direction/direction_west_non-motorized_green.png";//非机动车 
		 		break;
		 		case "6":ret="../../../Image/direction/direction_west_turn_green.png";//16
		 		break;
		 		case "7":ret="../../../Image/direction/direction_west_straight_green.png";//14
		 		break;
		 		case "8":ret="../../../Image/direction/direction_west_straight_green.png";//14
		 		break; 
		 	}
		 } 
		 else if(strDir=="4"){ //东 
		 	switch(strValue){
		 		case "1":ret="../../../Image/direction/direction_east_straight_green.png";//6
		 		break;
		 		case "2":ret="../../../Image/direction/direction_east_left_green.png";//7
		 		break;
		 		case "3":ret="../../../Image/direction/direction_east_right_green.png";//4
		 		break;
		 		case "4":ret="../../../Image/direction/direction_north_footman_green.png";//人
		 		break;
		 		case "5":ret="../../../Image/direction/direction_east_non-motorized_green.png";//非机动车 
		 		break;
		 		case "6":ret="../../../Image/direction/direction_east_turn_green.png";//8
		 		break;
		 		case "7":ret="../../../Image/direction/direction_east_straight_green.png";//6
		 		break;
		 		case "8":ret="../../../Image/direction/direction_east_straight_green.png";//6
		 		break; 
		 	} 
	 	}
	 	return ret;
	}

	var sigid;
	$(function() {
		sigid = <%=request.getParameter("SIGID")%>
		//加载 Lights
		SignalLightsload();
		var listHeight=$(document).height()-295;
		document.getElementById("divAll").style.height = listHeight+"px";
	});
	
	var TRTDIndex1 = 1;
	var TRTDIndex2 = 1;
	function SignalLightsload() {
		var url = 'signallights!LoadJsonList.action?SIGID=' + sigid;
		$.post(url, function(data) {  
		//alert(JSON.stringify(data)); 
            var tbrowindex = 1;
            tbrowcount = 0;
            var tbhtml = "";
            var topdir = ' <tr style="display: none;"><th></th><th></th><th></th><th>方向</th>';              
            var topdir2 ="";
            var topth = '<tr style="display: none;"><th></th><th></th><th></th><th></th>';
            var topth2 = "";
            var toptextth = '<tr><th style="display: none;"></th><th style="display: none;"></th>'+
                            '<th style="width: 40px;">方向</th>'+
                            '<th style="width: 40px;">通道</th>';
            var toptextth2 ="";
            $.each(data.rows, function(i) {
                 //code = data.rows[i].code; 
				 lights = data.rows[i].lights;
				 available = data.rows[i].available;
				 direction = data.rows[i].direction;
				 if (available=="1"){
				  	 topdir2 = topdir2+ ' <th id="dir'+TRTDIndex1+'" >'+direction+'</th>';                 	 
                     topth2 = topth2 + '<th id="row'+TRTDIndex1+'" class="thwidth">'+lights+'</th>';
                     toptextth2 = toptextth2 + '<th id="row'+TRTDIndex1+'text" class="thwidth">'+
                     						'<img src="'+GetLights(direction,lights)+'" alt="" /></th>';
                     tbrowcount = tbrowcount +1;
				 }
				 else{
				  	 topdir2 = topdir2+ ' <th style="display: none;" id="dir'+TRTDIndex1+'" >'+direction+'</th>';                 	 
                     topth2 = topth2 + '<th style="display: none;" id="row'+TRTDIndex1+'" class="thwidth">'+lights+'</th>';
                     toptextth2 = toptextth2 + '<th style="display: none;" id="row'+TRTDIndex1+'text" class="thwidth">'+
                     						'<img src="'+GetLights(direction,lights)+'" alt="" /></th>';
                     tbrowcount = tbrowcount +1;				 
				 }				
               TRTDIndex1++;
            });
            tbhtml = tbhtml + topdir + topdir2 + "</tr>" + topth + topth2 + "</tr>" + toptextth + toptextth2 + "</tr>" ;
			$.each(data.rows, function(i) {			
				//code = data.rows[i].code; 
				lights = data.rows[i].lights;
				direction = data.rows[i].direction;
				available = data.rows[i].available;
				//if(lights!=""){
				if (available=="1"){
				                                    
                    tbhtml =  tbhtml + '<tr id="TR'+TRTDIndex2+'"><td style="display: none;">'+
						            '<input id="'+TRTDIndex2+'" style="border: none;" value="'+direction+'" type="text" size="3" readOnly />'+
					                '</td><th id="col'+TRTDIndex2+'" style="display: none;">'+lights+'</th><td>'+
						            '<input id="'+TRTDIndex2+'text" style="border: none;text-align:center;" value="'+GetDirection(direction)+'" type="text" size="3" readOnly />'+
					                '</td><th id="col'+TRTDIndex2+'text"><img src="'+GetLights(direction,lights)+'" alt="" /></th>';
					var tdnum = 0;
					
					$.each(data.rows, function(k){
					    var inavailable = data.rows[k].available;
					    if (inavailable =='1'){
						    if (k< tbrowindex){    
	                    		tdnum = k +1;                                    
						    	tbhtml = tbhtml + '<td id="TR'+TRTDIndex2+'TD'+tdnum+'" class="tdNoDel"></td>';
		                    }else{
		                        tdnum = k+ 1;  
		                    	tbhtml = tbhtml + '<td id="TR'+TRTDIndex2+'TD'+ tdnum +
		                                        '" class="tdDel" onclick=setDisplay(this);>'+                                        
		                                        '</td>';  
		                    }
					    }else{
						    if (k< tbrowindex){    
	                    		tdnum = k +1;                                    
						    	tbhtml = tbhtml + '<td  style="display: none;" id="TR'+TRTDIndex2+'TD'+tdnum+'" class="tdNoDel"></td>';
		                    }else{
		                        tdnum = k+ 1;  
		                    	tbhtml = tbhtml + '<td  style="display: none;" id="TR'+TRTDIndex2+'TD'+ (tdnum) +
		                                        '" class="tdDel" onclick=setDisplay(this);>'+                                        
		                                        '</td>';  
		                    }
					    }	
					});
					
                                                           			                    
				    tbhtml = tbhtml +"</tr>";
				}else{
				                                    
                    tbhtml =  tbhtml + '<tr  style="display: none;" id="TR'+TRTDIndex2+'"><td style="display: none;">'+
						            '<input id="'+TRTDIndex2+'" style="border: none;" value="'+direction+'" type="text" size="3" readOnly />'+
					                '</td><th id="col'+TRTDIndex2+'" style="display: none;">'+lights+'</th><td>'+
						            '<input id="'+TRTDIndex2+'text" style="border: none;text-align:center;" value="'+GetDirection(direction)+'" type="text" size="3" readOnly />'+
					                '</td><th id="col'+TRTDIndex2+'text"><img src="'+GetLights(direction,lights)+'" alt="" /></th>';
					var tdnum = 0;
                    for(var j=1;j<=tbrowindex;j++){    
                    	tdnum = j;                                    
					    tbhtml = tbhtml + '<td id="TR'+TRTDIndex2+'TD'+tdnum+'" class="tdNoDel"></td>';
                    }
                    for(var j=1;j<=tbrowcount-tbrowindex;j++){
                    	tbhtml = tbhtml + '<td id="TR'+TRTDIndex2+'TD'+ (tdnum+j) +
                                        '" class="tdDel" onclick=setDisplay(this);>'+                                        
                                        '</td>';   
                    }		                                        			                    
				    tbhtml = tbhtml +"</tr>";
				}   
                    tbrowindex = tbrowindex + 1;
				//}	
				
				TRTDIndex2++;	
			}); 			
            $("#tbList").html($("#tbList").html().replace("</table>","")+tbhtml+"</table>");	
            
            //$("#testdiv").text($("#tbList").html());		
			SignallightsRuleload();
            tbrowindex = 1;
		});			
	}	
	
	function SignallightsRuleload() {
		var url = 'signallightsrule!LoadJsonList.action?SIGID=' + sigid;
		var lights;
		var available;
		var direction;
		var validlights;
		var validdirection;
		var rowindex;
		var colindex;
		$.post(url, function(data) {
		//alert(JSON.stringify(data)); 
			$.each(data.rows, function(i) {	
				lights = data.rows[i].lights;
				if(lights!=""){
					direction = data.rows[i].direction;
					validlights = data.rows[i].validlights;
					validdirection = data.rows[i].validdirection;
					if(validlights!=""){					
						$(".tdDel").each(function(n) {			
								
							var thisindex = this.id.substring(2,this.id.indexOf("TD"));	
							var thisdirindex = parseInt(this.id.substring(this.id.indexOf("TD")+2,this.id.length));									
							//alert(thisindex+"____"+thisdirindex);							
							var lightsOld = $("#col"+thisindex).text();					
							var dirOld = $('#' + thisindex).val();
							var validlightsOld = $('#row' + thisdirindex).text();
							var validdirOld = $("#dir" + thisdirindex).text();
							if ((lightsOld == lights) && (dirOld == direction)
									&& (validlightsOld == validlights)
									&& (validdirOld == validdirection)) {																		
								$(this).addClass("tdDelPic");
								
							}
						});
					}
				}
			});
			
			$(".tdDel").each(function(n) {//遍历表格 	
				thisindex = this.id.substring(2,this.id.indexOf("TD"));	
				thisdirindex = parseInt(this.id.substring(this.id.indexOf("TD")+2,this.id.length));	
				lightsOld = $("#col"+thisindex).text();					
				dirOld = $('#' + thisindex).val();
				validlightsOld = $('#row' + thisdirindex).text();
				validdirOld = $("#dir" + thisdirindex).text();
				//alert("lightsOld:"+lightsOld+"-dirOld:"+dirOld+"---validlightsOld:"+validlightsOld+"-validdirOld:"+validdirOld);	
				
				//北_直行  2	北_人  北_非机动车 	
				if(((lightsOld=="1" || lightsOld=="5" ||lightsOld=="7"  ||lightsOld=="8" ) && dirOld=="1")
						||(lightsOld=="4" && dirOld=="A")){
					if(((validlightsOld=="1" ||validlightsOld=="5" ||validlightsOld=="7" ||validlightsOld=="8" ) && validdirOld=="4")
						||(validlightsOld=="4" && validdirOld=="1")){//东_直行  6	
						$(this).removeClass("tdDelPic");
						$(this).addClass("tdDelPicDisable");
					}else if(validlightsOld=="2" && validdirOld=="A"){//西_左转  15	
						$(this).removeClass("tdDelPic");				
						$(this).addClass("tdDelPicDisable");
					}else if(((validlightsOld=="1" ||validlightsOld=="5" ||validlightsOld=="7" ||validlightsOld=="8" ) && validdirOld=="A")
						||(validlightsOld=="4" && validdirOld=="7")){//西_直行  14		
						$(this).removeClass("tdDelPic");
						$(this).addClass("tdDelPicDisable");
					}
					//某些地方允许直行与相对方向的左转一起放行
					/*else if(validlightsOld=="2" && validdirOld=="7"){//南_左转  11		
						$(this).removeClass("tdDelPic");
						$(this).addClass("tdDelPicDisable");
					}
					*/
				}
				//北_左转  3
				else if(lightsOld=="2" && dirOld=="1"){				
					if(((validlightsOld=="1" ||validlightsOld=="5" ||validlightsOld=="7" ||validlightsOld=="8" ) && validdirOld=="4")
						||(validlightsOld=="4" && validdirOld=="1")){//东_直行  6	
						$(this).removeClass("tdDelPic");											
						$(this).addClass("tdDelPicDisable");
					}else if(validlightsOld=="2" && validdirOld=="4"){//东_左转  7						
						$(this).removeClass("tdDelPic");
						$(this).addClass("tdDelPicDisable");
					}else if(
						(validlightsOld=="4" && validdirOld=="4")){//南_直行  10						
						$(this).removeClass("tdDelPic");
						$(this).addClass("tdDelPicDisable");
					}
					/*else if(((validlightsOld=="1" ||validlightsOld=="5" ||validlightsOld=="7" ||validlightsOld=="8" ) && validdirOld=="7")
						||(validlightsOld=="4" && validdirOld=="4")){//南_直行  10						
						$(this).removeClass("tdDelPic");
						$(this).addClass("tdDelPicDisable");
					}
					*/else if(validlightsOld=="2" && validdirOld=="A"){//西_左转  15						
						$(this).removeClass("tdDelPic");
						$(this).addClass("tdDelPicDisable");
					}
				}
				//南_直行  10	
				else if(((lightsOld=="1" ||lightsOld=="5" ||lightsOld=="7"  ||lightsOld=="8" ) && dirOld=="7")
						||(lightsOld=="4" && dirOld=="4")){
					if(((validlightsOld=="1" ||validlightsOld=="5" ||validlightsOld=="7" ||validlightsOld=="8" ) && validdirOld=="4")
						||(validlightsOld=="4" && validdirOld=="1")){//东_直行  6						
						$(this).removeClass("tdDelPic");
						$(this).addClass("tdDelPicDisable");
					}else if(validlightsOld=="2" && validdirOld=="4"){//东_左转  7						
						$(this).removeClass("tdDelPic");
						$(this).addClass("tdDelPicDisable");
					}else if(((validlightsOld=="1" ||validlightsOld=="5" ||validlightsOld=="7" ||validlightsOld=="8" ) && validdirOld=="A")
						||(validlightsOld=="4" && validdirOld=="7")){//西_直行  14						
						$(this).removeClass("tdDelPic");
						$(this).addClass("tdDelPicDisable");
					}
					/*else if(validlightsOld=="2" && validdirOld=="1"){//北_左转  3						
						$(this).removeClass("tdDelPic");
						$(this).addClass("tdDelPicDisable");
					}*/
				}
				//南_左转  11
				else if(lightsOld=="2" && dirOld=="7"){				
					/*if(((validlightsOld=="1" ||validlightsOld=="5" ||validlightsOld=="7" ||validlightsOld=="8" ) && validdirOld=="1")
						||(validlightsOld=="4" && validdirOld=="A")){//北_直行  2
						$(this).removeClass("tdDelPic");
						$(this).addClass("tdDelPicDisable");
					}*/
					if((validlightsOld=="4" && validdirOld=="A")){//北_直行  2
						$(this).removeClass("tdDelPic");
						$(this).addClass("tdDelPicDisable");
					}else if(validlightsOld=="2" && validdirOld=="A"){//南_左转  15
						$(this).removeClass("tdDelPic");
						$(this).addClass("tdDelPicDisable");
					}else if(((validlightsOld=="1" ||validlightsOld=="5" ||validlightsOld=="7" ||validlightsOld=="8" ) && validdirOld=="A")
						||(validlightsOld=="4" && validdirOld=="7")){//西_直行   14
						$(this).removeClass("tdDelPic");
						$(this).addClass("tdDelPicDisable");
					}else if(validlightsOld=="2" && validdirOld=="4"){//东_左转  7
						$(this).removeClass("tdDelPic");
						$(this).addClass("tdDelPicDisable");
					}
				}
				
				//东_直行  6					
				else if(((lightsOld=="1" ||lightsOld=="5" ||lightsOld=="7"  ||lightsOld=="8" ) && dirOld=="4")
						||(lightsOld=="4" && dirOld=="1")){
					if(((validlightsOld=="1" ||validlightsOld=="5" ||validlightsOld=="7" ||validlightsOld=="8" ) && validdirOld=="1")
						||(validlightsOld=="4" && validdirOld=="A")){//北_直行  2
						$(this).removeClass("tdDelPic");
						$(this).addClass("tdDelPicDisable");
					}else if(validlightsOld=="2" && validdirOld=="1"){//北_左转  3						
						$(this).removeClass("tdDelPic");
						$(this).addClass("tdDelPicDisable");
					}else if(((validlightsOld=="1" ||validlightsOld=="5" ||validlightsOld=="7" ||validlightsOld=="8" ) && validdirOld=="7")
						||(validlightsOld=="4" && validdirOld=="4")){//南_直行  10		
						$(this).removeClass("tdDelPic");
						$(this).addClass("tdDelPicDisable");
					}
					/*else if(validlightsOld=="2" && validdirOld=="A"){//西_左转  15						
						$(this).removeClass("tdDelPic");
						$(this).addClass("tdDelPicDisable");
					}*/
				}
				//东_左转  7
				else if(lightsOld=="2" && dirOld=="4"){				
					if(((validlightsOld=="1" ||validlightsOld=="5" ||validlightsOld=="7" ||validlightsOld=="8" ) && validdirOld=="7")
						||(validlightsOld=="4" && validdirOld=="4")){//南_直行  10						
						$(this).removeClass("tdDelPic");
						$(this).addClass("tdDelPicDisable");
					}else if(validlightsOld=="2" && validdirOld=="1"){//北_左转  3						
						$(this).removeClass("tdDelPic");
						$(this).addClass("tdDelPicDisable");
					}else if((validlightsOld=="4" && validdirOld=="7")){//西_直行  14						
						$(this).removeClass("tdDelPic");
						$(this).addClass("tdDelPicDisable");
					}
					/*else if(((validlightsOld=="1" ||validlightsOld=="5" ||validlightsOld=="7" ||validlightsOld=="8" ) && validdirOld=="A")
						||(validlightsOld=="4" && validdirOld=="7")){//西_直行  14						
						$(this).removeClass("tdDelPic");
						$(this).addClass("tdDelPicDisable");
					}*/else if(validlightsOld=="2" && validdirOld=="7"){//南_左转  11						
						$(this).removeClass("tdDelPic");
						$(this).addClass("tdDelPicDisable");
					}
				}
				//西_直行  14	
				else if(((lightsOld=="1" ||lightsOld=="5" ||lightsOld=="7"  ||lightsOld=="8" ) && dirOld=="A")
						||(lightsOld=="4" && dirOld=="7")){
					if(((validlightsOld=="1" ||validlightsOld=="5" ||validlightsOld=="7" ||validlightsOld=="8" ) && validdirOld=="1")
						||(validlightsOld=="4" && validdirOld=="A")){//北_直行  2						
						$(this).removeClass("tdDelPic");
						$(this).addClass("tdDelPicDisable");
					}else if(validlightsOld=="2" && validdirOld=="7"){//南_左转  11						
						$(this).removeClass("tdDelPic");
						$(this).addClass("tdDelPicDisable");
					}else if(((validlightsOld=="1" ||validlightsOld=="5" ||validlightsOld=="7" ||validlightsOld=="8" ) && validdirOld=="7")
						||(validlightsOld=="4" && validdirOld=="4")){//南_直行  10						
						$(this).removeClass("tdDelPic");
						$(this).addClass("tdDelPicDisable");
					}
					/*else if(validlightsOld=="2" && validdirOld=="4"){//东_左转  7						
						$(this).removeClass("tdDelPic");
						$(this).addClass("tdDelPicDisable");
					}*/
				}
				//西_左转  15	
				else if(lightsOld=="2" && dirOld=="A"){					
					if(((validlightsOld=="1" ||validlightsOld=="5" ||validlightsOld=="7" ||validlightsOld=="8" ) && validdirOld=="1")
						||(validlightsOld=="4" && validdirOld=="A")){//北_直行  2
						$(this).removeClass("tdDelPic");
						$(this).addClass("tdDelPicDisable");
					}else if(validlightsOld=="2" && validdirOld=="1"){//北_左转  3
						$(this).removeClass("tdDelPic");
						$(this).addClass("tdDelPicDisable");
					}else if((validlightsOld=="4" && validdirOld=="1")){//东_直行   6
						$(this).removeClass("tdDelPic");
						$(this).addClass("tdDelPicDisable");
					}/*else if(((validlightsOld=="1" ||validlightsOld=="5" ||validlightsOld=="7" ||validlightsOld=="8" ) && validdirOld=="4")
						||(validlightsOld=="4" && validdirOld=="1")){//东_直行   6
						$(this).removeClass("tdDelPic");
						$(this).addClass("tdDelPicDisable");
					}*/else if(validlightsOld=="2" && validdirOld=="7"){//南_左转  11
						$(this).removeClass("tdDelPic");
						$(this).addClass("tdDelPicDisable");
					}
				}						
			});
			
		});
	}
		
	function save() {
		SignallightsRulesubmit();
		CloseWin();//$('#winEdit').window('close');
	}
	
	function SignallightsRulesubmit() {
		var validdir;
		var postPbjects = '{"signallithts":' + '[';
		var i=0;

		$(".tdDelPicDisable").each(
		function(i) {
				var thisindex = this.id.substring(2,this.id.indexOf("TD"));	
				var thisdirindex = parseInt(this.id.substring(this.id.indexOf("TD")+2,this.id.length));						
				lights = $("#col"+thisindex).text();					
				dir = $('#' + thisindex).val();
				validlights = $('#row' + thisdirindex).text();
				validdir = $("#dir" + thisdirindex).text();					
				
				lightno =  thisindex;
				vlightno = thisdirindex;                    
				if (i==0) {
					postPbjects+= '{"lights":"' + lights + '","direction":"' + dir 
								+ '","validlights":"' + validlights + '","validdirection":"' + validdir 
								+ '","lightno":"' + lightno + '","vlightno":"' + vlightno + '","haswrite":"0" }';
				} else {						
					postPbjects += ',{"lights":"' + lights + '","direction":"' + dir 
								+ '","validlights":"' + validlights + '","validdirection":"' + validdir 
								+ '","lightno":"' + lightno + '","vlightno":"' + vlightno + '","haswrite":"0" }';
				}
			});
			
		$(".tdDelPic").each(
			function(i) {
				var thisindex = this.id.substring(2,this.id.indexOf("TD"));	
				var thisdirindex = parseInt(this.id.substring(this.id.indexOf("TD")+2,this.id.length));						
				lights = $("#col"+thisindex).text();					
				dir = $('#' + thisindex).val();
				validlights = $('#row' + thisdirindex).text();
				validdir = $("#dir" + thisdirindex).text();					
				
				lightno =  thisindex;
				vlightno = thisdirindex; 
				if(postPbjects == '{"signallithts":[') { 
					postPbjects+= '{"lights":"' + lights + '","direction":"' + dir 
								+ '","validlights":"' + validlights + '","validdirection":"' + validdir 
								+ '","lightno":"' + lightno + '","vlightno":"' + vlightno + '","haswrite":"0" }';
				} else {						
					postPbjects += ',{"lights":"' + lights + '","direction":"' + dir 
								+ '","validlights":"' + validlights + '","validdirection":"' + validdir 
								+ '","lightno":"' + lightno + '","vlightno":"' + vlightno + '","haswrite":"0" }';
				}
			
			});
		
		postPbjects += ']' + '}';
		//alert(postPbjects);
		var url = 'signallightsrule!Update.action?SIGID=' + sigid;
		var params = {
			jsonObjects : postPbjects
		};
		$.post(url, params);
	}
	
	function SignalLightsRead() {	
		  
 		//获取信号机冲突规则表	
        var url = 'communication!ReadConflictRules.action?SIGID=' + sigid;
		var lights;
		var direction;
		var validlights;
		var validdirection;
		var rowindex;
		var colindex;
		var postPbjects;
		var params = {
			jsonObjects : postPbjects
		};
	
		$.post(url,params,function(data) {
			$(".tdDel").each(function(n) {	
						$(this).removeClass("tdDelPic");	
						});
		    //alert(JSON.stringify(data)); 
			$.each(data.rows, function(i) {	
				lights = data.rows[i].lights;
				if(lights!=""){
					direction = data.rows[i].direction;
					validlights = data.rows[i].validlights;
					validdirection = data.rows[i].validdirection;
					if(validlights!=""){
					
						$(".tdDel").each(function(n) {									
							var thisindex = this.id.substring(2,this.id.indexOf("TD"));	
							var thisdirindex = parseInt(this.id.substring(this.id.indexOf("TD")+2,this.id.length));
							var lightsOld = $("#col"+thisindex).text();					
							var dirOld = $('#' + thisindex).val();
							var validlightsOld = $('#row' + thisdirindex).text();
							var validdirOld = $("#dir" + thisdirindex).text();
							if ((lightsOld == lights) && (dirOld == direction)
									&& (validlightsOld == validlights)
									&& (validdirOld == validdirection)) {
								$(this).addClass("tdDelPic");
							}
						});
					}
				}
			});		                 	
			 if(data.success=="ok") 
		    alert("读取信号机成功");   
		    else  alert("读取信号机失败");   
		});		
	}

		
	function SignallightsRuleIssued() {	
		
		var validdir;
		var postPbjects = '{"signallithts":' + '[';
		var i=0;

		$(".tdDelPicDisable").each(
		function(i) {
				var thisindex = this.id.substring(2,this.id.indexOf("TD"));	
				var thisdirindex = parseInt(this.id.substring(this.id.indexOf("TD")+2,this.id.length));						
				lights = $("#col"+thisindex).text();					
				dir = $('#' + thisindex).val();
				validlights = $('#row' + thisdirindex).text();
				validdir = $("#dir" + thisdirindex).text();					
				
				lightno =  thisindex;
				vlightno = thisdirindex;                    
				if (i==0) {
					postPbjects+= '{"lights":"' + lights + '","direction":"' + dir 
								+ '","validlights":"' + validlights + '","validdirection":"' + validdir 
								+ '","lightno":"' + lightno + '","vlightno":"' + vlightno + '","haswrite":"0" }';
				} else {						
					postPbjects += ',{"lights":"' + lights + '","direction":"' + dir 
								+ '","validlights":"' + validlights + '","validdirection":"' + validdir 
								+ '","lightno":"' + lightno + '","vlightno":"' + vlightno + '","haswrite":"0" }';
				}
			});
			
		$(".tdDelPic").each(
			function(i) {
				var thisindex = this.id.substring(2,this.id.indexOf("TD"));	
				var thisdirindex = parseInt(this.id.substring(this.id.indexOf("TD")+2,this.id.length));						
				lights = $("#col"+thisindex).text();					
				dir = $('#' + thisindex).val();
				validlights = $('#row' + thisdirindex).text();
				validdir = $("#dir" + thisdirindex).text();					
				
				lightno =  thisindex;
				vlightno = thisdirindex; 
			
				
				if(postPbjects == '{"signallithts":[') { 
					postPbjects+= '{"lights":"' + lights + '","direction":"' + dir 
								+ '","validlights":"' + validlights + '","validdirection":"' + validdir 
								+ '","lightno":"' + lightno + '","vlightno":"' + vlightno + '","haswrite":"0" }';
				} else {						
					postPbjects += ',{"lights":"' + lights + '","direction":"' + dir 
								+ '","validlights":"' + validlights + '","validdirection":"' + validdir 
								+ '","lightno":"' + lightno + '","vlightno":"' + vlightno + '","haswrite":"0" }';
				}
			
			});
		
		postPbjects += ']' + '}';
		
		//alert(postPbjects)
		var url = 'communication!WriteConflictRules.action?SIGID=' + sigid;
		var params = {
			jsonObjects : postPbjects
		};		
		$.post(url, params,function (data) {
		    if(data.success=="ok") 
		    alert("写入信号机成功");   
		    else  alert("写入信号机失败");   
        }); 
	}
    </script>
    <style type="text/css">
        .tdDel
        {
            width: 30px;
            height: 30px;
            cursor: hand;
        }
        
        .tdNoDel
        {
            width: 30px;
            height: 30px;
            background: #D2D2D2;
        }
        
        .tdDelPic
        {
            width: 30px;
            height: 28px;
            cursor: hand;
            background: url(../../../Image/del.png) no-repeat;
        }
        
        .tdDelPicDisable
        {
            width: 30px;
            height: 28px;
            background: url(../../../Image/delDisable.png) no-repeat;
        }
        
        .thwidth
        {
            width: 28px;
        }
        
        .tdbackcolor
        {
            background: yellow;
        }
        
        /*操作区域中列表table*/
		#tbList {
			margin: 0;
			padding: 0;
			border-collapse: collapse;
		}
		
		/*操作区域中列表表头*/
		#tbList th {
			background-color: #F7F7F7;
			border: 1px solid #CCCCCC;
			font-size: 13px;
			height: 25px;
			line-height: 25px;
			text-align: center;
		}
		
		/*操作区域中列表内容*/
		#tbList td {
			border: 1px solid #CCCCCC;
			font-size: 12px;
			height: 20px;
			line-height: 20px;
		}
    </style>
</head>
<body>
    <div id="divAll" style="width: 982px; padding: 2px; overflow: auto;">
        <table id="tbList" cellpadding="0" cellspacing="0" border="0" style="text-align: center;">
        </table>
          <!--<div id="testdiv"></div>-->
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
				<a href="javascript:SignalLightsRead()" class="button" style="width: 70px;"><span
					class="ReadSignal icon"></span>读&nbsp;&nbsp;取</a>
				<a href="javascript:SignallightsRuleIssued()" class="button" style="width: 70px;"><span
					class="CallSend icon"></span>下&nbsp;&nbsp;发</a>
			</div>
		</div>
    </div>
</body>
</html>

