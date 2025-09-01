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
    <title>VMS诱导信息页面</title>
    <meta http-equiv="pragma" content="no-cache">
    <meta http-equiv="cache-control" content="no-cache">
    <meta http-equiv="expires" content="0">
    <meta http-equiv="keywords" content="keyword1,keyword2,keyword3">
    <meta http-equiv="description" content="This is my page">
    <link rel="stylesheet" href="../../../CSS/stylesheets/css3buttonsedit.css" type="text/css" />
    <!--<script type="text/javascript" src="../../../jeasyui/jquery.easyui.min.js"></script>-->
</head>
<script type="text/javascript">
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
        
        function imgFormatter(value){  
         	var s;       		
			s ='<img src="../../../Image/text_page.png" onclick="ShowTemplate()" height="24px" width="24px" />';            
            return s;
        }
		var lastIndex=0;
		var SIGID;
	
		$(function () {  	
				ReadXML();				
  			    SIGID=<%=request.getParameter("SIGID")%>
                document.getElementById("SIGID").value=SIGID;                
				$('#vms_list').datagrid({
						width:620,
						fitColumns:true,
						rownumbers:true,
						singleSelect:true,
						//autoRowHeight:false,
						height:360,
						columns:[[  
									{
						            	field:'available',
							            title:'激活',
							            width:50,
							            height:40,
							            formatter:ableFormatter,  
							            editor:{
							            	type:'checkbox',
							            	options:{
							            		on:'1',
							            		off:'0'
							            	}
							            }
							        },
						            {
						            	field:'content',
							            title:'内容',
							            width:500,
							            height:40,
							            editor:'textarea'
							        },
						            {
						            	field:'template',
							            height:70,
							            title:'模板',
							            formatter:imgFormatter	
							        }
    							]],
    						onClickRow: function(rowIndex, rowData)
    				        {
    				        	
    				          $('#vms_list').datagrid('endEdit', lastIndex);
						      $('#vms_list').datagrid('beginEdit', rowIndex);
    				          lastIndex = rowIndex;
    				        }
						});	
	       loaddata();
		});		
		
		function loaddata(){		
		   var url = 'signalvmscontent!LoadJsonList.action?SIGID=' + SIGID;			
			var params = {	
			};
			$.post(url, params, function(data) {
					$('#vms_list').datagrid({
						width:620,
						fitColumns:true,
						rownumbers:true,
						singleSelect:true,
						//autoRowHeight:false,
						height:360,
						columns:[[ {
						            	field:'available',
							            title:'激活',
							            width:50,
							            height:40,
							            formatter:ableFormatter,  
							            editor:{
							            	type:'checkbox',
							            	options:{
							            		on:'1',
							            		off:'0'
							            	}
							            }
							        },{
						            	field:'content',
							            title:'内容',
							            width:500,
							            height:40,
							            editor:'textarea'
							        },{
						            	field:'template',
							            height:70,
							            title:'模板',
							            formatter:imgFormatter							             
							        }
    							]],
    						onClickRow: function(rowIndex, rowData){    				        	
    				          $('#vms_list').datagrid('endEdit', lastIndex);
						      $('#vms_list').datagrid('beginEdit', rowIndex);
    				          lastIndex = rowIndex;
    				         // HideTemplate();
    				        }
						});					
			    $('#vms_list').datagrid("loadData",data);
			});	
		}
			
    function LoadXMLFile(xmlFile) {  
       var xmlDom = null;  
       if (window.ActiveXObject) {  
           xmlDom = new ActiveXObject("Microsoft.XMLDOM");  
           xmlDom.async = false;
           xmlDom.load(xmlFile); //如果用的是xml文件。  
       } else if (document.implementation && document.implementation.createDocument) {  
           var xmlhttp = new window.XMLHttpRequest();  
           xmlhttp.open("GET", xmlFile, false);  
           xmlhttp.send(null);  
           xmlDom = xmlhttp.responseXML.documentElement;//一定要有根节点(否则google浏览器读取不了)  
       } else {  
           xmlDom = null;  
       }  
       return xmlDom;  
    } 
          
    function ReadXML(){
       var xmlDoc = LoadXMLFile("../../../Resources/VMSXML/VMSTemplate.xml"); 
      
       var nodes = xmlDoc.getElementsByTagName("node");
       var maxRes = nodes.length;
      
       var xmlstr ="<table style=\"width:100%;\">";

       for (var i = 0; i < maxRes; i++) {       
           var ntitle = nodes[i].getElementsByTagName("title");
           var ncontent = nodes[i].getElementsByTagName("content");
           var title = ntitle[0].firstChild.nodeValue;
           var content = ncontent[0].firstChild.nodeValue;     
         
           xmlstr =xmlstr+"<tr><td onclick=\"GetTemplate(this)\">"+title+"<br>"+content+"<hr></td></tr>";   
       }
       
       xmlstr = xmlstr+"</table>";
      
       document.getElementById("templatediv").innerHTML = xmlstr;
    }   
    
    function GetTemplate(obj){
    	var tlcontent = $(obj).html().split('<br>')[1].replace("<hr>","");
        $('#vms_list').datagrid('getRows')[lastIndex]['content']=tlcontent;
        $('#vms_list').datagrid('refreshRow', lastIndex);
    }
    function ShowTemplate(){
    	document.getElementById("templatediv").style.display="block";
    } 
    function HideTemplate(){
    	document.getElementById("templatediv").style.display="none";
    } 
