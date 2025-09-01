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
function ableFormatter(value){  
	var s;
	if(value=='1')
    {
		s ='<img src="../../../Image/Enable32.png" style="width:24px;height:24px;"/>';
    }
    else
    {
    	s ='<img src="../../../Image/Disable32_1.png" style="width:24px;height:24px;"/>';
    }
    return s;
}
var directions = [ {
	directionid : '1',
	name : '北'
}, {
	directionid : '2',
	name : '北偏东'
}, {
	directionid : '3',
	name : '东偏北'
}, {
	directionid : '4',
	name : '东'
}, {
	directionid : '5',
	name : '东偏南'
}, {
	directionid : '6',
	name : '南偏东'
}, {
	directionid : '7',
	name : '南'
}, {
	directionid : '8',
	name : '南偏西'
}, {
	directionid : '9',
	name : '西偏南'
}, {
	directionid : 'A',
	name : '西'
}, {
	directionid : 'B',
	name : '西偏北'
}, {
	directionid : 'C',
	name : '北偏西'
}, ];
function productFormatter(value) {
	for ( var i = 0; i < directions.length; i++) {
		if (directions[i].directionid == value)
			return directions[i].name;
	}
	return value;
}

var lightss = [ {
	lightsid : '1',
	name : '直行'
}, {
	lightsid : '2',
	name : '左转'
}, {
	lightsid : '3',
	name : '右转'
}, {
	lightsid : '4',
	name : '人行道'
}, {
	lightsid : '5',
	name : '非机动车'
}, {
	lightsid : '6',
	name : '掉头'
} ];
function productFormatter1(value) {
	for ( var i = 0; i < lightss.length; i++) {
		if (lightss[i].lightsid == value)
			return lightss[i].name;
	}
	return value;
}

var lastIndex = 0;

$(function() {
	SignalLightsload();

	var ISectiontype = "0";
	var urlPrefix = "../../../";
	document.getElementById("ISTD").style.background = "url(" + urlPrefix
			+ "Image/Intersection/Intersection_bg.png) no-repeat";

	var roadcount = 7;// 车道数
	PaintRoad(roadcount, ISectiontype, urlPrefix);
});

