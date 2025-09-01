/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package communicate.sbCommand;

import com.smp.common.MyApplicationContextUtil;
import com.smp.sysSet.domain.Detectiondata;
import com.smp.sysSet.domain.Signal;
import com.smp.sysSet.serviceImpl.CommonService;
import communicate.ownCommand.ownDetectionDataUploadEntry;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import org.springframework.context.ApplicationContext;

/**
 *
 * @author Martin Meng <your.name at your.org>
 */
public class sbGetFlowEntry extends sbCommandEntry{
        
        public sbGetFlowEntry(sbCommandBase.sbOperationObject OperationObject, byte[] deviceResultBuffer) {
                super(OperationObject, deviceResultBuffer);
        }
        private static ApplicationContext context = MyApplicationContextUtil.getContext();
        private static CommonService _CommonService = (CommonService) context.getBean("CommonService");
        private int flowForEastLeft=0;
        private int flowForEastGo=0;
        private int flowForEastRight=0;
        
        private int flowForWestLeft=0;
        private int flowForWestGo=0;
        private int flowForWestRight=0;
        
        private int flowForSouthLeft=0;
        private int flowForSouthGo=0;
        private int flowForSouthRight=0;
        
        private int flowForNorthLeft=0;
        private int flowForNorthGo=0;
        private int flowForNorthRight=0;
        private String signalIP="";
        
