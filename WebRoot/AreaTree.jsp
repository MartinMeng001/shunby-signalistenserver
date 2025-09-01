<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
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
    <title></title>
    <meta http-equiv="Content-Type" content="text/html; charset=gb2312" />
    <link rel="stylesheet" href="jeasyui/thems/gray/easyui.css" type="text/css" />
    <link rel="stylesheet" href="jeasyui/thems/gray/tree.css" type="text/css" />
    <link rel="stylesheet" href="jeasyui/thems/icon.css" type="text/css" />
    <link rel="stylesheet" href="CSS/jeasyui.css" type="text/css" />
    <link rel="stylesheet" href="CSS/Common.css" type="text/css" />
    <link rel="stylesheet" href="CSS/stylesheets/css3buttonslist.css" type="text/css" />
    <link rel="stylesheet" href="CSS/PublicUI.css" type="text/css" />
    <link rel="stylesheet" href="CSS/ListPageStyle.css" type="text/css" />
    <style type="text/css">
        .datagrid-header-inner
        {
            width: 0px;
            clear: both;
        }
        .tabgray
        {
            float: left;
            background: url(Image/tab_gray.png) no-repeat;
            width: 73px;
            height: 30px;
            margin-top: 20px;
            margin-left: 8px;
            padding-top: 6px;
            padding-left: 12px;
            cursor: pointer;
        }
        .tabbright
        {
            float: left;
            background: url(Image/tab_bright.png) no-repeat;
            width: 73px;
            height: 30px;
            margin-top: 20px;
            margin-left: 8px;
            padding-top: 6px;
            padding-left: 12px;
            cursor: pointer;
        }
        .areadiv
        {
            width: 300px;
            height: 300px;
            float: left;
            margin: 5px;
            display: block;
        }
        
        .areadiv table{
        	width: 300px;
        	height: 300px;
        	border-collapse:collapse;
        }
        
        .sidewalkH{
         	width:64px;
         	height:15px;
        }
        .sidewalkV{
         	width:15px;
         	height:64px;
        }
        .PhaseTable img{
        	width:12px;
        	height:12px;
        	cursor: pointer;
        	display: block;
        }   
        .PhaseTable .horizontal img{
        	width:12px;
        	height:12px;
        	float:left;
        	cursor: pointer;
        	display: block;        	
        }   
        .PhaseTable .horizontalbottom img{
        	width:12px;
        	height:12px;   
        	float:right;     	
        	cursor: pointer;
        	display: block;
        }         
        .PhaseTable div{
        	clear:both;
        }
        .topSignal{
        	width: 135px;
        	height:60px;
        	word-wrap: break-word;
        	word-break: normal;
        	border:none;
        	background-color:#ebebe4; 
        	resize: none;
        }
    </style>
