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
    <title>检测器设置</title>
    <meta http-equiv="pragma" content="no-cache" />
    <meta http-equiv="cache-control" content="no-cache" />
    <meta http-equiv="expires" content="0" />
    <meta http-equiv="keywords" content="keyword1,keyword2,keyword3" />
    <meta http-equiv="description" content="This is my page" />
      <link rel="stylesheet" href="../../../CSS/stylesheets/css3buttonsedit.css" type="text/css" />
    <link rel="stylesheet" href="../../../CSS/jeasyui.css" type="text/css" />
    <link rel="stylesheet" href="../../../CSS/Common.css" type="text/css" />
    <!-- <script type="text/javascript" src="../../../jeasyui/jquery-1.7.2.min.js"></script>-->
    <script type="text/javascript" src="../../../jeasyui/jquery.easyui.min.js"></script> 
    <script type="text/javascript" src="../../../js/common.js"></script>
    <style type="text/css">
        #OperateArea img
        {
            cursor: pointer;
        }
        #ISTD{
        	border-collapse:collapse;
        }       
    </style>
</head>
<script type="text/javascript">
		var lastIndex=0;
		var SIGID;
		var typedata = [
			{typeid:'0',typename:'未配置'},
			{typeid:'1',typename:'视频'},
		    {typeid:'2',typename:'感应线圈'},
		    {typeid:'3',typename:'地磁线圈'}
		];
		
		
		var featuredata = [
		    {featureid:'1',featurename:'相位请求'},
		    {featureid:'2',featurename:'感应控制'},
		    {featureid:'3',featurename:'采集流量'},
		    {featureid:'4',featurename:'采集排队长度'},
		    {featureid:'5',featurename:'公交优先'},
		    {featureid:'6',featurename:'优先信号'}
		];
		
		var directiondata = [

		    {directionid:'1',directionname:'北入'},
		    {directionid:'2',directionname:'北出'},
		    {directionid:'3',directionname:'东入'},
		    {directionid:'4',directionname:'东出'},
		    {directionid:'5',directionname:'南入'},
		    {directionid:'6',directionname:'南出'},
		    {directionid:'7',directionname:'西入'},
		    {directionid:'8',directionname:'西出'}
		];
		
		function typeFormatter(value){
			for(var i=0; i<typedata.length; i++){
				if (typedata[i].typeid == value) return typedata[i].typename;
			}
			return value;
		}
		
		function featFormatter(value){
			for(var i=0; i<featuredata.length; i++){
				if (featuredata[i].featureid == value) return featuredata[i].featurename;
			}
			return value;
		}
		
		function direFormatter(value){
			for(var i=0; i<directiondata.length; i++){
				if (directiondata[i].directionid == value) return directiondata[i].directionname;
			}
			return value;
		}
		function ableFormatter(value){  
         	var s;
       		if(value=='1')
            {  
				s ='<img src="../../../Image/Enable32.png" height="24px" width="24px" />';
            }
            else
            {
              	s ='<img src="../../../Image/Disable32_1.png" height="24px" width="24px" />';
            }
            return s;
        }
		
		function PaintByList(_dir,_type,_laneno,_itemid){	
		        //alert(_dir + "---"+_type+ "---"+_laneno+ "---"+_itemid);				
	            var tdPrefix = "";	
	    		if((_dir=="1")){	  
	    		 	tdPrefix = "toptdin";
	   			}else if((_dir=="3")){	  
	    		 	tdPrefix = "righttdin";		            
	   			}else if((_dir=="5")){	  
	    		 	tdPrefix = "bottomtdin";		            
	   			}else if((_dir=="7")){	  
	    		 	tdPrefix = "lefttdin";		            
	   			}else if((_dir=="2")){	  
	    		 	tdPrefix = "toptdout";		            
	   			}else if((_dir=="4")){	  
	    		 	tdPrefix = "righttdout";		            
	   			}else if((_dir=="6")){	  
	    		 	tdPrefix = "bottomtdout";		            
	   			}else if((_dir=="8")){	  
	    		 	tdPrefix = "lefttdout";		            
	   			}
	   			
                var typefun ="";
                var imgname = "";
                if(_type=="1"){
                    typefun = "SelectDelVideo(this)";
                    imgname = "videoicon.png";
                    switch(_dir){
			       		case "1": document.getElementById("dirNorth").value = "N";break;
			       		case "3": document.getElementById("dirEast").value = "E";break;
			       		case "5": document.getElementById("dirSouth").value = "S";break;
			       		case "7": document.getElementById("dirWest").value = "W";break;
			       		case "2": document.getElementById("dirNorth").value = "N";break;
			       		case "4": document.getElementById("dirEast").value = "E";break;
			       		case "6": document.getElementById("dirSouth").value = "S";break;
			       		case "8": document.getElementById("dirWest").value = "W";break;
						default:break;			
			       	}
                }else if(_type=="2"){
                    typefun = "SelectDelInduction(this)";
                    imgname = "induction.png";
                }else if(_type=="3"){
                    typefun = "SelectDelGeomagnetic(this)";
                    imgname = "geomagnetic.png";
                }
                   
                var tdid = tdPrefix+(_laneno);
                //alert(tdid);
	   			var tdhtml = $("#"+tdid).html().replace("&nbsp;","");    
	    		var childcount = document.getElementById(tdid).children.length;	
	    		//alert("aaaaa");
	            document.getElementById(tdid).innerHTML = tdhtml + 
	            "<img id='"+tdPrefix+(_laneno) +"_" + childcount +
	            "' onclick='"+typefun+"' name='"+_itemid+
	            "' alt='' src='../../../Image/Detector/"+imgname+"' style='margin:2px;' />";
		}

		$(function () {  		
			SIGID=<%=request.getParameter("SIGID")%>		

			LoadDataByDatabase();

            createtable();
	        var url = 'signaldetector!LoadJsonList.action?SIGID='+SIGID;	        
			var params = {
            	SIGID:SIGID
         	}; 
         	document.getElementById("SIGID").value=SIGID;
			$.post("signaldetector!LoadJsonList.action",params, function(data){ 			
			    document.getElementById("cycle").value = data.cycle;
					
				createtable();
				createtable();
				
			    $('#Detector_tt').datagrid("loadData",data);
			    
			    PainDetector($("#Detector_tt").datagrid("getRows"));
			});
		});		
	  var nroadcountin = 0;
      var nroadcountout = 0;
      var eroadcountin = 0;
      var eroadcountout = 0;
      var sroadcountin = 0;
      var sroadcountout = 0;
      var wroadcountin = 0;
      var wroadcountout = 0;
	    var ISectiontype;
	       
	    var urlPrefix = "../../../";
        function LoadDataByDatabase(){
        	//ClearHtml();
        	var params = {crossid:$("#crossid").val()}; 
		    $.post("cross!GetLaneNum.action",params,function(data){  
		    	        	
	            ISectiontype = data.shap;
	        //alert(ISectiontype);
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
	            
	            /*if((nroadcountin==0)&&(nroadcountout==0)){
	            	$("#NorthTD").html("");
	            	$("#toptd4").html("");
	            }
	            if((eroadcountin==0)&&(eroadcountout==0)){
	            	$("#EastTD").html("");
	            	$("#righttd4").html("");
	            }
	            if((sroadcountin==0)&&(sroadcountout==0)){
	            	$("#SouthTD").html("");
	            	$("#bottomtd4").html("");
	            }
	            if((wroadcountin==0)&&(wroadcountout==0)){
	            	$("#WestTD").html("");
	            	$("#lefttd4").html("");
	            }	   */         
	             
	            PaintRoad(nroadcountin,nroadcountout, eroadcountin, eroadcountout,sroadcountin,sroadcountout, 
	            wroadcountin,wroadcountout, ISectiontype, urlPrefix);	
		    });
        }

		function createtable(){
			$('#Detector_tt').datagrid({
						fitColumns:true,
						rownumbers:true,
						singleSelect:true,
						height:415,
						columns:[[  
						            {field:'itemid',title:'通道',width:100,hidden:true}, 
						            {
						            	field:'code',
							            title:'编码',
							            width:100,
							            hidden:true
							        },{
						            	field:'type',
						            	title:'类型',
						            	width:120,
						            	formatter:typeFormatter,
						            	editor:{
						            		type:'combobox',
						            		options:{
						            			valueField:'typeid',
						            			textField:'typename',
						            			data:typedata
						            		}
						            	}
						            },{
						            	field:'feature',
						            	title:'功能',
						            	width:190,
						            	formatter:featFormatter,
						            	editor:{
						            		type:'combobox',
						            		options:{
						            			valueField:'featureid',
						            			textField:'featurename',
						            			data:featuredata
						            		}
						            	},
						            	hidden:true
						            },{
						            	field:'direction',
						            	title:'方向',
						            	width:80,
						            	formatter:direFormatter,
						            	editor:{
						            		type:'combobox',
						            		options:{
						            			valueField:'directionid',
						            			textField:'directionname',
						            			data:directiondata
						            		}
						            	}
						            },{
						            	field:'laneno',
						            	title:'车道',
						            	width:80,
						            	editor:{
						            		type:'numberbox',
						            		options:{
						            			min:0,
						            			value:0
						            		}
						            	}
						            },{
						            	field:'lengthtocross',
						            	title:'距离',
						            	width:80,
						            	editor:{
						            		type:'numberbox',
						            		options:{
						            			min:0,
						            			value:0
						            		}
						            	}
						            },{
						            	field:'ip',
						            	title:'IP地址',
						            	width:180,
						            	editor:'text'						            	
						            },{
						            	field:'portno',
						            	title:'端口号',
						            	width:80,
						            	editor:{
						            		type:'numberbox',
						            		options:{
						            			min:0,
						            			value:0
						            		}
						            	}
						            },{
						            	field:'available',
						            	title:'激活',
						            	width:40,
						            	formatter:ableFormatter,  
							            editor:{
							            	type:'checkbox',
							            	options:{
							            		on:'1',
							            		off:'0'
							            	}
							            }
						            }
    							]],
    						onClickRow: function(rowIndex, rowData)
    				        {
    				          $('#Detector_tt').datagrid('endEdit', lastIndex);
						      $('#Detector_tt').datagrid('beginEdit', rowIndex);
    				          lastIndex = rowIndex;
    				              				          
    				          ClearHtml();             	
             	
				              PaintRoad(nroadcountin,nroadcountout, eroadcountin, eroadcountout,
				              sroadcountin,sroadcountout, wroadcountin,wroadcountout, ISectiontype, urlPrefix);
				             	
				              PainDetector($("#Detector_tt").datagrid("getRows"));
    				         
    				        }/*,
    				    toolbar: [{
						      	 iconCls: 'icon-save',
							  	 handler: function(){$('#Detector_tt').datagrid('acceptChanges');}
							   },'-',{
						      	 iconCls: 'icon-undo',
							  	 handler: function(){$('#Detector_tt').datagrid('rejectChanges');}
							   }]*/
						});	
		}	
		
        function PainDetector(rows){  
           
		    for(var i=0;i<rows.length;i++){
		        //alert("rrrrr" + rows[i].type +"aaaaa"+rows[i].direction+"dddd"+rows[i].available);
		    	if((rows[i].type!="")&&(rows[i].type!="0")&&
		    	(rows[i].direction!="")&&(rows[i].available=="1"
		    	&&(rows[i].laneno!=""))){					   
		    		PaintByList(rows[i].direction,rows[i].type,
		    		rows[i].laneno,rows[i].itemid);		
		   		}
		   	}
        }
