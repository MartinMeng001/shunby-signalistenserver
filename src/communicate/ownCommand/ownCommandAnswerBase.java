 package communicate.ownCommand;
 
 public class ownCommandAnswerBase extends ownCommandEntry
 {
         private int cmdtype=0;
         private int cmdobj=0;
         private int result=0;
         private int index=0;

        public int getCmdtype() {
                return cmdtype;
        }

        public void setCmdtype(int cmdtype) {
                this.cmdtype = cmdtype;
        }

        public int getCmdobj() {
                return cmdobj;
        }

        public void setCmdobj(int cmdobj) {
                this.cmdobj = cmdobj;
        }

        public int getResult() {
                return result;
        }

        public void setResult(int result) {
                this.result = result;
        }

        public int getIndex() {
                return index;
        }

        public void setIndex(int index) {
                this.index = index;
        }
   public ownCommandAnswerBase(ownCommandBase.ownCommandType ObjectType, ownCommandBase.ownOperationObject OperationObject, byte[] deviceResultBuffer)
   {
     super(ObjectType, OperationObject, deviceResultBuffer);
//     System.out.println("ownCommandAnswerBase");
		String dhs = "00" + Integer.toHexString(((int)deviceResultBuffer[1] & 0xFF));
//		System.out.print( dhs.substring(dhs.length() - 2, dhs.length()).toUpperCase() + " ");
		String dhs1 = "00" + Integer.toHexString(((int)deviceResultBuffer[2] & 0xFF));
//		System.out.print( dhs1.substring(dhs1.length() - 2, dhs1.length()).toUpperCase() + " ");
   }
 
   public boolean getSucceed() {
		String dhs = "00" + Integer.toHexString(((int)this.devBuffer[1] & 0xFF));
//		System.out.print( dhs.substring(dhs.length() - 2, dhs.length()).toUpperCase() + " ");
		String dhs1 = "00" + Integer.toHexString(((int)this.devBuffer[2] & 0xFF));
//		System.out.print( dhs1.substring(dhs1.length() - 2, dhs1.length()).toUpperCase() + " ");
//		System.out.println("getSucceed");
	   int retval=(int)(this.devBuffer[2] & 0xFF);
	   System.out.println("getSucceed = "+retval);
	   return ((retval==0 || retval==1) && ((this.devBuffer[1] & 0xFF) == this.objOperationObject.getIndex()));
     //return ((this.devBuffer[2] & 0xFF) == 0) && ((this.devBuffer[1] & 0xFF) == this.objOperationObject.getIndex());
   }
   public boolean getSucceedWithIndex(int index){
           int length=this.devBuffer.length;
           if(length==3){
                   setCmdtype((int)(this.devBuffer[0] & 0xFF));
                   setCmdobj((int)(this.devBuffer[1] & 0xFF));
                   setResult((int)(this.devBuffer[2] & 0xFF));
                   setIndex(0);
           }else if(length==4){
                   setCmdtype((int)(this.devBuffer[0] & 0xFF));
                   setCmdobj((int)(this.devBuffer[1] & 0xFF));
                   setResult((int)(this.devBuffer[2] & 0xFF));
                   setIndex((int)(this.devBuffer[3] & 0xFF));  
           }else {
                   setCmdtype((int)(this.devBuffer[0] & 0xFF));
                   setCmdobj((int)(this.devBuffer[1] & 0xFF));
                   setResult((int)(this.devBuffer[2] & 0xFF));
                   setIndex(-1);
           }
           if(getResult()==0 || getResult()==1){
        	   System.out.println("index="+index+" retIndex="+getIndex());
                    if(index==0) return true;
                   if(getIndex()==index) return true;
           }
           return false;
          // 	   int retval=(int)(this.devBuffer[2] & 0xFF);
	  // return ((retval==0 || retval==1) && ((this.devBuffer[1] & 0xFF) == this.objOperationObject.getIndex()));
   }
   public int getSucceedResult() {
           int retval=(int)(this.devBuffer[2] & 0xFF);
           return retval;
   }
 }
