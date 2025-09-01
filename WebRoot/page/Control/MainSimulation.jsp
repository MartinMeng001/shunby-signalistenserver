<%@ page contentType="text/html; charset=gb2312"%>
<%@ page language="java" import="java.util.*" pageEncoding="gb2312"%>
<%
	String path = request.getContextPath();
%>
<!DOCTYPE html>
<html>
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=GB2312">
		<title>控制--干线协调仿真</title>
		<style type="text/css">
.road {
	width: 1209px;
	background-image: url(../../Image/road.png);
	background-repeat: repeat-x
}

.annunciator {
	background-image: url(../../Image/annunciator.png);
	height: 29px;
	width: 17px;
	display: block;
}

.annunciator_tr {
	width: 160px;
}

.annunciator_info {
	height: 160px;
	width: 160px;
	display: block;
	margin-right: 4px;
}

.annunciator_show {
	background-image: url(../../Image/detector_map_bg.png);
	height: 160px;
	width: 160px;
	display: block;
	margin-right: 4px;
}

.annunciator_show_direction {
	background-image:
		url(../../Image/direction/direction_west_left_green.png);
	height: 6px;
	width: 12px;
	display: block;
	top: 60px;
	left: 30px;
	position: relative;
}

.annunciator_show_direction2 {
	background-image:
		url(../../Image/direction/direction_west_straight_green.png);
	height: 6px;
	width: 12px;
	display: block;
	top: 70px;
	left: 30px;
	position: relative;
}

.annunciator_show_direction3 {
	background-image: url(../../Image/direction/direction_west_right_green.png);
	height: 6px;
	width: 12px;
	display: block;
	top: 80px;
	left: 30px;
	position: relative;
}

.empty_tr {
	height: 10px;
}

.Simulation_header_bg {
	background-color: #000;
	width: 980px;
	height: 100px
}

.Simulation_header_bg div {
	background-color: #2f2f2f;
	font: 14px;
	font-weight: bold;
	color: #FFF;
	height: 80px
}

.carInfo {
	font: 14px;
	font-weight: bold;
}

.navLeft {
	background-image: url(../../Image/left_blue.png);
	height: 25px;
	width: 25px;
	display: block;
}

