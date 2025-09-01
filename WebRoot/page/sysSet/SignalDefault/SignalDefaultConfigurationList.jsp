<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<%
	String path = request.getContextPath();
	String basePath = request.getScheme() + "://"
			+ request.getServerName() + ":" + request.getServerPort()
			+ path + "/";
%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
	<head>

		<title>信号机预设配置</title>

		<meta http-equiv="pragma" content="no-cache">
		<meta http-equiv="cache-control" content="no-cache">
		<meta http-equiv="expires" content="0">
		<meta http-equiv="keywords" content="keyword1,keyword2,keyword3">
		<meta http-equiv="description" content="This is my page">

		<link rel="stylesheet" type="text/css"
			href="../../../CSS/PublicUI.css">
		<link rel="stylesheet" type="text/css"
			href="../../../CSS/stylesheets/css3buttons.css">

	</head>

	<body>
		<div class="contentarea">
			<div class="toptitlearea">
				&nbsp;&nbsp;系统-->信号机预设配置
			</div>
			<table cellpadding="0" cellspacing="0" border="0" class="listtable">
				<tr>
					<td class="workspace">
						地图
					</td>
					<td class="operatelistarea">
						<div class="operatetitle">
							&nbsp;&nbsp;信号机预设配置操作
						</div>
						<div class="operatebutton">
							<br />
							<a class="button"><span class="plus icon"></span>诱导信息预设</a>
							<br />
							<br />
							<a class="button"><span class="pen icon"></span>预设相位</a>
							<br />
							<br />
							<a class="button"><span class="cross icon"></span>检测器设置</a>
							<br />
							<br />
							<a class="button"><span class="cog icon"></span>控制优先顺序</a>
							<br />
							<br />
						</div>
						<div class="operatetitle">
							&nbsp;&nbsp;信号机列表
						</div>
						<div class="operatelist">
							<table cellpadding="0" cellspacing="0" border="0"
								class="operatelisttable">
								<tr>
									<th>
										名称
									</th>
									<th>
										路口形状
									</th>
								</tr>
								<tr>
									<td>
										信号机1
									</td>
									<td align="center" style="width: 70px;">
										<img src="../../Image/Intersection/lukou_01.jpg" />
									</td>
								</tr>
								<tr>
									<td>
										信号机2
									</td>
									<td align="center">
										<img src="../../Image/Intersection/lukou_02.jpg" />
									</td>
								</tr>
								<tr>
									<td>
										信号机3
									</td>
									<td align="center">
										<img src="../../Image/Intersection/lukou_03.jpg" />
									</td>
								</tr>
								<tr>
									<td>
										信号机4
									</td>
									<td align="center">
										<img src="../../Image/Intersection/lukou_04.jpg" />
									</td>
								</tr>
								<tr>
									<td>
										信号机5
									</td>
									<td align="center">
										<img src="../../Image/Intersection/lukou_05.jpg" />
									</td>
								</tr>
								<tr>
									<td>
										信号机6
									</td>
									<td align="center">
										<img src="../../Image/Intersection/lukou_06.jpg" />
									</td>
								</tr>
								<tr>
									<td>
										信号机7
									</td>
									<td align="center">
										<img src="../../Image/Intersection/lukou_07.jpg" />
									</td>
								</tr>
							</table>
						</div>
					</td>
				</tr>
			</table>
		</div>
	</body>
</html>
