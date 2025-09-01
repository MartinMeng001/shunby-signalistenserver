package communicate.ownCommand;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;


public class ownOutputConfigurationEntry extends ownCommandEntry {

	public ownOutputConfigurationEntry(byte[] deviceResultBuffer) 
	{
		super( ownCommandType.IndexOf(deviceResultBuffer[0]), ownOperationObject.OutputConfiguration, deviceResultBuffer);
	}
	public ownOutputConfigurationEntry( ) 
	{
		this( new byte[] { (byte)ownCommandType.SetUpRequest.getIndex() } );
	}
	
	
	
	public ownDirectionMode NorthPassage1;
	public ownDirectionMode NorthPassage2;
	public ownDirectionMode NorthPassage3;
	public ownDirectionMode NorthPassage4;
	public ownDirectionMode NorthPassage5;
	public ownDirectionMode NorthPassage6;
	public ownDirectionMode NorthPassage7;
	public ownDirectionMode NorthPassage8;
	
	public ownDirectionMode EastPassage1;
	public ownDirectionMode EastPassage2;
	public ownDirectionMode EastPassage3;
	public ownDirectionMode EastPassage4;
	public ownDirectionMode EastPassage5;
	public ownDirectionMode EastPassage6;
	public ownDirectionMode EastPassage7;
	public ownDirectionMode EastPassage8;
	
	public ownDirectionMode SouthPassage1;
	public ownDirectionMode SouthPassage2;
	public ownDirectionMode SouthPassage3;
	public ownDirectionMode SouthPassage4;
	public ownDirectionMode SouthPassage5;
	public ownDirectionMode SouthPassage6;
	public ownDirectionMode SouthPassage7;
	public ownDirectionMode SouthPassage8;
	
	public ownDirectionMode WestPassage1;
	public ownDirectionMode WestPassage2;
	public ownDirectionMode WestPassage3;
	public ownDirectionMode WestPassage4;
	public ownDirectionMode WestPassage5;
	public ownDirectionMode WestPassage6;
	public ownDirectionMode WestPassage7;
	public ownDirectionMode WestPassage8;
	
	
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

	public enum ownDirectionMode
	{
		Straight(1),
		TurnLeft(2),
		TurnRight(3),
		Sidewalk(4),
		NonMotorized(5),
		TurnRound(6),
		Extend1(7),
		Extend2(8),
		None(0);
		
	
		private int idx;
		
		private ownDirectionMode( int Index )
		{
			this.idx = Index;
		}
		
		public void setIndex( int Index ) { this.idx = Index; }
		public int getIndex( ) { return this.idx; }
		
		public static ownDirectionMode IndexOf( int Index ) throws Exception
		{
			switch ( Index )
			{
				case 1 : return ownDirectionMode.Straight;
				case 2 : return ownDirectionMode.TurnLeft;
				case 3 : return ownDirectionMode.TurnRight;
				case 4 : return ownDirectionMode.Sidewalk;
				case 5 : return ownDirectionMode.NonMotorized;
				case 6 : return ownDirectionMode.TurnRound;
				case 7 : return ownDirectionMode.Extend1;
				case 8 : return ownDirectionMode.Extend2;
				default : return ownDirectionMode.None;
			}
		}
	}
	
//	public class ownLightGroup
//	{
//		public boolean isHaveStraight() {
//			return haveStraight;
//		}
//
//		public void setHaveStraight(boolean haveStraight) {
//			this.haveStraight = haveStraight;
//		}
//
//		public boolean isHaveTurnLeft() {
//			return haveTurnLeft;
//		}
//
//		public void setHaveTurnLeft(boolean haveTurnLeft) {
//			this.haveTurnLeft = haveTurnLeft;
//		}
//
//		public boolean isHaveTurnRight() {
//			return haveTurnRight;
//		}
//
//		public void setHaveTurnRight(boolean haveTurnRight) {
//			this.haveTurnRight = haveTurnRight;
//		}
//
//		public boolean isHaveSidewalk() {
//			return haveSidewalk;
//		}
//
//		public void setHaveSidewalk(boolean haveSidewalk) {
//			this.haveSidewalk = haveSidewalk;
//		}
//
//		public boolean isHaveNonMotorized() {
//			return haveNonMotorized;
//		}
//
//		public void setHaveNonMotorized(boolean haveNonMotorized) {
//			this.haveNonMotorized = haveNonMotorized;
//		}
//
//		public boolean isHaveTurnRound() {
//			return haveTurnRound;
//		}
//
//		public void setHaveTurnRound(boolean haveTurnRound) {
//			this.haveTurnRound = haveTurnRound;
//		}
//
//		public boolean isHaveExtend1() {
//			return haveExtend1;
//		}
//
//		public void setHaveExtend1(boolean haveExtend1) {
//			this.haveExtend1 = haveExtend1;
//		}
//
//		public boolean isHaveExtend2() {
//			return haveExtend2;
//		}
//
//		public void setHaveExtend2(boolean haveExtend2) {
//			this.haveExtend2 = haveExtend2;
//		}
//
//		private boolean haveStraight;
//		private boolean haveTurnLeft;
//		private boolean haveTurnRight;
//		private boolean haveSidewalk;
//		private boolean haveNonMotorized;
//		private boolean haveTurnRound;
//		private boolean haveExtend1;
//		private boolean haveExtend2;
//
//		public ownLightGroup ( int dataBuffer )
//		{
//			haveStraight = BitValue( dataBuffer, 1 );
//			haveTurnLeft = BitValue( dataBuffer, 2 );
//			haveTurnRight = BitValue( dataBuffer, 3 );
//			haveSidewalk = BitValue( dataBuffer, 4 );
//			haveNonMotorized = BitValue( dataBuffer, 5 );
//			haveTurnRound = BitValue( dataBuffer, 6 );
//			haveExtend1 = BitValue( dataBuffer, 7 );
//			haveExtend2 = BitValue( dataBuffer, 8 );
//
//		}
//	}
//	
}
