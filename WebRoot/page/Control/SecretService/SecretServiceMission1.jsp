<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<%
	String path = request.getContextPath();
%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
	<head>
		<title></title><link rel="stylesheet" href="../../../jeasyui/thems/gray/easyui.css"
			type="text/css"></link>
		<link rel="stylesheet" href="../../../jeasyui/thems/icon.css"
			type="text/css"></link>
		<link rel="stylesheet" href="../../../CSS/jeasyui.css" type="text/css"></link>
		<link rel="stylesheet" type="text/css"
			href="../../../CSS/PublicUI.css">
		<link rel="stylesheet" href="../../../CSS/Common.css" type="text/css"></link>
		<link rel="stylesheet" type="text/css"
			href="../../../CSS/stylesheets/css3buttons.css">
		<link rel="stylesheet" href="../../../CSS/commanTable.css" type="text/css"></link>
		<link rel="stylesheet" href="../../../CSS/stylesheets/simulation.css" type="text/css"></link>
		<link rel="stylesheet" href="../../../CSS/Common.css" type="text/css" />
		<link rel="stylesheet" href="../../../CSS/PublicUI.css"
			type="text/css" />
		<link rel="stylesheet" href="../../../CSS/ListPageStyle.css"
			type="text/css" />
		<script type="text/javascript" src="../../../jeasyui/jquery.parser.js"></script>
		<style type="text/css">
			.datagrid-header-inner{
			width:0px;
			clear:both;
			}
		</style>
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
	</head>
	<body>
	<div style="background:white">
		<div class="contentarea" id="contentarea" style="width:1000px">
			<table cellpadding="0" cellspacing="0" border="0"  width="100%">
						   <tr>
					<td class="emptyRowHeight"></td>
				</tr>
			   <tr>
			      <td></td>
			      <td>
			      	<table cellpadding="0" cellspacing="0" border="0" width="100%"  width="900px">
			      	  <tr>
			      	     <td>
			      	      <div class="Simulation_header_bg" style="width:440px">
							<table width="100%" border="0" cellspacing="0" cellpadding="0"
								align="center">
								<tr>
									<td width="100%" align="left" >
										<div class="Simulation_header_inbg">
											特勤线路
											<br />
											干线路口：<span id="scross"></span>
											<br />
										</div>
									</td>
								</tr>
							</table>
							</div>
			      	     </td>
			      	      <td width="20px"></td>
			      	      <td>
			      	      <div class="Simulation_header_bg" style="width:440px">
							<table width="100%" border="0" cellspacing="0" cellpadding="0"
								align="center">
								<tr>
									<td width="100%" align="left">
										<div class="Simulation_header_inbg">
											<span id="stask"></span>
											
											<br />
											倒计时:<span id='countTime' style='color:red'></span>
										</div>
									</td>
								</tr>
							</table>
						</div>
			      	     </td>
			      	  </tr>
			      	 </table>
			      
			      </td>
			      <td></td>
			   </tr>
			
				<tr>
					<td class="emptyRowHeight" colspan="3"></td>
				</tr>
				<tr>
				    <td valign="top"><div class="navLeft" id="navLeft"></div></td>
					<td align="center" class="road" valign="top">
					   <table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
						<tr id="crossroad">
						
						</tr>
					  </table>
					</td>
					<td valign="top"><div class="navRight" id="navRight"></div></td>
				</tr>
				<tr>
					<td class="emptyRowHeight" colspan="3"></td>
				</tr>
				<tr>
				    <td width="25px" valign="top"></td>
					<td align="center" valign="top">
					  <table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
						<tr id="crossinfo">
						
						</tr>
					  </table>
					</td>
					<td width="25px" valign="top"></td>
				</tr>
				<tr>
					<td class="emptyRowHeight" colspan="3"></td>
				</tr>
				<tr>
				    <td width="25px" valign="top"></td>
					<td align="center" valign="top">
					  <table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
						<tr id="controlinfo">
						
						</tr>
					  </table>
					</td>
					<td width="25px" valign="top"></td>
				</tr>
				<tr>
					<td class="emptyRowHeight" colspan="3"></td>
				</tr>
				<tr>
					<td align="center" colspan="3" valign="top">

				</tr>
			</table>
			<table width="100%" border="0" cellspacing="0" cellpadding="0"
				class="botomTable">
				<tr>
					<td class="emptyRowHeight" colspan="5"  style="width:800px"></td>
				</tr>
				<tr>
					<td align="right" style="padding-right: 50px" colspan="5">
						<a href="javascript:saveInfo()" class="button"><span class="book icon"></span>保存</a>
						<!--<a class="button"><span class="cog icon"></span>取消</a>
					--></td>
				</tr>
			</table>
		</div>
		</div>
			<div id="DialogSet" class="giswindow"
			style="width: 420px; height: 470px; display: none;">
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
			<input type="hidden" id="NorthPhase" />
			<input type="hidden" id="EastPhase" />
			<input type="hidden" id="SouthPhase" />
			<input type="hidden" id="WestPhase" />
			<input type="hidden" id="SelectPhase" />
		</div>
	</body>
	
	<script type="text/javascript" src="../../../jeasyui/jquery-1.7.2.min.js"></script>
	<script type="text/javascript" src="../../../js/slide.js"></script>
	<script type="text/javascript" src="../../../jeasyui/jquery.easyui.min.js"></script>
    <script src="../../../js/common.js" type="text/javascript"></script>
    <script src="../../../js/PhaseFormatter80.js" type="text/javascript"></script>
	<script src="../../../js/PhaseFormatter.js" type="text/javascript"></script>
    <script type="text/javascript" src="../../../jeasyui/datagrid-scrollview.js"></script>
	
	<script type="text/javascript">
   
  
   	var lastIndex=0;
   	var selectIndex=0;
   	var lineid;
   	var navIndex=1;
   	var navIndexMax = 1;
   	var offset=6;
   	var taskbegintime;
   	var taskpasstime;
   	var taskspeed;
   	var siglist = new Array(100);

   	
    $(function(){

            lineid=<%=request.getParameter("cid")%>; 
            LoadBaseInfo();       
      		initTrunkLineInfo();
      		BindNextOrLastEvent();
      		
      });
       function LoadBaseInfo()
	   {
	       $.post("speciallinemanage!LoadJsonBusiness.action?LINEID="+$("#lineid").val(),function(data)
       		{
       		     taskpasstime = data.passsecond;
       		     taskbegintime = data.starttime;
       		     taskspeed= data.speed;
       		     $("#stask").append("特勤任务:"+data.name+"<br/>车队速度（公里/小时）:"+data.speed+"<br/>开始时间:"+data.starttime+"<br/>结束时间:"+data.endtime);
       		     $("#scross").append(data.crossroute+"</span>");
       		    
       		});
	   }
	   
      function BindNextOrLastEvent()
      {
         $("#navLeft").click(function(){
             if(navIndex>=2)
             {
                navIndex--;
                initTrunkLineInfo();
             }else
             {
                navIndex=1;
                alert("已经是最前面的路口了。");
             }
             
         })
         
         $("#navRight").click(function(){             
             if (navIndex< navIndexMax){
             	navIndex++;
             	initTrunkLineInfo();
             }else{
             	alert("已经是最后面的路口了。");
             }
         })
      }
 
      var flagtext='';
      function getdirection(dirflag){
         flagtext=''; 
         if (dirflag=='1')flagtext = '北';
         if (dirflag=='4')flagtext = '东';
         if (dirflag=='7')flagtext = '南';
         if (dirflag=='A')flagtext = '西';
         
      }
    
      var page = 1;
      var crossnum=0;
      var signalIDara=[];
	  function initTrunkLineInfo()
	   {
	       $.post("speciallinecontrol!LoadJsonInit.action?LINEID="+lineid+"&page="+navIndex,function(data)
        	{  

        	  if(1==1){
        	     $("#crossroad").empty();
        	     $("#crossinfo").empty();
        	     
        	     var tbCrossRoad='<table width="800px" border="0" cellspacing="0" cellpadding="0" align="center"><tr>';
  				 var tbCrossInfo='<table width="800px" border="0" cellspacing="0" cellpadding="0" align="center"><tr>'; 
  				 var tbControlInfo='<table width="800px" border="0" cellspacing="0" cellpadding="0" align="center"><tr>'; 
        	     var count=0;
        	     crossnum = data.crossnum;
       
        	     for(var i=0; i<data.coordinationcorss.length;i++)
        	     {
        	       var eindex = (parseInt(navIndex)-1)*6+parseInt(i);
        	       navIndexMax = data.coordinationcorss[i].navIndexMax;
        	       tbCrossRoad+='<td align="left" style="width: 50px"><div class="annunciator"></div></td>';
        	       tbCrossInfo+='<td align="left" style="width: 50px">'
        	       tbCrossInfo+= '<div style="padding-left: 0px;" id="intersection_'+eindex+'"> 路口:'+data.coordinationcorss[i].crossname+'</div>';
        	       tbCrossInfo+= '<div style="padding-left: 0px;" id="tonext_'+eindex+'"> 距下一路口距离：'+data.coordinationcorss[i].tonextcrosslength+'</div>';
        	       tbCrossInfo+= '<div style="padding-left: 0px;" id="tobegin_'+eindex+'"> 距起点距离：'+data.coordinationcorss[i].tobegincrosslength+'</div>';
        	       
        	       
        	       getdirection(data.coordinationcorss[i].indirection);
        	       tbCrossInfo+= '<div style="padding-left: 0px;" id="intersection_time_'+eindex+'">  驶入方向：'+flagtext+'</div>';
        	       getdirection(data.coordinationcorss[i].outdirection);
        	       tbCrossInfo+= '<div style="padding-left: 0px;" id="intersection_time_'+eindex+'">驶出方向：'+flagtext+'</div>';
        	       tbCrossInfo+= '<div style="padding-left: 0px;" id="intersection_shape_'+eindex+'"路口形状：'+data.coordinationcorss[i].shape+'</div>';
        	       tbCrossInfo+= '<div style="padding-left: 0px;" id="intersection_sig_'+eindex+'">信号机：'+data.coordinationcorss[i].sigid+'</div></td>';
        	       siglist[eindex]= data.coordinationcorss[i].sigid;
        	       
        	       
        	       //taskpasstime;
       		       //taskbegintime;
       		       //用距离起点距离除以速度得到时间，加上开始时间即为 相位开启时间
       		       //var begintime=taskbegintime + parseInt(data.coordinationcorss[i].tobegincrosslength)/(taskspeed*1000/3600);
       		       //相位开启时间 + 车队通过时间即为相位结束时间，如果车队通过时间<30秒，则取相位开启时间 +30秒为相位结束时间
       		       //if (parseInt(taskpasstime)> 30){
       		       //		var endtime= begintime + taskpasstime ;
       		       //}else{
       		       //		var endtime= begintime + 30;
       		       //}
       		       
        	       
        	       tbControlInfo+='<td align="left" style="width: 120px">';
        	       tbControlInfo+= '<div style="padding-left: 0px;" id="intersection_'+eindex+'"> 特勤相位：<input  id="sphase'+eindex+'" style="width:134px"/></div>';
        	       tbControlInfo+= '<div style="padding-left: 0px;" id="intersection_forward_'+eindex+'"> 开启时间：' +'<input  id="stime'+eindex+'" name="stime" data-options="required:true" value="'+ data.coordinationcorss[i].begintime+'" class="easyui-datetimebox"  style="width:135px">'+'</div>';
        	       tbControlInfo+= '<div style="padding-left: 0px;" id="intersection_time_'+eindex+'">结束时间：'+'<input id="etime'+eindex+'" name="etime" data-options="required:true" value="'+ data.coordinationcorss[i].endtime+'" class="easyui-datetimebox"  style="width:135px">'+'</div>';
                   tbControlInfo+='<div style="padding-left: 0px;"><a href="#" rev="'+eindex+'" rel="'+data.coordinationcorss[i].crossid+'" name="'+data.coordinationcorss[i].sigid+'" class="easyui-linkbutton" id="view'+eindex+'">查看相位</a></div></td>'
		 
        	       count++;
        	       if(count==6)
        	       {
        	          break;
        	       }

        	     }
        	      $("#crossroad").append(tbCrossRoad);
        		  $("#crossinfo").append(tbCrossInfo);
        		  $("#controlinfo").append(tbControlInfo);
        		  $.parser.parse();
        		  SetPhalse();
        		  SetViewLink();
        	   }
        	});
        	
	   }	
	   function SetViewLink()
	   {
	      for(var i=0; i<crossnum;i++)
          {
	        $('#view'+i).bind('click', function(){  
	                LoadDataByDatabase(this.name,this.rel);
	                var phaseno= $('#sphase'+this.rev).combobox('getText')
	                if(phaseno=="")
	                {
	                   alert("相位号不能为空");
	                   return;
	                }
	                view(this.name,phaseno);
        			 
    		 });
          }  
	   }
	  
	   function LoadDataByDatabase(SIGID,crossid){ 
         	var url = 'signallights!LoadJsonList.action?SIGID=' + SIGID;   
         	 $.ajax({  
	                type: 'POST',
					async: false,
					url: url,
					success: function(data){
					    nchannellight = data.nlight;
		                echannellight = data.elight;
		                schannellight = data.slight;
		                wchannellight = data.wlight;
                
                    //绘制相位基础数据
	        		var params = {crossid:crossid}; 
						  $.ajax({  
					                type: 'POST',
									async: false,
									url: "cross!GetLaneNum.action",
									data:params,
									success: function(data){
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
									 
									 }
				        	        
				        	  });		  
					 }
        	        
        	  });
        }
        function view(sid,phaseno)
        {
          url = 'Signal!LoadPhaseInfoByPhaseNO.action?sid='+sid+"&phaseNo="+phaseno;	
        	      	
			        $.ajax({  
			                type: 'POST',
							async: false,
							url: url,
							success: function(data){
									var urlPrefix ="../../../";
									LoadExistPhase(data.nlight==""?"000000000000":data.nlight, 
					        				data.elight==null?"000000000000":data.elight, 
					        				data.slight==null?"000000000000":data.slight, 
					        				data.wlight==null?"000000000000":data.wlight,urlPrefix);
					        			document.getElementById("DialogSet").style.display = "block";
					                    document.getElementById("DialogSet").style.top = "10px";
					                    document.getElementById("DialogSet").style.left = "200px";  	 
							 }
        	        
        	        });
           
        }
	   function ClosePicWin() {        
            document.getElementById("DialogSet").style.display = "none";
        }
	   function SetPhalse()
	   {
	        for(var i=0; i<crossnum;i++)
            {
        	      	url = 'Signal!LoadPhaseByID.action?sid='+siglist[i];	
        	      	
			        $.ajax({  
			                type: 'POST',
							async: false,
							url: url,
							success: function(data){
										    $("#sphase"+i).combobox({  
										    valueField: 'id',
											textField: 'text',
											data: data
							    	});   
							 }
        	        
        	        });
        	}
	   }
	   function saveInfo()
	   {
	        var checkmsg="";
	        jsonObjects='';

	        for(var i=0; i<crossnum;i++)
            {     
            	  var sphase=$('#sphase'+i).combobox('getText');
        	      var btime= $('#stime'+i).attr('value');
        	      var etime= $('#etime'+i).attr('value');
        	      var lsigid= siglist[i];
        	      var alertindex = parseInt(i)+1;

            	  if(sphase==undefined||sphase==''){
            	  		checkmsg =checkmsg+ "第"+alertindex+"个路口信号机未设置特勤相位！";
            	  }
    
            	  if (checkmsg==""&&(btime==undefined||btime=='')){
            	        alert(btime);
            	  		checkmsg = checkmsg+"第"+alertindex+"个路口信号机未设置特勤相位开启时间！";
            	  }
            	  if (checkmsg==""&&(etime==undefined||etime=='')){
            	  		checkmsg =checkmsg+ "第"+alertindex+"个路口信号机未设置特勤相位关闭时间！";
            	  }

            	  if (checkmsg==""){
	            	  if (i> 0){jsonObjects+=',';}      	      
	
		     		  jsonObjects+='{"prephaseno":"'+sphase+'","prephasetime":"'+btime+'","prephaseclosetime":"'+etime;
	              	  jsonObjects+='","signalid":"'+lsigid+'"}';
              	  }
            }

            if (checkmsg==""){

	             jsonObjects+="]}";
	             jsonarr="{'specialservicecontrol': ["+jsonObjects;
	     
	             var url = 'speciallinecontrol!Add.action?LINEID='+lineid;
	     		 var params = {
				   jsonObjects:jsonarr                    
	     	     };
	   
	     	     $.post(url, params,function(){alert('保存成功。')});
            }else{
            	alert(checkmsg);
            }
	   }
	</script>
</html>
