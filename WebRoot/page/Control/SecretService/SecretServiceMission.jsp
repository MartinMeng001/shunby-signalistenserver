<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<%
	String path = request.getContextPath();
%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
	<head>
		<title></title>
		 <link rel="stylesheet" href="../../../jeasyui/thems/default/easyui.css"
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
		<style type="text/css">
			.datagrid-header-inner{
			width:0px;
			clear:both;
			}
		</style>
	</head>
	<body>
	<div style="background:white">
		<div class="contentarea" id="contentarea" style="width:1000px">
		<table  border="0" cellspacing="0" cellpadding="0" align="center" class="listtable">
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
											特勤任务 &nbsp;&nbsp; &nbsp;&nbsp; &nbsp;&nbsp; &nbsp;&nbsp; &nbsp;&nbsp; &nbsp;&nbsp; &nbsp;&nbsp; &nbsp;&nbsp; &nbsp;&nbsp;
											 倒计时:<span id='countTime' style='color:red'></span>
											<br />
											<span id="stask"></span>
											<br />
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
					<td class="emptyRowHeight"></td>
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
					<td class="emptyRowHeight"></td>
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
					<td class="emptyRowHeight"></td>
				</tr>
				<tr>
					<td width="25px" valign="top"></td>
					<td align="center" valign="top">
					  <table width="100%" border="0" cellspacing="0" cellpadding="0"
							align="center">
							<tr>
								<td>
									<div class="annunciator_show">
                                      
									</div>

								</td>
								<td>
									<div class="annunciator_show">
                                      
									</div>

								</td>
								<td>
									<div class="annunciator_show">
                                     
									</div>

								</td>
								<td>
									<div class="annunciator_show">
                                    
									</div>

								</td>
								<td>
									<div class="annunciator_show">
                                      
									</div>

								</td>
                                <td>
									<div class="annunciator_show">
                                        
									</div>

								</td>
                                
							</tr>
						</table>
					</td>
					<td width="25px" valign="top"></td>
				</tr>
				<tr>
					<td class="emptyRowHeight"></td>
				</tr>
				<tr>
					<td width="25px" valign="top"></td>
					<td align="center" valign="top">
					  <table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
						<tr id="SpecialControlInfo">
						
						</tr>
					  </table>
					</td>
					<td width="25px" valign="top"></td>
				</tr>
			</table>
			<table width="100%" border="0" cellspacing="0" cellpadding="0"
				class="botomTable">
				<tr>
					<td class="emptyRowHeight" style="width:800px"></td>
				</tr>
				<tr>
					<td align="right" style="padding-right: 50px"><div style="float:left">
						<a href="javascript:saveInfo()" class="button" style="width:70px"><span class="book icon"></span>保&nbsp;&nbsp;存</a>
						<a class="button" style="width:70px"><span class="cog icon"></span>取&nbsp;&nbsp;消</a>
