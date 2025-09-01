<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>


<%
	String path = request.getContextPath();
	String basePath = request.getScheme() + "://"
			+ request.getServerName() + ":" + request.getServerPort()
			+ path + "/";
%>

<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
	<head>
		<title>路口登记</title>
		<link rel="stylesheet" href="jeasyui/thems/default/easyui.css"
			type="text/css"></link>
		<link rel="stylesheet" href="jeasyui/thems/icon.css" type="text/css"></link>
		<link rel="stylesheet" href="CSS/jeasyui.css" type="text/css"></link>
		<script type="text/javascript" src="jeasyui/jquery-1.7.2.min.js"></script>
		<script type="text/javascript" src="jeasyui/jquery.easyui.min.js"></script> 
		<SCRIPT src="js/common.js" type="text/javascript"></SCRIPT>
		<script type="text/javascript">
	function postdata() {
		alert("js path ia valid");
		SignalDetectorsubmit();
	}

	function Loaddata() {
		alert("js path ia valid");
		signalexoutputload();
	}

	function sss() {
		
		var url = 'log!getLogByType.action';
		alert(url);
		$.post(url, function(data) {
			alert(data);
		});
	}

	function SignalDetectorload() {
		var url = 'signaldetector!LoadJsonList.action?SIGID=2';
		alert(url);
		$.post(url, function(data) {
			alert(data);
		});
	}
	function SignalDetectorsubmit() {
		var postPbjects;
		postPbjects = '{ "detector":' + '['
		postPbjects += '{"itemid": "1", "code": "101","seq": "1", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "2", "code": "102","seq": "2", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "3", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "4", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "5", "code": "102","seq": "2", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "6", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "7", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "8", "code": "102","seq": "2", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "9", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "10", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "11", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "12", "code": "102","seq": "2", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "13", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "14", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "15", "code": "102","seq": "2", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "16", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "17", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "18", "code": "102","seq": "2", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "19", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "20", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "21", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "22", "code": "102","seq": "2", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "23", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "24", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "25", "code": "102","seq": "2", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "26", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "27", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "28", "code": "102","seq": "2", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "29", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "30", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "31", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "32", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';

		postPbjects += ']' + '}';

		alert(postPbjects);
		var url = 'signaldetector!Update.action?SIGID=2';
		var params = {
			jsonObjects : postPbjects
		};
		$.post(url, params);
	}

	function SignalLightsload() {
		var url = 'signallights!LoadJsonList.action?SIGID=2';
		alert(url);
		$.post(url, function(data) {
			alert(data);
		});
	}
	function SignalLightssubmit() {
		var postPbjects;
		postPbjects = '{ "signallithts":' + '['
		postPbjects += '{"itemid": "1", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "2", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "3", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "4", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "5", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "6", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "7", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "8", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "9", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "10", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "11", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "12", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "13", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "14", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "15", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "16", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "17", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "18", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "19", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "20", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "21", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "22", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "23", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "24", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "25", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "26", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "27", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "28", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "29", "code": "14","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "30", "code": "103","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "31", "code": "102","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "32", "code": "102","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ']' + '}';

		var url = 'signallights!Update.action?SIGID=2';
		var params = {
			jsonObjects : postPbjects
		};
		$.post(url, params);
	}

	function SignalVideoload() {
		var url = 'signalvideo!LoadJsonList.action?SIGID=1';
		alert(url);
		var params = {

		};
		$.post(url, params, function(data) {
			alert(data);
		});
	}

	function SignalVideosubmit() {
		var postPbjects;
		postPbjects = '{ "video":' + '['
		postPbjects += '{"ip": "192.168.0.11", "mac": "AS-DF-FG", "direction":"1" }'
		postPbjects += ',{"ip": "192.168.0.211", "mac": "AS-DF-FG1", "direction":"2" }'
		postPbjects += ',{"ip": "192.168.0.31", "mac": "AS-DF-FG2", "direction":"3" }'
		postPbjects += ',{"ip": "192.168.0.41", "mac": "AS-DF-FG3", "direction":"4" }'
		postPbjects += ']' + '}';

		alert(postPbjects);
		var url = 'signalvideo!Update.action?SIGID=1';
		var params = {
			jsonObjects : postPbjects
		};
		$.post(url, params);
	}
