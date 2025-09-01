<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<%
	String path = request.getContextPath();
	String basePath = request.getScheme() + "://"
			+ request.getServerName() + ":" + request.getServerPort()
			+ path + "/";
%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
	<head>
		<title>信号机路口图</title>
	<link rel="stylesheet" href="../../../jeasyui/thems/gray/easyui.css" type="text/css"></link>
	<link rel="stylesheet" href="../../../jeasyui/thems/icon.css" type="text/css"></link>
	<link rel="stylesheet" href="../../../CSS/jeasyui.css" type="text/css"></link>
    <link rel="stylesheet" href="../../../CSS/Common.css" type="text/css"></link>
    <link rel="stylesheet" href="../../../CSS/css3buttons.css" type="text/css"></link>
    <link rel="stylesheet" href="../../../CSS/stylesheets/simulation.css" type="text/css"></link>
	<script type="text/javascript" src="../../../jeasyui/jquery-1.7.2.min.js"></script>
	<script type="text/javascript" src="../../../jeasyui/jquery.easyui.min.js"></script>
	<script type="text/javascript" src="../../../jeasyui/datagrid-scrollview.js"></script>	
    <SCRIPT src="../../../js/common.js"  type="text/javascript"></SCRIPT>
    
	
	
	<style type="text/css">
    .left{  
        float:left;  
    }  
   	.left table{  
      	background:#E0ECFF;  
    }  
    .left td{  
        background:#eee;  
    }
    .right{  
    	
		
    }  
    .right table{  
        background:#E0ECFF;  
          
    }  
    .right td{  
        background:#fafafa;  
        
    }  
    .right td{  
        background:#E0ECFF;  
    }  
    .right td.drop{  
        background:#fafafa;  
    }  
    .right td.over{  
        background:#FBEC88;  
    }  
    .item{  
        text-align:center;  
        border:1px solid #499B33;  
        background:#fafafa;  
        
    }  
    .assigned{  
        border:0px solid #BC2A4D;  
    }    
	</style>
	<script type="text/javascript">
		$(function(){  
            $('.left .item').draggable({  
                revert:true,  
                proxy:'clone'  
            });  
            $('.right td.drop').droppable({  
                onDragEnter:function(){  
                    $(this).addClass('over');  
                },  
                onDragLeave:function(){  
                    $(this).removeClass('over');  
                },  
                onDrop:function(e,source){  
                    $(this).removeClass('over');  
                    if ($(source).hasClass('assigned')){  
                        $(this).append(source);  
                    } else {  
                        var c = $(source).clone().addClass('assigned');  
                        $(this).empty().append(c);  
                        c.draggable({  
                            revert:true  
                        });  
                    }  
                }  
            });  
        });  
	</script>
