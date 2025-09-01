package RegionalCoordinationControl.region;


public class Intersection {

	/**
	 * @param args
	 */
	private int IntesectionID;
	private int Type;
	private int NorthNerboID;
	private int SouthNerboID;
	private int EastNerboID;
	private int WestNerboID;
	private int  MaxPeriod;
	private int MinPeriod;
	private int  Phase_Num;
	private int Queue_length[][];
	private int Percent_occupancy[][];
	private int Lane[][][];
	private int LaneDirection[][][];
	private int Green_phase[];
    private int Congestion_Phase_Percent[][];
	public Intersection (int IntersectionNumXML, int Type, int[]Nerbo, int []period, int Phase_Num, int [][][]Lane, int [][][] LaneDirection, int [][] Queue_length, int [][] Percent_occupancy)
	{
		this.IntesectionID=IntersectionNumXML;
		this.Phase_Num=0;
		this.Type=Type;
		this.NorthNerboID=Nerbo[0];
		this.SouthNerboID=Nerbo[1];
		this.WestNerboID=Nerbo[2];
		this.EastNerboID=Nerbo[3];
		this.Phase_Num=Phase_Num;
		System.out.println("Phase_Num"+Phase_Num);
		this.MaxPeriod=period[1];
		this.MinPeriod=period[0];
		this.Lane=Lane;
		this.LaneDirection=LaneDirection;
		this.Queue_length=Queue_length;
		this.Percent_occupancy=Percent_occupancy;
	}
	
	public void CalculateCongestion_Phase_Percent(String parameter)
	{
		//��ÿ����λ�ɼ��Ľ�ͨ��Ϣת��Ϊӵ����Ϣָ��,max100
	
		if(parameter.equalsIgnoreCase("QueueLength"))
		{
		
				Congestion_Phase_Percent=Queue_length;
				for(int i=0;i<Congestion_Phase_Percent.length;i++)
				{
					for(int j=0;j<Congestion_Phase_Percent[i].length;j++)
					{
						if(Congestion_Phase_Percent[i][j]==0)
						{
							Congestion_Phase_Percent[i][j]=1;
						}
						else if(Congestion_Phase_Percent[i][j]>10)
						{
							Congestion_Phase_Percent[i][j]=100;
						}else{
							Congestion_Phase_Percent[i][j]=(Congestion_Phase_Percent[i][j]*10);
						}
					}
				}
		}else if(parameter.equalsIgnoreCase("Percent_occupancy"))
		{
			Congestion_Phase_Percent=Percent_occupancy;
			System.out.println("Percent_occupancy!!");
		}
		else{System.out.println("Input is something wrong!!");}
		
	}
	public void setGreen_phase(int[] Green_phase){
	this.Green_phase=Green_phase;	
	}
	
	public boolean  IsNull( )
	{ 
		boolean NullFlag=false;
		if(Phase_Num==0)
		{
			NullFlag=true;
		}
		return NullFlag;
	}
	public int GetIntesectionID( )
	{
		return IntesectionID;
	}

	public int GetType( )
	{
		return Type;
	}

	public int GetNorthNerboID( )
	{
		return NorthNerboID;
	}
	public int GetSouthNerboID( )
	{
		return SouthNerboID;
	}
	public int GetEastNerboID( )
	{
		return EastNerboID;
	}
	public int GetWestNerboID( )
	{
		return WestNerboID;
	}
	public int GetMaxPeriod( )
	{
		return MaxPeriod;
	}
	public int GetMinPeriod( )
	{
		return MinPeriod;
	}
	public int  GetPhase_Num( )
	{
		return Phase_Num;
	}
	public int[][] GetQueue_length( )
	{
		return Queue_length;
	}
	public int[][] GetPercent_occupancy()
	{ 
		return Percent_occupancy;
	}
	public int[][][] GetLane()
	{
		return Lane;
	}
	public int[][][] GetLaneDirection() 
	{
		return LaneDirection;
	}
	public int[][] GetCongestion_Phase_Percent() 
	{
		return Congestion_Phase_Percent;
	}
	public int GetGreen_phase(int PhaseNum) 
	{
		System.out.println("Phase length:"+Green_phase.length);
		if(PhaseNum<0||PhaseNum>Phase_Num)
		{System.out.println("Phase is not correct!!!");}
		else{
			System.out.println("Phase"+(PhaseNum-1));
		}
		return Green_phase[PhaseNum-1];
	}
}
