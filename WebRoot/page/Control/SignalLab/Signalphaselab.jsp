<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
    <title>相位设置</title>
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
  		<script type="text/javascript"
			src="../../../jeasyui/jquery.easyui.min.js"></script>
		<SCRIPT src="../../../js/common.js" type="text/javascript"></SCRIPT>
		<SCRIPT src="../../../js/PhaseFormatter200.js" type="text/javascript"></SCRIPT>
		<SCRIPT src="../../../js/PhaseFormatter80.js" type="text/javascript"></SCRIPT>
   
</head>
<body style="background:white">
	<table border="0" style="margin:10px 20px 10px 20px;">
		<tr>
			<td>
				相位相序库名:
			</td>
			<td>
				<input type="text" id="tablename" name="tablename"/>
				<input name="tableid" id="tableid" type="hidden"/>
				<input name="shape" id="shape" type="hidden"/>
			</td>
		</tr>
		<tr>
			<td class="emptyRowHeight" colspan="2"></td>
		</tr>
		<tr>
			<td>
				路口形状:
			</td>
			<td>
			    <input type="radio" checked="checked" name="shape" value="1" id="shape1" onclick="javascript:radioclick(this.value)"/><img src="../../../Image/Intersection/lukou_01.jpg" />											
				<input type="radio" name="shape" value="2" id="shape2" onclick="javascript:radioclick(this.value)"/><img src="../../../Image/Intersection/lukou_02.jpg"/>
				<input type="radio" name="shape" value="3" id="shape3" onclick="javascript:radioclick(this.value)"/><img src="../../../Image/Intersection/lukou_03.jpg"/>											
				<input type="radio" name="shape" value="4" id="shape4" onclick="javascript:radioclick(this.value)"/><img src="../../../Image/Intersection/lukou_04.jpg"/>	
				<input type="radio" name="shape" value="5" id="shape5" onclick="javascript:radioclick(this.value)"/><img src="../../../Image/Intersection/lukou_05.jpg"/>											
				<input type="radio" name="shape" value="6" id="shape6" onclick="javascript:radioclick(this.value)"/><img src="../../../Image/Intersection/lukou_06.jpg"/>
				<input type="radio" name="shape" value="7" id="shape7" onclick="javascript:radioclick(this.value)"/><img src="../../../Image/Intersection/lukou_07.jpg"/>		
			</td>
		</tr>
		<tr>
			<td class="emptyRowHeight" colspan="2"></td>
		</tr>
		<tr>
			<td>
				控制策略:
			</td>
			<td>
				<input type="text" id="strategytitle" name="strategytitle"/>
			</td>
		</tr>
		<tr>
			<td class="emptyRowHeight" colspan="2"></td>
		</tr>
		<tr>
			<td colspan="2">
   				<table id="PhaseEdittt" style="width: 670px; height: 610px">
   				</table>
			</td>
		</tr>
		<tr>
			<td class="emptyRowHeight" colspan="2"></td>
		</tr>
		<tr>
		    <td width="200px"> 
			<div>
	           <a href="javascript:save()" class="button" style="width: 70px;"><span class="book icon">
	           	</span>保&nbsp;&nbsp;存</a> <a href="javascript:CloseWin()" class="button" style="width: 70px;">
	           	<span class="cross icon"></span>取&nbsp;&nbsp;消</a>
	       	</div>
       	   </td>			
		</tr>
	</table>
	<div class="bottomButton">
		
       
   	</div>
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
                    <td style="width:90px">
                    &nbsp;
                    </td>
                    <td id="topCenterTD" align="left" valign="top" style="height:90px;width:222px">
                    &nbsp;
                    </td>
                    <td style="width:90px">
                    &nbsp;
                    </td>
                </tr>
                <tr>
                    <td id="centerLeftTD"  align="left" valign="top" style="width:90px">
                    &nbsp;
                    </td>
                    <td id="centercenterTD" valign="top">
                        <table cellpadding="0" cellspacing="0" border="0">
                            <tr>
                                <td>
                                </td>
                                <td id="toptd4" onclick="SetDirection(this,'N','4');" height="21px" align="center"
                                    valign="middle">
                                    &nbap;
                                </td>
                                <td>
                                </td>
                            </tr>
                            <tr>
                                <td id="lefttd4" onclick="SetDirection(this,'W','4');" width="21px" align="left"
                                    valign="middle">
                                </td>
                                <td style="width: 180px; height: 180px;">
                                &nbsp;
                                </td>
                                <td id="righttd4" onclick="SetDirection(this,'E','4');" width="21px" align="center"
                                    valign="middle">
                                </td>
                            </tr>
                            <tr>
                                <td>
                                </td>
                                <td id="bottomtd4" onclick="SetDirection(this, 'S', '4');" height="21px" align="center"
                                    valign="middle">
                                   &nbsp;
                                </td>
                                <td>
                                </td>
                            </tr>
                        </table>
                    </td>
                    <td id="centerRightTD" align="left" valign="middle">
                 		&nbsp;
                    </td>
                </tr>
                <tr>
                    <td>
                    </td>
                    <td id="bottomCenterTD" align="center" valign="top">
                    	&nbsp;
                    </td>
                    <td>
                    </td>
                </tr>
            </table>
            <div style="height: 10px; font-size: 1px;">
                &nbsp;</div>
        </div>
        <div  class="bottomButton" style="float: left; margin-top: 4px;">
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
    	function ClearGridRow(){
    		var gridrowcount = $('#PhaseEdittt').datagrid('getRows').length;
    		
    		for(var i=gridrowcount-1;i>=0;i--){
    			$('#PhaseEdittt').datagrid('deleteRow',i);
    		}  
    	}
    	     
    	function radioclick(value){
			document.getElementById("shape").value=value;
			
			ClearGridRow();
			
			LoadDataByDatabase();	
    	}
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
        
        function CreateTable() {
            var lastIndex;
            $('#PhaseEdittt').datagrid({
                height: 280,
                width: 675,
                fitColumns: true,
                rownumbers: true,
                singleSelect: true,
                columns: [[{
                    field: 'stageid',
                    title: 'stageid',
                    width: 50,
                    hidden: true
                }, {
                    field: 'phaseno',
                    title: '相位号',
                    hidden: true,
                    width: 100,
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
                    hidden: true,
                    width: 100,
                    editor: 'text'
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
			    width: 96,
			    formatter: function (value, row, index) {
			        var retvalue = "";
					
					var imgurl = "../../../";
					var shape = $("input[type='radio']:checked").val();
					
			        retvalue = PaintHtml80(row.nlight, row.elight, row.slight, row.wlight, imgurl,shape);
			        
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
							//flag=1;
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
        				ParseCharacterPic(row[rowIndex].nlight, row[rowIndex].elight, row[rowIndex].slight, row[rowIndex].wlight);
                        document.getElementById("SelectPhase").value = rowIndex;
                        
                        document.getElementById("DialogSet").style.display = "block";
                        document.getElementById("DialogSet").style.top = "10px";
                        document.getElementById("DialogSet").style.left = "200px";   
                        
                        //alert(index);                     
                    }
                    else{
                    	$('#PhaseEdittt').datagrid('endEdit', lastIndex);
                        $('#PhaseEdittt').datagrid('beginEdit', rowIndex);
                    }
                    lastIndex = rowIndex;
                }
            });
        }
        
        var type
        $(function () {
        	//alert('aaaaaaaaaaaa');
        	var LABID;
        	type = <%=request.getParameter("type")%>
            LABID = <%=request.getParameter("LABID")%>
			document.getElementById("tableid").value = LABID;
            CreateTable();
            CreateTable();
            CreateTable();
            LoadLab();
            
        });

        
      	function LoadLab() {
                var LABID = document.getElementById("tableid").value;
                if (LABID!="-1"){                
	            	$.post("stagetablelab!LoadJsonBusiness.action?LABID=" + LABID,
						function (data) {
						document.getElementById("tablename").value = data.name;
	              		$('#shape'+data.shape).attr("checked","checked");
						             		
	              		document.getElementById("shape").value = data.shape;
	              		document.getElementById("strategytitle").value = data.strategytitle;
					    $('#PhaseEdittt').datagrid("loadData", data);
					    
	              		
	              		LoadDataByDatabase();
					});
				}else{
					document.getElementById("shape").value = "1";
					document.getElementById("tablename").value = "";
					document.getElementById("strategytitle").value = "";
					LoadDataByDatabase();
				}
        }

        function save() {
            SignalPhasesubmit();
            CloseWin();
            LoaddataPhase();	
        }
        var operation; 
        
        function SignalPhasesubmit() {
	 		var LABID = document.getElementById("tableid").value;
	        var tablename = document.getElementById("tablename").value;
	        if(tablename=="") 
	        {
		        alert("相序表名称不能为空！")
		        return;
	        }
	        else
	        {
	            var tdata = $('#PhaseEdittt').datagrid('getData');
	            var shape = $("input[type='radio']:checked").val();
				var name = document.getElementById("tablename").value;
				var strategytitle = document.getElementById("strategytitle").value;
	            var jsonObjects = '{';
	            jsonObjects += '"shape":"' + shape + '",';
	            jsonObjects += '"name":"' + name + '",';
	            jsonObjects += '"strategytitle":"' + strategytitle + '",';
	            jsonObjects += '"stagetableitem":[';
	            for (var i = 0; i < tdata.rows.length; i++) {
	                if (i == 0) {
	                    jsonObjects += '{';
	                }
	                else {
	                    jsonObjects += ',{';
	                }
	                var seq = i+1;
	                jsonObjects += '"stageid":"' + tdata.rows[i].stageid + '",';
	                jsonObjects += '"nlight":"' + tdata.rows[i].nlight + '",';
	                jsonObjects += '"elight":"' + tdata.rows[i].elight + '",';
	                jsonObjects += '"slight":"' + tdata.rows[i].slight + '",';
	                jsonObjects += '"wlight":"' + tdata.rows[i].wlight + '",';
	                jsonObjects += '"seq":"' + seq + '"';
	                jsonObjects += '}';
	
	            }
	            jsonObjects += ']}';
	             
	            operation  = "I";
				
	            var url;
	            if(type=="add")
	            url = 'stagetablelab!Add.action';
	            else
	            url = 'stagetablelab!Update.action?LABID=' + LABID;
	            //alert(url);
	            var params = {
	                jsonObjects:jsonObjects,
	                //shape:shape,
	                //name:document.getElementById("tablename").value,
	                //strategytitle:document.getElementById("strategytitle").value,
	                labid:LABID
	            };
	            $.post(url, params);
	            
	        }  
	         LoaddataPhase();	  
	       
        }
		
        function LoadDataByDatabase(){
        	//var params = {crossid:$("#crossid").val()}; 
		    //$.post("cross!GetLaneNum.action",params,function(data){  
		    	
	            //var ISectiontype = data.shap;
	          	var ISectiontype = document.getElementById("shape").value;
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
	            
	            //车道数，用于绘制
	            var lanenum = 3;
	            Paint(lanenum, ISectiontype, urlPrefix);
	        //});
	    }
       
        function ClosePicWin() {        
            document.getElementById("DialogSet").style.display = "none";
        }
        
        
		function FormtstrOnlyUse(str) {
		    var fstr = "000000000000";
		
		    if (str != "") {
		        for (var i = 0; i < str.length; i++) {
		
		            if (str[i] == "1") {//掉头
		                fstr = "1" + fstr.substring(1, fstr.length);
		            }
		            if (str[i] == "2") {//左转
		                fstr = fstr.substring(0, 1) + "1" + fstr.substring(2, fstr.length);
		            }
		            if (str[i] == "3") {//直行
		                fstr = fstr.substring(0, 2) + "1" + fstr.substring(3, fstr.length);
		            }
		            if (str[i] == "4") {//行人
		                fstr = fstr.substring(0, 3) + "1" + fstr.substring(4, fstr.length);
		            }
		            if (str[i] == "5") {//非机动车
		                fstr = fstr.substring(0, 4) + "1" + fstr.substring(5, fstr.length);
		            }
		            if (str[i] == "6") {//右转
		                fstr = fstr.substring(0, 5) + "1" + fstr.substring(6, fstr.length);
		            }
		        }
		    }
		
		    return fstr;
		}
        function Picsave() {

            var _rowindex = document.getElementById("SelectPhase").value;
            
            var nlight = FormtstrOnlyUse(document.getElementById("NorthPhase").value);
            var elight = FormtstrOnlyUse(document.getElementById("EastPhase").value);
            var slight = FormtstrOnlyUse(document.getElementById("SouthPhase").value);
            var wlight = FormtstrOnlyUse(document.getElementById("WestPhase").value);
                       
            $('#PhaseEdittt').datagrid('getRows')[_rowindex]['nlight'] = nlight;
            $('#PhaseEdittt').datagrid('getRows')[_rowindex]['elight'] = elight;
            $('#PhaseEdittt').datagrid('getRows')[_rowindex]['slight'] = slight;
            $('#PhaseEdittt').datagrid('getRows')[_rowindex]['wlight'] = wlight;
            
            $('#PhaseEdittt').datagrid('refreshRow', _rowindex);
            
            ClosePicWin();
        }
       
       function Paint(lanenum, ISectiontype, urlPrefix) {

			var roadcount = 7;
		    var vendhtml = "</tr></table>";
		    var aendhtml = "</table>";
		    
		    var northchannel = "";
		    var eastchannel = "";
		    var southchannel = "";
		    var westchannel = "";
		    document.getElementById("lefttd4").innerHTML = "";
		    document.getElementById("righttd4").innerHTML = "";
		    document.getElementById("bottomtd4").innerHTML = "";
		    document.getElementById("toptd4").innerHTML = "";
		    document.getElementById("topCenterTD").innerHTML = "";
		    document.getElementById("bottomCenterTD").innerHTML = "";
		    document.getElementById("centerLeftTD").innerHTML = "";
		    document.getElementById("centerRightTD").innerHTML = "";
		   
		     var northtdclick ="";
             var easttdclick ="";
             var southtdclick ="";
             var westtdclick ="";
             var northtdimg ="";
             var easttdimg ="";
             var southtdimg ="";
             var westtdimg ="";
             
             
              
              
              
             //alert(ISectiontype);
		 	if ((ISectiontype == "3")||(ISectiontype == "7")) {
                document.getElementById("topCenterTD").innerHTML = "<div style='width:180px;height:90px;'>&nbsp;</div>";                              
            }else{            	
		    	// North
		       if(ISectiontype == "4"){//4
		           var tchtml = "<table id=\"toptable\" style=\"height:90px;width:180px;\" cellpadding=\"0\" align=\"center\" cellspacing=\"0\" border=\"0\"><tr>";
				       
				        for (var i = 0; i < roadcount; i++) {
				        	
				             
				            if (i <= roadcount - 3) {
				                if (i == roadcount - 3) {
				                	//if(northchannel.indexOf("1")!=-1){
				                		northtdclick = "onclick=\"SetDirection(this,'N','1');\"";
				                		northtdimg ="<img src='"+ urlPrefix + "Image/direction/direction_north_turn_green.png' />";
				                	//}
				                    tchtml = tchtml
									+ "<td id='toptd1' " +northtdclick +
									" valign=\"bottom\" align=\"center\" style=\"border-bottom:2px solid White;border-right:2px solid yellow;width:25px;\">"
									+ northtdimg+"</td>";
				                } else if (i == roadcount - 4) {
				                	//if(northchannel.indexOf("2")!=-1){
				                		northtdclick = "onclick=\"SetDirection(this,'N','2');\"";
				                		northtdimg ="";//"<img src='"+ urlPrefix + "Image/direction/direction_north_left_green.png' />";
				                	//}
				                    tchtml = tchtml
									+ "<td id='toptd2' "+northtdclick+" valign=\"bottom\" align=\"center\" style=\"border-bottom:2px solid White;width:25px;\">"
									+ northtdimg + "</td>";
				                } else if (i == 0) {
				                	//if(northchannel.indexOf("5")!=-1){
				                		northtdclick = "onclick=\"SetDirection(this,'N','5');\"";
				                		northtdimg ="<img src='"+ urlPrefix + "Image/direction/direction_north_non-motorized_green.png' />";
				                	//}
				                    tchtml = tchtml
									+ "<td id='toptd5' "+northtdclick+" valign=\"bottom\" align=\"center\" style=\"border-bottom:2px solid White;width:25px;border-left:none;\">"
									+ northtdimg + "</td>";
				                } else if (i == 1) {
				                	//if(northchannel.indexOf("6")!=-1){
				                		northtdclick = "onclick=\"SetDirection(this,'N','6');\"";
				                		northtdimg ="<img src='"+ urlPrefix + "Image/direction/direction_north_right_green.png' />";
				                	//}
				                    tchtml = tchtml
									+ "<td id='toptd6' "+northtdclick+" valign=\"bottom\" align=\"center\" style=\"border-bottom:2px solid White;width:25px;\">"
									+  northtdimg + "</td>";
				                } else {
				                	//if(northchannel.indexOf("3")!=-1){
				                		northtdclick = "onclick=\"SetDirection(this,'N','3');\"";
				                		northtdimg ="<img src='"+ urlPrefix + "Image/direction/direction_north_straight_green.png' />";
				                	//}
				                    tchtml = tchtml
									+ "<td id='toptd3' "+northtdclick+" align=\"center\" valign=\"bottom\" style=\"border-bottom:2px solid White;width:25px;\">"
									+ northtdimg +"</td>";
				                }
				            } else {
				                tchtml = tchtml
								+ "<td valign=\"bottom\" style=\"border-right:none;\">&nbsp;</td>";
				            }
				        }
				
				        document.getElementById("topCenterTD").innerHTML = tchtml + vendhtml;
				        
				    	northtdimg ="<img src='"+ urlPrefix + "Image/direction/direction_east_footman_green.png' />";
				        document.getElementById("toptd4").innerHTML = northtdimg;
		       
		       }//4
		       if(ISectiontype == "5"){//5
		           var tchtml = "<table id=\"toptable\" style=\"height:90px;width:180px;\" cellpadding=\"0\" align=\"center\" cellspacing=\"0\" border=\"0\"><tr>";
				       
				        for (var i = 0; i < roadcount; i++) {
				        	
				             
				            if (i <= roadcount - 3) {
				                if (i == roadcount - 3) {
				                	//if(northchannel.indexOf("1")!=-1){
				                		northtdclick = "onclick=\"SetDirection(this,'N','1');\"";
				                		northtdimg ="<img src='"+ urlPrefix + "Image/direction/direction_north_turn_green.png' />";
				                	//}
				                    tchtml = tchtml
									+ "<td id='toptd1' " +northtdclick +
									" valign=\"bottom\" align=\"center\" style=\"border-bottom:2px solid White;border-right:2px solid yellow;width:25px;\">"
									+ northtdimg+"</td>";
				                } else if (i == roadcount - 4) {
				                	//if(northchannel.indexOf("2")!=-1){
				                		northtdclick = "onclick=\"SetDirection(this,'N','2');\"";
				                		northtdimg ="<img src='"+ urlPrefix + "Image/direction/direction_north_left_green.png' />";
				                	//}
				                    tchtml = tchtml
									+ "<td id='toptd2' "+northtdclick+" valign=\"bottom\" align=\"center\" style=\"border-bottom:2px solid White;width:25px;\">"
									+ northtdimg + "</td>";
				                } else if (i == 0) {
				                	//if(northchannel.indexOf("5")!=-1){
				                		northtdclick = "onclick=\"SetDirection(this,'N','5');\"";
				                		northtdimg ="<img src='"+ urlPrefix + "Image/direction/direction_north_non-motorized_green.png' />";
				                	//}
				                    tchtml = tchtml
									+ "<td id='toptd5' "+northtdclick+" valign=\"bottom\" align=\"center\" style=\"border-bottom:2px solid White;width:25px;border-left:none;\">"
									+ northtdimg + "</td>";
				                } else if (i == 1) {
				                	//if(northchannel.indexOf("6")!=-1){
				                		northtdclick = "onclick=\"SetDirection(this,'N','6');\"";
				                		northtdimg ="";//"<img src='"+ urlPrefix + "Image/direction/direction_north_right_green.png' />";
				                	//}
				                    tchtml = tchtml
									+ "<td id='toptd6' "+northtdclick+" valign=\"bottom\" align=\"center\" style=\"border-bottom:2px solid White;width:25px;\">"
									+  northtdimg + "</td>";
				                } else {
				                	//if(northchannel.indexOf("3")!=-1){
				                		northtdclick = "onclick=\"SetDirection(this,'N','3');\"";
				                		northtdimg ="<img src='"+ urlPrefix + "Image/direction/direction_north_straight_green.png' />";
				                	//}
				                    tchtml = tchtml
									+ "<td id='toptd3' "+northtdclick+" align=\"center\" valign=\"bottom\" style=\"border-bottom:2px solid White;width:25px;\">"
									+ northtdimg +"</td>";
				                }
				            } else {
				                tchtml = tchtml
								+ "<td valign=\"bottom\" style=\"border-right:none;\">&nbsp;</td>";
				            }
				        }
				
				        document.getElementById("topCenterTD").innerHTML = tchtml + vendhtml;
				        
				    	northtdimg ="<img src='"+ urlPrefix + "Image/direction/direction_east_footman_green.png' />";
				        document.getElementById("toptd4").innerHTML = northtdimg;
		       
		       }//5
		       if(ISectiontype == "6"){//6
		           var tchtml = "<table id=\"toptable\" style=\"height:90px;width:180px;\" cellpadding=\"0\" align=\"center\" cellspacing=\"0\" border=\"0\"><tr>";
				       
				        for (var i = 0; i < roadcount; i++) {
				        	
				             
				            if (i <= roadcount - 3) {
				                if (i == roadcount - 3) {
				                	//if(northchannel.indexOf("1")!=-1){
				                		northtdclick = "onclick=\"SetDirection(this,'N','1');\"";
				                		northtdimg ="";//"<img src='"+ urlPrefix + "Image/direction/direction_north_turn_green.png' />";
				                	//}
				                    tchtml = tchtml
									+ "<td id='toptd1' " +northtdclick +
									" valign=\"bottom\" align=\"center\" style=\"border-bottom:2px solid White;border-right:2px solid yellow;width:25px;\">"
									+ northtdimg+"</td>";
				                } else if (i == roadcount - 4) {
				                	//if(northchannel.indexOf("2")!=-1){
				                		northtdclick = "onclick=\"SetDirection(this,'N','2');\"";
				                		northtdimg ="";//"<img src='"+ urlPrefix + "Image/direction/direction_north_left_green.png' />";
				                	//}
				                    tchtml = tchtml
									+ "<td id='toptd2' "+northtdclick+" valign=\"bottom\" align=\"center\" style=\"border-bottom:2px solid White;width:25px;\">"
									+ northtdimg + "</td>";
				                } else if (i == 0) {
				                	//if(northchannel.indexOf("5")!=-1){
				                		northtdclick = "onclick=\"SetDirection(this,'N','5');\"";
				                		northtdimg ="";//"<img src='"+ urlPrefix + "Image/direction/direction_north_non-motorized_green.png' />";
				                	//}
				                    tchtml = tchtml
									+ "<td id='toptd5' "+northtdclick+" valign=\"bottom\" align=\"center\" style=\"border-bottom:2px solid White;width:25px;border-left:none;\">"
									+ northtdimg + "</td>";
				                } else if (i == 1) {
				                	//if(northchannel.indexOf("6")!=-1){
				                		northtdclick = "onclick=\"SetDirection(this,'N','6');\"";
				                		northtdimg ="";//"<img src='"+ urlPrefix + "Image/direction/direction_north_right_green.png' />";
				                	//}
				                    tchtml = tchtml
									+ "<td id='toptd6' "+northtdclick+" valign=\"bottom\" align=\"center\" style=\"border-bottom:2px solid White;width:25px;\">"
									+  northtdimg + "</td>";
				                } else {
				                	//if(northchannel.indexOf("3")!=-1){
				                		northtdclick = "onclick=\"SetDirection(this,'N','3');\"";
				                		northtdimg ="<img src='"+ urlPrefix + "Image/direction/direction_north_straight_green.png' />";
				                	//}
				                    tchtml = tchtml
									+ "<td id='toptd3' "+northtdclick+" align=\"center\" valign=\"bottom\" style=\"border-bottom:2px solid White;width:25px;\">"
									+ northtdimg +"</td>";
				                }
				            } else {
				                tchtml = tchtml
								+ "<td valign=\"bottom\" style=\"border-right:none;\">&nbsp;</td>";
				            }
				        }
				
				        document.getElementById("topCenterTD").innerHTML = tchtml + vendhtml;
				        
				    	northtdimg ="<img src='"+ urlPrefix + "Image/direction/direction_east_footman_green.png' />";
				        document.getElementById("toptd4").innerHTML = northtdimg;
		       
		       }//6
		       if (ISectiontype == "2")
		        {
				        var tchtml = "<table id=\"toptable\" style=\"height:90px;width:180px;\" cellpadding=\"0\" align=\"center\" cellspacing=\"0\" border=\"0\"><tr>";
				       
				        for (var i = 0; i < roadcount; i++) {
				        	
				             
				            if (i <= roadcount - 3) {
				                if (i == roadcount - 3) {
				                	//if(northchannel.indexOf("1")!=-1){
				                		northtdclick = "onclick=\"SetDirection(this,'N','1');\"";
				                		northtdimg ="<img src='"+ urlPrefix + "Image/direction/direction_north_turn_green.png' />";
				                	//}
				                    tchtml = tchtml
									+ "<td id='toptd1' " +northtdclick +
									" valign=\"bottom\" align=\"center\" style=\"border-bottom:2px solid White;border-right:2px solid yellow;width:25px;\">"
									+ northtdimg+"</td>";
				                } else if (i == roadcount - 4) {
				                	//if(northchannel.indexOf("2")!=-1){
				                		northtdclick = "onclick=\"SetDirection(this,'N','2');\"";
				                		northtdimg ="<img src='"+ urlPrefix + "Image/direction/direction_north_left_green.png' />";
				                	//}
				                    tchtml = tchtml
									+ "<td id='toptd2' "+northtdclick+" valign=\"bottom\" align=\"center\" style=\"border-bottom:2px solid White;width:25px;\">"
									+ northtdimg + "</td>";
				                } else if (i == 0) {
				                	//if(northchannel.indexOf("5")!=-1){
				                		northtdclick = "onclick=\"SetDirection(this,'N','5');\"";
				                		northtdimg ="<img src='"+ urlPrefix + "Image/direction/direction_north_non-motorized_green.png' />";
				                	//}
				                    tchtml = tchtml
									+ "<td id='toptd5' "+northtdclick+" valign=\"bottom\" align=\"center\" style=\"border-bottom:2px solid White;width:25px;border-left:none;\">"
									+ northtdimg + "</td>";
				                } else if (i == 1) {
				                	//if(northchannel.indexOf("6")!=-1){
				                		northtdclick = "onclick=\"SetDirection(this,'N','6');\"";
				                		northtdimg ="<img src='"+ urlPrefix + "Image/direction/direction_north_right_green.png' />";
				                	//}
				                    tchtml = tchtml
									+ "<td id='toptd6' "+northtdclick+" valign=\"bottom\" align=\"center\" style=\"border-bottom:2px solid White;width:25px;\">"
									+  northtdimg + "</td>";
				                } else {
				                	//if(northchannel.indexOf("3")!=-1){
				                		northtdclick = "onclick=\"SetDirection(this,'N','3');\"";
				                		northtdimg ="<img src='"+ urlPrefix + "Image/direction/direction_north_straight_green.png' />";
				                	//}
				                    tchtml = tchtml
									+ "<td id='toptd3' "+northtdclick+" align=\"center\" valign=\"bottom\" style=\"border-bottom:2px solid White;width:25px;\">"
									+ northtdimg +"</td>";
				                }
				            } else {
				                tchtml = tchtml
								+ "<td valign=\"bottom\" style=\"border-right:none;\">&nbsp;</td>";
				            }
				        }
				
				        document.getElementById("topCenterTD").innerHTML = tchtml + vendhtml;
				        
				    	northtdimg ="<img src='"+ urlPrefix + "Image/direction/direction_east_footman_green.png' />";
				        document.getElementById("toptd4").innerHTML = northtdimg;
		        }
			}
		     
			if ((ISectiontype == "2")||(ISectiontype == "7")) {
            	document.getElementById("bottomCenterTD").innerHTML = "<div style='width:180px;height:90px;'>&nbsp;</div>";           
            }else{
            	// South
            	if(ISectiontype == "3"){//3
		           var tbhtml = "<table id=\"bottomtable\" style=\"height:90px;width:180px;\" align=\"center\" cellpadding=\"0\" cellspacing=\"0\" border=\"0\"><tr>";
				        for (var i = 0; i < roadcount; i++) {
				            if (i < 2) {
				                if (i != 0) {
				                    tbhtml = tbhtml
									+ "<td valign=\"top\" style=\"border-right:2px solid yellow;\">&nbsp;</td>";
				                } else {
				                    tbhtml = tbhtml
									+ "<td valign=\"top\" style=\"border-left:none;\">&nbsp;</td>";
				                }
				            } else if (i == 2) {
				            	//if(southchannel.indexOf("1")!=-1){
				            		southtdclick = "onclick=\"SetDirection(this,'S','1');\"";
				            		southtdimg ="<img src='"+ urlPrefix + "Image/direction/direction_south_turn_green.png' />";
				            	//}
				                tbhtml = tbhtml
								+ "<td id='bottomtd1' "+southtdclick+" valign=\"top\" style=\"border-top:2px solid White;\">"
								+ southtdimg+"</td>";
				            } else if (i == 3) {
				            	//if(southchannel.indexOf("2")!=-1){
				            		southtdclick = "onclick=\"SetDirection(this,'S','2');\"";
				            		southtdimg ="<img src='"+ urlPrefix + "Image/direction/direction_south_left_green.png' />";
				            	//}
				                tbhtml = tbhtml
								+ "<td id='bottomtd2' "+southtdclick+" valign=\"top\" style=\"border-top:2px solid White;\">"
								+ southtdimg+"</td>";
				            } else if (i == 5) {
				            	//if(southchannel.indexOf("6")!=-1){
				            		southtdclick = "onclick=\"SetDirection(this,'S','6');\"";
				            		southtdimg ="<img src='"+ urlPrefix + "Image/direction/direction_south_right_green.png' />";
				            	//}
				                tbhtml = tbhtml
								+ "<td id='bottomtd6' "+southtdclick+" valign=\"top\" style=\"border-top:2px solid White;\">"
								+ southtdimg+"</td>";
				            } else if (i == 6) {
				            	//if(southchannel.indexOf("5")!=-1){
				            		southtdclick = "onclick=\"SetDirection(this,'S','5');\"";
				            		southtdimg ="<img src='"+ urlPrefix + "Image/direction/direction_south_non-motorized_green.png' />";
				            	//}
				                tbhtml = tbhtml
								+ "<td id='bottomtd5' "+southtdclick+" valign=\"top\" style=\"border-top:2px solid White;border-right:none;\">"
								+ southtdimg+"</td>";
				            } else {
				            	//if(southchannel.indexOf("3")!=-1){
				            		southtdclick = "onclick=\"SetDirection(this,'S','3');\"";
				            		southtdimg ="";//"<img src='"+ urlPrefix + "Image/direction/direction_south_straight_green.png' />";
				            	//}
				                tbhtml = tbhtml
								+ "<td id='bottomtd3' "+southtdclick+" valign=\"top\" style=\"border-top:2px solid White;\">"
								+ southtdimg+"</td>";
				            }
				        }
				
				        document.getElementById("bottomCenterTD").innerHTML = tbhtml + vendhtml;
						
						southtdimg ="<img src='"+ urlPrefix + "Image/direction/direction_east_footman_green.png' />";
				        document.getElementById("bottomtd4").innerHTML = southtdimg;
		       
		       }//3
		       if(ISectiontype == "4"){//4
		           var tbhtml = "<table id=\"bottomtable\" style=\"height:90px;width:180px;\" align=\"center\" cellpadding=\"0\" cellspacing=\"0\" border=\"0\"><tr>";
				        for (var i = 0; i < roadcount; i++) {
				            if (i < 2) {
				                if (i != 0) {
				                    tbhtml = tbhtml
									+ "<td valign=\"top\" style=\"border-right:2px solid yellow;\">&nbsp;</td>";
				                } else {
				                    tbhtml = tbhtml
									+ "<td valign=\"top\" style=\"border-left:none;\">&nbsp;</td>";
				                }
				            } else if (i == 2) {
				            	//if(southchannel.indexOf("1")!=-1){
				            		southtdclick = "onclick=\"SetDirection(this,'S','1');\"";
				            		southtdimg ="<img src='"+ urlPrefix + "Image/direction/direction_south_turn_green.png' />";
				            	//}
				                tbhtml = tbhtml
								+ "<td id='bottomtd1' "+southtdclick+" valign=\"top\" style=\"border-top:2px solid White;\">"
								+ southtdimg+"</td>";
				            } else if (i == 3) {
				            	//if(southchannel.indexOf("2")!=-1){
				            		southtdclick = "onclick=\"SetDirection(this,'S','2');\"";
				            		southtdimg ="<img src='"+ urlPrefix + "Image/direction/direction_south_left_green.png' />";
				            	//}
				                tbhtml = tbhtml
								+ "<td id='bottomtd2' "+southtdclick+" valign=\"top\" style=\"border-top:2px solid White;\">"
								+ southtdimg+"</td>";
				            } else if (i == 5) {
				            	//if(southchannel.indexOf("6")!=-1){
				            		southtdclick = "onclick=\"SetDirection(this,'S','6');\"";
				            		southtdimg ="";//"<img src='"+ urlPrefix + "Image/direction/direction_south_right_green.png' />";
				            	//}
				                tbhtml = tbhtml
								+ "<td id='bottomtd6' "+southtdclick+" valign=\"top\" style=\"border-top:2px solid White;\">"
								+ southtdimg+"</td>";
				            } else if (i == 6) {
				            	//if(southchannel.indexOf("5")!=-1){
				            		southtdclick = "onclick=\"SetDirection(this,'S','5');\"";
				            		southtdimg ="<img src='"+ urlPrefix + "Image/direction/direction_south_non-motorized_green.png' />";
				            	//}
				                tbhtml = tbhtml
								+ "<td id='bottomtd5' "+southtdclick+" valign=\"top\" style=\"border-top:2px solid White;border-right:none;\">"
								+ southtdimg+"</td>";
				            } else {
				            	//if(southchannel.indexOf("3")!=-1){
				            		southtdclick = "onclick=\"SetDirection(this,'S','3');\"";
				            		southtdimg ="<img src='"+ urlPrefix + "Image/direction/direction_south_straight_green.png' />";
				            	//}
				                tbhtml = tbhtml
								+ "<td id='bottomtd3' "+southtdclick+" valign=\"top\" style=\"border-top:2px solid White;\">"
								+ southtdimg+"</td>";
				            }
				        }
				
				        document.getElementById("bottomCenterTD").innerHTML = tbhtml + vendhtml;
						
						southtdimg ="<img src='"+ urlPrefix + "Image/direction/direction_east_footman_green.png' />";
				        document.getElementById("bottomtd4").innerHTML = southtdimg;
		       
		       }//4
		       if(ISectiontype == "5"){//5
		           var tbhtml = "<table id=\"bottomtable\" style=\"height:90px;width:180px;\" align=\"center\" cellpadding=\"0\" cellspacing=\"0\" border=\"0\"><tr>";
				        for (var i = 0; i < roadcount; i++) {
				            if (i < 2) {
				                if (i != 0) {
				                    tbhtml = tbhtml
									+ "<td valign=\"top\" style=\"border-right:2px solid yellow;\">&nbsp;</td>";
				                } else {
				                    tbhtml = tbhtml
									+ "<td valign=\"top\" style=\"border-left:none;\">&nbsp;</td>";
				                }
				            } else if (i == 2) {
				            	//if(southchannel.indexOf("1")!=-1){
				            		southtdclick = "onclick=\"SetDirection(this,'S','1');\"";
				            		southtdimg ="<img src='"+ urlPrefix + "Image/direction/direction_south_turn_green.png' />";
				            	//}
				                tbhtml = tbhtml
								+ "<td id='bottomtd1' "+southtdclick+" valign=\"top\" style=\"border-top:2px solid White;\">"
								+ southtdimg+"</td>";
				            } else if (i == 3) {
				            	//if(southchannel.indexOf("2")!=-1){
				            		southtdclick = "onclick=\"SetDirection(this,'S','2');\"";
				            		southtdimg ="";//"<img src='"+ urlPrefix + "Image/direction/direction_south_left_green.png' />";
				            	//}
				                tbhtml = tbhtml
								+ "<td id='bottomtd2' "+southtdclick+" valign=\"top\" style=\"border-top:2px solid White;\">"
								+ southtdimg+"</td>";
				            } else if (i == 5) {
				            	//if(southchannel.indexOf("6")!=-1){
				            		southtdclick = "onclick=\"SetDirection(this,'S','6');\"";
				            		southtdimg ="<img src='"+ urlPrefix + "Image/direction/direction_south_right_green.png' />";
				            	//}
				                tbhtml = tbhtml
								+ "<td id='bottomtd6' "+southtdclick+" valign=\"top\" style=\"border-top:2px solid White;\">"
								+ southtdimg+"</td>";
				            } else if (i == 6) {
				            	//if(southchannel.indexOf("5")!=-1){
				            		southtdclick = "onclick=\"SetDirection(this,'S','5');\"";
				            		southtdimg ="<img src='"+ urlPrefix + "Image/direction/direction_south_non-motorized_green.png' />";
				            	//}
				                tbhtml = tbhtml
								+ "<td id='bottomtd5' "+southtdclick+" valign=\"top\" style=\"border-top:2px solid White;border-right:none;\">"
								+ southtdimg+"</td>";
				            } else {
				            	//if(southchannel.indexOf("3")!=-1){
				            		southtdclick = "onclick=\"SetDirection(this,'S','3');\"";
				            		southtdimg ="<img src='"+ urlPrefix + "Image/direction/direction_south_straight_green.png' />";
				            	//}
				                tbhtml = tbhtml
								+ "<td id='bottomtd3' "+southtdclick+" valign=\"top\" style=\"border-top:2px solid White;\">"
								+ southtdimg+"</td>";
				            }
				        }
				
				        document.getElementById("bottomCenterTD").innerHTML = tbhtml + vendhtml;
						
						southtdimg ="<img src='"+ urlPrefix + "Image/direction/direction_east_footman_green.png' />";
				        document.getElementById("bottomtd4").innerHTML = southtdimg;
		       
		       }//5
		       if(ISectiontype == "6"){//6
		          var tbhtml = "<table id=\"bottomtable\" style=\"height:90px;width:180px;\" align=\"center\" cellpadding=\"0\" cellspacing=\"0\" border=\"0\"><tr>";
				        for (var i = 0; i < roadcount; i++) {
				            if (i < 2) {
				                if (i != 0) {
				                    tbhtml = tbhtml
									+ "<td valign=\"top\" style=\"border-right:2px solid yellow;\">&nbsp;</td>";
				                } else {
				                    tbhtml = tbhtml
									+ "<td valign=\"top\" style=\"border-left:none;\">&nbsp;</td>";
				                }
				            } else if (i == 2) {
				            	//if(southchannel.indexOf("1")!=-1){
				            		southtdclick = "onclick=\"SetDirection(this,'S','1');\"";
				            		southtdimg ="";//"<img src='"+ urlPrefix + "Image/direction/direction_south_turn_green.png' />";
				            	//}
				                tbhtml = tbhtml
								+ "<td id='bottomtd1' "+southtdclick+" valign=\"top\" style=\"border-top:2px solid White;\">"
								+ southtdimg+"</td>";
				            } else if (i == 3) {
				            	//if(southchannel.indexOf("2")!=-1){
				            		southtdclick = "onclick=\"SetDirection(this,'S','2');\"";
				            		southtdimg ="";//"<img src='"+ urlPrefix + "Image/direction/direction_south_left_green.png' />";
				            	//}
				                tbhtml = tbhtml
								+ "<td id='bottomtd2' "+southtdclick+" valign=\"top\" style=\"border-top:2px solid White;\">"
								+ southtdimg+"</td>";
				            } else if (i == 5) {
				            	//if(southchannel.indexOf("6")!=-1){
				            		southtdclick = "onclick=\"SetDirection(this,'S','6');\"";
				            		southtdimg ="";//"<img src='"+ urlPrefix + "Image/direction/direction_south_right_green.png' />";
				            	//}
				                tbhtml = tbhtml
								+ "<td id='bottomtd6' "+southtdclick+" valign=\"top\" style=\"border-top:2px solid White;\">"
								+ southtdimg+"</td>";
				            } else if (i == 6) {
				            	//if(southchannel.indexOf("5")!=-1){
				            		southtdclick = "onclick=\"SetDirection(this,'S','5');\"";
				            		southtdimg ="";//"<img src='"+ urlPrefix + "Image/direction/direction_south_non-motorized_green.png' />";
				            	//}
				                tbhtml = tbhtml
								+ "<td id='bottomtd5' "+southtdclick+" valign=\"top\" style=\"border-top:2px solid White;border-right:none;\">"
								+ southtdimg+"</td>";
				            } else {
				            	//if(southchannel.indexOf("3")!=-1){
				            		southtdclick = "onclick=\"SetDirection(this,'S','3');\"";
				            		southtdimg ="<img src='"+ urlPrefix + "Image/direction/direction_south_straight_green.png' />";
				            	//}
				                tbhtml = tbhtml
								+ "<td id='bottomtd3' "+southtdclick+" valign=\"top\" style=\"border-top:2px solid White;\">"
								+ southtdimg+"</td>";
				            }
				        }
				
				        document.getElementById("bottomCenterTD").innerHTML = tbhtml + vendhtml;
						
						southtdimg ="<img src='"+ urlPrefix + "Image/direction/direction_east_footman_green.png' />";
				        document.getElementById("bottomtd4").innerHTML = southtdimg;
		       
		       }//6
            	
		        
		    }
		    
			if ((ISectiontype == "5")||(ISectiontype == "6")) {
            	document.getElementById("centerLeftTD").innerHTML = "<div style='width:90px;height:180px;'>&nbsp;</div>";             
            }else{
            	// West
            	if(ISectiontype == "2"){//2
		          var clhtml = "<table id=\"lefttable\" style=\"width:90px;height:180px;\" cellpadding=\"0\" cellspacing=\"0\" border=\"0\">";
		        for (var i = 0; i < roadcount; i++) {
		            if (i < 2) {
		                if (i != 0) {
		                    clhtml = clhtml
							+ "<tr><td align=\"right\" style=\"border-bottom:2px solid yellow;\">&nbsp;</td></tr>";
		                } else {
		                    clhtml = clhtml
							+ "<tr><td align=\"right\" style=\"border-top:none;\">&nbsp;</td></tr>";
		                }
		            } else if (i == 2) {
		            	//if(westchannel.indexOf("1")!=-1){
		            		westtdclick = "onclick=\"SetDirection(this,'W','1');\"";
		            		westtdimg ="<img src='"+ urlPrefix + "Image/direction/direction_west_turn_green.png' />";
		            	//}
		                clhtml = clhtml
						+ "<tr><td id='lefttd1' "+westtdclick+" align=\"right\" style=\"border-right:2px solid White;\">"
						+ westtdimg+"</td></tr>";
		            } else if (i == 3) {
		            	//if(westchannel.indexOf("2")!=-1){
		            		westtdclick = "onclick=\"SetDirection(this,'W','2');\"";
		            		westtdimg ="<img src='"+ urlPrefix + "Image/direction/direction_west_left_green.png' />";
		            	//}
		                clhtml = clhtml
						+ "<tr><td id='lefttd2' "+westtdclick+" align=\"right\" style=\"border-right:2px solid White;\">"
						+ westtdimg+"</td></tr>";
		            } else if (i == 5) {
		            	//if(westchannel.indexOf("6")!=-1){
		            		westtdclick = "onclick=\"SetDirection(this,'W','6');\"";
		            		westtdimg ="";//"<img src='"+ urlPrefix + "Image/direction/direction_west_right_green.png' />";
		            	//}
		                clhtml = clhtml
						+ "<tr><td id='lefttd6' "+westtdclick+" align=\"right\" style=\"border-right:2px solid White;\">"
						+ westtdimg+"</td></tr>";
		            } else if (i == 6) {
		            	//if(westchannel.indexOf("5")!=-1){
		            		westtdclick = "onclick=\"SetDirection(this,'W','5');\"";
		            		westtdimg ="<img src='"+ urlPrefix + "Image/direction/direction_west_non-motorized_green.png' />";
		            	//}
		                clhtml = clhtml
						+ "<tr><td id='lefttd5' "+westtdclick+" align=\"right\" style=\"border-right:2px solid White;border-bottom:none;\">"
						+ westtdimg+"</td></tr>";
		            } else {
		            	//if(westchannel.indexOf("3")!=-1){
		            		westtdclick = "onclick=\"SetDirection(this,'W','3');\"";
		            		westtdimg ="<img src='"+ urlPrefix + "Image/direction/direction_west_straight_green.png' />";
		            	//}
		                clhtml = clhtml
						+ "<tr><td id='lefttd3' "+westtdclick+" align=\"right\" style=\"border-right:2px solid White;\">"
						+ westtdimg+"</td></tr>";
		            }
		        }
		        
		        document.getElementById("centerLeftTD").innerHTML = clhtml + aendhtml;
		
		    	
				westtdimg ="<img src='"+ urlPrefix + "Image/direction/direction_south_footman_green.png' />";
		        document.getElementById("lefttd4").innerHTML = westtdimg;
		       
		       }//2
		       if(ISectiontype == "3"){//3
		          var clhtml = "<table id=\"lefttable\" style=\"width:90px;height:180px;\" cellpadding=\"0\" cellspacing=\"0\" border=\"0\">";
		        for (var i = 0; i < roadcount; i++) {
		            if (i < 2) {
		                if (i != 0) {
		                    clhtml = clhtml
							+ "<tr><td align=\"right\" style=\"border-bottom:2px solid yellow;\">&nbsp;</td></tr>";
		                } else {
		                    clhtml = clhtml
							+ "<tr><td align=\"right\" style=\"border-top:none;\">&nbsp;</td></tr>";
		                }
		            } else if (i == 2) {
		            	//if(westchannel.indexOf("1")!=-1){
		            		westtdclick = "onclick=\"SetDirection(this,'W','1');\"";
		            		westtdimg ="<img src='"+ urlPrefix + "Image/direction/direction_west_turn_green.png' />";
		            	//}
		                clhtml = clhtml
						+ "<tr><td id='lefttd1' "+westtdclick+" align=\"right\" style=\"border-right:2px solid White;\">"
						+ westtdimg+"</td></tr>";
		            } else if (i == 3) {
		            	//if(westchannel.indexOf("2")!=-1){
		            		westtdclick = "onclick=\"SetDirection(this,'W','2');\"";
		            		westtdimg ="";//"<img src='"+ urlPrefix + "Image/direction/direction_west_left_green.png' />";
		            	//}
		                clhtml = clhtml
						+ "<tr><td id='lefttd2' "+westtdclick+" align=\"right\" style=\"border-right:2px solid White;\">"
						+ westtdimg+"</td></tr>";
		            } else if (i == 5) {
		            	//if(westchannel.indexOf("6")!=-1){
		            		westtdclick = "onclick=\"SetDirection(this,'W','6');\"";
		            		westtdimg ="<img src='"+ urlPrefix + "Image/direction/direction_west_right_green.png' />";
		            	//}
		                clhtml = clhtml
						+ "<tr><td id='lefttd6' "+westtdclick+" align=\"right\" style=\"border-right:2px solid White;\">"
						+ westtdimg+"</td></tr>";
		            } else if (i == 6) {
		            	//if(westchannel.indexOf("5")!=-1){
		            		westtdclick = "onclick=\"SetDirection(this,'W','5');\"";
		            		westtdimg ="<img src='"+ urlPrefix + "Image/direction/direction_west_non-motorized_green.png' />";
		            	//}
		                clhtml = clhtml
						+ "<tr><td id='lefttd5' "+westtdclick+" align=\"right\" style=\"border-right:2px solid White;border-bottom:none;\">"
						+ westtdimg+"</td></tr>";
		            } else {
		            	//if(westchannel.indexOf("3")!=-1){
		            		westtdclick = "onclick=\"SetDirection(this,'W','3');\"";
		            		westtdimg ="<img src='"+ urlPrefix + "Image/direction/direction_west_straight_green.png' />";
		            	//}
		                clhtml = clhtml
						+ "<tr><td id='lefttd3' "+westtdclick+" align=\"right\" style=\"border-right:2px solid White;\">"
						+ westtdimg+"</td></tr>";
		            }
		        }
		        
		        document.getElementById("centerLeftTD").innerHTML = clhtml + aendhtml;
		
		    	
				westtdimg ="<img src='"+ urlPrefix + "Image/direction/direction_south_footman_green.png' />";
		        document.getElementById("lefttd4").innerHTML = westtdimg;
		       
		       }//3
		       if(ISectiontype == "4"){//4
		          var clhtml = "<table id=\"lefttable\" style=\"width:90px;height:180px;\" cellpadding=\"0\" cellspacing=\"0\" border=\"0\">";
		        for (var i = 0; i < roadcount; i++) {
		            if (i < 2) {
		                if (i != 0) {
		                    clhtml = clhtml
							+ "<tr><td align=\"right\" style=\"border-bottom:2px solid yellow;\">&nbsp;</td></tr>";
		                } else {
		                    clhtml = clhtml
							+ "<tr><td align=\"right\" style=\"border-top:none;\">&nbsp;</td></tr>";
		                }
		            } else if (i == 2) {
		            	//if(westchannel.indexOf("1")!=-1){
		            		westtdclick = "onclick=\"SetDirection(this,'W','1');\"";
		            		westtdimg ="<img src='"+ urlPrefix + "Image/direction/direction_west_turn_green.png' />";
		            	//}
		                clhtml = clhtml
						+ "<tr><td id='lefttd1' "+westtdclick+" align=\"right\" style=\"border-right:2px solid White;\">"
						+ westtdimg+"</td></tr>";
		            } else if (i == 3) {
		            	//if(westchannel.indexOf("2")!=-1){
		            		westtdclick = "onclick=\"SetDirection(this,'W','2');\"";
		            		westtdimg ="<img src='"+ urlPrefix + "Image/direction/direction_west_left_green.png' />";
		            	//}
		                clhtml = clhtml
						+ "<tr><td id='lefttd2' "+westtdclick+" align=\"right\" style=\"border-right:2px solid White;\">"
						+ westtdimg+"</td></tr>";
		            } else if (i == 5) {
		            	//if(westchannel.indexOf("6")!=-1){
		            		westtdclick = "onclick=\"SetDirection(this,'W','6');\"";
		            		westtdimg ="<img src='"+ urlPrefix + "Image/direction/direction_west_right_green.png' />";
		            	//}
		                clhtml = clhtml
						+ "<tr><td id='lefttd6' "+westtdclick+" align=\"right\" style=\"border-right:2px solid White;\">"
						+ westtdimg+"</td></tr>";
		            } else if (i == 6) {
		            	//if(westchannel.indexOf("5")!=-1){
		            		westtdclick = "onclick=\"SetDirection(this,'W','5');\"";
		            		westtdimg ="<img src='"+ urlPrefix + "Image/direction/direction_west_non-motorized_green.png' />";
		            	//}
		                clhtml = clhtml
						+ "<tr><td id='lefttd5' "+westtdclick+" align=\"right\" style=\"border-right:2px solid White;border-bottom:none;\">"
						+ westtdimg+"</td></tr>";
		            } else {
		            	//if(westchannel.indexOf("3")!=-1){
		            		westtdclick = "onclick=\"SetDirection(this,'W','3');\"";
		            		westtdimg ="";//"<img src='"+ urlPrefix + "Image/direction/direction_west_straight_green.png' />";
		            	//}
		                clhtml = clhtml
						+ "<tr><td id='lefttd3' "+westtdclick+" align=\"right\" style=\"border-right:2px solid White;\">"
						+ westtdimg+"</td></tr>";
		            }
		        }
		        
		        document.getElementById("centerLeftTD").innerHTML = clhtml + aendhtml;
		
		    	
				westtdimg ="<img src='"+ urlPrefix + "Image/direction/direction_south_footman_green.png' />";
		        document.getElementById("lefttd4").innerHTML = westtdimg;
		       
		       }//4
		       if(ISectiontype == "7"){//7
		          var clhtml = "<table id=\"lefttable\" style=\"width:90px;height:180px;\" cellpadding=\"0\" cellspacing=\"0\" border=\"0\">";
		        for (var i = 0; i < roadcount; i++) {
		            if (i < 2) {
		                if (i != 0) {
		                    clhtml = clhtml
							+ "<tr><td align=\"right\" style=\"border-bottom:2px solid yellow;\">&nbsp;</td></tr>";
		                } else {
		                    clhtml = clhtml
							+ "<tr><td align=\"right\" style=\"border-top:none;\">&nbsp;</td></tr>";
		                }
		            } else if (i == 2) {
		            	//if(westchannel.indexOf("1")!=-1){
		            		westtdclick = "onclick=\"SetDirection(this,'W','1');\"";
		            		westtdimg ="";//"<img src='"+ urlPrefix + "Image/direction/direction_west_turn_green.png' />";
		            	//}
		                clhtml = clhtml
						+ "<tr><td id='lefttd1' "+westtdclick+" align=\"right\" style=\"border-right:2px solid White;\">"
						+ westtdimg+"</td></tr>";
		            } else if (i == 3) {
		            	//if(westchannel.indexOf("2")!=-1){
		            		westtdclick = "onclick=\"SetDirection(this,'W','2');\"";
		            		westtdimg ="";//"<img src='"+ urlPrefix + "Image/direction/direction_west_left_green.png' />";
		            	//}
		                clhtml = clhtml
						+ "<tr><td id='lefttd2' "+westtdclick+" align=\"right\" style=\"border-right:2px solid White;\">"
						+ westtdimg+"</td></tr>";
		            } else if (i == 5) {
		            	//if(westchannel.indexOf("6")!=-1){
		            		westtdclick = "onclick=\"SetDirection(this,'W','6');\"";
		            		westtdimg ="";//"<img src='"+ urlPrefix + "Image/direction/direction_west_right_green.png' />";
		            	//}
		                clhtml = clhtml
						+ "<tr><td id='lefttd6' "+westtdclick+" align=\"right\" style=\"border-right:2px solid White;\">"
						+ westtdimg+"</td></tr>";
		            } else if (i == 6) {
		            	//if(westchannel.indexOf("5")!=-1){
		            		westtdclick = "onclick=\"SetDirection(this,'W','5');\"";
		            		westtdimg ="";//"<img src='"+ urlPrefix + "Image/direction/direction_west_non-motorized_green.png' />";
		            	//}
		                clhtml = clhtml
						+ "<tr><td id='lefttd5' "+westtdclick+" align=\"right\" style=\"border-right:2px solid White;border-bottom:none;\">"
						+ westtdimg+"</td></tr>";
		            } else {
		            	//if(westchannel.indexOf("3")!=-1){
		            		westtdclick = "onclick=\"SetDirection(this,'W','3');\"";
		            		westtdimg ="<img src='"+ urlPrefix + "Image/direction/direction_west_straight_green.png' />";
		            	//}
		                clhtml = clhtml
						+ "<tr><td id='lefttd3' "+westtdclick+" align=\"right\" style=\"border-right:2px solid White;\">"
						+ westtdimg+"</td></tr>";
		            }
		        }
		        
		        document.getElementById("centerLeftTD").innerHTML = clhtml + aendhtml;
		
		    	
				westtdimg ="<img src='"+ urlPrefix + "Image/direction/direction_south_footman_green.png' />";
		        document.getElementById("lefttd4").innerHTML = westtdimg;
		       
		       }//7
		        
		        
		   } 
		   
			if ((ISectiontype == "4")||(ISectiontype == "6")) {
            	document.getElementById("centerRightTD").innerHTML = "<div style='width:90px;height:180px;'>&nbsp;</div>";
            }else{
            	// East
		        if(ISectiontype == "2")//2
		        {
				        var crhtml = "<table id=\"righttable\" style=\"width:90px;height:180px;\" cellpadding=\"0\" cellspacing=\"0\" border=\"0\">";
				        for (var i = 0; i < roadcount; i++) {
				            if (i <= roadcount - 3) {
				                if (i == roadcount - 3) {
				                	//if(eastchannel.indexOf("1")!=-1){
				                		easttdclick = "onclick=\"SetDirection(this,'E','1');\"";
				                		easttdimg ="<img src='"+ urlPrefix + "Image/direction/direction_east_turn_green.png' />";
				                	//}
				                    crhtml = crhtml
									+ "<tr><td id='righttd1' "+easttdclick+" align=\"left\" style=\"border-bottom:2px solid yellow;border-left:2px solid White;\">"
									+ easttdimg+"</td></tr>";
				                } else if (i == 0) {
				                	//if(eastchannel.indexOf("5")!=-1){
				                		easttdclick = "onclick=\"SetDirection(this,'E','5');\"";
				                		easttdimg ="<img src='"+ urlPrefix + "Image/direction/direction_east_non-motorized_green.png' />";
				                	//}
				                    crhtml = crhtml
									+ "<tr><td id='righttd5' "+easttdclick+" align=\"left\" style=\"border-left:2px solid White;border-top:none;\">"
									+ easttdimg+"</td></tr>";
				                } else if (i == 1) {
				                	//if(eastchannel.indexOf("6")!=-1){
				                		easttdclick = "onclick=\"SetDirection(this,'E','6');\"";
				                		easttdimg ="<img src='"+ urlPrefix + "Image/direction/direction_east_right_green.png' />";
				                	//}
				                    crhtml = crhtml
									+ "<tr><td id='righttd6' "+easttdclick+" align=\"left\" style=\"border-left:2px solid White;\">"
									+ easttdimg+"</td></tr>";
				                } else if (i == 3) {
				                	//if(eastchannel.indexOf("2")!=-1){
				                		easttdclick = "onclick=\"SetDirection(this,'E','2');\"";
				                		easttdimg ="";//"<img src='"+ urlPrefix + "Image/direction/direction_east_left_green.png' />";
				                	//}
				                    crhtml = crhtml
									+ "<tr><td id='righttd2' "+easttdclick+" align=\"left\" style=\"border-left:2px solid White;\">"
									+ easttdimg +"</td></tr>";
				                } else {
				                	//if(eastchannel.indexOf("3")!=-1){
				                		easttdclick = "onclick=\"SetDirection(this,'E','3');\"";
				                		easttdimg ="<img src='"+ urlPrefix + "Image/direction/direction_east_straight_green.png' />";
				                	//}
				                    crhtml = crhtml
									+ "<tr><td id='righttd3' "+easttdclick+" align=\"left\" style=\"border-left:2px solid White;\">"
									+ easttdimg+"</td></tr>";
				                }
				            } else {
				                crhtml = crhtml
								+ "<tr><td align=\"left\" style=\"border-bottom:none;\">&nbsp;</td></tr>";
				            }
				        }
				       	
				        document.getElementById("centerRightTD").innerHTML = crhtml + aendhtml;
						
						
				    	easttdimg ="<img src='"+ urlPrefix + "Image/direction/direction_south_footman_green.png' />";
				        document.getElementById("righttd4").innerHTML = easttdimg;
		        }//2
		        if(ISectiontype == "3")//3
		        {
				        var crhtml = "<table id=\"righttable\" style=\"width:90px;height:180px;\" cellpadding=\"0\" cellspacing=\"0\" border=\"0\">";
				        for (var i = 0; i < roadcount; i++) {
				            if (i <= roadcount - 3) {
				                if (i == roadcount - 3) {
				                	//if(eastchannel.indexOf("1")!=-1){
				                		easttdclick = "onclick=\"SetDirection(this,'E','1');\"";
				                		easttdimg ="<img src='"+ urlPrefix + "Image/direction/direction_east_turn_green.png' />";
				                	//}
				                    crhtml = crhtml
									+ "<tr><td id='righttd1' "+easttdclick+" align=\"left\" style=\"border-bottom:2px solid yellow;border-left:2px solid White;\">"
									+ easttdimg+"</td></tr>";
				                } else if (i == 0) {
				                	//if(eastchannel.indexOf("5")!=-1){
				                		easttdclick = "onclick=\"SetDirection(this,'E','5');\"";
				                		easttdimg ="<img src='"+ urlPrefix + "Image/direction/direction_east_non-motorized_green.png' />";
				                	//}
				                    crhtml = crhtml
									+ "<tr><td id='righttd5' "+easttdclick+" align=\"left\" style=\"border-left:2px solid White;border-top:none;\">"
									+ easttdimg+"</td></tr>";
				                } else if (i == 1) {
				                	//if(eastchannel.indexOf("6")!=-1){
				                		easttdclick = "onclick=\"SetDirection(this,'E','6');\"";
				                		easttdimg ="";//"<img src='"+ urlPrefix + "Image/direction/direction_east_right_green.png' />";
				                	//}
				                    crhtml = crhtml
									+ "<tr><td id='righttd6' "+easttdclick+" align=\"left\" style=\"border-left:2px solid White;\">"
									+ easttdimg+"</td></tr>";
				                } else if (i == 3) {
				                	//if(eastchannel.indexOf("2")!=-1){
				                		easttdclick = "onclick=\"SetDirection(this,'E','2');\"";
				                		easttdimg ="<img src='"+ urlPrefix + "Image/direction/direction_east_left_green.png' />";
				                	//}
				                    crhtml = crhtml
									+ "<tr><td id='righttd2' "+easttdclick+" align=\"left\" style=\"border-left:2px solid White;\">"
									+ easttdimg +"</td></tr>";
				                } else {
				                	//if(eastchannel.indexOf("3")!=-1){
				                		easttdclick = "onclick=\"SetDirection(this,'E','3');\"";
				                		easttdimg ="<img src='"+ urlPrefix + "Image/direction/direction_east_straight_green.png' />";
				                	//}
				                    crhtml = crhtml
									+ "<tr><td id='righttd3' "+easttdclick+" align=\"left\" style=\"border-left:2px solid White;\">"
									+ easttdimg+"</td></tr>";
				                }
				            } else {
				                crhtml = crhtml
								+ "<tr><td align=\"left\" style=\"border-bottom:none;\">&nbsp;</td></tr>";
				            }
				        }
				       	
				        document.getElementById("centerRightTD").innerHTML = crhtml + aendhtml;
						
						
				    	easttdimg ="<img src='"+ urlPrefix + "Image/direction/direction_south_footman_green.png' />";
				        document.getElementById("righttd4").innerHTML = easttdimg;
		        }//3
		        if(ISectiontype == "5")//5
		        {
				        var crhtml = "<table id=\"righttable\" style=\"width:90px;height:180px;\" cellpadding=\"0\" cellspacing=\"0\" border=\"0\">";
				        for (var i = 0; i < roadcount; i++) {
				            if (i <= roadcount - 3) {
				                if (i == roadcount - 3) {
				                	//if(eastchannel.indexOf("1")!=-1){
				                		easttdclick = "onclick=\"SetDirection(this,'E','1');\"";
				                		easttdimg ="<img src='"+ urlPrefix + "Image/direction/direction_east_turn_green.png' />";
				                	//}
				                    crhtml = crhtml
									+ "<tr><td id='righttd1' "+easttdclick+" align=\"left\" style=\"border-bottom:2px solid yellow;border-left:2px solid White;\">"
									+ easttdimg+"</td></tr>";
				                } else if (i == 0) {
				                	//if(eastchannel.indexOf("5")!=-1){
				                		easttdclick = "onclick=\"SetDirection(this,'E','5');\"";
				                		easttdimg ="<img src='"+ urlPrefix + "Image/direction/direction_east_non-motorized_green.png' />";
				                	//}
				                    crhtml = crhtml
									+ "<tr><td id='righttd5' "+easttdclick+" align=\"left\" style=\"border-left:2px solid White;border-top:none;\">"
									+ easttdimg+"</td></tr>";
				                } else if (i == 1) {
				                	//if(eastchannel.indexOf("6")!=-1){
				                		easttdclick = "onclick=\"SetDirection(this,'E','6');\"";
				                		easttdimg ="<img src='"+ urlPrefix + "Image/direction/direction_east_right_green.png' />";
				                	//}
				                    crhtml = crhtml
									+ "<tr><td id='righttd6' "+easttdclick+" align=\"left\" style=\"border-left:2px solid White;\">"
									+ easttdimg+"</td></tr>";
				                } else if (i == 3) {
				                	//if(eastchannel.indexOf("2")!=-1){
				                		easttdclick = "onclick=\"SetDirection(this,'E','2');\"";
				                		easttdimg ="<img src='"+ urlPrefix + "Image/direction/direction_east_left_green.png' />";
				                	//}
				                    crhtml = crhtml
									+ "<tr><td id='righttd2' "+easttdclick+" align=\"left\" style=\"border-left:2px solid White;\">"
									+ easttdimg +"</td></tr>";
				                } else {
				                	//if(eastchannel.indexOf("3")!=-1){
				                		easttdclick = "onclick=\"SetDirection(this,'E','3');\"";
				                		easttdimg ="";//"<img src='"+ urlPrefix + "Image/direction/direction_east_straight_green.png' />";
				                	//}
				                    crhtml = crhtml
									+ "<tr><td id='righttd3' "+easttdclick+" align=\"left\" style=\"border-left:2px solid White;\">"
									+ easttdimg+"</td></tr>";
				                }
				            } else {
				                crhtml = crhtml
								+ "<tr><td align=\"left\" style=\"border-bottom:none;\">&nbsp;</td></tr>";
				            }
				        }
				       	
				        document.getElementById("centerRightTD").innerHTML = crhtml + aendhtml;
						
						
				    	easttdimg ="<img src='"+ urlPrefix + "Image/direction/direction_south_footman_green.png' />";
				        document.getElementById("righttd4").innerHTML = easttdimg;
		        }//5
		        if(ISectiontype == "7")//7
		        {
				        var crhtml = "<table id=\"righttable\" style=\"width:90px;height:180px;\" cellpadding=\"0\" cellspacing=\"0\" border=\"0\">";
				        for (var i = 0; i < roadcount; i++) {
				            if (i <= roadcount - 3) {
				                if (i == roadcount - 3) {
				                	//if(eastchannel.indexOf("1")!=-1){
				                		easttdclick = "onclick=\"SetDirection(this,'E','1');\"";
				                		easttdimg ="";//"<img src='"+ urlPrefix + "Image/direction/direction_east_turn_green.png' />";
				                	//}
				                    crhtml = crhtml
									+ "<tr><td id='righttd1' "+easttdclick+" align=\"left\" style=\"border-bottom:2px solid yellow;border-left:2px solid White;\">"
									+ easttdimg+"</td></tr>";
				                } else if (i == 0) {
				                	//if(eastchannel.indexOf("5")!=-1){
				                		easttdclick = "onclick=\"SetDirection(this,'E','5');\"";
				                		easttdimg ="";//"<img src='"+ urlPrefix + "Image/direction/direction_east_non-motorized_green.png' />";
				                	//}
				                    crhtml = crhtml
									+ "<tr><td id='righttd5' "+easttdclick+" align=\"left\" style=\"border-left:2px solid White;border-top:none;\">"
									+ easttdimg+"</td></tr>";
				                } else if (i == 1) {
				                	//if(eastchannel.indexOf("6")!=-1){
				                		easttdclick = "onclick=\"SetDirection(this,'E','6');\"";
				                		easttdimg ="";//"<img src='"+ urlPrefix + "Image/direction/direction_east_right_green.png' />";
				                	//}
				                    crhtml = crhtml
									+ "<tr><td id='righttd6' "+easttdclick+" align=\"left\" style=\"border-left:2px solid White;\">"
									+ easttdimg+"</td></tr>";
				                } else if (i == 3) {
				                	//if(eastchannel.indexOf("2")!=-1){
				                		easttdclick = "onclick=\"SetDirection(this,'E','2');\"";
				                		easttdimg ="";//"<img src='"+ urlPrefix + "Image/direction/direction_east_left_green.png' />";
				                	//}
				                    crhtml = crhtml
									+ "<tr><td id='righttd2' "+easttdclick+" align=\"left\" style=\"border-left:2px solid White;\">"
									+ easttdimg +"</td></tr>";
				                } else {
				                	//if(eastchannel.indexOf("3")!=-1){
				                		easttdclick = "onclick=\"SetDirection(this,'E','3');\"";
				                		easttdimg ="<img src='"+ urlPrefix + "Image/direction/direction_east_straight_green.png' />";
				                	//}
				                    crhtml = crhtml
									+ "<tr><td id='righttd3' "+easttdclick+" align=\"left\" style=\"border-left:2px solid White;\">"
									+ easttdimg+"</td></tr>";
				                }
				            } else {
				                crhtml = crhtml
								+ "<tr><td align=\"left\" style=\"border-bottom:none;\">&nbsp;</td></tr>";
				            }
				        }
				       	
				        document.getElementById("centerRightTD").innerHTML = crhtml + aendhtml;
						
						
				    	easttdimg ="<img src='"+ urlPrefix + "Image/direction/direction_south_footman_green.png' />";
				        document.getElementById("righttd4").innerHTML = easttdimg;
		        }//7
			}
		}
		
		function ParseCharacterPic(nlight, elight, slight, wlight){	
			
			var ISectiontype = document.getElementById("shape").value;
			if (ISectiontype!=3&&ISectiontype!=7){//没有北面路口 
				if(nlight.indexOf('1')!=-1){	
					var nphase = "";
					for(var i=0;i<6;i++){				
						var selecttd = "toptd"+(i+1);
						
						document.getElementById(selecttd).style.background = "";
						
						if(nlight[i]=="1"){
							nphase += (i+1)+",";
							
							document.getElementById(selecttd).style.background = "yellow";
						}
					}	
					document.getElementById("NorthPhase").value = nphase;	
				}else{		
					for(var i=0;i<6;i++){				
						var selecttd = "toptd"+(i+1);
						
						document.getElementById(selecttd).style.background = "";						
					}	
					document.getElementById("NorthPhase").value = "";
				}
			}
			if (ISectiontype!=4&&ISectiontype!=6){//没有东面路口
				if(elight.indexOf('1')!=-1){	
					var ephase = "";
					for(var i=0;i<6;i++){
					
						var selecttd = "righttd"+(i+1);
						
						document.getElementById(selecttd).style.background = "";
						
						if(elight[i]=="1"){
							ephase += (i+1)+",";
							
	            			document.getElementById(selecttd).style.background = "yellow";
						}
					}	
					document.getElementById("EastPhase").value = ephase;
				}else{		
					for(var i=0;i<6;i++){				
						var selecttd = "righttd"+(i+1);
						
						document.getElementById(selecttd).style.background = "";
						
					}		
					document.getElementById("EastPhase").value = "";
				}
			}
			if (ISectiontype!=2&&ISectiontype!=7){//没有南面路口
				if(slight.indexOf('1')!=-1){	
					var sphase = "";
					for(var i=0;i<6;i++){
					
						var selecttd = "bottomtd"+(i+1);
						
						document.getElementById(selecttd).style.background = "";
						
						if(slight[i]=="1"){
							sphase += (i+1)+",";
							
							document.getElementById(selecttd).style.background = "yellow";
	            			
						}
					}	
					document.getElementById("SouthPhase").value = sphase;
				}else{	
					for(var i=0;i<6;i++){				
						var selecttd = "bottomtd"+(i+1);
						
						document.getElementById(selecttd).style.background = "";
						
					}			
					document.getElementById("SouthPhase").value = "";
				}
			}
			if (ISectiontype!=5&&ISectiontype!=6){//没有西面路口 
				if(wlight.indexOf('1')!=-1){	
					var wphase = "";
					for(var i=0;i<6;i++){
					
						var selecttd = "lefttd"+(i+1);
						
						document.getElementById(selecttd).style.background = "";
						
						if(wlight[i]=="1"){
							wphase += (i+1)+",";
							
	            			document.getElementById(selecttd).style.background = "yellow";
	            			
						}
					}	
					document.getElementById("WestPhase").value = wphase;
				}else{				
					for(var i=0;i<6;i++){									
						var selecttd = "lefttd"+(i+1);
						
						document.getElementById(selecttd).style.background = "";
						
					}			
					document.getElementById("WestPhase").value = "";
				}
			}
			
			/*var right = document.getElementById("righttd4");
			right.onclick = function (){SetDirection(this,'E','4');}
			var left = document.getElementById("lefttd4");
			left.onclick = function (){SetDirection(this,'W','4');}
			var bottom = document.getElementById("bottomtd4");
			bottom.onclick = function (){SetDirection(this,'S','4');}
			var top = document.getElementById("toptd4");
			top.onclick = function (){SetDirection(this,'N','4');}
			if (ISectiontype==5||ISectiontype==6){
				
				document.getElementById("lefttd4").style.background = "";
				document.getElementById("lefttd4").innerHTML = "";
				document.getElementById("lefttd4").onclick="";
				//alert('左侧');
			}
			if (ISectiontype==3||ISectiontype==7){
				document.getElementById("toptd4").style.background = "";
				document.getElementById("toptd4").innerHTML = "";
				document.getElementById("toptd4").onclick="";
				//alert('上面');
			}
			if (ISectiontype==4||ISectiontype==6){
				document.getElementById("righttd4").style.background = "";
				document.getElementById("righttd4").innerHTML = "";
				document.getElementById("righttd4").onclick="";
				//alert('右侧');
			}
			if (ISectiontype==2||ISectiontype==7){
				document.getElementById("bottomtd4").style.background = "";
				document.getElementById("bottomtd4").innerHTML = "";
				document.getElementById("bottomtd4").onclick="";
				//alert('下面');
			}*/
		}
		
    </script>
</body>
</html>



