<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<%
	String path = request.getContextPath();
	session.setAttribute("moduleName", "module.simulation");
	String basePath = request.getScheme() + "://"
			+ request.getServerName() + ":" + request.getServerPort()
			+ path + "/";
%>

<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
    <title>路口仿真</title>
    <link rel="stylesheet" href="../../../CSS/stylesheets/css3buttonsedit.css" type="text/css" />
    <link rel="stylesheet" href="../../../jeasyui/thems/gray/easyui.css" type="text/css" />
    <link rel="stylesheet" href="../../../jeasyui/thems/icon.css" type="text/css" />
    <link rel="stylesheet" href="../../../CSS/jeasyui.css" type="text/css" />
    <link rel="stylesheet" href="../../../CSS/Common.css" type="text/css" />
    <link rel="stylesheet" href="../../../CSS/PublicUI.css" type="text/css" />
    <link rel="stylesheet" href="../../../CSS/ListPageStyle.css" type="text/css" />
    <script type="text/javascript" src="../../../jeasyui/jquery-1.7.2.min.js"></script>
    <script type="text/javascript" src="../../../jeasyui/jquery.easyui.min.js"></script>
    <SCRIPT src="../../../js/common.js" type="text/javascript"></SCRIPT>
    <style type="text/css">
        .noborder td
        {
            border: none;
        }
        #toptable
        {
            border-collapse: collapse;
        }
        #toptable td
        {
            border-left: 2px solid #ffffff;
            border-right: 2px solid #ffffff;
            width: 25px;
            text-align: center;
        }
        #bottomtable
        {
            border-collapse: collapse;
        }
        #bottomtable td
        {
            border-left: 2px solid #ffffff;
            border-right: 2px solid #ffffff;
            width: 25px;
            text-align: center;
        }
        #lefttable
        {
            border-collapse: collapse;
        }
        #lefttable td
        {
            border-top: 2px solid #ffffff;
            border-bottom: 2px solid #ffffff;
            height: 25px;
            text-align: center;
        }
        #righttable
        {
            border-collapse: collapse;
        }
        #righttable td
        {
            border-top: 2px solid #ffffff;
            border-bottom: 2px solid #ffffff;
            height: 25px;
            text-align: center;
        }
        #ISTD
        {
            width: 400px;
            height: 400px;
        }
    </style>
</head>
<body>
<div id="WinDiv" class="giswindow" title="路口满溢控制仿真" style="width: 1000px; vertical-align: top;">
	<div class="gisTitle">
		路口满溢控制仿真
	</div>
	<img alt="" src="../../../Image/right-close.png"
		style="float: right; cursor: pointer;" onclick="CloseWinAndFooter('oversimulation');" />
	<div style="clear: both;"></div>
<div id="winpage" class="alldiv">
	 	<div style="height: 8px; font-size: 1px;">
	    </div>
		<div style="margin:0 auto;width:780px;">
			<div>
		        <a href="javascript:startSimulation()" class="button" style="width: 95px"><span class="StartSimulation icon">
		        </span>开启路口仿真</a> 
		        <a href="javascript:stopSimulation()" class="button" style="width: 95px">
		        <span class="StopSimulation icon"></span>停止路口仿真</a>
	    	</div>
	    <div style="height: 8px; font-size: 1px;">
	    </div>
	         步长设置：<!-- <input type="text" id="txtStep" value="500" />  -->
	          <input id="txtStep" class="easyui-numberspinner" data-options="min:200,max:1000,required:true"
        style="width: 120px;"  value="500" /> 设置范围200~1000毫秒
	    <div style="height: 8px; font-size: 1px;">
	    </div>
	    <div style="width: 310px; float: left;">
	        <table id="ttsim">
	        </table>	        
	    </div>
	    <div style="width: 400px; height:400px;float: left; position:relative;">
	    	<canvas id="myCanvas" width="400px" height="400" style="position:absolute; left:0; top:0;z-index:10;">
	    	</canvas>        
	    	<table id="ISTD" cellpadding="0" cellspacing="0" border="0" align="center" >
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
		                            </td>
		                            <td>
		                            </td>
		                        </tr>
		                        <tr>
		                            <td id="lefttd4" width="21px" align="center" valign="middle">
		                            </td>
		                            <td style="width: 180px; height: 180px;">
		                            </td>
		                            <td id="righttd4" width="21px" align="center" valign="middle">
		                            </td>
		                        </tr>
		                        <tr>
		                            <td>
		                            </td>
		                            <td id="bottomtd4" height="21px" align="center" valign="middle">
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
	    </div>
	    <div style="clear: both;">
	    </div>   
	    <input type="hidden" id="BlockDir" value="1" />
		</div>    
    </div>