</head>
<body style="margin: 0; padding: 0;">
<div id="WinDiv" title="信号机控制"  class="giswindow" 
			style="width: 1000px; vertical-align: top;">
	<div class="gisTitle">
		信号机控制
	</div>
	<img alt="" src="Image/right-close.png" style="float: right; cursor: pointer;"
		onclick="CloseWinAndFooter('signalcenter');" />	
	<div style="clear: both;"></div>
	<div id="winpage" class="alldiv">
    	<div style="padding: 20px">
        <table border="0" cellspacing="0" cellpadding="0" style="width: 960px;">
            <tr valign="top">
                <td style="width: 200px;">
                    <div title="信号机">
                        <ul class="easyui-tree" id="areaul">
                        </ul>
                    </div>
                </td>
                <td valign="top" align="left">
                    <table border="0" cellspacing="0" cellpadding="0" style="width: 100%;">
                        <tr>
                            <td><!--
                                  <div id="divVideo" class="tabbright" onclick="tabcolor(this)">
                                   	 视频监控</div>
                                   	
                                <div id="divPhase" class="tabgray" onclick="tabcolor(this)">
									</div>-->相序监控
                            </td>
                        </tr>
                        <tr id="PhaseTR">
                            <td>
                                <div style="float: left; padding: 4px" onclick="ShowSimulation('DivContent1','txtContent1','dc1div')">
                                    <textarea id="txtContent1" disabled class="topSignal"></textarea>
                                    <input id="hideContent1" type="hidden" />
                                    <input id="hideCossid1" type="hidden" />
                                    <input id="hideIP1" type="hidden" />
                                    </div>
                                <div style="float: left; padding: 4px" onclick="ShowSimulation('DivContent2','txtContent2','dc2div')">
                                    <textarea id="txtContent2" disabled class="topSignal"></textarea>
                                    <input id="hideContent2" type="hidden" />                                    
                                    <input id="hideCossid2" type="hidden" />
                                    <input id="hideIP2" type="hidden" />
                                    </div>
                                <div style="float: left; padding: 4px" onclick="ShowSimulation('DivContent3','txtContent3','dc3div')">
                                    <textarea id="txtContent3" disabled class="topSignal"></textarea>
                                    <input id="hideContent3" type="hidden" />
                                    <input id="hideCossid3" type="hidden" />
                                    <input id="hideIP3" type="hidden" />
                                    </div>
                                <div style="float: left; padding: 4px" onclick="ShowSimulation('DivContent4','txtContent4','dc4div')">
                                    <textarea id="txtContent4" disabled class="topSignal"></textarea>
                                    <input id="hideContent4" type="hidden" />
                                    <input id="hideCossid4" type="hidden" />
                                    <input id="hideIP4" type="hidden" />
                                    </div>
                                <div style="float: left; padding: 4px" onclick="ShowSimulation('DivContent5','txtContent5','dc5div')">
                                    <textarea id="txtContent5" disabled class="topSignal"></textarea>
                                    <input id="hideContent5" type="hidden" />
                                    <input id="hideCossid5" type="hidden" />
                                    <input id="hideIP5" type="hidden" />
                                    </div>
                            </td>
                        </tr>
                        <tr id="PhaseTRContent">
                            <td valign="top">
                                <div id="DivContent1" style="width: 710px;overflow:auto;display:none;">                                  	                         
                                </div>
                                <div id="DivContent2" style="width: 710px;overflow:auto;display:none;">                                 
                                </div>
                                <div id="DivContent3" style="width: 710px;overflow:auto;display:none;">                                    
                                </div>
                                <div id="DivContent4" style="width: 710px;overflow:auto;display:none;">                                   
                                </div>
                                <div id="DivContent5" style="width: 710px;overflow:auto;display:none;">                                    
                                </div>
                            </td>
                        </tr>
                    </table>
                </td>
            </tr>
        </table> 
   </div>
   </div>   
   </div>
