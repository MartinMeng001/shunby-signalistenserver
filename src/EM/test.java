package EM;

import java.util.Random;

public class test {


	public static void main(String[] args) {
		matlab mm=new matlab();
		//double[][] A={{1,2,3},{2,3,4}};
		double[][] A={{1,2,3},{2,3,4}};
		Matrix a=new Matrix(A,2,3);
		a.print(1, 1);
		System.out.println("..........");
		mm.cov(a);
		System.out.println("###########");
		mm.mean(a).print(1, 4);
		mm.cov2(a,mm.mean(a).transpose());
		//n:number of row;d:number of column
		int n=a.getRowDimension();
		int d=a.getColumnDimension();
		System.out.println("n:"+n+"d"+d);
		Matrix m=a.times(a.transpose());
		int N=m.getRowDimension();
		int D=m.getColumnDimension();
		System.out.println("N:"+N+"D"+D);
		System.out.println("Matrix m:"+m.get(0, 0));
		for(int i=0;i<n;i++)
		{
			for(int j=0;j<d;j++)
			{
				System.out.println("Matrix a:"+a.get(i, j));
				//System.out.println("Matrix m:"+m.get(i, j));
			}
		}
		double [][]cc=new double[2][];
		cc[0]=new double[1];
		cc[1]=new double[3];
		cc[0][0]=1;
		cc[1][0]=3;
		cc[1][1]=4;
		cc[1][2]=8;
		System.out.println("cc"+cc);
		int ClusterAssignment[]=new int [10];
		for(int i=0;i<10;i++)
		{
			ClusterAssignment[i]=new Random().nextInt(3); 
			System.out.println("ini sample"+i+" belong to cluster"+ClusterAssignment[i]);
		}
	}

}
