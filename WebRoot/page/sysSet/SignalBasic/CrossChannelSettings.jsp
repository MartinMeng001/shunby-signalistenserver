<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
    <title>车道设置</title>
    <meta http-equiv="pragma" content="no-cache" />
    <meta http-equiv="cache-control" content="no-cache" />
    <meta http-equiv="expires" content="0" />
    <meta http-equiv="keywords" content="keyword1,keyword2,keyword3" />
    <meta http-equiv="description" content="This is my page" /> 
    <style type="text/css">
    .aReadOnly{
		display: inline-block;
		padding: 5px;
	    font-family:微软雅黑;
		font-size: 12px;
		color: #3C3C3D;
		text-shadow: 1px 1px 0 #FFFFFF;
		white-space: nowrap;
		overflow: visible;
		cursor: pointer;
		text-decoration: none;
		border: 1px solid #CACACA;
		-webkit-border-radius: 2px;
		-moz-border-radius: 2px;
		border-radius: 2px;
		outline: none;
		position: relative;
		zoom: 1;
		line-height: 1.11;
		display: inline;
		vertical-align: middle;
		width:70px;
		left:20px;
		background-color: #ECECEC;
    }
	.spanRead{
		display: inline-block;
		width: 14px;
		height: 14px;
		margin: auto 7px auto auto;
		position: relative;
		top: 0;
		top: 0px;
		background-image: url('../../../CSS/images/ReadSignal.png');
		background-repeat: no-repeat;
	}
	.spanWrite{
		display: inline-block;
		width: 14px;
		height: 14px;
		margin: auto 7px auto auto;
		position: relative;
		top: 0;
		top: 0px;
		background-image: url('../../../CSS/images/CallSend.png');
		background-repeat: no-repeat;
	}
    </style>
