 package communicate.ownCommand;
 
 public class ownProportion
 {
   public int First;
   public int Last;
 
   public ownProportion()
   {
   }
 
   public ownProportion(byte[] Value)
   {
     if (Value.length >= 2) {
       this.First = Value[0];
       this.Last = Value[1];
     }
   }
 
   public float getValue()
   {
     return this.First / this.Last;
   }
 }
