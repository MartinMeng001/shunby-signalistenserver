function getRootPath(){  
    //获取当前网址，如：http://localhost:8080/SMP/page/frame/frameIndex.jsp 
    var curWwwPath=window.document.location.href;  
    //获取主机地址之后的目录，如： SMP/page/frame/frameIndex.jsp 
    var pathName=window.document.location.pathname;  
    var pos=curWwwPath.indexOf(pathName);  
    //获取主机地址，如： http://localhost:8080 
    var localhostPaht=curWwwPath.substring(0,pos);  
    //获取带"/"的项目名，如：/SMP
    var projectName=pathName.substring(0,pathName.substr(1).indexOf('/')+1);  
    return(localhostPaht+projectName);  
}  


$(function(){
	 isAuthority("CheckAuthority.action",getRootPath()); 
});
               

function CloseWin() {
	$("#winEdit").window('close');	
}

function CloseWinAndFooter(footerId) 
{
	$("#WinDiv").hide(); 
	$("#"+footerId, parent.document).remove();
	var txtCount= parseInt($("#txtCount", parent.document).val())-1;
	$("#txtCount", parent.document).val(txtCount);
}


function isAuthority(url,path)
   {
		$.getJSON(url,function(data)
		{
			if (data==null){}
			else{
				if(data.status==100)
				{
					top.location.href=path+"/Login.jsp" ;
				}
				 else if(data.status==200)
				 {
					 top.location.href=path+"/Login.jsp";
				 }
			}
		
		});	
	} 
   
   
   function checkField(url,params)
   {
   
	   $.post(url,params,function(data)
			{
				    document.getElementById("lbCheckField").innerHTML="";				 
				    if(data.length>0)
				    	    
				   	for(var i=0;i<data.length;i++)
				   	{  
				   		document.getElementById("lbCheckField").innerHTML+=data[i].field+"</br>";
				   	 }
				   	
				   	  else
				   	  { 
				   	       		              
		                 $.post(url, params, LoadData, 'json');                             
		                 CloseWind();
		              }
		   		    	
			},"json"); 
   }
   
   
	function initPageStyle() {
		var nwidth = $(document).width() - 1016;
		var bgw = parseInt(nwidth / 2);
		$("#ntitle").width(($(document).width()-1024)/2);
		$("#ntitle2").width(($(document).width()-1024)/2);
		$("#mtitle").width(bgw);
		$("#mtitle2").width(bgw);
		$("#botomleft").width(($(document).width()-1001)/2);
		$("#botomright").width(($(document).width()-1001)/2);
		$("#bottomMid").width(1001);
		$("#middleleft").width(($(document).width()-1016)/2);
		$("#middleright").width(($(document).width()-1016)/2);
		$("#down").width($(document).width());
		$("#down").height();
		$("#middlebottom").height($(document).height()-120-511-48);
		
	}
	
	function openWin(winid,ctitle,cwidth,cheight,cpage)
	{
		$(winid).window({
			title: ctitle,
			width: cwidth,
			height:cheight,
			modal: true,
			shadow: false,
			closable: true,
			draggable: false,
			minimizable:false,
			maximizable:false,
			resizable:false,
			collapsible:false,
			zIndex:999,
			inline:false
			});
		$(winid).load(cpage);
		$(winid).window('center');  	    
	}
	
	
	function openModalWin(winid,ctitle,cwidth,cheight,cpage)
	{
		 $(winid).window({
			title: ctitle,
			width: cwidth,
			height:cheight,
			modal: true,
			shadow: false,
			closable: true,
			draggable: true,
			minimizable:false,
			maximizable:false,
			resizable:false,
			collapsible:false,
			zIndex:999,
			inline:false
			});
	   $(winid).load(cpage);
	    
	}
	 function formatsharp(val,row)
     {
         if(val==1)
         {
                return '<span class="crossTenSharp"><img  src="../../../Image/Intersection/lukou_01.jpg"/></span>';
     	 }
         if(val==2)
         {
        	 return '<span class="crossTenSharp"><img  src="../../../Image/Intersection/lukou_02.jpg"/></span>';
 	     }
         if(val==3)
         {
                return '<span class="crossTenSharp"><img  src="../../../Image/Intersection/lukou_03.jpg"/></span>';
     	 }
         if(val==4)
         {
        	 return '<span class="crossTenSharp"><img  src="../../../Image/Intersection/lukou_04.jpg"/></span>';
 	     }
         if(val==5)
         {
                return '<span class="crossTenSharp"><img  src="../../../Image/Intersection/lukou_05.jpg"/></span>';
     	 }
         if(val==6)
         {    
        	 return '<span class="crossTenSharp"><img  src="../../../Image/Intersection/lukou_06.jpg"/></span>';
 	     }
         if(val==7)
         {
        	 return '<span class="crossTenSharp"><img  src="../../../Image/Intersection/lukou_07.jpg"/></span>';
 	     }
    }
	function formatdirection(val,row)
	{
		if(val==1)
		  {
			  return '<span>北</span>';
		  }
		else if(val==2)
		  {
			  return '<span>东北</span>';
		  }
		else if(val==4)
		  {
			  return '<span>东</span>';
		  }
		else if(val==5)
		  {
			  return '<span>东南</span>';
		  }
		else if(val==7)
		  {
			  return '<span>南</span>';
		  }
		else if(val==8)
		  {
			  return '<span>西南</span>';
		  }
		else if(val==3)
		  {
			  return '<span>西</span>';
		  }
		else if(val==6)
		  {
			  return '<span>西北</span>';
		  }
	  
	  return '北';
	}
	
	
	function GetMapURL()
	{
		 $.ajax({
		      url: '../../../js/mapGraph.xml',
		      dataType : 'xml',
		      cache: false, 
		      success: function(xml) {
		            $("maps", xml).each(function(map) {
		            	return $(this).text();
		            });
		      }
		 });		 
	}
	function toDecimal2(x) {   
        var f = parseFloat(x);   
        if (isNaN(f)) {   
            return false;   
        }   
        var f = Math.round(x*100)/100;   
        var s = f.toString();   
        var rs = s.indexOf('.');   
        if (rs < 0) {   
            rs = s.length;   
            s += '.';   
        }   
        while (s.length <= rs + 2) {   
            s += '0';   
        }   
        return s;   
    }   
	Array.prototype.indexOf = function(val) { // prototype 给数组添加属性
        for (var i = 0; i < this.length; i++) { // this是指向数组，this.length指的数组类元素的数量
            if (this[i] == val) return i; // 数组中元素等于传入的参数，i是下标，如果存在，就将i返回
        }
        return -1;  
    };
    Array.prototype.remove = function(val) {   // prototype 给数组添加属性
        var index = this.indexOf(val);  // 调用index()函数获取查找的返回值
        if (index > -1) {
            this.splice(index, 1);  // 利用splice()函数删除指定元素，splice()
									// 方法用于插入、删除或替换数组的元素
        }
    };
    Date.prototype.format = function(format) //author: meizz
    {
      var o = {
        "M+" : this.getMonth()+1, //month
        "d+" : this.getDate(), //day
        "h+" : this.getHours(), //hour
        "m+" : this.getMinutes(), //minute
        "s+" : this.getSeconds(), //second
        "q+" : Math.floor((this.getMonth()+3)/3), //quarter
        "S" : this.getMilliseconds() //millisecond
      }
      if(/(y+)/.test(format)) format=format.replace(RegExp.$1,
        (this.getFullYear()+"").substr(4 - RegExp.$1.length));
      for(var k in o)if(new RegExp("("+ k +")").test(format))
        format = format.replace(RegExp.$1,
          RegExp.$1.length==1 ? o[k] :
            ("00"+ o[k]).substr((""+ o[k]).length));
      return format;
    }
