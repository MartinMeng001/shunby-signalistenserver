<%@ page contentType="text/html; charset=gb2312"%>
<%@ page language="java" import="java.util.*" pageEncoding="gb2312"%>
<%@ page language="java" import="communicate.CommunicateListenAction;" %>
<%
	String path = request.getContextPath();
    String[] lightstatus =CommunicateListenAction.GetSingleStatusModel("192.168.0.37").getStatus();
   
%>
<!DOCTYPE html>
<html>
  <head>
    <title></title>
	<link rel="stylesheet" href="jeasyui/thems/default/easyui.css"
			type="text/css"></link>
		<link rel="stylesheet" href="jeasyui/thems/icon.css" type="text/css"></link>
		<link rel="stylesheet" href="CSS/jeasyui.css" type="text/css"></link>
		<script type="text/javascript" src="jeasyui/jquery-1.7.2.min.js"></script>
		<script type="text/javascript" src="jeasyui/jquery.easyui.min.js"></script> 
		<style type="text/css">
		   .crossbg
		   {
		     width: 400px;
		     hight:400px;
		     display:block;
		     border:1px solid #F00;
			 background-image: url(Image/Intersection/crossbg.jpg);
			 background-repeat: repeat-x
			 
			 
		   }
		</style>
		
  </head>
  
  <body>
      <div class="crossbg">
          <canvas id="myCanvas" width="400px" height="400"></canvas>
      </div>
     <SCRIPT src="js/common.js" type="text/javascript"></SCRIPT>
    <script type="text/javascript">
    
	
     $(function(){
       var status=<%=lightstatus[0]%>;
       alert(status);
       // $.sleep(3,function(){ timer= setInterval(CarMoveTest,100);});

     });
     function CarMoveTest()
     {   
        
         Car.SetCarStyle("Image/Intersection/bicycle_green.png");
         Car.timeCount++;
         var ctx = Car.GetCanvasObject();
         Car.ClaerRect(ctx);
         Car.southLeftMove(ctx,100,350,0,150);
         
        // var ctx2 =  Car.GetCanvasObject();
        // Car.NorthAndSouthStrightMove(ctx2,90,350,90,20);
        
     }
     var  Car ={
          timeCount:0,
          img: new Image(),
          canvasWidth:400,
          canvasHeight:400,
          GetCanvasObject: function()
					          {
					             var c=document.getElementById("myCanvas");
							     return cxt=c.getContext("2d")
					          },
		  SetCarStyle: function(picUrl)
		                     {
		                        this.img.src=picUrl;
		                     },
		  ClaerRect:function(ctx)
		                     {
		                        ctx.clearRect(0, 0, this.canvasWidth,this.canvasHeight);
		                        ctx.save(); 
		                     },
		  ChangeCarPosition: function(ctx,startPointX,startPointY)
							  {
							      	    //cxt = this.SetCanvasObject();
			                           // cxt.clearRect(0, 0, this.canvasWidth,this.canvasHeight);
	                 					cxt.save(); 
	                				    cxt.translate(startPointX, startPointY); 
	                 					cxt.drawImage(this.img, 0, 0);
	               					    cxt.restore();
							  },
		  WestAndEstStraightMove: function(ctx,startPointX,startPointY,endPointX,endPointY)
		                     {     
		                           if(endPointX>startPointX)
		                           {   
			                            var distance =endPointX-startPointX;
			                          
			                            if(this.timeCount<distance)
			                            {
			                               this.ChangeCarPosition(ctx,startPointX+this.timeCount,startPointY);
			                            }
			                            
               					   }else
               					   {
               					       var distance =startPointX-endPointX;
               					        if(this.timeCount<distance)
			                            {
			                                this.ChangeCarPosition(ctx,startPointX-this.timeCount, startPointY);
			                            }      
               					   }
		                     },
		   NorthAndSouthStrightMove:function(ctx,startPointX,startPointY,endPointX,endPointY)
		                     {     
		                           if(endPointY>startPointY)
		                           {
			                            var distance =endPointY-startPointY
			                            if(this.timeCount<distance)
			                            {
			                                this.ChangeCarPosition(ctx,startPointX,startPointY+this.timeCount);
			                                
			                            }  
			                           
               					   }else
               					   {
               					       var distance =startPointY-endPointY;
               					       if(this.timeCount<distance)
			                            {
			                                this.ChangeCarPosition(ctx,startPointX, startPointY-this.timeCount);
			                                
			                            }  
               					 
               					   }
		                     },
		    westLeftMove:function(ctx,startPointX,startPointY,endPointX,endPointY)
		                     {     
		                            var distance =startPointY-endPointY        
		               			       if(this.timeCount<distance)
			                            {
			                                 this.ChangeCarPosition(ctx,startPointX+this.timeCount,startPointY-this.timeCount);
			                            }  
		                     },
		    eastLeftMove : function(ctx,startPointX,startPointY,endPointX,endPointY)
		                     {     
		                            var distance =endPointY-startPointY
		                             if(this.timeCount<distance)
			                            {
			                                  this.ChangeCarPosition(ctx,startPointX-this.timeCount,startPointY+this.timeCount);
			                                
			                            } 
			                           
		                     },
		    northLeftMove :function(ctx,startPointX,startPointY,endPointX,endPointY)
		                     {     
		                            var distance =endPointY-startPointY
		                            if(this.timeCount<distance)
			                            {
			                                 this.ChangeCarPosition(ctx,startPointX+this.timeCount,startPointY+this.timeCount);
			                                
			                            } 

		                     },
		    southLeftMove: function(ctx,startPointX,startPointY,endPointX,endPointY)
		                     {     
		                             var distance =startPointY-endPointY
		                 
		                               if(this.timeCount<distance)
			                            {     
			                                  this.ChangeCarPosition(ctx,startPointX-this.timeCount,startPointY-this.timeCount);    
			                            }           
		                     }

     }
    </script>
  </body>
</html>
