 package communicate.ownCommand;

import java.util.Vector;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;
 
 public class OwnConventionalCountdownSetEntry extends ownCommandEntry{

	 private boolean beSuccessed=false;
		public void setBeSuccessed(boolean beSuccessed) {
		this.beSuccessed = beSuccessed;
	}
		public OwnConventionalCountdownSetEntry( byte[] deviceResultBuffer) 
		{
			super( ownCommandType.IndexOf(deviceResultBuffer[0]), ownOperationObject.ConventionalCountdownSet, deviceResultBuffer);
		}
		public OwnConventionalCountdownSetEntry( ) 
		{
			this( new byte[] { (byte)ownCommandType.SetUpRequest.getIndex() } );
		}
		
		public int baudRate;    // 波特率
		public CountdownMode _CountdownMode;
		   public boolean getSucceed() {   
			   //System.out.println("here?");
		      return beSuccessed;
			  // return true;
		   }
		/*public int countdownSecondRed;     // 红灯倒计时秒数
		public int countdownSecondYellow;  // 黄灯倒计时秒数
		public int countdownSecondGreen;   // 绿灯倒计时秒数
		public int pulseWidth;    //脉冲宽度
	*/	
		public Vector<coutDown> mycutdown = new Vector<coutDown>();
		public Vector<pulseWidth> myplusWidth = new Vector<pulseWidth>();
		
		public int NorthStraightCode; 
		public int NorthLeftCode; 
		public int NorthPedestrianCode; 
		public int NorthPedestrianCodeEx; 
		
		public int EastStraightCode; 
		public int EastLeftCode; 
		public int EastPedestrianCode; 
		public int EastPedestrianCodeEx; 
		
		public int SouthStraightCode; 
		public int SouthLeftCode; 
		public int SouthPedestrianCode;  
		public int SouthPedestrianCodeEx;  
		
		public int WestStraightCode; 
		public int WestLeftCode; 
		public int WestPedestrianCode;  
		public int WestPedestrianCodeEx;  
		
		public coutDown newcoutDown()
		{
			return new coutDown();
		}
		public pulseWidth newpulseWidth()
		{
			return new pulseWidth();
		}
		public class coutDown
		{
			public int countdownSecondRed;     // 红灯倒计时秒数
			public int countdownSecondYellow;  // 黄灯倒计时秒数
			public int countdownSecondGreen;   // 绿灯倒计时秒数
		}
		
		public class pulseWidth
		{
			public int pulseWidthRed;
			public int pulseWidthYellow;
			public int pulseWidthGreen;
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
		public enum CountdownMode { 
			Enable( 0, "不使用倒计时" ),
			SwitchPhase( 1, "相位切换时发送倒计时" ),
			Second( 2, "每秒发送倒计时" ),
			Pulse( 3, "脉冲模式" ); 
			 
			private int idx;
			private String name;

			private CountdownMode( int Index, String Name ) {
					this.idx = Index;
					this.name = Name;
			}

			public void setIndex( int Index ) {
					this.idx = Index;
			}

			public int getIndex() {
					return this.idx;
			}

			public void setName( String Name ) {
					this.name = Name;
			}

			public String getName() {
					return this.name;
			}

			public static CountdownMode IndexOf( int Index ) {
					switch ( Index ) {
							case 0:
									return CountdownMode.Enable;
							case 1:
									return CountdownMode.SwitchPhase;
							case 2:
									return CountdownMode.Second;
							case 3:
									return CountdownMode.Pulse;						 
							default:
									return CountdownMode.Enable;
					}
			}
		}
	} 
// public class OwnConventionalCountdownSetEntry extends ownCommandEntry
// {
//   public CountdownMode _CountdownMode;
//   public int NorthStraightCode;
//   public int NorthLeftCode;
//   public int NorthPedestrianCode;
//   public int EastStraightCode;
//   public int EastLeftCode;
//   public int EastPedestrianCode;
//   public int SouthStraightCode;
//   public int SouthLeftCode;
//   public int SouthPedestrianCode;
//   public int WestStraightCode;
//   public int WestLeftCode;
//   public int WestPedestrianCode;
// 
//   public OwnConventionalCountdownSetEntry(byte[] deviceResultBuffer)
//   {
//     super(ownCommandBase.ownCommandType.IndexOf(deviceResultBuffer[0]), ownCommandBase.ownOperationObject.ConventionalCountdownSet, deviceResultBuffer);
//   }
// 
//   public OwnConventionalCountdownSetEntry() {
//     this(new byte[] { (byte)ownCommandBase.ownCommandType.SetUpRequest.getIndex() });
//   }
// 
//   public String getErrorMessage()
//   {
//     if (this.objType == ownCommandBase.ownCommandType.InquireErrorAnswer)
//     {
//       switch (this.devBuffer[2]) {
//       case 0:
//         return "";
//       case 1:
//         return "消息长度错误。";
//       }return "未知错误。";
//     }
// 
//     return "";
//   }
// 
//   public static enum CountdownMode {
//     Enable(0, "不使用倒计时"), 
//     SwitchPhase(1, "相位切换时发送倒计时"), 
//     Second(2, "每秒发送倒计时"), 
//     Study(3, "学习型");
// 
//     private int idx;
//     private String name;
// 
//     private CountdownMode(int Index, String Name) { this.idx = Index;
//       this.name = Name; }
// 
//     public void setIndex(int Index)
//     {
//       this.idx = Index;
//     }
// 
//     public int getIndex() {
//       return this.idx;
//     }
// 
//     public void setName(String Name) {
//       this.name = Name;
//     }
// 
//     public String getName() {
//       return this.name;
//     }
// 
//     public static CountdownMode IndexOf(int Index) {
//       switch (Index) {
//       case 0:
//         return Enable;
//       case 1:
//         return SwitchPhase;
//       case 2:
//         return Second;
//       case 3:
//         return Study;
//       }
//       return Enable;
//     }
//   }
// }
