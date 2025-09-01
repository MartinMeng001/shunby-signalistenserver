 package communicate.ownCommand;

import communicate.ownCommand.ownOutputConfigurationEntry.ownDirectionMode;
 
 public class ownLaneDirection
 {
   private boolean straight;
   private boolean turnLeft;
   private boolean turnRight;
   private boolean sidewalk;
   private boolean nonMotorized;
   private boolean turnRound;
   private boolean extend1;
   private boolean extend2;
 
   protected boolean BitValue(int Values, int BitIndex)
   {
     long target = Math.round(Math.pow(2.0D, BitIndex - 1));
     return (Values & target) == target;
   }
 
   public ownLaneDirection()
   {
   	
   }
   public ownLaneDirection(int LaneType)
   {
     this.straight = BitValue(LaneType, 1);
     this.turnLeft = BitValue(LaneType, 2);
     this.turnRight = BitValue(LaneType, 3);
     this.sidewalk = BitValue(LaneType, 4);
     this.nonMotorized = BitValue(LaneType, 5);
     this.turnRound = BitValue(LaneType, 6);
     this.extend1 = BitValue(LaneType, 7);
     this.extend2 = BitValue(LaneType, 8);
   }
 
   public int getValue()
   {
     int ret = 0;
     if (this.straight) ret = (int)(ret | Math.round(Math.pow(2.0D, 0.0D)));
     if (this.turnLeft) ret = (int)(ret | Math.round(Math.pow(2.0D, 1.0D)));
     if (this.turnRight) ret = (int)(ret | Math.round(Math.pow(2.0D, 2.0D)));
     if (this.sidewalk) ret = (int)(ret | Math.round(Math.pow(2.0D, 3.0D)));
     if (this.nonMotorized) ret = (int)(ret | Math.round(Math.pow(2.0D, 4.0D)));
     if (this.turnRound) ret = (int)(ret | Math.round(Math.pow(2.0D, 5.0D)));
     if (this.extend1) ret = (int)(ret | Math.round(Math.pow(2.0D, 6.0D)));
     if (this.extend2) ret = (int)(ret | Math.round(Math.pow(2.0D, 7.0D)));
     return ret;
   }
   public int getValue2()
   {
     int ret = 0;
     if (this.straight) ret = 1;
     if (this.turnLeft) ret = 2;
     if (this.turnRight) ret = 3;
     if (this.sidewalk) ret = 4;
     if (this.nonMotorized) ret = 5;
     if (this.turnRound) ret = 6;
     if (this.extend1) ret = 7;
     if (this.extend2) ret = 8;
     return ret;
   }
   public boolean getStraight() {
     return this.straight; } 
   public void setStraight(boolean value) { this.straight = value; } 
   public boolean getTurnLeft() {
     return this.turnLeft; } 
   public void setTurnLeft(boolean value) { this.turnLeft = value; } 
   public boolean getTurnRight() {
     return this.turnRight; } 
   public void setTurnRight(boolean value) { this.turnRight = value; } 
   public boolean getSidewalk() {
     return this.sidewalk; } 
   public void setSidewalk(boolean value) { this.sidewalk = value; } 
   public boolean getNonMotorized() {
     return this.nonMotorized; } 
   public void setNonMotorized(boolean value) { this.nonMotorized = value; } 
   public boolean getTurnRound() {
     return this.turnRound; } 
   public void setTurnRound(boolean value) { this.turnRound = value; } 
   public boolean getExtend1() {
     return this.extend1; } 
   public void setExtend1(boolean value) { this.extend1 = value; } 
   public boolean getExtend2() {
     return this.extend2; } 
   public void setExtend2(boolean value) { this.extend2 = value; }
   public static enum ownDirectionMode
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
 
     private ownDirectionMode(int Index)
     {
       this.idx = Index;
     }
     public void setIndex(int Index) {
       this.idx = Index; } 
     public int getIndex() { return this.idx; }
 
     public static ownDirectionMode IndexOf(int Index) throws Exception
     {
       switch (Index) {
       case 1:
         return Straight;
       case 2:
         return TurnLeft;
       case 3:
         return TurnRight;
       case 4:
         return Sidewalk;
       case 5:
         return NonMotorized;
       case 6:
         return TurnRound;
       case 7:
         return Extend1;
       case 8:
         return Extend2;
       }return None;
     }
   }
 }

