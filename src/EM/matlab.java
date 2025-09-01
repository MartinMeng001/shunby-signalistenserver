package EM;

public class matlab {
	Matrix mean(Matrix InputData)
	{
		int n=InputData.getRowDimension();
		int d=InputData.getColumnDimension();
		Matrix m=new Matrix(d,1);
		//System.out.println("mean"+n+";"+d);
		for(int i=0;i<d;i++)
		{
			double sum=0;
			for(int j=0;j<n;j++)
			{
				sum+=InputData.get(j, i);
			}
			m.set(i, 0, sum/n);
		}
		return m;
	}
	//http://blog.csdn.net/lyflower/archive/2008/10/19/3104470.aspx
	Matrix cov(Matrix InputData)
	{
		int n=InputData.getRowDimension();//sample number
		int d=InputData.getColumnDimension();//the dimension of one sample
		Matrix c=new Matrix(d,d);
		Matrix m=mean(InputData);//mean
		for(int i=0;i<n;i++)
		{
			Matrix intermediate =InputData.getMatrix(i,i,0,d-1).minus(m.transpose());
			c.plusEquals(intermediate.transpose().times(intermediate));
		}
		c.print(1, 4);
		c=c.times(n);
		return c;	
	}
	Matrix cov2(Matrix InputData,Matrix mean)
	{
		int n=InputData.getRowDimension();//sample number
		int d=InputData.getColumnDimension();//the dimension of one sample
		Matrix c=new Matrix(d,d);
		for(int i=0;i<n;i++)
		{
			Matrix intermediate =InputData.getMatrix(i,i,0,d-1).minus(mean);
			c.plusEquals(intermediate.transpose().times(intermediate));
		}
		c=c.times(n);
		return c;	
	}
}