</body>
<script type="text/javascript">
     $(function(){
     	
		$("#winpage").height($(document).height() - 35);
		
       	CreateTable();

        LoadData();

        var ISectiontype = "1";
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
        
        var roadcount = 8;
        PaintRoad(roadcount,roadcount,roadcount,roadcount, ISectiontype, urlPrefix);
        
     });
     
     var ctxnorth;
     function ClearNorth(){
     	Car.ClaerRect(ctxnorth,150,0,30,400);
     }
     function CarMoveNorth()
     {    
         Car.SetCarStyle("../../../Image/Simulation/SimulationCar_NS.png");
         Car.timeCount = Car.timeCount+2;
         ctxnorth = Car.GetCanvasObject();
         Car.ClaerRect(ctxnorth,150,0,30,400);
         Car.NorthAndSouthStrightMove(ctxnorth,160,88,160,400);      
     } 
     
     var ctxsouth;
     function ClearSouth(){
     	Car.ClaerRect(ctxsouth,215,0,30,400);
     }
     function CarMoveSouth()
     {    
         Car.SetCarStyle("../../../Image/Simulation/SimulationCar_SN.png");
         Car.timeCount = Car.timeCount+2;
         ctxsouth = Car.GetCanvasObject();
         Car.ClaerRect(ctxsouth,215,0,30,400);
         Car.NorthAndSouthStrightMove(ctxsouth,230,310,230,0); 
     } 
     
     var ctxeast;
     function ClearEast(){
     	Car.ClaerRect(ctxeast,0,155,400,30);
     }
     function CarMoveEast()
     {    
         Car.SetCarStyle("../../../Image/Simulation/SimulationCar_EW.png");
         Car.timeCount = Car.timeCount+2;
         ctxeast = Car.GetCanvasObject();
         Car.ClaerRect(ctxeast,0,155,400,30);
         Car.WestAndEstStraightMove(ctxeast,310,160,0,160);    
     }
     var ctxwest;
     function ClearWest(){
     	Car.ClaerRect(ctxwest,0,225,400,30);
     }
     function CarMoveWest()
     {    
         Car.SetCarStyle("../../../Image/Simulation/SimulationCar_WE.png");
         Car.timeCount = Car.timeCount+2;
         ctxwest = Car.GetCanvasObject();
         Car.ClaerRect(ctxwest,0,225,400,30);
         Car.WestAndEstStraightMove(ctxwest,88,230,400,230);  
     }
     
       var  Car ={
          timeCount:0,
          img: new Image(),
          canvasWidth:400,
          canvasHeight:400,
          GetCanvasObject: function()
					          {
					             var c=document.getElementById("myCanvas");
							     return cxt=c.getContext("2d")
					          },
		  SetCarStyle: function(picUrl)
		                     {
		                        this.img.src=picUrl;
		                     },
		  ClaerRect:function(ctx)
		                     {
		                        ctx.clearRect(0, 0, this.canvasWidth,this.canvasHeight);
		                        ctx.save(); 
		                     },
          ClaerRect:function(ctx,leftpx,toppx,widthpx,heightpx)
				          {
				             ctx.clearRect(leftpx,toppx,widthpx,heightpx);
				             ctx.save(); 
				          },
		  ChangeCarPosition: function(ctx,startPointX,startPointY)
							  {
             					cxt.save(); 
            				    cxt.translate(startPointX, startPointY); 
             					cxt.drawImage(this.img, 0, 0);
           					    cxt.restore();
							  },
		  WestAndEstStraightMove: function(ctx,startPointX,startPointY,endPointX,endPointY)
		                     {     
		                           if(endPointX>startPointX)
		                           {   
			                            var distance =endPointX-startPointX;
			                          
			                            if(this.timeCount<distance)
			                            {
			                               this.ChangeCarPosition(ctx,startPointX+this.timeCount,startPointY);
			                            }  
			                            else{
			                                this.timeCount = 0;
			                                this.ChangeCarPosition(ctx,startPointX,startPointY);
			                            }
			                            
               					   }else
               					   {
               					       var distance =startPointX-endPointX;
               					        if(this.timeCount<distance)
			                            {
			                                this.ChangeCarPosition(ctx,startPointX-this.timeCount, startPointY);
			                            }  
			                            else{
			                                this.timeCount = 0;
			                                this.ChangeCarPosition(ctx,startPointX,startPointY);
			                            }      
               					   }
		                     },
		   NorthAndSouthStrightMove:function(ctx,startPointX,startPointY,endPointX,endPointY)
		                     {     
		                           if(endPointY>startPointY)
		                           {
			                            var distance =endPointY-startPointY
			                            if(this.timeCount<distance)
			                            {
			                                this.ChangeCarPosition(ctx,startPointX,startPointY+this.timeCount);
			                                
			                            }   
			                            else{
			                                this.timeCount = 0;
			                                this.ChangeCarPosition(ctx,startPointX,startPointY);
			                            }
			                           
               					   }else
               					   {
               					       var distance =startPointY-endPointY;
               					       if(this.timeCount<distance)
			                            {
			                                this.ChangeCarPosition(ctx,startPointX, startPointY-this.timeCount);
			                                
			                            }  
			                            else{
			                                this.timeCount = 0;
			                                this.ChangeCarPosition(ctx,startPointX,startPointY);
			                            } 
               					 
               					   }
		                     },
		 
		    westLeftMove:function(ctx,startPointX,startPointY,endPointX,endPointY)
		                     {     
		                            var distance =startPointY-endPointY        
		               			       if(this.timeCount<distance)
			                            {
			                                 this.ChangeCarPosition(ctx,startPointX+this.timeCount,startPointY-this.timeCount);
			                            }  
			                             else{
			                                this.timeCount = 0;
			                                this.ChangeCarPosition(ctx,startPointX,startPointY);
			                            } 
		                     },
		    eastLeftMove : function(ctx,startPointX,startPointY,endPointX,endPointY)
		                     {     
		                            var distance =endPointY-startPointY
		                             if(this.timeCount<distance)
			                            {
			                                  this.ChangeCarPosition(ctx,startPointX-this.timeCount,startPointY+this.timeCount);
			                                
			                            }  else{
			                                this.timeCount = 0;
			                                this.ChangeCarPosition(ctx,startPointX,startPointY);
			                            } 
			                           
		                     },
		    northLeftMove :function(ctx,startPointX,startPointY,endPointX,endPointY)
		                     {     
		                            var distance =endPointY-startPointY
		                            if(this.timeCount<distance)
			                            {
			                                 this.ChangeCarPosition(ctx,startPointX+this.timeCount,startPointY+this.timeCount);
			                                
			                            } 
			                             else{
			                                this.timeCount = 0;
			                                this.ChangeCarPosition(ctx,startPointX,startPointY);
			                            } 

		                     },
		    southLeftMove: function(ctx,startPointX,startPointY,endPointX,endPointY)
		                     {     
		                             var distance =startPointY-endPointY
		                               if(this.timeCount<distance)
			                            {
			                                  this.ChangeCarPosition(startPointX-this.timeCount,startPointY-this.timeCount);    
			                            }   
			                            else{
			                                this.timeCount = 0;
			                                this.ChangeCarPosition(ctx,startPointX,startPointY);
			                            }          
		                     }

     }
    </script>