function SignalLightssubmit() {
	var postPbjects;
	var rows = $("#channel_tt").datagrid("getRows"); 
	postPbjects = '{ "signallithts":' + '['
	for (var i=0;i<rows.length;i++)
	{
		postPbjects += '{"itemid": "'+rows[i].itemid+'", "code": "'+rows[i].code
		+'","seq": "'+rows[i].seq+'", "lights":"'+rows[i].lights+'", "direction":"'+rows[i].direction
		+'" ,"haswrite":"'+rows[i].haswrite+'", "available":"'+rows[i].available+'"},';
	}
	postPbjects += ']' + '}';

	var url = 'signallights!Update.action?SIGID=2';
	var params = {
		jsonObjects : postPbjects
	};
	$.post(url, params);
	
	 //var postPbjects;
	 //postPbjects = '{ "signallithts":' + '['
	 //postPbjects += '{"itemid": "111", "code": "111","seq": "1", "lights":"2"
	 //"direction":"1" ,"haswrite":"1", "available":"1"}';
	 //postPbjects += ',{"itemid": "121", "code": "121","seq": "1",
	 //"lights":"3", "direction":"7" ,"haswrite":"1", "available":"1"}';
	 //postPbjects += ',{"itemid": "131", "code": "131","seq": "1",
	 //"lights":"2", "direction":"4" ,"haswrite":"1", "available":"1"}';
	 //postPbjects += ']' + '}';

	//var url = 'signallights!Update.action?SIGID=2';
	//var params = {
		//jsonObjects : postPbjects
	//};
	//$.post(url, params);
	CloseWin();
	SignalLightsload();

	// $('#channel_tt').reload();
}
function SignalLightsload() {
	var sigid = 2;
	var url = 'signallights!LoadJsonList.action?SIGID=' + sigid;
	$.post(url,function(data) {
		$('#channel_tt').datagrid(
			{
				width : 350,
				//heigth : 300,
				fitColumns : false,
				rownumbers : false,
				singleSelect : true,
				columns : [ [ {
					field : 'itemid',
					title : 'ID',
					hidden : true
				}, {
					field : 'seq',
					hidden : true
				}, {
					field : 'haswrite',
					hidden : true
				}, {
					field : 'code',
					title : '通道号',
					width : 60
				}, {
					field : 'direction',
					title : '方向',
					width : 100,
					formatter : productFormatter,
					editor:{
	            		type:'combobox',
	            		options:{
	            			valueField:'directionid',
	            			textField:'name',
	            			data:directions, 
	            			required:true
	            		}
	            	}
				}, {
					field : 'lights',
					title : '放行',
					width : 100,
					formatter : productFormatter1,
					editor:{
	            		type:'combobox',
	            		options:{
	            			valueField:'lightsid',
	            			textField:'name',
	            			data:lightss, 
	            			required:true
	            		}
	            	}
				}, {
					field : 'available',
					title : '激活',
					align : 'center',
					width : 60,
					formatter:ableFormatter,  
					editor:{
						type:'checkbox',
						options:{
						on:'1',
						off:'0'
						}
					}
				}
				] ],
				onClickRow : function(rowIndex,
						rowData) {
					$('#channel_tt').datagrid('endEdit',
							lastIndex);
					$('#channel_tt').datagrid('beginEdit',
							rowIndex);
					lastIndex = rowIndex;

					var _rowdatas = rowData["itemid"]
							+ ","
							+ rowData["code"]
							+ ","
							+ rowData["seq"]
							+ ","
							+ rowData["lights"]
							+ ","
							+ rowData["direction"]
							+ ","
							+ rowData["haswrite"]
							+ ","
							+ rowData["available"];

					document.getElementById("selectrowvalue").value = _rowdatas;

					SetDirByList(
							rowData["direction"],
							rowData["lights"]);
				}
			// ,
			// toolbar : [ {
			// iconCls : 'icon-save',
			// handler : function() {
			// $('#channel_tt').datagrid('acceptChanges');
			// }
			// }, '-', {
			// iconCls : 'icon-undo',
			// handler : function() {
			// $('#channel_tt').datagrid('rejectChanges');
			// }
			// }]
			});

		$('#channel_tt').datagrid("loadData", data);

	});
}

function SetList(dir, lig) {
	var srows = document.getElementById("selectrowvalue").value.split(',');
	var postPbjects;
	postPbjects = '{ "signallithts":' + '['
	postPbjects += '{"itemid": ' + srows[0] + ', "code": ' + srows[1]
			+ ',"seq": ' + srows[2] + ', "lights":' + lig + ', "direction":"'
			+ dir + '" ,"haswrite":' + srows[5] + ', "available":"1"}'
	postPbjects += ']' + '}';

	//SignalLightssubmit(postPbjects);
}
function SetDirection(obj, dir, lig) {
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

	SetList(dir, lig);
}

