<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<%
	String path = request.getContextPath();
	String basePath = request.getScheme() + "://"
			+ request.getServerName() + ":" + request.getServerPort()
			+ path + "/";
%>
<!DOCTYPE html>
<html>
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=GB2312">

		<script type="text/javascript"
			src="../../../js/Dragsortable/js/jquery.sortable.js"></script>
		<!--<script type="text/javascript"
			src="../../../jeasyui/jquery.easyui.min.js"></script>-->
		<style type="text/css">
.ok {
	background: url(../../../Image/Enable24.png) no-repeat;
	cursor: pointer;
	width: 24px;
	height: 24px;
}
.ok1 {
	background: url(../../../Image/train.png) no-repeat;
	cursor: pointer;
	width: 40px;
	height: 40px;
}
.ok2 {
	background: url(../../../Image/bus.png) no-repeat;
	cursor: pointer;
	width: 40px;
	height: 40px;
}
.ok3 {
	background: url(../../../Image/hand.png) no-repeat;
	cursor: pointer;
	width: 40px;
	height: 40px;
}

.del {
	background: url(../../../Image/Disable24.png) no-repeat;
	cursor: pointer;
	width: 24px;
	height: 24px;
}
</style>
	</head>
	<body>
		<table align="center" cellpadding="0" cellspacing="0" border="0"
			style="margin: 0; padding: 0; width: 100%;">
			<tr>
				<td style="padding: 4px;">
					优先模块:
					<br />
					<div style="padding-top:2px;">
						<img id="imgIntegrade" src="../../../Image/line.png" alt=""
							width="595px" height="1px" />
					</div>
					<table align="center" cellpadding="0" cellspacing="0" border="0"
						style="margin: 4px;">
						<tr>
							<td style="width: 125px">
								是否激活火车优先模块
							</td>
							<td id="tdTrain" onclick="checkChange(this.id);"
								style="width: 50px">
								<input id="ck1" type="hidden" />
							</td>
							<td style="width: 125px">
								是否激活公交优先模块
							</td>
							<td id="tdBus" onclick="checkChange(this.id);"
								style="width: 50px">
								<input id="ck2" type="hidden" />
							</td>
							<td style="width: 125px">
								是否激活手持优先模块
							</td>
							<td id="tdGuard" onclick="checkChange(this.id);"
								style="width: 50px">
								<input id="ck3" type="hidden" />
							</td>
						</tr>
					</table>
				</td>
			</tr>
			<tr>
				<td style="padding: 4px">
					手持模块角色优先列表:
					<br />
					<div style="padding-top:2px;">
						<img id="imgIntegrade" src="../../../Image/line.png" alt=""
							width="595px" height="1px" />
					</div>
					<div style="padding: 4px;padding-boottom:8px">
						<table id="ttlist">
						</table>
					</div>
				</td>
			</tr>
			<tr>
				<td>
					<div class="bottomButton">
						<div style="float: left;">
							<a href="javascript:save()" class="button" style="width: 70px;"><span
								class="book icon"></span>保&nbsp;&nbsp;存</a>
							<a href="javascript:CloseWin()" class="button"
								style="width: 70px;"><span class="cross icon"></span>取&nbsp;&nbsp;消</a>
						</div>
						<div style="float: left; padding-left: 25px;">
							<img src="../../../Image/groupLine.png" alt="" />
						</div>
						<div style="float: left; margin-left: -15px">
							<a href="javascript:readinfo()" class="button"
								style="width: 70px;"><span class="ReadSignal icon"></span>读&nbsp;&nbsp;取</a>
							<a href="javascript:writeinfo()" class="button"
								style="width: 70px;"><span class="CallSend icon"></span>下&nbsp;&nbsp;发</a>
						</div>
					</div>
				</td>
			</tr>
		</table>
	</body>
	<script type="text/javascript">
	
    function checkChange(id){
    	if(id=="tdTrain"){
	    	if(document.getElementById("ck1").vlaue=="1"){
	    		document.getElementById("ck1").vlaue="0";
				document.getElementById("tdTrain").className="del";
			} else{
	    		document.getElementById("ck1").vlaue="1";
				document.getElementById("tdTrain").className="ok1";
			}
		} else if(id=="tdBus"){
	    	if(document.getElementById("ck2").vlaue=="1"){
	    		document.getElementById("ck2").vlaue="0";
				document.getElementById("tdBus").className="del";
			}else{
	    		document.getElementById("ck2").vlaue="1";
				document.getElementById("tdBus").className="ok2";
			}
		}else if(id=="tdGuard"){
	    	if(document.getElementById("ck3").vlaue=="1"){
	    		document.getElementById("ck3").vlaue="0";
				document.getElementById("tdGuard").className="del";
			}else{
	    		document.getElementById("ck3").vlaue="1";
				document.getElementById("tdGuard").className="ok3";
			}
		}	
    }
    
	function ableFormatter(value){  
    	var s;
    	if(value=='1') {
			s ='<img src="../../../Image/Enable32.png" style="width:24px;height:24px;"/>';
        } else {
        	s ='<img src="../../../Image/Disable32_1.png" style="width:24px;height:24px;"/>';
        }
        return s;
    }
    var typedata = [
		    {typeid:'1',typename:'角色1'},
		    {typeid:'2',typename:'角色2'},
		    {typeid:'3',typename:'角色3'},
		    {typeid:'4',typename:'角色4'},
		    {typeid:'5',typename:'角色5'},
		    {typeid:'6',typename:'角色6'},
		    {typeid:'7',typename:'角色7'},
		    {typeid:'8',typename:'角色8'},
		    {typeid:'9',typename:'角色9'},
		    {typeid:'10',typename:'角色10'},
		    {typeid:'11',typename:'角色11'},
		    {typeid:'12',typename:'角色12'},
		    {typeid:'13',typename:'角色13'},
		    {typeid:'14',typename:'角色14'}
		];		
			
	function typeFormatter(value){
		for(var i=0; i<typedata.length; i++){
			if (typedata[i].typeid == value) return typedata[i].typename;
		}
		return value;
	}
	
	var delindex;
	function createtable(){
		var lastIndex;
		$('#ttlist').datagrid({
		  	rownumbers:true,
			singleSelect:true,
			width:588,
			height:300,
			columns:[[  
				{field:'isenable',hidden:true},				
				{field:'haswrite',hidden:true},
				{field:'itemid',title:'id',width:40,hidden:true},
	            {field:'seq',title:'优先顺序',width:40,hidden:true},
	            {
	            	field:'codeno',
	            	title:'手持角色名称',
	            	formatter:typeFormatter,
	            	width:400
	            },{
	            	field:'available',
		            title:'激活',
		            width:140,
		            formatter:ableFormatter,  
		            editor:{
		            	type:'checkbox',
		            	options:{
		            		on:'1',
		            		off:'0'
		            	}
		            }
		        }]],
			toolbar:[{
				text:'上移',
				iconCls:'layout-button-up',
				handler:function(){
				  var row = $('#ttlist').datagrid('getSelected');
					if (row){
							flag=1;
							var index = $('#ttlist').datagrid('getRowIndex', row);
							if (index!=0){
							delindex = index+1;
							index=index-1;
							$('#ttlist').datagrid('insertRow',
							{
								index: index,	// index start with 0
								row: {
									isenable:row.isenable,
									codeno:row.codeno,
									haswrite:row.haswrite,
									itemid:row.itemid,
									seq:row.seq,
									available:row.available,
									phaseno:row.phaseno,
									codeno:row.codeno
								}
							});
							lastIndex = index;
							$('#ttlist').datagrid('deleteRow', delindex);
							$('#ttlist').datagrid('selectRow',index);						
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
					var row = $('#ttlist').datagrid('getSelected');
					if (row){
						var index = $('#ttlist').datagrid('getRowIndex', row);
						var rows=$('#ttlist').datagrid('getData');
						if (index!=rows.total-1){
							delindex = index;
							index=index+2;
							$('#ttlist').datagrid('insertRow',
							{
								index: index,	// index start with 0
								row: {
									isenable:row.isenable,
									codeno:row.codeno,
									haswrite:row.haswrite,
									itemid:row.itemid,
									seq:row.seq,
									available:row.available,
									phaseno:row.phaseno,
									codeno:row.codeno
								}
							});
							lastIndex = index;
							$('#ttlist').datagrid('deleteRow', delindex);
							$('#ttlist').datagrid('selectRow', lastIndex-1);
						}
						else{
							alert('最后一行不允许下移！');
						}
					}
				}
			}],
			onBeforeLoad:function(){
				$(this).datagrid('rejectChanges');
			},
			onClickRow:function(rowIndex){
				if (lastIndex != rowIndex){
					$('#ttlist').datagrid('endEdit', lastIndex);
					$('#ttlist').datagrid('beginEdit', rowIndex);
				}
				lastIndex = rowIndex;
			}
		});
	}
	
	var SIGID;
	function fillpage(){
		$.post("signalcontrolseq!LoadJsonList.action?SIGID=" + SIGID, 
			function(data) {
			$('#ttlist').datagrid("loadData",data);
			if(data.trainFirst=="1"){
				document.getElementById("ck1").vlaue="1";
				document.getElementById("tdTrain").className="ok1";
			}else{ 
				document.getElementById("ck1").vlaue="0";
				document.getElementById("tdTrain").className="del";
			}
			if(data.busFirst=="1"){
				document.getElementById("ck2").vlaue="1";
				document.getElementById("tdBus").className="ok2";
			}else{
				document.getElementById("ck2").vlaue="0";
				document.getElementById("tdBus").className="del";
			}
			if(data.guardFirst=="1"){
				document.getElementById("ck3").vlaue="1";
				document.getElementById("tdGuard").className="ok3";
			}else{
				document.getElementById("ck3").vlaue="0";
				document.getElementById("tdGuard").className="del";
			}
		});
	}
	$(function(){
        SIGID = <%=request.getParameter("SIGID")%>			
		createtable();
		createtable();		
		fillpage();
	});
	
	function save() {
		submit();
		$('#winEdit').window('close');
	}
	function CloseWin() {
		$('#winEdit').window('close');
	}
	function submit() {
		var trainFirst=0;
		var busFirst=0;
		var guardFirst=0;
			
		if(document.getElementById("ck1").vlaue=="1")trainFirst=1;
		if(document.getElementById("ck2").vlaue=="1")busFirst=1;
		if(document.getElementById("ck3").vlaue=="1")guardFirst=1;
		
		var rows = $("#ttlist").datagrid("getRows"); 
		var seq;
		postPbjects = '{ "signalcontrolseq":'+'['
		for(var i=0;i<rows.length;i++){
			seq=i+1;
			if(i==0)
			postPbjects += '{"itemid":"'+rows[i].itemid+'","seq":"'+seq+'","isenable":"'+rows[i].isenable+'","codeno":"'+rows[i].codeno+'","phaseno":"'+rows[i].phaseno+'","haswrite":"'+rows[i].haswrite+'","available":"'+rows[i].available+'" }';
			else
				postPbjects += ',{"itemid":"'+rows[i].itemid+'","seq":"'+seq+'","isenable":"'+rows[i].isenable+'","codeno":"'+rows[i].codeno+'","phaseno":"'+rows[i].phaseno+'","haswrite":"'+rows[i].haswrite+'","available":"'+rows[i].available+'" }';
		}
		postPbjects += '],'+
		'"trainFirst":"'+trainFirst+'","busFirst":"'+busFirst+'","guardFirst":"'+guardFirst+
		'"}';
		var url = 'signalcontrolseq!Update.action?SIGID='+ SIGID;
		var params = {
			jsonObjects: postPbjects
		};
		$.post(url, params);
	}

	function readinfo(){		
        SIGID = <%=request.getParameter("SIGID")%>			
		createtable();
		createtable();		

		$.post("communication!ReadSignalPriorityControl.action?SIGID=" + SIGID, 
			function(data) {
			var result = (data.success=='ok'?'读取信号机成功':'读取信号机失败');
			if (data.success=='ok'){
				fillpage();
			}
			alert(result);
			
		});
	}
	
	function writeinfo(){
		var trainFirst=0;
		var busFirst=0;
		var guardFirst=0;
			
		if(document.getElementById("ck1").vlaue=="1")trainFirst=1;
		if(document.getElementById("ck2").vlaue=="1")busFirst=1;
		if(document.getElementById("ck3").vlaue=="1")guardFirst=1;
		
		var rows = $("#ttlist").datagrid("getRows"); 
		var seq;
		postPbjects = '{ "signalcontrolseq":'+'['
		for(var i=0;i<rows.length;i++){
			seq=i+1;
			if(i==0)
			postPbjects += '{"itemid":"'+rows[i].itemid+'","codeno":"'+rows[i].codeno+'","seq":"'+seq+'","isenable":"'+rows[i].isenable+'","codeno":"'+rows[i].codeno+'","phaseno":"'+rows[i].phaseno+'","haswrite":"'+rows[i].haswrite+'","available":"'+rows[i].available+'" }';
			else
				postPbjects += ',{"itemid":"'+rows[i].itemid+'","codeno":"'+rows[i].codeno+'","seq":"'+seq+'","isenable":"'+rows[i].isenable+'","codeno":"'+rows[i].codeno+'","phaseno":"'+rows[i].phaseno+'","haswrite":"'+rows[i].haswrite+'","available":"'+rows[i].available+'" }';
		}
		postPbjects += '],'+
		'"trainFirst":"'+trainFirst+'","busFirst":"'+busFirst+'","guardFirst":"'+guardFirst+
		'"}';
		
		var url = 'communication!WriteSignalPriorityControl.action?SIGID='+ SIGID;
		var params = {
			jsonObjects: postPbjects
		};
		//alert(postPbjects);
		$.post(url, params, function(data) {      	
			var result = (data.success=='ok'?'写入信号机成功':'写入信号机失败');
			alert(result);
		});
	}
	
	</script>
</html>
