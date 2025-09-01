package RegionalCoordinationControl.region;

import java.util.ArrayList;
import java.util.Hashtable;


public class Deal {
    
	void handle(String FileName,ArrayList < Intersection> Network,int[] CoorArea,String parameter){
		
		int number=Network.size();
	    //void handle(int number, int[] Type, int[][] Nerbo, int period[][], int[][][][] Lane, int[][][][] LaneDirection, int Queue_length[][][],int Rate_percent[][][]){
		//int number = 0;//·����Ŀ
		int redtime=2;
		int yellowtime=2;
		//0:����1���ϣ�2������3������ 
		int No[]=new int[number];//no. of intersection
		int Type[]=new int[number];//"0:Cross","1:��T-junction","2:��T-junction","3:��T-junction","4:��T-junction"
		int[][] Nerbo=new int[number][4];//"0:��","1:��","2:��","3:��"
		int period[][] = new int[number][2];//·�ں� ;Max_Min(2:0Min;1Max)
		int Phase_Num[] = new int[number];
		int Lane[][][][] = new int[number][][][];//·��Number,Phase_Num,channelNum,,0from,1to
		int LaneDirection[][][][] = new int[number][][][];//·��Number,Phase_Num,channelNum,0from,1to:"0:��","1:��","2:��","3:��"
		int Queue_length[][][] = new int[number][][];//·��Number,Phase_Num,channelNum
		int Rate_percent[][][] = new int[number][][];//·��Number,Phase_Num,channelNum*/
        int Congestion_Phase_Percent[][][] = new int[number][][];//·��Number,Phase_Num,channelNum*/
        //ȷ����ͬʱ���Э������
       
		for(int index=0;index<number;index++)
        //for(int i=0;i<CoorArea.length;i++)
		{
        	//int index=CoorArea[i]-1;
			Intersection I=Network.get(index);

			if(I.IsNull())
			{
				System.out.println("Null:  "+index);
			}
			else{
				System.out.println("NoNull:  "+index);
				No[index]=I.GetIntesectionID();
				Type[index]=I.GetType();
				Nerbo[index][0]=I.GetEastNerboID();
				Nerbo[index][1]=I.GetSouthNerboID();
				Nerbo[index][2]=I.GetWestNerboID();
				Nerbo[index][3]=I.GetNorthNerboID();
				period[index][0]=I.GetMinPeriod();
				period[index][1]=I.GetMaxPeriod();
				System.out.println("GetPhase_Num:  "+I.GetPhase_Num());
				Phase_Num[index]=I.GetPhase_Num();
				Lane[index]=I.GetLane();
				LaneDirection[index]=I.GetLaneDirection();
				Queue_length[index]=I.GetQueue_length();
				Rate_percent[index]=I.GetPercent_occupancy();
				I.CalculateCongestion_Phase_Percent(parameter);
				Congestion_Phase_Percent[index]=I.GetCongestion_Phase_Percent();
				//Congestion_Phase_Percent=new int[number][][];//·��Number,Phase_Num,channelNum*/
			}
		}
	
		int Green_phase[][]=new int [number][];
		int scale[]=new int[number]; 
		int whole_period[]=new int [number];
		int total[] = new int [number];
		for (int i=0;i<number;i++)
		{

			//int Phase_Num=Lane[i].length;
			Green_phase[i]=new int[Phase_Num[i]]; //·��Number,Phase_Num
			for(int j=0;j<Phase_Num[i];j++)
			{
				for(int k=0;k<Lane[i][j].length;k++)
				{
					scale[i]+=Lane[i][j][k][0];
				}
			}
		}
		for (int i=0;i<number;i++)
		{
                /*ԭ��1����������ڣ�����С����*/
			 double Congestion_Sum=0;
			 double MaxCongestion_Sum=0;
//*			 
			for(int j=0;j<Congestion_Phase_Percent[i].length;j++)//Phase_Num
			 {
//*				 
				for(int k=0;k<Congestion_Phase_Percent[i][j].length;k++)//channelNum
				 {
					 //System.out.println(" Queue_length:  "+Queue_length[i][j][k]+" Congestion_Sum: "+Congestion_Sum);
//*					 
					Congestion_Sum+=  (Congestion_Phase_Percent[i][j][k]);//100
					 //System.out.println(" Congestion_Sum: "+(double)Congestion_Sum);
					 MaxCongestion_Sum+=1;
					 System.out.println(" Lane: "+ Lane[i][j][k][0]);
//*					 
					total[i]+=Congestion_Phase_Percent[i][j][k]*Math.sqrt(Lane[i][j][k][0]);
				 }
			}
			 Congestion_Sum=Congestion_Sum/100;
			 whole_period[i]=(int) ((period[i][1]-period[i][0])*Congestion_Sum/MaxCongestion_Sum)+period[i][0];
			 System.out.println(" Congestion_Sum  : "+Congestion_Sum+" MaxCongestion_Sum: "+ MaxCongestion_Sum);
			 System.out.println(" whole_period "+i+" : "+whole_period[i]+" total: "+ total[i]);
		}
		for (int i=0;i<number;i++)
		{
//*			
			for(int j=0;j<Congestion_Phase_Percent[i].length;j++)//Phase_Num
			 {
				 int up_1=Nerbo[i][LaneDirection[i][j][0][0]];
				 int up_2=Nerbo[i][LaneDirection[i][j][1][0]];
				 int down_1=Nerbo[i][LaneDirection[i][j][0][1]];
				 int down_2=Nerbo[i][LaneDirection[i][j][1][1]];
				 double Crate_up_1=1;
				 double Crate_up_2=1;
				 double Crate_down_1=1;
				 double Crate_down_2=1;
				if(  up_1!=0)
				{
					for(int k=0;k<number;k++)
					{
						if(up_1==No[k])
						{
							Crate_up_1= (double)total[k]/total[i];
						}
					}
				}
				if(  up_2!=0)
				{
					for(int k=0;k<number;k++)
					{
						if(up_2==No[k])
						{
							Crate_up_2= (double)total[k]/total[i];
						}
					}
		
				}
				if(  down_1!=0)
				{
					for(int k=0;k<number;k++)
					{
						if(down_1==No[k])
						{
							Crate_down_1= (double)total[k]/total[i];
						}
					}
					
				}
				if(  down_2!=0)
				{
					for(int k=0;k<number;k++)
					{
						if(down_2==No[k])
						{
							Crate_down_2= (double)total[k]/total[i];
						}
					}
					
				}
				System.out.println("Crate_up_1: "+Crate_up_1+" Crate_up_2: "+Crate_up_2+" Crate_down_1: "+Crate_down_1+" Crate_down_2: "+Crate_down_2);
				double PhaseRate=0;
//*				
				for(int k=0;k<Congestion_Phase_Percent[i][j].length;k++)
				{
//*               
					double temp=(double)(Congestion_Phase_Percent[i][j][k]*Math.sqrt(Lane[i][j][k][0]))/total[i];
					PhaseRate+=temp;
				}
				 System.out.println("PhaseRate: "+PhaseRate);
				 Green_phase[i][j]= (int) (whole_period[i]*PhaseRate);
				 if(Green_phase[i][j]<10)
				 {
					 Green_phase[i][j]=10;
				 }
				 System.out.println("Green_time "+i+" "+j+" : "+Green_phase[i][j]);
			 }
			System.out.println("Phase "+i+" is done!");
			 Network.get(i).setGreen_phase(Green_phase[i]);
		}	
		WXML w=new WXML();
		w.writeXML(FileName,Network, CoorArea);
		/*
		 //Maxflow��20%���٣�50%��80%ӵ��  
		//ģ���߼�
		for(int i=0;i<number;i++)
		{
			double CutRate[][]=new double[4][2];
			int totalflow=0;
			for(int j=0;j<4;j++)
			{
				for(int k=0;k<2;k++)
				{
					//����2�����ζ����ٷ�
					//congestion[up_down[i][j][k][0]];//����
					if(up_down[i][j][k][1]!=0)
					{
						 CutRate[j][k]=congestion[up_down[i][j][k][1]]/congestion[i];//����1�����αȱ�·��Ҫӵ��
					}
					else{CutRate[j][k]=0;}
					totalflow+= CutRate[j][k]*flow[i][j][k];
				}
			}
			for(int j=0;j<4;j++)
			{
				for(int k=0;k<2;k++)
				{
					if(CutRate[j][k]!=0)
					{
						plan[i][j][k][0]=(int) (whole_period[i]*((CutRate[j][k]*flow[i][j][k])/totalflow)-redtime-yellowtime);
						plan[i][j][k][1]=redtime;
						plan[i][j][k][2]=yellowtime;
						if(plan[i][j][k][0]<=0)
						{
							System.out.println("logic is wrong!");
						}
					}
					else{
						plan[i][j][k][0]=0;
						plan[i][j][k][1]=0;
						plan[i][j][k][2]=0;
					}
				}
			}
		}	*/
	}
}
