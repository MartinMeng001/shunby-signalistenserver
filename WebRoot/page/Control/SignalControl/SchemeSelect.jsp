<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
    <title>方案选择</title>
    <meta http-equiv="pragma" content="no-cache">
    <meta http-equiv="cache-control" content="no-cache">
    <meta http-equiv="expires" content="0">
    <meta http-equiv="keywords" content="keyword1,keyword2,keyword3">
    <meta http-equiv="description" content="This is my page">
    <link rel="stylesheet" href="../../../CSS/stylesheets/css3buttonsedit.css" type="text/css" />
    <link rel="stylesheet" href="../../../jeasyui/thems/gray/easyui.css" type="text/css" />
    <link rel="stylesheet" href="../../../jeasyui/thems/icon.css" type="text/css" />
    <link rel="stylesheet" href="../../../CSS/jeasyui.css" type="text/css" />
    <link rel="stylesheet" href="../../../CSS/Common.css" type="text/css" />
    <link rel="stylesheet" href="../../../CSS/PublicUI.css" type="text/css" />
    <link rel="stylesheet" href="../../../CSS/ListPageStyle.css" type="text/css" />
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
#ISTD {
	width: 400px;
	height: 400px;
}
#ISTD img{
	width: 20px;
	height: 20px;
}
    </style>
    <SCRIPT src="../../../js/PhaseFormatter80.js" type="text/javascript"></SCRIPT>
    <script type="text/javascript">
        var ISectiontype;
        var selradio = $("input[name='rdphase']:checked").val();
        var SIGID;
        $(function () {
            SIGID=$("#sigid").val();
            CreateTable();
            CreateTable();
			
            LoadList("1");
        });

        function CreateTable() {
            var lastIndex;
            $('#seldetaillist').datagrid({
                height: 425,
                width: 460,
                
                fitColumns: true,
                rownumbers: false,
                columns: [[
                {
                    field: 'phaseno',
                    title: '相位号',
                    width: 100
          
                }, {
                    field: 'phasename',
                    title: '相位名称',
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
                },{
				    field: 'wlight',
				    title: 'wlight',
				    width: 100,
				    hidden: true
				}, {
			    field: 'Phasepic',
			    title: '相位图',
			    width: 120,
			    formatter: function (value, row, index) {
			        var retvalue = "";
					var imgurl ="../../../";
					
					
			        retvalue = PaintHtml80(row.nlight, row.elight, row.slight, row.wlight, imgurl,ISectiontype);

			        return retvalue;
			    }
			}]],
			
                singleSelect: true,
                onBeforeLoad: function () {
                    $(this).datagrid('rejectChanges');
                },
                onClickRow: function (rowIndex) {
                    lastIndex = rowIndex;
                }
            });
            
            
            
            $('#selmainlist').datagrid({
                height: 425,
                width: 300,
                fitColumns: true,
                rownumbers: false,
                columns: [[{
                    field: 'id',
                    title: 'id',
                    width: 50,
                    hidden: true
                }, {
                    field: 'title',
                    title: '备选来源',
                    width: 100
                },{
                    field: 'name',
                    title: '备选',
                    width: 100
                },{
				    field: 'crossshape',
				    width: 100,
				    hidden: true
				}
			]],
                singleSelect: true,
                onClickRow: function (rowIndex) {                   
                    var row = $('#selmainlist').datagrid('getSelected');
					if (row) {
					    ISectiontype = row.crossshape;
				
						selid =row.id;
						LoadDetail();
					}
                }
            

            });
        }
        
        var seltype;
        var selid;
        function LoadList(seltype) {
            //seltype = 1;
            //1  本信号机相位相序表， 2 本信号机方案  3 方案库  4 其他信号机方案
                if (seltype=='1'){
                                	
	            	$.post("Stagetable!LoadListSelect.action?SIGID=" + SIGID,function (data) {
						$('#selmainlist').datagrid("loadData", data);		
								    
					});				
				}
				if (seltype=='2'){
	            	$.post("Signalscheme!selectscheme.action?SIGID=" + SIGID,function (data) {
						$('#selmainlist').datagrid("loadData", data);			    
					});				
				}
				if (seltype=='3'){
	            	$.post("signalschemelab!LoadJsonListSelect.action" ,function (data) {
						$('#selmainlist').datagrid("loadData", data);				    
					});				
				}
				if (seltype=='4'){
	            	$.post("Signalscheme!selectschemeOther.action?SIGID=" + SIGID,function (data) {
						$('#selmainlist').datagrid("loadData", data);			    
					});				
				}
				
				
	
        }
       
        
        function LoadDetail() {
                seltype =$("input[name='rdphase']:checked").val();
 				if (seltype=='1'){
	            	$.post("Stagetable!LoadJsonBusinessSelect.action?STAGETABLEID=" + selid ,function (data) {
				    	$('#seldetaillist').datagrid("loadData", data);
				});			
				}
				if (seltype=='2'){
	            	$.post("Signalscheme!LoadJsonBusinessSelect.action?SIGNALSCHEMEID=" + selid,function (data) {
						$('#seldetaillist').datagrid("loadData", data);			    
					});				
				}
				if (seltype=='3'){
	            	$.post("signalschemelab!LoadJsonBusinessSelect.action?LABID=" + selid,function (data) {
						$('#seldetaillist').datagrid("loadData", data);				    
					});				
				}
				if (seltype=='4'){
	            	$.post("Signalscheme!LoadJsonBusinessSelect.action?SIGNALSCHEMEID=" + selid+ "&select=1",function (data) {
						$('#seldetaillist').datagrid("loadData", data);			    
					});				
				}
				
           
        }


		function Select() {
 				if (seltype=='1'){
	            	$.post("Stagetable!LoadJsonBusinessSelect.action?STAGETABLEID=" + selid ,function (data) {
				    	$('#objlist').datagrid("loadData", data);
				});			
				}
				if (seltype=='2'){
	            	$.post("Signalscheme!LoadJsonBusinessSelect.action?SIGNALSCHEMEID=" + selid,function (data) {
						$('#objlist').datagrid("loadData", data);			    
					});				
				}
				if (seltype=='3'){
	            	$.post("signalschemelab!LoadJsonBusinessSelect.action?LABID=" + selid,function (data) {
						$('#objlist').datagrid("loadData", data);				    
					});				
				}
				if (seltype=='4'){
	            	$.post("Signalscheme!LoadJsonBusinessSelect.action?SIGNALSCHEMEID=" + selid+ "&select=1",function (data) {
						$('#objlist').datagrid("loadData", data);			    
					});				
				}
				CloseWin();
				
           
        }

       

        function CloseWin() {
            $('#winSelect').window('close');
        }
        
    </script>