        private Date lastUpdatingTime;
        public void setFlowForEastLeft(int flow){this.flowForEastLeft=flow;}
        public int getFlowForEastLeft(){return this.flowForEastLeft;}        // for testing
        public void setFlowForEastGo(int flow){this.flowForEastGo=flow;}
        public int getFlowForEastGo(){return this.flowForEastGo;}
        public void setFlowForEastRight(int flow){this.flowForEastRight=flow;}
        public int getFlowForEastRight(){return this.flowForEastRight;}
        public void setFlowForWestLeft(int flow){this.flowForWestLeft=flow;}
        public int getFlowForWestLeft(){return this.flowForWestLeft;}
        public void setFlowForWestGo(int flow){this.flowForWestGo=flow;}
        public int getFlowForWestGo(){return this.flowForWestGo;}
        public void setFlowForWestRight(int flow){this.flowForWestRight=flow;}
        public int getFlowForWestRight(){return this.flowForWestRight;}
        public void setFlowForSouthLeft(int flow){this.flowForSouthLeft=flow;}
        public int getFlowForSouthLeft(){return this.flowForSouthLeft;}
        public void setFlowForSouthGo(int flow){this.flowForSouthGo=flow;}
        public int getFlowForSouthGo(){return this.flowForSouthGo;}
        public void setFlowForSouthRight(int flow){this.flowForSouthRight=flow;}
        public int getFlowForSouthRight(){return this.flowForSouthRight;}
        public void setFlowForNorthLeft(int flow){this.flowForNorthLeft=flow;}
        public int getFlowForNorthLeft(){return this.flowForNorthLeft;}
        public void setFlowForNorthGo(int flow){this.flowForNorthGo=flow;}
        public int getFlowForNorthGo(){return this.flowForNorthGo;}
        public void setFlowForNorthRight(int flow){this.flowForNorthRight=flow;}
        public int getFlowForNorthRight(){return this.flowForNorthRight;}
        public void setIPForSignal(String ip){this.signalIP=ip;}
        public void setTimeForLastUpdating(Date lastUpdate){this.lastUpdatingTime=lastUpdate;}
        public long getTimeForLastUpdating(){return this.lastUpdatingTime.getTime()/1000;}
        public int getFlowNumber(int direction, int channel){
                if(direction==1){       // north
                        if(channel==1) return 1;        // north left
                        if(channel==2) return 2;        // north go
                        if(channel==3) return 3;        // north right
                } else if(direction == 4) { // east
                        if(channel==1) return 4;        // east left
                        if(channel==2) return 5;        // east go
                        if(channel==3) return 6;        // east right
                } else if(direction == 7) {     // south
                        if(channel==1) return 7;        // south left
                        if(channel==2) return 8;        // south go
                        if(channel==3) return 9;        // south right
                } else if(direction == 10) {    // west
                        if(channel==1) return 10;       // west left
                        if(channel==2) return 11;       // west go
                        if(channel==3) return 12;       // west right
                }
                return 0;
        }
        public Detectiondata getData4Signal(int flow, int channel, int direction, String ip){
                if(flow==0) return null;
                Signal s=new Signal();
                Detectiondata e = new Detectiondata();
                s.setIp(ip);
                e.setSignal(s);
                e.setDetectno(this.getFlowNumber(direction, channel));
                e.setSecond((int)(this.lastUpdatingTime.getTime()/1000));
                e.setFlow(flow);
                e.setSpeed((short)0);
                e.setVehicletimespan((short)0);
                e.setVehiclelength((short)0);
                e.setBigvehicle((short)0);
                e.setDensity((short)0);
                e.setMiddlevehicle((short)0);
                e.setSmallvehicle((short)0);
                e.setOccupancy((short)0);           
                return e;
        }
        public void saveDetectionData(String ip) throws Exception{
                List<Detectiondata> needUpdate = new LinkedList<Detectiondata>();
                //Detectiondata e = new Detectiondata();
                if(this.getData4Signal(this.flowForEastLeft, 1, 4, ip)!=null){
                        needUpdate.add(this.getData4Signal(this.flowForEastLeft, 1, 4, ip));
                }
                if(this.getData4Signal(this.flowForEastGo, 2, 4, ip)!=null){
                        needUpdate.add(this.getData4Signal(this.flowForEastGo, 2, 4, ip));
                }
                if(this.getData4Signal(this.flowForEastRight, 3, 4, ip)!=null){
                        needUpdate.add(this.getData4Signal(this.flowForEastRight, 3, 4, ip));
                }
                if(this.getData4Signal(this.flowForWestLeft, 1, 10, ip)!=null){
                        needUpdate.add(this.getData4Signal(this.flowForWestLeft, 1, 10, ip));
                }
                if(this.getData4Signal(this.flowForWestGo, 2, 10, ip)!=null){
                        needUpdate.add(this.getData4Signal(this.flowForWestGo, 2, 10, ip));
                }
                if(this.getData4Signal(this.flowForWestRight, 3, 10, ip)!=null){
                        needUpdate.add(this.getData4Signal(this.flowForWestRight, 3, 10, ip));
                }
                if(this.getData4Signal(this.flowForSouthLeft, 1, 7, ip)!=null){
                        needUpdate.add(this.getData4Signal(this.flowForSouthLeft, 1, 7, ip));
                }
                if(this.getData4Signal(this.flowForSouthGo, 2, 7, ip)!=null){
                        needUpdate.add(this.getData4Signal(this.flowForSouthGo, 2, 7, ip));
                }
                if(this.getData4Signal(this.flowForSouthRight, 3, 7, ip)!=null){
                        needUpdate.add(this.getData4Signal(this.flowForSouthRight, 3, 7, ip));
                }
                if(this.getData4Signal(this.flowForNorthLeft, 1, 1, ip)!=null){
                        needUpdate.add(this.getData4Signal(this.flowForNorthLeft, 1, 1, ip));
                }
                if(this.getData4Signal(this.flowForNorthGo, 2, 1, ip)!=null){
                        needUpdate.add(this.getData4Signal(this.flowForNorthGo, 2, 1, ip));
                }
                if(this.getData4Signal(this.flowForNorthRight, 3, 1, ip)!=null){
                        needUpdate.add(this.getData4Signal(this.flowForNorthRight, 3, 1, ip));
                }
                //System.out.println("=========saveDetectionData 1 ");
                if ( ( needUpdate != null ) && ( needUpdate.size() > 0 ) )
                {
                        System.out.println("=========saveDetectionData 2 ip="+ip);
                        for ( int i = 0; i < needUpdate.size(); i++){
                                try {
                                        _CommonService.getCommonDAO().UpdateDetectionData(ip,  
                                                needUpdate.get(i).getSecond(),
                                                Double.valueOf(needUpdate.get(i).getSpeed()),
                                                Double.valueOf(needUpdate.get(i).getFlow()),
                                                Double.valueOf(needUpdate.get(i).getOccupancy()),
                                                Double.valueOf(needUpdate.get(i).getDensity()),
                                                Double.valueOf(needUpdate.get(i).getVehiclelength()),
                                                Double.valueOf(needUpdate.get(i).getVehicletimespan()),
                                                Double.valueOf(needUpdate.get(i).getBigvehicle()),
                                                Double.valueOf(needUpdate.get(i).getMiddlevehicle()),
                                                Double.valueOf(needUpdate.get(i).getSmallvehicle()),
                                                needUpdate.get(i).getDetectno(),
                                                null,
                                                0);
                                } catch (Exception e1) {
                                        System.out.println(e1.toString());
                                }
                        }
                }
        }
        public void setTimeForLastUpdating(int year, int month, int day, int hour, int minute, int second){
                String timefmt=String.format("%04d-%02d-%02d %02d:%02d:%02d", year, month, day, hour, minute, second);
                //
                SimpleDateFormat formatter=new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                ParsePosition pos=new ParsePosition(0);
                lastUpdatingTime = formatter.parse(timefmt, pos);
        }
}