</body>
<script type="text/javascript" src="jeasyui/jquery-1.7.2.min.js"></script>
<script type="text/javascript" src="jeasyui/jquery.easyui.min.js"></script>
<script type="text/javascript" src="jeasyui/datagrid-scrollview.js"></script>
<script type="text/javascript" src="js/common.js"></script>
<script type="text/javascript">
	var PreviousSelect="";
	var PreviousShowDiv="";
	var stepsecond = 5000;
	
	var TimerTotal;
	function ShowSimulation(areadiv,txtinter,prefix) {
		
		document.getElementById(areadiv).innerHTML = "";
				
		ClearTimer();
		if(document.getElementById(txtinter).value!=""){
    		paintcross(areadiv,txtinter,prefix);	
			TimerTotal = setInterval(function () {LoadLights(areadiv,txtinter,prefix)}, stepsecond);		                       
        }else{
        	alert("请选择......");
        	return;
        }
        		        
		if(PreviousShowDiv!=""){
		
        	$("#" + PreviousShowDiv).hide();
			$("#" + PreviousSelect).css("background","");
		}
		
        PreviousShowDiv = areadiv;
        PreviousSelect = txtinter;
        
        $("#" + areadiv).show();       
        
		$("#" + txtinter).css("background","#fbec88");		 	   
	}	
	
	function paintcross(areadiv,txtinter,prefix){
	  	var intersectionCount = document.getElementById(txtinter).value.split(',').length;
      	for (var i = 0; i < intersectionCount; i++) {
       			var signalip = document.getElementById("hideIP"+(i+1)).value.split(',')[i];//"192.168.0.77";
       			         	//信号机id
	            var hideidstr = txtinter.replace("txt","hide");		            
	            var hideid = document.getElementById(hideidstr).value.split(',')[i];
	            
	            //路口id
	           	var hidecossidindex = txtinter.replace("txtContent","");	            
	            var hidecossid = document.getElementById("hideCossid"+hidecossidindex).value.split(',')[i];//9163;	
			   
			    var ISectiontype;
			    var nroadcountin = 0;
			    var nroadcountout = 0;
			    var eroadcountin = 0;
			    var eroadcountout = 0;
			    var sroadcountin = 0;
			    var sroadcountout = 0;
			    var wroadcountin = 0;
			    var wroadcountout = 0;
				
				var interdivid = prefix + (i + 1);	     	 
			   
			    var params = {crossid:hidecossid};    			
				$.ajax({  
					async: false,
					url: "cross!GetLaneNum.action",
					data:params,
					success: function(data){  
					
						ISectiontype = data.shap;
						 
						for(var j=0;j<data.rows.length;j++){
							if(data.rows[j].direction=="north"){
								if(data.rows[j].isin=="1"){
									nroadcountin = data.rows[j].northNum;
								}else{
									nroadcountout = data.rows[j].northNum;
								}
							}
							if(data.rows[j].direction=="east"){
								if(data.rows[j].isin=="1"){
									eroadcountin = data.rows[j].eastNum;
								}else{
									eroadcountout = data.rows[j].eastNum;
									
								}
							}
							if(data.rows[j].direction=="south"){
								if(data.rows[j].isin=="1"){
									sroadcountin = data.rows[j].southNum;	            			
								}else{
									sroadcountout = data.rows[j].southNum;	            			
								}
							}
							if(data.rows[j].direction=="west"){
								if(data.rows[j].isin=="1"){
									wroadcountin = data.rows[j].westNum;	            			
								}else{
									wroadcountout = data.rows[j].westNum;	            			
								}
							}
						}
						
						//绘制道路		           	        								        		
        				PaintRoad(nroadcountin, nroadcountout, eroadcountin, eroadcountout,
  					  				sroadcountin, sroadcountout, wroadcountin, wroadcountout, 
           		  					ISectiontype, urlPrefix, interdivid, areadiv);
           		  					
           		  					
           		  		document.getElementById(interdivid).style.background = GetIntersectionShape(ISectiontype);	  
           		  		 		  					
					} 
				});
				
		}
	}

	function ClearTimer(){
		clearInterval(TimerTotal); 
	}
	
    function LoadLights(areadiv,txtinter,prefix) {	
    	    
    	var intersectionCount = document.getElementById(txtinter).value.split(',').length;
	
      	for (var i = 0; i < intersectionCount; i++) {
       		var signalip = document.getElementById("hideIP"+(i+1)).value.split(',')[i];//"192.168.0.77";
       		
	    	var url = 'communication!GetDataByIP.action?SignalIP='+signalip;
			$.post(url, function(sdata) {
								
				var dataarr = JSON.stringify(sdata);
				 
	            var interdivid = prefix + (i + 1);
					
	    		/*ChangeData(nroadcountin, nroadcountout, eroadcountin, eroadcountout,
   					  sroadcountin, sroadcountout, wroadcountin, wroadcountout, 
            		  ISectiontype, urlPrefix, interdivid,txtinter,prefix,areadiv,dataarr);*/
            	ChangeData(interdivid,dataarr);
			});
		}
    }    
    
    
    /*function ChangeData(nroadcountin, nroadcountout, eroadcountin, eroadcountout,
	   					  sroadcountin, sroadcountout, wroadcountin, wroadcountout, 
	            		  ISectiontype, urlPrefix, interdivid,txtinter,prefix,areadiv,sdata){*/
	function ChangeData(interdivid,sdata){
		//绘制道路		
		alert(sdata);           	        								        		
        /*PaintRoad(nroadcountin, nroadcountout, eroadcountin, eroadcountout,
  					  sroadcountin, sroadcountout, wroadcountin, wroadcountout, 
           		  ISectiontype, urlPrefix, interdivid, areadiv);
           
        document.getElementById(interdivid).style.background = GetIntersectionShape(ISectiontype);	*/
        //清除渠化信息					
		ClearHTML(interdivid);
		
		//设置渠化信息
		PainChannel(interdivid,sdata);	
					
		//显示路口		
        $("#" + interdivid).show();	
    }

	function ClearHTML(interdivid){	
		$("#"+ interdivid+"_nstraight").hide();
		$("#"+ interdivid+"_nleft").hide();
		$("#"+ interdivid+"_nright").hide();
		$("#"+ interdivid+"_nfootman").hide();
		$("#"+ interdivid+"_nbicycle").hide();
		$("#"+ interdivid+"_ntrun").hide();
		
		$("#"+ interdivid+"_estraight").hide();
		$("#"+ interdivid+"_eleft").hide();
		$("#"+ interdivid+"_eright").hide();
		$("#"+ interdivid+"_efootman").hide();
		$("#"+ interdivid+"_ebicycle").hide();
		$("#"+ interdivid+"_etrun").hide();
		
		$("#"+ interdivid+"_sstraight").hide();
		$("#"+ interdivid+"_sleft").hide();
		$("#"+ interdivid+"_sright").hide();
		$("#"+ interdivid+"_sfootman").hide();
		$("#"+ interdivid+"_sbicycle").hide();
		$("#"+ interdivid+"_strun").hide();
		
		$("#"+ interdivid+"_wstraight").hide();
		$("#"+ interdivid+"_wleft").hide();
		$("#"+ interdivid+"_wright").hide();
		$("#"+ interdivid+"_wfootman").hide();
		$("#"+ interdivid+"_wbicycle").hide();
		$("#"+ interdivid+"_wtrun").hide();
	}
	
    function GetIntersectionShape(ISectiontype) {
        var intersectionbgurl = "";
        switch (ISectiontype) {
            case "1": intersectionbgurl = "url(" + urlPrefix + "Image/Intersection/300/16-7-300.png) no-repeat"; break;
            case "2": intersectionbgurl = "url(" + urlPrefix + "Image/Intersection/300/16-5-300.png) no-repeat"; break;
            case "3": intersectionbgurl = "url(" + urlPrefix + "Image/Intersection/300/16-6-300.png) no-repeat"; break;
            case "4": intersectionbgurl = "url(" + urlPrefix + "Image/Intersection/300/16-3-300.png) no-repeat"; break;
            case "5": intersectionbgurl = "url(" + urlPrefix + "Image/Intersection/300/16-4-300.png) no-repeat"; break;
            case "6": intersectionbgurl = "url(" + urlPrefix + "Image/Intersection/300/16-1-300.png) no-repeat"; break;
            case "7": intersectionbgurl = "url(" + urlPrefix + "Image/Intersection/300/16-2-300.png) no-repeat"; break;
        }

        return intersectionbgurl;
    }
    
   function PainChannel(interdivid,lightarr) {   	        
          
            var tdid = "";		
            	
			for(var i=0;i<lightarr.length;i++){ 
				var dir;
				if(i<8){dir = 0;}
				else if(i>=8&&i<16){dir=1;}
				else if(i>=16&&i<24){dir=2;}
				else if(i>=24&&i<32){dir=3;}
							
            	switch(dir)
            	{
            		case 0:	           				
           				tdid = interdivid + "_n";
            		break;            	
            		case 1:	            			
           				tdid = interdivid + "_e";
            		break;
            		case 2:	            			
           				tdid = interdivid + "_s";
            		break;
            		case 3:	
           				tdid = interdivid + "_w";
            		break;
            		default:imgpath="";tdid="";
            		break;
            	}
            	
            	switch(lightarr[i])
            	{
            		 case "1": 	
            		 	tdid+="straight";
            		 break;
                     case "2": 
	                     tdid+="left"; 
                     break;
                     case "3": 
	                     tdid+="right"; 
                     break;
                     case "4": 
                		if(dir==0)
                			tdid = interdivid + "_nfootman";
                		if(dir==1)
                			tdid = interdivid + "_efootman";
                		if(dir==2)
                			tdid = interdivid + "_sfootman";
                		if(dir==3)
                			tdid = interdivid + "_wfootman";
                     break;
                     case "5": 
	                     tdid+="bicycle"; 
                     break;
                     case "6": 
	                     tdid+="trun"; 
                     break;
                     case "7": imgpath += "";tdid+=""; break;
                     case "0": imgpath += "";tdid+=""; break;
            	}	 
            			
				$("#" + tdid).show();  	
	 		} 	
     }
     
