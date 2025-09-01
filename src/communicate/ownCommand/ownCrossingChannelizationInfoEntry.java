package communicate.ownCommand;

import java.util.Vector;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;


public class ownCrossingChannelizationInfoEntry extends ownCommandEntry{

	public ownCrossingChannelizationInfoEntry(byte[] deviceResultBuffer ) 
	{
		super( ownCommandType.IndexOf(deviceResultBuffer[0]), ownOperationObject.CrossingChannelizationInfo, deviceResultBuffer);
	}
	public ownCrossingChannelizationInfoEntry( ) 
	{
		this( new byte[] { (byte)ownCommandType.SetUpRequest.getIndex() } );
	}

	public ownCrossingType crossingType;
	public ownDirectionLanesInfo northEntrance = new ownDirectionLanesInfo(); 
	public ownDirectionLanesInfo northExit = new ownDirectionLanesInfo(); 
	public ownDirectionLanesInfo eastEntrance = new ownDirectionLanesInfo(); 
	public ownDirectionLanesInfo eastExit = new ownDirectionLanesInfo(); 
	public ownDirectionLanesInfo southEntrance = new ownDirectionLanesInfo(); 
	public ownDirectionLanesInfo southExit = new ownDirectionLanesInfo(); 
	public ownDirectionLanesInfo westEntrance = new ownDirectionLanesInfo(); 
	public ownDirectionLanesInfo westExit = new ownDirectionLanesInfo(); 

	public String getErrorMessage() {
		if ( this.objType == ownCommandType.InquireErrorAnswer )
		{
			switch ( this.devBuffer[2] )
			{
				case 0 : return "";
				case 1 : return "消息长度错误。";
				case 2 : return "未配置路口渠化信息。";
				default : return "未知错误。";
			}
		}
		else { return ""; } 
	}

	public enum ownCrossingType
	{
		/*1：十字路口；
		2：北丁字路口
		3：东丁字路口
		4：南丁字路口
		5：西丁字路口
		6：南北行人过街路口
		7：东西行人过街路口*/

		FourDirection( 1 ), 
		NorthThreeDirection( 2 ),
		EastThreeDirection( 3 ),
		SouthThreeDirection( 4 ),
		WestThreeDirection( 5 ),
		NorthSouthSidewalk( 6 ),
		EastWestSidewalk( 7 ),
		Reserve( 8 );
		
		private int idx;
		
		private ownCrossingType( int Index )
		{
			this.idx = Index;
		}
		
		public void setIndex( int Index ) { this.idx = Index; }
		public int getIndex( ) { return this.idx; }
		
		public static ownCrossingType IndexOf( int Index ) throws Exception
		{
			switch ( Index )
			{
				case 1 : return ownCrossingType.FourDirection;
				case 2 : return ownCrossingType.NorthThreeDirection;
				case 3 : return ownCrossingType.EastThreeDirection;
				case 4 : return ownCrossingType.SouthThreeDirection;
				case 5 : return ownCrossingType.WestThreeDirection;
				case 6 : return ownCrossingType.NorthSouthSidewalk;
				case 7 : return ownCrossingType.EastWestSidewalk;
				default : return ownCrossingType.Reserve;
			}
		}
	}

	public class ownDirectionLanesInfo
	{
		public int laneCount;
		public Vector<ownLaneDirection> laneInfo = new Vector<ownLaneDirection>();
		
		public ownDirectionLanesInfo ()
		{
			
		}
		
		public void AddLane( int LaneType )
		{
			laneInfo.add(new ownLaneDirection(LaneType));
		}
		
		
	}
	
}
