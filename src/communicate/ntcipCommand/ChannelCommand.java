package communicate.ntcipCommand;
import java.util.Vector;


import org.snmp4j.PDU;
import org.snmp4j.event.ResponseEvent;
import org.snmp4j.smi.Integer32;
import org.snmp4j.smi.OID;
import org.snmp4j.smi.VariableBinding;


public class ChannelCommand {
	
	public int maxChannels;
	public byte[] channelControlSource,channelControlType,channelFlash,channelDim;
	
	public OID maxChannelsOID;
	public OID channelControlSourceOID,channelControlTypeOID,channelFlashOID,channelDimOID; 
	
	public ChannelCommand()
	{
		init();
	}
	
	public void init()
	{
		maxChannels = 32;
		channelControlSource = new byte[maxChannels];
		channelControlType = new byte[maxChannels];
		channelFlash = new byte[maxChannels];
		channelDim = new byte[maxChannels];
		
		maxChannelsOID =  new OID("1.3.6.1.4.1.1206.4.2.1.8.1.0");
		channelControlSourceOID =  new OID("1.3.6.1.4.1.1206.4.2.1.8.2.1.2");
		channelControlTypeOID =  new OID("1.3.6.1.4.1.1206.4.2.1.8.2.1.3");
		channelFlashOID =  new OID("1.3.6.1.4.1.1206.4.2.1.8.2.1.4");
		channelDimOID =  new OID("1.3.6.1.4.1.1206.4.2.1.8.2.1.5");
	}
	
	public int findVehChannelForPhase(int n_ph_no) {
		int i;

		for (i = 0; i < maxChannels; i++)
			if (channelControlSource[i] == n_ph_no && channelControlType[i] == 2)
				return i + 1;
		return 0;
	}
	
	public int findPedChannelForPhase(int n_ph_no) {
		int i;
		for (i = 0; i < maxChannels; i++)
			if (channelControlSource[i] == n_ph_no && channelControlType[i] == 3)
				return i + 1;
		return 0;
	}

	public int findBikeChannelForPhase(int n_ph_no) {
		int i;
		for (i = 0; i < maxChannels; i++)
			if (channelControlSource[i] == n_ph_no && channelControlType[i] == 1)
				return i + 1;
		return 0;
	}
	
	public int getMaxChannels()
	{
		OID t_oid = maxChannelsOID;
		try {
			VariableBinding tmp = NtcipComm.core.getValue(t_oid, NtcipComm.controller);
			int res = tmp.getVariable().toInt();
			maxChannels = res;
			return res;
		} catch (Exception ex){
			System.out.println("Error in getMaxChannels:"+ex.getMessage());
			return -1;
		}
	}
	
	public boolean getChannelTableParams(int ch_idx)
	{
		PDU pdu = new PDU();
		OID t_oid;
		
		t_oid = (OID)channelControlSourceOID.clone();
		t_oid.append(ch_idx);
		pdu.add(new VariableBinding(t_oid));
		t_oid = (OID)channelControlTypeOID.clone();
		t_oid.append(ch_idx);
		pdu.add(new VariableBinding(t_oid));
		t_oid = (OID)channelFlashOID.clone();
		t_oid.append(ch_idx);
		pdu.add(new VariableBinding(t_oid));
		t_oid = (OID)channelDimOID.clone();
		t_oid.append(ch_idx);
		pdu.add(new VariableBinding(t_oid));
				
		pdu.setType(PDU.GET);
		ResponseEvent ret = NtcipComm.core.sendPDUS(pdu, NtcipComm.controller.getIP(),NtcipComm.controller.getPort());
		
		if ( ret != null && ret.getResponse() != null )
		{
			Vector<VariableBinding> bindings = (Vector<VariableBinding>) ret.getResponse().getVariableBindings();
			if ( bindings.size() != 4)
			{
				System.out.println("Get channel table params, return size error, size="+bindings.size());
				return false;
				//return bindings.elementAt(0);
			}else
			{
				channelControlSource[ch_idx-1]= (byte)bindings.elementAt(0).getVariable().toInt();
				channelControlType[ch_idx-1]= (byte)bindings.elementAt(1).getVariable().toInt();
				channelFlash[ch_idx-1]= (byte)bindings.elementAt(2).getVariable().toInt();
				channelDim[ch_idx-1]= (byte)bindings.elementAt(3).getVariable().toInt();
			}
		}
		
		return true;
	}
	
	
	public boolean setChannelTableParams(int ch_idx)
	{
		PDU pdu = new PDU();
		OID t_oid;
		
		t_oid = (OID)channelControlSourceOID.clone();
		t_oid.append(ch_idx);
		pdu.add(new VariableBinding(t_oid,new Integer32(channelControlSource[ch_idx-1])));
		t_oid = (OID)channelControlTypeOID.clone();
		t_oid.append(ch_idx);
		pdu.add(new VariableBinding(t_oid,new Integer32(channelControlType[ch_idx-1])));
		t_oid = (OID)channelFlashOID.clone();
		t_oid.append(ch_idx);
		pdu.add(new VariableBinding(t_oid,new Integer32(channelFlash[ch_idx-1])));
		t_oid = (OID)channelDimOID.clone();
		t_oid.append(ch_idx);
		pdu.add(new VariableBinding(t_oid,new Integer32(channelDim[ch_idx-1])));
				
		pdu.setType(PDU.SET);
		ResponseEvent ret = NtcipComm.core.sendPDUS(pdu, NtcipComm.controller.getIP(),NtcipComm.controller.getPort());

		return true;
	}
	
	public void testGet()
	{
		getMaxChannels();
		int i;
		for (i=0;i<maxChannels;i++)
			getChannelTableParams(i+1);
	}
	
	public void testSet()
	{
		getMaxChannels();
		int i;
		for (i=0;i<maxChannels;i++)
			setChannelTableParams(i+1);
	}
	

}