.navRight {
	background-image: url(../../Image/right_blue.png);
	height: 25px;
	width: 25px;
	display: block;
}
</style>
	</head>
	<body>
		<table width="1500" border="0" cellspacing="0" cellpadding="0"
			align="center">
			<tr>
				<td></td>
				<td class="Simulation_header_bg">
					<table width="960px" border="0" cellspacing="0" cellpadding="0"
						align="center">
						<tr>
							<td>
								<div>
									干线协调方案仿真
								</div>
							</td>
						</tr>
					</table>
				</td>
				<td></td>
			</tr>
			<tr>
				<td style="padding-left:300px;" colspan="3">
				
				<table>
				<tr><td width="50px">速度：</td><td id="carRate" width="50px"></td><td width="50px">米/秒</td>
				<td width="120px">据上一路口距离:</td><td id="carLastDistance" width="120px"></td><td width="50px">米</td>
				<td width="120px">据下一路口距离:</td><td id="carNextDistance" width="120px"></td><td width="50px">米</td>
				<td width="100px">下一路口:</td><td id="carNextCross" width="100px"></td>
				</tr>
				</table>				  
				</td>
			</tr>
			<tr>
				<td align="center" colspan="3">
					<canvas id="myCanvas" width="1249px" height="20"></canvas>
				</td>
			</tr>
			<tr>
				<td>
					<div class="navLeft" id="navLeft"></div>
				</td>
				<td align="center" class="road">
					<table width="1209px" border="0" cellspacing="0" cellpadding="0"
						align="center">
						<tr>						  
							<td align="left" style="width: 97.5px">
								<div class="annunciator"></div>
							</td>
							<td align="left" style="width: 94.5px">
								<div class="annunciator"></div>
							</td>
							<td align="left" style="width: 100.5px">
								<div class="annunciator"></div>
							</td>
							<td align="left" style="width: 102px">
								<div class="annunciator"></div>
							</td>
							<td align="left" style="width: 158.1px">
								<div class="annunciator"></div>
							</td>
							<td align="left" style="width: 112.5px">
								<div class="annunciator"></div>
							</td>
							<td align="left" style="width: 110.4px">
								<div class="annunciator"></div>
							</td>
							<td align="left" style="width: 306.9px">
								<div class="annunciator"></div>
							</td>
							<td align="left" style="width: 126.6px">
								<div class="annunciator"></div>
							</td>
							 <td align="left" style="width: 0px">
								<div class="annunciator"></div>
							</td>
						</tr>
					</table>
				</td>
				<td>
					<div class="navRight" id="navRight"></div>
				</td>
			</tr>
			<tr>
				<td></td>
				<td align="center">
					<table width="1209px" border="0" cellspacing="0" cellpadding="0"
						align="center">
						<tr>
							<td align="left" style="width: 97.5px">
								<div style="padding-left: 0px;" id="intersection_1">

								</div>
								<div id="intersection_forward_1">

								</div>
								<div id="intersection_time_1">

								</div>
							</td>
							<td align="left" style="width: 94.5px">
								<div style="padding-left: 0px;" id="intersection_2">

								</div>
								<div id="intersection_forward_2">

								</div>
								<div id="intersection_time_2">

								</div>
							</td>
							<td align="left" style="width: 100.5px">
								<div style="padding-left: 0px;" id="intersection_3">

								</div>
								<div id="intersection_forward_3">

								</div>
								<div id="intersection_time_3">

								</div>
							</td>
							<td align="left" style="width: 102px">
								<div style="padding-left: 0px;" id="intersection_4">

								</div>
								<div id="intersection_forward_4">

								</div>
								<div id="intersection_time_4">

								</div>
							</td>
							<td align="left" style="width: 158.1px">
								<div style="padding-left: 0px;" id="intersection_5">

								</div>
								<div id="intersection_forward_5">

								</div>
								<div id="intersection_time_5">

								</div>
							</td>
							<td align="left" style="width: 112.5px">
								<div style="padding-left: 0px;" id="intersection_6">

								</div>
								<div id="intersection_forward_6">

								</div>
								<div id="intersection_time_6">

								</div>
							</td>
							<td align="left" style="width: 110.4px">
								<div style="padding-left: 0px;" id="intersection_7">

								</div>
								<div id="intersection_forward_7">

								</div>
								<div id="intersection_time_7">

								</div>
							</td>
							
							<td align="left" style="width: 306.9px">
								<div style="padding-left: 0px;" id="intersection_8">

								</div>
								<div id="intersection_forward_8">

								</div>
								<div id="intersection_time_8">

								</div>
							</td>
							
							<td align="left" style="width: 126.6px">
								<div style="padding-left: 0px;" id="intersection_9">

								</div>
								<div id="intersection_forward_9">

								</div>
								<div id="intersection_time_9">

								</div>
							</td>
							
							<td align="left" style="width: 0px">
								<div style="padding-left: 0px;" id="intersection_10">

								</div>
								<div id="intersection_forward_10">

								</div>
								<div id="intersection_time_10">

								</div>
							</td>
						</tr>
					</table>
				</td>
				<td></td>
			</tr>
			<tr>
				<td colspan="3" style="height: 20px"></td>
			</tr>
			<tr>
				<td></td>
				<td align="center" style="">
					<table width="100%" border="0" cellspacing="0" cellpadding="0"
						align="center">
						<tr>
							<td>
								<div class="annunciator_show">
									<div class="annunciator_show_direction"
										id="show_direction_left_1"></div>
									<div class="annunciator_show_direction2"
										id="show_direction_Straight_1"></div>
									<div class="annunciator_show_direction3"
										id="show_direction_right_1"></div>
								</div>
							</td>
							<td>
								<div class="annunciator_show">
									<div class="annunciator_show_direction"
										id="show_direction_left_2"></div>
									<div class="annunciator_show_direction2"
										id="show_direction_Straight_2"></div>
									<div class="annunciator_show_direction3"
										id="show_direction_right_2"></div>
								</div>
							</td>
							<td>
								<div class="annunciator_show">
									<div class="annunciator_show_direction"
										id="show_direction_left_3"></div>
									<div class="annunciator_show_direction2"
										id="show_direction_Straight_3"></div>
									<div class="annunciator_show_direction3"
										id="show_direction_right_3"></div>
								</div>
							</td>
							<td>
								<div class="annunciator_show">
									<div class="annunciator_show_direction"
										id="show_direction_left_4"></div>
									<div class="annunciator_show_direction2"
										id="show_direction_Straight_4"></div>
									<div class="annunciator_show_direction3"
										id="show_direction_right_4"></div>
								</div>
							</td>
							<td>
								<div class="annunciator_show">
									<div class="annunciator_show_direction"
										id="show_direction_left_5"></div>
									<div class="annunciator_show_direction2"
										id="show_direction_Straight_5"></div>
									<div class="annunciator_show_direction3"
										id="show_direction_right_5"></div>
								</div>
							</td>
							<td>
								<div class="annunciator_show">
									<div class="annunciator_show_direction"
										id="show_direction_left_6"></div>
									<div class="annunciator_show_direction2"
										id="show_direction_Straight_6"></div>
									<div class="annunciator_show_direction3"
										id="show_direction_right_6"></div>
								</div>
							</td>
							
							<td>
								<div class="annunciator_show">
									<div class="annunciator_show_direction"
										id="show_direction_left_7"></div>
									<div class="annunciator_show_direction2"
										id="show_direction_Straight_7"></div>
									<div class="annunciator_show_direction3"
										id="show_direction_right_7"></div>
								</div>
							</td>
							
								<td>
								<div class="annunciator_show">
									<div class="annunciator_show_direction"
										id="show_direction_left_8"></div>
									<div class="annunciator_show_direction2"
										id="show_direction_Straight_8"></div>
									<div class="annunciator_show_direction3"
										id="show_direction_right_8"></div>
								</div>
							</td>
							
								<td>
								<div class="annunciator_show">
									<div class="annunciator_show_direction"
										id="show_direction_left_9"></div>
									<div class="annunciator_show_direction2"
										id="show_direction_Straight_9"></div>
									<div class="annunciator_show_direction3"
										id="show_direction_right_9"></div>
								</div>
							</td>
							
								<td>
								<div class="annunciator_show">
									<div class="annunciator_show_direction"
										id="show_direction_left_10"></div>
									<div class="annunciator_show_direction2"
										id="show_direction_Straight_10"></div>
									<div class="annunciator_show_direction3"
										id="show_direction_right_10"></div>
								</div>
							</td>
						</tr>
					</table>
				</td>
				<td></td>
			</tr>
			<tr>
				<td colspan="3" class="empty_tr"></td>
			</tr>
			<tr>
				<td></td>
				<td align="center" style="">
					<table width="100%" border="0" cellspacing="0" cellpadding="0"
						align="center">
						<tr>
							<td align="center">
								<div class="annunciator_info">
								 <div>相位：</div>
									<div id="annunciator_phase_1">

									</div>
									<div>剩余秒数：</div>
									<div id="annunciator_lastTime_1">

									</div>

								</div>
							</td>
							<td align="center">
								<div class="annunciator_info">
								 <div>相位：</div>
									<div id="annunciator_phase_2">

									</div>
									<div>剩余秒数：</div>
									<div id="annunciator_lastTime_2">

									</div>
								</div>
							</td>
							<td align="center">
								<div class="annunciator_info">
								 <div>相位：</div>
									<div id="annunciator_phase_3">

									</div>
									<div>剩余秒数：</div>
									<div id="annunciator_lastTime_3">

									</div>
								</div>
							</td>
							<td align="center">
								<div class="annunciator_info">
								 <div>相位：</div>
									<div id="annunciator_phase_4">

									</div>
									<div>剩余秒数：</div>
									<div id="annunciator_lastTime_4">

									</div>
								</div>
							</td>
							<td align="center">
								<div class="annunciator_info">
								 <div>相位：</div>
									<div id="annunciator_phase_5">

									</div>
									<div>剩余秒数：</div>
									<div id="annunciator_lastTime_5">

									</div>
								</div>
							</td>
							<td align="center">
								<div class="annunciator_info">
								 <div>相位：</div>
									<div id="annunciator_phase_6">

									</div>
									<div>剩余秒数：</div>
									<div id="annunciator_lastTime_6">

									</div>
								</div>
							</td>
							<td align="center">
								<div class="annunciator_info">
								 <div>相位：</div>
									<div id="annunciator_phase_7">

									</div>
									<div>剩余秒数：</div>
									<div id="annunciator_lastTime_7">

									</div>
								</div>
							</td>
							<td align="center">
								<div class="annunciator_info">
								 <div>相位：</div>
									<div id="annunciator_phase_8">

									</div>
									<div>剩余秒数：</div>
									<div id="annunciator_lastTime_8">

									</div>
								</div>
							</td>
							<td align="center">
								<div class="annunciator_info">
								 <div>相位：</div>
									<div id="annunciator_phase_9">

									</div>
									<div>剩余秒数：</div>
									<div id="annunciator_lastTime_9">

									</div>
								</div>
							</td>
							<td align="center">
								<div class="annunciator_info">
								    <div>相位：</div>
									<div id="annunciator_phase_10">

									</div>									
									<div>剩余秒数：</div>
									<div id="annunciator_lastTime_10">

									</div>
								</div>
							</td>
						</tr>
					</table>
				</td>
				<td></td>
			</tr>
		</table>
	</body>

	<script type="text/javascript" src="../../jeasyui/jquery-1.7.2.min.js"></script>
	<script type="text/javascript">
   $(function(){
            /*$("#navLeft").click(function() {
                position--;
                cartranslatePosition=cartranslatePosition+175;
                if(position<0)
                {
                   position=0;
                }
                clearInterval(timer);
                LoadBaseInfo();
              });
            
           $("#navRight").click(function() {
                  position++;
                  cartranslatePosition=cartranslatePosition-175;
                  clearInterval(timer);
                  LoadBaseInfo();
              }); */ 
           LoadBaseInfo();
          
   })
    function LoadBaseInfo()
         {
            $.ajax({ 
                        type: "post", 
                        url: 'baseSimulation.action', 
                        dataType: "json", 
                        success: function (data) {
                        alert(data);
                        hideAllDirection(); 
                         var carRate ="<span style=' color:#F00'>"+data.car.rate+"</span>";
                         var carLastDistance="<span style=' color:#F00'>" +data.car.lastCrossingDistance+"</span>";
                         var carNextDistance="<span style=' color:#F00'>" +data.car.nextCrossingDistance+"</span>";
                         var carNextCross="<span style=' color:#F00'>" +data.car.nextCrossingname+"</span>";
                          $('#carRate').html(carRate);
                          $('#carLastDistance').html(carLastDistance);
                          $('#carNextDistance').html(carNextDistance);
                          $('#carNextCross').html(carNextCross);
                         /*var carInfo = "速度：<span style=' color:#F00'>"+data.car.rate+"米/秒</span>";
                         carInfo+="	据上一路口距离<span style=' color:#F00'>" +data.car.lastCrossingDistance+"</span>";
                         carInfo+="	据下一路口距离<span style=' color:#F00'>" +data.car.nextCrossingDistance+"</span>";
                         carInfo+="	下一路口<span style=' color:#F00'>" +data.car.nextCrossingname+"</span>";
                         $('#carInfo').html(carInfo);*/
                          index=1;
                         for(var i=position ;i<data.crossing.length;i++)
                         {
                            var j=index;
                            $('#intersection_'+j).html(data.crossing[i].crossingName);
                            index++;
                         }
                         
                          timer= setInterval(draw, stepSecond);
                       }
                })
       }  