</script>
<body>
    <input type="hidden" name="SIGID" id="SIGID" />
    <input type="hidden" id="hiditemid" />
    <div class="emptyRowHeight">
        &nbsp;
    </div>
    <div class="emptyRowHeight">
        &nbsp;
    </div>
    &nbsp; <span>检测周期： </span>
    <input id="cycle" class="easyui-numberspinner" data-options="min:1,max:60,required:true"
        style="width: 120px;" />
    <span>秒 </span>
    <div class="emptyRowHeight">
        &nbsp;
    </div>
    <div class="easyui-tabs" style="width: 770px; height: 470px; margin-left: 8px;">
       
        <div title="检测器配置图" style="padding: 10px;">
            <div id="OperateArea" style="float: left; width: 160px; padding-right: 10px; height: 400px;"
                align="right">
               <font style="line-height:32px;">添加视频</font><img onclick="SetVideo()" alt="" title="视频" src="../../../Image/Detector/videoicon32.png" /><br />
                <br />
                <font style="line-height:32px;">删除视频</font><img onclick="DelVideo()" alt="" title="删除视频" src="../../../Image/Detector/videoicon-del32.png" /><br />
                <br />
                <font style="line-height:32px;">添加感应线圈</font><img onclick="SetInduction()" alt="" title="感应线圈" src="../../../Image/Detector/induction32.png" /><br />
                <br />
                <font style="line-height:32px;">删除感应线圈</font><img onclick="DelInduction()" alt="" title="删除感应线圈" src="../../../Image/Detector/induction-del32.png" /><br />
                <br />
                <font style="line-height:32px;">添加地磁线圈</font><img onclick="SetGeomagnetic()" alt="" title="地磁线圈" src="../../../Image/Detector/geomagnetic32.png" /><br />
                <br />
                <font style="line-height:32px;">删除地磁线圈</font><img onclick="DelGeomagnetic()" alt="" title="删除地磁线圈" src="../../../Image/Detector/geomagnetic-del32.png" />
            </div>
            <table id="ISTD" cellpadding="0" cellspacing="0" border="0" align="center" style="width: 400px;
                height: 400px; float: left;">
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
                    <td id="centercenterTD" style="height:220px;width:220px;">
                        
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
            <div style="clear: both;">
            </div>
        </div>
         <div title="检测器配置表" style="padding: 10px;">
            <table id="Detector_tt" title="检测器配置表">
            </table>
        </div>
    </div>
    <div class="bottomButton">
        <div style="float: left;">
            <a href="javascript:SignalDetectorsubmit()" class="button" style="width: 70px;"><span
                class="book icon"></span>保&nbsp;&nbsp;存</a> <a href="javascript:CloseWin()" class="button"
                    style="width: 70px;"><span class="cross icon"></span>退&nbsp;&nbsp;出</a>
        </div>
        <div style="float: left;padding-left:25px;">
			<img src="../../../Image/groupLine.png" alt=""/>
		</div>
		<div style="float: left;margin-left:-15px">
            <a href="javascript:SignalRead()" class="button" style="width: 70px;"><span class="ReadSignal icon">
            </span>读&nbsp;&nbsp;取</a> <a href="javascript:SignalWrite()" class="button" style="width: 70px;">
                <span class="CallSend icon"></span>下&nbsp;&nbsp;发</a>
        </div>
    </div>
    <input type="hidden" id="VideoHide" />
    <input type="hidden" id="InductionHide" />
    <input type="hidden" id="GeomagneticHide" />
    <input type="hidden" id="DectectorDirInOut" />
    <input type="hidden" id="LaneNo" />
    <input type="hidden" id="Direction" />
    <input type="hidden" id="dirNorth" />
    <input type="hidden" id="dirEast" />
    <input type="hidden" id="dirSouth" />
    <input type="hidden" id="dirWest" />
