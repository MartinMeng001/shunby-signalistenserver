function getElementsByClassName(clsName, tagName) {

	var ClassElements = [];
	selElements = document.getElementsByTagName(tagName);

	for ( var i = 0; i < selElements.length; i++) {
		if (selElements[i].className == clsName) {
			ClassElements[ClassElements.length] = selElements[i];

		}
	}
	return ClassElements;
}

function SetDirImg(obj, dirtype, urlPrefix) {

	var selecttdid = document.getElementById("hidselecttd").value;
	
	if (selecttdid == "") {
		alert("请选择方向");
		return;
	}
	var selecttd = document.getElementById(selecttdid);

	var imgsrc = "";

	var interdir = "";
	
	if (selecttdid.indexOf('top') != -1) {
		interdir = "top";
		switch (dirtype) {
			case "Straight":
				imgsrc = "src=\"" + urlPrefix + "Image/direction/direction_north_straight_green.png\" alt=\"" + dirtype + "\"";
				break;
			case "Turnleft":
				imgsrc = "src=\"" + urlPrefix + "Image/direction/direction_north_left_green.png\" alt=\"" + dirtype + "\"";
				break;
			case "Turnright":
				imgsrc = "src=\"" + urlPrefix + "Image/direction/direction_north_right_green.png\" alt=\"" + dirtype + "\"";
				break;
			case "Turn":
				imgsrc = "src=\"" + urlPrefix + "Image/direction/direction_north_turn_green.png\" alt=\"" + dirtype + "\"";
				break;
			case "Nonmotorized":
				imgsrc = "src=\"" + urlPrefix + "Image/direction/direction_north_non-motorized_green.png\" alt=\"" + dirtype + "\"";
				break;
			case "Footman":
				imgsrc = "src=\"" + urlPrefix + "Image/direction/direction_west_footman_green.png\" alt=\"" + dirtype + "\"";
				break;
		}
	}
	if (selecttdid.indexOf('bottom') != -1) {
		interdir ="bottom";
		switch (dirtype) {
			case "Straight":
				imgsrc = "src=\"" + urlPrefix + "Image/direction/direction_south_straight_green.png\" alt=\"" + dirtype + "\"";
				break;
			case "Turnleft":
				imgsrc = "src=\"" + urlPrefix + "Image/direction/direction_south_left_green.png\" alt=\"" + dirtype + "\"";
				break;
			case "Turnright":
				imgsrc = "src=\"" + urlPrefix + "Image/direction/direction_south_right_green.png\" alt=\"" + dirtype + "\"";
				break;
			case "Turn":
				imgsrc = "src=\"" + urlPrefix + "Image/direction/direction_south_turn_green.png\" alt=\"" + dirtype + "\"";
				break;
			case "Nonmotorized":
				imgsrc = "src=\"" + urlPrefix + "Image/direction/direction_south_non-motorized_green.png\" alt=\"" + dirtype + "\"";
				break;
			case "Footman":
				imgsrc = "src=\"" + urlPrefix + "Image/direction/direction_east_footman_green.png\" alt=\"" + dirtype + "\"";
				break;
		}
	}
	if (selecttdid.indexOf('left') != -1) {
		interdir="left";
		switch (dirtype) {
			case "Straight":
				imgsrc = "src=\"" + urlPrefix + "Image/direction/direction_west_straight_green.png\" alt=\"" + dirtype + "\"";
				break;
			case "Turnleft":
				imgsrc = "src=\"" + urlPrefix + "Image/direction/direction_west_left_green.png\" alt=\"" + dirtype + "\"";
				break;
			case "Turnright":
				imgsrc = "src=\"" + urlPrefix + "Image/direction/direction_west_right_green.png\" alt=\"" + dirtype + "\"";
				break;
			case "Turn":
				imgsrc = "src=\"" + urlPrefix + "Image/direction/direction_west_turn_green.png\" alt=\"" + dirtype + "\"";
				break;
			case "Nonmotorized":
				imgsrc = "src=\"" + urlPrefix + "Image/direction/direction_west_non-motorized_green.png\" alt=\"" + dirtype + "\"";
				break;
			case "Footman":
				imgsrc = "src=\"" + urlPrefix + "Image/direction/direction_north_footman_green.png\" alt=\"" + dirtype + "\"";
				break;
		}
	}
	if (selecttdid.indexOf('right') != -1) {
		interdir="right";
		switch (dirtype) {
			case "Straight":
				imgsrc = "src=\"" + urlPrefix + "Image/direction/direction_east_straight_green.png\" alt=\"" + dirtype + "\"";
				break;
			case "Turnleft":
				imgsrc = "src=\"" + urlPrefix + "Image/direction/direction_east_left_green.png\" alt=\"" + dirtype + "\"";
				break;
			case "Turnright":
				imgsrc = "src=\"" + urlPrefix + "Image/direction/direction_east_right_green.png\" alt=\"" + dirtype + "\"";
				break;
			case "Turn":
				imgsrc = "src=\"" + urlPrefix + "Image/direction/direction_east_turn_green.png\" alt=\"" + dirtype + "\"";
				break;
			case "Nonmotorized":
				imgsrc = "src=\"" + urlPrefix + "Image/direction/direction_east_non-motorized_green.png\" alt=\"" + dirtype + "\"";
				break;
			case "Footman":
				imgsrc = "src=\"" + urlPrefix + "Image/direction/direction_south_footman_green.png\" alt=\"" + dirtype + "\"";
				break;
		}
	}
	selecttd.innerHTML = "<img " + imgsrc + "/>";
	
	SetList(interdir,2);
}

