package EM;

public class EMalgorithm {
	
	blackboard bb=new blackboard();
	int DataDimension;	
	Matrix GMweight;
	Matrix GMmean;
	Matrix []GMcovariance;
	double Lbefore;
	double Lnow;
	double TimeBegin;
	double TimeOver; 
	//public void EMalgorithm(double[][] InputData,int k,double difference, int maxiter){	
	 public Object[] EMalgorithm(double[][] InputData,int k,double difference, int maxiter){	
		System.out.println("begin!");
		new Input_Valid().input_verify(InputData, k, difference, maxiter);
		System.out.println("Input_Valid work is over!");
		Initialize();
		System.out.println("Initialize work is over!");
		int itercount=0;
		Lbefore=11;
		Lnow=Likelihood(bb.InputData,bb.k);
		System.out.println("begin:"+Lnow+";"+Lbefore+";"+bb.maxiter+";"+bb.difference);
		while ((Math.abs(100*(Lnow-Lbefore)/Lbefore)>bb.difference)&&(itercount<bb.maxiter))
		{
			TimeBegin=System.currentTimeMillis();
			System.out.println(itercount+"generation is begin!");
			//E-step
			Matrix E=Expectation(bb.InputData,bb.k);
			System.out.println("E-step is over!");
			//M-step
			Maximization(bb.InputData,bb.k,E);
			System.out.println("M-step is over!");
			//calculate likelihood
			Lbefore = Lnow;
			Lnow = Likelihood(bb.InputData,bb.k);
			itercount++;
			System.out.println("Next generation!"+itercount+"Lbefore:"+Lbefore+"Lnow:"+Lnow+"difference:"+Math.abs(100*(Lnow-Lbefore)/Lbefore));
			TimeOver=System.currentTimeMillis();
			System.out.println("Time for consuming"+(TimeBegin-TimeOver));
		}
		System.out.println("EM is over!"+Math.abs(100*(Lnow-Lbefore)/Lbefore));
		getweight();
		getmean();
		getcov();
		Object[] returnvalue=new Object[3];
		returnvalue[0]=GMweight;
		returnvalue[1]=GMmean;
		returnvalue[2]=GMcovariance;
		return returnvalue;
		
	}
	 
