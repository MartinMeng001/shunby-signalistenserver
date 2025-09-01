/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package communicate.sbCommand;

import java.util.Vector;

import com.alibaba.fastjson.JSONObject;

/**
 *
 * @author Wanghb
 */
public class sbSchemeListEntry extends sbCommandEntry {

    public sbSchemeListEntry(sbCommandBase.sbOperationObject Command, byte[] deviceResultBuffer) {
        super(Command, deviceResultBuffer);
    }

    public sbSchemeListEntry() {
        this(sbCommandBase.sbOperationObject.SetSpecifiedSchemeList, null);
    }
    public Vector<sbSchemeEntry> SchemeListEntry = new Vector<sbSchemeEntry>();
    //public JSONObject param = new JSONObject();
    protected boolean checkSchemeListValid() {
    	if(SchemeListEntry==null) return false;
    	boolean ret = true;

    	int size = SchemeListEntry.size();
    	for(int i=0;i<size;i++)
    	{
    		//System.out.println("PhaseCount = "+SchemeListEntry.get(i).getPhaseCount()+" and size = "+size);
    		if(SchemeListEntry.get(i).getPhaseCount()!=size) {
    			System.out.println("***************==============Begin==============********************************");
    			System.out.println("PhaseCount = "+SchemeListEntry.get(i).getPhaseCount()+" and size = "+size);
    			System.out.println("GreenTimeLeft = "+SchemeListEntry.get(i).getGreenTimeLeft());
    			System.out.println("***************==============End==============********************************");
    			ret=false;
    			break;
    		}
    	}
    	return ret;
    }
    
    public int getGreentimeAll() {
    	int ret = 0;
    	for(int i=0;i<SchemeListEntry.size();i++)
    	{
    		ret+=SchemeListEntry.get(i).getGreentimeAll();
    	}
    	return ret;
    }
    
    public String GetGreenTimeArray()
    {
    	if(SchemeListEntry==null) return "";
    	String data="[";
    	for(int i=0;i<SchemeListEntry.size();i++)
    	{
    		if(i==0)data+=String.valueOf(SchemeListEntry.get(i).getGreenTime());
    		else data+=(","+String.valueOf(SchemeListEntry.get(i).getGreenTime()));
    	}
    	data+="]";
    	return data;
    }
    public String GetGreenFlashTimeArray()
    {
    	if(SchemeListEntry==null) return "";
    	String data="[";
    	for(int i=0;i<SchemeListEntry.size();i++)
    	{
    		if(i==0)data+=String.valueOf(SchemeListEntry.get(i).getGreenFlash());
    		else data+=(","+String.valueOf(SchemeListEntry.get(i).getGreenFlash()));
    	}
    	data+="]";
    	return data;
    }
    public String GetYellowTimeArray()
    {
    	if(SchemeListEntry==null) return "";
    	String data="[";
    	for(int i=0;i<SchemeListEntry.size();i++)
    	{
    		if(i==0)data+=String.valueOf(SchemeListEntry.get(i).getYellowTime());
    		else data+=(","+String.valueOf(SchemeListEntry.get(i).getYellowTime()));
    	}
    	data+="]";
    	return data;
    }
    public String GetYellowFlashTimeArray()
    {
    	if(SchemeListEntry==null) return "";
    	String data="[";
    	for(int i=0;i<SchemeListEntry.size();i++)
    	{
    		if(i==0)data+=String.valueOf(SchemeListEntry.get(i).getYellowFlash());
    		else data+=(","+String.valueOf(SchemeListEntry.get(i).getYellowFlash()));
    	}
    	data+="]";
    	return data;
    }
    public String GetLightArray()
    {
    	if(SchemeListEntry==null) return "";
    	String data="[";
    	for(int i=0;i<SchemeListEntry.size();i++)
    	{
    		if(i==0)data+=("\""+String.valueOf(SchemeListEntry.get(i).getLightSetting())+"\"");
    		else data+=(",\""+String.valueOf(SchemeListEntry.get(i).getLightSetting())+"\"");
    	}
    	data+="]";
    	return data;
    }

    @Override
    public boolean getSucceed() {
        if (objOperationObject == sbCommandBase.sbOperationObject.SetSpecifiedSchemeList) {
            if ((devBuffer != null) && ((devBuffer[4] & 0xFF) == 0xC2) && ((devBuffer[3] & 0xFF) == objOperationObject.getIndex())) {
            	return checkSchemeListValid();
            }
            return false;
        } else {
            return (devBuffer != null);
        }
    }
}
