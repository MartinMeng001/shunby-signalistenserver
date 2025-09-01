<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<%
	String path = request.getContextPath();
%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
	<head>
		<title></title>
		 <link rel="stylesheet" href="../../../jeasyui/thems/default/easyui.css"  type="text/css"></link>
		<link rel="stylesheet" href="../../../jeasyui/thems/icon.css" type="text/css"></link>
		<link rel="stylesheet" href="../../../CSS/jeasyui.css" type="text/css"></link>
		<link rel="stylesheet" href="../../../CSS/Common.css" type="text/css"></link>
		<link rel="stylesheet" href="../../../CSS/jquery.multiselect2side.css"
			type="text/css"></link>
	</head>
	<body>

		
			<div style="width: 780px; height: 500px; float: left">
				<table width="780" border="0" cellspacing="0" cellpadding="0"
			align="center">
			<tr>
					<td class="emptyRowHeight" colspan="5"></td>
				</tr>
			<tr>
				<td></td>
				<td>
				     <div class="Simulation_header_bg">
					<table width="100%" border="0" cellspacing="0" cellpadding="0"
						align="center">
						<tr>
							<td width="100%" align="left">
								<div>
									区域协调方案仿真<br/>
									 干线路口：A路口，B路口 <br/>
								</div>
							</td>
						</tr>
					</table>
					</div>
				</td>
				<td></td>
			</tr>
			<tr>
					<td class="emptyRowHeight" colspan="3"></td>
				</tr>
			<tr>
				<td colspan="3">
				  &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp;  &nbsp;<span class="redHeaderTitle">第一次仿真</span>
				   <span class="redHeaderTitle">第二次仿真</span>
				   <span class="redHeaderTitle">第三次仿真</span>
				   <span class="redHeaderTitle">第四次仿真</span>			  
				</td>
			</tr>
			<tr>
				<td colspan="3" style="height: 20px"></td>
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
								<td align="left" style="width: 200.5px">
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
				<td align="center" style="">
					<table width="100%" border="0" cellspacing="0" cellpadding="0"
						align="center">
						<tr>
							<td>
								<div class="annunciator_show">
									
								</div>
							</td>
							<td>
								<div class="annunciator_show">
								
								</div>
							</td>
							<td>
								<div class="annunciator_show">
									
								</div>
							</td>
							<td>
								<div class="annunciator_show">
								
								</div>
							</td>
							<td>
								<div class="annunciator_show">
								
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
									<div>协调方案：</div>
									<div id="annunciator_lastTime_1">

									</div>
                                    <div>排队长度：</div>
									<div id="annunciator_lastTime_1">

									</div>
									<div>车流量：</div>
									<div id="annunciator_lastTime_1">
									</div>
								</div>
							</td>
							<td align="center">
								<div class="annunciator_info">
								  <div>相位：</div>
									<div id="annunciator_phase_1">
									</div>
									<div>协调方案：</div>
									<div id="annunciator_lastTime_1">

									</div>
                                    <div>排队长度：</div>
									<div id="annunciator_lastTime_1">

									</div>
									<div>车流量：</div>
									<div id="annunciator_lastTime_1">
									</div>
								</div>
							</td>
							<td align="center">
								<div class="annunciator_info">
								  <div>相位：</div>
									<div id="annunciator_phase_1">
									</div>
									<div>协调方案：</div>
									<div id="annunciator_lastTime_1">

									</div>
                                    <div>排队长度：</div>
									<div id="annunciator_lastTime_1">

									</div>
									<div>车流量：</div>
									<div id="annunciator_lastTime_1">
									</div>
								</div>
							</td>
							<td align="center">
								<div class="annunciator_info">
								  <div>相位：</div>
									<div id="annunciator_phase_1">
									</div>
									<div>协调方案：</div>
									<div id="annunciator_lastTime_1">

									</div>
                                    <div>排队长度：</div>
									<div id="annunciator_lastTime_1">

									</div>
									<div>车流量：</div>
									<div id="annunciator_lastTime_1">
									</div>
								</div>
							</td>
							<td align="center">
								<div class="annunciator_info">
								  <div>相位：</div>
									<div id="annunciator_phase_1">
									</div>
									<div>协调方案：</div>
									<div id="annunciator_lastTime_1">

									</div>
                                    <div>排队长度：</div>
									<div id="annunciator_lastTime_1">

									</div>
									<div>车流量：</div>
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
					<td class="emptyRowHeight" colspan="5"  style="width:800px"></td>
				</tr>
				<tr>
					<td align="right" style="padding-right: 10px" colspan="5">
						<a class="button"><span class="cog icon"></span>仿真</a>
						<a class="button"><span class="cog icon"></span>分析</a>

					
					</td>
				</tr>
			</table>
			</div>
		
	</body>
	<script type="text/javascript"  src="../../../jeasyui/jquery-1.7.2.min.js"></script>
	<script type="text/javascript" src="../../../js/slide.js"></script>
	<script type="text/javascript" src="../../../jeasyui/jquery.easyui.min.js"></script>
</html>