</div>
							<div style="float: left; padding-left: 25px;">
								<img src="../../../Image/groupLine.png" alt="" />
							</div>
							<div style="float: left; margin-left: -15px">								
						<a class="button" style="width:70px"><span class="ReadSignal icon"></span>读&nbsp;&nbsp;取</a>
						<a class="button" style="width:70px"><span class="CallSend icon"></span>下&nbsp;&nbsp;发</a>
					</div>
					</td>
				</tr>
				<tr>
					<td class="emptyRowHeight" style="width:800px"></td>
				</tr>
				<tr>
					<td class="emptyRowHeight" style="width:800px"></td>
				</tr>
			</table>
		</div>
		</div>
	</body>
	
	<script type="text/javascript" src="../../../jeasyui/jquery-1.7.2.min.js"></script>
	<script type="text/javascript" src="../../../js/slide.js"></script>
	<script type="text/javascript" src="../../../jeasyui/jquery.easyui.min.js"></script>
    <script src="../../../js/common.js" type="text/javascript"></script>
    <script type="text/javascript" src="../../../jeasyui/datagrid-scrollview.js"></script>
   
	<script type="text/javascript">
    
    var specialLineInfo="<span>";
    var countTime=0;
    var timer;
    var sdata;
   var jsonObjects='';
   var jsonarr;
   var navIndex=0;
   	var offset=6;
    $(function(){
      	//  initTrunkLineInfo();
      	  LoadBaseInfo();
      	  BindNextOrLastEvent();
      		 
      });
      function BindNextOrLastEvent()
      {
         $("#navLeft").click(function(){
             if(navIndex>0)
             {
                navIndex--;
             }else
             {
                navIndex=0;
             }
             initTrunkLineInfo();
         })
         
         $("#navRight").click(function(){

             navIndex++;
             initTrunkLineInfo();
         })
      }
     function SetDateControl(id)
   	 {
       $('#'+id).datebox({  
    		required:true ,
    		formatter:function(date)
    		{
    		   var y = date.getFullYear();
			   var m = date.getMonth()+1;
			   var d = date.getDate();
			   return y+'-'+m+'-'+d;
    		}
		 }); 
      }  
	  function initTrunkLineInfo()
	   {
	       $.post("speciallinecontrol!LoadJsonBusiness.action?LINEID="+$("#lineid").val(),function(data)
        	{
        	    
        	    if(navIndex< data.specialservicecontrol.length){
        	     $("#crossroad").empty();
        	     $("#crossinfo").empty();
        	     $("#SpecialControlInfo").empty();
        	     
        	     var count=0;
        	     var tbCrossRoad='<table width="850px" border="0" cellspacing="0" cellpadding="0" align="center"><tr>';
   				 var tbCrossInfo='<table width="850px" border="0" cellspacing="0" cellpadding="0" align="center"><tr>'; 
   				 var tbSpecialControlInfo ='<table width="100%" border="0" cellspacing="0" cellpadding="0" align="center"><tr/>';
        	    
        	     for(var i=navIndex; i<data.specialservicecontrol.length;i++)
        	     {
        	       sdata = data;
        	       tbCrossRoad+='<td align="left" style="width: 50px"><div class="annunciator"></div></td>';
        	       tbCrossInfo+='<td align="left" style="width: 50px">';
        	       tbCrossInfo+= '<div style="padding-left: 0px;" id="intersection_'+i+'"> 信号机:'+data.specialservicecontrol[i].signalname+'</div></td>';
        	       
        	       tbSpecialControlInfo+='<td align="left" style="width: 120px">';
        	       tbSpecialControlInfo+= '<div style="padding-left: 0px;" id="intersection_'+i+'"> 特勤相位：<input name="sphase" size="8"  id="sphase'+i+'" type="text" value="'+data.specialservicecontrol[i].prephaseno+'" /></div>';
        	       tbSpecialControlInfo+= '<div style="padding-left: 0px;" id="intersection_forward_'+i+'"> 开启时间：'+data.specialservicecontrol[i].prephasetime+'</div>';
        	       tbSpecialControlInfo+= '<div style="padding-left: 0px;" id="intersection_time_'+i+'">结束时间：'+data.specialservicecontrol[i].prephaseclosetime+'</div></td>';
        	       count++;
        	       if(count==6)
        	       {
        	          break;
        	       }
        	     }
        	 
        	      $("#crossroad").append(tbCrossRoad);
        		  $("#crossinfo").append(tbCrossInfo);
        		  $("#SpecialControlInfo").append(tbSpecialControlInfo);
        	    }
        	      
        	});
        	
	   }
	   function LoadBaseInfo()
	   {
	       $.post("speciallinemanage!LoadJsonBusiness.action?LINEID="+$("#lineid").val(),function(data)
       		{
       		     countTime = data.passsecond;
       		     $("#stask").append(data.name+"<br/>开始时间:"+data.starttime+"<br/>结束时间:"+data.endtime);

       		     for(var i=0;i<data.rows.length;i++)
       		     {
       		         specialLineInfo+=data.rows[i].crossname+"  "
       		         if(i%3==0)
       		         {
       		           specialLineInfo+="<br/>";
       		         }
       		     }
       		     $("#scross").append(specialLineInfo+"</span>");
       		     timer= setInterval(countTimeFun, 1000);
       		});
	   }
	   function countTimeFun()
	   {
	       $("#countTime").empty();
	       $("#countTime").append(countTime);
	       countTime--;
	       if(countTime==0)
	       {
	         clearInterval(timer);
	       }
	   }
	   function saveInfo()
	   {
	       jsonObjects='';
	       for(var i=0; i<sdata.specialservicecontrol.length;i++)
            {
        	      var sphase= $('#sphase'+i).attr('value')
	     		  jsonObjects+="{'prephaseno':"+sphase+",'prephasetime':"+sdata.specialservicecontrol[i].prephasetime+",'prephaseclosetime':"+sdata.specialservicecontrol[i].prephaseclosetime;
              	  jsonObjects+=",'signalid':"+sdata.specialservicecontrol[i].sigid+"},";
            }
             jsonObjects=jsonObjects.substring(0,jsonObjects.length-1);
             jsonObjects+="]}";
             jsonarr="{'specialservicecontrol': ["+jsonObjects;
             
             alert(jsonarr);
             var url = 'speciallinecontrol!Add.action?LINEID='+$("#lineid").val();
     		 var params = {
			   jsonObjects:jsonarr                    
     	     };
     	     $.post(url, params,function(){alert('保存成功。')});
            
	   }
	</script>
</html>
