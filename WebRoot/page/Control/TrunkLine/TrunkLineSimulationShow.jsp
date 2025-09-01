<%@ page contentType="text/html; charset=gb2312"%>
<%@ page language="java" import="java.util.*" pageEncoding="gb2312"%>
<%
	String path = request.getContextPath();
%>
<!DOCTYPE html>
<html>
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=GB2312">
		<title>干线协调方案仿真</title>
		<link href="../../../CSS/MasterCss.css" rel="stylesheet" type="text/css" />
		<link rel="stylesheet" href="../../../jeasyui/thems/gray/easyui.css" type="text/css"></link>
		<link rel="stylesheet" href="../../../jeasyui/thems/icon.css" type="text/css"></link>
		<link rel="stylesheet" href="../../../CSS/jeasyui.css" type="text/css"></link>
		<link rel="stylesheet" type="text/css" href="../../../CSS/PublicUI.css">
		<link rel="stylesheet" href="../../../CSS/Common.css" type="text/css"></link>
		<link rel="stylesheet" type="text/css" href="../../../CSS/stylesheets/css3buttons.css">
		<link rel="stylesheet" href="../../../CSS/stylesheets/simulation.css" type="text/css"></link>
        <style type="text/css">
            .phaseArea
            {
               width:40px; 
               height:40px;
               text-align:center;
            }
        </style>
	</head>
	<body style="background: white;overflow-x:hidden;overflow-y:scroll" >
			<table  border="0" cellspacing="0" cellpadding="0"
				align="center" width="1000px">
				<tr>
					<td class="emptyRowHeight" colspan="3"></td>
				</tr>
				<tr>
					<td width="60px"></td>
					<td>
					    <table width="100%" border="0" cellspacing="0" cellpadding="0"align="center">
								<tr>
									<td width="80px" align="left">
										绿波速度：
									</td>
									<td  align="left">
									  <input id="cc" name="region" value="请选择"> 
									</td>
								</tr>
					   </table>
					</td>
					<td width="60px"></td>
				</tr>
				<tr>
					<td class="emptyRowHeight" colspan="3"></td>
				</tr>
				<tr>
					<td width="60px"></td>
					<td>
						<div class="Simulation_header_bg">
							<table width="100%" border="0" cellspacing="0" cellpadding="0"
								align="center">
								<tr>
									<td width="100%" align="left">
										<div class="Simulation_header_inbg">
											干线协调方案仿真
											<br />
											<br />
											干线路口：<span id="tcorss"></span>
											<br />
										</div>
									</td>
								</tr>
							</table>
						</div>
					</td>
					<td width="60px"></td>
				</tr>
				<tr>
					<td class="emptyRowHeight" colspan="3"></td>
				</tr>
				<tr>
					<td width="60px"></td>
					<td align="left">
							<table width="680px" border="0" cellspacing="0" cellpadding="0">
								<tr>
									<td width="50px">
										速度：
									</td>
									<td id="carRate" width="50px" style="color:red"></td>
									<td width="50px">
										(米/秒)
									</td>
									  <td width="105px">
										&nbsp;&nbsp;据上一路口距离:
									</td>
									<td id="carLastDistance" width="50px" style="color:red"></td>
									<td width="20px">
										(米)
									</td>
									<td width="105px">
										&nbsp;&nbsp;&nbsp;&nbsp;据下一路口距离:
									</td>
									<td id="carNextDistance" width="50px" style="color:red"></td>
									<td width="20px">
										(米)
									</td>
									<td width="80px">
										&nbsp;&nbsp;&nbsp;&nbsp;下一路口:
									</td>
									<td id="carNextCross" width="100px" style="color:red"></td>
									
								</tr>
							</table>
					</td>
					<td width="60px"></td>
				</tr>
				<tr>
					<td class="emptyRowHeight" colspan="3"></td>
				</tr>
				
				<tr>
				    <td width="30px"></td>
					<td align="center"  class="roadbg" id="crossRail2">
						<canvas id="myCanvas" width="900px" height="20"></canvas>
					</td>
					<td width="30px"></td>
				</tr>
				<tr>
				    <td width="30px"></td>
					<td  width="900px" align="center" class="roadbg" id="crossRail">
						<canvas id="myCanvas2" width="900px" height="20" style="position:relative;z-index:6;"></canvas>
					</td>
					<td width="30px"></td>
				</tr>
				<tr>
					<td class="emptyRowHeight" colspan="3"></td>
				</tr>
				<tr>
				    <td valign="top"><div class="navLeft" id="navLeft"></div></td>
					<td align="center" class="roadforscheme" valign="top">
					   <table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
						<tr>
						  <td id="crossroad">
						  
						  </td>
						</tr>
					  </table>
					</td>
					<td valign="top"><div class="navRight" id="navRight"></div></td>
				</tr>
				<tr>
					<td class="emptyRowHeight"></td>
				</tr>
				<tr>
				    <td width="25px" valign="top"></td>
					<td align="center" valign="top">
					  <table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
						<tr>
						  <td id="crossinfo">
						  </td>
						</tr>
					  </table>
					</td>
					<td width="25px" valign="top"></td>
				</tr>
				<tr>
					<td colspan="3" class="empty_tr"></td>
				</tr>
				<tr>
					<td></td>
					<td align="center">
						<table width="100%" border="0" cellspacing="0" cellpadding="0"
							align="center">
							<tr>
							 <td id="crosspic"></td>
							</tr>
						</table>
					</td>
					<td></td>
				</tr>
				<tr>
					<td colspan="3" class="empty_tr"></td>
				</tr>
				<tr>
				  <td width="30px"></td>
				  <td width="900px">
				     <table width="100%" border="0" cellspacing="0" cellpadding="0">
				      <tr>
				       <td width="80px">调整速度：</td>
				       <td width="130px"> <input id="adjustSpeed"></input></td>
					   <td align="left">
						<a href="javascript:simulation()" class="button" style="width:70px"><span class="Simulation icon"></span>仿&nbsp;&nbsp;真</a>
						<a href="javascript:pause()" class="button" style="width:70px"><span class="TrunkLineHarmSet icon"></span>暂&nbsp;&nbsp;停</a>
						<a href="javascript:stop()" class="button" style="width:70px"><span class="StopSimulation icon"></span>结&nbsp;&nbsp;束</a>
						<!-- 	<a href="javascript:SimulationAnalysis()" class="button" style="width:60px"><span class="cog icon"></span>分 析</a> --><!--
					    <a class="button" style="width:70px"><span class="book icon"></span>保&nbsp;&nbsp;存</a>
					    --></td>
				      </tr>
				     </table>
				  </td>
				  <td width="30px"></td>
				</tr>
			</table>
	</body>
	<script type="text/javascript" src="../../../jeasyui/jquery-1.7.2.min.js"></script>
	<script type="text/javascript" src="../../../js/slide.js"></script>
	<script type="text/javascript" src="../../../jeasyui/jquery.easyui.min.js"></script>
    <script src="../../../js/common.js" type="text/javascript"></script>
	<script type="text/javascript"><!--
		var timer;
		var specialLineInfo="";
	  	var stepSecond = 250;
	    var navIndex=1;
   	    var navIndexMax = 1;
   	    var lineID;
   	    var flagtext='';
   	    var greenSpeed;
	    var cardatalength;
	    var forwardsafeDistance=0;
	    var forwardcarnum=-1;
	    var reversesafeDistance=0;
	    var reversecarnum=-1;
	    var safedistance =60;
	    
	    $(function(){
	        greenSpeed = undefined;
	        lineID = $("#lineid").val();
	        bindGreenWaveSpeed();
	        initTrunkLineInfo();
	        BindNextOrLastEvent();
	        initclearLastdata();
	        clearInterval(timer);
	        InitAdjustSpeed();
	        
	        SetCrossStopBg("roadcross1",8);
	        SetCrossStopBg("roadcross2",50);
	        
	        SetCrossStopBg("roadcross5",150);
	        SetCrossStopBg("roadcross6",250);
	        
	    });
	    function SetCrossStopBg(id,left)
	    {
	        $("#"+id).css("left",left+"px");
	    }
		function InitAdjustSpeed()
		{
		  $('#adjustSpeed').numberspinner({  
			    min: 1,  
			    max: 200, 
			    width:120, 
			    value:1,
			    editable: true  
			}); 
		}
    	function simulation()
    	{
    	  //  timer= setInterval(draw, stepSecond);
    	  ParpreInfoData();
    	}
    	
        
        function setPhaseOfCross(data,index)
        {
           var phaseArr = data.split("");
          
           if(phaseArr[0]==2)
           {   
               $("#northstaight_"+index).addClass("north_straight_yellow");
           }
          
           if(phaseArr[0]==1)
           {
               $("#northstaight_"+index).addClass("north_straight_green");
           }
          
           
           
           if(phaseArr[1]==2)
           {
               $("#northleft_"+index).addClass("north_left_yellow");
           }
          
           if(phaseArr[1]==1)
           {
               $("#northleft_"+index).addClass("north_left_green");
           }
           
           
           if(phaseArr[2]==2)
           {
               $("#eaststaight_"+index).addClass("east_straight_yellow");
           }
          
           if(phaseArr[2]==1)
           {
               $("#eaststaight_"+index).addClass("east_straight_green");
           }
         
           
           if(phaseArr[3]==2)
           {
               $("#eastleft_"+index).addClass("east_left_yellow");
           }
           
           if(phaseArr[3]==1)
           {
               $("#eastleft_"+index).addClass("east_left_green");
           }
          
           
           if(phaseArr[4]==2)
           {
               $("#southstaight_"+index).addClass("south_straight_yellow");
           }
           
           if(phaseArr[4]==1)
           {
               $("#southstaight_"+index).addClass("south_straight_green");
           }
          
           
           if(phaseArr[5]==2)
           {
               $("#southleft_"+index).addClass("south_left_yellow");
           }
          
           if(phaseArr[5]==1)
           {
               $("#southleft_"+index).addClass("south_left_green");
           }
          
           
           if(phaseArr[6]==2)
           {
               $("#weststaight_"+index).addClass("west_straight_yellow");
           }
          
           if(phaseArr[6]==1)
           {
               $("#weststaight_"+index).addClass("west_straight_green");
           }
          
           
           if(phaseArr[7]==2)
           {
               $("#westleft_"+index).addClass("west_left_yellow");
           }
         
           if(phaseArr[7]==1)
           {
               $("#westleft_"+index).addClass("west_left_green");
           }
           

        }
        function RemovePhase(index)
        {
           $("#northstaight_"+index).removeClass();
		   $("#northleft_"+index).removeClass();
		   $("#eaststaight_"+index).removeClass();
		   $("#eastleft_"+index).removeClass();
           $("#southstaight_"+index).removeClass();
           $("#southleft_"+index).removeClass();
           $("#weststaight_"+index).removeClass();
           $("#westleft_"+index).removeClass();
        }   
    	function  bindGreenWaveSpeed()
		{
	    	$('#cc').combobox({  
    			url:'coordinationLinesim!LoadJsonSpeed.action?LINEID='+ lineID,  
    			valueField:'id',  
    			textField:'speed',
    			onSelect: function(rec)
    			{
    		  	  	greenSpeed = rec.speed;
    		  	  	safedistance = rec.speed;
    	        }
		});  
	 }
	
	  function BindNextOrLastEvent()
      {
	         $("#navLeft").click(function(){
	             if(navIndex>=2)
	             {
	                navIndex--;
	                initTrunkLineInfo();
	             }else
	             {
	                navIndex=1;
	                alert("已经是最前面的路口了。");
	             }
	             
	         })
	         
	         $("#navRight").click(function(){             
	             if (navIndex< navIndexMax){
	             	navIndex++;
	             	initTrunkLineInfo();
	             }else{
	             	alert("已经是最后面的路口了。");
	             }
	         })
    	  }
	    	
	    function getdirection(dirflag){
	         flagtext=''; 
	         if (dirflag=='1')flagtext = '北';
	         if (dirflag=='4')flagtext = '东';
	         if (dirflag=='7')flagtext = '南';
	         if (dirflag=='A')flagtext = '西';
	         
	      }
	    function SetInfo(id,content)
	    {
	      $("#"+id).empty();
	      $("#"+id).append(content);
	    }
	    
	    function initTrunkLineInfo()
	    {
		       $.ajax({
						 type: 'POST',
						 url: "coordinationlineperiod!LoadJsonInit.action?LINEID="+lineID+"&page="+navIndex,
						 async: false,
					     success: function (data){
					        if(1==1){
	        	     $("#crossroad").empty();
	        	     $("#crossinfo").empty();
	        	     $("#tcorss").empty();
	        	     $("#crossRail2").empty();
	        	     
	        	     var tbCrossRoad='<table width="900px" border="0" cellspacing="0" cellpadding="0" align="center"><tr>';
	  				 var tbCrossInfo='<table width="900px" border="0" cellspacing="0" cellpadding="0" align="center"><tr>'; 
	        	     var crossPic = '<table width="900px" border="0" cellspacing="0" cellpadding="0" align="center"><tr>';
	        	     var crossInfo="";
	 				 var crossRail='<table width="900px" border="0" cellspacing="0" cellpadding="0" align="center" class="railtable"><tr>';
	 				 var crossRail2='<table width="900px" border="0" cellspacing="0" cellpadding="0" align="center" class="railtable"><tr>';
	 				 var count=0;
	 				 var widthsum =0 ;
	        	     for(var i=0; i<data.coordinationcorss.length;i++)
	        	     {
	                   crossInfo+=data.coordinationcorss[i].crossname+" 	";
	                   if(i%6==0&&i>1)
	                   {
	                     crossInfo+="<br/>";
	                   }
	        	       navIndexMax = data.coordinationcorss[i].navIndexMax;
	        	       if(count<=6){
	        	       var roadwidth = Math.round(data.coordinationcorss[i].tonextcrosslength/5);
	        	       widthsum+=roadwidth;
	        	       if(i<data.coordinationcorss.length-1)
	        	       {   
	        	          tbCrossRoad+='<td align="left"  width="'+roadwidth+'px" ><div class="annunciator"></div></td>';
	        	       	  tbCrossInfo+='<td align="left"  width="'+roadwidth+'px">'
	        	       	  crossPic +='<td  align="left"   width="'+roadwidth+'px"><div class="annunciator_show">';
	        	       	  
	        	       	  if(i==0)
	        	       	  {
	        	       	    crossRail+='<td  align="left"   width="'+roadwidth+'px" style="padding-left:10px"><div class="roadCrossbg" ></div>';
	        	       	    crossRail2+='<td  align="left"  width="'+roadwidth+'px"  style="padding-left:10px"><div class="roadCrossbg"></div>';
	        	       	  }else{
	        	       	     crossRail+='<td  align="left"   width="'+roadwidth+'px"><div class="roadCrossbg"></div>';
	        	       	 	 crossRail2+='<td  align="left"   width="'+roadwidth+'px"><div class="roadCrossbg"></div>';
	        	       	  }
	        	       	  
	        	       }else
	        	       {
	        	          var lastroadwidth = (900 -roadwidth)>0?Math.round((900 -roadwidth)/5):Math.round(data.coordinationcorss[i].tonextcrosslength/5);
	        	          tbCrossRoad+='<td align="left"  width="'+lastroadwidth+'px" ><div class="annunciator"></div></td>';
	        	       	  tbCrossInfo+='<td align="left"  width="'+lastroadwidth+'px">'
	        	       	  crossPic +='<td  align="left"   width="'+lastroadwidth+'px"><div class="annunciator_show">';
	        	       	  crossRail+='<td  align="left"   width="'+lastroadwidth+'px"><div class="roadCrossbg"></div>';
	        	       	  crossRail2+='<td  align="left"   width="'+lastroadwidth+'px"><div class="roadCrossbg"></div>';
	        	       }
	        	       tbCrossInfo+= '<div style="padding-left: 0px;" id="intersection_'+i+'"> 路口:'+data.coordinationcorss[i].crossname+'</div>';
	        	       tbCrossInfo+= '<div style="padding-left: 0px;" id="intersection_forward_'+i+'"> 距下一路口距离：'+data.coordinationcorss[i].tonextcrosslength+'</div></td>';
	        	       /*  getdirection(data.coordinationcorss[i].indirection);
	        	   
	        	       tbCrossInfo+= '<div style="padding-left: 0px;" id="intersection_time_'+i+'">  驶入方向：'+flagtext+'</div>';
	        	       getdirection(data.coordinationcorss[i].outdirection);
	        	       tbCrossInfo+= '<div style="padding-left: 0px;" id="intersection_time_'+i+'">驶入出方向：'+flagtext+'</div></td>';*/
	        	       // crossPic +='<td><div class="annunciator_show"> </td>';
	        	      
			           crossPic +=' <table width="120px" border="0" cellspacing="0" cellpadding="0">';
					   crossPic +='<tr>';
					   crossPic +='<td class="phaseArea"></td>';
					   crossPic +='<td class="phaseArea" style="padding-left:5px;padding-right:5px"><span id="northstaight_'+i+'"></span><span id="northleft_'+i+'"></span></td>';
					   crossPic +='<td class="phaseArea"></td>';
					   crossPic +='</tr>';
					   crossPic +='<tr>';
					   crossPic +='<td class="phaseArea" align="right"><table width="35px" border="0" cellspacing="0" cellpadding="0" >';
					   crossPic +=' <tr>';
					   crossPic +='	   <td align="right"><span id="westleft_'+i+'"></span></td>';
					   crossPic +='	</tr>';
					   crossPic +='	<tr>';
					   crossPic +='	    <td align="right"><span id="weststaight_'+i+'"></span></td>';
					   crossPic +='	</tr>';
					   crossPic +='	</table>';
					   crossPic +='	</td>';
					   crossPic +='<td class="phaseArea"  align="center" style="padding-left:7px"><div class="annunciator_countdown" id="countdown_'+i+'"></div></td>';
					   crossPic +='<td class="phaseArea" align="left"><table width="35px" border="0" cellspacing="0" cellpadding="0" >';
					   crossPic +=' <tr>';
					   crossPic +='	   <td align="left"><span id="eaststaight_'+i+'"></span></td>';
					   crossPic +='	</tr>';
					   crossPic +='	<tr>';
					   crossPic +='	    <td align="left"><span  id="eastleft_'+i+'"></span></td>';
					   crossPic +='	</tr>';
					   crossPic +='	</table>';
					   crossPic +='</tr>';
					   crossPic +='<tr>';
					   crossPic +='<td class="phaseArea"></td>';
					   crossPic +='<td class="phaseArea" style="padding-left:5px;padding-right:5px"><span id="southleft_'+i+'"></span><span id="southstaight_'+i+'"></span></td>';
					   crossPic +='<td class="phaseArea"></td>';
					   crossPic +='</tr>';
					   crossPic +='</table>';
	        	       crossPic +='</div></td>';
	        	       count++;
	        	       }
	        	       
	        	     }  
	        	       
	        	      crossRail+='<tr/></table><canvas id="myCanvas2" width="900px" height="20px" style="position:relative;z-index:6;"></canvas>'; 
	        	      crossRail2+='<tr/></table><canvas id="myCanvas" width="900px" height="20px" style="position:relative;z-index:6;"></canvas>';        
	        	      $("#crossroad").append(tbCrossRoad+"<tr/></table>");
	        		  $("#crossinfo").append(tbCrossInfo+"<tr/></table>");
	        		  $("#crosspic").append(crossPic+"<tr/></table>");
	        		  $("#tcorss").append(crossInfo);
	        		  $("#crossRail2").append(crossRail2); 
	        		  $("#crossRail").append(crossRail); 
	        	   }
					     },
						 dataType: 'json'
			});
	  	 }
	  	 
	  	function ParpreInfoData()
	  	{
	  	   if(greenSpeed==undefined)
	  	   {
	  	       alert("请选择绿波速度");
	  	       return;
	  	   }
	  	   var adjust=$("#adjustSpeed").numberspinner('getValue');
	  	   $.ajax({
					   type: 'POST',
					   url: "greensimulation!PrepareSimulate.action?lineid="+lineID+"&speed="+greenSpeed+"&adjustspeed="+adjust,
					   async: false,
					   success: function (data){
						           if(data.success=="ok")
						           {
						            	timer= setInterval(startSimulation, stepSecond);
						           }
					            },
					   dataType: 'json'
           });
	  	}
	 	
	    
	    function ClearRectArea()
	  	{
	  	    ClearCanvasArea("myCanvas",900,30);
	  		ClearCanvasArea("myCanvas2",900,30);		         
	  	}
	  
	  	function ClearCanvasArea(id,width,height)
	  	{
	  	   var c=document.getElementById(id);
			var	cxt=c.getContext("2d");
			cxt.clearRect(0, 0, width,height);
	  	}
	  	function startSimulation()
	  	{
	  	   $.ajax({
					   type: 'POST',
					   url: "greensimulation!StartSimulate.action",
					   async: false,
					   success: function (data){
					              for(var i=0;i<data.phase.length;i++)
					              	{
					              	 	$("#countdown_"+i).empty(); 
            							$("#countdown_"+i).append(data.phase[i].currentLastTime);
            							
            							RemovePhase(i);
            						    setPhaseOfCross(data.phase[i].CurrentPhase,i);
					              	}
					                if(data.car.length>0){
					                    RemoveFinshCar();
					                    ClearRectArea();
					                 
					                    cardatalength = data.car.length;
						              	for(var j=0;j<data.car.length;j++)
						              	{
						              	   
						              	    var carobject = CheckCarIsExist(data.car[j].carid);
						              	  
						              	    if(carobject==null){
								              	    var newcar = new Car( data.car[j].carid,
								              	                     	  data.car[j].rate,
								              	                       	  data.car[j].lastCrossingDistance,
								              	                          data.car[j].nextCrossingDistance,
								              	                          data.car[j].isreturn,
								              	                          data.car[j].nextCrossing
								              	                      );
								              	   
								              	    if(newcar.isreturn ==true)
								              	    {
								              	       newcar.canvasid = "myCanvas"; 
								              	       newcar.SetCarStyle("../../../Image/car2.png");
								              	    }else
								              	    {
								              	       newcar.canvasid = "myCanvas2"; 
								              	       newcar.SetCarStyle("../../../Image/car1.png");
								              	    }
								              	   
								              	    newcar.canvasWidth=900;
								              	    newcar.canvasHeight=20;
								              	    var ctx = newcar.GetCanvasObject();
								              	    
			         							    if(newcar.isreturn ==true)
								              	    {
				         								 reversecarnum++
				         								 reversesafeDistance=reversecarnum*safedistance;
				         								 newcar.offset=newcar.offset-reversesafeDistance;
				         								 newcar.ChangeCarPosition(ctx,900-newcar.offset,0);
			         							    }else
			         							    {         
			         							        forwardcarnum++;
			         							        forwardsafeDistance=forwardcarnum*safedistance;
			         							        newcar.offset=newcar.offset-forwardsafeDistance;
			         							        newcar.ChangeCarPosition(ctx,0+newcar.offset,0);
			         							    }
			         							     
								                     carArray.push(newcar);
						                     }else
						                     {
			
						                        	var ctx = carobject.GetCanvasObject();
						                        	carobject.rate= data.car[j].rate;
						                        	carobject.lastCrossingDistance =data.car[j].lastCrossingDistance;
								              	    carobject.nextCrossingDistance=data.car[j].nextCrossingDistance;
								              	    carobject.nextCrossing =  data.car[j].nextCrossing;
								              	                         
			         							    if(carobject.isreturn ==true)
								              	    {
								              	       
			         								  carobject.ChangeCarPosition(ctx,900-carobject.offset,0);
			         							    }else
			         							    {			         							     
			         							       carobject.ChangeCarPosition(ctx,0+carobject.offset,0);
			         							       SetInfo("carRate",toDecimal2(data.car[j].rate));
											     	   SetInfo("carLastDistance",toDecimal2(data.car[j].lastCrossingDistance));
											      	   SetInfo("carNextDistance",toDecimal2(data.car[j].nextCrossingDistance));
											           SetInfo("carNextCross",data.car[j].nextCrossing);
			         							    }			   
			         							     carobject.offset=carobject.offset+Math.ceil(carobject.rate*stepSecond/1000);//real offset
			         							    
						                     }

						                     
						              	}
					              	}
					            },
					   dataType: 'json'
           });
	  	}
	  	
	  	function CheckCarIsExist(carid)
	  	{
	  	    for(var i=0;i<carArray.length;i++)
	  	    {
	  	        if(carArray[i].id==carid){
	  	           return carArray[i];
	  	        }
	  	    }
	  	    return null;
	  	}
	  	function pause()
	  	{
	  	    $.messager.confirm('信息', '您确定暂停吗?', function(r) {
				 if (r) {
	  	    				clearInterval(timer);
	  	    			}
	  	    			});
	  	}
	  	function initclearLastdata()
	  	{
	  	    $.ajax({
									   type: 'POST',
									   url: "greensimulation!StopSimulate.action",
									   async: false,
									   success: function (data){
									            },
									   dataType: 'json'
				           });
	  	}
	  	function stop()
	  	{
	  	   $.messager.confirm('信息', '您确定停止吗?', function(r) {
				 if (r) {
					  	   $.ajax({
									   type: 'POST',
									   url: "greensimulation!StopSimulate.action",
									   async: false,
									   success: function (data){
									                clearInterval(timer);
									                ClearRectArea();
										            alert("已经停止。");
									            },
									   dataType: 'json'
				           });
           				}
			});
	  	}
	  	function RemoveFinshCar()
	  	{
	  	   for(var i=0;i<carArray.length;i++)
	  	   {
	  	      if(carArray[i].offset>900)
	  	      {
	  	          carArray.remove(carArray[i]);
	  	          return;
	  	      }
	  	   }
	  	}
	  	var carArray = [];
	  	function Car(id,rate,lastCrossingDistance,nextCrossingDistance,isreturn,nextCrossing)
	  	{
	  	   this.id = id;
	  	   this.rate = rate;
	  	   this.lastCrossingDistance = lastCrossingDistance;
	  	   this.nextCrossingDistance = nextCrossingDistance;
	  	   this.isreturn = isreturn;
	  	   this.nextCrossing = nextCrossing;
	  	   this.img =new Image();
	  	   this.canvasid =0;
	  	   this.offset = 0;
	  	   
	  	   if(typeof Car._initialized == "undefined")
	  	   {
	  	         Car.prototype.GetCanvasObject=function()
					 {
					        var c=document.getElementById(this.canvasid);
					        return cxt=c.getContext("2d")
					 };
				  Car.prototype.SetCarStyle=function(picUrl)
				 	 {
				            this.img.src=picUrl;
					 };
				  Car.prototype.ClaerRect=function(ctx)
				 	 {
				           ctx.clearRect(0, 0, this.canvasWidth,this.canvasHeight);
				           ctx.save(); 
					 };
				  Car.prototype.ChangeCarPosition=function(ctx,startPointX,startPointY)
					 {
			               cxt.save(); 
			               cxt.translate(startPointX, startPointY); 
			               cxt.drawImage(this.img, 0, 0);
			               cxt.restore();
					};
	  	   }
	  	   Car._initialized = true;
	  	   
	  	}
	   
</script>
</html>
