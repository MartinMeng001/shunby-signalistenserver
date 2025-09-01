<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<%
	String path = request.getContextPath();
%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
	<head>
		<title>相位相序库</title>		
	<script type="text/javascript" src="../../../js/slide.js"></script>
	<script type="text/javascript" src="../../../js/Dragsortable/js/jquery.sortable.js"></script>
	<link rel="stylesheet" href="../../../jeasyui/thems/gray/easyui.css" type="text/css"></link>
	<link rel="stylesheet" href="../../../jeasyui/thems/icon.css" type="text/css"></link>
	<link rel="stylesheet" href="../../../CSS/jeasyui.css" type="text/css"></link>
    <link rel="stylesheet" href="../../../CSS/Common.css" type="text/css"></link>
    <link rel="stylesheet" href="../../../CSS/css3buttons.css" type="text/css"></link>
	<script type="text/javascript" src="../../../jeasyui/jquery-1.7.2.min.js"></script>
	<script type="text/javascript" src="../../../jeasyui/jquery.easyui.min.js"></script>
	<script type="text/javascript" src="../../../jeasyui/datagrid-scrollview.js"></script>	
    <SCRIPT src="../../../js/common.js"  type="text/javascript"></SCRIPT>
    
		<style type="text/css">
.gbin1-list {
	list-style: none;
	padding: 0;
	margin: 0;
}

