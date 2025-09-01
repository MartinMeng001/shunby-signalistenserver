package AcutatedForitop;

public class acutedAglorithm {
	//接口
	public static byte phaseno;	
	public static byte CurrentPhaseGreenTime;
	public static byte GreenTime;
	public static int [][]detdata;
	public static int NodeType;
	public static int linknum;
	
	public static byte lastphaseno;
	
	byte Tmin=5;
	byte delta=2;
	byte [][] lamp;
	int allredtime=1;//全红时间
	int ambertime=3;//黄闪时间
	int i;
	boolean switchflag=false;
	public static final byte CROSS=1; //十字路口
	public static final byte WCROSS=2; //西丁字路叄1�7
	public static final byte SCROSS=3; //南丁字路叄1�7
	public static final byte ECROSS=4; //东丁字路叄1�7
	public static final byte NCROSS=5; //北丁字路叄1�7
	
	newblackboard bb=new newblackboard();
	acutedAglorithm(byte _phaseno,byte _CurrentPhaseGreenTime,byte _GreenTime,int _NodeType,int _linknum, byte _lastphaseno)
	{
		System.out.println("ini!!!!!!!");
		//delta感应增加时间妄1�7�1�7,Tmaxth\Tmin朄1�7大时闄1�7,DetectOn每个支道，每个车道的棄1�7测器状�1�7�1�7,detdata每个支道的检测状怄1�7
		//phaseno,lastphaseno,GreenTime 绿灯持续时间,NodeType路口形状
		CurrentPhaseGreenTime=_CurrentPhaseGreenTime;	
		GreenTime=_GreenTime;
		linknum=_linknum;
		NodeType=_NodeType;
		phaseno=_phaseno;
		lastphaseno=_lastphaseno;
		this.lamp = new byte[_linknum][2];
		for(int i=0;i<2;i++)
		{
			newblackboard.Tmaxth[i]=90;
			newblackboard.Tmaxlt[i]=60;
		}
		 for (int i=0;i<_linknum;i++)  
	        {
			 this.lamp[i][0]=15; 
			 this.lamp[i][1]=15;
	        }
		changelamp(_phaseno);           //初始相位
	}
	public byte[][] acuted(int [][]_detdata){
		detdata=_detdata;
		if (phaseno==lastphaseno)  // 相位没变 
		{
			GreenTime++;                             //绿灯时间劄1�7
			if ( GreenTime%delta==0 )
			{
				//System.out.println("acuted work!!!!!!!");
				Actuatedlamp(NodeType);               //感应控制
			}
			JudgeLamp(NodeType);
		}
		else if (phaseno != lastphaseno)              //相位变化
	    {
	    	//System.out.println("green time is"+GreenTime);
	    	if (switchflag)                   
	    	{
	    		amberlamp(lastphaseno,phaseno);
	    		ambertime--;
	    		if (ambertime==0)
	    		{
 	     	    if (((lastphaseno==1)&&((phaseno==5)|(phaseno==6)))|((lastphaseno==3)&&((phaseno==7)|(phaseno==8)))|(lastphaseno==5)|(lastphaseno==6)|(lastphaseno==7)|(lastphaseno==8))
 	     	    {	
 	     	    	allredtime=0;
 	     	    }
 	     	    else
 	     	    {
 	     	    	for (i=0;i<linknum;i++)  
	 	  		    {
	 	  			   lamp[i][0]=15; //全红
	 	  			   lamp[i][1]=15; //全红
	 	  		    }
 	     	    	//System.out.println("green time1 is"+GreenTime);
	 	     	    allredtime--;
 	     	    	ambertime=1;
 	     	    }
 	     	    if (allredtime==0)
 	     	    {
 	     	    	switchflag=false;
 	     	    	allredtime=1;
 	     	    }
	    		}
	    	}
	    	else
	    	{
	     	    for (i=0;i<linknum;i++)  
	  		    {
	  			   lamp[i][0]=15; //初始为全纄1�7
	  			   lamp[i][1]=15; //初始为全纄1�7
	  		    }
	    		changelamp(phaseno);             //更新信号灯状态码
	    		
	    		//recover the maxtime
	    		if(newblackboard.oldPhaseMax!=0)
	    		{
	    			if(lastphaseno==1)
	    			{
	    				newblackboard.Tmaxth[0]=newblackboard.oldPhaseMax;
	    			}
	    			else if(lastphaseno==2)
	    			{
	    				newblackboard.Tmaxlt[0]=newblackboard.oldPhaseMax;
	    			}
	    			else if(lastphaseno==3)
	    			{
	    				newblackboard.Tmaxth[1]=newblackboard.oldPhaseMax;
	    			}
	    			else if(lastphaseno==4)
	    			{
	    				newblackboard.Tmaxlt[1]=newblackboard.oldPhaseMax;
	    			}
	    			newblackboard.oldPhaseMax=0;
	    		}
	    		//recover the maxtime
	    		System.out.print("Phase"+lastphaseno+"="+GreenTime+" ");
		    if (lastphaseno==4)
		    	//System.out.println();/**/
	    		GreenTime=0;                     //每相位开始，绿灯持续时间清零
	    		CurrentPhaseGreenTime=Tmin;
	    		lastphaseno=phaseno;
	    		
	    	
	    	}
	    }
		return lamp;
		//return new ThreeTuple;
		}
	public byte[] returninformation(){
		byte[] cc = new byte[4];
		cc[0]=CurrentPhaseGreenTime;
		cc[1]=GreenTime;
		cc[2]=phaseno;
		cc[3]=lastphaseno;
		//System.out.println("newagentphasenofirst"+phaseno+"GreenTime"+GreenTime+"CurrentPhaseGreenTime"+CurrentPhaseGreenTime+"lastphaseno"+lastphaseno);
		return cc;		
	}
	private void changelamp(byte phaseno) {
		// TODO Auto-generated method stub
		if (NodeType == CROSS)
		{
			if (phaseno==1) //added by zxl 南北直行
			{
		        lamp[1][0]=8;
		        lamp[3][0]=8;
			}
			else if (phaseno==2) //added by zxl 南北左转
			{
		        lamp[1][0]=7;
		        lamp[3][0]=7;
			}
			else if (phaseno==3) //added by zxl 东西直行
			{
		        lamp[0][0]=8;
		        lamp[2][0]=8;
			}
			else if (phaseno==4) //added by zxl  东西左转
			{
		        lamp[0][0]=7;
		        lamp[2][0]=7;
			}
			else if (phaseno==5) 
			{
		        lamp[1][0]=0; //added by zxl 南直
			}
			else if (phaseno==6)
			{
		        lamp[3][0]=0; //added by zxl 北直
			}
			else if (phaseno==7)
			{
				lamp[2][0]=0; //added by zxl 西直
			}
			else if (phaseno==8)
			{
				lamp[0][0]=0; //added by zxl 东直
			}
			else
			{}
		}
		else if (NodeType == WCROSS)
		{
			if (phaseno==1)    //南北直行
			{
		        lamp[1][0]=8;
		        lamp[2][0]=8;
			}
			else if (phaseno==2) //南左轄1�7
			{
		        lamp[1][0]=7;
			}
			else if (phaseno==3) //西左轄1�7
			{
		        lamp[0][0]=7;
			}
		}
		else if (NodeType == NCROSS)
		{
			if (phaseno==1)    //东西直行
			{
		        lamp[0][0]=8;
		        lamp[1][0]=8;
			}
			else if (phaseno==2) //西左轄1�7
			{
		        lamp[0][0]=7;
			}
			else if (phaseno==3) //北左轄1�7
			{
		        lamp[2][0]=7;
			}
		}
		else   //added by zxl 南丁字，东丁孄1�7 
		{
			if (phaseno==1)    //东西直行
			{
		        lamp[0][0]=8;
		        lamp[2][0]=8;
			}
			else if (phaseno==2) //东左轄1�7
			{
		        lamp[2][0]=7;
			}
			else if (phaseno==3) //南左轄1�7
			{
		        lamp[1][0]=7;
			}
		}
	}

