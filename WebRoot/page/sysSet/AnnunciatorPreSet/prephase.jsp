<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
	<head>
		<title>相位设置</title>
		<meta http-equiv="pragma" content="no-cache">
		<meta http-equiv="cache-control" content="no-cache">
		<meta http-equiv="expires" content="0">
		<meta http-equiv="keywords" content="keyword1,keyword2,keyword3">
		<meta http-equiv="description" content="This is my page">
		<link rel="stylesheet"
			href="../../../CSS/stylesheets/css3buttonsedit.css" type="text/css" />
		<link rel="stylesheet" href="../../../jeasyui/thems/gray/easyui.css"
			type="text/css" />
		<link rel="stylesheet" href="../../../jeasyui/thems/icon.css"
			type="text/css" />
		<link rel="stylesheet" href="../../../CSS/jeasyui.css" type="text/css" />
		<link rel="stylesheet" href="../../../CSS/Common.css" type="text/css" />
		<link rel="stylesheet" href="../../../CSS/PublicUI.css"
			type="text/css" />
		<link rel="stylesheet" href="../../../CSS/ListPageStyle.css"
			type="text/css" />
		<style type="text/css">
.noborder td {
	border: none;
}

#toptable {
	border-collapse: collapse;
}

#toptable td {
	border-left: 2px solid #ffffff;
	border-right: 2px solid #ffffff;
	width: 25px;
	text-align: center;
}

#bottomtable {
	border-collapse: collapse;
}

#bottomtable td {
	border-left: 2px solid #ffffff;
	border-right: 2px solid #ffffff;
	width: 25px;
	text-align: center;
}

#lefttable {
	border-collapse: collapse;
}

#lefttable td {
	border-top: 2px solid #ffffff;
	border-bottom: 2px solid #ffffff;
	height: 25px;
	text-align: center;
}

#righttable {
	border-collapse: collapse;
}

#righttable td {
	border-top: 2px solid #ffffff;
	border-bottom: 2px solid #ffffff;
	height: 25px;
	text-align: center;
}

