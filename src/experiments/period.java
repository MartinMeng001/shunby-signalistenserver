package experiments;

import java.io.IOException;

import EM.kmeans;

public class period {

	Blackboard bb=new Blackboard();
	public period(){}
	/*public static void main(String[] args) throws IOException {
		period p=new period();
		//String[] s={"Data2.txt","246"};
		String[] s={"Data7.txt","119","4"};
		p.partition(s);
	
	}*/
	
	public int[] CallPeriod(String filename, Integer periodrows, Integer periodcolumns) {
		String[] s= new String[3];
		s[0] = filename;
		s[1] = String.valueOf(periodrows);
		s[2] = String.valueOf(periodcolumns);
		return partition(s);	
	}	

	
	public  int [] partition (String[] para)
//	public  int [] partition (double[][] input)
	{
		double[][]samples = null;
		//samples=input;
		readtext rt=new readtext();	
		try {
			//samples=rt.getProfileString("Data2.txt");
			samples=rt.getProfileString(para[0],para[1],para[2]);
		} catch (IOException e) {
			e.printStackTrace();
		}
		//System.out.println("Length:"+samples.length);
		//System.out.println("Length:"+samples[0].length);
		kmeans k=new kmeans(samples,3,30);
		k.operate();
		int []  ClusterAssignment =k.outcome2();
		double[][]mean=k.mean();
		int max=-1;
		int min=-1;
		/*for(int i=0;i<mean.length;i++)
		{
			System.out.println("mL:"+mean[i][0]);
		}*/
	/*	for(int i=0;i<ClusterAssignment.length;i++)
		{
			if(ClusterAssignment[i]==0)
			{
			//System.out.println("Class1");
			System.out.println("1");
			}
			if(ClusterAssignment[i]==1)
			{
			//System.out.println("Class2");
			System.out.println("2");
			}
			if(ClusterAssignment[i]==2)
			{
				//System.out.println("Class3");
				System.out.println("3");
			}
		}*/
		if((mean[0][0]>mean[1][0])&&(mean[0][0]>mean[2][0]))
		{
			if(mean[1][0]>mean[2][0])
			{
				max=0;
				min=2;
			}
			else{
				max=0;
				min=1;
			}
		}else if((mean[1][0]>mean[0][0])&&(mean[1][0]>mean[2][0]))
		{
			if(mean[0][0]>mean[2][0])
			{
				max=1;
				min=2;
			}
			else{
				max=1;
				min=0;
			}
		}
		else{
			if(mean[0][0]>mean[1][0])
			{
				max=2;
				min=1;
			}
			else{
				max=2;
				min=0;
			}
		}
		for(int i=0;i<ClusterAssignment.length;i++)
		{
			if(ClusterAssignment[i]==max)
			{
				ClusterAssignment[i]=2;
			}
			else if(ClusterAssignment[i]==min)
			{
				ClusterAssignment[i]=0;
			}
			else{
				ClusterAssignment[i]=1;
			}
		}
	
		int step=3;
		double[] newClusterAssignment= new double[ClusterAssignment.length];
		for(int i=step;i<ClusterAssignment.length-step;i++)
		{
			double sum=0;
			for(int j=i-step;j<i+step+1;j++)
			{
				sum=sum+ClusterAssignment[j];
			}
			newClusterAssignment[i]=sum/(2*step+1);
		}
		
		for(int i=0;i<ClusterAssignment.length;i++)
		{
			System.out.println(newClusterAssignment[i]);
		}
	   //System.out.println("m[0]L:"+mean[0].length);
		int []time=new int[12];
		boolean flag=false;
		int count=0;
		int countup=0;
		int countdown=0;
		double[] ThresholdUp={1,1.5};
		double[] Thresholddown={1.4,1};
		
		//System.out.println("size:"+ThresholdUp.length);
		for(int i=1;i<ClusterAssignment.length;i++)
		{
			if(newClusterAssignment[i]>newClusterAssignment[i-1])
			{//up
				if(!flag)
				{
					//System.out.println("countup"+countup);
					//System.out.println("ThresholdUp:"+ThresholdUp[(countup)]);
					if(newClusterAssignment[i]>=ThresholdUp[(countup)])
					{
						time[count]=i;
						//System.out.println(i+"countup+countdown"+(countup+countdown));
						flag=true;
						if(countup==0)
						{countup++;}
						else{countup--;}
						count++;
					}
				}
			}
			else if(newClusterAssignment[i]<newClusterAssignment[i-1]){
				//down
				if(flag)
				{
					if(newClusterAssignment[i]<Thresholddown[countdown])
					{
						time[count]=i;
						//System.out.println(i+"countup+countdown"+(countup+countdown));
						flag=false;
						if(countdown==0)
						{countdown++;}
						else{countdown--;}
						count++;
					}
				}
			}
		}
		System.out.println("time:"+time[0]+";"+time[1]+";"+time[2]+";"+time[3]+";"+time[7]);
		return time;
	}

}