	protected void JudgeLamp(int nodeType2) {
		// TODO Auto-generated method stub
		byte nextphase;
		//System.out.println(newblackboard.Tmaxlt[0]+";"+newblackboard.Tmaxlt[1]+";"+newblackboard.Tmaxth[0]+";"+newblackboard.Tmaxth[1]);
		if ( nodeType2 == CROSS )   //十字路口
		{
			if (phaseno==1)       //南北直行
			{
				if ((GreenTime>=CurrentPhaseGreenTime)|(GreenTime>=newblackboard.Tmaxth[0]))
				{
					nextphase=2;								  //南北左转	
				    changephase(nextphase);
				}
			}
			else if (phaseno==2)   //南北左转
			{
				if ((GreenTime>=CurrentPhaseGreenTime)|(GreenTime>=newblackboard.Tmaxlt[0]))
				{
					nextphase=3;                                   //东西直行
					changephase(nextphase);
				}
			}
			else if (phaseno==3)   //东西直行
			{
				if ((GreenTime>=CurrentPhaseGreenTime)|(GreenTime>=newblackboard.Tmaxth[1]))
				{
					nextphase=4;                                   //东西左转
					changephase(nextphase);
		
				}
			}
			else if (phaseno==4)    //东西左转
			{
				if ((GreenTime>=CurrentPhaseGreenTime)|(GreenTime>=newblackboard.Tmaxlt[1]))
				{
					nextphase=1;                                 //南北直行 
					changephase(nextphase);
				}
			}
			else
			{}
		}
		else   //丁字路口               added by zxl "-|"型路叄1�7 
		{
			if (phaseno==1)       //南北直行
			{
				if ((GreenTime>=CurrentPhaseGreenTime)|(GreenTime>=newblackboard.Tmaxth[1]))
				{
					nextphase=2;								  //南左轄1�7	
				    changephase(nextphase);
				}
			}
			else if (phaseno==2)   //南左轄1�7
			{
				if ((GreenTime>=CurrentPhaseGreenTime)|(GreenTime>=newblackboard.Tmaxlt[1]))
				{
					nextphase=3;                                   //西左轄1�7
					changephase(nextphase);
				}
			}
			else if (phaseno==3)   //西左轄1�7
			{
				if ((GreenTime>=CurrentPhaseGreenTime)|(GreenTime>=newblackboard.Tmaxth[0]))
				{
					nextphase=1;                                   //南北直行
					changephase(nextphase);
		
				}
			}
		}
	}
	private void amberlamp(byte lastno,byte nextno) {
		// TODO Auto-generated method stub
		if (NodeType == CROSS)
		{
			if (lastno==1)  //南北直行
			{
				if (nextno==2) //南北左转
				{
			        lamp[1][1]=8; //added by zxl 南左 
			        lamp[3][1]=8; //added by zxl 北左
				}
				else if (nextno==5)
				{
					lamp[1][1]=15;
					lamp[3][1]=8;
				}
				else if (nextno==6)
				{
					lamp[1][1]=8;
					lamp[3][1]=15;
				}
			}
			else if (lastno==2)  //added by zxl 南北左转 
			{
		        lamp[1][1]=7;
		        lamp[3][1]=7;
			}
			else if (lastno==3)  //added by zxl 东西直行
			{
		        if (nextno==4)    
		        {
					lamp[0][1]=8;
			        lamp[2][1]=8;
		        }
		        else if (nextno==7)
		        {
					lamp[0][1]=8;
			        lamp[2][1]=15;
		        }
		        else if (nextno==8)
		        {
					lamp[0][1]=15;
			        lamp[2][1]=8;
		        }
			}
			else if (lastno==4)  //added by zxl 东西左转
			{
		        lamp[0][1]=7;
		        lamp[2][1]=7;
			}
			else if (lastno==5)
			{
		        lamp[1][1]=8;
			}
			else if (lastno==6)
			{
		        lamp[3][1]=8;
			}
			else if (lastno==7)
			{
				lamp[2][1]=8;
			}
			else if (lastno==8)
			{
				lamp[0][1]=8;
			}
			else
			{}
		}
		else if (NodeType == WCROSS)
		{
			if (lastno==1)  //南北直行
			{
				if (nextno==2) //南左轄1�7
				{
			        lamp[1][1]=8;
			        lamp[2][1]=8;
				}
			}
			else if (lastno==2)  //南左轄1�7
			{
		        lamp[1][1]=7;
			}
			else if (lastno==3)  //西左轄1�7
			{
		        lamp[0][1]=7;
			}
		}
		else if (NodeType == NCROSS)  //北丁孄1�7
		{
			if (lastno==1)  //东西直行
			{
				if (nextno==2) //西左轄1�7
				{
			        lamp[0][1]=8; // added by zxl 东左（无＄1�7
			        lamp[1][1]=8; // added by zxl 南左（无＄1�7
				}
			}
			else if (lastno==2)  //西左轄1�7
			{
		        lamp[0][1]=7;
			}
			else if (lastno==3)  //北左轄1�7
			{
		        lamp[2][1]=7;
			}
		}
		else   //南丁字，东丁孄1�7
		{
			if (lastno==1)  //东西直行，南北直衄1�7
			{
				if (nextno==2) //东左转，北左轄1�7
				{
			        lamp[0][1]=8;
			        lamp[2][1]=8;
				}
			}
			else if (lastno==2)  //东左转，北左轄1�7   added by zxl（东丁字路口＄1�7
			{
		        lamp[2][1]=7; //added by zxl 禁止 ＄1�7
			}
			else if (lastno==3)  //南左转，东左轄1�7   added by zxl（南丁字路口＄1�7
			{
		        lamp[1][1]=7; 
			}
		}
	}
	private void Actuatedlamp(int nodeType2) {//acuted
			// TODO Auto-generated method stub
			int deton;
			if (nodeType2 == CROSS)
			{
				if (phaseno==1)       //东西直行
				{
					deton = detdata[0][0]|detdata[2][0]; // added by zxl [1][0]南直  [3][0]北直
					if (deton>0)
						CurrentPhaseGreenTime+=delta;
			
				}
				else if (phaseno==2)   //东西左转
				{
					deton = detdata[0][1]|detdata[2][1];   //南北左转车辆棄1�7浄1�7  added by zxl [1][1]南左  [3][1]北左 
					if (deton>0)
						CurrentPhaseGreenTime+=delta;
				}
				else if (phaseno==3)   //南北
				{
					deton = detdata[1][0]|detdata[3][0];  //added by zxl [0][0]东直  [2][0]西直
					if (deton>0)
						CurrentPhaseGreenTime+=delta;
				}
				else if (phaseno==4)    //南北左转
				{
					deton = detdata[1][1]|detdata[3][1];  //added by zxl [0][1]丄1�7 巄1�7  [2][1]西左 
					if (deton>0)
						CurrentPhaseGreenTime+=delta;
				}
				else
				{}
			}
			else if (nodeType2 == WCROSS)  //西丁孄1�7   added by zxl "-|"型路叄1�7
			{
				if (phaseno==1)       //南北直行
				{
					deton = detdata[1][0]|detdata[2][0];
					if (deton>0)
						CurrentPhaseGreenTime+=delta;
			
				}
				else if (phaseno==2)   //南左轄1�7
				{
					deton = detdata[1][1];   //南左转车辆检浄1�7
					if (deton>0)
						CurrentPhaseGreenTime+=delta;
				}
				else if (phaseno==3)    //西左轄1�7
				{
					deton = detdata[0][1];
					if (deton>0)
						CurrentPhaseGreenTime+=delta;
				}
				else
				{}
			}
			else if (nodeType2 == NCROSS) //北丁孄1�7   
			{
				if (phaseno==1)       //东西直行
				{
					deton = detdata[0][0]|detdata[1][0];
					if (deton>0)
						CurrentPhaseGreenTime+=delta;
				}
				else if (phaseno==2)   //西左轄1�7
				{
					deton = detdata[0][1];   //西左转车辆检浄1�7
					if (deton>0)
						CurrentPhaseGreenTime+=delta;
				}
				else if (phaseno==3)    //北左轄1�7
				{
					deton = detdata[2][1];
					if (deton>0)
						CurrentPhaseGreenTime+=delta;
				}
				else
				{}
			}
			else  //南丁字，东丁孄1�7
			{
				if (phaseno==1)       //东西直行，南北直衄1�7
				{
					deton = detdata[0][0]|detdata[2][0];
					if (deton>0)
						CurrentPhaseGreenTime+=delta;
			
				}
				else if (phaseno==2)   //东左转，北左轄1�7
				{
					deton = detdata[2][1];   //东左转�1�7�北左转车辆棄1�7浄1�7
					if (deton>0)
						CurrentPhaseGreenTime+=delta;
				}
				else if (phaseno==3)    //南左转，东左轄1�7
				{
					deton = detdata[1][1];
					if (deton>0)
						CurrentPhaseGreenTime+=delta;
				}
				else
				{}
			}
		}

		private void changephase(byte nextphase) {
			// TODO Auto-generated method stub
				lastphaseno=phaseno;
				phaseno=nextphase;
				ambertime=4;
				switchflag=true;
		}
}