	void Initialize(){
		
		//initialize parameter
		DataDimension=bb.InputData.getColumnDimension();
		GMcovariance=new Matrix[bb.k];
		for(int i=0;i<bb.k;i++)
		{
			GMcovariance[i]=new Matrix(DataDimension,DataDimension);
		}
		GMweight=new Matrix(1,bb.k);
		System.out.println("initialize  Guassin!!!");
		//initialize  Guassin
		kmeans k=new kmeans(bb.InputData.getArray(),bb.k,10);
		k.operate();
	
		GMweight.getArray()[0]=k.weight();
		getweight();
		GMmean=new Matrix(k.mean(),bb.k,DataDimension).transpose();
		getmean();
		GMcovariance=k.cov();
		getcov();
	}
	void getweight()
	{
			System.out.println("weight:");
			GMweight.print(1, 4);
	}
	void getmean()
	{
		System.out.println("mean:");
		GMmean.print(1, 4);
	}
	void getcov()
	{
		System.out.println("cov:");
		for(int i=0;i<bb.k;i++)
		{
			GMcovariance[i].print(1, 4);
		}
	}
	//E-step
	Matrix Expectation(Matrix InputData,int k)
	{
		int n=InputData.getRowDimension();//number of sample
		int d=InputData.getColumnDimension();//dimension of sample
		double a= Math.pow((2*Math.PI), 0.5*d);
		System.out.println("a"+a);
		Matrix Sigma =new Matrix(1,k);
		Matrix[] iv=new Matrix[bb.k];
		System.out.println("E-step is begin!");
		for(int i=0;i<bb.k;i++)
		{
			iv[i]=new Matrix(d,d);
			//System.out.println("iv: "+iv[i].getColumnDimension()+";"+iv[i].getRowDimension());
		}
        for(int j=0;j<k;j++)
        {
        	//是除了零矩阵以外都可以求矩阵的行列式
        	if(GMcovariance[j].zeromatrix())
        	{
        		for(int i=0;i<GMcovariance[j].getRowDimension();i++)
        		{
        			for(int w=0;w<GMcovariance[j].getColumnDimension();w++)
        			{
        				GMcovariance[j].set(i, w, Double.MIN_VALUE);
        			}	
        		}
        		
        	}	
        	System.out.println("GMcovariance"+j);
        	GMcovariance[j].print(1, 4);
        	double temp=Math.sqrt(GMcovariance[j].det());
        	System.out.println("temp"+temp);
        	Sigma.set(0, j, temp);
        	Matrix Mtemp=GMcovariance[j].inverse();
        	iv[j]=Mtemp;
        	System.out.println("iv!");
        	iv[j].print(1, 4);
        }
    	System.out.println("Sigma!");
        Sigma.print(1, 4);
        Matrix E=new Matrix(n,k);
        for(int i=0;i<n;i++)
        {
        	for(int j=0;j<k;j++)
        	{
        		Matrix dXM = InputData.getMatrix(i, i, 0, d-1).transpose().minus(GMmean.getMatrix(0,DataDimension-1,j, j));
        		//System.out.println("here!!!!"+dXM.getColumnDimension()+dXM.getRowDimension());
        		Matrix interV=dXM.transpose().times(iv[j]).times(dXM);
        		double plike=Math.exp(interV.get(0, 0)*(-0.5))/(a*Sigma.get(0, j));
        		E.set(i, j, GMweight.get(0,j)*plike);
        	}
        	double SumE = 0;
        	for(int u=0;u<k;u++)
			{
				SumE+=E.get(i, u);
			}
        	if(SumE!=0)
        	{
	        	for(int w=0;w<k;w++)
				{
					E.set(i, w, E.get(i, w)/SumE);
				}
        	}
        	else{System.out.println("SumE = 0!!");}
        }
    	//System.out.println("EEEEEEEEEEEEEEEEEEEEEEE");
        //E.print(1, 4);
		//getmean();
		return E ;
	}
	//M-step
	void Maximization(Matrix InputData,int k,Matrix E)
	{
		int n=InputData.getRowDimension();
		int d=InputData.getColumnDimension();
		//firstly make W,M,V clear
		System.out.println("M-step is begin!"+GMweight.getColumnDimension()+GMweight.getRowDimension());
		double zero=0.0;
		GMweight=GMweight.times(zero);
		GMmean=GMmean.times(zero);
		for(int i=0;i<bb.k;i++)
		{
			GMcovariance[i]=GMcovariance[i].times(zero);
		}
		for(int i=0;i<k;i++) //compute weights
		{
			for(int j=0;j<n;j++)
			{
				double ddtemp=GMweight.get(0,i)+E.get(j, i);
				//System.out.println("ddtemp"+ddtemp);
				GMweight.set( 0,i, ddtemp);
				Matrix temp=InputData.getMatrix(j, j, 0, d-1).transpose().times(E.get(j, i));
				//System.out.println("temptemptemptemp");
				//temp.print(1, 4);
				GMmean.setMatrix(0, d-1, i, i, GMmean.getMatrix(0, d-1, i, i).plusEquals(temp));
				//System.out.println("GMmeanGMmeanGMmeanGMmean");
				//GMmean.print(1, 4);
				//System.out.println(temp.getColumnDimension()+";"+temp.getRowDimension());
				//System.out.println(GMmean.getMatrix(0, d-1, i, i).getColumnDimension()+";"+GMmean.getMatrix(0, d-1, i, i).getRowDimension());
			}
			GMmean.print(1, 4);
			double dtemp=1/GMweight.get(0, i);
			System.out.println("dtemp:"+dtemp);
			GMmean.setMatrix(0, d-1, i, i, GMmean.getMatrix(0, d-1, i, i).times(dtemp));
		}
		for(int i=0;i<k;i++)
		{
			for(int j=0;j<n;j++)
			{
				Matrix dXM= InputData.getMatrix(j, j, 0, d-1).transpose().minus(GMmean.getMatrix(0, d-1, i, i));
				GMcovariance[i].plusEquals(dXM.times(dXM.transpose()).times(E.get(j, i)));
			}
			GMcovariance[i]=GMcovariance[i].times(1/GMweight.get(0, i));
		}
		GMweight=GMweight.times(n);
		getweight();
	}
	
	//calculate likelihood
	double Likelihood(Matrix InputData,int k){		
		/* Compute L based on K. V. Mardia, "Multivariate Analysis", Academic Press, 1979, PP. 96-97
		 to enchance computational speed*/
		int n=InputData.getRowDimension();
		int d=InputData.getColumnDimension();
		matlab m=new matlab();
		System.out.println("Likelihood");
		Matrix U=m.mean(InputData);
		U.print(1, 4);
		Matrix S=m.cov(InputData);
		S.print(1, 4);
		double L=0;
		
		for(int i=0;i<k;i++)
		{
			Matrix iv=GMcovariance[i].inverse();
			Matrix temp=U.minus(GMmean.getMatrix(0, d-1, i, i));
			double temptemp0=iv.times(S).trace();
			double temptemp=iv.times(S).trace()+(temp.transpose().times(iv).times(temp).get(0, 0));
			//System.out.println("Likelihoodtemptemp"+temptemp);
			L=L+GMweight.get(0, i)*(-0.5*n*Math.log(GMcovariance[i].times(2*Math.PI).det()))-0.5*(n-1)*temptemp;
		}
		System.out.println("Likelihood"+L);
		return L;
	}

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
