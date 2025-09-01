package experiments;


import java.io.*;



public class readtext {
	
/*	public static void main(String[] args) throws IOException {
		Blackboard bb=new Blackboard();
		readtext rt=new readtext();
		 rt.getProfileString(bb.txtname,246,4);
	}*/
	 public double[][] getProfileString( String file,String RowSize,String LineSize ) throws IOException
	 {
		 String strLine = "";
		 String[][] value;
		 //System.out.println("file:"+file);
	     FileInputStream   fin=new   FileInputStream(file);   
	     InputStreamReader   fileIn=new   InputStreamReader(fin,"UTF-8");   
	     BufferedReader bufferedReader = new BufferedReader(fileIn);
	     boolean Read = false;
	     int countLine=0;
	     int IRowSize= Integer.parseInt(RowSize);
	     int ILineSize= Integer.parseInt(LineSize);
	     String [][]Svalue=new String[IRowSize][ILineSize];//testwine 178*2=356 6  wave 5000 7
	     try {
	            while ((strLine = bufferedReader.readLine()) != null) {
	            	//System.out.println("whole"+strLine);
	            	Svalue[countLine]=strLine.split("	");
	            	countLine++;
	            }
	     } finally {
	            bufferedReader.close();
	        }
	    double [][]Dvalue=new double[IRowSize][ILineSize];
	    for(int i=0;i<IRowSize;i++)
	    {
	    	for(int j=0;j<ILineSize;j++)
	    	{
	    		Dvalue[i][j]=Double.parseDouble(Svalue[i][j]);
	    		//System.out.print("  "+Dvalue[i][j]);
	    	}
	    	//System.out.println("    ");
	    }
		return Dvalue;
	 }



  }