</script>

		<script type="text/javascript" src="jeasyui/jquery-1.7.2.min.js"></script>
		<script type="text/javascript" src="jeasyui/jquery.easyui.min.js"></script>
		<script type="text/javascript">
	

	function SignalDetectorload() {
		var url = 'signaldetector!LoadJsonList.action?SIGID=2';
		alert(url);
		$.post(url, function(data) {
			alert(data);
		});
	}
	function SignalDetectorsubmit() {
		var postPbjects;
		postPbjects = '{ "detector":' + '['
		postPbjects += '{"itemid": "1", "code": "101","seq": "1", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "2", "code": "102","seq": "2", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "3", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "4", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "5", "code": "102","seq": "2", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "6", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "7", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "8", "code": "102","seq": "2", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "9", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "10", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "11", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "12", "code": "102","seq": "2", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "13", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "14", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "15", "code": "102","seq": "2", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "16", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "17", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "18", "code": "102","seq": "2", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "19", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "20", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "21", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "22", "code": "102","seq": "2", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "23", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "24", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "25", "code": "102","seq": "2", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "26", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "27", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "28", "code": "102","seq": "2", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "29", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "30", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "31", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';
		postPbjects += ',{"itemid": "32", "code": "103","seq": "3", "type":"1", "feature":"1","direction":"1" ,"lengthtocross":"1" ,"laneno":"1" ,"haswrite":"1", "available":"1"}';

		postPbjects += ']' + '}';

		alert(postPbjects);
		var url = 'signaldetector!Update.action?SIGID=2';
		var params = {
			jsonObjects : postPbjects
		};
		$.post(url, params);
	}

	function SignalLightsload() {
		var url = 'signallights!LoadJsonList.action?SIGID=2';
		alert(url);
		$.post(url, function(data) {
			alert(data);
		});
	}
	function SignalLightssubmit() {
		var postPbjects;
		postPbjects = '{ "signallithts":' + '['
		postPbjects += '{"itemid": "1", "code": "1","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "2", "code": "2","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "3", "code": "3","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "4", "code": "4","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "5", "code": "5","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "6", "code": "6","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "7", "code": "7","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "8", "code": "8","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "9", "code": "9","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "10", "code": "10","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "11", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "12", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "13", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "14", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "15", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "16", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "17", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "18", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "19", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "20", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "21", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "22", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "23", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "24", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "25", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "26", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "27", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "28", "code": "101","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "29", "code": "14","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "30", "code": "103","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "31", "code": "102","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ',{"itemid": "32", "code": "102","seq": "1", "lights":"1", "direction":"1" ,"haswrite":"1", "available":"1"}'
		postPbjects += ']' + '}';

		var url = 'signallights!Update.action?SIGID=2';
		var params = {
			jsonObjects : postPbjects
		};
		$.post(url, params);
	}

	function SignalVideoload() {
		var url = 'signalvideo!LoadJsonList.action?SIGID=1';
		alert(url);
		var params = {

		};
		$.post(url, params, function(data) {
			alert(data);
		});
	}

	function SignalVideosubmit() {
		var postPbjects;
		postPbjects = '{ "video":' + '['
		postPbjects += '{"ip": "192.168.0.11", "mac": "AS-DF-FG", "direction":"1" }'
		postPbjects += ',{"ip": "192.168.0.211", "mac": "AS-DF-FG1", "direction":"2" }'
		postPbjects += ',{"ip": "192.168.0.31", "mac": "AS-DF-FG2", "direction":"3" }'
		postPbjects += ',{"ip": "192.168.0.41", "mac": "AS-DF-FG3", "direction":"4" }'
		postPbjects += ']' + '}';

		alert(postPbjects);
		var url = 'signalvideo!Update.action?SIGID=1';
		var params = {
			jsonObjects : postPbjects
		};
		$.post(url, params);
	}
	
	function SignalExoutputsubmit() {
		var postPbjects;
		postPbjects = '{ "exoutput":' + '[';
		postPbjects += '{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';
		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ',{"available": "1", "exoutputtime":' + '[';
		postPbjects += '{"starttime": "2012-10-05 00:00:00", "endtime": "2012-10-06 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-06 00:00:00", "endtime": "2012-10-07 00:00:00"}';
		postPbjects += ',{"starttime": "2012-10-07 00:00:00", "endtime": "2012-10-08 00:00:00"}';
		postPbjects += ']}';

		postPbjects += ']' + '}';

		alert(postPbjects);
		var url = 'signalexoutput!Update.action?SIGID=1';
		var params = {
			jsonObjects : postPbjects
		};
		$.post(url, params);
	}
	function SignalVMSContentload() {
		var url = 'signalvmscontent!LoadJsonList.action?SIGID=1';
		alert(url);
		var params = {

		};
		$.post(url, params, function(data) {
			alert(data);
		});
	}
	function SignalVMSContentsubmit() {
		var postPbjects;
		postPbjects = '{ "vms":' + '['
		postPbjects += '{"content":"A1" }'
		postPbjects += ',{"content": "B2" }'
		postPbjects += ',{"content":"A3" }'
		postPbjects += ',{"content": "B4","available":"1" }'
		postPbjects += ',{"content":"A5" }'
		postPbjects += ',{"content": "B6" }'
		postPbjects += ',{"content":"A7" }'
		postPbjects += ',{"content": "B8" }'
		postPbjects += ']' + '}';

		alert(postPbjects);
		var url = 'signalvmscontent!Update.action?SIGID=1';
		var params = {
			jsonObjects : postPbjects
		};
		$.post(url, params);
	}
	function SignalEventload_All() {
		var url = 'Signalevent!LoadAllJsonList.action?SIGID=1';
		alert(url);
		var params = {

		};
		$.post(url, params, function(data) {
			alert(data);
		});
	}
	function SignalEventload_LoadDayJsonList() {
		var url = 'Signalevent!LoadDayJsonList.action?CurrentDate="2012-11-2 08:00:00"';
		alert(url);
		var params = {

		};
		$.post(url, params, function(data) {
			alert(data);
		});
	}
	function SignalEventload_LoadConditionJsonList() {
		var url = 'Signalevent!LoadConditionJsonList.action?CurrentDate="2012-11-2 08:00:00"';
		alert(url);
		var params = {

		};
		$.post(url, params, function(data) {
			alert(data);
		});
	}
	function SignalControlSeqload() {
		var url = 'signalcontrolseq!LoadJsonList.action?SIGID=1';
		alert(url);
		var params = {

		};
		$.post(url, params, function(data) {
			alert(data);
		});
	}
	function SignalControlSeqsubmit() {
		var postPbjects;
		postPbjects = '{ "vms":' + '[';
		postPbjects += '{"itemid":"1","controltype":"1","seq":"1","isenable":"1","codeno":"a","phaseno":"b","haswrite":"1","available":"1" }';
		postPbjects += ',{"itemid":"2","controltype":"1","seq":"1","isenable":"1","codeno":"a","phaseno":"b","haswrite":"1","available":"1" }';
		postPbjects += ',{"itemid":"3","controltype":"1","seq":"1","isenable":"1","codeno":"a","phaseno":"b","haswrite":"1","available":"1" }';
		postPbjects += ',{"itemid":"4","controltype":"1","seq":"1","isenable":"1","codeno":"a","phaseno":"b","haswrite":"1","available":"1" }';
		postPbjects += ',{"itemid":"5","controltype":"1","seq":"1","isenable":"1","codeno":"a","phaseno":"b","haswrite":"1","available":"1" }';
		postPbjects += ',{"itemid":"6","controltype":"1","seq":"1","isenable":"1","codeno":"a","phaseno":"b","haswrite":"1","available":"1" }';
		postPbjects += ',{"itemid":"7","controltype":"1","seq":"1","isenable":"1","codeno":"a","phaseno":"b","haswrite":"1","available":"1" }';
		postPbjects += ',{"itemid":"8","controltype":"1","seq":"1","isenable":"1","codeno":"a","phaseno":"b","haswrite":"1","available":"1" }';
		postPbjects += ',{"itemid":"9","controltype":"1","seq":"1","isenable":"1","codeno":"a","phaseno":"b","haswrite":"1","available":"1" }';
		postPbjects += ',{"itemid":"10","controltype":"1","seq":"1","isenable":"1","codeno":"a","phaseno":"b","haswrite":"1","available":"1" }';
		postPbjects += ',{"itemid":"11","controltype":"1","seq":"1","isenable":"1","codeno":"a","phaseno":"b","haswrite":"1","available":"1" }';
		postPbjects += ',{"itemid":"12","controltype":"1","seq":"1","isenable":"1","codeno":"a","phaseno":"b","haswrite":"1","available":"1" }';
		postPbjects += ',{"itemid":"13","controltype":"1","seq":"1","isenable":"1","codeno":"a","phaseno":"b","haswrite":"1","available":"1" }';
		postPbjects += ',{"itemid":"14","controltype":"1","seq":"1","isenable":"1","codeno":"a","phaseno":"b","haswrite":"1","available":"1" }';
		postPbjects += ',{"itemid":"15","controltype":"1","seq":"1","isenable":"1","codeno":"a","phaseno":"b","haswrite":"1","available":"1" }';
		postPbjects += ',{"itemid":"16","controltype":"1","seq":"1","isenable":"1","codeno":"a","phaseno":"b","haswrite":"1","available":"1" }';

		postPbjects += ']' + '}';

		alert(postPbjects);
		var url = 'signalcontrolseq!Update.action?SIGID=1';
		var params = {
			jsonObjects : postPbjects
		};
		$.post(url, params);
	}
	function SignalPhaseload() {
		var url = 'signalphase!LoadJsonList.action?SIGID=1';
		alert(url);
		var params = {

		};
		$.post(url, params, function(data) {
			alert(data);
		});
	}
	function SignalPhasesubmit() {
		var postPbjects;
		postPbjects = '{ "signallithts":' + '[';
		postPbjects += '{"itemid":"1","phasename":"A1","phaseno":"3","nlight":"1","elight":"1","slight":"1","wlight":"1","haswrite":"1","available":"1" }';
		postPbjects += ',{"itemid":"2","phasename":"B1","phaseno":"3","nlight":"1","elight":"1","slight":"1","wlight":"1","haswrite":"1","available":"1" }';
		postPbjects += ',{"itemid":"3","phasename":"C1","phaseno":"3","nlight":"1","elight":"1","slight":"1","wlight":"1","haswrite":"1","available":"1" }';
		postPbjects += ',{"itemid":"4","phasename":"D1","phaseno":"3","nlight":"1","elight":"1","slight":"1","wlight":"1","haswrite":"1","available":"1" }';
		postPbjects += ',{"itemid":"5","phasename":"E1","phaseno":"3","nlight":"1","elight":"1","slight":"1","wlight":"1","haswrite":"1","available":"1" }';
		postPbjects += ',{"itemid":"6","phasename":"F1","phaseno":"3","nlight":"1","elight":"1","slight":"1","wlight":"1","haswrite":"1","available":"1" }';
		postPbjects += ',{"itemid":"7","phasename":"G1","phaseno":"3","nlight":"1","elight":"1","slight":"1","wlight":"1","haswrite":"1","available":"1" }';
		postPbjects += ',{"itemid":"8","phasename":"H1","phaseno":"3","nlight":"1","elight":"1","slight":"1","wlight":"1","haswrite":"1","available":"1" }';

		postPbjects += ']' + '}';

		alert(postPbjects);
		var url = 'signalphase!Update.action?SIGID=1';
		var params = {
			jsonObjects : postPbjects
		};
		$.post(url, params);
	}
	function SignallightsRuleload() {
		var url = 'signallightsrule!LoadJsonList.action?SIGID=1';
		alert(url);
		var params = {

		};
		$.post(url, params, function(data) {
			alert(data);
		});
	}
	function SignallightsRulesubmit() {
		var postPbjects;
		postPbjects = '{ "signallithts":' + '[';
		postPbjects += '{"lights":"1","direction":"2","validlights":"3","validdirection":"4","haswrite":"1" }';
		postPbjects += ',{"lights":"1","direction":"2","validlights":"3","validdirection":"4","haswrite":"1" }';
		postPbjects += ',{"lights":"1","direction":"2","validlights":"3","validdirection":"4","haswrite":"1" }';
		postPbjects += ',{"lights":"1","direction":"2","validlights":"3","validdirection":"4","haswrite":"1" }';
		postPbjects += ',{"lights":"1","direction":"2","validlights":"3","validdirection":"4","haswrite":"1" }';
		postPbjects += ',{"lights":"1","direction":"2","validlights":"3","validdirection":"4","haswrite":"1" }';
		postPbjects += ',{"lights":"1","direction":"2","validlights":"3","validdirection":"4","haswrite":"1" }';
		postPbjects += ',{"lights":"1","direction":"2","validlights":"3","validdirection":"4","haswrite":"1" }';
		postPbjects += ',{"lights":"1","direction":"2","validlights":"3","validdirection":"4","haswrite":"1" }';
		postPbjects += ',{"lights":"1","direction":"2","validlights":"3","validdirection":"4","haswrite":"1" }';
		postPbjects += ',{"lights":"1","direction":"2","validlights":"3","validdirection":"4","haswrite":"1" }';

		postPbjects += ']' + '}';
		alert(postPbjects);
		var url = 'signallightsrule!Update.action?SIGID=1';
		var params = {
			jsonObjects : postPbjects
		};
		$.post(url, params);
	}
	function AAA() {
	$('#treett').treegrid({
				title:'预设相位库',
				iconCls:'icon-ok',
				width:700,
				height:250,
				rownumbers: true,
				animate:true,
				collapsible:true,
				fitColumns:true,
				idField:'id',
				treeField:'name',
				showFooter:true,				
				columns:[[
	                {title:'预设相位',field:'name',width:180},
					{field:'nlight',title:'nlight',width:60,align:'right'},
					{field:'elight',title:'elight',width:80},
					{field:'slight',title:'slight',width:80},
					{field:'wlight',title:'wlight',width:120}
				]],
				onClickRow : function(rowIndex, rowData) {
					$('#treett').treegrid('endEdit', lastIndex);
					$('#treett').treegrid('beginEdit', rowIndex);
					lastIndex = rowIndex;
				}
			});
			

			
		var url = 'signallabphase!LoadJsonList.action';
		alert(url);
		var params = {

		};
		$.post(url, params, function(data) {
			$('#treett').treegrid("loadData", data);
			
		});
		
		
	}
	
	function lab2load() {
		var rows = $('#treett').treegrid('getSelections');
	    var labid="";
	  	 for(var i=0;i<rows.length;i++)
	   	 {
	        labid = rows[i].id;
	   	 }		
		var url = 'signallabphase!LoadJsonBusiness.action?LABID = '+labid;
		alert(url);
		var params = {

		};
		$.post(url, params, function(data) {
			alert( data);
			
		});
		
		
	}
	
	//获取选中行的数据
	function gettreeselectrowdata()
	{
	       var rows = $('#treett').treegrid('getSelections');
	      	var show="";
	  	 	 for(var i=0;i<rows.length;i++)
	   	 {
	        show += rows[i].id+"**************";
	   	 }	
	         alert(show);
	         lab2load();
	}
	
	function postdata() {
		alert("js path ia valid");
		lab2load();
	}

	function Loaddatadsfg() {
		alert("js path ia valid");
		sss();;
	}
	
	
