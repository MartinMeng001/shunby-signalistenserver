package experiments;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.math.BigDecimal;
import java.text.DecimalFormat;

import EM.Matrix;


public class predict {
	double [][] sample;
	Matrix Gweight;
	Matrix Gmeans;
	Matrix[] Gcovariance;
	double [][]data;
	predict(){};
	
	public predict(double [][] sample,Matrix Gweight, Matrix Gmeans,Matrix[] Gcovariance ){
		this.sample=sample; 
		this.Gweight=Gweight;
		this.Gmeans=Gmeans.transpose();
		this.Gcovariance=Gcovariance;
		data=new double[sample.length][2];
		for(int i=0;i<sample.length;i++)
		{
			data[i]=calulate(sample[i]);
		}
		write(data);
	}
	String [] getdata()
	{   String [] returnV=new String[data.length];
		for(int i=0;i<data.length;i++)
		{
			returnV[i]=""+new BigDecimal(data[i][0]).setScale(0, BigDecimal.ROUND_HALF_UP);
		}
		return returnV;
		}
	public static void main(String[] args){
		//test
		Matrix input=new Matrix(1,2);
		input.set(0, 0, 1);
		input.set(0, 1, 2);
		Matrix means=new Matrix(1,2);
		means.set(0, 0, 2);
		means.set(0, 1, 2);
		Matrix covariance=new Matrix(2,2);
		covariance.set(0, 0, 1);
		covariance.set(0, 1, 3);
		covariance.set(1, 0, 2);
		covariance.set(1, 1, 1);
		predict p=new predict();
		p.probability(input, means, covariance);
	}
	 double[] calulate(double[]input){
		//System.out.println("come in");
		double output = 0;
		int d=input.length;
		double[][]Itemp=new double[1][d-1];
		for(int i=0;i<d-1;i++)
		{
			Itemp[0][i]=input[i];
		}
		Matrix Minput =new Matrix(Itemp,1,d-1);
		int k=Gweight.getColumnDimension();
		double []weight=new double[k];
		double []value=new double[k];
		double Sumweight=0;
		for(int i=0;i<k;i++)
		{
			//Minput.print(1, 4);
			//Gmeans.getMatrix(i, i, 0, d-2).print(1, 4);
			//Gcovariance[i].getMatrix(0, d-2, 0, d-2).print(1, 4);
			//Gweight.print(1, 4);
			//System.out.println("Weight:"+Gweight.get(0, i));
			weight[i]=Gweight.get(0, i)*probability(Minput,Gmeans.getMatrix(i, i, 0, d-2), Gcovariance[i].getMatrix(0, d-2, 0, d-2));
			value[i]=value(Minput,Gmeans.getMatrix(i, i, 0, d-2),Gmeans.getMatrix(i, i, d-1, d-1), Gcovariance[i].getMatrix(0, d-2, 0, d-2), Gcovariance[i].getMatrix(d-1, d-1, 0, d-2)).get(0, 0);
			Sumweight+=weight[i];	
		}
		//System.out.println("Sumweight:"+Sumweight);
		double modifyweight=1;
		for(int i=0;i<k;i++)
		{
			if(weight[i]==0)
			{
				modifyweight-=Gweight.get(0, i);
			}
		}
		for(int i=0;i<k;i++)
		{
			if(weight[i]==0)
			{
				//System.out.println("value,weight:"+Gmeans.get(i,d-1 )+";"+Gweight.get(0, i));
				output+=Gmeans.get(i,d-1 )*Gweight.get(0, i);
			}
			else{
				//System.out.println("value,weight:"+value[i]+";"+modifyweight*weight[i]/Sumweight);
				output+=value[i]*modifyweight*weight[i]/Sumweight;
			}
		}
		//System.out.println("predict,real!"+output+";"+input[3]);
		double []returnvalue=new double[2];
		returnvalue[0]=output;
		returnvalue[1]=input[3];          
		return returnvalue;
	}
	 double probability(Matrix Minput,Matrix mean,Matrix cov){
		 double probability;
		 //Minput.print(1, 4);
		 int d=Minput.getColumnDimension();
		 //System.out.println("d:"+d);
		 double a= Math.pow((2*Math.PI), 0.5*d);
		 Matrix Mtemp=Minput.minus(mean);
		 //cov.print(1, 4);
		 Matrix iv=cov.inverse();
		 //iv.print(1, 4);
		 Matrix interV=Mtemp.times(iv).times(Mtemp.transpose());
		 
		 //System.out.println("vvvv"+interV.get(0, 0));
		 double Sigma=Math.sqrt(Math.abs(cov.det()));
		 //System.out.println("Sigma:"+Sigma);

		 if((Sigma==0)||Double.isNaN(interV.get(0, 0)))
		 {
			 probability=0;
			 System.out.println("something wrong!");
		 }
		 else{
			 //probability=Math.exp(interV.get(0, 0)*(-0.5))/(a*Sigma);
			 probability=Math.exp(interV.get(0, 0)*(-0.5));
		 }
		 		 //System.out.println("probability:"+probability);
		 return probability;
		 
	 }
	 Matrix value(Matrix Minput,Matrix mean,Matrix MeanPredict,Matrix cov,Matrix covPredictAndKnow){
		 Matrix u;
		 Matrix iv=cov.inverse();
		 Matrix temp1=mean.minus(Minput);
		 //System.out.println("temp1");
		 //covPredictAndKnow.print(1, 4);
		 //iv.print(1, 4);
		 //temp1.print(1, 4);
		 Matrix temp2=covPredictAndKnow.times(iv).times(temp1.transpose());
		 //System.out.println("temp2");
		 u=MeanPredict.minus(temp2);
		 //u.print(1, 4);
		 return u;
	 }
	 void write(double[][]data){
		  String s = new String();
		  String s1 = new String();
		  try {
		   File f = new File("Data.txt");
		   if(f.exists()){
		    System.out.print("file exists");
		   }else{
		    System.out.print("file does not exist");
		    f.createNewFile();//create file
		   }
		   BufferedReader input = new BufferedReader(new FileReader(f));
		   
		   while((s = input.readLine())!=null){
		    s1 += s+"\n";
		   }
		   //System.out.println(s1);
		   input.close();
		   for(int i=0;i<data.length;i++)
		   {
			   //s1 += data[i][0]+"     "+data[i][1]+"\n";
			   s1 += new DecimalFormat("0").format(data[i][0])+"\r\n";
		   }  
		   BufferedWriter output = new BufferedWriter(new FileWriter(f));
		   output.write(s1);
		   output.close();
		  } catch (Exception e) {
		   e.printStackTrace();
		  }
		 }


}
