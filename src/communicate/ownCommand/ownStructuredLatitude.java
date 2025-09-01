 package communicate.ownCommand;
 
 public class ownStructuredLatitude
 {
   public LatitudeType Type;
   public float Value;
   public byte[] values;
 
   public ownStructuredLatitude()
   {
     this.Type = LatitudeType.South;
     this.Value = 0.0F;
   }
 
   public ownStructuredLatitude(byte[] LatitudeBuffer) throws Exception
   {
     if (LatitudeBuffer.length < 4) {
       throw new Exception("Buffer length error.");
     }
     this.values=LatitudeBuffer;
     int dataB=(((LatitudeBuffer[2]&0xFF)<<8) | (LatitudeBuffer[3]&0xFF));
     //Type = (LatitudeBuffer[0] == 1 ? LatitudeType.South : LatitudeType.North );
     System.out.println("LatitudeBuffer="+Integer.toString(0xFF&LatitudeBuffer[2]));
     this.Type = (LatitudeBuffer[0] == 'S' ? LatitudeType.South : LatitudeType.North );
     String strnumber=String.format("%04d", dataB);
     Value=Float.valueOf( Integer.toString( 0xFF&LatitudeBuffer[1] ) + "." + strnumber );
     //if(dataB<999)this.Value = Float.valueOf( Integer.toString( 0xFF&LatitudeBuffer[1] ) + ".0" + Integer.toString( dataB ) );
     //else this.Value = Float.valueOf( Integer.toString( 0xFF&LatitudeBuffer[1] ) + "." + Integer.toString( dataB ) );
   }
	public void Conv2ByteArray()
	{
		values=new byte[4];
		values[0]=(byte)((Type.idx==1)?'S':'N');
		values[1]=(byte)(int)Value;
		int i=(int)(Value*10000)%10000;
		int dataB=(i&0xFF);
		int dataC=((i>>8)&0xFF);
		values[2]=(byte)(int)dataB;
		values[3]=(byte)(int)dataC;
	}
	public void setLatitudeType(int index)
	{
		Type=LatitudeType.IndexOf(index);
	}
	public void setLatitudeValue(float v)
	{
		Value=v;
	}
   public static enum LatitudeType
   {
     North(2, "北纬"), 
     South(1, "南纬");
 
     private int idx;
     private String name;
 
     private LatitudeType(int Index, String Name) { this.idx = Index;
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
           return "N";
         }
         return "S";
     }
 
     public static LatitudeType IndexOf(int Index) {
       switch (Index) {
       case 2:
         return North;
       }
       return South;
     }
   }
 }