</script>
<script type="text/javascript"><!--
var cartranslatePosition=0;
var timer;
var c=document.getElementById("myCanvas");
var cxt=c.getContext("2d");
var img=new Image()
img.src="../../Image/car1.png";
cxt.drawImage(img,0,0);
var stepSecond = 300;
var resqultData;
var index=1;
var position=0;
function draw() {
                  hideAllDirection();
                  //cartranslatePosition=cartranslatePosition+5;
                  //if(Math.abs(cartranslatePosition)%2==1){
                   GetData("BeatSimulationBase.action");
                 //}else
                 //{
                //    GetData("BeatSimulationBase2.action");
                 //}  //这个判断等实际的适合就只有一个     
                 /*cxt.clearRect(0, 0, 980,400);
                 cxt.save(); //保存画笔状态
                 cxt.translate(0+cartranslatePosition, 0); //开始移动画笔
                 cxt.drawImage(img, 0, 0);
                 cxt.restore(); //绘制结束以后，恢复画笔状态*/
				 /*if(cartranslatePosition>1209)
				 {
					  clearInterval(timer);
				 }*/
            }
       
         function GetData(url)
         {
            $.ajax({ 
                        type: "post", 
                        url: url, 
                        dataType: "json", 
                        success: function (data) { 
                        /*
                         var carInfo = "速度：<span style=' color:#F00'>"+data.car.rate+"米/秒</span>";
                         carInfo+="	据上一路口距离<span style=' color:#F00'>" +data.car.lastCrossingDistance+"</span>";
                         carInfo+="	据下一路口距离<span style=' color:#F00'>" +data.car.nextCrossingDistance+"</span>";
                         carInfo+="	下一路口<span style=' color:#F00'>" +data.car.nextCrossingname+"</span>";
                         $('#carInfo').html(carInfo);*/
                         var carRate ="<span style=' color:#F00'>"+data.car.rate+"</span>";
                         var carLastDistance="<span style=' color:#F00'>" +data.car.lastCrossingDistance+"</span>";
                         var carNextDistance="<span style=' color:#F00'>" +data.car.nextCrossingDistance+"</span>";
                         var carNextCross="<span style=' color:#F00'>" +data.car.nextCrossingname+"</span>";
                          $('#carRate').html(carRate);
                          $('#carLastDistance').html(carLastDistance);
                          $('#carNextDistance').html(carNextDistance);
                          $('#carNextCross').html(carNextCross);
                         index=1;
                         for(var k=position ;k<data.phase.length;k++)
                         {
                            var t=index;
                            $('#annunciator_phase_'+t).html(data.phase[k].curentPhase);
                            $('#annunciator_lastTime_'+t).html(data.phase[k].currentLastTime);
                      
                            switch(data.phase[k].curentPhasetype)
                            {
                               case 1:
                                  $('#show_direction_left_'+t).show();
                                  break;
                               case 2:
                                  $('#show_direction_Straight_'+t).show();
                                  break;
                               case 3:
                                  $('#show_direction_right_'+t).show();
                                  break;
                            }
                            index++;
                         }
                         
                         cartranslatePosition=cartranslatePosition+data.car.rate*0.3;
    
		                 cxt.clearRect(0, 0, 1209,400);
		                 cxt.save(); //保存画笔状态
		                 cxt.translate(0+cartranslatePosition, 0); //开始移动画笔
		                 cxt.drawImage(img, 0, 0);
		                 cxt.restore(); //绘制结束以后，恢复画笔状态
                         
                          if(data.car.nextCrossing==null)
						 {
						 //初始化，重新仿真						 
							  clearInterval(timer);
                              //Reset("ResetSimulation.action");
							  
						 }
                 
                       }
                })
       } 
       
       function Reset(url)
         {
            $.ajax({ 
                        type: "post", 
                        url: url, 
                        dataType: "json",
                        success: function (data) {}
           			 }
           		)
           
            }
       
       function hideAllDirection()
       {
			for(var i=1;i<=10;i++)
			{
			       $('#show_direction_left_'+i).hide();
			       $('#show_direction_Straight_'+i).hide();
			       $('#show_direction_right_'+i).hide();
			}
       }  
--></script>
</html>