<script type="text/javascript">
	var timerNorth;
	var timerSouth;
	var timerWest;
	var timerEast;
	
    var ellight = 0;
    var edlight = 0;
    var nllight = 0;
    var ndlight = 0;
    var sllight = 0;
    var sdlight = 0;
    var wllight = 0;
    var wdlight = 0;
    
    var carsetp = 50;
    function SetAlertLight() {
        var alertcolor;
        var lightcolor;

        //北 直行
        lightcolor = ndlight;
        if (lightcolor == 0) {
            alertcolor = "red";
            if(document.getElementById("toptd3").innerHTML.indexOf("NorthStraight.png")==-1){
            	document.getElementById("toptd3").innerHTML = "";
            }
            
        } else if (lightcolor == 1) {
            alertcolor = "green";
            document.getElementById("toptd3").innerHTML = 
            "<img src='../../../Image/PhaseImage/North/north_straight_green.png' />";
							
			timerNorth= setInterval(CarMoveNorth,carsetp);
			
        } else {
            alertcolor = "yellow";
            
			timerNorth= setInterval(CarMoveNorth,carsetp);
			
            if(document.getElementById("toptd3").innerHTML.indexOf("NorthStraight.png")==-1){
            	document.getElementById("toptd3").innerHTML = "";
            }
        }
        document.getElementById("toptd3").style.background = alertcolor;

        //北 左转
        lightcolor = nllight;
        if (lightcolor == 0) {
            alertcolor = "red";
          	if(document.getElementById("toptd2").innerHTML.indexOf("NorthLeft.png")==-1){
            	document.getElementById("toptd2").innerHTML = "";
            }
        } else if (lightcolor == 1) {
            alertcolor = "green";
            document.getElementById("toptd2").innerHTML = 
            "<img src='../../../Image/PhaseImage/North/north_left_green.png' />";
            
			ClearNorth();		
			
        } else {
            alertcolor = "yellow";
            if(document.getElementById("toptd2").innerHTML.indexOf("NorthLeft.png")==-1){
            	document.getElementById("toptd2").innerHTML = "";
            }
        }
        document.getElementById("toptd2").style.background = alertcolor;

        //东 直行
        lightcolor = edlight;
        if (lightcolor == 0) {
            alertcolor = "red";
            if(document.getElementById("righttd2").innerHTML.indexOf("EastStraight.png")==-1){
            	document.getElementById("righttd2").innerHTML = "";
            }
        } else if (lightcolor == 1) {
            alertcolor = "green";
            document.getElementById("righttd2").innerHTML = 
            "<img src='../../../Image/PhaseImage/East/east_straight_green.png' style=\"float:left;\"/>";
			
			timerEast= setInterval(CarMoveEast,carsetp);
        	
        } else {
            alertcolor = "yellow";
            
			timerEast= setInterval(CarMoveEast,carsetp);
			
            if(document.getElementById("righttd2").innerHTML.indexOf("EastStraight.png")==-1){
            	document.getElementById("righttd2").innerHTML = "";
            }
        }
        document.getElementById("righttd2").style.background = alertcolor;

        //东 左转
        lightcolor = ellight;
        if (lightcolor == 0) {
            alertcolor = "red";
           	if(document.getElementById("righttd3").innerHTML.indexOf("EastLeft.png")==-1){
            	document.getElementById("righttd3").innerHTML = "";
            }
        } else if (lightcolor == 1) {
            alertcolor = "green";
            document.getElementById("righttd3").innerHTML = 
            "<img src='../../../Image/PhaseImage/East/east_left_green.png' style=\"float:left;\"/>";
			
			ClearEast();
			
        } else {
            alertcolor = "yellow";
            if(document.getElementById("righttd3").innerHTML.indexOf("EastLeft.png")==-1){
            	document.getElementById("righttd3").innerHTML = "";
            }
        }
        document.getElementById("righttd3").style.background = alertcolor;

        //南 直行
        lightcolor = sdlight;
        if (lightcolor == 0) {
            alertcolor = "red";
            if(document.getElementById("bottomtd3").innerHTML.indexOf("SouthStraight.png")==-1){
            	document.getElementById("bottomtd3").innerHTML = "";
            }
        } else if (lightcolor == 1) {
            alertcolor = "green";
            document.getElementById("bottomtd3").innerHTML = 
            "<img src='../../../Image/PhaseImage/South/south_straight_green.png' />";
            
			timerSouth= setInterval(CarMoveSouth,carsetp);
			
        } else {
            alertcolor = "yellow";
            
			timerSouth= setInterval(CarMoveSouth,carsetp);
			
            if(document.getElementById("bottomtd3").innerHTML.indexOf("SouthStraight.png")==-1){
            	document.getElementById("bottomtd3").innerHTML = "";
            }
        }
        document.getElementById("bottomtd3").style.background = alertcolor;

        //南 左转
        lightcolor = sllight;
        if (lightcolor == 0) {
            alertcolor = "red";
            if(document.getElementById("bottomtd2").innerHTML.indexOf("SouthLeft.png")==-1){
            	document.getElementById("bottomtd2").innerHTML = "";
            }
        } else if (lightcolor == 1) {
            alertcolor = "green";
            document.getElementById("bottomtd2").innerHTML = 
            "<img src='../../../Image/PhaseImage/South/south_left_green.png' />";
			
			ClearSouth();
			
        } else {
            alertcolor = "yellow";
            if(document.getElementById("bottomtd2").innerHTML.indexOf("SouthLeft.png")==-1){
            	document.getElementById("bottomtd2").innerHTML = "";
            }            
        }
        document.getElementById("bottomtd2").style.background = alertcolor;

        //西 直行
        lightcolor = wdlight;
        if (lightcolor == 0) {
            alertcolor = "red";
           	if(document.getElementById("lefttd3").innerHTML.indexOf("WestStraight.png")==-1){
            	document.getElementById("lefttd3").innerHTML = "";
            }
        } else if (lightcolor == 1) {
            alertcolor = "green";
            document.getElementById("lefttd3").innerHTML = 
            "<img src='../../../Image/PhaseImage/West/west_straight_green.png' style=\"float:right;\"/>";
			
			timerWest= setInterval(CarMoveWest,carsetp);
			
        } else {
            alertcolor = "yellow";
            
			timerWest= setInterval(CarMoveWest,carsetp);
			
            if(document.getElementById("lefttd3").innerHTML.indexOf("WestStraight.png")==-1){
            	document.getElementById("lefttd3").innerHTML = "";
            }
        }
        document.getElementById("lefttd3").style.background = alertcolor;

        //西 左转
        lightcolor = wllight;
        if (lightcolor == 0) {
            alertcolor = "red";
            if(document.getElementById("lefttd2").innerHTML.indexOf("WestLeft.png")==-1){
            	document.getElementById("lefttd2").innerHTML = "";
            }
        } else if (lightcolor == 1) {
            alertcolor = "green";
            document.getElementById("lefttd2").innerHTML = 
            "<img src='../../../Image/PhaseImage/West/west_left_green.png' style=\"float:right;\"/>";
			
			ClearWest();
			
        } else {
            alertcolor = "yellow";
            if(document.getElementById("lefttd2").innerHTML.indexOf("WestLeft.png")==-1){
            	document.getElementById("lefttd2").innerHTML = "";
            }
        }
        document.getElementById("lefttd2").style.background = alertcolor;
    }


    var elblock = '0';
    var edblock = '0';
    var nlblock = '0';
    var ndblock = '0';
    var slblock = '0';
    var sdblock = '0';
    var wlblock = '0';
    var wdblock = '0';
    