#ISTD {
	width: 400px;
	height: 400px;
}
#ISTD img{
	width: 20px;
	height: 20px;
}
</style>
		 <script type="text/javascript" src="../../../jeasyui/jquery-1.7.2.min.js"></script>
		<script type="text/javascript"
			src="../../../jeasyui/jquery.easyui.min.js"></script>
		<SCRIPT src="../../../js/common.js" type="text/javascript"></SCRIPT>
		<SCRIPT src="../../../js/PhaseFormatter80.js" type="text/javascript"></SCRIPT>
		<SCRIPT src="../../../js/PhaseFormatter.js" type="text/javascript"></SCRIPT>
		<script type="text/javascript">
		
        function ableFormatter(value) {
            var s;
            if (value == '1') {
                s = '<img src="../../../Image/Enable32.png" style="width:24px;" />';
            }
            else {
                s = '<img src="../../../Image/Disable32_1.png" style="width:24px;" />';
            }
            return s;
        }
        var SIGID;
        $(function () {
            SIGID = $("#sigid").val();
                          
            CreateTable();     
            
            LoadDataByDatabase();    
        });
        var lastIndex;
        function CreateTable() {
            
            $('#HphaseTable').datagrid({
                height: $(document).height() - 280,
                width: 985,
                fitColumns: true,
                rownumbers: false,
                columns: [[{
                    field: 'itemid',
                    title: 'itemid',
                    width: 50,
                    hidden: true,
                    editor: 'text'
                }, {
                    field: 'haswrite',
                    title: 'haswrite',
                    width: 100,
                    hidden: true,
                    editor: 'text'
                }, {
                    field: 'phaseno',
                    title: '相位号',
                    width: 100
                }, {
                    field: 'phasename',
                    title: '相位名称',
                    width: 100,
                    editor: 'text'
                }, {
                    field: 'available',
                    title: '激活',
                    width: 80,
                    align: 'center',
                    formatter: ableFormatter,
                    editor: {
                        type: 'checkbox',
                        options: {
                            on: '1',
                            off: '0'
                        }
                    }
                }, {
                    field: 'nlight',
                    title: 'nlight',
                    width: 100,
                    hidden: true
                }, {
                    field: 'elight',
                    title: 'elight',
                    width: 100,
                    hidden: true
                }, {
                    field: 'slight',
                    title: 'slight',
                    width: 100,
                    hidden: true
                },
				{
				    field: 'wlight',
				    title: 'wlight',
				    width: 100,
				    hidden: true
				}, {
			    field: 'Phasepic',
			    title: '相位图',
			    width: 96,
			    formatter: function (value, row, index) {
			        var retvalue = "";
					var imgurl ="../../../";
			        retvalue = PaintHtml80(row.nlight, row.elight, row.slight, row.wlight, imgurl,ISectiontype);
					
			        return retvalue;
			    }
			}]],
                singleSelect: true,
                onBeforeLoad: function () {
                    $(this).datagrid('rejectChanges');
                },
                onClickRow: function (rowIndex) {
                    if (lastIndex != rowIndex) {
                        $('#HphaseTable').datagrid('endEdit', lastIndex);
                        $('#HphaseTable').datagrid('beginEdit', rowIndex);
                    }
                    lastIndex = rowIndex;
                },
                onClickCell: function (rowIndex, field, value) {
                	
                    if (field == "Phasepic") {    
                                         
                    	var row = $('#HphaseTable').datagrid('getRows');
                    	
                    	var urlPrefix ="../../../";
                    	
        				LoadExistPhase(row[rowIndex].nlight==""?"000000000000":row[rowIndex].nlight, 
        				row[rowIndex].elight==null?"000000000000":row[rowIndex].elight, 
        				row[rowIndex].slight==null?"000000000000":row[rowIndex].slight, 
        				row[rowIndex].wlight==null?"000000000000":row[rowIndex].wlight,urlPrefix);
                       
                        document.getElementById("SelectPhase").value = rowIndex;
                        document.getElementById("DialogSet").style.display = "block";
                        document.getElementById("DialogSet").style.top = "10px";
                        document.getElementById("DialogSet").style.left = "200px";                        
                    }
                    //lastIndex = rowIndex;
                }
            });
        }

        function LoadList() {
            $.post("signalphase!LoadJsonList.action?SIGID=" + SIGID,
				function (data) {
				    CreateTable();
				    $('#HphaseTable').datagrid("loadData", data);
				});
        }

        function save() {
            SignalPhasesubmit();
            CloseWin();
        }

        function SignalPhasesubmit() {

            var tdata = $('#HphaseTable').datagrid('getData');

            var jsonObjects = '{"signallithts":[';
            for (var i = 0; i < tdata.rows.length; i++) {
                if (i == 0) {
                    jsonObjects += '{';
                }
                else {
                    jsonObjects += ',{';
                }
                jsonObjects += '"itemid":"' + tdata.rows[i].itemid + '",';
                jsonObjects += '"phasename":"' + tdata.rows[i].phasename + '",';
                jsonObjects += '"phaseno":"' + tdata.rows[i].phaseno + '",';
                jsonObjects += '"nlight":"' + tdata.rows[i].nlight + '",';
                jsonObjects += '"elight":"' + tdata.rows[i].elight + '",';
                jsonObjects += '"slight":"' + tdata.rows[i].slight + '",';
                jsonObjects += '"wlight":"' + tdata.rows[i].wlight + '",';
                jsonObjects += '"available":"' + tdata.rows[i].available + '",';
                jsonObjects += '"haswrite":"1"';
                jsonObjects += '}';

            }
            jsonObjects += ']}';

            var url = 'signalphase!Update.action?SIGID=' + SIGID;
            var params = {
                jsonObjects: jsonObjects
            };
            
            $.post('signalphase!CheckValidate.action?SIGID='+SIGID,params,function(data)
	           {   
	                if (data.pass!="")
	                {
	                    alert(data.pass);
	                }else{
			           $.post(url, params,function(data){
				            alert("保存预设相位");
			            	$.post('signalphase!UpdatePhaseCode.action?SIGID=' + SIGID);
			            });
	                }
	           });
            
        }


        function CloseWin() {
            $('#winEdit').window('close');
        }
    </script>
	</head>
	<body>
		<table id="HphaseTable" style="width: 900px; height: 420px">
		</table>
		<div id="VwinEdit"></div>
		<div class="bottomButton"
			style="padding-top: 0px; padding-bottom: 3px;">
			<div style="float: left">
				<a href="javascript:save()" class="button" style="width: 70px;"><span
					class="book icon"> </span>保&nbsp;&nbsp;存</a>
				<a href="javascript:CloseWin()" class="button" style="width: 70px;">
					<span class="cross icon"></span>取&nbsp;&nbsp;消</a>
				<a href="javascript:openV()" class="button" style="width: 80px;">
					<span class="Crosswise icon"></span>横版查看</a>
				
			</div>
			<div style="float: left;padding-left:25px;">
					<img src="../../../Image/groupLine.png" alt=""/>
				</div>
			<div style="float: left;margin-left:-15px">
				<a href="javascript:readinfo()" class="button" style="width: 80px;"><span
					class="ReadSignal icon"></span>读&nbsp;&nbsp;取</a>
				<a href="javascript:writeinfo()" class="button" style="width: 80px;"><span
					class="CallSend icon"></span>下&nbsp;&nbsp;发</a>
			</div>
		</div>
		<div id="DialogSet" class="giswindow"
			style="width: 420px; height: 420px; display: none;">
			<div class="gisTitle">
				相位设置
			</div>
			<img alt="" src="../../../Image/right-close.png"
				style="float: right; cursor: pointer;" onclick="ClosePicWin();" />
			<div style="clear: both;">
			</div>
			<div id="winpage"
				style="background-color: #ffffff; text-align: center;">
				<div style="height: 10px; font-size: 1px;">
					&nbsp;
				</div>
				<table id="ISTD" cellpadding="0" cellspacing="0" border="0"
					align="center">
					<tr>
						<td>
						</td>
						<td id="topCenterTD" align="left" valign="top">
						</td>
						<td>
						</td>
					</tr>
					<tr>
						<td id="centerLeftTD" align="right" valign="middle">
						</td>
						<td id="centercenterTD">
							
						</td>
						<td id="centerRightTD" align="left" valign="middle">
						</td>
					</tr>
					<tr>
						<td>
						</td>
						<td id="bottomCenterTD" align="center" valign="top" >
						</td>
						<td>
						</td>
					</tr>
				</table>
				<div style="height: 10px; font-size: 1px;">
					&nbsp;
				</div>
			</div>
			<div style="float: left; margin-top: 4px;">
				<a href="javascript:Picsave()" class="button" style="width: 70px;"><span
					class="book icon"> </span>保&nbsp;&nbsp;存</a>
				<a href="javascript:ClosePicWin()" class="button"
					style="width: 70px;"> <span class="cross icon"></span>取&nbsp;&nbsp;消</a>


			</div>
			<input type="hidden" id="NorthPhase" />
			<input type="hidden" id="EastPhase" />
			<input type="hidden" id="SouthPhase" />
			<input type="hidden" id="WestPhase" />
			<input type="hidden" id="SelectPhase" />
		</div>
		<script type="text/javascript">
		function readinfo()
		{		
			var tdata = $('#HphaseTable').datagrid('getData');

            var jsonObjects = '{"signallithts":[';
            for (var i = 0; i < tdata.rows.length; i++) {
                if (i == 0) {
                    jsonObjects += '{';
                }
                else {
                    jsonObjects += ',{';
                }
                jsonObjects += '"itemid":"' + tdata.rows[i].itemid + '",';
                jsonObjects += '"phasename":"' + tdata.rows[i].phasename + '",';
                jsonObjects += '"phaseno":"' + tdata.rows[i].phaseno + '",';
                jsonObjects += '"nlight":"' + tdata.rows[i].nlight + '",';
                jsonObjects += '"elight":"' + tdata.rows[i].elight + '",';
                jsonObjects += '"slight":"' + tdata.rows[i].slight + '",';
                jsonObjects += '"wlight":"' + tdata.rows[i].wlight + '",';
                jsonObjects += '"available":"' + tdata.rows[i].available + '",';
                jsonObjects += '"haswrite":"1"';
                jsonObjects += '}';


            }
            jsonObjects += ']}';
           
            var url = 'communication!ReadPrephases.action?SIGID='+SIGID;
            var params = {
                jsonObjects: jsonObjects
            };            		
	      
	        $.post(url, params,function (data) {
	            if(data.success=="ok") 
	            { 
	               alert("读取成功！");
	               $('#HphaseTable').datagrid("loadData", data);
	            }
	            else alert("读取失败！");
	
	        });
		}
		
		function writeinfo()
		{
			SignalPhasesubmit();
			var tdata = $('#HphaseTable').datagrid('getData');

            var jsonObjects = '{"signallithts":[';
            for (var i = 0; i < tdata.rows.length; i++) {
                if (i == 0) {
                    jsonObjects += '{';
                }
                else {
                    jsonObjects += ',{';
                }
                jsonObjects += '"itemid":"' + tdata.rows[i].itemid + '",';
                jsonObjects += '"phasename":"' + tdata.rows[i].phasename + '",';
                jsonObjects += '"phaseno":"' + tdata.rows[i].phaseno + '",';
                jsonObjects += '"nlight":"' + tdata.rows[i].nlight + '",';
                jsonObjects += '"elight":"' + tdata.rows[i].elight + '",';
                jsonObjects += '"slight":"' + tdata.rows[i].slight + '",';
                jsonObjects += '"wlight":"' + tdata.rows[i].wlight + '",';
                jsonObjects += '"available":"' + tdata.rows[i].available + '",';
                jsonObjects += '"haswrite":"1"';
                jsonObjects += '}';
                

            }
            jsonObjects += ']}';

            var url = 'communication!WritePrephases.action?SIGID='+SIGID;
            var params = {
                jsonObjects: jsonObjects
            };
            $.post(url, params,function (data) {
                if(data.success=="ok") 
	            { 
	               alert("下发成功！");
	            }
	            else alert("下发失败！");

            });

		}
		   
        var Vrow;
        function  openV (){
            Vrow = $('#HphaseTable').datagrid('getData');
            openWin('#VwinEdit','相序表查看',1024,300,"../../sysSet/AnnunciatorPreSet/prephasetest.jsp");
        }    

	     var ISectiontype;
	     var nchannellight;
	     var echannellight;
	     var schannellight;
	     var wchannellight;
	     
         function LoadDataByDatabase(){ 
         	
         	//准备信号机通道信息用于绘制
		    var url = 'signallights!LoadJsonList.action?SIGID=' + SIGID;     
		      
            $.post(url, function (data) {  
                      
                nchannellight = data.nlight;
                echannellight = data.elight;
                schannellight = data.slight;
                wchannellight = data.wlight;
                
                //绘制相位基础数据
	        	var params = {crossid:$("#crossid").val()}; 
			    $.post("cross!GetLaneNum.action",params,function(data){  
			    	
		            ISectiontype = data.shap;
		          
		            var urlPrefix = "../../../";
		            var bgurl = "";
		            switch(ISectiontype){
		            	//十字
		            	case "1": bgurl = "url(" + urlPrefix+ "Image/Intersection/16-7.png) no-repeat";break;
		            	//北丁
		            	case "2": bgurl = "url(" + urlPrefix+ "Image/Intersection/16-5.png) no-repeat";break;
		            	//南丁	            	
		            	case "3": bgurl = "url(" + urlPrefix+ "Image/Intersection/16-6.png) no-repeat";break;
		            	//西丁
		            	case "4": bgurl = "url(" + urlPrefix+ "Image/Intersection/16-3.png) no-repeat";break;
		            	//东丁
		            	case "5": bgurl = "url(" + urlPrefix+ "Image/Intersection/16-4.png) no-repeat";break;
		            	//南北行人
		            	case "6": bgurl = "url(" + urlPrefix+ "Image/Intersection/16-1.png) no-repeat";break;
		            	//东西行人
		            	case "7": bgurl = "url(" + urlPrefix+ "Image/Intersection/16-2.png) no-repeat";break;
		            }
		            document.getElementById("ISTD").style.background = bgurl;
			
		            var sroadcountin = 0;
		            var nroadcountout = 0;
		            var eroadcountin = 0;
		            var eroadcountout = 0;
		            var sroadcountin = 0;
		            var sroadcountout = 0;
		            var wroadcountin = 0;
		            var wroadcountout = 0;
		            
		            for(var i=0;i<data.rows.length;i++){
		            	if(data.rows[i].direction=="north"){
		            		if(data.rows[i].isin=="1"){
		            			nroadcountin = data.rows[i].northNum;	            			
		            		}else{
		            			nroadcountout = data.rows[i].northNum;
		            		}
		            	}
		            	if(data.rows[i].direction=="east"){
		            		if(data.rows[i].isin=="1"){
		            			eroadcountin = data.rows[i].eastNum;	            			
		            		}else{
		            			eroadcountout = data.rows[i].eastNum;	            			
		            		}
		            	}
		            	if(data.rows[i].direction=="south"){
		            		if(data.rows[i].isin=="1"){
		            			sroadcountin = data.rows[i].southNum;	            			
		            		}else{
		            			sroadcountout = data.rows[i].southNum;	            			
		            		}
		            	}
		            	if(data.rows[i].direction=="west"){
		            		if(data.rows[i].isin=="1"){
		            			wroadcountin = data.rows[i].westNum;	            			
		            		}else{
		            			wroadcountout = data.rows[i].westNum;	            			
		            		}
		            	}
		            }	
		            
		            //绘制路口道路
			            PaintRoad(nroadcountin,nroadcountout, eroadcountin, eroadcountout,
			            sroadcountin,sroadcountout, wroadcountin,wroadcountout, ISectiontype, urlPrefix);
			            
			            $("#centercenterTD").html(PaintIcon(urlPrefix));	
			            	    
			            //显示通道
		        		SetPhaseVisable(nchannellight, echannellight, schannellight, wchannellight);
		        				        		  
            			LoadList();
			    });	
			});	
        }
        

        function ClosePicWin() {        
            
            document.getElementById("NorthPhase").value = "";
            document.getElementById("EastPhase").value = "";
            document.getElementById("SouthPhase").value = "";
            document.getElementById("WestPhase").value = "";
            
            document.getElementById("DialogSet").style.display = "none";
        }
        
        function Picsave() {
        
			SaveLight();

            var _rowindex = document.getElementById("SelectPhase").value;
          
            $('#HphaseTable').datagrid('getRows')[_rowindex]['nlight'] = Formtstr(document.getElementById("NorthPhase").value);           
            $('#HphaseTable').datagrid('getRows')[_rowindex]['elight'] = Formtstr(document.getElementById("EastPhase").value);
            $('#HphaseTable').datagrid('getRows')[_rowindex]['slight'] = Formtstr(document.getElementById("SouthPhase").value);
            $('#HphaseTable').datagrid('getRows')[_rowindex]['wlight'] = Formtstr(document.getElementById("WestPhase").value);
            
            $('#HphaseTable').datagrid('refreshRow', _rowindex);

            ClosePicWin();
        }
        
    </script>
	</body>
</html>



