 package communicate.ownCommand;
 
 public class ownStructuredLongitude
 {
   public LongitudeType Type;
   public float Value;
   public byte[] values;
 
   public ownStructuredLongitude()
   {
     this.Type = LongitudeType.East;
     this.Value = 0.0F;
   }
 
   public ownStructuredLongitude(byte[] LongitudeBuffer) throws Exception
   {
     if (LongitudeBuffer.length < 4) {
       throw new Exception("Buffer length error.");
     }
     this.values=LongitudeBuffer;
	 int dataB=(((LongitudeBuffer[2]&0xFF)<<8) | (LongitudeBuffer[3]&0xFF));
		//int dataC=((i>>8)&0xFF);
     this.Type = (LongitudeBuffer[0] == 'E' ? LongitudeType.East : LongitudeType.Western );
     //this.Type = (LongitudeBuffer[0] == 1 ? LongitudeType.East : LongitudeType.Western);
     System.out.println("LongitudeBuffer="+Integer.toString(0xFF&LongitudeBuffer[2]));
     String strnumber=String.format("%04d", dataB);
     Value=Float.valueOf( Integer.toString( 0xFF&LongitudeBuffer[1] ) + "." + strnumber );
     //if(dataB<999)Value = Float.valueOf( Integer.toString( 0xFF&LongitudeBuffer[1] ) + ".0" + Integer.toString( dataB ) );
     //else Value = Float.valueOf( Integer.toString( 0xFF&LongitudeBuffer[1] ) + "." + Integer.toString( dataB ) );
   }
	public void Conv2ByteArray()
	{
		this.values=new byte[4];
		this.values[0]=(byte)((Type.idx==1)?'E':'W');
		this.values[1]=(byte)(int)Value;
		int i=(int)(Value*10000)%10000;
		int dataB=(i&0xFF);
		int dataC=((i>>8)&0xFF);
		this.values[2]=(byte)(int)dataB;
		this.values[3]=(byte)(int)dataC;
		System.out.println("float:"+Value+"--int:"+i+"--Conv1:"+dataB+"--Conv2:"+dataC);
	}
	public void setLongitudeType(int index)
	{
		this.Type=LongitudeType.IndexOf(index);
	}
	public void setLongitudeValue(float v)
	{
		this.Value=v;
	}
   public static enum LongitudeType
   {
     East(1, "东经"), 
     Western(2, "西经");
 
     private int idx;
     private String name;
 
     private LongitudeType(int Index, String Name) { this.idx = Index;
       this.name = Name; }
 
     public void setIndex(int Index)
     {
       this.idx = Index;
     }
 
     public int getIndex() {
       return this.idx;
     }
 
     public void setName(String Name) {
       this.name = Name;
     }
 
     public String getName() {
       return this.name;
     }
     public String getName2()
     {
         switch (idx) {
         case 2:
           return "W";
         }
         return "E";
     }
 
     public static LongitudeType IndexOf(int Index) {
       switch (Index) {
       case 2:
         return Western;
       }
       return East;
     }
   }
 }