</body>
<script type="text/javascript">
    var objoldtd = "";
    function SetDetector(objtd,dirinout,laneno,dir) {
        if (objoldtd != "") {
            document.getElementById(objoldtd).style.background = "";
        }

        objtd.style.background = "yellow";

        objoldtd = objtd.id;
        
       	document.getElementById("DectectorDirInOut").value = dirinout;
       	document.getElementById("LaneNo").value = laneno;
  
       	document.getElementById("Direction").value = dir;
    }

    var oldvideo = "";
    function SelectDelVideo(selectobj) {    	
        if (oldvideo != "") {        
            document.getElementById(oldvideo).style.border = "";
        }
        
        selectobj.style.border = "1px solid red";
        document.getElementById("VideoHide").value = selectobj.id;

        oldvideo = selectobj.id;
    }
    function SetVideo() {
        if (objoldtd != "") {
            var tdhtml = document.getElementById(objoldtd).innerHTML.replace("&nbsp;", "");
            var childcount = document.getElementById(objoldtd).children.length;
            
			var flg = true;
			switch(document.getElementById("Direction").value){
				case "N": 
					if(document.getElementById("dirNorth").value=="N")flg = false;
				break;	
				case "E": 
					if(document.getElementById("dirEast").value=="E")flg = false;
				break;	
				case "S": 
					if(document.getElementById("dirSouth").value=="S")flg = false;
				break;	
				case "W": 
					if(document.getElementById("dirWest").value=="W")flg = false;
				break;	
				default:break;				
			}
			
			if(!flg){			
				alert("每个方向最多能设置一个视频检测器");
				return;
			}			
			
			switch(document.getElementById("Direction").value){
	       		case "N": document.getElementById("dirNorth").value = "N";break;
	       		case "E": document.getElementById("dirEast").value = "E";break;
	       		case "S": document.getElementById("dirSouth").value = "S";break;
	       		case "W": document.getElementById("dirWest").value = "W";break;
				default:break;			
	       	}
	       	
            var rows = $("#Detector_tt").datagrid("getRows");
			var uprowindex;
			for(var i=0;i<rows.length;i++){
				if(rows[i].type==""&&rows[i].feature==""&&rows[i].direction==""
					&&rows[i].lengthtocross==""&&rows[i].laneno==""&&rows[i].ip==""
					&&(rows[i].portno==""||rows[i].portno=="0")){
					uprowindex = i;
					break;
				}
			}
            
            document.getElementById(objoldtd).innerHTML = tdhtml +
            "<img id='" + objoldtd + "_" + childcount +
            "' onclick='SelectDelVideo(this)' name='"+rows[uprowindex].itemid
            +"' alt='' src='../../../Image/Detector/videoicon.png' style='margin:2px;' />";
        			
			
			$('#Detector_tt').datagrid('updateRow',{
				index: uprowindex,
				row: {
					//itemid: '', 
					//code: '',
					//seq: '', 
					type:'1',
					//feature:'',
					direction:$("#DectectorDirInOut").val(), 
					lengthtocross:'10',
					laneno:(parseInt($("#LaneNo").val())),
					//haswrite:'0',
					available:'1', 
					ip:'127.0.0.1',
					portno:'0'
				}
			});			
        
        } else {
            alert("请选择道路");
        }
    }
    function DelVideo() {
        var selvideo = document.getElementById("VideoHide").value;

        if (selvideo != "") {
        
        	var rows = $("#Detector_tt").datagrid("getRows");
			
			var imgname = $("#"+selvideo).attr("name");
			
			for(var i=0;i<rows.length;i++){
				if(rows[i].itemid==imgname){
					$('#Detector_tt').datagrid('updateRow',{
						index: i,
						row: {
							//itemid: '', 
							//code: '',
							//seq: '', 
							type:'',
							//feature:'',
							direction:'', 
							lengthtocross:'',
							laneno:'',
							//haswrite:'0',
							available:'0', 
							ip:'',
							portno:'0'
						}
					});
					break;
				}
			}			
            document.getElementById(objoldtd).removeChild(document.getElementById(selvideo));
            if (document.getElementById(objoldtd).children.length == 0) {
                document.getElementById(objoldtd).innerHTML = "&nbsp;";
            }            
           
        } else {
            alert("请选择要删除的视频");
            return;
        }
        
        switch(document.getElementById("Direction").value){
      		case "N": document.getElementById("dirNorth").value = "";break;
      		case "E": document.getElementById("dirEast").value = "";break;
      		case "S": document.getElementById("dirSouth").value = "";break;
      		case "W": document.getElementById("dirWest").value = "";break;
			default:break;			
		}
        document.getElementById("VideoHide").value = "";
        oldvideo ="";
    }

    var oldinduction = "";
    function SelectDelInduction(selectobj) {
        if (oldinduction != "") {
            document.getElementById(oldinduction).style.border = "";
        }
        selectobj.style.border = "1px solid red";
        document.getElementById("InductionHide").value = selectobj.id;

        oldinduction = selectobj.id;
    }
    function SetInduction() {
        if (objoldtd != "") {
            var tdhtml = document.getElementById(objoldtd).innerHTML.replace("&nbsp;", "");
            var childcount = document.getElementById(objoldtd).children.length;
          
           	if(childcount!=0){
           		var imgcount = 0;
           		for(var i=0;i<childcount;i++){
	           		if(document.getElementById(objoldtd).children[i].src.indexOf("induction.png")!=-1){			
						imgcount++;
					}
				}
				if(imgcount>=2){
					alert("每个车道最多能设置两个感应线圈");
					return;
				}
			}
           	
        	var rows = $("#Detector_tt").datagrid("getRows");
			var uprowindex;
			for(var i=0;i<rows.length;i++){
				if(rows[i].type==""&&rows[i].feature==""&&rows[i].direction==""
					&&rows[i].lengthtocross==""&&rows[i].laneno==""&&rows[i].ip==""
					&&(rows[i].portno==""||rows[i].portno=="0")){
					uprowindex = i;
					break;
				}
			}
            
            document.getElementById(objoldtd).innerHTML = tdhtml +
            "<img id='" + objoldtd + "_" + childcount +
            "' onclick='SelectDelInduction(this)' name='"+rows[uprowindex].itemid+
            "' alt='' src='../../../Image/Detector/induction.png' style='margin:2px;' />";
        						
			$('#Detector_tt').datagrid('updateRow',{
				index: uprowindex,
				row: {
					//itemid: '', 
					//code: '',
					//seq: '', 
					type:'2',
					//feature:'',
					direction:$("#DectectorDirInOut").val(), 
					lengthtocross:'10',
					laneno:(parseInt($("#LaneNo").val())),
					//haswrite:'0',
					available:'1', 
					ip:'127.0.0.1',
					portno:'0'
				}
			});			
        } else {
            alert("请选择道路");
        }
    }
    function DelInduction() {
        var selinduction = document.getElementById("InductionHide").value;

        if (oldinduction != "") {
        
        	var rows = $("#Detector_tt").datagrid("getRows");
			
			var imgname = $("#"+selinduction).attr("name");
			
			for(var i=0;i<rows.length;i++){
				if(rows[i].itemid==imgname){
					$('#Detector_tt').datagrid('updateRow',{
						index: i,
						row: {
							//itemid: '', 
							//code: '',
							//seq: '', 
							type:'',
							//feature:'',
							direction:'', 
							lengthtocross:'',
							laneno:'',
							//haswrite:'0',
							available:'0', 
							ip:'',
							portno:'0'
						}
					});
					break;
				}
			}
			
            document.getElementById(objoldtd).removeChild(document.getElementById(selinduction));
            if (document.getElementById(objoldtd).children.length == 0) {
                document.getElementById(objoldtd).innerHTML = "&nbsp;";
            }
        } else {
            alert("请选择要删除的感应线圈");
            return;
        }
        
        document.getElementById("InductionHide").value = "";
        oldinduction = "";
    }

    var oldgeomagnetic = "";
    function SelectDelGeomagnetic(selectobj) {
        if (oldgeomagnetic != "") {
            document.getElementById(oldgeomagnetic).style.border = "";
        }
        selectobj.style.border = "1px solid red";
        document.getElementById("GeomagneticHide").value = selectobj.id;

        oldgeomagnetic = selectobj.id;
    }
    function SetGeomagnetic() {
        if (objoldtd != "") {
            var tdhtml = document.getElementById(objoldtd).innerHTML.replace("&nbsp;", "");
            var childcount = document.getElementById(objoldtd).children.length;
            
            if(childcount!=0){
           		var imgcount = 0;
           		for(var i=0;i<childcount;i++){
	           		if(document.getElementById(objoldtd).children[i].src.indexOf("geomagnetic.png")!=-1){			
						imgcount++;
					}
				}
				if(imgcount>=2){
					alert("每个车道最多能设置两个地磁线圈");
					return;
				}
			}
            
            var rows = $("#Detector_tt").datagrid("getRows");
			var uprowindex;
			for(var i=0;i<rows.length;i++){
				if(rows[i].type==""&&rows[i].feature==""&&rows[i].direction==""
					&&rows[i].lengthtocross==""&&rows[i].laneno==""&&rows[i].ip==""
					&&(rows[i].portno==""||rows[i].portno=="0")){
					uprowindex = i;
					break;
				}
			}
			
            document.getElementById(objoldtd).innerHTML = tdhtml +
            "<img id='" + objoldtd + "_" + childcount +
            "' onclick='SelectDelGeomagnetic(this)' name='"+rows[uprowindex].itemid+
            "' alt='' src='../../../Image/Detector/geomagnetic.png' style='margin:2px;' />";
        	    
			$('#Detector_tt').datagrid('updateRow',{
				index: uprowindex,
				row: {
					//itemid: '', 
					//code: '',
					//seq: '', 
					type:'3',
					//feature:'',
					direction:$("#DectectorDirInOut").val(), 
					lengthtocross:'10',
					laneno:(parseInt($("#LaneNo").val())),
					//haswrite:'0',
					available:'1', 
					ip:'127.0.0.1',
					portno:'0'
				}
			});
			
        } else {
            alert("请选择道路");
        }
    }
    function DelGeomagnetic() {
        var selgeomagnetic = document.getElementById("GeomagneticHide").value;

        if (selgeomagnetic != "") {
        
        	var rows = $("#Detector_tt").datagrid("getRows");
			
			var imgname = $("#"+selgeomagnetic).attr("name");
			
			for(var i=0;i<rows.length;i++){
				if(rows[i].itemid==imgname){
					$('#Detector_tt').datagrid('updateRow',{
						index: i,
						row: {
							//itemid: '', 
							//code: '',
							//seq: '', 
							type:'',
							//feature:'',
							direction:'', 
							lengthtocross:'',
							laneno:'',
							//haswrite:'0',
							available:'0', 
							ip:'',
							portno:'0'
						}
					});
					break;
				}
			}
			
            document.getElementById(objoldtd).removeChild(document.getElementById(selgeomagnetic));
            if (document.getElementById(objoldtd).children.length == 0) {
                document.getElementById(objoldtd).innerHTML = "&nbsp;";
            }
        } else {
            alert("请选择要删除的地磁线圈");
            return;
        }
        document.getElementById("GeomagneticHide").value = "";
        oldgeomagnetic = "";
    } 
