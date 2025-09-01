 package communicate.ownCommand;
 
 import communicate.smpCommunicate.smpDataPacket;
 
 public class ownCommandEntry extends smpDataPacket
 {
   protected byte[] devBuffer;
   protected String reserveErrorMessage;
   protected ownCommandBase.ownCommandType objType;
   protected ownCommandBase.ownOperationObject objOperationObject;
 
   protected boolean BitValue(int Values, int BitIndex)
   {
     long target = Math.round(Math.pow(2.0D, BitIndex - 1));
     return (Values & target) == target;
   }
 
   public byte[] getDevBuffer() {
     return this.devBuffer;
   }
 
   public boolean getSucceed() {   
		//String dhs = "00" + Integer.toHexString(((int)this.devBuffer[0] & 0xFF));
		//System.out.print( dhs.substring(dhs.length() - 2, dhs.length()).toUpperCase() + " ");
		//String dhs1 = "00" + Integer.toHexString(((int)this.devBuffer[1] & 0xFF));
		//System.out.print( dhs1.substring(dhs1.length() - 2, dhs1.length()).toUpperCase() + " ");
		//System.out.println("getSucceed");
      return ((this.devBuffer[0] & 0xFF) != 4) && ((this.devBuffer[1] & 0xFF) == this.objOperationObject.getIndex());
	  // return true;
   }
    public int getSucceedResult() {     // 2 编号不存在
           int retval=(int)(this.devBuffer[2] & 0xFF);
           return retval;
   }
   public String getErrorMessage() {
     return "";
   } 
 
   public ownCommandEntry(ownCommandBase.ownCommandType ObjectType, ownCommandBase.ownOperationObject OperationObject, byte[] deviceResultBuffer)
   {
	   //System.out.println("ownCommandEntry001");
     this.objType = ObjectType;
     this.objOperationObject = OperationObject;//System.out.println("ownCommandEntry002");
     this.devBuffer = deviceResultBuffer;//System.out.println("ownCommandEntry003");
   }
 }
