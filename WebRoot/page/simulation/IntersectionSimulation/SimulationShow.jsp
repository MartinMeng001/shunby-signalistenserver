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
    <link rel="stylesheet" href="../../../CSS/stylesheets/css3buttonsedit.css" type="text/css" />
    <link rel="stylesheet" href="../../../jeasyui/thems/gray/easyui.css" type="text/css" />
    <link rel="stylesheet" href="../../../jeasyui/thems/icon.css" type="text/css" />
    <link rel="stylesheet" href="../../../CSS/jeasyui.css" type="text/css" />
    <link rel="stylesheet" href="../../../CSS/Common.css" type="text/css" />
    <link rel="stylesheet" href="../../../CSS/PublicUI.css" type="text/css" />
    <script type="text/javascript" src="../../../jeasyui/jquery-1.7.2.min.js"></script>
    <script type="text/javascript" src="../../../jeasyui/jquery.easyui.min.js"></script>
    <script src="../../../js/common.js" type="text/javascript"></script>
    <style type="text/css">
        .noborder td
        {
            border: none;
        }
        .NSTable
        {
            border-collapse: collapse;
        }
        .NSTable td
        {
            border-left: 2px solid #ffffff;
            border-right: 2px solid #ffffff;
            text-align: center;
        }
        
        .WETable
        {
            border-collapse: collapse;
        }
        .WETable td
        {
            border-top: 2px solid #ffffff;
            border-bottom: 2px solid #ffffff;
            text-align: center;
        }
        
        .bgdiv
        {
            width: 300px;
            height: 300px;
            float: left;
            margin: 10px;
            background-image: url(../../../Image/Intersection/300/16-7-300.png);
        }
    </style>
</head>
<body>
    <div id="bgdiv1" class="bgdiv">
        <table cellpadding="0" cellspacing="0" border="0" align="center" style="width: 300px;
            height: 300px;">
            <tr>
                <td>
                </td>
                <td id="bgdiv1topCenterTD" align="left" valign="top">
                </td>
                <td>
                </td>
            </tr>
            <tr>
                <td id="bgdiv1centerLeftTD" align="right" valign="middle">
                </td>
                <td id="bgdiv1centercenterTD" style="width: 168px; height: 168px;">
                </td>
                <td id="bgdiv1centerRightTD" align="left" valign="middle">
                </td>
            </tr>
            <tr>
                <td>
                </td>
                <td id="bgdiv1bottomCenterTD" align="center" valign="top">
                </td>
                <td>
                </td>
            </tr>
        </table>
    </div>
    <div id="bgdiv2" class="bgdiv">
        <table cellpadding="0" cellspacing="0" border="0" align="center" style="width: 300px;
            height: 300px;">
            <tr>
                <td>
                </td>
                <td id="bgdiv2topCenterTD" align="left" valign="top">
                </td>
                <td>
                </td>
            </tr>
            <tr>
                <td id="bgdiv2centerLeftTD" align="right" valign="middle">
                </td>
                <td id="bgdiv2centercenterTD" style="width: 168px; height: 168px;">
                </td>
                <td id="bgdiv2centerRightTD" align="left" valign="middle">
                </td>
            </tr>
            <tr>
                <td>
                </td>
                <td id="bgdiv2bottomCenterTD" align="center" valign="top">
                </td>
                <td>
                </td>
            </tr>
        </table>
    </div>
    <div style="clear: both;">
    </div>
    <div id="bgdiv3" class="bgdiv">
        <table cellpadding="0" cellspacing="0" border="0" align="center" style="width: 300px;
            height: 300px;">
            <tr>
                <td>
                </td>
                <td id="bgdiv3topCenterTD" align="left" valign="top">
                </td>
                <td>
                </td>
            </tr>
            <tr>
                <td id="bgdiv3centerLeftTD" align="right" valign="middle">
                </td>
                <td id="bgdiv3centercenterTD" style="width: 168px; height: 168px;">
                </td>
                <td id="bgdiv3centerRightTD" align="left" valign="middle">
                </td>
            </tr>
            <tr>
                <td>
                </td>
                <td id="bgdiv3bottomCenterTD" align="center" valign="top">
                </td>
                <td>
                </td>
            </tr>
        </table>
    </div>
    <div id="bgdiv4" class="bgdiv">
        <table cellpadding="0" cellspacing="0" border="0" align="center" style="width: 300px;
            height: 300px;">
            <tr>
                <td>
                </td>
                <td id="bgdiv4topCenterTD" align="left" valign="top">
                </td>
                <td>
                </td>
            </tr>
            <tr>
                <td id="bgdiv4centerLeftTD" align="right" valign="middle">
                </td>
                <td id="bgdiv4centercenterTD" style="width: 168px; height: 168px;">
                </td>
                <td id="bgdiv4centerRightTD" align="left" valign="middle">
                </td>
            </tr>
            <tr>
                <td>
                </td>
                <td id="bgdiv4bottomCenterTD" align="center" valign="top">
                </td>
                <td>
                </td>
            </tr>
        </table>
    </div>

    <input type="hidden" id="BlockDir" value="1" />
