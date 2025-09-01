package greenwave;

public class entrance {
	public  void test() { 
		
	double GivenSpeed;
	double MaxIntersection;
	GivenSpeed=15.28;
	MaxIntersection=9;
	//double Para[]={1,1,1,1, 2,1,1,3,1,0,0,0,0,0,0};
    double Length[]={325,315,335,340,527,375,368,1023,422,0,0,0,0,0,0};
    double Rate[]={0.6,0.6,0.4,0.6,0.6,0.6,0.4,0.6,0.6,0,0,0,0,0,0};
    double Cycle[]={80,50};
    double MinGreenWave[]={10};
	int Space=15;
	//double Length[]=new double[Space];
    int Len_returnvalue=(int)MaxIntersection+1;
    double returnvalue[]=new double[Len_returnvalue];
    double dSpeed[] = new double[(int)MaxIntersection];
    double dObj; 
    
	   // GreenWave t = new GreenWave();
	    GreenWave2 t = new GreenWave2();
	    returnvalue=t.shell(GivenSpeed, MaxIntersection,Space, Length,Rate, Cycle,MinGreenWave);
	    if(returnvalue[0] < 0)
	    {
	    	System.out.println("Something is Wrong!");
	    }else{
		    for(int i=0;i<dSpeed.length;i++)
		    {
		    	dSpeed[i]=returnvalue[i];
		    	System.out.println("ccdSpeed"+i+":"+dSpeed[i]);
		    }
		    dObj=returnvalue[Len_returnvalue-1];
		    System.out.println("ccdObj:"+dObj);
	    }
	}
	public static void main(String[] args) { 
		entrance e=new entrance();
		e.test();
	}
	
	public  void test1() { 
		
		double GivenSpeed;
		double MaxIntersection;
		//GivenSpeed=15.28;
		GivenSpeed=40;
		//MaxIntersection=9;
		MaxIntersection=1;
	    //double Length[]={325,315,335,340,527,375,368,1023,422,0,0,0,0,0,0};
		double Length[]={820,0,0,0,0,0,0,0,0,0,0,0,0,0,0};
	    //double Rate[]={0.6,0.6,0.4,0.6,0.6,0.6,0.4,0.6,0.6,0,0,0,0,0,0};
	    double Rate[]={0.3,0,0,0,0,0,0,0,0,0,0,0,0,0};
	    //double Cycle[]={80,50};
	    double Cycle[]={120,30};
	    double MinGreenWave[]={20};
		int Space=15;
		//double Length[]=new double[Space];
	    int Len_returnvalue=(int)MaxIntersection+1;
	    double returnvalue[]=new double[Len_returnvalue];
	    double dSpeed[] = new double[(int)MaxIntersection];
	    double dObj; 
	    
		   // GreenWave t = new GreenWave();
		    GreenWave2 t = new GreenWave2();
		/*    returnvalue=t.shell(GivenSpeed, MaxIntersection,Space, Length,Rate, Cycle,MinGreenWave);
		    if(returnvalue[0] < 0)
		    {
		    	System.out.println("Something is Wrong!");
		    }else{
			    for(int i=0;i<dSpeed.length;i++)
			    {
			    	dSpeed[i]=returnvalue[i];
			    	System.out.println("ccdSpeed"+i+":"+dSpeed[i]);
			    }
			    dObj=returnvalue[Len_returnvalue-1];
			    System.out.println("ccdObj:"+dObj);
		    }
		}*/
		double[] output=t.shell(GivenSpeed, MaxIntersection, Space, Length,Rate,Cycle,MinGreenWave);
		for(int i=0;i<output.length;i++)
		{
			System.out.println("output: "+output[i]);
		}
		System.out.println("********************Result hadle*********************");
		double time[]=new double [(int)MaxIntersection];
		for(int i=0;i<MaxIntersection;i++)
		{
			if(i==0)
			{
				time[i]=Length[i]/output[i];
			}else{
				time[i]=time[i-1]+Length[i]/output[i];
			}
		}
		for(int i=0;i<output.length-1;i++)
		{
			System.out.println(output[i]+";"+time[i]);
		}
		System.out.println("********************Result *********************");
		
		int cycle=(int) output[output.length-1];//周期
		System.out.println("cycle;"+cycle);
		int offset[]=new  int [(int)MaxIntersection];//相位差
		int speed[]=new int [(int)MaxIntersection];//行驶速度
		for(int i=0;i<MaxIntersection;i++)
		{
			double temp=output[i]*60*60/1000;
			speed[i]=(int)Math.rint (temp);
			offset[i]=(int)Math.rint (offset[i]+time[i]);
			if(offset[i]>=cycle)
			{
				offset[i]=offset[i]-(int)Math.floor (offset[i]/cycle)*cycle;
			}
			System.out.println("speed;"+speed[i]);
			System.out.println("offset;"+offset[i]);
		}
	}
	
