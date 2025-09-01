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
		<title>路口仿真</title>
		<link rel="stylesheet" href="jeasyui/thems/default/easyui.css"
			type="text/css"></link>
		<link rel="stylesheet" href="../../../jeasyui/thems/gray/easyui.css" type="text/css"></link>
		<link rel="stylesheet" href="../../../jeasyui/thems/icon.css" type="text/css"></link>
		<link rel="stylesheet" href="../../../CSS/jeasyui.css" type="text/css"></link>
		<link rel="stylesheet" href="../../../CSS/CrossSim.css" type="text/css"></link>
		<link rel="stylesheet" href="../../../CSS/stylesheets/css3buttons.css" type="text/css"></link>
		<link rel="stylesheet" type="text/css" href="../../../CSS/PublicUI.css">
		<script type="text/javascript" src="../../../jeasyui/jquery-1.7.2.min.js"></script>
		<script type="text/javascript" src="../../../jeasyui/jquery.easyui.min.js"></script>
		<script type="text/javascript" src="../../../jeasyui/datagrid-scrollview.js"></script>
		<SCRIPT src="../../../js/common.js"  type="text/javascript"></SCRIPT>	
		<script type="text/javascript">

</script>
	</head>
	<body>
	<div class="contentarea">
			<div class="toptitlearea">
				&nbsp;&nbsp;仿真-->信号机路口仿真
			</div>
			<table cellpadding="0" cellspacing="0" border="0" style="height:100%;width:100%">
				<tr>
					<td class="emptyRowHeight" colspan="2"></td>
				</tr>
				<tr>
					<td class="emptyRowHeight" colspan="2"></td>
				</tr>
				<tr>
					<td class="emptyRowHeight" colspan="2"></td>
				</tr>
				<tr>
					<td class="windownLeftArea" align=center>
						<div id="tt" class="crosssim" style="text-align:">
							<table style="padding-left:80px;float:left;" border="0">
								<tr>
									<td width="20px">
									</td>
									<td width="20px">
										<img id="img2right" src="../../../Image/direction/direction_north_right_green.png"/>
									</td>
									<td width="20px">
										<img id="img2foot" src="../../../Image/direction/direction_north_footman_green.png"/>
									</td>
									<td width="20px">
										<img id="img2nonm" src="../../../Image/direction/direction_north_non-motorized_green.png"/>
									</td>
									<td width="20px">
										<img id="img2str" src="../../../Image/direction/direction_north_straight_green.png"/>
									</td>
									<td width="20px">
										<img id="img2left" src="../../../Image/direction/direction_north_left_green.png"/>
									</td>
									<td width="20px">
										<img id="img2turn" src="../../../Image/direction/direction_north_turn_green.png"/>
									</td>
									<td>
										<div class="black_n_light">
											<table style="height: 45px;width:20px;padding-left:2px" border="0">
												<tr>
													<td id="td4r">
													</td>
												</tr>
												<tr>
													<td id="td4y">
													</td>
												</tr>
												<tr>
													<td id="td4g">
													</td>
												</tr>
											</table>
										</div>
									</td>
									<td>
										<div class="black_n_light">
											<table style="height: 45px;width:20px;padding-left:2px" border="0">
												<tr>
													<td id="td5r">
													</td>
												</tr>
												<tr>
													<td id="td5y">
													</td>
												</tr>
												<tr>
													<td id="td5g">
													</td>
												</tr>
											</table>
										</div>
									</td>
									<td>
										<div class="black_n_light">
											<table style="height: 45px;width:20px;padding-left:2px" border="0">
												<tr>
													<td id="td6r">
													</td>
												</tr>
												<tr>
													<td id="td6y">
													</td>
												</tr>
												<tr>
													<td id="td6g">
													</td>
												</tr>
											</table>
										</div>
									</td>
								</tr>
								<tr>
									<td class="emptyRowHeight" colspan="9"></td>
								</tr>
								<tr>
									<td class="emptyRowHeight" colspan="9"></td>
								</tr>
								<tr>
									<td class="emptyRowHeight" colspan="9"></td>
								</tr>
							</table>
							<table border="0" align="center">
								<tr>
									<td height="20px" width="45px">
										<div class="black_w_light">
											<table style="height: 20px;width:45px;padding-top:2px" border="0">
												<tr>
													<td id="td3r">
													</td>
													<td id="td3y">
													</td>
													<td id="td3g">
													</td>
												</tr>
											</table>
										</div>
									</td>
									<td height="20px" width="300px">
									</td>
									<td height="20px" width="45px">
									</td>
								</tr>
								<tr>
									<td height="20px" width="45px">
										<div class="black_w_light">
											<table style="height: 20px;width:45px;padding-top:2px" border="0">
												<tr>
													<td id="td2r">
													</td>
													<td id="td2y">
													</td>
													<td id="td2g">
													</td>
												</tr>
											</table>
										</div>
									</td>
									<td height="20px" width="300px">
									</td>
									<td height="20px" width="45px">
										<img id="img3right" src="../../../Image/direction/direction_east_right_green.png"/>
									</td>
								</tr>
								<tr id="tr3">
									<td height="20px" width="45px">
										<div class="black_w_light">
											<table style="height: 20px;width:45px;padding-top:2px" border="0">
												<tr>
													<td id="td1r">
													</td>
													<td id="td1y">
													</td>
													<td id="td1g">
													</td>
												</tr>
											</table>
										</div>
									</td>
									<td height="20px" width="300px">
									</td>
									<td id="wtd1" height="20px" width="45px">
										<img id="img3foot" src="../../../Image/direction/direction_east_footman_green.png"/>
									</td>
								</tr>
								<tr>
									<td height="20px" width="45px" align="center">
										<img id="img1turn" src="../../../Image/direction/direction_west_turn_green.png"/>
									</td>
									<td height="20px" width="300px">
									</td>
									<td height="20px" width="45px">
										<img id="img3nonm" src="../../../Image/direction/direction_east_non-motorized_green.png"/>
									</td>
								</tr>
								<tr>
									<td height="20px" width="45px" align="center">
										<img id="img1left" src="../../../Image/direction/direction_west_left_green.png"/>
									</td>
									<td height="20px" width="300px">
									</td>
									<td height="20px" width="45px">
										<img id="img3str" src="../../../Image/direction/direction_east_straight_green.png"/>
									</td>
								</tr>
								<tr>
									<td height="20px" width="45px" align="center" >
										<img id="img1str" src="../../../Image/direction/direction_west_straight_green.png"/>
									</td>
									<td height="20px" width="300px">
									</td>
									<td height="20px" width="45px">
										<img id="img3left" src="../../../Image/direction/direction_east_left_green.png"/>
									</td>
								</tr>
								<tr>
									<td height="20px" width="45px" align="center">
										<img id="img1nonm" src="../../../Image/direction/direction_west_non-motorized_green.png"/>
									</td>
									<td height="20px" width="300px">
									</td>
									<td height="20px" width="45px">
										<img id="img3turn" src="../../../Image/direction/direction_east_turn_green.png"/>
									</td>
								</tr>
								<tr id="tr7">
									<td height="20px" width="45px"  align="center">
										<img id="img1foot" src="../../../Image/direction/direction_west_footman_green.png"/>
									</td>
									<td height="20px" width="300px">
									</td>
									<td height="20px" width="45px">
										<div class="black_e_light">
											<table style="height: 20px;width:45px;padding-top:2px" border="0">
												<tr>
													<td id="td7g">
													</td>
													<td id="td7y">
													</td>
													<td id="td7r">
													</td>
												</tr>
											</table>
										</div>
									</td>
								</tr>
								<tr>
									<td height="20px" width="45px"  align="center">
										<img id="img1right" src="../../../Image/direction/direction_west_right_green.png"/>
									</td>
									<td height="20px" width="300px">
										
									</td>
									<td height="20px" width="45px">
										<div class="black_e_light">
											<table style="height: 20px;width:45px;padding-top:2px" border="0">
												<tr>
													<td id="td8g">
													</td>
													<td id="td8y">
													</td>
													<td id="td8r">
													</td>
												</tr>
											</table>
										</div>
									</td>
								</tr>
								<tr>
									<td height="20px" width="45px">
									</td>
									<td height="20px" width="300px">
									</td>
									<td height="20px" width="45px">
										<div class="black_e_light">
											<table style="height: 20px;width:45px;padding-top:2px" border="0">
												<tr>
													<td id="td9g">
													</td>
													<td id="td9y">
													</td>
													<td id="td9r">
													</td>
												</tr>
											</table>
										</div>
									</td>
								</tr>
							</table>
							<table style="padding-left:82px;float:left;" border="0">
								<tr>
									<td class="emptyRowHeight" colspan="9"></td>
								</tr>
								<tr>
									<td class="emptyRowHeight" colspan="9"></td>
								</tr>
								<tr>
									<td class="emptyRowHeight" colspan="9"></td>
								</tr>
								<tr>
									<td>
										<div class="black_s_light">
											<table style="height: 45px;width:20px;padding-left:2px" border="0">
												<tr>
													<td id="td12g">
													</td>
												</tr>
												<tr>
													<td id="td12y">
													</td>
												</tr>
												<tr>
													<td id="td12r">
													</td>
												</tr>
											</table>
										</div>
									</td>
									<td>
										<div class="black_s_light">
											<table style="height: 45px;width:20px;padding-left:2px" border="0">
												<tr>
													<td id="td11g">
													</td>
												</tr>
												<tr>
													<td id="td11y">
													</td>
												</tr>
												<tr>
													<td id="td11r" style="padding-left:1px">
													</td>
												</tr>
											</table>
										</div>
									</td>
									<td>
										<div class="black_s_light">
											<table style="height: 45px;width:20px;padding-left:2px" border="0">
												<tr>
													<td id="td10g">
													</td>
												</tr>
												<tr>
													<td id="td10y">
													</td>
												</tr>
												<tr>
													<td id="td10r">
													</td>
												</tr>
											</table>
										</div>
									</td>
									<td width="20px">
										<img id="img4turn" src="../../../Image/direction/direction_south_turn_green.png"/>
									</td>
									<td width="20px">
										<img id="img4left" src="../../../Image/direction/direction_south_left_green.png"/>
									</td>
									<td width="20px">
										<img id="img4str" src="../../../Image/direction/direction_south_straight_green.png"/>
									</td>
									<td width="20px">
										<img id="img4nonm" src="../../../Image/direction/direction_south_non-motorized_green.png"/>
									</td>
									<td width="20px">
										<img id="img4foot" src="../../../Image/direction/direction_south_footman_green.png"/>
									</td>
									<td width="20px">
										<img id="img4right" src="../../../Image/direction/direction_south_right_green.png"/>
									</td>
									<td width="20px">
									</td>
								</tr>
							</table>
						</div>
					</td>
					<td class="operatelistarea" valign="top">
						<div class="operatetitle">
							&nbsp;&nbsp;操作区域
						</div>
						<div class="operatebutton">
							<br />
							<br />
							<a href="javascript:start()" class="button" style="width: 70px;padding-left:20px"><span
								class="plus icon"></span>开&nbsp;&nbsp;始</a>
							<br />
							<br />
							<a href="javascript:end()" class="button" style="width: 70px;padding-left:20px"><span
								class="pen icon"></span>结&nbsp;&nbsp;束</a>
							<br />
							<br />
							<a href="javascript:reload()" class="button" style="width: 70px;padding-left:20px"><span
								class="cross icon"></span>刷&nbsp;&nbsp;新</a>
							<br />
							<br /> 
						</div>
						<div class="operatetitle">
							&nbsp;&nbsp;仿真结果
						</div>
						<table style="padding-left:20px">
							<tr>
								<td class="emptyRowHeight"></td>
							</tr>
							<tr>	
								<td>
									<div>
										<span>仿真时间：</span><span id="time"></span>
									</div>
								</td>
							</tr>
							<tr>
								<td class="emptyRowHeight"></td>
							</tr>
							<tr>
								<td>
									<div>
										<span>排队长度：</span><span id="length"></span>
									</div>
								</td>
							</tr>
						</table>
					</td>
				</tr>
			</table>
		</div>
	</body>

	<script type="text/javascript">
	var lastIndex = 0;
	$(function() {
		for(var i=0;i<4;i++)
		{	
			var imgturn="#img"+(i+1)+"turn";
			var imgleft="#img"+(i+1)+"left";
			var imgstr="#img"+(i+1)+"str";
			var imgnonm="#img"+(i+1)+"nonm";
			var imgfoot="#img"+(i+1)+"foot";
			var imgright="#img"+(i+1)+"right";
				{$(imgturn).hide();}
				{$(imgleft).hide();}
				{$(imgstr).hide();}
				{$(imgnonm).hide();}
				{$(imgfoot).hide();}
				{$(imgright).hide();}
		}
	})
	function start(){
		GetSimulationInfo();
	}
	function reload(){
		var light=[{
				"red":"1","yellow":"0","green":"0"
				},{
				"red":"1","yellow":"0","green":"0"
				},{
				"red":"1","yellow":"0","green":"0"
				},{
				"red":"1","yellow":"0","green":"0"
				},{
				"red":"0","yellow":"0","green":"1"
				},{
				"red":"0","yellow":"0","green":"1"
				},{
				"red":"1","yellow":"0","green":"0"
				},{
				"red":"1","yellow":"0","green":"0"
				},{
				"red":"1","yellow":"0","green":"0"
				},{
				"red":"1","yellow":"0","green":"0"
				},{
				"red":"0","yellow":"0","green":"1"
				},{
				"red":"0","yellow":"0","green":"1"
				}]
		
		var	phase=[{
				"turn":"0","left":"0","straight":"0","nonm":"1","foot":"1","right":"1"
				},{
				"turn":"0","left":"0","straight":"0","nonm":"1","foot":"1","right":"1"
				},{
				"turn":"0","left":"0","straight":"0","nonm":"1","foot":"1","right":"1"
				},{
				"turn":"0","left":"0","straight":"0","nonm":"1","foot":"1","right":"1"
				}]
				
		var	time=50;
		var	length=20;
		$("#time").html(time);
		$("#length").html(length);
		
		for(var i=0;i<light.length;i++)
		{
			var tdr="#td"+(i+1)+"r";
			var tdy="#td"+(i+1)+"y";
			var tdg="#td"+(i+1)+"g";
			
			$(tdr).removeClass("red_light");	
			$(tdy).removeClass("yellow_light");
			$(tdg).removeClass("green_light");	
				
			if(parseInt(light[i].red)==1)
				{$(tdr).addClass("red_light");}
			if(parseInt(light[i].yellow)== 1)
				{$(tdy).addClass("yellow_light");}
			if(parseInt(light[i].green)== 1)
				{$(tdg).addClass("green_light");}
		}
		
		for(var i=0;i<phase.length;i++)
		{	
			var imgturn="#img"+(i+1)+"turn";
			var imgleft="#img"+(i+1)+"left";
			var imgstr="#img"+(i+1)+"str";
			var imgnonm="#img"+(i+1)+"nonm";
			var imgfoot="#img"+(i+1)+"foot";
			var imgright="#img"+(i+1)+"right";
			
			if(parseInt(phase[i].turn)==1)
				{$(imgturn).show();} 	
			else
				{$(imgturn).hide();}
			if(parseInt(phase[i].left)==1)
				{$(imgleft).show();} 	
			else
				{$(imgleft).hide();}
			if(parseInt(phase[i].straight)==1)
				{$(imgstr).show();} 	
			else
				{$(imgstr).hide();}
			if(parseInt(phase[i].nonm)==1)
				{$(imgnonm).show();} 	
			else
				{$(imgnonm).hide();}
			if(parseInt(phase[i].foot)==1)
				{$(imgfoot).show();} 	
			else
				{$(imgfoot).hide();}
			if(parseInt(phase[i].right)==1)
				{$(imgright).show();} 	
			else
				{$(imgright).hide();}
		}
	}
	function GetSimulationInfo(){
		var light=[{
				"red":"1","yellow":"0","green":"0"
				},{
				"red":"0","yellow":"0","green":"1"
				},{
				"red":"0","yellow":"0","green":"1"
				},{
				"red":"0","yellow":"1","green":"0"
				},{
				"red":"1","yellow":"0","green":"0"
				},{
				"red":"0","yellow":"0","green":"1"
				},{
				"red":"1","yellow":"0","green":"0"
				},{
				"red":"0","yellow":"0","green":"1"
				},{
				"red":"0","yellow":"0","green":"1"
				},{
				"red":"0","yellow":"1","green":"0"
				},{
				"red":"1","yellow":"0","green":"0"
				},{
				"red":"0","yellow":"0","green":"1"
				}]
		
		var	phase=[{
				"turn":"0","left":"0","straight":"1","nonm":"1","foot":"1","right":"1"
				},{
				"turn":"1","left":"0","straight":"0","nonm":"1","foot":"1","right":"1"
				},{
				"turn":"0","left":"0","straight":"1","nonm":"1","foot":"1","right":"1"
				},{
				"turn":"1","left":"0","straight":"0","nonm":"1","foot":"1","right":"1"
				}]
				
		var	time=50;
		var	length=20;
		$("#time").html(time);
		$("#length").html(length);
		
		for(var i=0;i<light.length;i++)
		{
			var tdr="#td"+(i+1)+"r";
			var tdy="#td"+(i+1)+"y";
			var tdg="#td"+(i+1)+"g";
			
			$(tdr).removeClass("red_light");	
			$(tdy).removeClass("yellow_light");
			$(tdg).removeClass("green_light");	
				
			if(parseInt(light[i].red)==1)
				{$(tdr).addClass("red_light");}
			if(parseInt(light[i].yellow)== 1)
				{$(tdy).addClass("yellow_light");}
			if(parseInt(light[i].green)== 1)
				{$(tdg).addClass("green_light");}
		}
		
		for(var i=0;i<phase.length;i++)
		{	
			var imgturn="#img"+(i+1)+"turn";
			var imgleft="#img"+(i+1)+"left";
			var imgstr="#img"+(i+1)+"str";
			var imgnonm="#img"+(i+1)+"nonm";
			var imgfoot="#img"+(i+1)+"foot";
			var imgright="#img"+(i+1)+"right";
			
			if(parseInt(phase[i].turn)==1)
				{$(imgturn).show();} 	
			else
				{$(imgturn).hide();}
			if(parseInt(phase[i].left)==1)
				{$(imgleft).show();} 	
			else
				{$(imgleft).hide();}
			if(parseInt(phase[i].straight)==1)
				{$(imgstr).show();} 	
			else
				{$(imgstr).hide();}
			if(parseInt(phase[i].nonm)==1)
				{$(imgnonm).show();} 	
			else
				{$(imgnonm).hide();}
			if(parseInt(phase[i].foot)==1)
				{$(imgfoot).show();} 	
			else
				{$(imgfoot).hide();}
			if(parseInt(phase[i].right)==1)
				{$(imgright).show();} 	
			else
				{$(imgright).hide();}
		}
	}
</script>

</html>
