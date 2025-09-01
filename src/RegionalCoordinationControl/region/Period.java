package RegionalCoordinationControl.region;


public class Period {

	
	int Timeindex;//5min
    int PeriodNum=5;
    int []interval={21,30,48,60};
    int [][]PeriodsArea=new int[PeriodNum][];
    int []LowArea={60,61};
    int []HighArea={60,61};
	/**
	 * @param args
	 */
    Period(int Timeindex){
    	PeriodsArea[0]=HighArea;
    	PeriodsArea[1]=HighArea;
    	PeriodsArea[2]=HighArea;
    	PeriodsArea[3]=HighArea;
    	PeriodsArea[4]=HighArea;
    	this.Timeindex=Timeindex;
    }
	int[] JudgeArea(){
		for(int i=0;i<interval.length;i++)
		{
			if(Timeindex<interval[i])
			{
				return PeriodsArea[i];
			}
		}
		System.out.println("Area something is wrong!");
		return PeriodsArea[PeriodsArea.length-1];
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
