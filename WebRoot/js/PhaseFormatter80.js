function PaintHtml80(nlight, elight, slight, wlight, imgurl,ISectiontype) {
    
    var phtml = "";
    
    var bgurl ="";
    switch(ISectiontype){
		case "1": bgurl = "url(" + imgurl+ "Image/Intersection/80/16-7.png) no-repeat";break;
		case "2": bgurl = "url(" + imgurl+ "Image/Intersection/80/16-5.png) no-repeat";break;
		case "3": bgurl = "url(" + imgurl+ "Image/Intersection/80/16-6.png) no-repeat";break;
		case "4": bgurl = "url(" + imgurl+ "Image/Intersection/80/16-3.png) no-repeat";break;
		case "5": bgurl = "url(" + imgurl+ "Image/Intersection/80/16-4.png) no-repeat";break;
		case "6": bgurl = "url(" + imgurl+ "Image/Intersection/80/16-1.png) no-repeat";break;
		case "7": bgurl = "url(" + imgurl+ "Image/Intersection/80/16-2.png) no-repeat";break;
    }
    
    var NorthSidewalkimg = "";
    var WestSidewalkimg = "";
    var EastSidewalkimg = "";
    var SouthSidewalkimg = "";

    var WestNorthhtml = "";
    var EastNorthhtml = "";
    var WestSouthhtml = "";
    var EastSouthhtml = "";
		
    //N	
    if ((nlight != "") && (nlight.substring(3, 4) == "1")) {
        NorthSidewalkimg = '<img src="'+imgurl+'Image/direction/direction_east_footman_green.png" alt="" />';
    }  

    if ((nlight != "") && (nlight.substring(4, 5) == "1")) {
        WestNorthhtml += '<img src="'+imgurl+'Image/direction/direction_north_non-motorized_green.png" alt="" />';
    }
    if ((nlight != "") && (nlight.substring(5, 6) == "1")) {
        WestNorthhtml += '<img src="'+imgurl+'Image/direction/direction_north_right_green.png" alt="" />';
    }
    if ((nlight != "") && (nlight.substring(2, 3) == "1")) {
        WestNorthhtml += '<img src="'+imgurl+'Image/direction/direction_north_straight_green.png" alt="" />';
    }
    if ((nlight != "") && (nlight.substring(1, 2) == "1")) {
        WestNorthhtml += '<img src="'+imgurl+'Image/direction/direction_north_left_green.png" alt="" />';
    }
    if ((nlight != "") && (nlight.substring(0, 1) == "1")) {
        WestNorthhtml += '<img src="'+imgurl+'Image/direction/direction_north_turn_green.png" alt="" />';
    }

    //E            
    if ((elight != "") && (elight.substring(3, 4) == "1")) {
        EastSidewalkimg = '<img src="'+imgurl+'Image/direction/direction_north_footman_green.png" alt="" />';
    }   

    if ((elight != "") && (elight.substring(4, 5) == "1")) {
        EastNorthhtml += '<img src="'+imgurl+'Image/direction/direction_east_non-motorized_green.png" alt="" /><div></div>';
    }
    if ((elight != "") && (elight.substring(5, 6) == "1")) {
        EastNorthhtml += '<img src="'+imgurl+'Image/direction/direction_east_right_green.png" alt="" /><div></div>';
    }
    if ((elight != "") && (elight.substring(2, 3) == "1")) {
        EastNorthhtml += '<img src="'+imgurl+'Image/direction/direction_east_straight_green.png" alt="" /><div></div>';
    }
    if ((elight != "") && (elight.substring(1, 2) == "1")) {
        EastNorthhtml += '<img src="'+imgurl+'Image/direction/direction_east_left_green.png" alt="" /><div></div>';
    }
    if ((elight != "") && (elight.substring(0, 1) == "1")) {
        EastNorthhtml += '<img src="'+imgurl+'Image/direction/direction_east_turn_green.png" alt="" />';
    }

    //S
    if ((slight != "") && (slight.substring(3, 4) == "1")) {
        SouthSidewalkimg = '<img src="'+imgurl+'Image/direction/direction_west_footman_green.png" alt="" />';
    }

    if ((slight != "") && (slight.substring(0, 1) == "1")) {
        EastSouthhtml += '<img src="'+imgurl+'Image/direction/direction_south_turn_green.png" alt="" />';
    }
    if ((slight != "") && (slight.substring(1, 2) == "1")) {
        EastSouthhtml += '<img src="'+imgurl+'Image/direction/direction_south_left_green.png" alt="" />';
    }
    if ((slight != "") && (slight.substring(2, 3) == "1")) {
        EastSouthhtml += '<img src="'+imgurl+'Image/direction/direction_south_straight_green.png" alt="" />';
    }
    if ((slight != "") && (slight.substring(5, 6) == "1")) {
        EastSouthhtml += '<img src="'+imgurl+'Image/direction/direction_south_right_green.png" alt="" />';
    }
    if ((slight != "") && (slight.substring(4, 5) == "1")) {
        EastSouthhtml += '<img src="'+imgurl+'Image/direction/direction_south_non-motorized_green.png" alt="" />';
    }
    
    //W
    if ((wlight != "") && (wlight.substring(3, 4) == "1")) {
        WestSidewalkimg = '<img src="'+imgurl+'Image/direction/direction_south_footman_green.png" alt="" />';
    }

    if ((wlight != "") && (wlight.substring(0, 1) == "1")) {
        WestSouthhtml += '<img src="'+imgurl+'Image/direction/direction_west_turn_green.png" alt="" /><div></div>';
    }
    if ((wlight != "") && (wlight.substring(1, 2) == "1")) {
        WestSouthhtml += '<img src="'+imgurl+'Image/direction/direction_west_left_green.png" alt="" /><div></div>';
    }
    if ((wlight != "") && (wlight.substring(2, 3) == "1")) {
        WestSouthhtml += '<img src="'+imgurl+'Image/direction/direction_west_straight_green.png" alt="" /><div></div>';
    }
    if ((wlight != "") && (wlight.substring(5, 6) == "1")) {
        WestSouthhtml += '<img src="'+imgurl+'Image/direction/direction_west_right_green.png" alt="" /><div></div>';
    }
    if ((wlight != "") && (wlight.substring(4, 5) == "1")) {
        WestSouthhtml += '<img src="'+imgurl+'Image/direction/direction_west_non-motorized_green.png" alt="" /><div></div>';
    }

	
    phtml = '<table class="noborder" border="0" cellpadding="0" cellspacing="0" ' +
          'style="width: 80px; height: 80px;background:'+bgurl+'; float: left; margin:4px 4px 4px 4px;">' +
          '<tr style="height: 17px;"><td style="width: 17px;">&nbsp;</td>' +
          '<td align="center" valign="middle">'+
          WestNorthhtml+
          '</td><td style="width:17px;">&nbsp;</td></tr>' +
          '<tr><td align="center" valign="middle">'+
          WestSouthhtml+
          '</td><td valign="top" align="center">' +
          '<table border="0" cellpadding="0" cellspacing="0" style="width: 100%; height: 46px;">' +
          '<tr><td style="width: 5px; height: 5px;"></td>' +
          '<td id="NorthSidewalk" align="center" valign="middle">' + NorthSidewalkimg + '</td>' +
          '<td style="width: 5px; height: 5px;"></td></tr><tr>' +
          '<td id="WestSidewalk" valign="middle">' + WestSidewalkimg + '</td>' +
          '<td valign="top" align="center" style="width: 36px; height: 36px;">' +
          '</td>' +
          '<td id="EastSidewalk" valign="middle">' + EastSidewalkimg + 
          '</td></tr><tr><td style="width: 5px; height: 5px;"></td>' +
          '<td id="SouthSidewalk" align="center" valign="middle">' + SouthSidewalkimg + 
          '</td><td style="width: 5px; height: 5px;"></td></tr></table>' +
          '</td><td align="center" valign="middle">'+
          EastNorthhtml+
          '</td></tr><tr style="height:17px;"><td>&nbsp;</td>' +
          '<td align="center" valign="middle">'+
          EastSouthhtml+
          '</td><td>&nbsp;</td></tr></table>';
    return phtml;
}
