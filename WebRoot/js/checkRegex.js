function checkNumber(nubmer,id)
 {
     var re = /^[0-9]+.?[0-9]*$/;   //判断字符串是否为数字     //判断正整数 /^[1-9]+[0-9]*]*$/  
    
     if (!re.test(nubmer))
    {
    	
        alert("请输入数字");
        document.getElementById(id).value='';        
        return false;
     }
     else return true;
}
  
  
  function checkDecimal(nubmer,id,lenInt,lenDecimal)//判断带小数的
  {     
	  var tag = false;
	  var idValue = nubmer;
       if (checkNumber(nubmer))
       {
    	   
    	   for(i=0;i<idValue.length;i++)   
    	   {  
    	     if(idValue.charAt(i)=='.'){
    	      tag = true;
    	     }
    	   }
    	   if(tag)
    	   {
    		   if(idValue.toString().split(".")[0].length>lenInt){
    			     alert("整数位长度不能大于"+lenInt+"！");
    			       document.getElementById(id).value='';
    			       return;
    		   }
    		   else if(idValue.toString().split(".")[1].length>lenDecimal){
    			      alert("只能有"+lenDecimal+"个小数位！");
    			       document.getElementById(id).value='';
    			        return;
    		  }
    	   }
    	   else
    	   {
    		   if(idValue.toString().length>lenInt){
  			     alert("长度不能大于"+lenInt+"！");
  			       document.getElementById(id).value='';
  			       return;
    		   }
    	   }
    	     
         
       }
      
  }

	//验证时间格式   onChange="isdatecheck(this.value,this)"
  function checkTimePeriod(val,thiname)  
	{
		 v = val; 
		 n = thiname;
		 if (val != "")  //如果值不为空
		 {
			var reg = /^([0-1]?[0-9]|2[0-3]):([0-5][0-9]):([0-5][0-9])$/;//时间格式验证
			if (reg.test(val))
			 { 
			 }
			else 
			 {
				 alert(val+"为错误的时间!\n请重新输入正确的时间!\n正确的格式：00:00:00");				
				 window.event.returnValue=false;
				 n.focus();
				 n.select();				
			 }
		 }
	}  
  //开始时间和结束时间比较大小datecompare(this.property,'endT',this)
	function datecompare(id1,id2,obj)
	{			
		var datevalue1=document.getElementById(id1).value;
		var datevalue2=document.getElementById(id2).value;
		//alert("id1-1="+beginTi);
		if (datevalue1 != "" && datevalue2 != "")//如果开始时间和终止时间均不为空，才进行时间比较
		{	 
			if (datevalue1>=datevalue2)
			{
				alert(" 请检查您输入的时间：\n 终止时间先于或等于开始时间"); 
				window.event.returnValue=false;  
				obj.focus();
				obj.select();
				return false;
			}
			return true;
		}		 
	} 
  
   
  

 