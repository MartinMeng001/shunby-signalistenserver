package EM;

public class Input_Valid {
	blackboard bb=new blackboard();
	void  input_verify(double[][] InputData)
    {
    	bb.InputData=new Matrix(InputData,InputData.length,InputData[0].length);
    	bb.k=2;
    	bb.difference=0.001;
    	bb.maxiter=1000;
    }
	void  input_verify(double[][] InputData,int k )
    {
		bb.InputData=new Matrix(InputData,InputData.length,InputData[0].length);
		bb.k=k;
    	bb.difference=0.001;
    	bb.maxiter=1000;
    }
	void  input_verify(double[][] InputData,int k,double difference )
    {
		bb.InputData=new Matrix(InputData,InputData.length,InputData[0].length);
		bb.k=k;
    	bb.difference=difference;
    	bb.maxiter=1000;
    }
    void  input_verify(double[][] InputData,int k,double difference, int maxiter )
    {
    	bb.InputData=new Matrix(InputData,InputData.length,InputData[0].length);
    	bb.k=k;
    	bb.difference=difference;
    	bb.maxiter=maxiter;
    }
}
