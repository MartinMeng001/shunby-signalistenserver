package AcutatedForitop;

public class start {
	     static byte phaseno = 1;
	     static byte lastphaseno = 1;
	     static byte CurrentPhaseGreenTime = 30;
	     static byte GreenTime = 0;	
	     static int NodeType = 1; //路口类型 1; 十字路口 2; 西丁字路叄1�7 3; 南丁字路叄1�7 4; 东丁字路叄1�7 5; 北丁字路叄1�7
	     static int linknum=4;
	     static byte [][]lamp;//0直行＄1�7�转＄1�7//15全红＄1�7�灯＄1�7�灯
	     static int [][]detdata=new int[linknum][2] ;//0直行1左转；非零为有车，零为无车，0东，1南，2西，3北
	
	     
	     
	     //二维数组， 阻塞路口方向  0东，1南，2西，3北; 阻塞方向   0直行1左转 ;  1 阻塞
	     //四相位分别为 东西直行， 东西左转， 南北直行，南北左转
	public static int [][] callPhase(boolean [][] blocklamp, acuted a  ) {
		
		int [][] rtn=new int[linknum][2];
		 //0 红灯 1绿灯 2黄灯	
		rtn[0][0]= 0;	
		rtn[0][1]= 0;	
		rtn[1][0]= 0;	
		rtn[1][1]= 0;	
		rtn[2][0]= 0;	
		rtn[2][1]= 0;	
		rtn[3][0]= 0;	
		rtn[3][1]= 0;		
		
		
		
		
		//acuted a=new acuted(phaseno,  lastphaseno,  CurrentPhaseGreenTime,  GreenTime,  NodeType);
		//while(true)
		//{
			for(int i=0;i<linknum;i++)
			{
				double w=Math.random();
				double m=Math.random();
				if(w>0.5)
				{
					detdata[i][0]=1;
				}else{detdata[i][0]=0;}
				if(m>0.5)
				{
				detdata[i][1]=1;
				}else{detdata[i][1]=0;}
			}
			lamp=a.action(detdata);
			//System.out.println(lamp[0][0] + "," +lamp[0][1] + ","+ lamp[1][0] + "," +lamp[1][1] + ","+
			//		lamp[2][0] + "," +lamp[2][1] + ","+ lamp[3][0] + "," +lamp[3][1] );
			/*if (phaseno==1) //added by zxl 南北直行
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
			}*/
			
			
			if((lamp[1][0] == 8) &&(lamp[1][1] != 8)  ){
				if (blocklamp[1][0]== false) rtn[1][0]= 1;
				if (blocklamp[3][0]== false) rtn[3][0]= 1;
				//相位1，绿灯	第三个数据是8
			}
			else if( (lamp[1][0] == 8) &&(lamp[1][1] == 8) ){
				if (blocklamp[1][0]== false) rtn[1][0]= 2;
				if (blocklamp[3][0]== false) rtn[3][0]= 2;
				//相位1，黄灯	第三，四个数据是8
			}
			else if( (lamp[1][0] == 7) &&(lamp[1][1] != 7)  ){
				//相位2，绿灯	第三个数据是7
				if (blocklamp[1][1]== false) rtn[1][1]= 1;	
				if (blocklamp[3][1]== false) rtn[3][1]= 1;	
			}
			else if( (lamp[1][0] == 7) &&(lamp[1][1] == 7)  ){
				//相位2，黄灯	第三，四个数据是7
				if (blocklamp[1][1]== false) rtn[1][1]= 2;	
				if (blocklamp[3][1]== false) rtn[3][1]= 2;	
			}
			else if((lamp[0][0] == 8) &&(lamp[0][1] != 8)){
				//相位3，绿灯	第一个数据是8
				if (blocklamp[0][0]== false) rtn[0][0]= 1;	
				if (blocklamp[2][0]== false) rtn[2][0]= 1;	
			}
			else if((lamp[0][0] == 8) &&(lamp[0][1] == 8)){
				//相位3，黄灯	第一、二个数据是8
				if (blocklamp[0][0]== false) rtn[0][0]= 2;	
				if (blocklamp[2][0]== false) rtn[2][0]= 2;
			}
			else if((lamp[0][0] == 7) &&(lamp[0][1] != 7)){
				//相位4，绿灯	第一个数据是7
				if (blocklamp[0][1]== false) rtn[0][1]= 1;	
				if (blocklamp[2][1]== false) rtn[2][1]= 1;	
			}
			else if((lamp[0][0] == 7) &&(lamp[0][1] == 7)){
				//相位4，黄灯	前两个数据是7
				if (blocklamp[0][1]== false) rtn[0][1]= 2;	
				if (blocklamp[2][1]== false) rtn[2][1]= 2;	
			}				
			else if((lamp[0][0] == 7) &&(lamp[0][1] == 7)
					&&(lamp[1][0] == 7)&&(lamp[1][1] == 7)
					&&(lamp[2][0] == 7)&&(lamp[2][1] == 7)
					&&(lamp[3][0] == 7)&&(lamp[3][1] == 7)){
				//全红	8个数据都是15
			}
			return rtn;
				
		//}


	}
	
public static int [][] callPhaseOne(boolean [][] blocklamp, acuted a  ) {
		
		int [][] rtn=new int[linknum][2];
		 //0 红灯 1绿灯 2黄灯	
		rtn[0][0]= 0;	
		rtn[0][1]= 0;	
		rtn[1][0]= 0;	
		rtn[1][1]= 0;	
		rtn[2][0]= 0;	
		rtn[2][1]= 0;	
		rtn[3][0]= 0;	
		rtn[3][1]= 0;		
		

		for(int i=0;i<linknum;i++)
		{
			double w=Math.random();
			double m=Math.random();
			
			if(w>0.5)
			{
				detdata[i][0]=1;
			}else{
				detdata[i][0]=0;
			}
			if(m>0.5)
			{
				detdata[i][1]=1;
			}else{
				detdata[i][1]=0;
			}
			
		}
	    //拥堵
		if (blocklamp[1][0]== true) detdata[1][0]=1;
		if (blocklamp[1][1]== true) detdata[1][1]=1;
		if (blocklamp[2][0]== true) detdata[2][0]=1;
		if (blocklamp[2][1]== true) detdata[2][1]=1;
		if (blocklamp[0][0]== true) detdata[0][0]=1;
		if (blocklamp[0][1]== true) detdata[0][1]=1;
		if (blocklamp[3][0]== true) detdata[3][0]=1;
		if (blocklamp[3][1]== true) detdata[3][1]=1;
		
		
		lamp=a.action(detdata);

		if((lamp[1][0] == 8) &&(lamp[1][1] != 8)  ){
			if (blocklamp[1][0]== false) rtn[1][0]= 1;
			if (blocklamp[3][0]== false) rtn[3][0]= 1;
			//相位1，绿灯	第三个数据是8
		}
		else if( (lamp[1][0] == 8) &&(lamp[1][1] == 8) ){
			if (blocklamp[1][0]== false) rtn[1][0]= 2;
			if (blocklamp[3][0]== false) rtn[3][0]= 2;
			//相位1，黄灯	第三，四个数据是8
		}
		else if( (lamp[1][0] == 7) &&(lamp[1][1] != 7)  ){
			//相位2，绿灯	第三个数据是7
			if (blocklamp[1][1]== false) rtn[1][1]= 1;	
			if (blocklamp[3][1]== false) rtn[3][1]= 1;	
		}
		else if( (lamp[1][0] == 7) &&(lamp[1][1] == 7)  ){
			//相位2，黄灯	第三，四个数据是7
			if (blocklamp[1][1]== false) rtn[1][1]= 2;	
			if (blocklamp[3][1]== false) rtn[3][1]= 2;	
		}
		else if((lamp[0][0] == 8) &&(lamp[0][1] != 8)){
			//相位3，绿灯	第一个数据是8
			if (blocklamp[0][0]== false) rtn[0][0]= 1;	
			if (blocklamp[2][0]== false) rtn[2][0]= 1;	
		}
		else if((lamp[0][0] == 8) &&(lamp[0][1] == 8)){
			//相位3，黄灯	第一、二个数据是8
			if (blocklamp[0][0]== false) rtn[0][0]= 2;	
			if (blocklamp[2][0]== false) rtn[2][0]= 2;
		}
		else if((lamp[0][0] == 7) &&(lamp[0][1] != 7)){
			//相位4，绿灯	第一个数据是7
			if (blocklamp[0][1]== false) rtn[0][1]= 1;	
			if (blocklamp[2][1]== false) rtn[2][1]= 1;	
		}
		else if((lamp[0][0] == 7) &&(lamp[0][1] == 7)){
			//相位4，黄灯	前两个数据是7
			if (blocklamp[0][1]== false) rtn[0][1]= 2;	
			if (blocklamp[2][1]== false) rtn[2][1]= 2;	
		}				
		else if((lamp[0][0] == 7) &&(lamp[0][1] == 7)
				&&(lamp[1][0] == 7)&&(lamp[1][1] == 7)
				&&(lamp[2][0] == 7)&&(lamp[2][1] == 7)
				&&(lamp[3][0] == 7)&&(lamp[3][1] == 7)){
			//全红	8个数据都是15
		}
		return rtn;


	}

