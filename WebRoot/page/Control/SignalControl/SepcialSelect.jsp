<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<%
	String path = request.getContextPath();
	String basePath = request.getScheme()+"://"+request.getServerName()+":"+request.getServerPort()+path+"/";
%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
	<head>	
	</head>

	<body  style="margin: 0; padding: 0;">
		<div id="WinDiv" class="EditMain" title="特殊时段选择"
			style="width:100%; vertical-align: top;">
			<div style="clear: both;"></div>
			<div id="winpage" class="alldiv">
				<table id="tbSpecial" style="width: 780px; border: 1px solid #D3D3D3;"
					cellpadding="0" cellspacing="0"></table>
			</div>
			<div class="bottomButton">
				<a href="javascript:Select()" class="button" style="width: 70px;"><span 
					class="Select icon"></span>选&nbsp;&nbsp;择</a>
			</div>
		</div>
	</body>
<script type="text/javascript">
	$(function() {
		CreateSelectTable();
		LoadSelectData();
	  });

	function timeFormatter(value){
		var time;
		var hour;
		var minute;
		var second;
		time=value;
		
		hour=time.split(":")[0];
		minute=time.split(":")[1];
		second=time.split(":")[2];
		if (parseInt(hour)<10){
			hour='0'+hour;
		}
		if (parseInt(minute)<10){
			minute='0'+minute;
		}
		if (parseInt(second)<10){
			second='0'+second;
		}
		var retime;
		retime = hour+':'+minute+':'+second;
		return retime;
	}
	function dateFormatter(value,row,index){
		var date;
		date=row.month+'月'+row.day+'日';
		return date;
	}
	function CreateSelectTable() {
		$('#tbSpecial').datagrid({
			nowrap : true,//是否只显示一行，即文本过多是否省略部分。   
			striped : true,
			height : 420,
			columns : [ [ {
				field : 'specialperiodid',
				sortable : true,
				hidden : true,
			},{
				width : 20,
				checkbox :true,
			},{
				field : 'specialperiodtitle',
				title : '特殊时段',
				width : 200,
				sortable : true
			}, {
				field : 'day',
				title : '日期',
				width : 200,
				sortable : true,
				formatter:dateFormatter,
			}, {
				field : 'timefrom',
				title : '开始时间',
				width : 170,
				sortable : true,
				formatter:timeFormatter,
			}, {
				field : 'timeto',
				title : '终止时间',
				width : 170,
				sortable : true,
				formatter:timeFormatter,
			}, {
				field : 'month',
				width : 200,
				sortable : true,
				hidden : true,
			}] ],
			pagination : false,
			rownumbers : false,
			singleSelect : false
		});
	}
	function LoadSelectData(){
		var url = 'speriod!LoadJsonList.action';
		$.post(url, function(data) {
			$('#tbSpecial').datagrid("loadData", data);
		});
	}
	var isExist =0;
	 var edindex;
	function Select() {
 		var rows = $('#tbSpecial').datagrid('getChecked');
 		for (var i=0;i<rows.length;i++){
 			var day = rows[i].day;
 			var month = rows[i].month;
 			var timefrom = rows[i].timefrom;
 			var timeto = rows[i].timeto;
 			var name = rows[i].specialperiodtitle;

 			
 			var hourfrom;
			var minutefrom;
			var secondfrom;
			hourfrom=timefrom.split(":")[0];
			minutefrom=timefrom.split(":")[1];
			secondfrom=timefrom.split(":")[2];
			if (parseInt(hourfrom)<10){
				hourfrom='0'+hourfrom;
			}
			if (parseInt(minutefrom)<10){
				minutefrom='0'+minutefrom;
			}
			if (parseInt(secondfrom)<10){
				secondfrom='0'+secondfrom;
			}
			
			var hourto;
			var minuteto;
			var secondto;
			hourto=timeto.split(":")[0];
			minuteto=timeto.split(":")[1];
			secondto=timeto.split(":")[2];
			if (parseInt(hourto)<10){
				hourto='0'+hourto;
			}
			if (parseInt(minuteto)<10){
				minuteto='0'+minuteto;
			}
			if (parseInt(secondto)<10){
				secondto='0'+secondto;
			}
			
			 isExist =0;
			    var getdatas = $('#ttdayplan').datagrid('getData');
			    
			    for(var k=0;k<getdatas.rows.length;k++)
			    {
			        if(name == getdatas.rows[k].name)
			        {
				        alert("已经存在名称为"+name+"的时段了");
				        isExist =1;
				        break;
			        }
			        
			    }
			    
			    if(isExist==0)
			    {		 
			        edindex= emptyIndex+i;  		 	
			    	setNotEdit(edindex,"name",name);
				   	SetDayplan(edindex,"startmonth",month);
				   	SetDayplan(edindex,"startday",day);
				   	SetDayplan(edindex,"starthour",hourfrom);
				   	SetDayplan(edindex,"startminute",minutefrom);
				   	SetDayplan(edindex,"startsecond",secondfrom);
				   	SetDayplan(edindex,"endmonth",month);
				   	SetDayplan(edindex,"endday",day);
				   	SetDayplan(edindex,"endhour",hourto);
				   	SetDayplan(edindex,"endminute",minuteto);
				   	SetDayplan(edindex,"endsecond",secondto);
			   	}

 		}
		$('#winSelect').window('close');
    }
</script>
</html>

