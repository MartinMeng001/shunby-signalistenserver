<%@ page contentType="text/html; charset=gb2312"%>
<%@ page language="java" import="java.util.*" pageEncoding="gb2312"%>
<%
	String path = request.getContextPath();
%>
<!DOCTYPE html>
<html>
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=GB2312">
		<title></title>
		<link rel="stylesheet"
			href="../../../jeasyui/thems/default/easyui.css" type="text/css"></link>
		<link rel="stylesheet" href="../../../jeasyui/thems/icon.css"
			type="text/css"></link>
		<link rel="stylesheet" href="../../../CSS/jeasyui.css" type="text/css"></link>
		<link rel="stylesheet" href="../../../CSS/Common.css" type="text/css"></link>
		<link rel="stylesheet" href="../../../CSS/jquery.multiselect2side.css"
			type="text/css"></link>
	</head>
	<body>


		<div style="width: 880px; height: 480px; float: left">
			<table width="820" border="0" cellspacing="0" cellpadding="0"
				align="center">
				<tr>
					<td class="emptyRowHeight" colspan="5"></td>
				</tr>
				<tr>

					<td></td>
					<td class="Simulation_header_bg">
						<table width="350px" border="0" cellspacing="0" cellpadding="0"
							align="center">
							<tr>
								<td>
									<div class="Simulation_header_inbg">
										特勤路线
										<br />
										马甸 昌平
										<br />
									</div>
								</td>
							</tr>
						</table>
					</td>
					<td style="width: 50px"></td>
					<td class="Simulation_header_bg">
						<table width="350px" border="0" cellspacing="0" cellpadding="0"
							align="center">
							<tr>
								<td>
										<div class="Simulation_header_inbg">
										特勤任务 &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;倒计时:1260秒
										<br />
										XXX访问长城
										<br />
										2012年12月1日9:00~11:00
										<br />
									</div>
								</td>
							</tr>
						</table>
					</td>
					<td></td>
				</tr>
				<tr>
					<td class="emptyRowHeight" colspan="5"></td>
				</tr>
				<tr>
				<td align="center" colspan="5">
					<canvas id="myCanvas" width="750px" height="20"></canvas>
				</td>
			  </tr>
				<tr>
					<td>
						<div class="navLeft" id="navLeft"></div>
					</td>
					<td align="center" class="road" colspan="3">
						<table width="750px" border="0" cellspacing="0" cellpadding="0"
							align="center">
							<tr>
								<td align="left" style="width: 97.5px">
									<div class="annunciator"></div>
								</td>
								<td align="left" style="width: 140.5px">
									<div class="annunciator"></div>
								</td>
								<td align="left" style="width: 260.5px">
									<div class="annunciator"></div>
								</td>
								<td align="left" style="width: 226.6px">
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
					<td class="emptyRowHeight" colspan="5"></td>
				</tr>
				<tr>
					<td></td>
					<td align="center" colspan="3">
						<table width="750px" border="0" cellspacing="0" cellpadding="0"
							align="center">
							<tr>
								<td align="left" style="width: 97.5px">
									<div style="padding-left: 0px;" id="intersection_1">
										路口A
									</div>
									<div>
										方向（东向西）
									</div>
								</td>
								<td align="left" style="width: 140.5px">
									<div style="padding-left: 0px;" id="intersection_1">
										路口A
									</div>
									<div>
										方向（东向西）
									</div>
								</td>
								<td align="left" style="width: 260.5px">
									<div style="padding-left: 0px;" id="intersection_1">
										路口A
									</div>
									<div>
										方向（东向西）
									</div>
								</td>
								<td align="left" style="width: 226.6px">
									<div style="padding-left: 0px;" id="intersection_1">
										路口A
									</div>
									<div>
										方向（东向西）
									</div>
								</td>
								<td align="left" style="width: 80px">
									<div style="padding-left: 0px;" id="intersection_1">
										路口A
									</div>
									<div>
										方向（东向西）
									</div>
								</td>
							</tr>
						</table>
					</td>
					<td></td>
				</tr>
				<tr>
					<td colspan="5" style="height: 20px"></td>
				</tr>
				<tr>
					<td></td>
					<td align="center" colspan="3">
						<table width="100%" border="0" cellspacing="0" cellpadding="0"
							align="center">
							<tr>
								<td>
									<div class="annunciator_show">

									</div>
									<div class="annunciatorlock_show">
                                        <span style="padding-left:30px">剩余时间：100s</span>
									</div>
								</td>
								<td>
									<div class="annunciator_show">

									</div>
										<div class="annunciatorlock_show">
                                         <span style="padding-left:30px">剩余时间：100s</span>
									</div>
								</td>
								<td>
									<div class="annunciator_show">

									</div>
										<div class="annunciatorlock_show">
                                         <span style="padding-left:30px">剩余时间：100s</span>
									</div>
								</td>
								<td>
									<div class="annunciator_show">

									</div>
										<div class="annunciatorlock_show">
                                       <span style="padding-left:30px">剩余时间：100s</span>
									</div>
								</td>
								<td>
									<div class="annunciator_show">

									</div>
										<div class="annunciatorlock_show">
                                      <span style="padding-left:30px">剩余时间：100s</span>
									</div>
								</td>

							</tr>
						</table>
					</td>
					<td></td>
				</tr>
				<tr>
					<td colspan="5" class="empty_tr"></td>
				</tr>
				<tr>
					<td></td>
					<td align="center" colspan="3">
						<table width="100%" border="0" cellspacing="0" cellpadding="0"
							align="center">
							<tr>
								<td align="center">
									<div class="annunciator_info">
										<div>
											特勤相位：
										</div>
										<div id="annunciator_phase_1">
										</div>
										<div>
											开启：
										</div>
										<div id="annunciator_lastTime_1">
										</div>
										<div>
											结束：
										</div>
										<div id="annunciator_lastTime_1">
										</div>
									</div>
								</td>
								<td align="center">
									<div class="annunciator_info">
										<div>
											特勤相位：
										</div>
										<div id="annunciator_phase_1">
										</div>
										<div>
											开启：
										</div>
										<div id="annunciator_lastTime_1">
										</div>
										<div>
											结束：
										</div>
										<div id="annunciator_lastTime_1">
										</div>
									</div>
								</td>
								<td align="center">
									<div class="annunciator_info">
										<div>
											特勤相位：
										</div>
										<div id="annunciator_phase_1">
										</div>
										<div>
											开启：
										</div>
										<div id="annunciator_lastTime_1">
										</div>
										<div>
											结束：
										</div>
										<div id="annunciator_lastTime_1">
										</div>
									</div>
								</td>
								<td align="center">
									<div class="annunciator_info">
										<div>
											特勤相位：
										</div>
										<div id="annunciator_phase_1">
										</div>
										<div>
											开启：
										</div>
										<div id="annunciator_lastTime_1">
										</div>
										<div>
											结束：
										</div>
										<div id="annunciator_lastTime_1">
										</div>
									</div>
								</td>
								<td align="center">
									<div class="annunciator_info">
										<div>
											特勤相位：
										</div>
										<div id="annunciator_phase_1">
										</div>
										<div>
											开启：
										</div>
										<div id="annunciator_lastTime_1">
										</div>
										<div>
											结束：
										</div>
										<div id="annunciator_lastTime_1">
										</div>
									</div>
								</td>
							</tr>
						</table>
					</td>
					<td></td>
				</tr>
			</table>
			<table width="800" border="0" cellspacing="0" cellpadding="0"
				class="botomTable">
				<tr>
					<td align="right" style="padding-right: 10px" colspan="5">
						<a class="button" style="width:70px"><span class="Simulation icon"></span>仿&nbsp;&nbsp;真</a>
					</td>
				</tr>
			</table>
		</div>

	</body>
	<script type="text/javascript"
		src="../../../jeasyui/jquery-1.7.2.min.js"></script>
	<script type="text/javascript" src="../../../js/slide.js"></script>
	<script type="text/javascript"
		src="../../../jeasyui/jquery.easyui.min.js"></script>
		
	<script type="text/javascript">

var timer;
var c=document.getElementById("myCanvas");
var cxt=c.getContext("2d");
var img=new Image()
img.src="../../../Image/car1.png";
cxt.drawImage(img,0,0);
var stepSecond = 300;
var i=0;
function draw() {
                 
                 cxt.clearRect(0, 0, 750,400);
                 cxt.save(); //保存画笔状态
                 cxt.translate(0+i, 0); //开始移动画笔
                 cxt.drawImage(img, 0, 0);
                 cxt.restore(); //绘制结束以后，恢复画笔状态*/
                 i++;
                 if(i>600)
                 {
                  clearInterval(timer);
                  }
            }
    timer= setInterval(draw, stepSecond);
</script>
</html>
