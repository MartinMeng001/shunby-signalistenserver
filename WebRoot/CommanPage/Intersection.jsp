<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
	<head>
		<title>通道设置</title>
		<meta http-equiv="pragma" content="no-cache">
		<meta http-equiv="cache-control" content="no-cache">
		<meta http-equiv="expires" content="0">
		<meta http-equiv="keywords" content="keyword1,keyword2,keyword3">
		<meta http-equiv="description" content="This is my page">

		<link rel="stylesheet" href="../CSS/IntersectionSet.css"
			type="text/css" />
		<script type="text/javascript" src="../jeasyui/jquery-1.7.2.min.js"></script>
		<script type="text/javascript" src="../js/IntersectionSet.js"></script>

	</head>
	<body>
	<div>
		<table id="ISTD" class="phasePic" cellpadding="0" cellspacing="0"
			border="0">
			<tr>
				<td class="ISTopLeft"></td>
				<td id="topCenterTD" class="ISTopCenter" align="center"
					valign="bottom"></td>
				<td class="ISTopRight"></td>
			</tr>
			<tr>
				<td id="centerLeftTD" class="ISCenterLeft" align="right"
					valign="middle"></td>
				<td id="centercenterTD" class="ISCenterCenter">
					<table cellpadding="0" cellspacing="0" border="0"
						class="Sidewalktable">
						<tr>
							<td></td>
							<td id="topSidewalk" onclick="SetDirection(this);" height="16px"
								align="center" valign="middle"></td>
							<td></td>
						</tr>
						<tr>
							<td id="leftSidewalk" onclick="SetDirection(this);" width="16px"
								align="center" valign="middle"></td>
							<td style="width: 158px; height: 157px;"></td>
							<td id="rightSidewalk" onclick="SetDirection(this);" width="16px"
								align="center" valign="middle"></td>
						</tr>
						<tr>
							<td></td>
							<td id="bottomSidewalk" onclick="SetDirection(this);"
								height="16px" align="center" valign="middle"></td>
							<td></td>
						</tr>
					</table>
				</td>
				<td id="centerRightTD" class="ISCenterRight" align="left"
					valign="middle"></td>
			</tr>
			<tr>
				<td class="ISBottomLeft"></td>
				<td id="bottomCenterTD" class="ISBottomCenter" align="center"
					valign="top"></td>
				<td class="ISBottomRight"></td>
			</tr>
		</table>
		<br />
		<input id="hidselecttd" type="hidden" value="" />
		<table id="setDirection" class="setdirtable">
			<tr>
				<td>
					<img src="../Image/direction/direction_south_straight_green.png"
						onclick="SetDirImg(this,'bottom');" />
				</td>
				<td>
					<img src="../Image/direction/direction_south_right_green.png"
						onclick="SetDirImg(this,'bottom');" />
				</td>
				<td>
					<img src="../Image/direction/direction_south_left_green.png"
						onclick="SetDirImg(this,'bottom');" />
				</td>
				<td>
					<img src="../Image/direction/direction_east_footman_green.png"
						onclick="SetDirImg(this,'swbottom');" />
				</td>
			</tr>
			<tr>
				<td>
					<img src="../Image/direction/direction_north_straight_green.png"
						onclick="SetDirImg(this,'top');" />
				</td>
				<td>
					<img src="../Image/direction/direction_north_left_green.png"
						onclick="SetDirImg(this,'top');" />
				</td>
				<td>
					<img src="../Image/direction/direction_north_right_green.png"
						onclick="SetDirImg(this,'top');" />
				</td>
				<td>
					<img src="../Image/direction/direction_west_footman_green.png"
						onclick="SetDirImg(this, 'swtop');" />
				</td>
			</tr>
			<tr>
				<td>
					<img src="../Image/direction/direction_west_straight_green.png"
						onclick="SetDirImg(this,'left');" />
				</td>
				<td>
					<img src="../Image/direction/direction_west_left_green.png"
						onclick="SetDirImg(this,'left');" />
				</td>
				<td>
					<img src="../Image/direction/direction_west_right_green.png"
						onclick="SetDirImg(this,'left');" />
				</td>
				<td>
					<img src="../Image/direction/direction_north_footman_green.png"
						onclick="SetDirImg(this,'swleft');" />
				</td>
			</tr>
			<tr>
				<td>
					<img src="../Image/direction/direction_east_straight_green.png"
						onclick="SetDirImg(this,'right');" />
				</td>
				<td>
					<img src="../Image/direction/direction_east_left_green.png"
						onclick="SetDirImg(this,'right');" />
				</td>
				<td>
					<img src="../Image/direction/direction_east_right_green.png"
						onclick="SetDirImg(this, 'right');" />
				</td>
				<td>
					<img src="../Image/direction/direction_south_footman_green.png"
						onclick="SetDirImg(this,'swright');" />
				</td>
			</tr>
		</table>
		<br />
		<input type="button" value="Save" onclick="Save()" />

		<input type="hidden" value="" id="hidtop" />

		<input type="hidden" value="" id="hidbottom" />

		<input type="hidden" value="" id="hidleft" />

		<input type="hidden" value="" id="hidright">
		<div id="export"></div>
	</div>
		<script type="text/javascript">
	$(function() {
		var ISectiontype = "0";

		document.getElementById("ISTD").style.background = "url(../Image/Intersection/Intersection_bg.png) no-repeat";
		
		var roadcount=10;//车道数
		PaintRoad(roadcount,ISectiontype);
		
		var arrlist = new Array(['toptd2','top','direction_north_straight_green.png'],
		['bottomtd2','bottom','direction_south_straight_green.png']);
		
		for(var i=0;i<arrlist.length;i++){
			LoadDirImg(arrlist[i][0],arrlist[i][1],arrlist[i][2]);
		}
	});
	
	function Save(){
		SaveDir();
		
		var ss =document.getElementById("hidtop").value
		+"<br/>"+document.getElementById("hidbottom").value
		+"<br/>"+document.getElementById("hidleft").value
		+"<br/>"+document.getElementById("hidright").value;
		
		
		document.getElementById("export").innerHTML=ss;
	}
</script>
	</body>
</html>