//北出口（南直行、西左转） 东出口（西直行、北左转） 西出口（东直行、南左转） 南出口（北直行、东左转）
    function simu() {
        var url = 'controlsimulate!Simulateone.action';

        var tdata = $('#ttsim').datagrid('getData');
        ndblock = tdata.rows[3].ck;
        nlblock = tdata.rows[1].ck;
        edblock = tdata.rows[2].ck;
        elblock = tdata.rows[3].ck;
        sdblock = tdata.rows[0].ck;
        slblock = tdata.rows[2].ck;
        wdblock = tdata.rows[1].ck;
        wlblock = tdata.rows[0].ck;

        var params = {
            elblock: elblock,
            edblock: edblock,
            nlblock: nlblock,
            ndblock: ndblock,
            slblock: slblock,
            sdblock: sdblock,
            wlblock: wlblock,
            wdblock: wdblock
        };

        $.post(url, params, function (data) {
            ellight = data.ellight;
            edlight = data.edlight;
            nllight = data.nllight;
            ndlight = data.ndlight;
            sllight = data.sllight;
            sdlight = data.sdlight;
            wllight = data.wllight;
            wdlight = data.wdlight;
  
        	
        	clearInterval(timerNorth); 
        	clearInterval(timerSouth);  
	        clearInterval(timerWest); 
	        clearInterval(timerEast);    

            SetAlertLight();
        });
    }
    
    var mytimerVar;
    var stepsecond ;
    function startSimulation() {
    	
		stepsecond = document.getElementById("txtStep").value;
		
		//stepsecond = (stepsecond==""?"500":stepsecond);
		carsetp = 20;
        mytimerVar = setInterval(function () { simu() }, stepsecond);
    }
    function stopSimulation() {
        clearInterval(mytimerVar);  
                
        clearInterval(timerNorth); 
        clearInterval(timerSouth); 
        clearInterval(timerWest); 
        clearInterval(timerEast);        
    }