</script>
<script type="text/javascript">
    function PaintRoad(nroadcountin, nroadcountout, eroadcountin, eroadcountout,
     sroadcountin, sroadcountout, wroadcountin, wroadcountout, ISectiontype, urlPrefix, interdivid,tabContentDiv) {
	
		var northhtml = "";
		var easthtml = "";
		var southhtml = "";
		var westhtml = "";
		
        var vendhtml = "</tr></table>";
        var aendhtml = "</table>";

        var tdwidth = "";
        var tdheight = "";
        var borderright = "";
        // top
        var topSectionType;
        if ((ISectiontype == "3") || (ISectiontype == "7")) {
            //document.getElementById(interdivid + "_bottomCenterTD").innerHTML = "<div style=\"height:66px;width:100%;\">&nbsp;</div>";
            northhtml = "<div style=\"height:66px;width:100%;\">&nbsp;</div>";
        }
        else {

	        var tchtml = "<table id=\"" + interdivid + "_toptable\" style=\"height:66px;width:100%;border-collapse: collapse;" 
	        			 + topSectionType + "\" cellpadding=\"0\" " +
	               		 "align=\"center\" cellspacing=\"0\" border=\"0\"><tr>";
	
	        tdwidth =""; //"width:" + (135 / (nroadcountin + nroadcountout)) + "px;";
	
	        borderright = "border-right:1px solid White;";
	        for (var i = 0; i < nroadcountin; i++) {
	            if (i == (nroadcountin - 1)) borderright = "border-right:1px solid yellow;";
	            tchtml = tchtml
						+ "<td id=\"" + interdivid + "_topin" + i + "\" class=\"pic\" style=\"border-bottom:1px solid White;" 
						+ borderright + tdwidth + "\" align=\"center\" valign=\"bottom\">&nbsp;</td>";
	        }
	
	        for (var i = 0; i < nroadcountout; i++) {
	            borderright = "border-right:1px solid White;"
	            if (i == (nroadcountout - 1)) borderright = "border-right:none;";
	            tchtml = tchtml + "<td style=\"" + borderright + tdwidth + "\">&nbsp;</td>";
	        }
			
	        //document.getElementById(interdivid + "_topCenterTD").innerHTML = tchtml + vendhtml;
	        northhtml = tchtml + vendhtml;
		}


        // bottom
        var bottomSectionType;
        if ((ISectiontype == "2") || (ISectiontype == "7")) {
             //document.getElementById(interdivid + "_bottomCenterTD").innerHTML = "<div style=\"height:66px;width:100%;\">&nbsp;</div>";
             southhtml = "<div style=\"height:66px;width:100%;\">&nbsp;</div>";
        }
        else {
           
	        var tbhtml = "<table id=\"" + interdivid + "_bottomtable\" style=\"height:66px;width:100%;border-collapse: collapse;" 
	        			+ bottomSectionType + "\" " + "align=\"center\" cellpadding=\"0\" cellspacing=\"0\" border=\"0\"><tr>";
	
	        tdwidth = "";//"width:" + (135 / (sroadcountin + sroadcountout)) + "px;";
	
	        borderright = "border-right:1px solid White;";
	        for (var i = 0; i < sroadcountout; i++) {
	            if (i == (sroadcountout - 1)) borderright = "border-right:1px solid yellow;";
	            tbhtml = tbhtml
						+ "<td  style=\"" + borderright + tdwidth + "\">&nbsp;</td>";
	        }
	        for (var i = 0; i < sroadcountin; i++) {
	            borderright = "border-right:1px solid White;"
	            if (i == (sroadcountin - 1)) borderright = "border-right:none;";
	            tbhtml = tbhtml
						+ "<td id=\"" + interdivid + "_bottomin" + (sroadcountin - i - 1) 
						+ "\"  class=\"pic\"  style=\"border-top:1px solid White;" + borderright + tdwidth 
						+ "\" align=\"center\" valign=\"top\">&nbsp;</td>";
	        }
	
	        //document.getElementById(interdivid + "_bottomCenterTD").innerHTML = tbhtml + vendhtml;
			southhtml = tbhtml + vendhtml;
        }
        
        // left
        var leftSectionType;
        if ((ISectiontype == "5") || (ISectiontype == "6")) {
            //document.getElementById(interdivid + "_bottomCenterTD").innerHTML = "<div style=\"width:66px;height:130px;\">&nbsp;</div>";
            westhtml = "<div style=\"width:66px;height:130px;\">&nbsp;</div>";
        }
        else {

	        var clhtml = "";/*"<table id=\"" + interdivid + "_lefttable\" style=\"width:66px;border-collapse: collapse;" 
	        			+ leftSectionType + "\" cellpadding=\"0\" cellspacing=\"0\" border=\"0\">";*/
	        tdheight = "height:" + (133 / (wroadcountin + wroadcountout)) + "px;";
	
	        borderright = "border-bottom:1px solid White;";
	
	        for (var i = 0; i < wroadcountout; i++) {
	            if (i == (wroadcountout - 1)) borderright = "border-bottom:1px solid yellow;";
	            clhtml = clhtml
							+ "<div style=\"" + borderright + tdheight + "\"></div>";
	        }
	        for (var i = 0; i < wroadcountin; i++) {
	            borderright = "border-bottom:1px solid White;"
	            if (i == (wroadcountin - 1)) borderright = "border-bottom:none;";
	            clhtml = clhtml
							+ "<div id=\"" + interdivid + "_leftin" + (wroadcountout - i - 1) 
							+ "\" class=\"pic\"  style=\"border-right:1px solid White;" + borderright + tdheight 
							+ "\" align=\"right\" valign=\"middle\"></div>";
	        }
	        
	        //document.getElementById(interdivid + "_centerLeftTD").innerHTML = clhtml; //+ aendhtml;	        
	        westhtml = clhtml; //+ aendhtml;
		}

        // right
        var rightSectionType;
        if ((ISectiontype == "4") || (ISectiontype == "6")) {
            //document.getElementById(interdivid + "_bottomCenterTD").innerHTML = "<div style=\"width:66px;height:130px;\">&nbsp;</div>";
            easthtml = "<div style=\"width:66px;height:130px;\">&nbsp;</div>";
        }
        else {

	        var crhtml = ""/*"<table id=\"" + interdivid + "_righttable\" style=\"width:66px;border-collapse: collapse;" 
	        + rightSectionType + "\" cellpadding=\"0\" cellspacing=\"0\" border=\"0\">";*/
	
	        tdheight = "height:" + (133 / (eroadcountin + eroadcountout)) + "px;";
	
	        borderright = "border-bottom:1px solid White;";
	
	        for (var i = 0; i < eroadcountin; i++) {
	            if (i == (eroadcountin - 1)) borderright = "border-bottom:1px solid yellow;";
	            crhtml = crhtml
							+ "<div id=\"" + interdivid + "_rightin" + i 
							+ "\" class=\"pic\" style=\"border-left:1px solid White;" + borderright + tdheight 
							+ "\" align=\"left\" valign=\"middle\"></div>";
	        }
	        for (var i = 0; i < eroadcountout; i++) {
	            borderright = "border-bottom:1px solid White;"
	            if (i == (eroadcountout - 1)) borderright = "border-bottom:none;";
	            crhtml = crhtml
							+ "<div style=\"" + borderright + tdheight + "\"></div>";
	        }
	
	        //document.getElementById(interdivid + "_centerRightTD").innerHTML = crhtml; //+ aendhtml;
	        easthtml = crhtml; //+ aendhtml;
		}
		        
		//路口渠化信息
		var interstr = '<table class="PhaseTable" border="0" cellpadding="0" cellspacing="0" style="width: 133px;height: 133px;">'
		                   +'<tr><td colspan="5" valign="top" align="left" class="horizontal">'
		                   +'<img id="'+interdivid+'_nbicycle" alt="" src="Image/PhaseImage/North/north_bicycle_green.png" />'
		                   +'<img id="'+interdivid+'_nright" alt="" src="Image/PhaseImage/North/north_right_green.png" />'
		                   +'<img id="'+interdivid+'_nstraight" alt="" src="Image/PhaseImage/North/north_straight_green.png" />'
		                   +'<img id="'+interdivid+'_nleft" alt="" src="Image/PhaseImage/North/north_left_green.png" />'
		                   +'<img id="'+interdivid+'_ntrun" alt="" src="Image/PhaseImage/North/north_trun_green.png" />'
		                   +'</td><td rowspan="2" align="right" valign="top">'
		                   +'<img id="'+interdivid+'_ebicycle" alt="" src="Image/PhaseImage/East/east_bicycle_green.png" />'
		                   +'<div></div>'
		                   +'<img id="'+interdivid+'_eright"  alt="" src="Image/PhaseImage/East/east_right_green.png" />'
		                   +'<div></div>'
	                       +'<img id="'+interdivid+'_estraight"  alt="" src="Image/PhaseImage/East/east_straight_green.png" />'
	                       +'<div></div>'
	                       +'<img id="'+interdivid+'_eleft"  alt="" src="Image/PhaseImage/East/east_left_green.png" />'
	                       +'<div</div>'
	                       +'<img id="'+interdivid+'_etrun"  alt="" src="Image/PhaseImage/East/east_trun_green.png" />'
	                       +'</td></tr><tr>'
	                       +'<td rowspan="2" align="left" valign="bottom">'
	                       +'<img id="'+interdivid+'_wtrun"  alt="" src="Image/PhaseImage/West/west_trun_green.png" />'
	                       +'<div></div>'
	                       +'<img id="'+interdivid+'_wleft"  alt="" src="Image/PhaseImage/West/west_left_green.png" />'
	                       +'<div></div>'
	                       +'<img id="'+interdivid+'_wstraight"  alt="" src="Image/PhaseImage/West/west_straight_green.png" />'
	                       +'<div></div>'
	                       +'<img id="'+interdivid+'_wright"  alt="" src="Image/PhaseImage/West/west_right_green.png" />'
	                       +'<div></div>'
	                       +'<img id="'+interdivid+'_wbicycle"  alt="" src="Image/PhaseImage/West/west_bicycle_green.png" />'
	                       +'</td><td></td></tr><tr><td/>'
	                       +'<td colspan="4" valign="bottom" align="right" class="horizontalbottom" >'
	                       +'<img id="'+interdivid+'_sbicycle"  alt="" src="Image/PhaseImage/South/south_bicycle_green.png" />'
	                       +'<img id="'+interdivid+'_sright"  alt="" src="Image/PhaseImage/South/south_right_green.png" />'
	                       +'<img id="'+interdivid+'_sstraight"  alt="" src="Image/PhaseImage/South/south_straight_green.png" />'
	                       +'<img id="'+interdivid+'_sleft"  alt="" src="Image/PhaseImage/South/south_left_green.png" />'
	                       +'<img id="'+interdivid+'_strun"  alt="" src="Image/PhaseImage/South/south_trun_green.png" />'
	                       +'</td></tr></table>';		                                        
		
		//document.getElementById(interdivid + "_centercenterTD").innerHTML = interstr;
		
		//完整绘制
		var tabcontentdivstr = 
		'<div id="'+interdivid+'" class="areadiv">'
        +'<table cellpadding="0" cellspacing="0" border="0" align="center">'
        +'<tr><td></td><td></td>'
        +'<td id="'+interdivid+'_topCenterTD" align="left" valign="top">'
        + northhtml
        +'</td><td></td><td></td></tr>'
        +'<tr><td class="sidewalkH"></td><td></td>'
        +'<td id="'+interdivid+'_EastSideWalk" align="center">'
        +'<img id="'+interdivid+'_efootman"  alt="" src="Image/PhaseImage/East/east_footman_green.png" style="width:12px;height:12px;"/>'
        +'</td><td></td><td class="sidewalkH"></td></tr>'
        +'<tr><td id="'+interdivid+'_centerLeftTD" align="right" valign="middle">'
        + westhtml +'</td>'
        +'<td id="'+interdivid+'_NorthSideWalk" class="sidewalkV" align="center" valign="middle">'
        +'<img id="'+interdivid+'_nfootman"  alt="" src="Image/PhaseImage/North/north_footman_green.png" style="width:12px;height:12px;"/>'
        +'</td><td id="'+interdivid+'_centercenterTD" style="width: 133px; height: 133px;">'
        + interstr +'</td>'
        +'<td id="'+interdivid+'_SouthSideWalk" class="sidewalkV" align="center" valign="middle">'
        +'<img id="'+interdivid+'_sfootman"  alt="" src="Image/PhaseImage/South/south_footman_green.png" style="width:12px;height:12px;"/>'
        +'</td><td id="'+interdivid+'_centerRightTD" align="left" valign="middle">'
        + easthtml +'</td>'
        +'</tr><tr><td class="sidewalkH"></td><td></td>'
        +'<td id="'+interdivid+'_WestSideWalk" align="center">'
        +'<img id="'+interdivid+'_wfootman"  alt="" src="Image/PhaseImage/West/west_footman_green.png" style="width:12px;height:12px;"/>'
        +'</td><td></td><td class="sidewalkH"></td></tr>'
        +'<tr><td></td><td></td>'
        +'<td id="'+interdivid+'_bottomCenterTD" align="center" valign="top">'
        + southhtml
        +'</td><td></td><td></td></tr></table></div>';
     
        document.getElementById(tabContentDiv).innerHTML += tabcontentdivstr;
    }