.gbin1-list li {
	line-height: 80px;
	float: left;
	width: 80px;
	height: 80px;
	text-align: center;
	margin: 10px;
	font-family: arial;
	background: url(../../../Image/map_crossroad80x80.png) no-repeat;
	color: #FFF;
	padding: 0px;
}
</style>
	</head>
	<body style="background:#ffffff">
		<table cellpadding="0" cellspacing="0" border="0" style="height:100%;width:100%">
			<tr>
				<td class="windownLeftArea">
					<div  class="easyui-tabs"
						style="width: 650px; height: 440px;">
						<div  style="padding: 20px">
							<table width="500" border="0" cellspacing="0" cellpadding="0">
								<tr>
									<td>
										相位相库库名:
									</td>
									<td colspan="3">
										<input type="text" id="name" name="name"/>
									</td>
								</tr>
								<tr>
									<td class="emptyRowHeight" colspan="2"></td>
								</tr>
								<tr>
									<td>
										路口形状:
									</td>
									<td colspan="3">
										    <input type="radio" checked="checked" name="shape" value="1" id="shape1"/><img src="../../../Image/Intersection/lukou_01.jpg"/>											
											<input type="radio" name="shape" value="2" id="shape2"/><img src="../../../Image/Intersection/lukou_02.jpg"/>
											<input type="radio" name="shape" value="3" id="shape3"/><img src="../../../Image/Intersection/lukou_03.jpg"/>											
											<input type="radio" name="shape" value="4" id="shape4"/><img src="../../../Image/Intersection/lukou_04.jpg"/>	
											<input type="radio" name="shape" value="5" id="shape5"/><img src="../../../Image/Intersection/lukou_05.jpg"/>											
											<input type="radio" name="shape" value="6" id="shape6"/><img src="../../../Image/Intersection/lukou_06.jpg"/>
											<input type="radio" name="shape" value="7" id="shape7"/><img src="../../../Image/Intersection/lukou_07.jpg"/>		
									</td>
								</tr>
									<tr>
									<td class="emptyRowHeight" colspan="2"></td>
								</tr>
									<tr>
									<td>
										控制策略:
									</td>
									<td colspan="3">
										<input type="text" id="strategyTitle" name="strategyTitle"/>
									</td>
								</tr>
								<tr>
									<td class="emptyRowHeight" colspan="2"></td>
								</tr>
								<tr>
									<td>
										设置相位:
									</td>
									<td colspan="3">
										<div class="annunciator_show">

											<div class="annunciator_show_direction1" id="leftDirection1"></div>
											<div class="annunciator_show_direction2" id="leftDirection2"></div>
											<div class="annunciator_show_direction3" id="leftDirection3"></div>
											<div class="annunciator_show_direction4" id="leftDirection4"></div>

											<div class="annunciator_showright_direction1"
												id="rightDirection1"></div>
											<div class="annunciator_showright_direction2"
												id="rightDirection2"></div>
											<div class="annunciator_showright_direction3"
												id="rightDirection3"></div>
											<div class="annunciator_showright_direction4"
												id="rightDirection4"></div>

											<div class="annunciator_shownorth_direction1"
												id="northDirection1"></div>
											<div class="annunciator_shownorth_direction2"
												id="northDirection2"></div>
											<div class="annunciator_shownorth_direction3"
												id="northDirection3"></div>
											<div class="annunciator_shownorht_direction4"
												id="northDirection4"></div>

											<div class="annunciator_showsouth_direction1"
												id="southDirection1"></div>
											<div class="annunciator_showsouth_direction2"
												id="southDirection2"></div>
											<div class="annunciator_showsouth_direction3"
												id="southDirection3"></div>
											<div class="annunciator_showsouth_direction4"
												id="southDirection4"></div>
										</div>
									</td>
								</tr>
								<tr>
									<td class="emptyRowHeight" colspan="2"></td>
								</tr>
								<tr>
									<td colspan="4" style="padding-right: 10px">
										<a class="button"><span class="Add icon"></span>增加相位</a>
										<a class="button"><span class="Del icon"></span>删除相位</a>
										<a class="button" href="javascript:callsubmit()"><span class="book icon"></span>保存相位</a>
									</td>
								</tr>
								<tr>
									<td class="emptyRowHeight" colspan="2"></td>
								</tr>
								<tr>
									<td colspan="4">
										<section>
										<ul class="gbin1-list">
											<li>

											</li>
											<li>

											</li>
											<li>
											</li>
										</ul>
										</section>
									</td>
								</tr>
							</table>
						</div>						
					</div>
				</td>				
			</tr>
		</table>
	</body>
	
	<script>
	/*$('.gbin1-list').sortable().bind(
			'sortupdate'
	);*/
  </script>
	<script type="text/javascript">
	var type=<%=request.getParameter("type")%>		
	function editInit(){	     
	      var id=<%=request.getParameter("id")%>
		  $.post("stagetablelab!LoadJsonBusiness.action?LABID="+id,function(data)
           {        
                   document.getElementById("name").value=data.name;
                   document.getElementById("strategyTitle").value = data.strategytitle;
                    $('#shape'+data.shape).attr("checked","checked");
                   //todo:显示data.rows里的nlight,elight,slight,wlight,seq                   
                   
           });  
	}
	

    function callsubmit() {    			
	            var name =document.getElementById("name").value;
	            var strategyTitle =document.getElementById("strategyTitle").value;
	            var shape = $("input[type='radio']:checked").val();
	            var url;
	            if(name=="") alert("请填写相位相序库名");
	            else if(strategyTitle=="") alert("请填写控制策略");
	            else{
			        var postPbjects;   
			        if(type==null)   
			        {
			        	postPbjects = '{"name":"'+name+'","strategytitle":"'+strategyTitle+'","shape":"'+shape+'"';
						postPbjects += ',"stagetableitem":'+'['
						postPbjects += '{"nlight":"1", "elight":"1", "slight":"1", "wlight":"1", "seq":"1" }'
						postPbjects += ',{"nlight":"1","elight":"1","slight":"1","wlight":"1","seq":"1" }'
						postPbjects += ']'+'}';
						url = 'stagetablelab!Add.action';
			        }
			        else if(type=="edit")
			        {
			            var id=<%=request.getParameter("id")%>
			        	postPbjects = '{"id":"'+id+'","name":"'+name+'","strategytitle":"'+strategyTitle+'","shape":"'+shape+'"';
						postPbjects += ',"stagetableitem":'+'['
						postPbjects += '{"nlight":"1", "elight":"1", "slight":"1", "wlight":"1", "seq":"1" }'					
						postPbjects += ',{"stageid":"323","nlight":"2", "elight":"1", "slight":"1", "wlight":"1", "seq":"1" }'
						postPbjects += ',{"stageid":"324","nlight":"3","elight":"1","slight":"1","wlight":"1","seq":"1" }'
						postPbjects += ']'+'}';
						url = 'stagetablelab!Update.action?LABID='+id;
			        }	
			        //todo:取出设置的内容，赋予上述字符串值，如果是更新从表，就是已经存在stageid":"1"或stageid":"2"的，要加上"stageid":id
			        //todo:如果是新增的，增不用拼"stageid"           
					alert(postPbjects)
					var params = {
						jsonObjects: postPbjects
					};
					$.post(url, params);
				}
			}	
	//编辑测试页面格式:http://localhost:8080/SMP/page/Control/SignalLab/PhaseSequenceLab.jsp?type=edit&id=322
	$("document").ready(function() {	
	     if(type=="edit")
	     {	       
	     	editInit();
	     }
	    
		$("#leftDirection1").toggle(function() {
		    $(this).removeClass("annunciator_show_direction1");
			$(this).addClass("redannunciator_show_direction1");
		}, function() {
		    $(this).removeClass("redannunciator_show_direction1");
			$(this).addClass("annunciator_show_direction1");
		});
		
		$("#leftDirection2").toggle(function() {
		    $(this).removeClass("annunciator_show_direction2");
			$(this).addClass("redannunciator_show_direction2");
		}, function() {
		    $(this).removeClass("redannunciator_show_direction2");
			$(this).addClass("annunciator_show_direction2");
		});
		
		$("#leftDirection3").toggle(function() {
		    $(this).removeClass("annunciator_show_direction3");
			$(this).addClass("redannunciator_show_direction3");
		}, function() {
		    $(this).removeClass("redannunciator_show_direction3");
			$(this).addClass("annunciator_show_direction3");
		});
		

		$("#leftDirection4").toggle(function() {
		    $(this).removeClass("annunciator_show_direction4");
			$(this).addClass("redannunciator_show_direction4");
		}, function() {
		    $(this).removeClass("redannunciator_show_direction4");
			$(this).addClass("annunciator_show_direction4");
		});
		
		
		$("#rightDirection1").toggle(function() {
		    $(this).removeClass("annunciator_showright_direction1");
			$(this).addClass("redannunciator_showright_direction1");
		}, function() {
		    $(this).removeClass("redannunciator_showright_direction1");
			$(this).addClass("annunciator_showright_direction1");
		});
		
		$("#rightDirection2").toggle(function() {
		    $(this).removeClass("annunciator_showright_direction2");
			$(this).addClass("redannunciator_showright_direction2");
		}, function() {
		    $(this).removeClass("redannunciator_showright_direction2");
			$(this).addClass("annunciator_showright_direction2");
		});
		$("#rightDirection3").toggle(function() {
		    $(this).removeClass("annunciator_showright_direction3");
			$(this).addClass("redannunciator_showright_direction3");
		}, function() {
		    $(this).removeClass("redannunciator_showright_direction3");
			$(this).addClass("annunciator_showright_direction3");
		});
		$("#rightDirection4").toggle(function() {
		    $(this).removeClass("annunciator_showright_direction4");
			$(this).addClass("redannunciator_showright_direction4");
		}, function() {
		    $(this).removeClass("redannunciator_showright_direction4");
			$(this).addClass("annunciator_showright_direction4");
		});
		
		
	   $("#northDirection1").toggle(function() {
		    $(this).removeClass("annunciator_shownorth_direction1");
			$(this).addClass("redannunciator_shownorth_direction1");
		}, function() {
		    $(this).removeClass("redannunciator_shownorth_direction1");
			$(this).addClass("annunciator_shownorth_direction1");
		});
		 $("#northDirection2").toggle(function() {
		    $(this).removeClass("annunciator_shownorth_direction2");
			$(this).addClass("redannunciator_shownorth_direction2");
		}, function() {
		    $(this).removeClass("redannunciator_shownorth_direction2");
			$(this).addClass("annunciator_shownorth_direction2");
		});
		 $("#northDirection3").toggle(function() {
		    $(this).removeClass("annunciator_shownorth_direction3");
			$(this).addClass("redannunciator_shownorth_direction3");
		}, function() {
		    $(this).removeClass("redannunciator_shownorth_direction3");
			$(this).addClass("annunciator_shownorth_direction3");
		});
		 $("#northDirection4").toggle(function() {
		    $(this).removeClass("annunciator_shownorht_direction4");
			$(this).addClass("redannunciator_shownorht_direction4");
		}, function() {
		    $(this).removeClass("redannunciator_shownorht_direction4");
			$(this).addClass("annunciator_shownorht_direction4");
			                  
		});
		
		 $("#southDirection1").toggle(function() {
		    $(this).removeClass("annunciator_showsouth_direction1");
			$(this).addClass("redannunciator_showsouth_direction1");
		}, function() {
		    $(this).removeClass("redannunciator_showsouth_direction1");
			$(this).addClass("annunciator_showsouth_direction1");
		});
		  $("#southDirection2").toggle(function() {
		    $(this).removeClass("annunciator_showsouth_direction2");
			$(this).addClass("redannunciator_showsouth_direction2");
		}, function() {
		    $(this).removeClass("redannunciator_showsouth_direction2");
			$(this).addClass("annunciator_showsouth_direction2");
		});
		 $("#southDirection3").toggle(function() {
		    $(this).removeClass("annunciator_showsouth_direction3");
			$(this).addClass("redannunciator_showsouth_direction3");
		}, function() {
		    $(this).removeClass("redannunciator_showsouth_direction3");
			$(this).addClass("annunciator_showsouth_direction3");
		});
		 $("#southDirection4").toggle(function() {
		    $(this).removeClass("annunciator_showsouth_direction4");
			$(this).addClass("redannunciator_showsouth_direction4");
		}, function() {
		    $(this).removeClass("redannunciator_showsouth_direction4");
			$(this).addClass("annunciator_showsouth_direction4");
		});
		
	})
</script>
</html>
