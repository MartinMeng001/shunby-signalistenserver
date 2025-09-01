 package communicate.ownCommand;
 
 public class ownChannelDetectionConfigurationEntry extends ownCommandEntry
 {
   private int NorthChanelConfig;
   private int EastChanelConfig;
   private int SouthChanelConfig;
   private int WestChanelConfig;
 
   public ownChannelDetectionConfigurationEntry(byte[] deviceResultBuffer)
   {
     super(ownCommandBase.ownCommandType.IndexOf(deviceResultBuffer[0]), ownCommandBase.ownOperationObject.ChannelDetectionConfiguration, deviceResultBuffer);
   }
 
   public ownChannelDetectionConfigurationEntry()
   {
     this(new byte[] { (byte)ownCommandBase.ownCommandType.SetUpRequest.getIndex() });
   }
 
   public int getNorthChanelConfig()
   {
     return this.NorthChanelConfig;
   }
   public void setNorthChanelConfig(int _NorthChanelConfig) {
     this.NorthChanelConfig = _NorthChanelConfig;
   }
   public int getEastChanelConfig() {
     return this.EastChanelConfig;
   }
   public void setEastChanelConfig(int _EastChanelConfig) {
     this.EastChanelConfig = _EastChanelConfig;
   }
   public int getSouthChanelConfig() {
     return this.SouthChanelConfig;
   }
   public void setSouthChanelConfig(int _SouthChanelConfig) {
     this.SouthChanelConfig = _SouthChanelConfig;
   }
   public int getWestChanelConfig() {
     return this.WestChanelConfig;
   }
   public void setWestChanelConfig(int _WestChanelConfig) {
     this.WestChanelConfig = _WestChanelConfig;
   }
 
   public boolean getNorthChanel1() {
     return BitValue(this.NorthChanelConfig, 1);
   }
   public boolean getNorthChanel2() {
     return BitValue(this.NorthChanelConfig, 2);
   }
   public boolean getNorthChanel3() {
     return BitValue(this.NorthChanelConfig, 3);
   }
   public boolean getNorthChanel4() {
     return BitValue(this.NorthChanelConfig, 4);
   }
   public boolean getNorthChanel5() {
     return BitValue(this.NorthChanelConfig, 5);
   }
   public boolean getNorthChanel6() {
     return BitValue(this.NorthChanelConfig, 6);
   }
   public boolean getNorthChanel7() {
     return BitValue(this.NorthChanelConfig, 7);
   }
   public boolean getNorthChanel8() {
     return BitValue(this.NorthChanelConfig, 8);
   }
   public void setNorthChanel1(boolean flag) {
       if (flag)this.NorthChanelConfig = NorthChanelConfig | 0x01; 
       else this.NorthChanelConfig = NorthChanelConfig & 0xFE; 
   } 
   public void setNorthChanel2(boolean flag) {
   	 if (flag) this.NorthChanelConfig = NorthChanelConfig | 0x02;  
   	 else this.NorthChanelConfig = NorthChanelConfig & 0xFD;  
   } 
   public void setNorthChanel3(boolean flag) {
  	 	if (flag) this.NorthChanelConfig = NorthChanelConfig | 0x04; 
  	 	else this.NorthChanelConfig = NorthChanelConfig & 0xFB; 
   }  
   public void setNorthChanel4(boolean flag) {
  	 	if (flag)  this.NorthChanelConfig = NorthChanelConfig | 0x08; 
  	 	else this.NorthChanelConfig = NorthChanelConfig & 0xF7; 
   }  
   public void setNorthChanel5(boolean flag) {
  	 	if (flag) this.NorthChanelConfig = NorthChanelConfig | 0x10; 
  	 	else this.NorthChanelConfig = NorthChanelConfig & 0xEF; 
   } 
   public void setNorthChanel6(boolean flag) {
       if (flag) this.NorthChanelConfig = NorthChanelConfig | 0x20; 
       else this.NorthChanelConfig = NorthChanelConfig & 0xDF; 
   } 
   public void setNorthChanel7(boolean flag) {
       if (flag) this.NorthChanelConfig = NorthChanelConfig | 0x40; 
       else this.NorthChanelConfig = NorthChanelConfig & 0xBF; 
   } 
   public void setNorthChanel8(boolean flag) {
  	 if (flag) this.NorthChanelConfig = NorthChanelConfig | 0x80; 
  	else this.NorthChanelConfig = NorthChanelConfig & 0x7F; 
  }
 
   public boolean getEastChanel1() {
     return BitValue(this.EastChanelConfig, 1);
   }
   public boolean getEastChanel2() {
     return BitValue(this.EastChanelConfig, 2);
   }
   public boolean getEastChanel3() {
     return BitValue(this.EastChanelConfig, 3);
   }
   public boolean getEastChanel4() {
     return BitValue(this.EastChanelConfig, 4);
   }
   public boolean getEastChanel5() {
     return BitValue(this.EastChanelConfig, 5);
   }
   public boolean getEastChanel6() {
     return BitValue(this.EastChanelConfig, 6);
   }
   public boolean getEastChanel7() {
     return BitValue(this.EastChanelConfig, 7);
   }
   public boolean getEastChanel8() {
     return BitValue(this.EastChanelConfig, 8);
   }
   public void setEastChanel1(boolean flag) {
       if (flag) this.EastChanelConfig = EastChanelConfig | 0x01; 
       else this.EastChanelConfig = EastChanelConfig & 0xFE; 
   } 
   public void setEastChanel2(boolean flag) {
   	 if (flag) this.EastChanelConfig = EastChanelConfig | 0x02; 
   	 else this.EastChanelConfig = EastChanelConfig & 0xFD; 
   } 
   public void setEastChanel3(boolean flag) {
  	 	if (flag)this.EastChanelConfig = EastChanelConfig | 0x04; 
  	 	else this.EastChanelConfig = EastChanelConfig & 0xFB; 
   }  
   public void setEastChanel4(boolean flag) {
  	 	if (flag) this.EastChanelConfig = EastChanelConfig | 0x08; 
  	 	else this.EastChanelConfig = EastChanelConfig & 0xF7; 
   }  
   public void setEastChanel5(boolean flag) {
  	 	if (flag)this.EastChanelConfig = EastChanelConfig | 0x10; 
  	 	else this.EastChanelConfig = EastChanelConfig & 0xEF; 
   } 
   public void setEastChanel6(boolean flag) {
       if (flag)this.EastChanelConfig = EastChanelConfig | 0x20; 
       else this.EastChanelConfig = EastChanelConfig & 0xDF; 
   } 
   public void setEastChanel7(boolean flag) {
       if (flag)this.EastChanelConfig = EastChanelConfig | 0x40;
       else this.EastChanelConfig = EastChanelConfig & 0xBF; 
   } 
   public void setEastChanel8(boolean flag) {
   	 if (flag)this.EastChanelConfig = EastChanelConfig | 0x80; 
   	else this.EastChanelConfig = EastChanelConfig & 0x7F; 
   }
 
   public boolean getSouthChanel1() {
     return BitValue(this.SouthChanelConfig, 1);
   }
   public boolean getSouthChanel2() {
     return BitValue(this.SouthChanelConfig, 2);
   }
   public boolean getSouthChanel3() {
     return BitValue(this.SouthChanelConfig, 3);
   }
   public boolean getSouthChanel4() {
     return BitValue(this.SouthChanelConfig, 4);
   }
   public boolean getSouthChanel5() {
     return BitValue(this.SouthChanelConfig, 5);
   }
   public boolean getSouthChanel6() {
     return BitValue(this.SouthChanelConfig, 6);
   }
   public boolean getSouthChanel7() {
     return BitValue(this.SouthChanelConfig, 7);
   }
   public boolean getSouthChanel8() {
     return BitValue(this.SouthChanelConfig, 8);
   }
   public void setSouthChanel1(boolean flag) {
       if (flag) this.SouthChanelConfig = SouthChanelConfig | 0x01; 
       else this.SouthChanelConfig = SouthChanelConfig & 0xFE; 
   } 
   public void setSouthChanel2(boolean flag) {
   	 if (flag)this.SouthChanelConfig = SouthChanelConfig | 0x02;    
   	else this.SouthChanelConfig = SouthChanelConfig & 0xFD;
   } 
   public void setSouthChanel3(boolean flag) {
  	 	if (flag) this.SouthChanelConfig = SouthChanelConfig | 0x04; 
  	 	else this.SouthChanelConfig = SouthChanelConfig & 0xFB;
   }  
   public void setSouthChanel4(boolean flag) {
  	 	if (flag)  this.SouthChanelConfig = SouthChanelConfig | 0x08; 
  	 	else this.SouthChanelConfig = SouthChanelConfig & 0xF7;
   }  
   public void setSouthChanel5(boolean flag) {
  	 	if (flag)this.SouthChanelConfig = SouthChanelConfig | 0x10; 
  	 	else this.SouthChanelConfig = SouthChanelConfig & 0xEF;
   } 
   public void setSouthChanel6(boolean flag) {
       if (flag) this.SouthChanelConfig = SouthChanelConfig | 0x20; 
       else this.SouthChanelConfig = SouthChanelConfig & 0xDF;
   } 
   public void setSouthChanel7(boolean flag) {
       if (flag)this.SouthChanelConfig = SouthChanelConfig | 0x40; 
       else this.SouthChanelConfig = SouthChanelConfig & 0xBF;
   } 
   public void setSouthChanel8(boolean flag) {
   	 if (flag) this.SouthChanelConfig = SouthChanelConfig | 0x80; 
   	else this.SouthChanelConfig = SouthChanelConfig & 0x7F;
   }
 
   public boolean getWestChanel1() {
     return BitValue(this.WestChanelConfig, 1);
   }
   public boolean getWestChanel2() {
     return BitValue(this.WestChanelConfig, 2);
   }
   public boolean getWestChanel3() {
     return BitValue(this.WestChanelConfig, 3);
   }
   public boolean getWestChanel4() {
     return BitValue(this.WestChanelConfig, 4);
   }
   public boolean getWestChanel5() {
     return BitValue(this.WestChanelConfig, 5);
   }
   public boolean getWestChanel6() {
     return BitValue(this.WestChanelConfig, 6);
   }
   public boolean getWestChanel7() {
     return BitValue(this.WestChanelConfig, 7);
   }
   public boolean getWestChanel8() {
     return BitValue(this.WestChanelConfig, 8);
   }
   public void setWestChanel1(boolean flag) {
       if (flag)this.WestChanelConfig = WestChanelConfig | 0x01;
       else this.WestChanelConfig = WestChanelConfig & 0xFE;
   } 
   public void setWestChanel2(boolean flag) {
   	 if (flag) this.WestChanelConfig = WestChanelConfig | 0x02;
   	else this.WestChanelConfig = WestChanelConfig & 0xFD;
   } 
   public void setWestChanel3(boolean flag) {
  	 	if (flag) this.WestChanelConfig = WestChanelConfig | 0x04; 
  	 	else this.WestChanelConfig = WestChanelConfig & 0xFB;
   }  
   public void setWestChanel4(boolean flag) {
  	 	if (flag)this.WestChanelConfig = WestChanelConfig | 0x08; 
  	 	else this.WestChanelConfig = WestChanelConfig & 0xF7;
   }  
   public void setWestChanel5(boolean flag) {
  	 	if (flag)this.WestChanelConfig = WestChanelConfig | 0x10; 
  	 	else this.WestChanelConfig = WestChanelConfig & 0xEF;
   } 
   public void setWestChanel6(boolean flag) {
       if (flag) this.WestChanelConfig = WestChanelConfig | 0x20; 
       else this.WestChanelConfig = WestChanelConfig & 0xDF;
   } 
   public void setWestChanel7(boolean flag) {
       if (flag) this.WestChanelConfig = WestChanelConfig | 0x40; 
       else this.WestChanelConfig = WestChanelConfig & 0xBF;
   } 
   public void setWestChanel8(boolean flag) {
   	 if (flag)this.WestChanelConfig = WestChanelConfig | 0x80; 
   	else this.WestChanelConfig = WestChanelConfig & 0x7F;
   }
 
   public String getErrorMessage()
   {
     if (this.objType == ownCommandBase.ownCommandType.InquireErrorAnswer)
     {
       switch (this.devBuffer[2]) {
       case 0:
         return "";
       case 1:
         return "消息长度错误。";
       }return "未知错误。";
     }
 
     return "";
   }
 }