</body>
<script type="text/javascript">
	
    function LoadData() {
        var initdata = '{';
        initdata += '"total":"8",';
        initdata += '"rows":[';
        initdata += '{"direction":"北直行","ck":"0"},';
        initdata += '{"direction":"北左转","ck":"0"},';
        initdata += '{"direction":"东直行","ck":"0"},';
        initdata += '{"direction":"东左转","ck":"0"},';
        initdata += '{"direction":"南直行","ck":"0"},';
        initdata += '{"direction":"南左转","ck":"0"},';
        initdata += '{"direction":"西直行","ck":"0"},';
        initdata += '{"direction":"西左转","ck":"0"}';
        initdata += ']}';

        return JSON.parse(initdata);
    }

    var timer1;
    function startSimulation() {

        var stepsecond = 500;

        timer1 = setInterval(function () { simu() }, stepsecond);
    }
    function stopSimulation() {
        clearInterval(timer1);
    }

    $(function () {    	
        var ISectiontype = "0";
        var urlPrefix = "../../../";
		
        var roadcount = 8;
        PaintRoad(roadcount,roadcount,roadcount,roadcount, ISectiontype, urlPrefix, "bgdiv1");
        PaintRoad(roadcount,roadcount,roadcount,roadcount, ISectiontype, urlPrefix, "bgdiv2");
        PaintRoad(roadcount,roadcount,roadcount,roadcount, ISectiontype, urlPrefix, "bgdiv3");
        PaintRoad(roadcount,roadcount,roadcount,roadcount, ISectiontype, urlPrefix, "bgdiv4");
        
		/*var params = {crossid:sigid}; 
	    $.post("cross!GetLaneNum.action",params,function(data){  
	    
            var ISectiontype = data.shap;
            var urlPrefix = "../../../";
            
            document.getElementById("ISTD").style.background = "url(" + urlPrefix
			+ "Image/Intersection/300/16-7-300.png) no-repeat";
	
            var eroadcount = 0;
            var sroadcount = 0;
            var wroadcount = 0;
            var nroadcount = 0;
            
            for(var i=0;i<data.rows.length;i++){
            	if(data.rows[i].direction=="north"){
            		nroadcount = data.rows[i].northNum*2;
            	}
            	if(data.rows[i].direction=="east"){
            		eroadcount = data.rows[i].eastNum*2;
            	}
            	if(data.rows[i].direction=="south"){
            		sroadcount = data.rows[i].southNum*2;
            	}
            	if(data.rows[i].direction=="west"){
            		wroadcount = data.rows[i].westNum*2;
            	}
            }	
            
            PaintRoad(nroadcount, eroadcount, sroadcount, wroadcount, ISectiontype, urlPrefix, "bgdiv1");	
	    });*/

        startSimulation();
    });
     
    var ellight = 0;
    var edlight = 0;
    var nllight = 0;
    var ndlight = 0;
    var sllight = 0;
    var sdlight = 0;
    var wllight = 0;
    var wdlight = 0;
	
	function simu() {
        var url = 'controlsimulate!Simulate.action';

        var tdata = LoadData();

        ndblock = tdata.rows[0].ck;
        nlblock = tdata.rows[1].ck;
        edblock = tdata.rows[2].ck;
        elblock = tdata.rows[3].ck;
        sdblock = tdata.rows[4].ck;
        slblock = tdata.rows[5].ck;
        wdblock = tdata.rows[6].ck;
        wlblock = tdata.rows[7].ck;

        var params = {
            elblock: elblock,
            edblock: edblock,
            nlblock: nlblock,
            ndblock: ndblock,
            slblock: slblock,
            sdblock: sdblock,
            wlblock: wlblock,
            wdblock: wdblock
        };

        $.post(url, params, function (data) {
            ellight = data.ellight;
            edlight = data.edlight;
            nllight = data.nllight;
            ndlight = data.ndlight;
            sllight = data.sllight;
            sdlight = data.sdlight;
            wllight = data.wllight;
            wdlight = data.wdlight;
			
            SetAlertLight("bgdiv1");
            SetAlertLight("bgdiv2");
            SetAlertLight("bgdiv3");
            SetAlertLight("bgdiv4");
        });
    }

    function SetAlertLight(divnum) {
        var alertcolor;
        var lightcolor;
        
        
        //北 直行
        lightcolor = ndlight;
        if (lightcolor == 0) {
            alertcolor = "red";
            
            document.getElementById(divnum + "toptd3").innerHTML = "";
        } else if (lightcolor == 1) {
            alertcolor = "green";
            document.getElementById(divnum + "toptd3").innerHTML = 
            "<img src='../../../Image/PhaseImage/North/north_straight_green.png' />";

        } else {
            alertcolor = "yellow";
            document.getElementById(divnum + "toptd3").innerHTML = 
            "<img src='../../../Image/PhaseImage/North/north_straight_yellow.png' />";

        }
        document.getElementById(divnum + "toptd3").style.background = alertcolor;

        //北 左转
        lightcolor = nllight;
        if (lightcolor == 0) {
            alertcolor = "red";
            document.getElementById(divnum + "toptd2").innerHTML = "";
        } else if (lightcolor == 1) {
            alertcolor = "green";
            document.getElementById(divnum + "toptd2").innerHTML = 
            "<img src='../../../Image/PhaseImage/North/north_left_green.png' />";

        } else {
            alertcolor = "yellow";
            document.getElementById(divnum + "toptd2").innerHTML = 
            "<img src='../../../Image/PhaseImage/North/north_left_yellow.png' />";

        }
        document.getElementById(divnum + "toptd2").style.background = alertcolor;

        //东 直行
        lightcolor = edlight;
        if (lightcolor == 0) {
            alertcolor = "red";
            document.getElementById(divnum + "righttd2").innerHTML = "";
        } else if (lightcolor == 1) {
            alertcolor = "green";
            document.getElementById(divnum + "righttd2").innerHTML = 
            "<img src='../../../Image/PhaseImage/East/east_straight_green.png' style=\"float:left;\"/>";

        } else {
            alertcolor = "yellow";
            document.getElementById(divnum + "righttd2").innerHTML = 
            "<img src='../../../Image/PhaseImage/East/east_straight_yellow.png' style=\"float:left;\"/>";

        }
        document.getElementById(divnum + "righttd2").style.background = alertcolor;

        //东 左转
        lightcolor = ellight;
        if (lightcolor == 0) {
            alertcolor = "red";
            document.getElementById(divnum + "righttd3").innerHTML = "";
        } else if (lightcolor == 1) {
            alertcolor = "green";
            document.getElementById(divnum + "righttd3").innerHTML = 
            "<img src='../../../Image/PhaseImage/East/east_left_green.png' style=\"float:left;\"/>";

        } else {
            alertcolor = "yellow";
            document.getElementById(divnum + "righttd3").innerHTML = 
            "<img src='../../../Image/PhaseImage/East/east_left_yellow.png' style=\"float:left;\"/>";

        }
        document.getElementById(divnum + "righttd3").style.background = alertcolor;

        //南 直行
        lightcolor = sdlight;
        if (lightcolor == 0) {
            alertcolor = "red";
            document.getElementById(divnum + "bottomtd3").innerHTML = "";
        } else if (lightcolor == 1) {
            alertcolor = "green";
            document.getElementById(divnum + "bottomtd3").innerHTML = 
            "<img src='../../../Image/PhaseImage/South/south_straight_green.png' />";

        } else {
            alertcolor = "yellow";
            document.getElementById(divnum + "bottomtd3").innerHTML = 
            "<img src='../../../Image/PhaseImage/South/south_straight_yellow.png' />";
        }
        document.getElementById(divnum + "bottomtd3").style.background = alertcolor;

        //南 左转
        lightcolor = sllight;
        if (lightcolor == 0) {
            alertcolor = "red";
            document.getElementById(divnum + "bottomtd2").innerHTML = "";
        } else if (lightcolor == 1) {
            alertcolor = "green";
            document.getElementById(divnum + "bottomtd2").innerHTML = 
            "<img src='../../../Image/PhaseImage/South/south_left_green.png' />";


        } else {
            alertcolor = "yellow";
            document.getElementById(divnum + "bottomtd2").innerHTML = 
            "<img src='../../../Image/PhaseImage/South/south_left_yellow.png' />";

        }
        document.getElementById(divnum + "bottomtd2").style.background = alertcolor;

        //西 直行
        lightcolor = wdlight;
        if (lightcolor == 0) {
            alertcolor = "red";
            document.getElementById(divnum + "lefttd3").innerHTML = "";
        } else if (lightcolor == 1) {
            alertcolor = "green";
            document.getElementById(divnum + "lefttd3").innerHTML = 
            "<img src='../../../Image/PhaseImage/West/west_straight_green.png' style=\"float:right;\"/>";

        } else {
            alertcolor = "yellow";
            document.getElementById(divnum + "lefttd3").innerHTML = 
            "<img src='../../../Image/PhaseImage/West/west_straight_yellow.png' style=\"float:right;\"/>";
        }
        document.getElementById(divnum + "lefttd3").style.background = alertcolor;

        //西 左转
        lightcolor = wllight;
        if (lightcolor == 0) {
            alertcolor = "red";
            document.getElementById(divnum + "lefttd2").innerHTML = "";
        } else if (lightcolor == 1) {
            alertcolor = "green";
            document.getElementById(divnum + "lefttd2").innerHTML = 
            "<img src='../../../Image/PhaseImage/West/west_left_green.png' style=\"float:right;\"/>";

        } else {
            alertcolor = "yellow";
            document.getElementById(divnum + "lefttd2").innerHTML = 
            "<img src='../../../Image/PhaseImage/West/west_left_yellow.png' style=\"float:right;\"/>";

        }
        document.getElementById(divnum + "lefttd2").style.background = alertcolor;
    }