function SetDirection(obj) {
	var tbrows = 0;
	var tbcells = 0;
	if (document.getElementById("toptable") != null) {
		tbrows = document.getElementById("toptable").rows.length;
		if (tbrows != 0) {
			tbcells = document.getElementById("toptable").rows[0].cells.length;
			for ( var r = 0; r < tbrows; r++) {
				for ( var i = 0; i < tbcells; i++) {
					document.getElementById("toptable").rows[r].cells[i].style.background = "#8ec5f6";
				}
			}
			tbrows = 0;
			tbcells = 0;
		}
	}

	if (document.getElementById("bottomtable") != null) {
		tbrows = document.getElementById("bottomtable").rows.length;
		if (tbrows != 0) {
			tbcells = document.getElementById("bottomtable").rows[0].cells.length;
			for ( var r = 0; r < tbrows; r++) {
				for ( var i = 0; i < tbcells; i++) {
					document.getElementById("bottomtable").rows[r].cells[i].style.background = "#8ec5f6";
				}
			}
			tbrows = 0;
			tbcells = 0;
		}
	}

	if (document.getElementById("lefttable") != null) {
		tbrows = document.getElementById("lefttable").rows.length;
		if (tbrows != 0) {
			tbcells = document.getElementById("lefttable").rows[0].cells.length;
			for ( var r = 0; r < tbrows; r++) {
				for ( var i = 0; i < tbcells; i++) {
					document.getElementById("lefttable").rows[r].cells[i].style.background = "#8ec5f6";
				}
			}
			tbrows = 0;
			tbcells = 0;
		}
	}

	if (document.getElementById("righttable") != null) {
		tbrows = document.getElementById("righttable").rows.length;
		if (tbrows != 0) {
			tbcells = document.getElementById("righttable").rows[0].cells.length;
			for ( var r = 0; r < tbrows; r++) {
				for ( var i = 0; i < tbcells; i++) {
					document.getElementById("righttable").rows[r].cells[i].style.background = "#8ec5f6";
				}
			}
			tbrows = 0;
			tbcells = 0;
		}
	}

	document.getElementById("topSidewalk").style.background = "";
	document.getElementById("leftSidewalk").style.background = "";
	document.getElementById("rightSidewalk").style.background = "";
	document.getElementById("bottomSidewalk").style.background = "";

	var selecttd = document.getElementById(obj.id);
	selecttd.style.background = "yellow";
	document.getElementById("hidselecttd").value = obj.id;
}

