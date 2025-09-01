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
    
    <link rel="stylesheet" href="../../../jeasyui/thems/gray/easyui.css" type="text/css" />
    <link rel="stylesheet" href="../../../jeasyui/thems/icon.css" type="text/css" />
    <link rel="stylesheet" href="../../../CSS/jeasyui.css" type="text/css" />
    <link rel="stylesheet" href="../../../CSS/Common.css" type="text/css" />
    <link rel="stylesheet" href="../../../CSS/PublicUI.css" type="text/css" />
    <link rel="stylesheet" href="../../../CSS/ListPageStyle.css" type="text/css" />
    <link rel="stylesheet" href="../../../CSS/css3buttons.css" type="text/css"></link>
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
        #ISTD img{
			width: 20px;
			height: 20px;
		}
    </style>
    <!--  <script type="text/javascript" src="../../../jeasyui/jquery-1.7.2.min.js"></script>-->
   <script type="text/javascript" src="../../../jeasyui/jquery.easyui.min.js"></script>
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
        var ISectiontype;//路口形状
        
        $(function () {
          
            SIGID = <%=request.getParameter("SIGID")%>
			
            CreateTable();
            CreateTable();

            LoadDataByDatabase();
        });

        function CreateTable() {
            var lastIndex;
            $('#PhaseEdittt').datagrid({
                height: 465,
                width: 818,
                fitColumns: true,
                rownumbers: false,
                columns: [[{
                    field: 'stageid',
                    title: 'stageid',
                    width: 50,
                    hidden: true
                }, {
                    field: 'phaseno',
                    title: '相位号',
                    width: 100,
                    hidden: true,
                    editor : {
									type : 'numberbox',
									options : {
										min : 0,
										max : 999,
										value : 0
									}
								}
                }, {
                    field: 'phasename',
                    title: '相位名称',
                    width: 100,
                    editor: 'text',
                    hidden: true
                },  {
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
			    width: 216,
			    formatter: function (value, row, index) {
			        var retvalue = "";
					
					var imgurl = "../../../";
			        retvalue =  PaintHtml80(row.nlight, row.elight, row.slight, row.wlight, imgurl,ISectiontype);

			        return retvalue;
			    }
			}]],
			
			toolbar:[{
					
					iconCls:'icon-add',
					handler:function(){		
							$('#PhaseEdittt').datagrid('beginEdit', lastIndex);

							$('#PhaseEdittt').datagrid('appendRow',{
								stageid:'',
								phaseno:'',
								phasename:'',
								nlight:'',
								elight:'',
								slight:'',
								wlight:'',
								Phasepic:''
							});
							lastIndex = $('#PhaseEdittt').datagrid('getRows').length-1;
							$('#PhaseEdittt').datagrid('selectRow', lastIndex);
							$('#PhaseEdittt').datagrid('beginEdit', lastIndex);
					
								   
						
					}
				},'-',{
					
					iconCls:'icon-remove',
					handler:function(){
						var row = $('#PhaseEdittt').datagrid('getSelected');
						if (row){
							var index = $('#PhaseEdittt').datagrid('getRowIndex', row);
							$('#PhaseEdittt').datagrid('deleteRow', index);
						}
					}
				},'-',{
					
					iconCls:'icon-save',
					handler:function(){
						$('#PhaseEdittt').datagrid('acceptChanges');
					}
				},'-',{
					
					iconCls:'icon-undo',
					handler:function(){
						$('#PhaseEdittt').datagrid('rejectChanges');
					}
				},'-',
				{
				text:'上移',
				iconCls:'layout-button-up',
				handler:function(){
				  var row = $('#PhaseEdittt').datagrid('getSelected');
					if (row){
							flag=1;
							var index = $('#PhaseEdittt').datagrid('getRowIndex', row);
							if (index!=0){
							delindex = index+1;
							index=index-1;
							$('#PhaseEdittt').datagrid('insertRow',
							{
								index: index,	// index start with 0
								row: {
									stageid:row.stageid,
									phaseno:row.phaseno,
									phasename:row.phasename,
									nlight:row.nlight,
									elight:row.elight,
									slight:row.slight,
									wlight:row.wlight,
									Phasepic:row.Phasepic
								}
							});
							lastIndex = index;
							$('#PhaseEdittt').datagrid('deleteRow', delindex);
							$('#PhaseEdittt').datagrid('selectRow',index);						
						}
						else{
							alert('第一行不允许上移！');
						}
					}				
				}
			},'-',{
				text:'下移',
				iconCls:'layout-button-down',
				handler:function(){
					var row = $('#PhaseEdittt').datagrid('getSelected');
					if (row){
						var index = $('#PhaseEdittt').datagrid('getRowIndex', row);
						var rows=$('#PhaseEdittt').datagrid('getData');
						if (index!=rows.total-1){
							delindex = index;
							index=index+2;
							$('#PhaseEdittt').datagrid('insertRow',
							{
								index: index,	// index start with 0
								row: {
									stageid:row.stageid,
									phaseno:row.phaseno,
									phasename:row.phasename,
									nlight:row.nlight,
									elight:row.elight,
									slight:row.slight,
									wlight:row.wlight,
									Phasepic:row.Phasepic
									
								}
							});
							lastIndex = index;
							$('#PhaseEdittt').datagrid('deleteRow', delindex);
							$('#PhaseEdittt').datagrid('selectRow', lastIndex-1);
						}
						else{
							alert('最后一行不允许下移！');
						}
					}
				}
			}],

			
                singleSelect: true,
                onBeforeLoad: function () {
                    $(this).datagrid('rejectChanges');
                },
                onClickRow: function (rowIndex) {
                    if (lastIndex != rowIndex) {
                        $('#PhaseEdittt').datagrid('endEdit', lastIndex);
                        $('#PhaseEdittt').datagrid('beginEdit', rowIndex);
                    }
                    lastIndex = rowIndex;
                },
                onClickCell: function (rowIndex, field, value) {
                    if (field == "Phasepic") {
                    	var row = $('#PhaseEdittt').datagrid('getRows');
                    
        				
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
                    else{
                    	$('#PhaseEdittt').datagrid('endEdit', lastIndex);
                        $('#PhaseEdittt').datagrid('beginEdit', rowIndex);
                    }
                    lastIndex = rowIndex;
                }
            });
            
            
            
            $('#ttstagetable').datagrid({
                height: 352,
                width: 155,
                fitColumns: true,
                rownumbers: true,
                columns: [[{
                    field: 'stagetableid',
                    title: 'stagetableid',
                    width: 60,
                    hidden: true
                }, {
                    field: 'name',
                    title: '相序表',
                    width: 100
                }
			]],
                singleSelect: true
            

            });
        }
        function LoadRightList() {
                //alert("load");
            	$.post("Stagetable!LoadJsonList.action?SIGID=" + SIGID,
					function (data) {
				    $('#ttstagetable').datagrid("loadData", data);
				});
	
        }
        function InitList() {
        	flag = 0;
            document.getElementById("tableid").value = "";
            document.getElementById("tablename").value = "";
            
            $.post("Stagetable!LoadJsonPhaseAdd.action" ,
					function (data) {
				    	$('#PhaseEdittt').datagrid("loadData", data);
				});
				alert("请在左侧编辑区新建相位相序表");

        }
        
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
		        				        		  
            			LoadRightList();
			    });	
			});	
        }
        
        var selid;
        var flag;
        function LoadList() {
        	flag = 1;
            var row = $('#ttstagetable').datagrid('getSelected');
			if (row) {
				selid =row.stagetableid;
            	$.post("Stagetable!LoadJsonBusiness.action?STAGETABLEID=" + selid,
					function (data) {
					    //alert(JSON.stringify(data));
					 	document.getElementById("tableid").value = selid;
              			document.getElementById("tablename").value = data.name;
				    	$('#PhaseEdittt').datagrid("loadData", data);
				});
				alert("请在左侧编辑区修改相位相序表");
				
			}
			else{
				alert('请选择数据行！');
			}
        }

        function save() {
            SignalPhasesubmit();
           // LoadRightList();
            
        }
        var operation;   
        function SignalPhasesubmit() {

	 		var tableid = document.getElementById("tableid").value;
	        var tablename = document.getElementById("tablename").value;
	        
	    
	        if(tablename=="") 
	        {
		        alert("相序表名称不能为空！")
		        return;
	        }
	        if (flag!=1){
		        var rightlist = $('#ttstagetable').datagrid('getData');
		        for (var i = 0; i<rightlist.rows.length; i++){
		        	if (tablename == rightlist.rows[i].name){
		        	    if(tableid !=rightlist.rows[i].stagetableid){
			        		alert('已存在相同名称相序表！');
			        		return;
		        		}
		        	}
		        }
	       	}
	       	flag = 0;
	            var tdata = $('#PhaseEdittt').datagrid('getData');
	            if (tdata.rows.length==0){
	            	alert("相序表不能为空！");
	            	return;
	            }
	
	            var jsonObjects = '{"signalstage":[';
	            for (var i = 0; i < tdata.rows.length; i++) {
	            	if (tdata.rows[i].nlight=="000000000000"&&tdata.rows[i].elight=="000000000000"&&tdata.rows[i].slight=="000000000000"&&tdata.rows[i].wlight=="000000000000")
	            	{
	            		var index = i+1;
	            		alert("第"+index+"行相位图不能为空！");
	            		return;
	            	}
	            	
	                if (i == 0) {
	                    jsonObjects += '{';
	                }
	                else {
	                    jsonObjects += ',{';
	                }
	                var seq = i+1;
	                var pno ='phaseno' +  seq;
	                jsonObjects += '"stageid":"",';//tdata.rows[i].stageid
	                jsonObjects += '"phasename":"' + pno + '",';
	                jsonObjects += '"phaseno":"' + seq + '",';
	                jsonObjects += '"nlight":"' + tdata.rows[i].nlight + '",';
	                jsonObjects += '"elight":"' + tdata.rows[i].elight + '",';
	                jsonObjects += '"slight":"' + tdata.rows[i].slight + '",';
	                jsonObjects += '"wlight":"' + tdata.rows[i].wlight + '",';
	                jsonObjects += '"seq":"' + seq + '"';
	                jsonObjects += '}';
	
	            }
	            jsonObjects += ']}';
	             
	            operation  = "I";
                //alert(jsonObjects);
	            var url = 'Stagetable!Update.action?SIGID=' + SIGID;
	            //alert(url);
	            var params = {
	                jsonObjects:jsonObjects,
	                op:operation,
	                ID:tableid,
	                sName:tablename
	              
	            };
	            //alert(url);
				$.post('Stagetable!CheckValidate.action?SIGID='+SIGID,params,function(data)
	           {   
	                if (data.pass!="")
	                {
	                    alert(data.pass);
	                }else{
			          $.post(url, params, function (){
			                alert('保存成功！');
			               	LoadRightList();
	            		},'json');
	                }
	           });
	            
				
        }
        
        function del() {
                //alert("del");
                var row = $('#ttstagetable').datagrid('getSelected');
				if (row) {
					selid =row.stagetableid;
	            	$.post("Stagetable!Del.action?STAGETABLEID=" + selid + "&SIGID=" + SIGID,
					function (data) {
				    	$('#ttstagetable').datagrid("loadData", data);
					});
				}
				else{
					alert('请选择数据行！');
				}
            	
        }
       

        function CloseWin() {
            $('#winEdit').window('close');
        }		
    </script>
