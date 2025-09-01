package communicate.ownCommand;

import java.util.Vector;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;

public class ownConflictRulesEntry extends ownCommandEntry {

	public ownConflictRulesEntry(  byte[] deviceResultBuffer) 
	{
		super( ownCommandType.IndexOf(deviceResultBuffer[0]), ownOperationObject.ConflictRules, deviceResultBuffer);
	}
	public ownConflictRulesEntry( ) 
	{
		this( new byte[] { (byte)ownCommandType.SetUpRequest.getIndex() } );
	}

 	public Vector<ConflicRule> ConflicRules= new Vector<ConflicRule>();
	
	public ConflicRule NewConflicRule()
	{
		return new ConflicRule();
	} 
	public int IndexOf(Direction MasterDirection,Lanes MasterLight,Direction ValidDirection,Lanes ValidLight)
	{
		for(int i=0;i<ConflicRules.size();i++)
		{
			if((MasterDirection ==ConflicRules.elementAt(i).MasterDirection )
					&&(MasterLight ==ConflicRules.elementAt(i).MasterLight )
					&&(ValidDirection ==ConflicRules.elementAt(i).ValidDirection )
					&&(ValidLight ==ConflicRules.elementAt(i).ValidLight ))
			{
				return i;
			} 
		}
		return -1;
	}
	
	public String getErrorMessage() {
		if ( this.objType == ownCommandType.InquireErrorAnswer )
		{
			switch ( this.devBuffer[2] )
			{
				case 0 : return "";
				case 1 : return "消息长度错误。";
				default : return "未知错误。";
			}
		} 
		else
		{
			return "";
		}
	}
	
	
	public class ConflicRule
	{
		public Direction MasterDirection; 
		public Lanes MasterLight;
		public Direction ValidDirection;
		public Lanes ValidLight;
	}

	public enum Direction
	{
		North( 0 ),East( 1 ), South( 2 ), West( 3 );
		
		private int idx;
		
		private Direction( int Index )
		{
			this.idx = Index;
		}
		
		public void setIndex( int Index ) { this.idx = Index; }
		public int getIndex( ) { return this.idx; }
		
		public static Direction IndexOf( int Index ) throws Exception
		{
			switch ( Index )
			{
				case 0 : return Direction.North;
				case 1 : return Direction.East;
				case 2 : return Direction.South;
				case 3 : return Direction.West;  
				default : return Direction.North;
			}
		} 
	}	
	public enum Lanes
	{
		LaneOne( 0 ),LaneTwo( 1 ), LaneThree( 2 ), LaneFour( 3 ),LaneFive( 4 ),LaneSix( 5 ), LaneSeven( 6 ), LaneEight( 7 );
		
		private int idx;
		
		private Lanes( int Index )
		{
			this.idx = Index;
		}
		
		public void setIndex( int Index ) { this.idx = Index; }
		public int getIndex( ) { return this.idx; }
		
		public static Lanes IndexOf( int Index ) throws Exception
		{
			switch ( Index )
			{
				case 0 : return Lanes.LaneOne;
				case 1 : return Lanes.LaneTwo;
				case 2 : return Lanes.LaneThree;
				case 3 : return Lanes.LaneFour;
				case 4 : return Lanes.LaneFive;
				case 5 : return Lanes.LaneSix;
				case 6 : return Lanes.LaneSeven;
				case 7 : return Lanes.LaneEight;  
				default : return Lanes.LaneOne;
			}
		} 
	}
}