	public static String[] CallGreenWave(double pgreenspeed, int pmaxIntersection, double[] plength, double[] prate, double[] pcycle, double[] pmingreenwave) {
		/*double Length[] = { 325, 315, 335, 340, 527, 375, 368, 1023, 422, 0, 0,
				0, 0, 0, 0 };
		double Rate[]={0.6,0.6,0.4,0.6,0.6,0.6,0.6,0.4,0.6,0,0,0,0,0,0};
		double Cycle[]={80,50};
		double MinGreenWave[]={20};
		double GivenSpeed;
		int MaxIntersection;
		GivenSpeed=15.28;
		MaxIntersection=10;*/
		String[] rtnstr = new String[3];
		String offsets = "";
		String speeds="";
		
		double[] Rate= prate;
		double[] Length = plength;
		double[] Cycle = pcycle;		
		double[] MinGreenWave=pmingreenwave;		
		double GivenSpeed = pgreenspeed;
		int MaxIntersection = pmaxIntersection;
		int Space=plength.length;
		double dd = pmaxIntersection;
		System.out.println(System.getProperty("java.library.path"));
		GreenWave2 gw = new GreenWave2();
		double[] output=gw.shell(GivenSpeed, dd, Space, Length,Rate,Cycle,MinGreenWave);
		System.out.println("********************Result hadle*********************");
		double time[]=new double [MaxIntersection];
		for(int i=0;i<MaxIntersection;i++)
		{
			if(i==0)
			{
				time[i]=Length[i]/output[i];
			}else{
				time[i]=time[i-1]+Length[i]/output[i];
			}
		}
		for(int i=0;i<output.length-1;i++)
		{
			System.out.println(output[i]+";"+time[i]);
		}
		System.out.println("********************Result *********************");
		
		int cycle=(int) output[output.length-1];//����
		System.out.println("cycle;"+cycle);
		int offset[]=new  int [MaxIntersection];//��λ��
		int speed[]=new int [MaxIntersection];//��ʻ�ٶ�
		offset[0]=0;
		offsets = "0";
		speeds = "0";
		for(int i=0;i<MaxIntersection;i++)
		{
			double temp=output[i]*60*60/1000;
			speed[i]=(int)Math.rint (temp);
			offset[i]=(int)Math.rint (offset[i]+time[i]);
			if(offset[i]>=cycle)
			{
				offset[i]=offset[i]-(int)Math.floor (offset[i]/cycle)*cycle;
			}
			offsets = offsets + ","+ String.valueOf(offset[i]);
			speeds= speeds + ","+ String.valueOf(speed[i]);
			
			System.out.println("speed;"+speed[i]);
			System.out.println("offset;"+offset[i]);
		}
		rtnstr[0] =  String.valueOf(cycle);
		rtnstr[1] =  offsets;
		rtnstr[2] =  speeds;
		return  rtnstr;
	}
}
