<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
    <title>相序表</title>
    <meta http-equiv="pragma" content="no-cache">
    <meta http-equiv="cache-control" content="no-cache">
    <meta http-equiv="expires" content="0">
    <meta http-equiv="keywords" content="keyword1,keyword2,keyword3">
    <meta http-equiv="description" content="This is my page">
    <link rel="stylesheet" href="../../../CSS/stylesheets/css3buttonsedit.css" type="text/css" />
    <link rel="stylesheet" href="../../../jeasyui/thems/gray/easyui.css" type="text/css" />
    <link rel="stylesheet" href="../../../jeasyui/thems/icon.css" type="text/css" />
    <link rel="stylesheet" href="../../../CSS/jeasyui.css" type="text/css" />
    <link rel="stylesheet" href="../../../CSS/Common.css" type="text/css" />
    <link rel="stylesheet" href="../../../CSS/PublicUI.css" type="text/css" />
    <link rel="stylesheet" href="../../../CSS/ListPageStyle.css" type="text/css" />
    <style type="text/css">
        .noborder td
        {
            border: none;
        }
        #toptable
        {
            border-collapse: collapse;
        }
        #toptable td
        {
            border-left: 2px solid #ffffff;
            border-right: 2px solid #ffffff;
            width: 25px;
            text-align: center;
        }
        #bottomtable
        {
            border-collapse: collapse;
        }
        #bottomtable td
        {
            border-left: 2px solid #ffffff;
            border-right: 2px solid #ffffff;
            width: 25px;
            text-align: center;
        }
        #lefttable
        {
            border-collapse: collapse;
        }
        #lefttable td
        {
            border-top: 2px solid #ffffff;
            border-bottom: 2px solid #ffffff;
            height: 25px;
            text-align: center;
        }
        #righttable
        {
            border-collapse: collapse;
        }
        #righttable td
        {
            border-top: 2px solid #ffffff;
            border-bottom: 2px solid #ffffff;
            height: 25px;
            text-align: center;
        }
        #ISTD
        {
            width: 400px;
            height: 400px;
        }
    </style>
    <!-- <script type="text/javascript" src="../../../jeasyui/jquery-1.7.2.min.js"></script> -->
    <script type="text/javascript" src="../../../jeasyui/jquery.easyui.min.js"></script>
    
	<SCRIPT src="../../../js/PhaseFormatter80.js" type="text/javascript"></SCRIPT>
    <script type="text/javascript">
        var rowdataTest;
        
        function CreateTable() {
            
          $('#VphaseTable').datagrid({
                height: 220,
                width: 900,
                fitColumns: true,
                rownumbers: false,
                columns: [[
	                {
					    field: 'f0',
					    width: 90,
					    formatter: vpaint0
					},{
					    field: 'f1',
					    width: 90,
					    formatter: vpaint1
					},{
					    field: 'f2',
					    width: 90,
					    formatter: vpaint2
					},{
					    field: 'f3',
					    width: 90,
					    formatter: vpaint3
					},{
					    field: 'f4',
					    width: 90,
					    formatter: vpaint4
					},{
					    field: 'f5',
					    width: 90,
					    formatter: vpaint5
					},{
					    field: 'f6',
					    width: 90,
					    formatter: vpaint6
					},{
					    field: 'f7',
					    width: 90,
					    formatter: vpaint7
					},{
					    field: 'f8',
					    width: 90,
					    formatter: vpaint8
					},{
					    field: 'f9',
					    width: 90,
					    formatter: vpaint9
					},{
					    field: 'f10',
					    width: 90,
					    formatter: vpaint10
					},{
					    field: 'f11',
					    width: 90,
					    formatter: vpaint11
					},{
					    field: 'f12',
					    width: 90,
					    formatter: vpaint12
					},{
					    field: 'f13',
					    width: 90,
					    formatter: vpaint13
					},{
					    field: 'f14',
					    width: 90,
					    formatter: vpaint14
					},{
					    field: 'f15',
					    width: 90,
					    formatter: vpaint15
					},{
					    field: 'f16',
					    width: 90,
					    formatter: vpaint16
					},{
					    field: 'f17',
					    width: 90,
					    formatter: vpaint17
					},{
					    field: 'f18',
					    width: 90,
					    formatter: vpaint18
					},{
					    field: 'f19',
					    width: 90,
					    formatter: vpaint19
					}
			]],
                singleSelect: true              
            });
           
        }
        
        var imgurl="../../../";
        var ISectiontype="1";
        $(function () { 

       
            InitData();
            InitData();
          
        });
		function InitData()
		{
			 var SIGID =<%=request.getParameter("SIGID")%>
	         var ControlSchemeno=<%=request.getParameter("ControlSchemeno")%>
	         alert(SIGID+"----"+ControlSchemeno);
	         var params={SIGID:SIGID,ControlSchemeno:ControlSchemeno,controlmode:4};
	         $.ajax({
	            type: 'POST',
	            url: "Signalscheme!LoadJsonScheme.action",            
	            data:params,
	            async: false,
	            success: function (data) {
	            	rowdataTest = data;
	            	ISectiontype = data.shape;
		            CreateTable();
		            $('#VphaseTable').datagrid({
		                height: 200,
		                width: 1000,
		                fitColumns: true,
		                rownumbers: false,
		                columns: [[
			                {
							    field: 'f0',
							    width: 90,
							    formatter: vpaint0
							},{
							    field: 'f1',
							    width: 90,
							    formatter: vpaint1
							},{
							    field: 'f2',
							    width: 90,
							    formatter: vpaint2
							},{
							    field: 'f3',
							    width: 90,
							    formatter: vpaint3
							},{
							    field: 'f4',
							    width: 90,
							    formatter: vpaint4
							},{
							    field: 'f5',
							    width: 90,
							    formatter: vpaint5
							},{
							    field: 'f6',
							    width: 90,
							    formatter: vpaint6
							},{
							    field: 'f7',
							    width: 90,
							    formatter: vpaint7
							},{
							    field: 'f8',
							    width: 90,
							    formatter: vpaint8
							},{
							    field: 'f9',
							    width: 90,
							    formatter: vpaint9
							},{
							    field: 'f10',
							    width: 90,
							    formatter: vpaint10
							},{
							    field: 'f11',
							    width: 90,
							    formatter: vpaint11
							},{
							    field: 'f12',
							    width: 90,
							    formatter: vpaint12
							},{
							    field: 'f13',
							    width: 90,
							    formatter: vpaint13
							},{
							    field: 'f14',
							    width: 90,
							    formatter: vpaint14
							},{
							    field: 'f15',
							    width: 90,
							    formatter: vpaint15
							},{
							    field: 'f16',
							    width: 90,
							    formatter: vpaint16
							},{
							    field: 'f17',
							    width: 90,
							    formatter: vpaint17
							},{
							    field: 'f18',
							    width: 90,
							    formatter: vpaint18
							},{
							    field: 'f19',
							    width: 90,
							    formatter: vpaint19
							}
					]],
		                singleSelect: true              
		            });   
		            createHphaseTableRow();
	            
	            }});
		}
		var hidecolumn=0;
		function vpaint0(value, row, index) {
			var retvalue = "";
		    var iindex = 0;
		    if (rowdataTest.rows[iindex] == null){
		    	$('#VphaseTable').datagrid('hideColumn','f0');
		    	hidecolumn++;
		    }
		    else
		    	retvalue = PaintHtml80(rowdataTest.rows[iindex].nlight, rowdataTest.rows[iindex].elight, rowdataTest.rows[iindex].slight, rowdataTest.rows[iindex].wlight, imgurl,ISectiontype);
	    
			return retvalue;
		}
		
		function vpaint1(value, row, index) {
			var retvalue = "";
		   
		    var iindex = 1;
		    if (rowdataTest.rows[iindex] == null){
		    	$('#VphaseTable').datagrid('hideColumn','f1');
		    	hidecolumn++;
		    }
		    else
		    	 retvalue = PaintHtml80(rowdataTest.rows[iindex].nlight, rowdataTest.rows[iindex].elight, rowdataTest.rows[iindex].slight, rowdataTest.rows[iindex].wlight, imgurl,ISectiontype);
	    
			return retvalue;
		}
		function vpaint2(value, row, index) {
			var retvalue = "";
		   
		    var iindex = 2;
		    if (rowdataTest.rows[iindex] == null){
		    	$('#VphaseTable').datagrid('hideColumn','f2');
		    	hidecolumn++;
		    }
		    else
		    	 retvalue = PaintHtml80(rowdataTest.rows[iindex].nlight, rowdataTest.rows[iindex].elight, rowdataTest.rows[iindex].slight, rowdataTest.rows[iindex].wlight, imgurl,ISectiontype);
	    
			return retvalue;
		}
		function vpaint3(value, row, index) {
			var retvalue = "";
		    
		    var iindex = 3;
		    if (rowdataTest.rows[iindex] == null){
		    	$('#VphaseTable').datagrid('hideColumn','f3');
		    	hidecolumn++;
		    }
		    else
		    	 retvalue = PaintHtml80(rowdataTest.rows[iindex].nlight, rowdataTest.rows[iindex].elight, rowdataTest.rows[iindex].slight, rowdataTest.rows[iindex].wlight, imgurl,ISectiontype);
	    
			return retvalue;
		}
		
		function vpaint4(value, row, index) {
			var retvalue = "";
		    
		    var iindex = 4;
		    if (rowdataTest.rows[iindex] == null){
		    	$('#VphaseTable').datagrid('hideColumn','f4');
		    	hidecolumn++;
		    }
		    else
		    	 retvalue = PaintHtml80(rowdataTest.rows[iindex].nlight, rowdataTest.rows[iindex].elight, rowdataTest.rows[iindex].slight, rowdataTest.rows[iindex].wlight, imgurl,ISectiontype);
	    
			return retvalue;
		}
		function vpaint5(value, row, index) {
			var retvalue = "";
		    
		    var iindex = 5;
		    if (rowdataTest.rows[iindex] == null){
		    	$('#VphaseTable').datagrid('hideColumn','f5');
		    	hidecolumn++;
		    }
		    else
		    	 retvalue = PaintHtml80(rowdataTest.rows[iindex].nlight, rowdataTest.rows[iindex].elight, rowdataTest.rows[iindex].slight, rowdataTest.rows[iindex].wlight, imgurl,ISectiontype);
	    
			return retvalue;
		}
		function vpaint6(value, row, index) {
			var retvalue = "";
		    
		    var iindex = 6;
		    if (rowdataTest.rows[iindex] == null){
		    	$('#VphaseTable').datagrid('hideColumn','f6');
		    	hidecolumn++;
		    }
		    else
		    	 retvalue = PaintHtml80(rowdataTest.rows[iindex].nlight, rowdataTest.rows[iindex].elight, rowdataTest.rows[iindex].slight, rowdataTest.rows[iindex].wlight, imgurl,ISectiontype);
	    
			return retvalue;
		}
		function vpaint7(value, row, index) {
			var retvalue = "";
		    
		    var iindex = 7;
		    if (rowdataTest.rows[iindex] == null){
		    	$('#VphaseTable').datagrid('hideColumn','f7');
		    	hidecolumn++;
		    }
		    else
		    	 retvalue = PaintHtml80(rowdataTest.rows[iindex].nlight, rowdataTest.rows[iindex].elight, rowdataTest.rows[iindex].slight, rowdataTest.rows[iindex].wlight, imgurl,ISectiontype);
	    
			return retvalue;
		}
		function vpaint8(value, row, index) {
			var retvalue = "";
		    
		    var iindex = 8;
		    if (rowdataTest.rows[iindex] == null)
		    	$('#VphaseTable').datagrid('hideColumn','f8');
		    else
		    	 retvalue = PaintHtml80(rowdataTest.rows[iindex].nlight, rowdataTest.rows[iindex].elight, rowdataTest.rows[iindex].slight, rowdataTest.rows[iindex].wlight, imgurl,ISectiontype);
	    
			return retvalue;
		}
		function vpaint9(value, row, index) {
			var retvalue = "";
		    
		    var iindex = 9;
		    if (rowdataTest.rows[iindex] == null){
		    	$('#VphaseTable').datagrid('hideColumn','f9');
		    	hidecolumn++;
		    }
		    else
		    	 retvalue = PaintHtml80(rowdataTest.rows[iindex].nlight, rowdataTest.rows[iindex].elight, rowdataTest.rows[iindex].slight, rowdataTest.rows[iindex].wlight, imgurl,ISectiontype);
	    
			return retvalue;
		}
		function vpaint10(value, row, index) {
			var retvalue = "";
		    
		    var iindex = 10;
		    if (rowdataTest.rows[iindex] == null){
		    	$('#VphaseTable').datagrid('hideColumn','f10');
		    	hidecolumn++;
		    }
		    else
		    	 retvalue = PaintHtml80(rowdataTest.rows[iindex].nlight, rowdataTest.rows[iindex].elight, rowdataTest.rows[iindex].slight, rowdataTest.rows[iindex].wlight, imgurl,ISectiontype);
	    
			return retvalue;
		}
		function vpaint11(value, row, index) {
			var retvalue = "";
		   
		    var iindex = 11;
		    if (rowdataTest.rows[iindex] == null){
		    	$('#VphaseTable').datagrid('hideColumn','f11');
		    	hidecolumn++;
		    }
		    else
		    	 retvalue = PaintHtml80(rowdataTest.rows[iindex].nlight, rowdataTest.rows[iindex].elight, rowdataTest.rows[iindex].slight, rowdataTest.rows[iindex].wlight, imgurl,ISectiontype);
	    
			return retvalue;
		}
		function vpaint12(value, row, index) {
			var retvalue = "";
		    
		    var iindex = 112;
		    if (rowdataTest.rows[iindex] == null){
		    	$('#VphaseTable').datagrid('hideColumn','f12');
		    	hidecolumn++;
		    }
		    else
		    	 retvalue = PaintHtml80(rowdataTest.rows[iindex].nlight, rowdataTest.rows[iindex].elight, rowdataTest.rows[iindex].slight, rowdataTest.rows[iindex].wlight, imgurl,ISectiontype);
	    
			return retvalue;
		}
		function vpaint13(value, row, index) {
			var retvalue = "";
		   
		    var iindex = 13;
		    if (rowdataTest.rows[iindex] == null){
		    	$('#VphaseTable').datagrid('hideColumn','f13');
		    	hidecolumn++;
		    }
		    else
		    	 retvalue = PaintHtml80(rowdataTest.rows[iindex].nlight, rowdataTest.rows[iindex].elight, rowdataTest.rows[iindex].slight, rowdataTest.rows[iindex].wlight, imgurl,ISectiontype);
	    
			return retvalue;
		}
		
		function vpaint14(value, row, index) {
			var retvalue = "";
		   
		    var iindex = 14;
		    if (rowdataTest.rows[iindex] == null){
		    	$('#VphaseTable').datagrid('hideColumn','f14');
		    	hidecolumn++;
		    }
		    else
		    	 retvalue = PaintHtml80(rowdataTest.rows[iindex].nlight, rowdataTest.rows[iindex].elight, rowdataTest.rows[iindex].slight, rowdataTest.rows[iindex].wlight, imgurl,ISectiontype);
	    
			return retvalue;
		}
		function vpaint15(value, row, index) {
			var retvalue = "";
		    
		    var iindex = 15;
		    if (rowdataTest.rows[iindex] == null){
		    	$('#VphaseTable').datagrid('hideColumn','f15');
		    	hidecolumn++;
		    }
		    else
		    	 retvalue = PaintHtml80(rowdataTest.rows[iindex].nlight, rowdataTest.rows[iindex].elight, rowdataTest.rows[iindex].slight, rowdataTest.rows[iindex].wlight, imgurl,ISectiontype);
	    
			return retvalue;
		}
		function vpaint16(value, row, index) {
			var retvalue = "";
		    
		    var iindex = 16;
		    if (rowdataTest.rows[iindex] == null){
		    	$('#VphaseTable').datagrid('hideColumn','f16');
		    	hidecolumn++;
		    }
		    else
		    	 retvalue = PaintHtml80(rowdataTest.rows[iindex].nlight, rowdataTest.rows[iindex].elight, rowdataTest.rows[iindex].slight, rowdataTest.rows[iindex].wlight, imgurl,ISectiontype);
	    
			return retvalue;
		}
		function vpaint17(value, row, index) {
			var retvalue = "";
		    
		    var iindex = 17;
		    if (rowdataTest.rows[iindex] == null){
		    	$('#VphaseTable').datagrid('hideColumn','f17');
		    	hidecolumn++;
		    }
		    else
		    	retvalue = PaintHtml80(rowdataTest.rows[iindex].nlight, rowdataTest.rows[iindex].elight, rowdataTest.rows[iindex].slight, rowdataTest.rows[iindex].wlight, imgurl,ISectiontype);
	    
			return retvalue;
		}
		function vpaint18(value, row, index) {
			var retvalue = "";
		    
		    var iindex = 18;
		    if (rowdataTest.rows[iindex] == null){
		    	$('#VphaseTable').datagrid('hideColumn','f18');
		    	hidecolumn++;
		    }
		    else
		    	 retvalue = PaintHtml80(rowdataTest.rows[iindex].nlight, rowdataTest.rows[iindex].elight, rowdataTest.rows[iindex].slight, rowdataTest.rows[iindex].wlight, imgurl,ISectiontype);
	    
			return retvalue;
		}
		function vpaint19(value, row, index) {
			var retvalue = "";
		    
		    var iindex = 19;
		    if (rowdataTest.rows[iindex] == null){
		    	$('#VphaseTable').datagrid('hideColumn','f19');
		    	hidecolumn++;
		    }
		    else
		    	retvalue = PaintHtml80(rowdataTest.rows[iindex].nlight, rowdataTest.rows[iindex].elight, rowdataTest.rows[iindex].slight, rowdataTest.rows[iindex].wlight, imgurl,ISectiontype);
	    
			return retvalue;
		}
       
        function createHphaseTableRow(){
                
        		$('#VphaseTable').datagrid('appendRow',{});
        }

        function PaintHtml(nlight, elight, slight, wlight) {
                	        
            var phtml = "";
            var NorthSidewalkimg = "";
            var WestSidewalkimg = "";
            var EastSidewalkimg = "";
            var SouthSidewalkimg = "";

            var WestNorthhtml = "";
            var EastNorthhtml = "";
            var WestSouthhtml = "";
            var EastSouthhtml = "";

            //N	
            if ((nlight != "") && (nlight.substring(3, 4) == "1") && (nlight.substring(4, 5) == "1")) {
                NorthSidewalkimg = "background: url(../../../Image/Sidewalk/sidewalk_ns.png) no-repeat center center;";
            }
            else if ((nlight != "") && (nlight.substring(3, 4) == "1") && (nlight.substring(4, 5) == "0")) {
                NorthSidewalkimg = "background: url(../../../Image/Sidewalk/fm.png) no-repeat center center;";
            }
            else if ((nlight != "") && (nlight.substring(3, 4) == "0") && (nlight.substring(4, 5) == "1")) {
                NorthSidewalkimg = "background: url(../../../Image/Sidewalk/bicycle2.png) no-repeat center center;";
            }

            if ((nlight != "") && (nlight.substring(5, 6) == "1")) {
                WestNorthhtml += '<img src="../../../Image/direction/direction_north_right_green.png" alt="" />';
            }
            if ((nlight != "") && (nlight.substring(2, 3) == "1")) {
                WestNorthhtml += '<img src="../../../Image/direction/direction_north_straight_green.png" alt="" />';
            }
            if ((nlight != "") && (nlight.substring(1, 2) == "1")) {
                WestNorthhtml += '<img src="../../../Image/direction/direction_north_left_green.png" alt="" />';
            }
            if ((nlight != "") && (nlight.substring(0, 1) == "1")) {
                WestNorthhtml += '<img src="../../../Image/direction/direction_north_turn_green.png" alt="" />';
            }

            //E            
            if ((elight != "") && (elight.substring(3, 4) == "1") && (elight.substring(4, 5) == "1")) {
                EastSidewalkimg = "background: url(../../../Image/Sidewalk/sidewalk_ew.png) no-repeat center center;";
            }
            else if ((elight != "") && (elight.substring(3, 4) == "1") && (elight.substring(4, 5) == "0")) {
                EastSidewalkimg = "background: url(../../../Image/Sidewalk/fm_ew.png) no-repeat center center;";
            }
            else if ((elight != "") && (elight.substring(3, 4) == "0") && (elight.substring(4, 5) == "1")) {
                EastSidewalkimg = "background: url(../../../Image/Sidewalk/bicycle.png) no-repeat center center;";
            }

            if ((elight != "") && (elight.substring(5, 6) == "1")) {
                EastNorthhtml += '<img src="../../../Image/direction/direction_east_right_green.png" alt="" /><div></div>';
            }
            if ((elight != "") && (elight.substring(2, 3) == "1")) {
                EastNorthhtml += '<img src="../../../Image/direction/direction_east_straight_green.png" alt="" /><div></div>';
            }
            if ((elight != "") && (elight.substring(1, 2) == "1")) {
                EastNorthhtml += '<img src="../../../Image/direction/direction_east_left_green.png" alt="" /><div></div>';
            }
            if ((elight != "") && (elight.substring(0, 1) == "1")) {
                EastNorthhtml += '<img src="../../../Image/direction/direction_east_turn_green.png" alt="" />';
            }

            //S
            if ((slight != "") && (slight.substring(3, 4) == "1") && (slight.substring(4, 5) == "1")) {
                SouthSidewalkimg = "background: url(../../../Image/Sidewalk/sidewalk_sn.png) no-repeat center center;";
            }
            else if ((slight != "") && (slight.substring(3, 4) == "1") && (slight.substring(4, 5) == "0")) {
                SouthSidewalkimg = "background: url(../../../Image/Sidewalk/fm.png) no-repeat center center;";
            }
            else if ((slight != "") && (slight.substring(3, 4) == "0") && (slight.substring(4, 5) == "1")) {
                SouthSidewalkimg = "background: url(../../../Image/Sidewalk/bicycle2.png) no-repeat center center;";
            }

            if ((slight != "") && (slight.substring(0, 1) == "1")) {
                EastSouthhtml += '<img src="../../../Image/direction/direction_south_turn_green.png" alt="" />';
            }
            if ((slight != "") && (slight.substring(1, 2) == "1")) {
                EastSouthhtml += '<img src="../../../Image/direction/direction_south_left_green.png" alt="" />';
            }
            if ((slight != "") && (slight.substring(2, 3) == "1")) {
                EastSouthhtml += '<img src="../../../Image/direction/direction_south_straight_green.png" alt="" />';
            }
            if ((slight != "") && (slight.substring(5, 6) == "1")) {
                EastSouthhtml += '<img src="../../../Image/direction/direction_south_right_green.png" alt="" />';
            }

            //W
            if ((wlight != "") && (wlight.substring(3, 4) == "1") && (wlight.substring(4, 5) == "1")) {
                WestSidewalkimg = "background: url(../../../Image/Sidewalk/sidewalk_we.png) no-repeat center center;";
            }
            else if ((wlight != "") && (wlight.substring(3, 4) == "1") && (wlight.substring(4, 5) == "0")) {
                WestSidewalkimg = "background: url(../../../Image/Sidewalk/fm_we.png) no-repeat center center;";
            }
            else if ((wlight != "") && (wlight.substring(3, 4) == "0") && (wlight.substring(4, 5) == "1")) {
                WestSidewalkimg = "background: url(../../../Image/Sidewalk/bicycle.png) no-repeat center center;";
            }

            if ((wlight != "") && (wlight.substring(0, 1) == "1")) {
                WestSouthhtml += '<img src="../../../Image/direction/direction_west_turn_green.png" alt="" /><div></div>';
            }
            if ((wlight != "") && (wlight.substring(1, 2) == "1")) {
                WestSouthhtml += '<img src="../../../Image/direction/direction_west_left_green.png" alt="" /><div></div>';
            }
            if ((wlight != "") && (wlight.substring(2, 3) == "1")) {
                WestSouthhtml += '<img src="../../../Image/direction/direction_west_straight_green.png" alt="" /><div></div>';
            }
            if ((wlight != "") && (wlight.substring(5, 6) == "1")) {
                WestSouthhtml += '<img src="../../../Image/direction/direction_west_right_green.png" alt="" /><div></div>';
            }

            phtml = '<table class="noborder" border="0" cellpadding="0" cellspacing="0" ' +
                  'style="width: 200px; height: 200px;background: url(../../../Image/bg200.png); float: left; margin:4px 4px 4px 4px;">' +
                  '<tr style="height: 44px;"><td style="width: 43px;">&nbsp;</td>' +
                  '<td align="center" valign="middle"></td><td style="width: 43px;">&nbsp;</td></tr>' +
                  '<tr><td align="center" valign="middle"></td><td valign="top" align="center">' +
                  '<table border="0" cellpadding="0" cellspacing="0" style="width: 100%; height: 113px;">' +
                  '<tr><td style="width: 10px; height: 10px;"></td>' +
                  '<td id="NorthSidewalk" style="' + NorthSidewalkimg + '"></td>' +
                  '<td style="width: 10px; height: 10px;"></td></tr><tr>' +
                  '<td id="WestSidewalk" style="' + WestSidewalkimg + '"></td>' +
                  '<td valign="top" align="center" style="width: 90px; height: 90px;">' +
                  '<table border="0" cellpadding="0" cellspacing="0" style="width: 100%; height: 90px;"><tr>' +
                  '<td valign="top" align="center" id="WestNorth" style="width: 45px; height: 45px;">' +
                  WestNorthhtml +
                  '</td><td valign="middle" align="right" id="EastNorth" style="width: 45px; height: 45px;">' +
                  EastNorthhtml +
                  '</td></tr><tr><td valign="middle" align="left" id="WestSouth">' +
                  WestSouthhtml +
		          '</td><td valign="bottom" align="center" id="EastSouth">' +
                  EastSouthhtml +
                  '</td></tr></table></td>' +
                  '<td id="EastSidewalk" style="' + EastSidewalkimg + '">' +
                  '</td></tr><tr><td style="width: 10px; height: 10px;"></td>' +
                  '<td id="SouthSidewalk" style="' + SouthSidewalkimg + '">' +
                  '</td><td style="width: 10px; height: 10px;"></td></tr></table>' +
                  '</td><td align="center" valign="middle"></td></tr><tr style="height: 43px;"><td>&nbsp;</td>' +
                  '<td align="center" valign="middle"></td><td>&nbsp;</td></tr></table>';
            return phtml;
        }
    </script>
</head>
<body>
    <div>
     <table id="VphaseTable" style="width: 1000px; height: 200px">
    </table> 
   </div> 
</body>
</html>