</head>
	<body>
		<div class="contentarea">
			<table width="900px" border="0" cellspacing="0" cellpadding="0"
				align="left" style="padding-left:0px;padding-top:10px;">
			<tr>
				<td class="emptyRowHeight" colspan="4"></td>
			</tr>
			<tr>
				<td colspan="4">
					<div class="left">
						<table width="300px"border="0" cellspacing="0" cellpadding="0"
							align="left">
							<tr style="height:35px">
								<td align="center">
									自西向东
								</td>
								<td align="center" width="35px">
									<div class="item">
										<img src="../../../Image/direction/direction_west_turn_green.png"></img>
									</div>
								</td>
								<td align="center" width="35px">
									<div class="item">
										<img src="../../../Image/direction/direction_west_left_green.png"></img>
									</div>
								</td>
								<td align="center" width="35px">
									<div class="item">
										<img src="../../../Image/direction/direction_west_straight_green.png"></img>
									</div>
								</td>
								<td align="center" width="35px">
									<div class="item">
										<img src="../../../Image/direction/direction_west_non-motorized_green.png"></img>
									</div>
								</td>
								<td align="center" width="35px">
									<div class="item">
										<img src="../../../Image/direction/direction_west_footman_green.png"></img>
									</div>
								</td>
								<td align="center" width="35px">
									<div class="item">
										<img src="../../../Image/direction/direction_west_right_green.png"></img>
									</div>
								</td>
							</tr>
							<tr style="height:35px">
								<td align="center">
									自北向南
								</td>
								<td align="center" width="35px">
									<div class="item">
										<input type="hidden" value="up1"/>
										<img src="../../../Image/direction/direction_north_turn_green.png"></img>
									</div>
								</td>
								<td align="center" width="35px">
									<div class="item">
										<img src="../../../Image/direction/direction_north_left_green.png"></img>
									</div>
								</td>
								<td align="center" width="35px">
									<div class="item">
										<img src="../../../Image/direction/direction_north_straight_green.png"></img>
									</div>
								</td>
								<td align="center" width="35px">
									<div class="item">
										<img src="../../../Image/direction/direction_north_non-motorized_green.png"></img>
									</div>
								</td>
								<td align="center" width="35px">
									<div class="item">
										<img src="../../../Image/direction/direction_north_footman_green.png"></img>
									</div>
								</td>
								<td align="center" width="35px">
									<div class="item">
										<img src="../../../Image/direction/direction_north_right_green.png"></img>
									</div>
								</td>
							</tr>
							<tr style="height:35px">
								<td align="center">
									自东向西
								</td>
								<td align="center" width="35px">
									<div class="item">
										<img src="../../../Image/direction/direction_east_turn_green.png"></img>
									</div>
								</td>
								<td align="center" width="35px">
									<div class="item">
										<img src="../../../Image/direction/direction_east_left_green.png"></img>
									</div>
								</td>
								<td align="center" width="35px">
									<div class="item">
										<img src="../../../Image/direction/direction_east_straight_green.png"></img>
									</div>
								</td>
								<td align="center" width="35px">
									<div class="item">
										<img src="../../../Image/direction/direction_east_non-motorized_green.png"></img>
									</div>
								</td>
								<td align="center" width="35px">
									<div class="item">
										<img src="../../../Image/direction/direction_east_footman_green.png"></img>
									</div>
								</td>
								<td align="center" width="35px">
									<div class="item">
										<img src="../../../Image/direction/direction_east_right_green.png"></img>
									</div>
								</td>
							</tr>
							<tr style="height:35px">
								<td align="center">
									自南向北
								</td>
								<td align="center" width="35px">
									<div class="item">
										<img src="../../../Image/direction/direction_south_turn_green.png"></img>
									</div>
								</td>
								<td align="center" width="35px">
									<div class="item">
										<img src="../../../Image/direction/direction_south_left_green.png"></img>
									</div>
								</td>
								<td align="center" width="35px">
									<div class="item">
										<img src="../../../Image/direction/direction_south_straight_green.png"></img>
									</div>
								</td>
								<td align="center" width="35px">
									<div class="item">
										<img src="../../../Image/direction/direction_south_non-motorized_green.png"></img>
									</div>
								</td>
								<td align="center" width="35px">
									<div class="item">
										<img src="../../../Image/direction/direction_south_footman_green.png"></img>
									</div>
								</td>
								<td align="center" width="35px">
									<div class="item">
										<img src="../../../Image/direction/direction_south_right_green.png"></img>
									</div>
								</td>
							</tr>
						</table>
					</div>
				</td>
			</tr>
			<tr>
				<td class="emptyRowHeight" colspan="4"></td>
			</tr>
			<tr style="height:220px" >
				<td align="center" width="220px">
					<div class="detector_map_bg" align="left"> 
						<div class="right" style="padding-left: 38px;">
							<table height="40px" border="0" cellspacing="0" cellpadding="0">
								<tr>
									<td style="width:12px" class="drop">
										<input type="hidden" id="up1" value="up1"/>
									</td>
									<td style="width:12px" class="drop">
										<input type="hidden" id="up2" value="up2"/>
									</td>
									<td style="width:12px" class="drop">
										<input type="hidden" id="up3" value="up3"/>
									</td>
									<td style="width:12px" class="drop">
										<input type="hidden" id="up4" value="up4"/>
									</td>
									<td style="width:12px" class="drop">
										<input type="hidden" id="up5" value="up5"/>
									</td>
									<td style="width:12px" class="drop">
										<input type="hidden" id="up6" value="up6"/>
									</td>
								</tr>
							</table>
						</div>                      
						<div class="right" style="padding-left: 0px; padding-top:40px;float:left">
							<table width="40px" border="1" cellspacing="0" cellpadding="0">
								<tr style="height:13px">
									<td style="display:none">
										left1
									</td>
									<td class="drop">
									</td>
								</tr>
								<tr style="height:13px">
									<td style="display:none">
										left2
									</td>
									<td class="drop">
									</td>
								</tr>
								<tr style="height:13px">
									<td style="display:none">
										left3
									</td>
									<td class="drop">
									</td>
								</tr>
								<tr style="height:13px">
									<td style="display:none">
										left4
									</td>
									<td class="drop">
									</td>
								</tr>
								<tr style="height:13px"> 
									<td style="display:none">
										left5
									</td>
									<td class="drop">
									</td>
								</tr>
								<tr style="height:13px">
									<td style="display:none">
										left6
									</td>
									<td class="drop">
									</td>
								</tr>
							</table>
						</div>
						<div class="right" style="padding-bottom:75px;float:right">
							<table width="40px" border="1" cellspacing="0" cellpadding="0">
								<tr style="height:13px">
									<td class="drop">
									</td>
									<td style="display:none">
										right1
									</td>
								</tr>
								<tr style="height:13px">
									<td class="drop">
									</td>
									<td style="display:none">
										right2
									</td>
								</tr>
								<tr style="height:13px">
									<td class="drop">
									</td>
									<td style="display:none">
										right3
									</td>
								</tr>
								<tr style="height:13px">
									<td class="drop">
									</td>
									<td style="display:none">
										right4
									</td>
								</tr>
								<tr style="height:13px"> 
									<td class="drop">
									</td>
									<td style="display:none">
										right5
									</td>
								</tr>
								<tr style="height:13px">
									<td class="drop">
									</td>
									<td style="display:none">
										right6
									</td>
								</tr>
							</table>
						</div>  
						<div class="right" style="padding-left: 75px;padding-top:120px">
							<table height="40px" border="1" cellspacing="0" cellpadding="0">
								<tr style="display:none">
									<td style="width:12px">
										down1
									</td>
									<td style="width:12px">
										down2
									</td>
									<td style="width:12px">
										down3
									</td>
									<td style="width:12px">
										down4
									</td>
									<td style="width:12px">
										down5
									</td>
									<td style="width:12px">
									 	down6
									</td>
								</tr>
								<tr>
									<td style="width:12px" class="drop">
									</td>
									<td style="width:12px" class="drop">
									</td>
									<td style="width:12px" class="drop">
									</td>
									<td style="width:12px" class="drop">
									</td>
									<td style="width:12px" class="drop">
									</td>
									<td style="width:12px" class="drop">
									</td>
								</tr>
							</table>
						</div>                      
					</div>
				</td>
				<td align="center" width="220px">
					<div class="detector_map_bg" align="center">         
					</div>
				</td>
				<td align="center" width="220px">
					<div class="detector_map_bg" align="center">         
					</div>
				</td>
				<td align="center" width="220px">
					<div class="detector_map_bg" align="center"> 
					</div>
				</td>
			</tr>
			<tr>
				<td class="emptyRowHeight" colspan="4"></td>
			</tr>
			<tr style="height:220px">
				<td align="center" width="220px">
					<div class="detector_map_bg" align="center">         
					</div>
				</td>
				<td align="center" width="220px">
					<div class="detector_map_bg" align="center">         
					</div>
				</td>
				<td align="center" width="220px">
					<div class="detector_map_bg" align="center">         
					</div>
				</td>
				<td align="center" width="220px">
					<div class="detector_map_bg" align="center">         
					</div>
				</td>
			</tr>
			<tr>
				<td class="emptyRowHeight" colspan="4"></td>
			</tr>
			<tr>
				<td colspan="4">
					<div style="float: left; width: 120px;">
						<a href="#" class="button"
							style="float: left; margin-right: 4px; width: 35px;">保&nbsp;&nbsp;存</a>
						<a class="button" style="width: 35px;">取&nbsp;&nbsp;消</a>
					</div>
				</td>
			</tr>
		</table>
		</div>
	</body>
</html>