package greenwave;


	import com.lindo.Lingd11; 
import com.smp.common.Common;

	import java.awt.*; 
	import java.awt.event.*; 
	import javax.swing.*; 

import java.io.File;
import java.lang.Runtime; 
	 
	public class GreenWave2{ 
	  // Load the Lingo JNI interface 
	  static { 
	    //System.load("C:\\Program Files (x86)\\Youdao\\Dict\\5.1.36.3166\\TextExtractorImpl32.dll"); 
	    //System.load("E:\\lingo\\LINGO11\\Lingj11.dll"); 
		
		System.loadLibrary("Lingj11");
	  } 
	 
	  // Create a new Lingo object, which we will use to interface with Lingo 
	  Lingd11 lng = new Lingd11(); 
	 
	  // Stores the Lingo JNI environment pointer 
	  Object pnLngEnv; 

	 
	  int nLastIterationCount; 
	 
	  /*public testfordll() { 
	    Solve(); 
	  } */ 
	  public double[] shell(double GivenSpeed, double MaxIntersection,int Space, double[] Length,double[] Rate,double[] Cycle,double[] MinGreenWave) { 
		 
		  double[] returnvalue;
		  double[]Para=new double[Space];
		  double Min_Len=getMin(Length);
		  for(int i=0;i<Length.length;i++)
		  {
			  Para[i]=Math.rint(Length[i]/Min_Len);
			  System.out.print(Para[i]+";");
		  } 
		  System.out.println(" ");
		  returnvalue=Solve(GivenSpeed, MaxIntersection,Para,Length,Rate,Cycle,MinGreenWave);  
		  return returnvalue; 
		  }  
	 private double getMin(double[] values)
		{
			double Minvalue=5000;
			for(int i=0;i<values.length;i++)
			{
				if(values[i]<Minvalue && values[i]>0)
			    {
					Minvalue=values[i];
			    }
			}
			return Minvalue;
		}
	  @SuppressWarnings({ "unused", "static-access" }) 
	  private static int MySolverCallback(Object pnLng, int iLoc, Object jobj) { 
		  GreenWave2 s = (GreenWave2) jobj; 
	    int nIterations[] = new int[1]; 
	    s.lng.LSgetCallbackInfoIntLng(pnLng, Lingd11.LS_IINFO_ITERATIONS_LNG, 
	        nIterations); 
	    if (nIterations[0] != s.nLastIterationCount) { 
	      s.nLastIterationCount = nIterations[0]; 
	      System.out.println("In Java callback function...iterations = " 
	          + s.nLastIterationCount); 
	    } 
	    return (0); 
	  } 
	 
	  @SuppressWarnings("unused") 
	  private static int MyErrorCallback(Object pnLng, int nErrorCode, 
	      String jsErrMessage, Object jobj) { 
	    System.out.println("Lingo error code: " + nErrorCode); 
	    System.out.println("Lingo error message:\n\n " + jsErrMessage); 
	    return (0); 
	  } 
	  
	//��������������������������й����ʹ�ã�������λ���? 
	  @SuppressWarnings("static-access") 
	  private double[] Solve(double IGivenSpeed, double IMaxIntersection, double[]IPara, double[] ILength,double[] IRate,double[] Cycle,double[] MinGreenWave) { 
	 
	    int nErr; 
	    double[] returnvalue = new double[(int) (IMaxIntersection+1)];
	    double GivenSpeed[]=new double[1];
	    double MaxIntersection[]=new double [1];
	    GivenSpeed[0]=IGivenSpeed;
	    MaxIntersection[0]=IMaxIntersection;
	    double Intersection[]=new double[(int) IMaxIntersection];
	    for(int i=0;i<IMaxIntersection;i++)
	    {
	    	Intersection[i]=i+1;
	    }
	    double Para[]=IPara;
	    double Length[]=ILength;
	    double Rate[]=IRate;
	    double dSpeed[] = new double[15];
	    double dObj[] = new double[1]; 
	    double dStatus[] = new double[1];
	    //double LargeCycle[]={50};
	   // double SmallCycle[]={30};
	    double LargeCycle[]= new double[1];
	    double SmallCycle[]= new double[1];
	    LargeCycle[0]=Cycle[0];
	    SmallCycle[0]=Cycle[1];
	    //double MinGreenWave[]={5};
	    System.out.println("\nSolving..."); 

	 
	    // create the Lingo environment 
	    pnLngEnv = lng.LScreateEnvLng(); 
	    if (pnLngEnv == null) { 
	      System.out.println("***Unable to create Lingo environment***"); 
	      returnvalue[0]=-1;
	      return returnvalue; 
	    } 
	 
	    // open a log file 
	    nErr = lng.LSopenLogFileLng(pnLngEnv, "lingo.log"); 
	    if (nErr != lng.LSERR_NO_ERROR_LNG) { 
	      System.out.println("***LSopenLogFileLng() error***: " + nErr);
	      returnvalue[0]=-2;
	      return returnvalue; 
	    } 
	 
	    // pass lingo a pointer to the staffing needs 
	    int[] nPointersNow = new int[1]; 
	    nErr = lng.LSsetPointerLng(pnLngEnv, GivenSpeed, nPointersNow); 
	    if (nErr != lng.LSERR_NO_ERROR_LNG) { 
	      System.out.println("***LSsetPointerLng() error***: " + nErr); 
	      returnvalue[0]=-3;
	      return returnvalue; 
	    } 
	    System.out.println("nPointersNow:"+nPointersNow[0]);
	    nErr = lng.LSsetPointerLng(pnLngEnv, MaxIntersection, nPointersNow); 
	    if (nErr != lng.LSERR_NO_ERROR_LNG) { 
	      System.out.println("***LSsetPointerLng() error***: " + nErr); 
	      returnvalue[0]=-4;
	      return returnvalue; 
	    }
	    System.out.println("nPointersNow:"+nPointersNow[0]);
	    nErr = lng.LSsetPointerLng(pnLngEnv, Intersection, nPointersNow); 
	    if (nErr != lng.LSERR_NO_ERROR_LNG) { 
	      System.out.println("***LSsetPointerLng() error***: " + nErr); 
	      returnvalue[0]=-5;
	      return returnvalue; 
	    }
	    System.out.println("nPointersNow:"+nPointersNow[0]);
	      nErr = lng.LSsetPointerLng(pnLngEnv, Para, nPointersNow); 
	    if (nErr != lng.LSERR_NO_ERROR_LNG) { 
	      System.out.println("***LSsetPointerLng() error***: " + nErr); 
	      returnvalue[0]=-6;
	      return returnvalue;  
	    }
	    System.out.println("nPointersNow:"+nPointersNow[0]);
	   nErr = lng.LSsetPointerLng(pnLngEnv, Length, nPointersNow); 
	    if (nErr != lng.LSERR_NO_ERROR_LNG) { 
	      System.out.println("***LSsetPointerLng() error***: " + nErr); 
	      returnvalue[0]=-7;
	      return returnvalue;  
	   }
	    System.out.println("nPointersNow:"+nPointersNow[0]);
	    nErr = lng.LSsetPointerLng(pnLngEnv, Rate, nPointersNow); 
	     if (nErr != lng.LSERR_NO_ERROR_LNG) { 
	       System.out.println("***LSsetPointerLng() error***: " + nErr); 
	       returnvalue[0]=-8;
	       return returnvalue;  
	    }
	    System.out.println("nPointersNow:"+nPointersNow[0]);
	    nErr = lng.LSsetPointerLng(pnLngEnv, LargeCycle, nPointersNow); 
	     if (nErr != lng.LSERR_NO_ERROR_LNG) { 
	       System.out.println("***LSsetPointerLng() error***: " + nErr); 
	       returnvalue[0]=-9;
	       return returnvalue;  
	    }
	    System.out.println("nPointersNow:"+nPointersNow[0]);
	    nErr = lng.LSsetPointerLng(pnLngEnv, SmallCycle, nPointersNow); 
	     if (nErr != lng.LSERR_NO_ERROR_LNG) { 
	       System.out.println("***LSsetPointerLng() error***: " + nErr); 
	       returnvalue[0]=-10;
	       return returnvalue;  
	    }
	    System.out.println("nPointersNow:"+nPointersNow[0]);
	    nErr = lng.LSsetPointerLng(pnLngEnv, MinGreenWave, nPointersNow); 
	     if (nErr != lng.LSERR_NO_ERROR_LNG) { 
	       System.out.println("***LSsetPointerLng() error***: " + nErr); 
	       returnvalue[0]=-11;
	       return returnvalue;  
	    }
	    System.out.println("nPointersNow:"+nPointersNow[0]);
	    // pass pointers to output areas 
	    nErr = lng.LSsetPointerLng(pnLngEnv, dSpeed, nPointersNow); 
	    if (nErr != lng.LSERR_NO_ERROR_LNG) { 
	      System.out.println("***LSsetPointerLng() error***: " + nErr); 
	      returnvalue[0]=-12;
	      return returnvalue;  
	    } 
	    System.out.println("nPointersNow:"+nPointersNow[0]);
	    nErr = lng.LSsetPointerLng(pnLngEnv, dObj, nPointersNow);//��Щ����lingo�Ľű��ļ����Ӧ 
	    if (nErr != lng.LSERR_NO_ERROR_LNG) { 
	      System.out.println("***LSsetPointerLng() error***: " + nErr); 
	      returnvalue[0]=-13;
	      return returnvalue;  
	    } 
	    System.out.println("nPointersNow:"+nPointersNow[0]);
	    nErr = lng.LSsetPointerLng(pnLngEnv, dStatus, nPointersNow); 
	    if (nErr != lng.LSERR_NO_ERROR_LNG) { 
	      System.out.println("***LSsetPointerLng() error***: " + nErr); 
	      returnvalue[0]=-14;
	      return returnvalue;  
	    } 
	    System.out.println("nPointersNow:"+nPointersNow[0]);
	    // pass Lingo the name of the solver callback function... 
	    nErr = lng.LSsetCallbackSolverLng(pnLngEnv, "MySolverCallback", this); 
	 
	    // ...and the error callback function 
	    nErr = lng.LSsetCallbackErrorLng(pnLngEnv, "MyErrorCallback", this); 
	 
	    // construct the script 
	 
	    // echo input to log file 
	    String sScript = "SET ECHOIN 1" + "\n"; 
	 
	 
    	String path=Common.TomcatApplicationPath +  "\\Resources\\Lng\\Version2.LNG"; // 
	   
	    // load the model from disk 
	    sScript  =  sScript  +  "TAKE " +path + "\n";//take��ӽű��ļ���ַ 
	    //sScript  =  sScript  +  "TAKE  Version2.LNG" + "\n";
	    // view the formulation 
	    sScript = sScript + "LOOK ALL" + "\n"; 
	 
	    // solve 
	    sScript = sScript + "GO" + "\n"; 
	 
	    // exit script processor 
	    sScript = sScript + "QUIT" + "\n"; 
	   System.out.println("sScript"+sScript);
	    // run the script 
	    dStatus[0] = -1; 
	    nLastIterationCount = -1; 
	    nErr = lng.LSexecuteScriptLng(pnLngEnv, sScript); 
	    if (nErr != lng.LSERR_NO_ERROR_LNG) { 
	      System.out.println("***LSexecuteScriptLng error***: " + nErr); 
	      returnvalue[0]=-15;
	      return returnvalue; 
	    } 
	 
	    // clear the pointers to force update of local arrays 
	    // ***NOTE*** solution won't get passed to local arrays until 
	    // LSclearPointersLng is called!!! 
	    nErr = lng.LSclearPointersLng(pnLngEnv); 
	    if (nErr != lng.LSERR_NO_ERROR_LNG) { 
	      System.out.println("***LSclearPointerLng() error***: " + nErr); 
	      returnvalue[0]=-16;
	      return returnvalue; 
	    } 
	 
	    // check the solution status 
	    if (dStatus[0] != lng.LS_STATUS_GLOBAL_LNG) 
	      System.out.println("***Unable to Solve*** dStatus:" + dStatus[0]); 
	 
	    // close Lingo's log file 
	    nErr = lng.LScloseLogFileLng(pnLngEnv); 
	    if (nErr != lng.LSERR_NO_ERROR_LNG) { 
	      System.out.println("***LScloseLogFileLng() error***: " + nErr); 
	      returnvalue[0]=-17;
	      return returnvalue;  
	    } 
	 
	    // delete the Lingo environment 
	    lng.LSdeleteEnvLng(pnLngEnv); 
	 
	    // post the solution 
	    
	    for(int j=0;j<MaxIntersection[0];j++)
	    {
	    	 returnvalue[j]=dSpeed[j];
	    	 System.out.println("speed"+j+":"+dSpeed[j]);
	    }
	      returnvalue[returnvalue.length-1]=dObj[0];
	      System.out.println("dObj:"+dObj[0]);
	      
	      System.out.println( "free Java memory: " + 
	      Runtime.getRuntime().freeMemory());
		return returnvalue; 
	  } 
	 
	 //  main method 
	  public static void main(String[] args) { 
		  System.out.println(System.getProperty("java.library.path"));
		  GreenWave2 s = new GreenWave2(); 
	  }
	}