</script>
	</head>

	<body>
		<div>
			<a href="javascript:postdata()" class="button" style="width: 70px"><span
				class="book icon"></span>保存数据</a>
			<a href="javascript:Loaddatadsfg()" class="button" style="width: 70px"><span
				class="cross icon"></span>加载数据</a>
		</div>
		<div>
							<a href="javascript:enter()" class="button"><span class="plus icon"></span>打开窗口</a>
								</div>
		<div>
			<table id="tt" style="width: 300px;">
			</table>
			<a href="javascript:gettabledata()" class="button" style="width: 70px"><span
				class="book icon"></span>获取table数据</a>
			<a href="javascript:gettabelselectrowdata()" class="button" style="width: 70px"><span
				class="cross icon"></span>获取选择行数据</a>
		</div>
		<div>
			<table id="treett" style="width: 500px;">
			</table>	
			<a href="javascript:gettreeselectrowdata()" class="button" style="width: 70px"><span
				class="cross icon"></span>获取选择行数据</a>		
		</div>
		<div>
			<table id="tt2" style="width: 500px;">
			</table>			
		</div>
	</body>
	<!-- 可编辑列表 -->
	<script type="text/javascript">
	var lastIndex = 0;
	//定义下来列表数据
	var products = [
		    {productid:'FI-SW-01',name:'Koi'},
		    {productid:'K9-DL-01',name:'Dalmation'},
		    {productid:'RP-SN-01',name:'Rattlesnake'},
		    {productid:'RP-LI-02',name:'Iguana'},
		    {productid:'FL-DSH-01',name:'Manx'},
		    {productid:'FL-DLH-02',name:'Persian'},
		    {productid:'AV-CB-01',name:'Amazon Parrot'}
		    {productid:'AV-CB-01',name:'Amazon Parrot'}
		];
	//处理下来列表数据	
    function productFormatter(value){
			for(var i=0; i<products.length; i++){
				if (products[i].productid == value) return products[i].name;
			}
			return value;
		}
	$(function() {
	    $('#tt').datagrid( {
				width : 300,
				heigth : 150,
				fitColumns : true,
				rownumbers : true,
				columns : [ [ 
				    {field:'ck',title:'',width:40,checkbox:true}
				    ,{
					field : 'crossid',
					title : 'ID',
					width : 100,
					editor : {
						type : 'numberbox',
						options : {
							min : 0,
							max : 23,
							value : 0
						}
					}
				}, {
					field : 'sigid',
					title : 'sigid',
					width : 100,
					editor : 'text'
				}, {
					field : 'name',
					title : '路口名称',
					width : 100,
					formatter:productFormatter,
					editor:{
							type:'combobox',
							options:{
								valueField:'productid',
								textField:'name',
								data:products,
								required:true
							}
						}
				}, {
					field : 'scode',
					title : '信号机编码',
					width : 100,
					editor : 'datebox'
				} ] ],
				onClickRow : function(rowIndex, rowData) {
					$('#tt').datagrid('endEdit', lastIndex);
					$('#tt').datagrid('beginEdit', rowIndex);
					lastIndex = rowIndex;
				},
				toolbar : [ {
					iconCls : 'icon-save',
					handler : function() {
						$('#tt').datagrid('acceptChanges');
					}
				}, '-', {
					iconCls : 'icon-undo',
					handler : function() {
						$('#tt').datagrid('rejectChanges');
					}
				}

				]
			});
			
		$.post("cross!LoadJsonWithSignal.action", function(data) {
			
			$('#tt').datagrid("loadData", data);

		});

	})
	//获取整个table数据
	function gettabledata()
	{
	    var tdata = $('#tt').datagrid('getData');
	    var show="";
	    for(var i=0;i<tdata.rows.length;i++)
	    {
	        show+= tdata.rows[i].name+"------------------";
	    }
	    alert(show);
	}
	//获取选中行的数据
	function gettabelselectrowdata()
	{
	       var rows = $('#tt').datagrid('getSelections');
	      	var show="";
	  	 	 for(var i=0;i<rows.length;i++)
	   	 {
	        show += rows[i].name+"**************";
	   	 }	
	         alert(show);
	         BBB();
	}
</script>
<script type="text/javascript">
	function enter()
	{              
	alert('b');                             
	   openWin('#winEdit', '路口登记', 600, 400,"aaa.jsp");
	}
	</script>
</html>