</head>

   <script type="text/javascript">        
        var lastIndex = 0;
        var sigid = <%=request.getParameter("SIGID")%>;
        
        
		$(function () {
		 	var isreadonly =  <%=request.getParameter("READONLY")%>          
            if(isreadonly==null){
            	/*aRead.href="javascript:#";
            	aWrite.href="javascript:#";            	
            	aRead.className="aReadOnly";
            	spanRead.className="spanRead";          	
            	aWrite.className="aReadOnly";
            	spanWrite.className="spanWrite";*/
            	aRead.style.display = "none";
            	aWrite.style.display = "none";
            }
    		LoadTable();
        });
        
        function LoadTable()
        {
            var url = 'Signal!LoadCrossInfo.action?SIGNALID='+sigid ;	      
	        $.post(url, function (data) {
				loadChannel(data.crossid,data.crosstype);
	        });  
        }
        
               function SignalRead() {
	        var postPbjects;
	        var url = 'communication!ReadCrossChannel.action?SIGID='+sigid;
	        var params = {
	            jsonObjects: postPbjects
	        };
	        $.post(url, params,function (data) {
				var result = (data.success=='ok' ?"读取信号机关联路口渠化信息成功":"读取信号机关联路口渠化信息失败");
				if(data.success=='ok'){
					LoadTable();
				}
				alert(result);
	        });
        }
        
		function signalwrite(){
			var jsonObjects;
			//写路口渠化信息
	        var url = 'communication!WriteCrossChannel.action?SIGID='+sigid;
	        var params = {
	            jsonObjects: jsonObjects
	        };
	        $.post(url, params,function (data) {
	            var result = (data.success=='ok' ?"下发信号机关联路口渠化信息成功":"下发信号机关联路口渠化信息失败");
				alert(result);	
	        });	
		}
		 var allchannel;
         function loadChannel(m_crossId,m_crosstype) {
            var url = 'cross!LoadJsonInit.action' ;
            var params = {
            	crossid:m_crossId,
            	shape:m_crosstype
         	};          	
            $.post(url, params, function (data) {
                $('#channel_tt').datagrid(
				{
				    width: 800,
				    fitColumns: false,
				    rownumbers: false,
				    singleSelect: true,
				    sortName:'direction',          
                        sortOrder:'desc', 
                        remoteSort: false,
				    
				    columns: [[{
				        field: 'itemid',
				        title: 'ID',
				        hidden: true
				    },  {
				        field: 'direction',
				        title: '方向',
				        width: 60,
				        formatter:function (val,row)
						{   
						    
							if(val==1) { return '<span>北</span>'; }
							if(val==2) { return '<span>东北</span>';}
							if(val==4) { return '<span>东</span>';}
							if(val==5) { return '<span>东南</span>';}
							if(val==7) { return '<span>南</span>';}
							if(val==8) { return '<span>西南</span>'; }
							if(val=='A') { return '<span>西</span>';}
							if(val=='B') { return '<span>西北</span>';}
						  
						  return '';
						},  sorter:function(a,b){
										     return (a<b?1:-1);										   
						}
				    }, {
				        field: 'isIn',
				        title: '出入口',
				        width: 60,
				        formatter:function (val,row)
						{
							if(val==1) { return '<span>入口</span>'; }
							if(val==0) { return '<span>出口</span>';}						
						  
						  return '';
						}
				    }, {
				        field: 'lanenum',
				        title: '车道数',
				        width: 60
				    }, {
				        field: 'inchannel',
				        title: '车道1',
				        align: 'center',
				        width: 60,
				        formatter:function (val,row)
						{
						    allchannel = val;
							var curchannel =  val.charAt(0); 
						    
							if(curchannel==1) { return '<span>直行</span>'; }
							if(curchannel==2) { return '<span>左转</span>';}
							if(curchannel==3) { return '<span>右转</span>';}
							if(curchannel==4) { return '<span>掉头</span>';}
							if(curchannel==5) { return '<span>行人</span>';}
							if(curchannel==6) { return '<span>非机动车</span>'; }
							if(curchannel=='A') { return '<span>直行+左转</span>'; }
							if(curchannel=='B') { return '<span>直行+左转+掉头</span>'; }
							if(curchannel=='C') { return '<span>直行+右转</span>'; }
							
						  
						  return '';
						}
				    }, {
				        field: 'inchannel2',
				        title: '车道2',
				        align: 'center',
				        width: 60,
				        formatter:function (val,row)
						{
						    
							var curchannel =  allchannel.charAt(1); 
						    //alert(curchannel);
							if(curchannel==1) { return '<span>直行</span>'; }
							if(curchannel==2) { return '<span>左转</span>';}
							if(curchannel==3) { return '<span>右转</span>';}
							if(curchannel==4) { return '<span>掉头</span>';}
							if(curchannel==5) { return '<span>行人</span>';}
							if(curchannel==6) { return '<span>非机动车</span>'; }
							if(curchannel=='A') { return '<span>直行+左转</span>'; }
							if(curchannel=='B') { return '<span>直行+左转+掉头</span>'; }
							if(curchannel=='C') { return '<span>直行+右转</span>'; }
						
						  
						  return '';
						}
				    }, {
				        field: 'inchannel3',
				        title: '车道3',
				        align: 'center',
				        width: 60,
				        formatter:function (val,row)
						{
							var curchannel =  allchannel.charAt(2); 
						    
							if(curchannel==1) { return '<span>直行</span>'; }
							if(curchannel==2) { return '<span>左转</span>';}
							if(curchannel==3) { return '<span>右转</span>';}
							if(curchannel==4) { return '<span>掉头</span>';}
							if(curchannel==5) { return '<span>行人</span>';}
							if(curchannel==6) { return '<span>非机动车</span>'; }
							if(curchannel=='A') { return '<span>直行+左转</span>'; }
							if(curchannel=='B') { return '<span>直行+左转+掉头</span>'; }
							if(curchannel=='C') { return '<span>直行+右转</span>'; }
						  
						  return '';
						}
				    }, {
				        field: 'inchannel4',
				        title: '车道4',
				        align: 'center',
				        width: 60,
				        formatter:function (val,row)
						{
							var curchannel =  allchannel.charAt(3); 
						   // alert(curchannel + "--"+allchannel);
							if(curchannel==1) { return '<span>直行</span>'; }
							if(curchannel==2) { return '<span>左转</span>';}
							if(curchannel==3) { return '<span>右转</span>';}
							if(curchannel==4) { return '<span>掉头</span>';}
							if(curchannel==5) { return '<span>行人</span>';}
							if(curchannel==6) { return '<span>非机动车</span>'; }
							if(curchannel=='A') { return '<span>直行+左转</span>'; }
							if(curchannel=='B') { return '<span>直行+左转+掉头</span>'; }
							if(curchannel=='C') { return '<span>直行+右转</span>'; }
						  
						  return '';
						}
				    }, {
				        field: 'inchannel5',
				        title: '车道5',
				        align: 'center',
				        width: 60,
				        formatter:function (val,row)
						{
							var curchannel =  allchannel.charAt(4); 
						    
							if(curchannel==1) { return '<span>直行</span>'; }
							if(curchannel==2) { return '<span>左转</span>';}
							if(curchannel==3) { return '<span>右转</span>';}
							if(curchannel==4) { return '<span>掉头</span>';}
							if(curchannel==5) { return '<span>行人</span>';}
							if(curchannel==6) { return '<span>非机动车</span>'; }
							if(curchannel=='A') { return '<span>直行+左转</span>'; }
							if(curchannel=='B') { return '<span>直行+左转+掉头</span>'; }
							if(curchannel=='C') { return '<span>直行+右转</span>'; }
						  
						  return '';
						}
				    }, {
				        field: 'inchannel6',
				        title: '车道6',
				        align: 'center',
				        width: 60,
				        formatter:function (val,row)
						{
							var curchannel =  allchannel.charAt(5); 
						    
							if(curchannel==1) { return '<span>直行</span>'; }
							if(curchannel==2) { return '<span>左转</span>';}
							if(curchannel==3) { return '<span>右转</span>';}
							if(curchannel==4) { return '<span>掉头</span>';}
							if(curchannel==5) { return '<span>行人</span>';}
							if(curchannel==6) { return '<span>非机动车</span>'; }
							if(curchannel=='A') { return '<span>直行+左转</span>'; }
							if(curchannel=='B') { return '<span>直行+左转+掉头</span>'; }
							if(curchannel=='C') { return '<span>直行+右转</span>'; }
						  
						  return '';
						}
				    }, {
				        field: 'inchannel7',
				        title: '车道7',
				        align: 'center',
				        width: 60,
				        formatter:function (val,row)
						{
							var curchannel =  allchannel.charAt(6); 
						    
							if(curchannel==1) { return '<span>直行</span>'; }
							if(curchannel==2) { return '<span>左转</span>';}
							if(curchannel==3) { return '<span>右转</span>';}
							if(curchannel==4) { return '<span>掉头</span>';}
							if(curchannel==5) { return '<span>行人</span>';}
							if(curchannel==6) { return '<span>非机动车</span>'; }
							if(curchannel=='A') { return '<span>直行+左转</span>'; }
							if(curchannel=='B') { return '<span>直行+左转+掉头</span>'; }
							if(curchannel=='C') { return '<span>直行+右转</span>'; }
						
						  
						  return '';
						}
				    }
					]]
				});

                $('#channel_tt').datagrid("loadData", data);

            });
        }
    </script>
    
	<body style="margin: 0; padding: 0;">

		<div id="winpage" class="alldiv" style="padding:20px">
			<br />
			<div id="tbsource" style="float: left">
				<table id="channel_tt"></table>
				<br />
				<div style="margin-bottom: 2px;">
					<a id="aRead" href="javascript:SignalRead()" class="button" style="width: 70px;"><span
					  	id="spanRead" class="ReadSignal icon"></span>读&nbsp;&nbsp;取</a>
					<a id="aWrite" href="javascript:signalwrite()" class="button" style="width: 70px;"><span
						id="spanWrite" class="CallSend icon"></span>下&nbsp;&nbsp;发</a>
				</div>
			</div>

		</div>

	</body>
</html>