</script>
<script type="text/javascript">
    function PaintRoad(nroadcount, eroadcount, sroadcount, wroadcount, ISectiontype, urlPrefix, divnum) {

        var vendhtml = "</tr></table>";
        var aendhtml = "</table>";
        // top
        if (ISectiontype != "2") {
            var tchtml = "<table class=\"NSTable\" style=\"height:66px;width:135px;\" cellpadding=\"0\" align=\"center\" cellspacing=\"0\" border=\"0\"><tr>";
            var rowwidth = "width:" + (135 / nroadcount) + "px;";

            for (var i = 0; i < nroadcount; i++) {
                if (i < nroadcount / 2) {
                    if (i == 0) {
                        tchtml = tchtml
							+ "<td style=\"border-bottom:2px solid White;border-left:none;" + rowwidth + "\">&nbsp;</td>";
                    } else if (i == nroadcount / 2 - 2) {
                        tchtml = tchtml
							+ "<td id=\"" + divnum + "toptd3\" align=\"center\" valign=\"bottom\" style=\"border-bottom:2px solid White;" + rowwidth + "\">&nbsp;</td>";
                    } else if (i == nroadcount / 2 - 1) {
                        tchtml = tchtml
							+ "<td id=\"" + divnum + "toptd2\" valign=\"bottom\" align=\"center\" style=\"" + rowwidth
							+ "border-bottom:2px solid White;border-right:2px solid yellow;\">&nbsp;</td>";
                    } else {
                        tchtml = tchtml
							+ "<td style=\"border-bottom:2px solid White;" + rowwidth + "\">&nbsp;</td>";
                    }
                } else if (i == nroadcount - 2) {
                    tchtml = tchtml
						+ "<td id=\"" + divnum + "topcartd1\" valign=\"bottom\" style=\"" + rowwidth + "\">&nbsp;</td>";
                } else if (i == nroadcount - 1) {
                    tchtml = tchtml
						+ "<td id=\"" + divnum + "topcartd2\" valign=\"bottom\" style=\"border-right:none;" + rowwidth + "\">&nbsp;</td>";
                } else {
                    tchtml = tchtml
						+ "<td style=\"" + rowwidth + "\">&nbsp;</td>";
                }
            }

            document.getElementById(divnum + "topCenterTD").innerHTML = tchtml + vendhtml;

        } else {
            var urlPrefix = "../../../";
            document.getElementById("bgdiv1").style.background = "url(" + urlPrefix
				+ "Image/Intersection/300/16-6-300.png) no-repeat";
        }

        // bottom
        if (ISectiontype != "4") {
            var tbhtml = "<table class=\"NSTable\" style=\"height:66px;width:135px;\" align=\"center\" cellpadding=\"0\" cellspacing=\"0\" border=\"0\"><tr>";
            var rowwidth = "width:" + (135 / sroadcount) + "px;";

            for (var i = 0; i < sroadcount; i++) {
                if (i < sroadcount / 2) {
                    if (i == 0) {
                        tbhtml = tbhtml
							+ "<td id=\"" + divnum + "bottomcartd1\" valign=\"top\" style=\"border-left:none;" + rowwidth + "\">&nbsp;</td>";
                    } else if (i == 1) {
                        tbhtml = tbhtml
							+ "<td id=\"" + divnum + "bottomcartd2\" valign=\"top\" style=\"" + rowwidth + "\">&nbsp;</td>";
                    } else if (i == sroadcount / 2 - 1) {
                        tbhtml = tbhtml
						+ "<td style=\"border-right:2px solid yellow;" + rowwidth + "\">&nbsp;</td>";
                    } else {
                        tbhtml = tbhtml
						+ "<td style=\"" + rowwidth + "\">&nbsp;</td>";
                    }
                } else {
                    if (i == sroadcount / 2) {
                        tbhtml = tbhtml
						+ "<td id=\"" + divnum + "bottomtd2\" valign=\"top\" style=\"border-top:2px solid White;" + rowwidth + "\"></td>";
                    } else if (i == sroadcount / 2 + 1) {
                        tbhtml = tbhtml
						+ "<td id=\"" + divnum + "bottomtd3\" valign=\"top\" style=\"border-top:2px solid White;" + rowwidth + "\"></td>";
                    } else if (i == sroadcount - 1) {
                        tbhtml = tbhtml
						+ "<td style=\"border-top:2px solid White;border-right:none;" + rowwidth + "\"></td>";
                    } else {
                        tbhtml = tbhtml
						+ "<td style=\"border-top:2px solid White;" + rowwidth + "\"></td>";
                    }
                }
            }

            document.getElementById(divnum + "bottomCenterTD").innerHTML = tbhtml + vendhtml;

        } else {
            var urlPrefix = "../../../";
            document.getElementById("bgdiv1").style.background = "url(" + urlPrefix
				+ "Image/Intersection/300/16-5-300.png) no-repeat";
        }

        // left
        if (ISectiontype != "5") {
            var clhtml = "<table class=\"WETable\" style=\"width:66px;height:135px;\" cellpadding=\"0\" cellspacing=\"0\" border=\"0\">";
            var rowheight = "height:" + (135 / wroadcount) + "px;";

            for (var i = 0; i < wroadcount; i++) {
                if (i < wroadcount / 2) {
                    if (i == 0) {
                        clhtml = clhtml
							+ "<tr><td id=\"" + divnum + "leftcartd1\" align=\"right\" style=\"border-top:none;" + rowheight + "\">&nbsp;</td></tr>";
                    } else if (i == 1) {
                        clhtml = clhtml
							+ "<tr><td id=\"" + divnum + "leftcartd2\" align=\"right\" style=\"" + rowheight + "\">&nbsp;</td></tr>";
                    } else if (i == wroadcount / 2 - 1) {
                        clhtml = clhtml
							+ "<tr><td style=\"border-bottom:2px solid yellow;" + rowheight + "\">&nbsp;</td></tr>";
                    } else {
                        clhtml = clhtml
							+ "<tr><td style=\"" + rowheight + "\">&nbsp;</td></tr>";
                    }
                } else {
                    if (i == wroadcount / 2) {
                        clhtml = clhtml
						+ "<tr><td id=\"" + divnum + "lefttd2\" align=\"right\" style=\"border-right:2px solid White;" + rowheight + "\">&nbsp;</td></tr>";
                    } else if (i == wroadcount / 2 + 1) {
                        clhtml = clhtml
						+ "<tr><td id=\"" + divnum + "lefttd3\" align=\"right\" style=\"border-right:2px solid White;" + rowheight + "\">&nbsp;</td></tr>";
                    } else if (i == wroadcount - 1) {
                        clhtml = clhtml
						+ "<tr><td style=\"border-right:2px solid White;border-bottom:none;" + rowheight + "\">&nbsp;</td></tr>";
                    } else {
                        clhtml = clhtml
						+ "<tr><td style=\"border-right:2px solid White;" + rowheight + "\">&nbsp;</td></tr>";
                    }
                }
            }

            document.getElementById(divnum + "centerLeftTD").innerHTML = clhtml + aendhtml;

        } else {
            var urlPrefix = "../../../";
            document.getElementById("bgdiv1").style.background = "url(" + urlPrefix
				+ "Image/Intersection/300/16-4-300.png) no-repeat";
        }

        // reight
        if (ISectiontype != "3") {
            var crhtml = "<table class=\"WETable\" style=\"width:66px;height:135px;\" cellpadding=\"0\" cellspacing=\"0\" border=\"0\">";
            var rowheight = "height:" + (135 / eroadcount) + "px;";

            for (var i = 0; i < eroadcount; i++) {
                if (i < eroadcount / 2) {
                    if (i == 0) {
                        crhtml = crhtml
							+ "<tr><td style=\"border-left:2px solid White;border-top:none;" + rowheight + "\">&nbsp;</td></tr>";
                    } else if (i == eroadcount / 2 - 2) {
                        crhtml = crhtml
							+ "<tr><td id=\"" + divnum + "righttd2\" align=\"left\" style=\"border-left:2px solid White;" + rowheight + "\">&nbsp;</td></tr>";
                    } else if (i == eroadcount / 2 - 1) {
                        crhtml = crhtml
							+ "<tr><td id=\"" + divnum + "righttd3\" align=\"left\" style=\"border-left:2px solid White;border-bottom:2px solid yellow;" + rowheight + "\">&nbsp;</td></tr>";
                    } else {
                        crhtml = crhtml
							+ "<tr><td style=\"border-left:2px solid White;" + rowheight + "\"></td>&nbsp;</tr>";
                    }
                } else {
                    if (i == eroadcount / 2) {
                        crhtml = crhtml
						+ "<tr><td  style=\"" + rowheight + "\">&nbsp;</td></tr>";
                    } else if (i == eroadcount / 2 + 1) {
                        crhtml = crhtml
						+ "<tr><td id=\"" + divnum + "rightcartd2\" align=\"left\" style=\"" + rowheight + "\">&nbsp;</td></tr>";
                    }
                    else if (i == eroadcount / 2 + 2) {
                        crhtml = crhtml
						+ "<tr><td id=\"" + divnum + "rightcartd1\" align=\"left\" style=\"" + rowheight + "\">&nbsp;</td></tr>";
                    } else if (i == eroadcount - 1) {
                        crhtml = crhtml
							+ "<tr><td style=\"border-bottom:none;" + rowheight + "\"></td></tr>";
                    } else {
                        crhtml = crhtml
							+ "<tr><td style=\"" + rowheight + "\"></td></tr>";
                    }
                }
            }

            document.getElementById(divnum + "centerRightTD").innerHTML = crhtml + aendhtml;

        } else {
            var urlPrefix = "../../../";
            document.getElementById("bgdiv1").style.background = "url(" + urlPrefix
				+ "Image/Intersection/300/16-3-300.png) no-repeat";
        }
    }
</script>
</html>