</head>
<body>
		<div class="EditMain">
			<div class="emptyRowHeight">
				&nbsp;
			</div>
			<div>
			<table width="100%" border="0" cellspacing="0" cellpadding="0">
									<tr>
										<td>
											<input name="rdphase" type="radio" value="1" onchange="LoadList(this.value)" checked="checked"/>
											相位相序表
										</td>
										<td>
											<input name="rdphase"type="radio" value="2"  onchange="LoadList(this.value)"/>
											本机方案
										</td>
										<td>
											<input name="rdphase"type="radio" value="3" onchange="LoadList(this.value)"/>
											方案库
										</td>
										<td>
											<input name="rdphase" type="radio" value="4" onchange="LoadList(this.value)"/>
											其他信号机方案
										</td>									
									</tr>
								</table>
			</div>
			<br />
			<table align="center" cellpadding="0" cellspacing="0" border="0"
				style="margin: 0; padding: 0; width: 100%;">
				<tr>
					<td style="width: 6px;">
						&nbsp;
					</td>
					<td valign="top">
						<table id="selmainlist" style="width: 300px; height: 425px"></table>

					</td>
					<td style="width: 6px;">
						&nbsp;
					</td>
					<td valign="top">
						
						<table id="seldetaillist" style="width: 500px; height: 425px"></table>
					</td>
				</tr>
				<tr>
					<td colspan="4" class="emptyRowHeight"></td>
				</tr>
				<tr>
					<td style="width: 6px;">
						&nbsp;
					</td>
					<td style="width: 6px;">
						<div class="bottomButton">
							<a href="javascript:Select()" class="button" style="width: 70px;"><span class="Select icon"></span>选&nbsp;&nbsp;择</a>
							<a href="javascript:CloseWin()" class="button" style="width: 70px;"><span
								class="cross icon"></span>取&nbsp;&nbsp;消</a>
						</div>
					</td>
				</tr>
			</table>
		</div>

    
  
</body>
</html>