	/*public static void main(String[] args) {
		phaseno=1;
		lastphaseno=1;
		CurrentPhaseGreenTime=30;
		GreenTime=0; 
		NodeType=1;
		
		acuted a=new acuted(phaseno,  lastphaseno,  CurrentPhaseGreenTime,  GreenTime,  NodeType);
		while(true)
		{
			for(int i=0;i<linknum;i++)
			{
				double w=Math.random();
				double m=Math.random();
				if(w>0.5)
				{
					detdata[i][0]=1;
				}else{detdata[i][0]=0;}
				if(m>0.5)
				{
				detdata[i][1]=1;
				}else{detdata[i][1]=0;}
			}
			lamp=a.action(detdata);
			for(int i=0;i<linknum;i++)
			{
				System.out.println("Lamp"+i+" : "+lamp[i][0]+" "+lamp[i][1]);
				
				if((lamp[1][0] == 8) &&(lamp[1][1] != 8)  ){
					//相位1，绿灯	第三个数据是8
				}
				else if( (lamp[1][0] == 8) &&(lamp[1][1] == 8) ){
					//相位1，黄灯	第三，四个数据是8
				}
				else if( (lamp[1][0] == 7) &&(lamp[1][1] != 7)  ){
					//相位2，绿灯	第三个数据是7
				}
				else if( (lamp[1][0] == 7) &&(lamp[1][1] == 7)  ){
					//相位2，黄灯	第三，四个数据是7
				}
				else if((lamp[0][0] == 8) &&(lamp[0][1] != 8)){
					//相位3，绿灯	第一个数据是8
				}
				else if((lamp[0][0] == 8) &&(lamp[0][1] == 8)){
					//相位3，绿灯	第一、二个数据是8
				}
				else if((lamp[0][0] == 7) &&(lamp[0][1] != 7)){
					//相位4，绿灯	第一个数据是7
				}
				else if((lamp[0][0] == 7) &&(lamp[0][1] == 7)){
					//相位4，黄灯	前两个数据是7
				}				
				else if((lamp[0][0] == 7) &&(lamp[0][1] == 7)
						&&(lamp[1][0] == 7)&&(lamp[1][1] == 7)
						&&(lamp[2][0] == 7)&&(lamp[2][1] == 7)
						&&(lamp[3][0] == 7)&&(lamp[3][1] == 7)){
					//全红	8个数据都是15
				}
				
				
				
				

			}
		}
		
	}*/

}
