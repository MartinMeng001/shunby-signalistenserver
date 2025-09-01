package EM;

import java.util.Random;

import trafficPredict.TrafficPredict;

public class kmeans {
	//parameter
	int itercount;
	int k_cluster;
	int Num_Sample;
	int Dimension_sample;
	double [][]OriginalData;//firstly Num_Sample,second Dimension_sample
	cluster[] c;
	private int []ClusterAssignment;
	//k-cluster
	 public kmeans(double [][]InputData,int k,int itercount){
		this.OriginalData=InputData;
		this.Num_Sample=InputData.length;
		System.out.println("length:"+this.Num_Sample);
		this.Dimension_sample=InputData[0].length;
		this.k_cluster=k;
		this.c=new cluster[k];
		this.ClusterAssignment=new int[Num_Sample];
		this.itercount=itercount;
		for(int i=0;i<k;i++)
		{
			c[i]=new cluster(Dimension_sample);
		}
	/*	for(int i=0;i<Num_Sample;i++)
		{
			System.out.println("InputData"+InputData[i][0]+";"+InputData[i][1]+";"+InputData[i][2]+";"+InputData[i][3]);
		}*/
	}
	 public void operate(){
		int count=0;
		//firstly divide the whole data into k-cluster randomly
		init();
		System.out.println("itercount"+itercount);
		while(count<itercount)
		{
		System.out.println("count"+count);
		//divide data
			int []ClusterDataNumber=new int [k_cluster];
			int [] k_count=new int [k_cluster];
			for(int i=0;i<k_cluster;i++)
			{
				ClusterDataNumber[i]=0;
				k_count[i]=0;
			}
			for(int i=0;i<Num_Sample;i++)
			{
				ClusterDataNumber[ClusterAssignment[i]]++;
			}
			double [][][]ClusterData=new double [k_cluster][][];
			for(int i=0;i<k_cluster;i++)
			{
				ClusterData[i]=new double[ClusterDataNumber[i]][1];
			}
		
			for(int i=0;i<Num_Sample;i++)
			{
				ClusterData[ClusterAssignment[i]][k_count[ClusterAssignment[i]]]=OriginalData[i];
				k_count[ClusterAssignment[i]]++;
			}	
			System.out.println("first is over!");
		//secondly compute the center of each cluster
			for(int i=0;i<k_cluster;i++)
			{
				c[i].updateCenter(ClusterData[i]);
			}
			System.out.println("second is over!");
		//thirdly compute the distance from each data to each center
			for(int i=0;i<k_cluster;i++)
			{
				double[] temp=c[i].getcenter();
				//System.out.println("center:"+temp[0]+";"+temp[1]+";"+temp[2]+";"+temp[3]);
			}
		for(int j=0;j<Num_Sample;j++){
			double mindistance;
			int mincluster;
			mindistance=distance(OriginalData[j],c[0].getcenter());
			//System.out.println("distance between 0 and point:"+mindistance);
			mincluster=0;
			for(int i=1;i<k_cluster;i++)
			{
			//	System.out.println("distance between "+i+" and point:"+distance(OriginalData[j],c[i].getcenter()));
				if(distance(OriginalData[j],c[i].getcenter())<mindistance)
				{
					mindistance=distance(OriginalData[j],c[i].getcenter());
					mincluster=i;
				}
				else{		
				}
			}			
			//fourthly according to the distance to decide which cluster each data belongs to
			ClusterAssignment[j]=mincluster;
		}	
		System.out.println("third is over!");
		//outcome();
		count++;
		}		
	}
	void init(){
		for(int i=0;i<Num_Sample;i++)
		{
			ClusterAssignment[i]=new Random().nextInt(k_cluster); 
			//System.out.println("ini sample"+i+" belong to cluster"+ClusterAssignment[i]);
		}
	}
	double distance(double[] point, double[] center) {
        int len = point.length;
        double sumSquared = 0.0;
        for (int i=0; i<len; i++) {
            double v = point[i] - center[i];
            sumSquared += v*v; //Æ½·½²î
        }
        return Math.sqrt(sumSquared);
      } 
	public double[] weight(){
		double weight[]=new double[k_cluster];
		for(int i=0;i<Num_Sample;i++)
		{
			//System.out.println("sample"+i+" belong to cluster"+ClusterAssignment[i]);	
		    weight[ClusterAssignment[i]]++;   
		}
		for(int i=0;i<k_cluster;i++)
		{
			weight[i]=weight[i]/Num_Sample;
		}
		return weight;
	}
	public Matrix[] cov(){
		Matrix[] C=new Matrix[k_cluster];
		matlab m=new matlab();
		for(int i=0;i<k_cluster;i++)
		{
			Matrix InputData=new Matrix(c[i].getClusterMember(),c[i].getSampleNumber(),Dimension_sample);
			double [][]temp=new double[1][Dimension_sample];
			temp[0]=c[i].getcenter();
			Matrix mean=new Matrix(temp,1,Dimension_sample);
			//mean.print(1, 4);
			//m.mean(InputData).print(1, 4);
			//System.out.println("compute cov!!!"+i+";"+temp.length+";"+temp[0].length);
			C[i]=m.cov2(InputData, mean);
		}
		//System.out.println("compute cov over!");
		return C;	
	}
	public double[][] mean(){
		double[][]m=new double[k_cluster][Dimension_sample];
		for(int i=0;i<k_cluster;i++)
		{
			m[i]=c[i].getcenter();
		}
		return m;
	}
	public class ThreeTuples<A,B,C>{
			public final A a;
			public final B b;
			public final C c;
			public ThreeTuples(A a, B b,C c){
			this.a = a;
			this.b = b;
			this.c = c;
			}
			}
	public ThreeTuples outcome(){
		
		int [][]data1 = new int [c[0].getSampleNumber()][1];
		int [][]data2 = new int [c[1].getSampleNumber()][1];
		int [][]data3 = new int [c[2].getSampleNumber()][1];
		//double [][]data1 = new double [c[0].getSampleNumber()][Dimension_sample];
		//double [][]data2 = new double [c[1].getSampleNumber()][Dimension_sample];
		//double [][]data3 = new double [c[2].getSampleNumber()][Dimension_sample];
		int count=0;
		for(int i=0;i<Num_Sample;i++)
		{
			//System.out.println("sample"+i+" belong to cluster"+ClusterAssignment[i]);
			switch(ClusterAssignment[i])
			{
				case 0:
					//data1[count]=OriginalData[i];
					data1[count][0]=i;
					break;
				case 1:
					//data2[count]=OriginalData[i];
					data2[count][0]=i;
					break;
				case 2:
					//data3[count]=OriginalData[i];
					data3[count][0]=i;
					break;
					
			}
			count++;		
		}
		return new ThreeTuples(data1,data2,data3);
	}

public int[] outcome2(){
	return ClusterAssignment;
	}
}
