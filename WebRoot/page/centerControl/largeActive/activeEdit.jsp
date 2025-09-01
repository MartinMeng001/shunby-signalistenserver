<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<%
String path = request.getContextPath();
%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
  <head>
    
    <title>大型活动控制</title>
    
	<meta http-equiv="pragma" content="no-cache">
	<meta http-equiv="cache-control" content="no-cache">
	<meta http-equiv="expires" content="0">    
	<meta http-equiv="keywords" content="keyword1,keyword2,keyword3">
	<meta http-equiv="description" content="This is my page">

  </head>
  
  <body>

    <table width="100%" border="0" cellspacing="0" cellpadding="0">
				<tr>
					<td class="emptyRowHeight">		
					</td>
				</tr>
				<tr>
					<td>
							<div title="大型活动控制" >
								<table border="0" cellspacing="0" cellpadding="0">
									<tr>
										<td style="width: 100px">
											大型活动：XX车展
										</td>
										<td style="width: 100px;padding-left:20px">
											月度 ：10月
										</td>
										<td style="width: 100px">
											日期：21日-22日
										</td>
									</tr>
									<tr>
										<td colspan="2" class="emptyRowHeight"></td>
									</tr>						
								</table>							
							</div>
		
					</td>	
				</tr>	
				<tr><td>
				<div>
				&nbsp;&nbsp;活动相关路口
					 <table class="edittable" id="edittable">
     <tr><td colspan="3"></td><td><a href="javascript:addRow('edittable','no')" class="button" style="border:none;width:10px;background-color:#ffffff;left:0px;"><span class="plus icon"></span></a>
    </td></tr>
    <tr><td>1</td>
    <td><input type="text"  class="editInput" value="XX路口"/></td>
   <td><input type="text"  class="editInput" value="XX路口"/></td>
    <td><a href="javascript:del(1,'edittable')" class="button" style="border:none;width:10px;background-color:#ffffff;left:0px;"><span class="cross icon"></span></a> </td>
    </tr>
    <tr><td>2</td>
   <td><input type="text"  class="editInput" value="XX路口"/></td>
   <td><input type="text"  class="editInput" value="XX路口"/></td>
    <td><a href="javascript:del(2,'edittable')" class="button" style="border:none;width:10px;background-color:#ffffff;left:0px;"><span class="cross icon"></span></a> </td>
    </tr>
    </table>
    </div>
	</td></tr>
	<tr><td>
				<div>
					 <table class="edittable" id="edittable2">
     <tr><td colspan="4"></td><td><a href="javascript:addRow('edittable2','no')" class="button" style="border:none;width:10px;background-color:#ffffff;left:0px;"><span class="plus icon"></span></a>
    </td></tr>
    <tr><td>1</td>
    <td><input type="text"  class="editInput" value="10月"/></td>
   <td><input type="text"  class="editInput" value="21日"/></td>
    <td><input type="text"  class="editInput" value="09:00:00-12:00:00"/></td>
    <td><a href="javascript:del(1,'edittable2')" class="button" style="border:none;width:10px;background-color:#ffffff;left:0px;"><span class="cross icon"></span></a> </td>
    </tr>
    <tr><td>2</td>
  <td><input type="text"  class="editInput" value="10月"/></td>
   <td><input type="text"  class="editInput" value="21日"/></td>
    <td><input type="text"  class="editInput" value="09:00:00-12:00:00"/></td>
    <td><a href="javascript:del(2,'edittable2')" class="button" style="border:none;width:10px;background-color:#ffffff;left:0px;"><span class="cross icon"></span></a> </td>
    </tr>
    </table>
    </div>
	</td></tr>				
			</table>			
				
			<div class="bottomButton">
			<a href="#" class="button"><span class="book icon"></span>保存</a>
    		<a href="#" class="button"><span class="cross icon"></span>取消</a>
    		<a href="javascript:specialEnter()" class="button" style="right:0px"><span class="tag icon"></span>特殊时段控制方案</a>
			</div>
			
	
  </body>  
</html>
