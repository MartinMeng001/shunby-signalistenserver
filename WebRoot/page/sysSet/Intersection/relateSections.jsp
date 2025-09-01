<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<%
	String path = request.getContextPath();
%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
	<head>
		<title>关联路段</title>
		<meta http-equiv="pragma" content="no-cache">
		<meta http-equiv="cache-control" content="no-cache">
		<meta http-equiv="expires" content="0">
		<meta http-equiv="keywords" content="keyword1,keyword2,keyword3">
		<meta http-equiv="description" content="This is my page">

	</head>
	<body>
		<table width="100%" border="0" cellspacing="0" cellpadding="0">
			<tr>
				<td class="emptyRowHeight" colspan="2">
				</td>
			</tr>
			<tr>
			    <td width="30px"></td>
				<td>
						<div>
							路口名称：
							<input id="txtCrossName" name="crossname" type="text"
								readonly="readonly" />
						</div>
				</td>
			</tr>
			<tr>
				<td class="emptyRowHeight" colspan="2">
				
				</td>
			</tr>
			<tr>
			    <td width="30px"></td>
				<td>
					<table id="tbrouteRelate">
					 
				    </table>
				</td>
			</tr>
		</table>
		<div class="bottomButton">
			<a href="javascript:save()" class="button" style="width:70px"><span class="book icon"></span>保&nbsp;&nbsp;存</a>
    		<a href="javascript:close()" class="button" style="width:70px"><span class="cross icon"></span>取&nbsp;&nbsp;消</a>
		</div>
	</body>
<script type="text/javascript">
   $(function(){
     intiBaseInfo();
     initInfo();
   });
   function intiBaseInfo()
   {
      $("#txtCrossName").val(crossname);
   }
  
   function isOut(val,row)
   {
     	  if(val==0)
		  {
			  return '<span>出口</span>';
		  }
		  if(val==1)
		  {
			  return '<span>入口 </span>';
		  }
		  
   }
   function formatdirectionInPage(val,row)
	{
		  if(val==1)
		  {
			  return '<span>北  </span>';
		  }
		  if(val==4)
		  {
			  return '<span>东 </span>';
		  }
		  if(val==7)
		  {
			  return '<span>南</span>';
		  }
		  if(val=='A')
		  {
			  return '<span>西 </span>';
		  }
	}
	
	var editIndex = undefined;
	var editeflag="save";
	var jsonObjects="";
	var jsonarr="";
	var rotedata;
	var lastindex;
	function initInfo()
	{
	   $.post("route!GetJsonDataForCombox.action",function(data)
        {  
         	  rotedata = data;
        	  LoadTabelInfo(rotedata);
        
        });
	}
	function routelFormatter(value){   

			for(var i=0; i<rotedata.length; i++){
				if (rotedata[i].routeid == value) return rotedata[i].rname;
			}
			return value;
		}
    function LoadTabelInfo(rotedata)
    {    
	  var params = {
            crossid:$("#crossid").val()
         }; 
      	$.post("cross!LoadJsonInit.action",params,function(data)
        {    
            $('#tbrouteRelate').datagrid({
						width:450,
						heigth:330,
						fitColumns:true,
						sortName:'direction',          
                        sortOrder:'desc', 
                        remoteSort: false,
						rownumbers:true,
						singleSelect:true,
						columns:[[  
						  			
						            {field:'itemid',title:'ID',hidden:true}, 
						            {field:'lanenum',title:'ID',hidden:true},
						            
        							{field:'direction',title:'方向',width:80,formatter: formatdirectionInPage
        							,  sorter:function(a,b){
										     return (a<b?1:-1);										   
										}},
        							{field:'isIn',title:'是否出口',width:100,formatter:isOut},
        							{field:'lenthtocenter',title:'距中心距离',width:100},
        							{field : 'routeid',
										title : '路段名称',
										width : 170,
										formatter:routelFormatter,
										editor:{
													type:'combobox',
													options:{
															  valueField:'routeid',  
                               								  textField:'rname',  
                              							      data:rotedata
															
												}
										}
									}
    							]],
							onClickRow : function(rowIndex, rowData) {
							           if(lastindex!=rowIndex){
										editIndex = rowIndex;
										lastindex  = rowIndex;
										$('#tbrouteRelate').datagrid('endEdit', lastindex);
										$('#tbrouteRelate').datagrid('beginEdit', rowIndex);}
										
									},
							toolbar : [  {
					iconCls : 'icon-save',
					handler : function() {
					   $('#tbrouteRelate').datagrid('acceptChanges');
						  
					}
				}, '-', {
					iconCls : 'icon-undo',
					handler : function() {
						$('#tbrouteRelate').datagrid('rejectChanges');
						
						editIndex = undefined;  
					}
				}

				]
			});
            $('#tbrouteRelate').datagrid("loadData",data);
        });
    }
    function endEditing() {
        if (editIndex != undefined) {
                var ed2 = $('#tbrouteRelate').datagrid('getEditor', {
                        index: editIndex,
                        field: 'routeid'
                });
                var routename = $(ed2.target).combobox('getText');
                $('#tbrouteRelate').datagrid('getRows')[editIndex]['routeid'] = $(ed2.target).combobox('getValue');
                $('#tbrouteRelate').datagrid('getRows')[editIndex]['rname'] = routename;
                $('#tbrouteRelate').datagrid('endEdit', editIndex);
            
                return true;
        }
         else {
                return false;
        }
}
function save()
	{
  
       var data = $('#tbrouteRelate').datagrid('getData');
             jsonObjects="";
             jsonarr="";
              for(var i=0;i<data.rows.length;i++){  
              
               var routeid= (data.rows[i].routeid!="" && data.rows[i].routeid!=undefined)?data.rows[i].routeid:"''";
               var itemid = (data.rows[i].itemid!="")?data.rows[i].itemid:"";
               var inchannel=(data.rows[i].inchannel!=""&&data.rows[i].inchannel!=undefined)?data.rows[i].inchannel:"''";
               var lenthtocenter = (data.rows[i].lenthtocenter!=""&&data.rows[i].lenthtocenter!=undefined)?data.rows[i].lenthtocenter:"''";
              
               	  if (i>0){
	                   jsonObjects+=',';
	               }
	               jsonObjects+='{"direction":"'+data.rows[i].direction+'","inchannel":"'+inchannel +'","routeid":"'+routeid+'"';
	               jsonObjects+=',"isin":"'+data.rows[i].isIn+ '","itemid":"'+itemid; 
	               jsonObjects+='","lanenum":"'+data.rows[i].lanenum+ '","lenthtocenter":"'+lenthtocenter+'"}'; 

               }
               
               jsonObjects+=']}';
               jsonarr='{"channelization": ['+jsonObjects;
        //alert(jsonarr); 
    	var url = 'cross!SetRouteLated.action';
     	var params = {
         	 crossid:$("#crossid").val(),
		    jsonObjects:jsonarr            
     	};

     $.post(url, params,'json');
     	$('#winEdit').window('close');
	}
 function close()
	{
   		$('#winEdit').window('close');
	}
</script>

	
</html>
