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

	</head>
	<body>
	<div style="background:white">
	       <div class="contentarea">
			<div class="toptitlearea">
				&nbsp;&nbsp;仿真-->干线协调方案仿真
			</div>
			<table  border="0" cellspacing="0" cellpadding="0"
				align="center" class="listtable">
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
											干线路口：XX路口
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
					<td align="center"  class="roadbg">
						<canvas id="myCanvas" width="900px" height="20"></canvas>
					</td>
					<td width="60px"></td>
				</tr>
				<tr>
				    <td width="60px"></td>
					<td align="center" class="roadbg">
						<canvas id="myCanvas2" width="900px" height="20"></canvas>
					</td>
					<td width="60px"></td>
				</tr>
				<tr>
					<td class="emptyRowHeight" colspan="3"></td>
				</tr>
				 <tr>
				  <td width="60px"></td>
				  <td align="center" class="road">
				   <table width="900px" border="0" cellspacing="0" cellpadding="0"
							align="center">
							<tr>
								<td align="left" style="width: 97.5px">
									<div class="annunciator"></div>
								</td>
								<td align="left" style="width: 140.5px">
									<div class="annunciator"></div>
								</td>
								<td align="left" style="width: 200.5px">
									<div class="annunciator"></div>
								</td>
								<td align="left" style="width: 226.6px">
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
				  	<td width="60px"></td>
				</tr>
				<tr>
					<td class="emptyRowHeight" colspan="3"></td>
				</tr>
				<tr>
					<td width="60px"></td>
					<td align="center">
						<table width="900px" border="0" cellspacing="0" cellpadding="0"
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
								<td align="left" style="width: 200.5px">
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
					<td width="60px"></td>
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
								<td>
									<div class="annunciator_show">
                                       <div class="annunciator_countdown" id="countdown1">
                                        100
									   </div>
									</div>

								</td>
								<td>
									<div class="annunciator_show">
                                      <div class="annunciator_countdown" id="countdown2">
                                        100
									   </div>
									</div>

								</td>
								<td>
									<div class="annunciator_show">
                                          <div class="annunciator_countdown" id="countdown3">
                                        100
									   </div>
									</div>

								</td>
								<td>
									<div class="annunciator_show">
                                        <div class="annunciator_countdown" id="countdown4">
                                        100
									   </div>
									</div>

								</td>
								<td>
									<div class="annunciator_show">
                                           <div class="annunciator_countdown" id="countdown5">
                                        100
									   </div>
									</div>

								</td>
                                <td>
									<div class="annunciator_show">
                                          <div class="annunciator_countdown" id="countdown6">
                                        100
									   </div>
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
				  <td width="60px"></td>
				  <td width="900px">
				     <table width="100%" border="0" cellspacing="0" cellpadding="0">
				      <tr>
				        <td width="100px" align="left">&nbsp;&nbsp;调整正向速度：</td>
				        <td align="left" width="130px"><input name="txtAdjustSpeed" type="text" id="txtAdjustSpeed" /></td>
				        <td align="left" width="130px">
							<select  name="state" style="width:120px;">
								<option value="A1">
									正向监控
								</option>
								<option value="A2">
									反向监控
								</option>
								<option value="A3">
									双向监控
								</option>
							</select>
						</td>
					   <td align="left">
						<a class="button"><span class="cog icon"></span>仿真</a>
						<a class="button"><span class="cog icon"></span>分析</a>
					    </td>
				      </tr>
				     </table>
				  </td>
				  <td width="60px"></td>
				</tr>
				<tr>
					<td colspan="3" class="empty_tr"><br><br></td>
				</tr>
			</table>
			</div>
			</div>
	</body>
	<script type="text/javascript" src="../../../jeasyui/jquery-1.7.2.min.js"></script>
	<script type="text/javascript" src="../../../js/slide.js"></script>
	<script type="text/javascript" src="../../../jeasyui/jquery.easyui.min.js"></script>
	<script type="text/javascript">
		var timer;
		var c=document.getElementById("myCanvas");
		var c2=document.getElementById("myCanvas2");
		var cxt=c.getContext("2d");
		var cxtcar=c.getContext("2d");
		var cObj=c.getContext("2d");
		var cxt2=c2.getContext("2d");
		var cxt2car=c2.getContext("2d");
		var cObj2=c2.getContext("2d");
		var img=new Image()
			img.src="../../../Image/car1.png";
		var img2=new Image()
			img2.src="../../../Image/car2.png";
			cxt.drawImage(img,0,20);
			cxtcar.drawImage(img,0,20);
			cxt2.drawImage(img,900,20);
			cxt2car.drawImage(img,900,20);
		var stepSecond = 300;
		var i=0;
		var j=900;
		var n=0;
		var m=900;
		var count=100;//临时测试数据
		function draw() {
                
                 cxt.clearRect(0, 0, 900,30);
                 cxt.save(); //保存画笔状态
                 cxt.translate(2+i, 0); //开始移动画笔
                 cxt.drawImage(img, 0, 0);
                 cxt.restore(); //绘制结束以后，恢复画笔状态*/
                
                 
                 cObj.fillStyle = "rgba(0,255,0,0.5)"
                 cObj.fillRect(0,10,i,20);
                 i++;
                 if(i>120)
                 {
            
                 	cxtcar.save(); //保存画笔状态
                 	cxtcar.translate(0+n, 0); //开始移动画笔
                 	cxtcar.drawImage(img, 0, 0);
                	cxtcar.restore(); //绘制结束以后，恢复画笔状态*/
                	n++;
                 }
                 if(i>600)
                 {
                  clearInterval(timer);
                  }
                  
                 cxt2.clearRect(0, 0, 900,30);
                 cxt2.save(); //保存画笔状态
                 cxt2.translate(j-20, 0); //开始移动画笔
                 cxt2.drawImage(img2, 0, 0);
                 cxt2.restore(); //绘制结束以后，恢复画笔状态*/
                
                 cObj2.fillStyle = "rgba(0,255,0,0.5)"
                 cObj2.fillRect(j+20,10,i,20);
                 j--;
                 if(j<780)
                 {
               
                  	 cxt2car.save(); //保存画笔状态
                	 cxt2car.translate(m, 0); //开始移动画笔
                 	 cxt2car.drawImage(img2, 0, 0);
                 	 cxt2car.restore(); //绘制结束以后，恢复画笔状态*/
                 	 m--
                 }
                 if(j<200)
                 {
                  clearInterval(timer);
                 }
                 for(var k=1 ;k<=6;k++)
                 {
                     $('#countdown'+k).html(count);
                 }
           count--;
            }
    	timer= setInterval(draw, stepSecond);
    	
</script>
</html>
