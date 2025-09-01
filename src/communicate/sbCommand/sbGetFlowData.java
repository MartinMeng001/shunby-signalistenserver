/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package communicate.sbCommand;

import communicate.smpCommunicate.sbSignal;

/**
 *
 * @author Martin Meng <your.name at your.org>
 */
public class sbGetFlowData extends sbCommandBase {
        
        public sbGetFlowData() {
                super(sbCommandBase.sbOperationObject.QueryFlow);
        }
        private String signalIp;
        public void setSignalIp(String ip){signalIp=ip;}
        @Override
        protected sbGetFlowEntry BuildResult(byte[] receivePacket) throws Exception {
                try{
                        if(receivePacket==null)return null;
                        sbGetFlowEntry ret = new sbGetFlowEntry(sbOperationObject.QueryFlow, receivePacket);

                        if ((receivePacket[3] & 0xFF) == 0xF1) {
                                if(receivePacket.length<36) {
                                    //System.out.println("=========saveDetectionData analysis data enter ");
                                    int startbyte = 3;  //3
                                    int EastLeftFlow = ConvertOne((char)receivePacket[startbyte + 1]);
                                    ret.setFlowForEastLeft(EastLeftFlow);
                                    int EastGoFlow = ConvertOne((char)receivePacket[startbyte + 2]);
                                    ret.setFlowForEastGo(EastGoFlow);
                                    int EastRightFlow = ConvertOne((char)receivePacket[startbyte + 3]);
                                    ret.setFlowForEastRight(EastRightFlow);

                                     int WestLeftFlow = ConvertOne((char)receivePacket[startbyte + 4]);
                                    ret.setFlowForWestLeft(WestLeftFlow);
                                    int WestGoFlow = ConvertOne((char)receivePacket[startbyte + 5]);
                                    ret.setFlowForWestGo(WestGoFlow);
                                    int WestRightFlow = ConvertOne((char)receivePacket[startbyte + 6]);
                                    ret.setFlowForWestRight(WestRightFlow);

                                     int SouthLeftFlow = ConvertOne((char)receivePacket[startbyte + 7]);
                                    ret.setFlowForSouthLeft(SouthLeftFlow);
                                    int SouthGoFlow = ConvertOne((char)receivePacket[startbyte + 8]);
                                    ret.setFlowForSouthGo(SouthGoFlow);
                                    int SouthRightFlow = ConvertOne((char)receivePacket[startbyte + 9]);
                                    ret.setFlowForSouthRight(SouthRightFlow);

                                     int NorthLeftFlow = ConvertOne((char)receivePacket[startbyte + 10]);
                                    ret.setFlowForNorthLeft(NorthLeftFlow);
                                    int NorthGoFlow = ConvertOne((char)receivePacket[startbyte + 11]);
                                    ret.setFlowForNorthGo(NorthGoFlow);
                                    int NorthRightFlow = ConvertOne((char)receivePacket[startbyte + 12]);
                                    ret.setFlowForNorthRight(NorthRightFlow);//System.out.println("=========saveDetectionData analysis data enter 12");

                                    int year =2000+(getFourByte(receivePacket[startbyte + 13],1)*10+getFourByte(receivePacket[startbyte + 13],0));
                                    int month =getFourByte(receivePacket[startbyte + 14],1)*10+getFourByte(receivePacket[startbyte + 14],0);
                                    int day =getFourByte(receivePacket[startbyte + 15],1)*10+getFourByte(receivePacket[startbyte + 15],0);
                                    int hour =getFourByte(receivePacket[startbyte + 16],1)*10+getFourByte(receivePacket[startbyte + 16],0);
                                    int minute =getFourByte(receivePacket[startbyte + 17],1)*10+getFourByte(receivePacket[startbyte + 17],0);
                                    int second =getFourByte(receivePacket[startbyte + 18],1)*10+getFourByte(receivePacket[startbyte + 18],0);
                                    ret.setTimeForLastUpdating(year, month, day, hour, minute, second);
                                } // 原始的F1格式
                                else{
                                     if(receivePacket.length<45) {
                                             return null;
                                     }
                                        //System.out.println("=========saveDetectionData analysis data enter ");
                                    int startbyte = 3;  //3
                                    int EastLeftFlow = ConvertOne((char)receivePacket[startbyte + 1])*100
                                            +ConvertOne((char)receivePacket[startbyte + 2])*10
                                            +ConvertOne((char)receivePacket[startbyte + 3]);
                                    ret.setFlowForEastLeft(EastLeftFlow);
                                    int EastGoFlow = ConvertOne((char)receivePacket[startbyte + 4])*100
                                            +ConvertOne((char)receivePacket[startbyte + 5])*10
                                            +ConvertOne((char)receivePacket[startbyte + 6]);
                                    ret.setFlowForEastGo(EastGoFlow);
                                    int EastRightFlow = ConvertOne((char)receivePacket[startbyte + 7])*100
                                            +ConvertOne((char)receivePacket[startbyte + 8])*10
                                            +ConvertOne((char)receivePacket[startbyte + 9])*1;
                                    ret.setFlowForEastRight(EastRightFlow);

                                     int WestLeftFlow = ConvertOne((char)receivePacket[startbyte + 10])*100
                                            +ConvertOne((char)receivePacket[startbyte + 11])*10
                                            +ConvertOne((char)receivePacket[startbyte + 12])*1;
                                    ret.setFlowForWestLeft(WestLeftFlow);
                                    int WestGoFlow = ConvertOne((char)receivePacket[startbyte + 13])*100
                                            +ConvertOne((char)receivePacket[startbyte + 14])*10
                                            +ConvertOne((char)receivePacket[startbyte + 15])*1;
                                    ret.setFlowForWestGo(WestGoFlow);
                                    int WestRightFlow = ConvertOne((char)receivePacket[startbyte + 16])*100
                                            +ConvertOne((char)receivePacket[startbyte + 17])*10
                                            +ConvertOne((char)receivePacket[startbyte + 18])*1;
                                    ret.setFlowForWestRight(WestRightFlow);

                                     int SouthLeftFlow = ConvertOne((char)receivePacket[startbyte + 19])*100
                                            +ConvertOne((char)receivePacket[startbyte + 20])*10
                                            +ConvertOne((char)receivePacket[startbyte + 21])*1;
                                    ret.setFlowForSouthLeft(SouthLeftFlow);
                                    int SouthGoFlow = ConvertOne((char)receivePacket[startbyte + 22])*100
                                            +ConvertOne((char)receivePacket[startbyte + 23])*10
                                            +ConvertOne((char)receivePacket[startbyte + 24])*1;
                                    ret.setFlowForSouthGo(SouthGoFlow);
                                    int SouthRightFlow = ConvertOne((char)receivePacket[startbyte + 25])*100
                                            +ConvertOne((char)receivePacket[startbyte + 26])*10
                                            +ConvertOne((char)receivePacket[startbyte + 27])*1;
                                    ret.setFlowForSouthRight(SouthRightFlow);

                                     int NorthLeftFlow = ConvertOne((char)receivePacket[startbyte + 28])*100
                                            +ConvertOne((char)receivePacket[startbyte + 29])*10
                                            +ConvertOne((char)receivePacket[startbyte + 30])*1;
                                    ret.setFlowForNorthLeft(NorthLeftFlow);
                                    int NorthGoFlow = ConvertOne((char)receivePacket[startbyte + 31])*100
                                            +ConvertOne((char)receivePacket[startbyte + 32])*10
                                            +ConvertOne((char)receivePacket[startbyte + 33])*1;
                                    ret.setFlowForNorthGo(NorthGoFlow);
                                    int NorthRightFlow = ConvertOne((char)receivePacket[startbyte + 34])*100
                                            +ConvertOne((char)receivePacket[startbyte + 35])*10
                                            +ConvertOne((char)receivePacket[startbyte + 36])*1;
                                    ret.setFlowForNorthRight(NorthRightFlow);//System.out.println("=========saveDetectionData analysis data enter 12");

                                    int year =2000+(getFourByte(receivePacket[startbyte + 37],1)*10+getFourByte(receivePacket[startbyte + 37],0));
                                    int month =getFourByte(receivePacket[startbyte + 38],1)*10+getFourByte(receivePacket[startbyte + 38],0);
                                    int day =getFourByte(receivePacket[startbyte + 39],1)*10+getFourByte(receivePacket[startbyte + 39],0);
                                    int hour =getFourByte(receivePacket[startbyte + 40],1)*10+getFourByte(receivePacket[startbyte + 40],0);
                                    int minute =getFourByte(receivePacket[startbyte + 41],1)*10+getFourByte(receivePacket[startbyte + 41],0);
                                    int second =getFourByte(receivePacket[startbyte + 42],1)*10+getFourByte(receivePacket[startbyte + 42],0);
                                    ret.setTimeForLastUpdating(year, month, day, hour, minute, second);
                                }
                            //((sbFlowAutoUploadEntry) param).setCurrentPhase(retBuffer[startbyte + 26] & 0xFF);
                            //((sbFlowAutoUploadEntry) param).setPhaseSum(retBuffer[startbyte + 27] & 0xFF);
                            //System.out.println("=========saveDetectionData to "+signalIp);
                            ret.saveDetectionData(signalIp);
                        }
                        return ret;
                } catch(Exception e){
                        System.out.println("sbGetFlowEntry BuildResult"+e.toString());
                }
                return null;
        }
        @Override
        public sbGetFlowEntry getValue(sbSignal signal) throws Exception {
                return (sbGetFlowEntry) super.getValue(signal);
        } 
}
