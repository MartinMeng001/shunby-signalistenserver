<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<%
	String path = request.getContextPath();
%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
<head>
    <title></title>
    
    <link rel="stylesheet" href="../../../jeasyui/thems/gray/easyui.css" type="text/css" />
    <link rel="stylesheet" href="../../../jeasyui/thems/icon.css" type="text/css" />
    <link rel="stylesheet" href="../../../CSS/jeasyui.css" type="text/css" />
    <link rel="stylesheet" href="../../../CSS/Common.css" type="text/css" />
    <link rel="stylesheet" href="../../../CSS/css3buttons.css" type="text/css" />
    
    
</head>
<body style="background: #ffffff">
    <table cellpadding="0" cellspacing="0" border="0" style="margin: 0; padding: 0;">
        <tr>
            <td class="windownLeftArea" valign="top">
                <table width="500" border="0" cellspacing="0" cellpadding="0">
                    <tr>
                        <td>
                            	信号机:
                        </td>
                        <td>
                           <input id="txtSingle"  type="text"  maxlength="60" />
                        </td>
                    </tr>
                    <tr>
                        <td class="emptyRowHeight" colspan="2">
                        </td>
                    </tr>
                    <tr>
                        <td>
                            	路口:
                        </td>
                        <td>
                           <input id="txtCross"  type="text"  maxlength="60" />
                        </td>
                    </tr>
                    <tr>
                        <td class="emptyRowHeight" colspan="2">
                        </td>
                    </tr>
                     <tr>
                        <td  colspan="2">
                          <table id="tbphase" style="width:400px;height:132px">
						  </table>
                        </td>
                    </tr>
                </table>
            </td>
            <td class="operateareahasLeftBorder" valign="top">
                <div class="operatetitle">
                  	  相位相序列表
                </div>
                <div class="operatelist">
                    <table id="tt" cellpadding="0" cellspacing="0" border="0" class="operatelisttable">
                    </table>
                </div>
            </td>
        </tr>
    </table>
</body>

<script type="text/javascript" src="../../../js/slide.js"></script>
    <script type="text/javascript" src="../../../js/Dragsortable/js/jquery.sortable.js"></script>
    <script type="text/javascript" src="../../../jeasyui/jquery-1.7.2.min.js"></script>
    <script type="text/javascript" src="../../../jeasyui/jquery.easyui.min.js"></script>
    <script type="text/javascript" src="../../../jeasyui/datagrid-scrollview.js"></script>
    <script type="text/javascript" src="../../../js/common.js"></script>
<script type="text/javascript">
  var editIndex = undefined;
  $(function(){
     InitBaseInfo();
     initTbPhase();
  });
 function InitBaseInfo()
 {
    $('#txtSingle').val(siglename);
    $('#txtCross').val(crossname);
 }
 
 function initTbPhase()
 {
    $('#tbphase').datagrid( {
				width : 400,
				heigth : 250,
				//fitColumns : true,
				rownumbers : true,
				
				toolbar : [ {
					iconCls: 'icon-add',
					handler: function(){
					  $('#tbphase').datagrid('appendRow',{});
					  editIndex = $('#tbphase').datagrid('getRows').length-1;  
              		  $('#tbphase').datagrid('selectRow', editIndex)  
                        	.datagrid('beginEdit', editIndex);  

					}
								
				},'-',{
					iconCls: 'icon-remove',
					handler: function(){
					   var row = $('#tbphase').datagrid('getSelected');
						if (row){
							var index = $('#tbphase').datagrid('getRowIndex', row);
							$('#tbphase').datagrid('deleteRow', index);
						}

					}
								
				},'-', {
					iconCls : 'icon-save',
					handler : function() {
					   if (endEditing()){ 
						$('#tbphase').datagrid('acceptChanges');
						}
					}
				}, '-', {
					iconCls : 'icon-undo',
					handler : function() {
						$('#tbphase').datagrid('rejectChanges');
						editIndex = undefined;  
					}
				}

				]
			});
 }
</script>
 
</html>