function SetDirByList(dir, lig) {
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

	var sid = "";
	switch (dir) {
	case "1":
		sid = "toptd" + lig;
		if (lig == "6")
			sid = "topSidewalk";
		break;
	case "4":
		sid = "righttd" + lig;
		if (lig == "6")
			sid = "rightSidewalk";
		break;
	case "7":
		sid = "bottomtd" + lig;
		if (lig == "6")
			sid = "bottomSidewalk";
		break;
	case "A":
		sid = "lefttd" + lig;
		if (lig == "6")
			sid = "leftSidewalk";
		break;
	}

	var selecttd = document.getElementById(sid);
	selecttd.style.background = "yellow";
	document.getElementById("hidselecttd").value = sid;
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
							+ "<td id='toptd4' onclick=\"SetDirection(this,'1','4');\" valign=\"bottom\" style=\"border-bottom:2px solid White;border-right:2px solid yellow;\">"
							+ "<img src='"
							+ urlPrefix
							+ "Image/direction/direction_north_turn_green.png' /></td>";
				} else if (i == roadcount - 4) {
					tchtml = tchtml
							+ "<td id='toptd3' onclick=\"SetDirection(this,'1','3');\" valign=\"bottom\" style=\"border-bottom:2px solid White;\">"
							+ "<img src='"
							+ urlPrefix
							+ "Image/direction/direction_north_left_green.png' /></td>";
				} else if (i == 0) {
					tchtml = tchtml
							+ "<td id='toptd5' onclick=\"SetDirection(this,'1','5');\" valign=\"bottom\" style=\"border-bottom:2px solid White;\">"
							+ "<img src='"
							+ urlPrefix
							+ "Image/direction/direction_north_non-motorized_green.png' /></td>";
				} else if (i == 1) {
					tchtml = tchtml
							+ "<td id='toptd2' onclick=\"SetDirection(this,'1','2');\" valign=\"bottom\" style=\"border-bottom:2px solid White;\">"
							+ "<img src='"
							+ urlPrefix
							+ "Image/direction/direction_north_right_green.png' /></td>";
				} else {
					tchtml = tchtml
							+ "<td id='toptd1' onclick=\"SetDirection(this,'1','1');\" valign=\"bottom\" style=\"border-bottom:2px solid White;\">"
							+ "<img src='"
							+ urlPrefix
							+ "Image/direction/direction_north_straight_green.png' /></td>";
				}
			} else {
				tchtml = tchtml
						+ "<td valign=\"bottom\" style=\"border-bottom:2px solid #8ec5f6;\">&nbsp;</td>";
			}
		}

		var topCenterTD = getElementsByClassName("ISTopCenter", "td");
		topCenterTD[0].innerHTML = tchtml + vendhtml;

		document.getElementById("topSidewalk").innerHTML = "<img src='"
				+ urlPrefix
				+ "Image/direction/direction_west_footman_green.png' />";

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
			} else if (i == 2) {
				tbhtml = tbhtml
						+ "<td id='bottomtd4' onclick=\"SetDirection(this,'7','4');\" valign=\"top\" style=\"border-top:2px solid White;\">"
						+ "<img src='"
						+ urlPrefix
						+ "Image/direction/direction_south_turn_green.png' /></td>";
			} else if (i == 3) {
				tbhtml = tbhtml
						+ "<td id='bottomtd3' onclick=\"SetDirection(this,'7','3');\" valign=\"top\" style=\"border-top:2px solid White;\">"
						+ "<img src='"
						+ urlPrefix
						+ "Image/direction/direction_south_left_green.png' /></td>";
			} else if (i == 5) {
				tbhtml = tbhtml
						+ "<td id='bottomtd2' onclick=\"SetDirection(this,'7','2');\" valign=\"top\" style=\"border-top:2px solid White;\">"
						+ "<img src='"
						+ urlPrefix
						+ "Image/direction/direction_south_right_green.png' /></td>";
			} else if (i == 6) {
				tbhtml = tbhtml
						+ "<td id='bottomtd5' onclick=\"SetDirection(this,'7','5');\" valign=\"top\" style=\"border-top:2px solid White;\">"
						+ "<img src='"
						+ urlPrefix
						+ "Image/direction/direction_south_non-motorized_green.png' /></td>";
			} else {
				tbhtml = tbhtml
						+ "<td id='bottomtd1' onclick=\"SetDirection(this,'7','1');\" valign=\"top\" style=\"border-top:2px solid White;\">"
						+ "<img src='"
						+ urlPrefix
						+ "Image/direction/direction_south_straight_green.png' /></td>";
			}
		}

		var bottomCenterTD = getElementsByClassName("ISBottomCenter", "td");
		bottomCenterTD[0].innerHTML = tbhtml + vendhtml;

		document.getElementById("bottomSidewalk").innerHTML = "<img src='"
				+ urlPrefix
				+ "Image/direction/direction_east_footman_green.png' />";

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
			} else if (i == 2) {
				clhtml = clhtml
						+ "<tr><td id='lefttd4' onclick=\"SetDirection(this,'A','4');\" align=\"right\" style=\"border-right:2px solid White;\">"
						+ "<img src='"
						+ urlPrefix
						+ "Image/direction/direction_west_turn_green.png' /></td></tr>";
			} else if (i == 3) {
				clhtml = clhtml
						+ "<tr><td id='lefttd3' onclick=\"SetDirection(this,'A','3');\" align=\"right\" style=\"border-right:2px solid White;\">"
						+ "<img src='"
						+ urlPrefix
						+ "Image/direction/direction_west_left_green.png' /></td></tr>";
			} else if (i == 5) {
				clhtml = clhtml
						+ "<tr><td id='lefttd2' onclick=\"SetDirection(this,'A','2');\" align=\"right\" style=\"border-right:2px solid White;\">"
						+ "<img src='"
						+ urlPrefix
						+ "Image/direction/direction_west_right_green.png' /></td></tr>";
			} else if (i == 6) {
				clhtml = clhtml
						+ "<tr><td id='lefttd5' onclick=\"SetDirection(this,'A','5');\" align=\"right\" style=\"border-right:2px solid White;\">"
						+ "<img src='"
						+ urlPrefix
						+ "Image/direction/direction_west_non-motorized_green.png' /></td></tr>";
			} else {
				clhtml = clhtml
						+ "<tr><td id='lefttd1' onclick=\"SetDirection(this,'A','1');\" align=\"right\" style=\"border-right:2px solid White;\">"
						+ "<img src='"
						+ urlPrefix
						+ "Image/direction/direction_west_straight_green.png' /></td></tr>";
			}
		}
		var centerLeftTD = getElementsByClassName("ISCenterLeft", "td");
		centerLeftTD[0].innerHTML = clhtml + aendhtml;

		document.getElementById("leftSidewalk").innerHTML = "<img src='"
				+ urlPrefix
				+ "Image/direction/direction_north_footman_green.png' />";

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
							+ "<tr><td id='righttd4' onclick=\"SetDirection(this,'4','4');\" align=\"left\" style=\"border-bottom:2px solid yellow;border-left:2px solid White;\">"
							+ "<img src='"
							+ urlPrefix
							+ "Image/direction/direction_east_turn_green.png' /></td></tr>";
				} else if (i == 0) {
					crhtml = crhtml
							+ "<tr><td id='righttd3' onclick=\"SetDirection(this,'4','5');\" align=\"left\" style=\"border-left:2px solid White;\">"
							+ "<img src='"
							+ urlPrefix
							+ "Image/direction/direction_east_non-motorized_green.png' /></td></tr>";
				} else if (i == 1) {
					crhtml = crhtml
							+ "<tr><td id='righttd2' onclick=\"SetDirection(this,'4','2');\" align=\"left\" style=\"border-left:2px solid White;\">"
							+ "<img src='"
							+ urlPrefix
							+ "Image/direction/direction_east_right_green.png' /></td></tr>";
				} else if (i == 3) {
					crhtml = crhtml
							+ "<tr><td id='righttd5' onclick=\"SetDirection(this,'4','3');\" align=\"left\" style=\"border-left:2px solid White;\">"
							+ "<img src='"
							+ urlPrefix
							+ "Image/direction/direction_east_left_green.png' /></td></tr>";
				} else {
					crhtml = crhtml
							+ "<tr><td id='righttd1' onclick=\"SetDirection(this,'4','1');\" align=\"left\" style=\"border-left:2px solid White;\">"
							+ "<img src='"
							+ urlPrefix
							+ "Image/direction/direction_east_straight_green.png' /></td></tr>";
				}
			} else {
				crhtml = crhtml
						+ "<tr><td align=\"left\" style=\"border-left:2px solid #8ec5f6;\">&nbsp;</td></tr>";
			}
		}
		var centerRightTD = getElementsByClassName("ISCenterRight", "td");
		centerRightTD[0].innerHTML = crhtml + aendhtml;

		document.getElementById("rightSidewalk").innerHTML = "<img src='"
				+ urlPrefix
				+ "Image/direction/direction_south_footman_green.png' />";

	} else {
		getElementsByClassName("ISCenterCenter", "td")[0].style.background = "url("
				+ urlPrefix + "Image/Intersection/noright.png) no-repeat";
	}
}
