package EM;

public class cluster {
	private int dimension;
	private int SampleNumber;
	private double[] center;
	private double[][]ClusterMember;
	 cluster(int dimension){
	   this.dimension=dimension;
	   center=new double[dimension];
   }
	void updateCenter(double [][]NewMember){
		this.ClusterMember=NewMember;
		int n=NewMember.length;//number
		this.SampleNumber=n;
		System.out.println("NewMember.length:"+NewMember.length);
		if(NewMember.length==0)
		{}
		else{
			int d=NewMember[0].length;//dimension
			//System.out.println("dimension:"+dimension);
			//System.out.println("n:"+n+"d;"+d);
			
			for(int i=0;i<d;i++)
			{
				double temp=0;
				for(int j=0;j<n;j++)
				{
					temp+=ClusterMember[j][i];	
					//System.out.println("temp:"+temp+"NewMember:"+NewMember[j][i]);
				}	
				center[i]=temp/n;	
			}
		}
	//System.out.println("center:"+center[0]+";"+center[1]+";"+center[2]+";"+center[3]);
	}
	double[] getcenter(){
		return center;
	}
	double[][] getClusterMember(){
		return ClusterMember;
	}
	int getSampleNumber()
	{
		return SampleNumber;
		
	}
}
