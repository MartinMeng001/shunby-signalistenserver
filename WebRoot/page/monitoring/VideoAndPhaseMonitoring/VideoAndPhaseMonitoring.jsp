<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<%
	String path = request.getContextPath();
%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
	<head>
		<title></title>
	</head>
	<body>
		<div id="aa" class="easyui-accordion"
						style="width: 780px; height: 460px;">
						<div title="相序监控" data-options="iconCls:'icon-save'"
							style="overflow: auto; padding: 10px;">
							<table width="100%" border="0" cellspacing="0" cellpadding="0">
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
								</tr>
								<tr>
									<td>
										知春路
									</td>
									<td>
										知春路
									</td>
									<td>
										知春路
									</td>
									<td>
										知春路
									</td>
								</tr>
					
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
								</tr>
								<tr>
									<td>
										知春路
									</td>
									<td>
										知春路
									</td>
									<td>
										知春路
									</td>
									<td>
										知春路
									</td>
								</tr>
							</table>
						</div>
						<div title="视频监控"
							data-options="iconCls:'icon-reload',selected:true"
							style="padding: 10px;">
                          <table width="100%" border="0" cellspacing="0" cellpadding="0">
								<tr>
									<td colspan="2" class="empty_tr">
										&nbsp;
									</td>
								</tr>
								
								<tr>
									<td style="width:300px">
										视频1
									</td>
									<td style="width:300px">
										视频1
									</td>
								</tr>
								<tr>
									<td colspan="2" class="empty_tr">
										&nbsp;
									</td>
								</tr>
								<tr>
									<td style="width:300px">
										视频1
									</td>
									<td style="width:300px">
										视频1
									</td>
								</tr>
							</table>
						</div>

					</div>

	</body>
	<script type="text/javascript"
		src="../../../jeasyui/jquery-1.7.2.min.js"></script>
	<script type="text/javascript" src="../../../jeasyui/jquery.easyui.min.js"></script>
	<script type="text/javascript">
		function select(){
			$('#aa').accordion('select','Title1');
		}
		var idx = 1;
		function add(){
			$('#aa').accordion('add',{
				title:'New Title'+idx,
				content:'New Content'+idx
			});
			idx++;
		}
		function remove(){
			var pp = $('#aa').accordion('getSelected');
			if (pp){
				var index = $('#aa').accordion('getPanelIndex',pp);
				$('#aa').accordion('remove',index);
			}
		}
	</script>
</html>
