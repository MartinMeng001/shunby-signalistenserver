function PaintRoad(nroadcountin,nroadcountout, eroadcountin, eroadcountout,sroadcountin,sroadcountout, wroadcountin,wroadcountout, ISectiontype, urlPrefix){
			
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
            	document.getElementById("bottomCenterTD").innerHTML ="<div style='width:180px;height:90px;'>&nbsp;</div>";        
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

            // right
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

function PaintIcon(imgurl){
	
	pageurl = imgurl;
	
	var htmlstr ="";
	htmlstr = '<table cellpadding="0" cellspacing="0" border="0">'
			+'<tr>'
			+'<td>'
			+'</td>'
			+'<td height="21px" align="center" valign="middle">'
			+'<img id="nfootman" name="4" onclick="LightClick(this);" alt="" src="'
			+imgurl+'Image/lights/north_footman_gray.png"'
            +'style="cursor: pointer; display: none;" />'
			+'</td>'
			+'<td>'
			+'</td>'
			+'</tr>'
			+'<tr>'
			+'<td width="21px" align="center" valign="middle">'
			+'<img id="wfootman" name="4" onclick="LightClick(this);" alt="" src="'+imgurl
			+'Image/lights/west_footman_gray.png"'
            +'style="cursor: pointer; display: none;" />'
			+'</td>'
			+'<td style="width: 180px; height: 180px;">'
			+'<table class="PhaseTable" border="0" cellpadding="0" cellspacing="0" style="width: 100%;'
	        +'height: 180px;">'
	        +'<tr>'
	        +'<td id="NorthTD" colspan="5" valign="top">'
	        +'<img id="nbicycle" name="5" onclick="LightClick(this);" alt="" src="'+imgurl+'Image/lights/north_bicycle_gray.png"'
	        +'style="cursor: pointer; display: none;" />'
	        +'<img id="nright" name="3" onclick="LightClick(this);" alt="" src="'+imgurl+'Image/lights/north_right_gray.png"'
	        +'style="cursor: pointer; display: none;" />'
	        +'<img id="nstraight" name="1" onclick="LightClick(this);" alt="" src="'+imgurl+'Image/lights/north_straight_gray.png"'
	        +'style="cursor: pointer; display: none;" />'
	        +'<img id="nleft" name="2" onclick="LightClick(this);" alt="" src="'+imgurl+'Image/lights/north_left_gray.png"'
	        +'style="cursor: pointer; display: none;" />'
	        +'<img id="ntrun" name="6" onclick="LightClick(this);" alt="" src="'+imgurl+'Image/lights/north_trun_gray.png"'
	        +'style="cursor: pointer; display: none;" />'
	        +'</td>'
	        +'<td id="EastTD" rowspan="2" align="right">'
	        +'<img id="ebicycle" name="5" onclick="LightClick(this);" alt="" src="'+imgurl+'Image/lights/east_bicycle_gray.png"'
	        +'style="cursor: pointer; display: none;" />'
	        +'<div>'
	        +'</div>'
	        +'<img id="eright" name="3" onclick="LightClick(this);" alt="" src="'+imgurl+'Image/lights/east_right_gray.png"'
	        +'style="cursor: pointer; display: none;" />'
	        +'<div>'
	        +'</div>'
	        +'<img id="estraight" name="1" onclick="LightClick(this);" alt="" src="'+imgurl+'Image/lights/east_straight_gray.png"'
	        +'style="cursor: pointer; display: none;" />'
	        +'<div>'
	        +'</div>'
	        +'<img id="eleft" name="2" onclick="LightClick(this);" alt="" src="'+imgurl+'Image/lights/east_left_gray.png"'
	        +'style="cursor: pointer; display: none;" />'
	        +'<div>'
	        +'</div>'
	        +'<img id="etrun" name="6" onclick="LightClick(this);" alt="" src="'+imgurl+'Image/lights/east_trun_gray.png"'
	        +'style="cursor: pointer; display: none;" />'
	        +'</td>'
	        +'</tr>'
	        +'<tr>'
	        +'<td id="WestTD" rowspan="2" align="left">'
	        +'<img id="wtrun" name="6" onclick="LightClick(this);" alt="" src="'+imgurl+'Image/lights/west_trun_gray.png"'
	        +'style="cursor: pointer; display: none;" />'
	        +'<div>'
	        +'</div>'
	        +'<img id="wleft" name="2" onclick="LightClick(this);" alt="" src="'+imgurl+'Image/lights/west_left_gray.png"'
	        +'style="cursor: pointer; display: none;" />'
	        +'<div>'
	        +'</div>'
	        +'<img id="wstraight" name="1" onclick="LightClick(this);" alt="" src="'+imgurl+'Image/lights/west_straight_gray.png"'
	        +'style="cursor: pointer; display: none;" />'
	        +'<div>'
	        +'</div>'
	        +'<img id="wright" name="3" onclick="LightClick(this);" alt="" src="'+imgurl+'Image/lights/west_right_gray.png"'
	        +'style="cursor: pointer; display: none;" />'
	        +'<div>'
	        +'</div>'
	        +'<img id="wbicycle" name="5" onclick="LightClick(this);" alt="" src="'+imgurl+'Image/lights/west_bicycle_gray.png"'
	        +'style="cursor: pointer; display: none;" />'
	        +'</td>'
	        +'<td>'
	        +'</td>'
	        +'</tr>'
	        +'<tr>'
	        +'<td id="sadsd"  />'
	        +'<td id="SouthTD" colspan="4" valign="bottom">'
	        +'<img id="strun" name="6" onclick="LightClick(this);" alt="" src="'+imgurl+'Image/lights/south_trun_gray.png"'
	        +'style="cursor: pointer; display: none;" />'
	        +'<img id="sleft" name="2" onclick="LightClick(this);" alt="" src="'+imgurl+'Image/lights/south_left_gray.png"'
	        +'style="cursor: pointer; display: none;" />'
	        +'<img id="sstraight" name="1" onclick="LightClick(this);" alt="" src="'+imgurl+'Image/lights/south_straight_gray.png"'
	        +'style="cursor: pointer; display: none;" />'
	        +'<img id="sright" name="3" onclick="LightClick(this);" alt="" src="'+imgurl+'Image/lights/south_right_gray.png"'
	        +'style="cursor: pointer; display: none;" />'
	        +'<img id="sbicycle" name="5" onclick="LightClick(this);" alt="" src="'+imgurl+'Image/lights/south_bicycle_gray.png"'
	        +'style="cursor: pointer; display: none;" />'
	        +'</td>'
	        +'</tr>'
	        +'</table>'
			+'</td>'
			+'<td width="21px" align="center" valign="middle">'
			+'<img id="efootman" name="4" onclick="LightClick(this);" alt="" src="'+imgurl+'Image/lights/east_footman_gray.png"'
            +'style="cursor: pointer; display: none;" />'
			+'</td>'
			+'</tr>'
			+'<tr>'
			+'<td>'
			+'</td>'
			+'<td height="21px" align="center" valign="middle">'
			+'<img id="sfootman" name="4" onclick="LightClick(this)" alt="" src="../../../Image/lights/south_footman_gray.png"'
            +'style="cursor: pointer; display: none;" />'
			+'</td>'
			+'<td>'
			+'</td>'
			+'</tr>'
			+'</table>';
	
	return htmlstr;
}

function SetPhaseVisable(nlight,elight,slight,wlight){
	
	var light = nlight;
	var dirpix= "n";
	
	if(light.indexOf("1")!=-1){
		$("#"+dirpix+"straight").show();
	}
	if(light.indexOf("2")!=-1){
		$("#"+dirpix+"left").show();
	}
	if(light.indexOf("3")!=-1){
		$("#"+dirpix+"right").show();
	}
	if(light.indexOf("4")!=-1){
		$("#"+dirpix+"footman").show();
	}
	if(light.indexOf("5")!=-1){
		$("#"+dirpix+"bicycle").show();
	}
	if(light.indexOf("6")!=-1){
		$("#"+dirpix+"trun").show();
	}
	light = elight;
	dirpix= "e";
	
	if(light.indexOf("1")!=-1){
		$("#"+dirpix+"straight").show();
	}
	if(light.indexOf("2")!=-1){
		$("#"+dirpix+"left").show();
	}
	if(light.indexOf("3")!=-1){
		$("#"+dirpix+"right").show();
	}
	if(light.indexOf("4")!=-1){
		$("#"+dirpix+"footman").show();
	}
	if(light.indexOf("5")!=-1){
		$("#"+dirpix+"bicycle").show();
	}
	if(light.indexOf("6")!=-1){
		$("#"+dirpix+"trun").show();
	}
	
	light = slight;
	dirpix= "s";
	
	if(light.indexOf("1")!=-1){
		$("#"+dirpix+"straight").show();
	}
	if(light.indexOf("2")!=-1){
		$("#"+dirpix+"left").show();
	}
	if(light.indexOf("3")!=-1){
		$("#"+dirpix+"right").show();
	}
	if(light.indexOf("4")!=-1){
		$("#"+dirpix+"footman").show();
	}
	if(light.indexOf("5")!=-1){
		$("#"+dirpix+"bicycle").show();
	}
	if(light.indexOf("6")!=-1){
		$("#"+dirpix+"trun").show();
	}
	
	light = wlight;
	dirpix= "w";
	
	if(light.indexOf("1")!=-1){
		$("#"+dirpix+"straight").show();
	}
	if(light.indexOf("2")!=-1){
		$("#"+dirpix+"left").show();
	}
	if(light.indexOf("3")!=-1){
		$("#"+dirpix+"right").show();
	}
	if(light.indexOf("4")!=-1){
		$("#"+dirpix+"footman").show();
	}
	if(light.indexOf("5")!=-1){
		$("#"+dirpix+"bicycle").show();
	}
	if(light.indexOf("6")!=-1){
		$("#"+dirpix+"trun").show();
	}
}

function LoadExistPhase(nlight, elight, slight, wlight,urlPrefix){
		
	//清除上次状态
	document.getElementById("nfootman").src= urlPrefix+'Image/lights/north_footman_gray.png';
	
	document.getElementById("nbicycle").src= urlPrefix+'Image/lights/north_bicycle_gray.png';
	   
	document.getElementById("nright").src= urlPrefix+'Image/lights/north_right_gray.png';
	  
	document.getElementById("nstraight").src= urlPrefix+'Image/lights/north_straight_gray.png';    	
	   
	document.getElementById("nleft").src= urlPrefix+'Image/lights/north_left_gray.png';
	
	document.getElementById("ntrun").src= urlPrefix+'Image/lights/north_trun_gray.png';
	
	document.getElementById("efootman").src= urlPrefix+'Image/lights/east_footman_gray.png';    	
	
	document.getElementById("ebicycle").src= urlPrefix+'Image/lights/east_bicycle_gray.png';
	  
	document.getElementById("eright").src= urlPrefix+'Image/lights/east_right_gray.png';
	   
	document.getElementById("estraight").src= urlPrefix+'Image/lights/east_straight_gray.png';
	   
	document.getElementById("eleft").src= urlPrefix+'Image/lights/east_left_gray.png';
	
	document.getElementById("etrun").src= urlPrefix+'Image/lights/east_trun_gray.png';    	
	   
	document.getElementById("sfootman").src= urlPrefix+'Image/lights/south_footman_gray.png';
	
	document.getElementById("strun").src= urlPrefix+'Image/lights/south_trun_gray.png';
	
	document.getElementById("sleft").src= urlPrefix+'Image/lights/south_left_gray.png';
	   
	document.getElementById("sstraight").src= urlPrefix+'Image/lights/south_straight_gray.png';
	
	document.getElementById("sright").src= urlPrefix+'Image/lights/south_right_gray.png';
	
	document.getElementById("sbicycle").src= urlPrefix+'Image/lights/south_bicycle_gray.png';
	   
	document.getElementById("wfootman").src= urlPrefix+'Image/lights/west_footman_gray.png';
	
	document.getElementById("wtrun").src= urlPrefix+'Image/lights/west_trun_gray.png';    	
	   
	document.getElementById("wleft").src= urlPrefix+'Image/lights/west_left_gray.png';
	  
	document.getElementById("wstraight").src= urlPrefix+'Image/lights/west_straight_gray.png';
	   
	document.getElementById("wright").src= urlPrefix+'Image/lights/west_right_gray.png';
	   
	document.getElementById("wbicycle").src= urlPrefix+'Image/lights/west_bicycle_gray.png';
   
	
	
	
	//刷新本次状态
	if ((nlight != "") && (nlight.substring(3, 4) == "1")) {
		if($("#nfootman").css("display")!="none")
    		document.getElementById("nfootman").src= urlPrefix+'Image/lights/north_footman_green.png';
    }  
    if ((nlight != "") && (nlight.substring(4, 5) == "1")) {
    	if($("#nbicycle").css("display")!="none")
    		document.getElementById("nbicycle").src= urlPrefix+'Image/lights/north_bicycle_green.png';
    }
    if ((nlight != "") && (nlight.substring(5, 6) == "1")) {
    	if($("#nright").css("display")!="none")
    		document.getElementById("nright").src= urlPrefix+'Image/lights/north_right_green.png';
    }
    if ((nlight != "") && (nlight.substring(2, 3) == "1")) {    	
    	if($("#nstraight").css("display")!="none")
    		document.getElementById("nstraight").src= urlPrefix+'Image/lights/north_straight_green.png';    	
    }
    if ((nlight != "") && (nlight.substring(1, 2) == "1")) {
    	if($("#nleft").css("display")!="none")
    		document.getElementById("nleft").src= urlPrefix+'Image/lights/north_left_green.png';
    }

    if ((nlight != "") && (nlight.substring(0, 1) == "1")) {
    	if($("#ntrun").css("display")!="none")
    		document.getElementById("ntrun").src= urlPrefix+'Image/lights/north_trun_green.png';
    }

    //E        
    if ((elight != "") && (elight.substring(3, 4) == "1")) {
    	if($("#efootman").css("display")!="none")
    		document.getElementById("efootman").src= urlPrefix+'Image/lights/east_footman_green.png';    	
    }   

    if ((elight != "") && (elight.substring(4, 5) == "1")) {
    	if($("#ebicycle").css("display")!="none")
    		document.getElementById("ebicycle").src= urlPrefix+'Image/lights/east_bicycle_green.png';
    }
    if ((elight != "") && (elight.substring(5, 6) == "1")) {
    	if($("#eright").css("display")!="none")
    		document.getElementById("eright").src= urlPrefix+'Image/lights/east_right_green.png';
    }
    if ((elight != "") && (elight.substring(2, 3) == "1")) {
    	if($("#estraight").css("display")!="none")
    		document.getElementById("estraight").src= urlPrefix+'Image/lights/east_straight_green.png';
    }
    if ((elight != "") && (elight.substring(1, 2) == "1")) {
    	if($("#eleft").css("display")!="none")
    		document.getElementById("eleft").src= urlPrefix+'Image/lights/east_left_green.png';
    }
    if ((elight != "") && (elight.substring(0, 1) == "1")) {
    	if($("#etrun").css("display")!="none")
    		document.getElementById("etrun").src= urlPrefix+'Image/lights/east_trun_green.png';    	
    }

    //S
    if ((slight != "") && (slight.substring(3, 4) == "1")) {
    	if($("#sfootman").css("display")!="none")
    		document.getElementById("sfootman").src= urlPrefix+'Image/lights/south_footman_green.png';
    }

    if ((slight != "") && (slight.substring(0, 1) == "1")) {
    	if($("#strun").css("display")!="none")
    		document.getElementById("strun").src= urlPrefix+'Image/lights/south_trun_green.png';
    }
    if ((slight != "") && (slight.substring(1, 2) == "1")) {
    	if($("#sleft").css("display")!="none")
    		document.getElementById("sleft").src= urlPrefix+'Image/lights/south_left_green.png';
    }
    if ((slight != "") && (slight.substring(2, 3) == "1")) {
    	if($("#sstraight").css("display")!="none")
    		document.getElementById("sstraight").src= urlPrefix+'Image/lights/south_straight_green.png';
    }
    if ((slight != "") && (slight.substring(5, 6) == "1")) {
    	if($("#sright").css("display")!="none")
    		document.getElementById("sright").src= urlPrefix+'Image/lights/south_right_green.png';
    }
    if ((slight != "") && (slight.substring(4, 5) == "1")) {
    	if($("#sbicycle").css("display")!="none")
    		document.getElementById("sbicycle").src= urlPrefix+'Image/lights/south_bicycle_green.png';
    }

    //W
    if ((wlight != "") && (wlight.substring(3, 4) == "1")) {
    	if($("#wfootman").css("display")!="none")
    		document.getElementById("wfootman").src= urlPrefix+'Image/lights/west_footman_green.png';
    }

    if ((wlight != "") && (wlight.substring(0, 1) == "1")) {
    	if($("#wtrun").css("display")!="none")
    		document.getElementById("wtrun").src= urlPrefix+'Image/lights/west_trun_green.png';    	
    }
    if ((wlight != "") && (wlight.substring(1, 2) == "1")) {
    	if($("#wleft").css("display")!="none")
    		document.getElementById("wleft").src= urlPrefix+'Image/lights/west_left_green.png';
    }
    if ((wlight != "") && (wlight.substring(2, 3) == "1")) {
    	if($("#wstraight").css("display")!="none")
    		document.getElementById("wstraight").src= urlPrefix+'Image/lights/west_straight_green.png';
    }
    if ((wlight != "") && (wlight.substring(5, 6) == "1")) {
    	if($("#wright").css("display")!="none")
    		document.getElementById("wright").src= urlPrefix+'Image/lights/west_right_green.png';
    }
    if ((wlight != "") && (wlight.substring(4, 5) == "1")) {
    	if($("#wbicycle").css("display")!="none")
    		document.getElementById("wbicycle").src= urlPrefix+'Image/lights/west_bicycle_green.png';
    }
}

var pageurl;

function LightClick(obj){	

	var imgurl = obj.src.substring(obj.src.indexOf('Image'),obj.src.lastIndexOf('_'));
	
	if(obj.src.substring(obj.src.lastIndexOf('_')+1,obj.src.lastIndexOf('.'))=="gray")
	{
		obj.src=pageurl+imgurl+"_green.png";
	}else{
		obj.src=pageurl+imgurl+"_gray.png";
	}
}

function SaveLight(){
	var nchildcount = document.getElementById("NorthTD").children.length;
	var echildcount = document.getElementById("EastTD").children.length;
	var schildcount = document.getElementById("SouthTD").children.length;
	var wchildcount = document.getElementById("WestTD").children.length;	


	var northchannel="";
	for(var i=0;i<nchildcount;i++){
		if(document.getElementById("NorthTD").childNodes[i].src.indexOf("_green")!=-1){
			if(northchannel!=""){
				northchannel+=',';
			}
			
			northchannel +=document.getElementById("NorthTD").childNodes[i].name;  
		}		
	}
	if(document.getElementById("nfootman").src.indexOf("_green")!=-1){
		if(northchannel!=""){
			northchannel+=',';
		}
		northchannel += "4";
	}
	document.getElementById("NorthPhase").value = northchannel;
	
	var eastchannel="";
	for(var i=0;i<echildcount;i++){
		if(document.getElementById("EastTD").childNodes[i].src!=undefined){
			if(document.getElementById("EastTD").childNodes[i].src.indexOf("_green")!=-1){
				if(eastchannel!=""){
					eastchannel+=',';
				}
				
				eastchannel +=document.getElementById("EastTD").childNodes[i].name;  
			}	
		}
	}
	
	if(document.getElementById("efootman").src.indexOf("_green")!=-1){
		if(eastchannel!=""){
			eastchannel+=',';
		}
		eastchannel += "4";
	}
	document.getElementById("EastPhase").value = eastchannel;
	
	var southchannel="";
	for(var i=0;i<schildcount;i++){		
		if(document.getElementById("SouthTD").childNodes[i].src.indexOf("_green")!=-1){
			if(southchannel!=""){
				southchannel+=',';
			}
			
			southchannel +=document.getElementById("SouthTD").childNodes[i].name;  
		}		
	}
	if(document.getElementById("sfootman").src.indexOf("_green")!=-1){
		if(southchannel!=""){
			southchannel+=',';
		}
		southchannel += "4";
	}
	document.getElementById("SouthPhase").value = southchannel;
	
	var westchannel="";
	for(var i=0;i<wchildcount;i++){
		if(document.getElementById("WestTD").childNodes[i].src!=undefined){
			if(document.getElementById("WestTD").childNodes[i].src.indexOf("_green")!=-1){
				if(westchannel!=""){
					westchannel+=',';
				}
				
				westchannel +=document.getElementById("WestTD").childNodes[i].name;  
			}	
		}
	}
	if(document.getElementById("wfootman").src.indexOf("_green")!=-1){
		if(westchannel!=""){
			westchannel+=',';
		}
		westchannel += "4";
	}
	document.getElementById("WestPhase").value = westchannel;
}

function Formtstr(str) {
	
    var fstr = "000000000000";

    if (str != "") {
        for (var i = 0; i < str.length; i++) {

            if (str[i] == "6") {//掉头
                fstr = "1" + fstr.substring(1, fstr.length);
            }
            if (str[i] == "2") {//左转
                fstr = fstr.substring(0, 1) + "1" + fstr.substring(2, fstr.length);
            }
            if (str[i] == "1") {//直行
                fstr = fstr.substring(0, 2) + "1" + fstr.substring(3, fstr.length);
            }
            if (str[i] == "4") {//行人
                fstr = fstr.substring(0, 3) + "1" + fstr.substring(4, fstr.length);
            }
            if (str[i] == "5") {//非机动车
                fstr = fstr.substring(0, 4) + "1" + fstr.substring(5, fstr.length);
            }
            if (str[i] == "3") {//右转
                fstr = fstr.substring(0, 5) + "1" + fstr.substring(6, fstr.length);
            }
        }
    }

    return fstr;
}