</head>
<body style="background:white">
	<table  cellpadding="0" cellspacing="0" border="0" style="width:100%;height:100%;">
		<tr>
			<td valign="top" style="padding:4px">
			    <input name="tableid" id="tableid" type="hidden"/>
				相序表名称：<input name="tablename" type="text" id="tablename"/>
				<br>
				<div class="emptyRowHeight"></div>
   				<table id="PhaseEdittt" style="width: 720px; height: 460px">
   				</table>
   				<div style="padding-top:8px">
   				<a href="javascript:save()" class="button" style="width: 70px;"><span class="book icon">
           	</span>保&nbsp;&nbsp;存</a> </div>
			</td>
			<td class="operatelistarea" valign="top" style="width:150px">
				<div class="operatetitle" style="width:150px">
					相序表操作
				</div>
				<div class="operatebutton" style="width:150px">
					<br />
					<a href="javascript:InitList()" class="button" style="width:100px">
               		<span class="Add icon"></span>增&nbsp;&nbsp;加</a>
					<br />
					<br />
					<a href="javascript:LoadList()" class="button" style="width:100px">
					<span class="Edit icon"></span>修&nbsp;&nbsp;改</a>
					<br />
					<br />
					<a href="javascript:del()" class="button" style="width:100px">
					<span class="Del icon"></span>删&nbsp;&nbsp;除</a>
					<br />
					<br />
					<br />
					<br />
				</div>
				<div class="operatetitle" style="width:150px">
					相序表列表
				</div>
				<div class="operatelist" style="width:150px">
					<table id="ttstagetable" style="width: 150px; height: 410px">
   					</table>
				</div>
			</td>
		</tr>
	</table>
	
    <div id="DialogSet" class="giswindow" style="width: 420px; height: 470px; display: none;">
        <div class="gisTitle">
            相位设置
        </div>
        <img alt="" src="../../../Image/right-close.png" style="float: right; cursor: pointer;"
            onclick="ClosePicWin();" />
        <div style="clear: both;">
        </div>
        <div id="winpage" style="background-color: #ffffff; text-align: center;">
            <div style="height: 10px; font-size: 1px;">
                &nbsp;</div>
            <table id="ISTD"  cellpadding="0" cellspacing="0" border="0" align="center">
                <tr>
                    <td >
                    </td>
                    <td id="topCenterTD" align="left" valign="top">
                    </td>
                    <td >
                    </td>
                </tr>
                <tr>
                    <td id="centerLeftTD"  align="right" valign="middle">
                    </td>
                    <td id="centercenterTD">
                        
                    </td>
                    <td id="centerRightTD" align="left" valign="middle">
                    </td>
                </tr>
                <tr>
                    <td>
                    </td>
                    <td id="bottomCenterTD" align="center" valign="top">
                    </td>
                    <td>
                    </td>
                </tr>
            </table>
            <div style="height: 10px; font-size: 1px;">
                &nbsp;</div>
        </div>
        <div style="float: left; margin-top: 4px;">
            <a href="javascript:Picsave()" class="button" style="width: 70px;"><span class="book icon">
            </span>保&nbsp;&nbsp;存</a> 
            <a href="javascript:ClosePicWin()" class="button" style="width: 70px;">
                <span class="cross icon"></span>取&nbsp;&nbsp;消</a>
                
                
        </div>
        <input type="hidden" id="NorthPhase" />
        <input type="hidden" id="EastPhase" />
        <input type="hidden" id="SouthPhase" />
        <input type="hidden" id="WestPhase" />
        <input type="hidden" id="SelectPhase" />
    </div>
    <script type="text/javascript">       
                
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
            var nlight = Formtstr(document.getElementById("NorthPhase").value);
            var elight = Formtstr(document.getElementById("EastPhase").value);
            var slight = Formtstr(document.getElementById("SouthPhase").value);
            var wlight = Formtstr(document.getElementById("WestPhase").value);
            if (nlight=="000000000000"&&elight=="000000000000"&&slight=="000000000000"&&wlight=="000000000000"){
            	alert("相位图不能为空！");
            	return;
            }
            $('#PhaseEdittt').datagrid('getRows')[_rowindex]['nlight'] = Formtstr(document.getElementById("NorthPhase").value);
            $('#PhaseEdittt').datagrid('getRows')[_rowindex]['elight'] = Formtstr(document.getElementById("EastPhase").value);
            $('#PhaseEdittt').datagrid('getRows')[_rowindex]['slight'] = Formtstr(document.getElementById("SouthPhase").value);
            $('#PhaseEdittt').datagrid('getRows')[_rowindex]['wlight'] = Formtstr(document.getElementById("WestPhase").value);
            
            $('#PhaseEdittt').datagrid('refreshRow', _rowindex);
            ClosePicWin();
        }        
    </script>
</body>
</html>