function PaintRoad(roadcount, ISectiontype, urlPrefix) {

	getElementsByClassName("ISCenterCenter", "td")[0].style.background = "url("
			+ urlPrefix
			+ "Image/Intersection/IntersectionCenter.png) no-repeat";

	var vendhtml = "</tr></table>";
	var aendhtml = "</table>";
	// top
	if (ISectiontype != "2") {
		var tchtml = "<table id=\"toptable\" class=\"vpainttable\" cellpadding=\"0\" cellspacing=\"0\" border=\"0\"><tr>";
		for ( var i = 0; i < roadcount; i++) {
			if (i <= roadcount - 3) {
				if (i == roadcount - 3) {
					tchtml = tchtml
							+ "<td id='toptd"
							+ i
							+ "' onclick=\"SetDirection(this);\" valign=\"bottom\" style=\"border-bottom:2px solid White;border-right:2px solid yellow;\">&nbsp;</td>";
				} else {
					tchtml = tchtml
							+ "<td id='toptd"
							+ i
							+ "' onclick=\"SetDirection(this);\" valign=\"bottom\" style=\"border-bottom:2px solid White;\">&nbsp;</td>";
				}
			} else {
				tchtml = tchtml
						+ "<td valign=\"bottom\" style=\"border-bottom:2px solid #8ec5f6;\">&nbsp;</td>";
			}
		}
		var topCenterTD = getElementsByClassName("ISTopCenter", "td");
		topCenterTD[0].innerHTML = tchtml + vendhtml;
	} else {
		getElementsByClassName("ISCenterCenter", "td")[0].style.background = "url("
				+ urlPrefix + "Image/Intersection/notop.png) no-repeat";
	}

	// bottom
	if (ISectiontype != "4") {
		var tbhtml = "<table id=\"bottomtable\" class=\"vpainttable\" cellpadding=\"0\" cellspacing=\"0\" border=\"0\"><tr>";
		for ( var i = 0; i < roadcount; i++) {
			if (i < 2) {
				if (i != 0) {
					tbhtml = tbhtml
							+ "<td valign=\"top\" style=\"border-right:2px solid yellow;border-top:2px solid #8ec5f6;\">&nbsp;</td>";
				} else {
					tbhtml = tbhtml
							+ "<td valign=\"top\" style=\"border-top:2px solid #8ec5f6;\">&nbsp;</td>";
				}
			} else {
				tbhtml = tbhtml
						+ "<td id='bottomtd"
						+ i
						+ "' onclick=\"SetDirection(this);\" valign=\"top\" style=\"border-top:2px solid White;\">&nbsp;</td>";
			}
		}

		var bottomCenterTD = getElementsByClassName("ISBottomCenter", "td");
		bottomCenterTD[0].innerHTML = tbhtml + vendhtml;
	} else {
		getElementsByClassName("ISCenterCenter", "td")[0].style.background = "url("
				+ urlPrefix + "Image/Intersection/nobottom.png) no-repeat";
	}

	// left
	if (ISectiontype != "5") {
		var clhtml = "<table id=\"lefttable\" class=\"apainttable\" cellpadding=\"0\" cellspacing=\"0\" border=\"0\">";
		for ( var i = 0; i < roadcount; i++) {
			if (i < 2) {
				if (i != 0) {
					clhtml = clhtml
							+ "<tr><td align=\"right\" style=\"border-bottom:2px solid yellow;border-right:2px solid #8ec5f6;\">&nbsp;</td></tr>";
				} else {
					clhtml = clhtml
							+ "<tr><td align=\"right\" style=\"border-right:2px solid #8ec5f6;\">&nbsp;</td></tr>";
				}
			} else {
				clhtml = clhtml
						+ "<tr><td id='lefttd"
						+ i
						+ "' onclick=\"SetDirection(this);\" align=\"right\" style=\"border-right:2px solid White;\">&nbsp;</td></tr>";
			}
		}
		var centerLeftTD = getElementsByClassName("ISCenterLeft", "td");
		centerLeftTD[0].innerHTML = clhtml + aendhtml;
	} else {
		getElementsByClassName("ISCenterCenter", "td")[0].style.background = "url("
				+ urlPrefix + "Image/Intersection/noleft.png) no-repeat";
	}

	// reight
	if (ISectiontype != "3") {
		var crhtml = "<table id=\"righttable\" class=\"apainttable\" cellpadding=\"0\" cellspacing=\"0\" border=\"0\">";
		for ( var i = 0; i < roadcount; i++) {
			if (i <= roadcount - 3) {
				if (i == roadcount - 3) {
					crhtml = crhtml
							+ "<tr><td id='righttd"
							+ i
							+ "' onclick=\"SetDirection(this);\" align=\"left\" style=\"border-bottom:2px solid yellow;border-left:2px solid White;\">&nbsp;</td></tr>";
				} else {
					crhtml = crhtml
							+ "<tr><td id='righttd"
							+ i
							+ "' onclick=\"SetDirection(this);\" align=\"left\" style=\"border-left:2px solid White;\">&nbsp;</td></tr>";
				}
			} else {
				crhtml = crhtml
						+ "<tr><td align=\"left\" style=\"border-left:2px solid #8ec5f6;\">&nbsp;</td></tr>";
			}
		}
		var centerRightTD = getElementsByClassName("ISCenterRight", "td");
		centerRightTD[0].innerHTML = crhtml + aendhtml;
	} else {
		getElementsByClassName("ISCenterCenter", "td")[0].style.background = "url("
				+ urlPrefix + "Image/Intersection/noright.png) no-repeat";
	}
}

