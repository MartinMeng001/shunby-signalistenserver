/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package communicate;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author Martin Meng
 */
public class Annuniator_status_trouble {
        private int troubleId=0;
        private String troubleInfo="";
        private Date troubleTime;

        public Date getTroubleTime() {
			return troubleTime;
		}

		public void setTroubleTime(Date troubleTime) {
			this.troubleTime = troubleTime;
		}

		public int getTroubleId() {
                return troubleId;
        }

        public void setTroubleId(int troubleId) {
                this.troubleId = troubleId;
        }

        public String getTroubleInfo() {
                return troubleInfo;
        }
        public String getTroubleInfoWithTime() {
                if(troubleTime==null)return "";
                return troubleInfo+"#"+troubleTime.toString();
        }
        public Map getTroubleInfoWithTimeStd(){
            Map m = new HashMap();
            //System.out.println("*************************************Get Trouble Info is**** "+ troubleInfo);
            m.put("info", this.troubleInfo);
            if(this.troubleInfo.equals("")==false){
            	//System.out.println("*************************************Get Trouble Info is**** "+ troubleInfo);
                SimpleDateFormat formatter=new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                m.put("time", formatter.format(troubleTime));
            }else{
                m.put("time", "");
            }
                                        
            return m;
        }

        public void setTroubleInfo(String troubleInfo1) {
        	if(troubleInfo1.equals("")) return;      	
            this.troubleInfo = troubleInfo1;
            //System.out.println("*************************************Trouble Info is**** "+ this.troubleInfo);
            //this.troubleTime=new Date();
        }
        public void setTroubleInfoWithTime(String troubleInfo1) {
        	if(troubleInfo1.equals("")) return;    
            this.troubleInfo = troubleInfo1;
            this.troubleTime=new Date();
            //System.out.println("*************************************Add Trouble Info is**** "+ this.troubleInfo);
        }
}