</script>
<body>
    <input type="hidden" name="SIGID" id="SIGID" />
    <div id="templatediv" onclick="HideTemplate()" style="display: none; width: 200px;
        position: absolute; z-index: 999; right: 100px; background-color: white; 
        border:1px solid gray;">
    </div>
    <div class="EditMain">
        <div class="emptyRowHeight">
            &nbsp;
        </div>
        <table align="center" cellpadding="0" cellspacing="0" border="0" style="margin: 0;
            padding: 0; width: 100%;">
            <tr>
                <td style="width: 6px;">
                    &nbsp;
                </td>
                <td valign="top">
                    <table id="vms_list">
                    </table>
						<div class="bottomButton">
							<div style="float: left;">
								<a href="javascript:SignalVMSContentsubmit()" class="button"
									style="width: 70px;"><span class="book icon"></span>保&nbsp;&nbsp;存</a>
								<a href="javascript:CloseWin()" class="button"
									style="width: 70px;"><span class="cross icon"></span>取&nbsp;&nbsp;消</a>
							</div>
							<div style="float: left; padding-left: 25px;">
								<img src="../../../Image/groupLine.png" alt="" />
							</div>
							<div style="float: left; margin-left: -15px">
								<a href="javascript:VMSRead()" class="button"
									style="width: 70px;"><span class="ReadSignal icon"></span>读&nbsp;&nbsp;取</a>
								<a href="javascript:VMSWrite()" class="button"
									style="width: 70px;"><span class="CallSend icon"></span>下&nbsp;&nbsp;发</a>
							</div>
						</div>
                </td>
            </tr>
        </table>
    </div>
</body>
<script type="text/javascript">
    function SignalVMSContentsubmit() {
        var tdata = $('#vms_list').datagrid('getData');
        var jsonObjects = '{"vms":[';
        for (var i = 0; i < tdata.rows.length; i++) {
            if (i > 0) {
                jsonObjects += ',';
            }
            jsonObjects += '{"content":"' + tdata.rows[i].content + '",';
            jsonObjects += '"available":"' + tdata.rows[i].available + '",';
            jsonObjects += '}';

        }
        jsonObjects += ']}';

        var url = 'signalvmscontent!Update.action?SIGID=' + SIGID;
        var params = {
            jsonObjects: jsonObjects
        };

        $.post(url, params);
        //ShowSingleList();
        CloseWin();
    }
	
	function VMSRead(){
		var jsonObjects;
		var postPbjects;
		var tdata = $('#vms_list').datagrid('getData');
		
        postPbjects = '{"vms":[';
        for (var i = 0; i < tdata.rows.length; i++) {
            if (i > 0) {
                postPbjects += ',';
            }
            postPbjects += '{"content":"' + tdata.rows[i].content + '",';
            postPbjects += '"available":"' + tdata.rows[i].available + '",';
            postPbjects += '}';
        }
        postPbjects += ']}';
            
        var url = 'communication!ReadVMS.action?SIGID='+SIGID ;
        var params = {
            jsonObjects: postPbjects
        };
        $.post(url, params,function (data) {
			//alert(data.success);
            $('#vms_list').datagrid("loadData",data);   
            //alert(JSON.stringify(data));	
			var result = (data.success=="ok"?"读取信号机成功":"读取信号机失败");
			alert(result);
        });
	}
	
	function VMSWrite(){
		var jsonObjects;
		var postPbjects;
		var tdata = $('#vms_list').datagrid('getData');
		
        postPbjects = '{"vms":[';

        for (var i = 0; i < tdata.rows.length; i++) {
            if (i > 0) {
                postPbjects += ',';
            }
            postPbjects += '{"content":"' + tdata.rows[i].content + '",';
            postPbjects += '"available":"' + tdata.rows[i].available + '",';
            postPbjects += '}';
        }
        postPbjects += ']}';
       
        var url = 'communication!WriteVMS.action?SIGID='+SIGID ;
        var params = {
            jsonObjects: postPbjects
        };
        $.post(url, params, function(data) {      	
			var result = (data.success=="ok"?"写入信号机成功":"写入信号机失败");
			alert(result);
		});
	}
</script>
</html>