</script>
<script type="text/javascript">

    function ableFormatter(value) {
      	var rows = $('#ttsim').datagrid('getRows');
      	
        var s;
        if (value == '1') {
            s = '<img src="../../../Image/Enable32.png" height="24px" width="24px" />';
                      
            var blocktd = "";
            var blockimg = "";
            var cleardir = "";
            switch(rows[lastIndex].direction){
            	case "南出口":
            		cleardir = "N";
            		blocktd = "ssovertd";
            		blockimg = "<img src='../../../Image/Intersection/BlockOver/NorthStraight.png' style='height:80px;width:22px;' />";
            	break;
            	case "东出口":
            		blocktd = "elovertd";
            		blockimg = "<img src='../../../Image/Intersection/BlockOver/WestLeft.png' />";
            	break;
            	case "西出口":
            		cleardir = "E";
            		blocktd = "wsovertd";
            		blockimg = "<img src='../../../Image/Intersection/BlockOver/EastStraight.png' />";
            	break;
            	
            	case "北出口":
            		cleardir = "S";
            		blocktd = "nsovertd";
            		blockimg = "<img src='../../../Image/Intersection/BlockOver/SouthStraight.png' />";
            	break;
            	
            }
            
            if(document.getElementById(blocktd)!=undefined){
            	document.getElementById(blocktd).innerHTML = blockimg;
            	switch(cleardir){
            		case "N": ClearNorth(); break;
            		case "E": ClearEast(); break;
            		case "S": ClearSouth(); break;
            		case "W": ClearWest(); break;
            	}
            }
            
            switch(rows[lastIndex].direction){
            	
            	case "南出口":
            		blocktd = "slovertd";
            		blockimg = "<img src='../../../Image/Intersection/BlockOver/NorthLeft.png' />";
            	break;            	
            	case "西出口":
            		blocktd = "wlovertd";
            		blockimg = "<img src='../../../Image/Intersection/BlockOver/EastLeft.png' />";
            	break;
            	case "东出口":
            		cleardir = "W";
            		blocktd = "esovertd";
            		blockimg = "<img src='../../../Image/Intersection/BlockOver/WestStraight.png' />";
            	break;
            	case "北出口":
            		blocktd = "nlovertd";
            		blockimg = "<img src='../../../Image/Intersection/BlockOver/SouthLeft.png' />";
            	break;
            }
            
            if(document.getElementById(blocktd)!=undefined){
            	document.getElementById(blocktd).innerHTML = blockimg;
            	switch(cleardir){
            		case "N": ClearNorth(); break;
            		case "E": ClearEast(); break;
            		case "S": ClearSouth(); break;
            		case "W": ClearWest(); break;
            	}
            }
        }
        else {
            s = '<img src="../../../Image/Disable32_1.png" height="24px" width="24px" />';
            
            var blocktd="";
            //switch(rows[lastIndex].direction){
            //	case "北直行":
            //		blocktd = "ssovertd";
            //	break;
            //	case "北左转":
            //		blocktd = "elovertd";
            //	break;
            //	case "东直行":
            //		blocktd = "wsovertd";
            //	break;
            //	case "东左转":
            //		blocktd = "slovertd";
            //	break;
            ///	case "南直行":
            //		blocktd = "nsovertd";
            //	break;
            //	case "南左转":
            //		blocktd = "wlovertd";
            //	break;
            //	case "西直行":
            //		blocktd = "esovertd";
            //	break;
            //	case "西左转":
            //		blocktd = "nlovertd";
            //	break;
            //}
            
            switch(rows[lastIndex].direction){
            	case "南出口":
            		blocktd = "ssovertd";
            	break;
            	case "东出口":
            		blocktd = "elovertd";
            	break;
            	case "西出口":
            		blocktd = "wsovertd";
            	break;
            	
            	case "北出口":
            		blocktd = "nsovertd";
            	break;            	
            }
            
            if(document.getElementById(blocktd)!=undefined)
            	document.getElementById(blocktd).innerHTML = "";
            switch(rows[lastIndex].direction){
            	case "南出口":
            		blocktd = "slovertd";
            	break;
            	case "西出口":
            		blocktd = "wlovertd";
            	break;
            	case "东出口":
            		blocktd = "esovertd";
            	break;
            	case "北出口":
            		blocktd = "nlovertd";
            	break;
            }  	
            if(document.getElementById(blocktd)!=undefined)
            	document.getElementById(blocktd).innerHTML = ""; 	
        }
        return s;
    }

    var lastIndex = 0;
    function CreateTable() {
        $('#ttsim').datagrid(
			{
			    title: '前方堵塞方向',
			    width: 300,
			    height: 360,
			    fitColumns: false,
			    rownumbers: true,
			    singleSelect: true,
			    columns: [[{
			        field: 'direction',
			        title: '阻塞方向',
			        width: 120
			    }, {
			        field: 'ck',
			        title: '阻塞',
			        align: 'center',
			        width: 100,
			        formatter: ableFormatter,
			        editor: {
			            type: 'checkbox',
			            options: {
			                on: '1',
			                off: '0'
			            }
			        }
			    }
				]],
			    onClickRow: function (rowIndex,rowData) {
			        $('#ttsim').datagrid('endEdit',lastIndex);
			        $('#ttsim').datagrid('beginEdit',rowIndex);
			        lastIndex = rowIndex;
			    }
			});
    }
    var initdata;
    function LoadData() {
        initdata = '{';
        initdata += '"total":"4",';
        initdata += '"rows":[';
        initdata += '{"direction":"北出口","ck":"0"},';
        //initdata += '{"direction":"北左转","ck":"0"},';
        initdata += '{"direction":"东出口","ck":"0"},';
        //initdata += '{"direction":"东左转","ck":"0"},';
        initdata += '{"direction":"南出口","ck":"0"},';
        //initdata += '{"direction":"南左转","ck":"0"},';
        initdata += '{"direction":"西出口","ck":"0"}';
        //initdata += '{"direction":"西左转","ck":"0"}';
        initdata += ']}';
        
        $('#ttsim').datagrid("loadData", JSON.parse(initdata));
    }