</script>
<script type="text/javascript">
	function CheckUI(rows){
		for(var i=0;i<rows.length;i++){	
        	if(rows[i].type!=""){			
				if((rows[i].type!="1")&&(rows[i].direction==""
						||rows[i].lengthtocross==""||rows[i].laneno==""||rows[i].ip=="")){
						
					alert("请检查第"+(i+1)+"行数据的完整性。");
					return;
				}
			}
		}
	}
	
    function SignalDetectorsubmit() {       		
        $('#Detector_tt').datagrid('acceptChanges');
        
        var cycle = document.getElementById("cycle").value;
        if(cycle==""){
        	alert("请填写检测周期");
        	return;
        }
        
        var postPbjects;
        var rows = $("#Detector_tt").datagrid("getRows");
        
        //CheckUI(rows);
			
        postPbjects = '{ "detector":' + '['
        for (var i = 0; i < rows.length; i++) {
            if (i > 0) {
                postPbjects += ',';
            }
            postPbjects += '{"itemid": "' + rows[i].itemid + '", "code": "' + rows[i].code
					+ '","seq": "' + rows[i].seq + '", "type":"' + rows[i].type
					+ '", "feature":"' + rows[i].feature
					+ '","direction":"' + rows[i].direction + '" ,"lengthtocross":"' + rows[i].lengthtocross
					+ '" ,"laneno":"' + rows[i].laneno + '" ,"haswrite":"' + rows[i].haswrite
					+ '", "available":"' + rows[i].available + '", "ip":"' + rows[i].ip
					+ '", "portno":"' + rows[i].portno + '"}';
        }
        postPbjects += ']' + '}';
        var url = 'signaldetector!Update.action?SIGID=' + SIGID;
        var params = {
            jsonObjects: postPbjects,
            cycle: cycle
        };
        $.post(url, params);
        alert("保存检测器设置");
        //CloseWin();
    }

    function SignalWrite() {
        $('#Detector_tt').datagrid('acceptChanges');
        
        var cycle = document.getElementById("cycle").value;
        if(cycle==""){
        	alert("请填写检测周期");
        	return;
        }
        
        var postPbjects;
        var rows = $("#Detector_tt").datagrid("getRows");
        
        CheckUI(rows);
        
        postPbjects = '{ "cycle":"'+ cycle+'","detector":' + '['
        for (var i = 0; i < rows.length; i++) {
            if (i > 0) {
                postPbjects += ',';
            }
            postPbjects += '{"itemid": "' + rows[i].itemid + '", "code": "' + rows[i].code
						+ '","seq": "' + rows[i].seq + '", "type":"' + rows[i].type
						+ '", "feature":"' + rows[i].feature
						+ '","direction":"' + rows[i].direction + '" ,"lengthtocross":"' + rows[i].lengthtocross
						+ '" ,"laneno":"' + rows[i].laneno + '" ,"haswrite":"' + rows[i].haswrite
						+ '", "available":"' + rows[i].available + '", "ip":"' + rows[i].ip
						+ '", "portno":"' + rows[i].portno + '"}';
        }
        postPbjects += ']' + '}';
//alert(postPbjects);


        var url = 'communication!WriteDetectors.action?SIGID=' + SIGID;
        var params = {
            jsonObjects: postPbjects
            
        };
        $.post(url, params, function (data) {
            var result = (data.success == "ok" ? "写入信号机成功" : "写入信号机失败");
            alert(result);
        });
    }

    function SignalRead() {
        var postPbjects;
        var rows = $("#Detector_tt").datagrid("getRows");
        postPbjects = '{ "detector":' + '['
        for (var i = 0; i < rows.length; i++) {
            if (i > 0) {
                postPbjects += ',';
            }
            postPbjects += '{"itemid": "' + rows[i].itemid + '", "code": "' + rows[i].code
				+ '","seq": "' + rows[i].seq + '", "type":"' + rows[i].type + '", "feature":"' + rows[i].feature
				+ '","direction":"' + rows[i].direction + '" ,"lengthtocross":"' + rows[i].lengthtocross
				+ '" ,"laneno":"' + rows[i].laneno + '" ,"haswrite":"' + rows[i].haswrite
				+ '", "available":"' + rows[i].available + '", "ip":"' + rows[i].ip
				+ '", "portno":"' + rows[i].portno + '"}';
        }
        postPbjects += ']' + '}';
        var url = 'communication!ReadDetectors.action?SIGID=' + SIGID;
        var params = {
            jsonObjects: postPbjects
        };
        $.post(url, params, function (data) {
            $('#Detector_tt').datagrid("loadData", data);
            document.getElementById("cycle").value = data.cycle;
            
            //LoadDataByDatabase();
            if (data.success=="ok"){
	            ClearHtml();   
	            PaintRoad(nroadcountin,nroadcountout, eroadcountin, eroadcountout,
	            sroadcountin,sroadcountout, wroadcountin,wroadcountout, ISectiontype, urlPrefix);
	            
	            PainDetector($("#Detector_tt").datagrid("getRows"));
			}
            var result = (data.success=="ok"?"读取信号机成功":"读取信号机失败");
            alert(result);
        });
    }


    function ClearHtml() {
        document.getElementById("topCenterTD").innerHTML = "";
        document.getElementById("bottomCenterTD").innerHTML = "";
        document.getElementById("centerLeftTD").innerHTML = "";
        document.getElementById("centerRightTD").innerHTML = "";
    }

    function PaintRoad(nroadcountin, nroadcountout, eroadcountin, eroadcountout, 
    sroadcountin, sroadcountout, wroadcountin, wroadcountout, ISectiontype, urlPrefix) {
		//alert(nroadcountin+"__"+nroadcountout+"__"+eroadcountin+"__"+eroadcountout 
    	//	+"__"+sroadcountin+"__"+sroadcountout+"__"+wroadcountin+"__"+wroadcountout);
        var vendhtml = "</tr></table>";
        var aendhtml = "</table>";
        // top
         if ((ISectiontype == "3")||(ISectiontype == "7")) {
                document.getElementById("topCenterTD").innerHTML = "<div style='width:180px;height:90px;'>&nbsp;</div>";                              
         }else{
            var tchtml = "<table id=\"toptable\" style=\"height:90px;width:180px;border-collapse: collapse;\" cellpadding=\"0\" " +
                "align=\"center\" cellspacing=\"0\" border=\"0\"><tr>";

            var toptdwidth = "width:" + (180 / (nroadcountout + nroadcountin)) + "px;";

            var borderright = "border-right:2px solid White;";
            // north in cross
            for (var i = nroadcountin; i >0; i--) {
                if (i == (1))borderright = "border-right:2px solid yellow;";
                tchtml = tchtml
						+ "<td id=\"toptd" +"in"+ i + "\" onclick=\"SetDetector(this,'1','"
						+ i +"','N')\" style=\"border-bottom:2px solid White;" + 
						borderright + toptdwidth + "\">&nbsp;</td>";
            }
            // north out cross
            for (var i = 1; i <= nroadcountout; i++) {
                borderright = "border-right:2px solid White;"
                if (i == nroadcountout)borderright = "border-right:none;";
                tchtml = tchtml
						+ "<td id=\"toptd" +"out"+ (i) + "\" onclick=\"SetDetector(this,'2','"+(i)
						+"','N')\" style=\"" +
						 borderright + toptdwidth + "\">&nbsp;</td>";
            }

            document.getElementById("topCenterTD").innerHTML = tchtml + vendhtml;

        }

        // bottom
        if ((ISectiontype == "2")||(ISectiontype == "7")) {
            	document.getElementById("bottomCenterTD").innerHTML = "<div style='width:180px;height:90px;'>&nbsp;</div>";           
        }else{
            var tbhtml = "<table id=\"bottomtable\" style=\"height:90px;width:180px;border-collapse: collapse;\" " +
                "align=\"center\" cellpadding=\"0\" cellspacing=\"0\" border=\"0\"><tr>";

            var bottomtdwidth = "width:" + (180 / (sroadcountin + sroadcountout)) + "px;";

            var borderright = "border-right:2px solid White;";

			// south out cross		
            for (var i = sroadcountout; i >0; i--) {
                if (i == (1)) borderright = "border-right:2px solid yellow;";
                tbhtml = tbhtml
						+ "<td id=\"bottomtd" +"out"+ i + "\" onclick=\"SetDetector(this,'6','"+ i
						+"','S')\" style=\"" + borderright + bottomtdwidth + "\">&nbsp;</td>";
            }
            // south in cross
            for (var i = 1; i <= sroadcountin; i++) {
                borderright = "border-right:2px solid White;"
                if (i == sroadcountin) borderright = "border-right:none;";
                tbhtml = tbhtml
						+ "<td id=\"bottomtd" +"in"+ (i) + "\" onclick=\"SetDetector(this,'5','"+(i)
						+"','S')\" style=\"border-top:2px solid White;" + borderright + bottomtdwidth + "\">&nbsp;</td>";
            }

            document.getElementById("bottomCenterTD").innerHTML = tbhtml + vendhtml;
        }

        // left
        if ((ISectiontype == "4")||(ISectiontype == "6")) {
            	document.getElementById("centerLeftTD").innerHTML = "<div style='width:90px;height:180px;'>&nbsp;</div>";             
        }else{
            var clhtml = "<table id=\"lefttable\" style=\"width:90px;height:180px;border-collapse: collapse;\" cellpadding=\"0\" cellspacing=\"0\" border=\"0\">";

            var lefttdheight = "height:" + (180 / (wroadcountin + wroadcountout)) + "px;";

            var borderright = "border-bottom:2px solid White;";
            
            // west out cross
             for (var i = wroadcountout; i >0; i--) {
                if (i == (1)) borderright = "border-bottom:2px solid yellow;";
                clhtml = clhtml
						+ "<tr><td id=\"lefttd" +"out"+ i 
						+ "\" onclick=\"SetDetector(this,'8','"+ i
						+"','W')\" style=\"" + borderright + lefttdheight + "\">&nbsp;</td></tr>";
            }
            // west in cross
            for (var i = 1; i <= wroadcountin; i++) {
                borderright = "border-bottom:2px solid White;";
                if (i == wroadcountin) borderright = "border-bottom:none;";
                clhtml = clhtml
						+ "<tr><td id=\"lefttd"+"in" + (i) 
						+ "\" onclick=\"SetDetector(this,'7','"+(i) 
						+"','W')\" style=\"border-right:2px solid White;" 
						+ borderright + lefttdheight + "\">&nbsp;</td></tr>";
            }

           
            document.getElementById("centerLeftTD").innerHTML = clhtml + aendhtml;
        }

        // right
        if ((ISectiontype == "5")||(ISectiontype == "6")) {
            	document.getElementById("centerRightTD").innerHTML = "<div style='width:90px;height:180px;'>&nbsp;</div>";
        }else{
            var crhtml = "<table id=\"righttable\" style=\"width:90px;height:180px;border-collapse: collapse;\" cellpadding=\"0\" cellspacing=\"0\" border=\"0\">";

            var righttdheight = "height:" + (180 / (eroadcountin + eroadcountout)) + "px;";

            var borderright = "border-bottom:2px solid White;";      
            // east in cross      
            for (var i = eroadcountin; i >0; i--) {
                if (i == (1)) borderright = "border-bottom:2px solid yellow;";
                crhtml = crhtml
						+ "<tr><td id=\"righttd" + "in"+i + "\" onclick=\"SetDetector(this,'3','"
						+ i +"','E')\" style=\"border-left:2px solid White;" 
						+ borderright + righttdheight + "\">&nbsp;</td></tr>";
            }
            // east out cross   
            for (var i = 1; i <= eroadcountout; i++) {
            	borderright = "border-bottom:2px solid White;";
                if (i == eroadcountout) borderright = "border-bottom:none;";
                crhtml = crhtml
						+ "<tr><td id=\"righttd" + "out"+ (i) + "\" onclick=\"SetDetector(this,'4','"
						+ (i) +"','E')\" style=\"" + borderright + righttdheight + "\">&nbsp;</td></tr>";
            }
            document.getElementById("centerRightTD").innerHTML = crhtml + aendhtml;
        }
    }
</script>
</html>