function LoadDirImg(objtd, otype, imgsrcalt, urlPrefix) {
	//var selecttd = document.getElementById(objtd);
	//SetDirImg(objtd),
	//selecttd.innerHTML = "<img src=\"" + urlPrefix + "Image/direction/"
			//+ imgsrcalt + "\" alt=\"" + otype + "\"/>";
}

function SaveDir() {
	var topSidewalk = document.getElementById("topSidewalk");
	var leftSidewalk = document.getElementById("leftSidewalk");
	var rightSidewalk = document.getElementById("rightSidewalk");
	var bottomSidewalk = document.getElementById("bottomSidewalk");

	if (topSidewalk.innerHTML.indexOf('alt=\"top\"') != -1) {

	}
	if (leftSidewalk.innerHTML.indexOf('alt=\"left\"') != -1) {

	}
	if (rightSidewalk.innerHTML.indexOf('alt=\"right\"') != -1) {

	}
	if (bottomSidewalk.innerHTML.indexOf('alt=\"bottom\"') != -1) {

	}

	var toptable = document.getElementById("toptable");
	var bottomtable = document.getElementById("bottomtable");
	var lefttable = document.getElementById("lefttable");
	var righttable = document.getElementById("righttable");

	if (toptable != null) {
		var topstr = "";
		for ( var i = 0; i < toptable.rows.length; i++) {
			for ( var j = 0; j < toptable.rows[i].cells.length; j++) {
				if (toptable.rows[i].cells[j].id != "") {
					if (toptable.rows[i].cells[j].childNodes[0].src != undefined) {
						topstr = topstr
								+ toptable.rows[i].cells[j].id
								+ ","
								+ toptable.rows[i].cells[j].childNodes[0].alt
								+ ","
								+ toptable.rows[i].cells[j].childNodes[0].src
										.split('/')[toptable.rows[i].cells[j].childNodes[0].src
										.split('/').length - 1] + "|";
					}
				}
			}
		}
		document.getElementById("hidtop").value = topstr.substring(0,
				topstr.length - 1);
	}

	if (bottomtable != null) {
		var bottomstr = "";
		for ( var i = 0; i < bottomtable.rows.length; i++) {
			for ( var j = 0; j < bottomtable.rows[i].cells.length; j++) {
				if (bottomtable.rows[i].cells[j].id != "") {
					if (bottomtable.rows[i].cells[j].childNodes[0].src != undefined) {
						bottomstr = bottomstr
								+ bottomtable.rows[i].cells[j].id
								+ ","
								+ bottomtable.rows[i].cells[j].childNodes[0].alt
								+ ","
								+ bottomtable.rows[i].cells[j].childNodes[0].src
										.split('/')[bottomtable.rows[i].cells[j].childNodes[0].src
										.split('/').length - 1] + "|";
					}
				}
			}
		}
		document.getElementById("hidbottom").value = bottomstr.substring(0,
				bottomstr.length - 1);
	}

	if (lefttable != null) {
		var leftstr = "";
		for ( var i = 0; i < lefttable.rows.length; i++) {
			for ( var j = 0; j < lefttable.rows[i].cells.length; j++) {
				if (lefttable.rows[i].cells[j].id != "") {
					if (lefttable.rows[i].cells[j].childNodes[0].src != undefined) {
						leftstr = leftstr
								+ lefttable.rows[i].cells[j].id
								+ ","
								+ lefttable.rows[i].cells[j].childNodes[0].alt
								+ ","
								+ lefttable.rows[i].cells[j].childNodes[0].src
										.split('/')[lefttable.rows[i].cells[j].childNodes[0].src
										.split('/').length - 1] + "|";
					}
				}
			}
		}
		document.getElementById("hidleft").value = leftstr.substring(0,
				leftstr.length - 1);
	}

	if (righttable != null) {
		var rightstr = "";
		for ( var i = 0; i < righttable.rows.length; i++) {
			for ( var j = 0; j < righttable.rows[i].cells.length; j++) {
				if (righttable.rows[i].cells[j].id != "") {
					if (righttable.rows[i].cells[j].childNodes[0].src != undefined) {
						rightstr = rightstr
								+ righttable.rows[i].cells[j].id
								+ ","
								+ righttable.rows[i].cells[j].childNodes[0].alt
								+ ","
								+ righttable.rows[i].cells[j].childNodes[0].src
										.split('/')[righttable.rows[i].cells[j].childNodes[0].src
										.split('/').length - 1] + "|";
					}
				}
			}
		}
		document.getElementById("hidright").value = rightstr.substring(0,
				rightstr.length - 1);
	}
}