</script>
<script type="text/javascript">
    function tabcolor(obj) {
        if (obj.id == 'divVideo') {
            document.getElementById("divVideo").className = "tabbright";
            document.getElementById("divPhase").className = "tabgray";
            
            $("#PhaseTR").hide();
            $("#PhaseTRContent").hide();
        } else if (obj.id == 'divPhase') {
            document.getElementById("divVideo").className = "tabgray";
            document.getElementById("divPhase").className = "tabbright";
            
            $("#PhaseTR").show();
            $("#PhaseTRContent").show();
        }
    }

    var lenght = 1;
    var urlPrefix = "";
    $(function () {
        LoadArea();
		$("#winpage").height($(document).height() - 35);  
		
		$("#DivContent1").height($(document).height() - 150);  
		$("#DivContent2").height($(document).height() - 150);  
		$("#DivContent3").height($(document).height() - 150);  
		$("#DivContent4").height($(document).height() - 150);  
		$("#DivContent5").height($(document).height() - 150);  
		
        urlPrefix = "";             
    });

    function LoadArea() {
        $('#areaul').tree({
            url: 'region!LoadSignalAndRegionTree.action',
            animate: true,
            iconCls: 'tree-area',
            checkbox: true,
            onlyLeafCheck: $(this).is(':checked'),
            onCheck: function (row, value) {
               	var signalid = row.id.split(':')[0];
               	var cossid = row.id.split(':')[1];
           		var signalname = row.text.split('--')[0];
               	var signalip = row.text.split('--')[1];
				getChecked(signalid,signalname,signalip,cossid,value);
            }
        });
    }
	    
    var index = 1;
    function getChecked(treeid,signalname,signalip,cossid,ischeck) {  
    	var allcheck = 0;
    	for(var i=0;i<5;i++){    		
    		if(document.getElementById("txtContent" + (i+1)).value.split(',').length>4){
    			 allcheck = allcheck+4;
    		}
    	}
    	if(allcheck==20){alert("最多查看20个信号机。");return;}
    	
    	var treetext = signalname+"--"+signalip;
    	for(var i=0;i<5;i++){    		
    		if(document.getElementById("txtContent" + (i+1)).value.indexOf(treetext)!=-1){
    			index = (i+1);   			
    			break;
    		}
    	}    
      
       if(document.getElementById("txtContent" + index).value.indexOf(treetext)==-1){
              		     
	       if(document.getElementById("txtContent" + index).value!=""){
		       document.getElementById("txtContent" + index).value += ",";   
		       document.getElementById("hideContent" + index).value += ","; 
		       document.getElementById("hideCossid" + index).value += ",";		       
		       document.getElementById("hideIP" + index).value += ",";   
	       }
	       
	       document.getElementById("txtContent" + index).value += treetext;    
	       document.getElementById("hideContent" + index).value += treeid;     
	       document.getElementById("hideCossid" + index).value += cossid;  
	       document.getElementById("hideIP" + index).value += signalip; 
       }
    	
       if(!ischeck){   		
       		var valueindex = -1;
       		for(var i=0;i<document.getElementById("txtContent" + index).value.split(',').length;i++){
       			if(treetext==document.getElementById("txtContent" + index).value.split(',')[i]){
       				valueindex = i;
       				break;
       			}
       		}
       		
       		if(valueindex != -1){ 		
	       			document.getElementById("txtContent" + index).value = 
	       				document.getElementById("txtContent" + index).value.replace((treetext+","),"");
	       	      		
	       			document.getElementById("hideContent" + index).value = 
	       				document.getElementById("hideContent" + index).value.replace((treeid+","),"");
	       					  
	       			document.getElementById("hideCossid" + index).value = 
	       				document.getElementById("hideCossid" + index).value.replace((cossid+","),"");
	       			      			
      				document.getElementById("hideIP" + index).value =
	       				document.getElementById("hideIP" + index).value.replace((signalip+","),"");
       			
       				document.getElementById("txtContent" + index).value = 
       					document.getElementById("txtContent" + index).value.replace(treetext,"");
       				
	       			document.getElementById("hideContent" + index).value = 
	       				document.getElementById("hideContent" + index).value.replace(treeid,"");
	       			
	       			document.getElementById("hideCossid" + index).value = 
	       				document.getElementById("hideCossid" + index).value.replace(cossid,"");	
	       			
	       			document.getElementById("hideIP" + index).value =
	       				document.getElementById("hideIP" + index).value.replace(signalip,"");				    	 
	       			
	       			var txtvalue = document.getElementById("txtContent" + index).value;	
	       			var lastIndex = txtvalue.lastIndexOf(',');
	       			var laststr = txtvalue.substring(lastIndex, txtvalue.length);
	       			
	       			if(laststr==","){	   			
		       			document.getElementById("txtContent" + index).value = 
	       					txtvalue.substring(0, lastIndex);
	       				
	       				lastIndex = document.getElementById("hideContent" + index).value.lastIndexOf(',');		       			
		       			document.getElementById("hideContent" + index).value = 
		       				document.getElementById("hideContent" + index).value.substring(0, lastIndex);
		       				
		       			lastIndex = document.getElementById("hideCossid" + index).value.lastIndexOf(',');	
		       			document.getElementById("hideCossid" + index).value = 
		       				document.getElementById("hideCossid" + index).value.substring(0, lastIndex);
		       					       			
      					lastIndex = document.getElementById("hideIP" + index).value.lastIndexOf(',');	
      					document.getElementById("hideIP" + index).value =
	       					document.getElementById("hideIP" + index).value.substring(0, lastIndex);	       					
	       			} 
	       			
	       			var divcount = $("#DivContent"+index+" .areadiv").length;
	       			if(divcount>0){	       				
       					$($("#DivContent"+index+" .areadiv")[valueindex]).remove();       					
       				}		 		       		
       		}
       }
       
		document.getElementById("txtContent" + index).title = 
			document.getElementById("txtContent" + index).value;   
                     
       if(document.getElementById("txtContent" + index).value!=""){        		
       		if(document.getElementById("txtContent" + index).value.split(',').length==4){
       			var flg = false;
       			for(var i=0;i<5;i++){    		
		    		if(document.getElementById("txtContent" + (i+1)).value.split(',').length<4){
		    			index = (i+1);  
		    			flg = true; 			
		    			break;
		    		}
		    	}
		    	if(!flg)index++;
       		} 
       } 
    }
</script>
</html>