</script>
<script type="text/javascript">
    function PaintRoad(nroadcount,eroadcount,sroadcount,wroadcount, ISectiontype, urlPrefix) {

        var vendhtml = "</tr></table>";
        var aendhtml = "</table>";
        // top
         if ((ISectiontype == "3")||(ISectiontype == "7")) {
                document.getElementById("topCenterTD").innerHTML = "&nbsp;";                                
         }else{
            var tchtml = "<table id=\"toptable\" style=\"height:90px;width:180px;\" cellpadding=\"0\" align=\"center\" cellspacing=\"0\" border=\"0\"><tr>";
            for (var i = 0; i < nroadcount; i++) {
                if (i < nroadcount / 2) {
                    if (i == 0) {
                        tchtml = tchtml
							+ "<td style=\"border-bottom:2px solid White;border-left:none;\">&nbsp;</td>";
                    } else if (i == nroadcount / 2 - 2)  {
                        tchtml = tchtml
							+ "<td id=\"toptd3\" align=\"center\" valign=\"bottom\" style=\"border-bottom:2px solid White;\">&nbsp;</td>";
                    } else if (i == nroadcount / 2 - 1) {
                        tchtml = tchtml
							+ "<td id=\"toptd2\" valign=\"bottom\" align=\"center\" style=\"border-bottom:2px solid White;border-right:2px solid yellow;\">&nbsp;</td>";
                    }  else {
                        tchtml = tchtml
							+ "<td style=\"border-bottom:2px solid White;\">&nbsp;</td>";
                    }
                } else if (i == nroadcount - 3) {
                    tchtml = tchtml
						+ "<td id=\"nsovertd\" valign=\"bottom\">&nbsp;</td>";
                }else if (i == nroadcount/2) {
                    tchtml = tchtml
						+ "<td id=\"nlovertd\" valign=\"bottom\">&nbsp;</td>";
                } else if (i == nroadcount - 1) {
                    tchtml = tchtml
						+ "<td style=\"border-right:none;\">&nbsp;</td>";
                } else {
                    tchtml = tchtml
						+ "<td>&nbsp;</td>";
                }
            }

            document.getElementById("topCenterTD").innerHTML = tchtml + vendhtml;

        }

        // bottom
        if ((ISectiontype == "2")||(ISectiontype == "7")) {
            	document.getElementById("bottomCenterTD").innerHTML ="&nbsp;";               
        }else{            	
            var tbhtml = "<table id=\"bottomtable\" style=\"height:90px;width:180px;\" align=\"center\" cellpadding=\"0\" cellspacing=\"0\" border=\"0\"><tr>";
            for (var i = 0; i < sroadcount; i++) {
                if (i < sroadcount / 2) {
                    if (i == 0) {
                        tbhtml = tbhtml
							+ "<td style=\"border-left:none;\">&nbsp;</td>";
                    } else if (i == 1) {
                        tbhtml = tbhtml
							+ "<td>&nbsp;</td>";
                    } else if (i == sroadcount / 2 - 1) {
                        tbhtml = tbhtml
						+ "<td id=\"slovertd\" valign=\"top\" style=\"border-right:2px solid yellow;\">&nbsp;</td>";
                    } else if (i == sroadcount / 2 - 2){
                        tbhtml = tbhtml
						+ "<td id=\"ssovertd\" valign=\"top\">&nbsp;</td>";
                    }
                     else {
                        tbhtml = tbhtml
						+ "<td>&nbsp;</td>";
                    }
                } else {
                    if (i == sroadcount / 2) {
                        tbhtml = tbhtml
						+ "<td id=\"bottomtd2\" valign=\"top\" style=\"border-top:2px solid White;\"></td>";
                    } else if (i == sroadcount / 2 + 1) {
                        tbhtml = tbhtml
						+ "<td id=\"bottomtd3\" valign=\"top\" style=\"border-top:2px solid White;\"></td>";
                    } else if (i == sroadcount - 1) {
                        tbhtml = tbhtml
						+ "<td style=\"border-top:2px solid White;border-right:none;\"></td>";
                    } else {
                        tbhtml = tbhtml
						+ "<td style=\"border-top:2px solid White;\"></td>";
                    }
                }
            }

            document.getElementById("bottomCenterTD").innerHTML = tbhtml + vendhtml;

        }

        // left
        if ((ISectiontype == "5")||(ISectiontype == "6")) {
            	document.getElementById("centerLeftTD").innerHTML = "&nbsp;";              
        }else{
            var clhtml = "<table id=\"lefttable\" style=\"width:90px;height:180px;\" cellpadding=\"0\" cellspacing=\"0\" border=\"0\">";
            var rowheight = "height:" + (180 / wroadcount) + "px;";

            for (var i = 0; i < wroadcount; i++) {
                if (i < wroadcount / 2) {
                    if (i == 0) {
                        clhtml = clhtml
							+ "<tr><td style=\"border-top:none;" + rowheight + "\">&nbsp;</td></tr>";
                    } else if (i == 1) {
                        clhtml = clhtml
							+ "<tr><td style=\"" + rowheight + "\">&nbsp;</td></tr>";
                    } else if (i == wroadcount / 2 - 1) {
                        clhtml = clhtml
							+ "<tr><td id=\"wlovertd\" align=\"right\" style=\"border-bottom:2px solid yellow;" + rowheight + "\">&nbsp;</td></tr>";
                    }else if (i == wroadcount / 2 - 2) {
                        clhtml = clhtml
							+ "<tr><td id=\"wsovertd\" align=\"right\" style=\"" + rowheight + "\">&nbsp;</td></tr>";
                    } else {
                        clhtml = clhtml
							+ "<tr><td style=\"" + rowheight + "\">&nbsp;</td></tr>";
                    }
                } else {
                    if (i == wroadcount / 2) {
                        clhtml = clhtml
						+ "<tr><td id=\"lefttd2\" align=\"right\" style=\"border-right:2px solid White;" + rowheight + "\">&nbsp;</td></tr>";
                    } else if (i == wroadcount / 2 + 1) {
                        clhtml = clhtml
						+ "<tr><td id=\"lefttd3\" align=\"right\" style=\"border-right:2px solid White;" + rowheight + "\">&nbsp;</td></tr>";
                    } else if (i == wroadcount - 1) {
                        clhtml = clhtml
						+ "<tr><td style=\"border-right:2px solid White;border-bottom:none;" + rowheight + "\">&nbsp;</td></tr>";
                    } else {
                        clhtml = clhtml
						+ "<tr><td style=\"border-right:2px solid White;" + rowheight + "\">&nbsp;</td></tr>";
                    }
                }
            }

            document.getElementById("centerLeftTD").innerHTML = clhtml + aendhtml;

        } 

        // right
        if ((ISectiontype == "4")||(ISectiontype == "6")) {
            	document.getElementById("centerRightTD").innerHTML = "&nbsp;";
        }else{
            var crhtml = "<table id=\"righttable\" style=\"width:90px;height:180px;\" cellpadding=\"0\" cellspacing=\"0\" border=\"0\">";
            var rowheight = "height:" + (180 / eroadcount) + "px;";

            for (var i = 0; i < eroadcount; i++) {
                if (i < eroadcount / 2) {
                    if (i == 0) {
                        crhtml = crhtml
							+ "<tr><td style=\"border-left:2px solid White;border-top:none;" + rowheight + "\">&nbsp;</td></tr>";
                    } else if (i == eroadcount / 2 - 2) {
                        crhtml = crhtml
							+ "<tr><td id=\"righttd2\" align=\"left\" style=\"border-left:2px solid White;" + rowheight + "\">&nbsp;</td></tr>";
                    } else if (i == eroadcount / 2 - 1){
                        crhtml = crhtml
							+ "<tr><td id=\"righttd3\" align=\"left\" style=\"border-left:2px solid White;border-bottom:2px solid yellow;" + rowheight + "\">&nbsp;</td></tr>";
                    }  else {
                        crhtml = crhtml
							+ "<tr><td style=\"border-left:2px solid White;" + rowheight + "\"></td>&nbsp;</tr>";
                    }
                } else {
                    if (i == eroadcount / 2) {
                        crhtml = crhtml
						+ "<tr><td id=\"elovertd\" style=\"" + rowheight + "\">&nbsp;</td></tr>";
                    } else if (i == eroadcount / 2 + 1) {
                        crhtml = crhtml
						+ "<tr><td id=\"esovertd\" align=\"left\" style=\"" + rowheight + "\">&nbsp;</td></tr>";
                    }
                    else if (i == eroadcount / 2 + 2) {
                        crhtml = crhtml
						+ "<tr><td align=\"left\" style=\"" + rowheight + "\">&nbsp;</td></tr>";
                    } else if (i == eroadcount - 1) {
                        crhtml = crhtml
							+ "<tr><td style=\"border-bottom:none;" + rowheight + "\"></td></tr>";
                    } else {
                        crhtml = crhtml
							+ "<tr><td style=\"" + rowheight + "\"></td></tr>";
                    }
                }
            }

            document.getElementById("centerRightTD").innerHTML = crhtml + aendhtml;

        }
    }
</script>
</html>