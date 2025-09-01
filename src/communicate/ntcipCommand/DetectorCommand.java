package communicate.ntcipCommand;
import java.util.Vector;

import org.snmp4j.PDU;
import org.snmp4j.event.ResponseEvent;
import org.snmp4j.smi.Integer32;
import org.snmp4j.smi.OID;
import org.snmp4j.smi.VariableBinding;


public class DetectorCommand {

	public int maxVehicleDetectors;
	public byte[] vehicleDetectorOptions,vehicleDetectorCallPhase,
		vehicleDetectorSwitchPhase,vehicleDetectorDelay,vehicleDetectorExtend,
		vehicleDetectorQueueLimit,vehicleDetectorNoActivity,vehicleDetectorMaxPresence,
		vehicleDetectorErraticCounts,vehicleDetectorFailTime,vehicleDetectorAlarms,
		vehicleDetectorReportedAlarms,vehicleDetectorReset;
	
	private OID maxVehicleDetectorsOID;
	private OID vehicleDetectorOptionsOID,vehicleDetectorCallPhaseOID,
		vehicleDetectorSwitchPhaseOID,vehicleDetectorDelayOID,vehicleDetectorExtendOID,
		vehicleDetectorQueueLimitOID,vehicleDetectorNoActivityOID,vehicleDetectorMaxPresenceOID,
		vehicleDetectorErraticCountsOID,vehicleDetectorFailTimeOID,vehicleDetectorAlarmsOID,
		vehicleDetectorReportedAlarmsOID,vehicleDetectorResetOID;
	
	public int maxVehicleDetectorStatusGroups;
	public byte[] vehicleDetectorStatusGroupActive,vehicleDetectorStatusGroupAlarms;
	
	public OID maxVehicleDetectorStatusGroupsOID;
	public OID vehicleDetectorStatusGroupActiveOID,vehicleDetectorStatusGroupAlarmsOID;
	
	public int maxPedestrianDetectors;
	public byte[] pedestrianDetectorCallPhase,pedestrianDetectorNoActivity,
		pedestrianDetectorMaxPresence,pedestrianDetectorErraticCounts,
		pedestrianDetectorAlarms;
	
	public OID maxPedestrianDetectorsOID;
	public OID pedestrianDetectorCallPhaseOID,pedestrianDetectorNoActivityOID,
		pedestrianDetectorMaxPresenceOID,pedestrianDetectorErraticCountsOID,
		pedestrianDetectorAlarmsOID;
	
	public DetectorCommand()
	{
		init();
	}
	
	public void init()
	{
		maxVehicleDetectors=32;
		vehicleDetectorOptions = new byte[maxVehicleDetectors];
		vehicleDetectorCallPhase = new byte[maxVehicleDetectors];
		vehicleDetectorSwitchPhase = new byte[maxVehicleDetectors];
		vehicleDetectorDelay = new byte[maxVehicleDetectors];
		vehicleDetectorExtend = new byte[maxVehicleDetectors];
		vehicleDetectorQueueLimit = new byte[maxVehicleDetectors];
		vehicleDetectorNoActivity = new byte[maxVehicleDetectors];
		vehicleDetectorMaxPresence = new byte[maxVehicleDetectors];
		vehicleDetectorErraticCounts = new byte[maxVehicleDetectors];
		vehicleDetectorFailTime = new byte[maxVehicleDetectors];
		vehicleDetectorAlarms = new byte[maxVehicleDetectors];
		vehicleDetectorReportedAlarms = new byte[maxVehicleDetectors];
		vehicleDetectorReset = new byte[maxVehicleDetectors];
		
		maxVehicleDetectorsOID = new OID("1.3.6.1.4.1.1206.4.2.1.2.1.0");
		vehicleDetectorOptionsOID = new OID("1.3.6.1.4.1.1206.4.2.1.2.2.1.2");
		vehicleDetectorCallPhaseOID = new OID("1.3.6.1.4.1.1206.4.2.1.2.2.1.4");
		vehicleDetectorSwitchPhaseOID = new OID("1.3.6.1.4.1.1206.4.2.1.2.2.1.5");
		vehicleDetectorDelayOID = new OID("1.3.6.1.4.1.1206.4.2.1.2.2.1.6");
		vehicleDetectorExtendOID = new OID("1.3.6.1.4.1.1206.4.2.1.2.2.1.7");
		vehicleDetectorQueueLimitOID = new OID("1.3.6.1.4.1.1206.4.2.1.2.2.1.8");
		vehicleDetectorNoActivityOID = new OID("1.3.6.1.4.1.1206.4.2.1.2.2.1.9");
		vehicleDetectorMaxPresenceOID = new OID("1.3.6.1.4.1.1206.4.2.1.2.2.1.10");
		vehicleDetectorErraticCountsOID = new OID("1.3.6.1.4.1.1206.4.2.1.2.2.1.11");
		vehicleDetectorFailTimeOID = new OID("1.3.6.1.4.1.1206.4.2.1.2.2.1.12");
		vehicleDetectorAlarmsOID = new OID("1.3.6.1.4.1.1206.4.2.1.2.2.1.13");
		vehicleDetectorReportedAlarmsOID = new OID("1.3.6.1.4.1.1206.4.2.1.2.2.1.14");
		vehicleDetectorResetOID = new OID("1.3.6.1.4.1.1206.4.2.1.2.2.1.15");
		
		maxVehicleDetectorStatusGroups = 4;
		vehicleDetectorStatusGroupActive = new byte[maxVehicleDetectorStatusGroups];
		vehicleDetectorStatusGroupAlarms = new byte[maxVehicleDetectorStatusGroups];
		
		maxVehicleDetectorStatusGroupsOID = new OID("1.3.6.1.4.1.1206.4.2.1.2.3.0");
		vehicleDetectorStatusGroupActiveOID = new OID("1.3.6.1.4.1.1206.4.2.1.2.4.1.2");
		vehicleDetectorStatusGroupAlarmsOID = new OID("1.3.6.1.4.1.1206.4.2.1.2.4.1.3"); 
		
		maxPedestrianDetectors = 8;
		pedestrianDetectorCallPhase = new byte[maxPedestrianDetectors];
		pedestrianDetectorNoActivity = new byte[maxPedestrianDetectors];
		pedestrianDetectorMaxPresence = new byte[maxPedestrianDetectors];
		pedestrianDetectorErraticCounts = new byte[maxPedestrianDetectors];
		pedestrianDetectorAlarms = new byte[maxPedestrianDetectors];
		
		maxPedestrianDetectorsOID = new OID("1.3.6.1.4.1.1206.4.2.1.2.6.0");
		pedestrianDetectorCallPhaseOID = new OID("1.3.6.1.4.1.1206.4.2.1.2.7.1.2");
		pedestrianDetectorNoActivityOID = new OID("1.3.6.1.4.1.1206.4.2.1.2.7.1.3");
		pedestrianDetectorMaxPresenceOID = new OID("1.3.6.1.4.1.1206.4.2.1.2.7.1.4");
		pedestrianDetectorErraticCountsOID = new OID("1.3.6.1.4.1.1206.4.2.1.2.7.1.5");
		pedestrianDetectorAlarmsOID = new OID("1.3.6.1.4.1.1206.4.2.1.2.7.1.6");
	}
	
	public int getMaxVehicleDetectors()
	{
		OID t_oid = maxVehicleDetectorsOID;
		
		try {
			VariableBinding tmp = NtcipComm.core.getValue(t_oid, NtcipComm.controller);
			int res = tmp.getVariable().toInt();
			maxVehicleDetectors = res;
			return res;
		} catch (Exception ex){
			System.out.println("Error in getMaxVehicleDetectors:"+ex.getMessage());
			return -1;
		}
	}
	
	public boolean getVehicleDetectorTableParams(int det_idx)
	{
		PDU pdu = new PDU();
		OID t_oid;
		
		t_oid = (OID)vehicleDetectorOptionsOID.clone();
		t_oid.append(det_idx);
		pdu.add(new VariableBinding(t_oid));
		t_oid = (OID)vehicleDetectorCallPhaseOID.clone();
		t_oid.append(det_idx);
		pdu.add(new VariableBinding(t_oid));
		t_oid = (OID)vehicleDetectorSwitchPhaseOID.clone();
		t_oid.append(det_idx);
		pdu.add(new VariableBinding(t_oid));
		t_oid = (OID)vehicleDetectorDelayOID.clone();
		t_oid.append(det_idx);
		pdu.add(new VariableBinding(t_oid));
		t_oid = (OID)vehicleDetectorExtendOID.clone();
		t_oid.append(det_idx);
		pdu.add(new VariableBinding(t_oid));
		t_oid = (OID)vehicleDetectorQueueLimitOID.clone();
		t_oid.append(det_idx);
		pdu.add(new VariableBinding(t_oid));
		t_oid = (OID)vehicleDetectorNoActivityOID.clone();
		t_oid.append(det_idx);
		pdu.add(new VariableBinding(t_oid));
		t_oid = (OID)vehicleDetectorMaxPresenceOID.clone();
		t_oid.append(det_idx);
		pdu.add(new VariableBinding(t_oid));
		t_oid = (OID)vehicleDetectorErraticCountsOID.clone();
		t_oid.append(det_idx);
		pdu.add(new VariableBinding(t_oid));
		t_oid = (OID)vehicleDetectorFailTimeOID.clone();
		t_oid.append(det_idx);
		pdu.add(new VariableBinding(t_oid));
		t_oid = (OID)vehicleDetectorAlarmsOID.clone();
		t_oid.append(det_idx);
		pdu.add(new VariableBinding(t_oid));
		t_oid = (OID)vehicleDetectorReportedAlarmsOID.clone();
		t_oid.append(det_idx);
		pdu.add(new VariableBinding(t_oid));
		t_oid = (OID)vehicleDetectorResetOID.clone();
		t_oid.append(det_idx);
		pdu.add(new VariableBinding(t_oid));
				
		pdu.setType(PDU.GET);
		ResponseEvent ret = NtcipComm.core.sendPDUS(pdu, NtcipComm.controller.getIP(),NtcipComm.controller.getPort());
		
		if ( ret != null && ret.getResponse() != null )
		{
			Vector<VariableBinding> bindings = (Vector<VariableBinding>) ret.getResponse().getVariableBindings();
			if ( bindings.size() != 13)
			{
				System.out.println("Get vehicle detector table params1, return size error, size="+bindings.size());
				return false;
				//return bindings.elementAt(0);
			}else
			{
				vehicleDetectorOptions[det_idx-1]= (byte)bindings.elementAt(0).getVariable().toInt();
				vehicleDetectorCallPhase[det_idx-1]= (byte)bindings.elementAt(1).getVariable().toInt();
				vehicleDetectorSwitchPhase[det_idx-1]= (byte)bindings.elementAt(2).getVariable().toInt();
				vehicleDetectorDelay[det_idx-1]= (byte)bindings.elementAt(3).getVariable().toInt();
				vehicleDetectorExtend[det_idx-1]= (byte)bindings.elementAt(4).getVariable().toInt();
				vehicleDetectorQueueLimit[det_idx-1]= (byte)bindings.elementAt(5).getVariable().toInt();
				vehicleDetectorNoActivity[det_idx-1]= (byte)bindings.elementAt(6).getVariable().toInt();
				vehicleDetectorMaxPresence[det_idx-1]= (byte)bindings.elementAt(7).getVariable().toInt();
				vehicleDetectorErraticCounts[det_idx-1]= (byte)bindings.elementAt(8).getVariable().toInt();
				vehicleDetectorFailTime[det_idx-1]= (byte)bindings.elementAt(9).getVariable().toInt();
				vehicleDetectorAlarms[det_idx-1]= (byte)bindings.elementAt(10).getVariable().toInt();
				vehicleDetectorReportedAlarms[det_idx-1]= (byte)bindings.elementAt(11).getVariable().toInt();
				vehicleDetectorReset[det_idx-1]= (byte)bindings.elementAt(12).getVariable().toInt();
								
			}
		}
		
		return true;
	}
	
	
	public boolean setVehicleDetectorTableParams(int det_idx)
	{
		PDU pdu = new PDU();
		OID t_oid;
		
		t_oid = (OID)vehicleDetectorOptionsOID.clone();
		t_oid.append(det_idx);
		pdu.add(new VariableBinding(t_oid,new Integer32(vehicleDetectorOptions[det_idx-1])));
		t_oid = (OID)vehicleDetectorCallPhaseOID.clone();
		t_oid.append(det_idx);
		pdu.add(new VariableBinding(t_oid,new Integer32(vehicleDetectorCallPhase[det_idx-1])));
		t_oid = (OID)vehicleDetectorSwitchPhaseOID.clone();
		t_oid.append(det_idx);
		pdu.add(new VariableBinding(t_oid,new Integer32(vehicleDetectorSwitchPhase[det_idx-1])));
		t_oid = (OID)vehicleDetectorDelayOID.clone();
		t_oid.append(det_idx);
		pdu.add(new VariableBinding(t_oid,new Integer32(vehicleDetectorDelay[det_idx-1])));
		t_oid = (OID)vehicleDetectorExtendOID.clone();
		t_oid.append(det_idx);
		pdu.add(new VariableBinding(t_oid,new Integer32(vehicleDetectorExtend[det_idx-1])));
		t_oid = (OID)vehicleDetectorQueueLimitOID.clone();
		t_oid.append(det_idx);
		pdu.add(new VariableBinding(t_oid,new Integer32(vehicleDetectorQueueLimit[det_idx-1])));
		t_oid = (OID)vehicleDetectorNoActivityOID.clone();
		t_oid.append(det_idx);
		pdu.add(new VariableBinding(t_oid,new Integer32(vehicleDetectorNoActivity[det_idx-1])));
		t_oid = (OID)vehicleDetectorMaxPresenceOID.clone();
		t_oid.append(det_idx);
		pdu.add(new VariableBinding(t_oid,new Integer32(vehicleDetectorMaxPresence[det_idx-1])));
		t_oid = (OID)vehicleDetectorErraticCountsOID.clone();
		t_oid.append(det_idx);
		pdu.add(new VariableBinding(t_oid,new Integer32(vehicleDetectorErraticCounts[det_idx-1])));
		t_oid = (OID)vehicleDetectorFailTimeOID.clone();
		t_oid.append(det_idx);
		pdu.add(new VariableBinding(t_oid,new Integer32(vehicleDetectorFailTime[det_idx-1])));
		t_oid = (OID)vehicleDetectorResetOID.clone();
		t_oid.append(det_idx);
		pdu.add(new VariableBinding(t_oid,new Integer32(vehicleDetectorReset[det_idx-1])));
		
		pdu.setType(PDU.SET);
		ResponseEvent ret = NtcipComm.core.sendPDUS(pdu, NtcipComm.controller.getIP(),NtcipComm.controller.getPort());

		return true;
	}
	
	//return -1, error.
	//else success.
	public int getMaxVehicleDetectorStatusGroups()
	{
		OID t_oid = maxVehicleDetectorStatusGroupsOID;
		
		try {
			VariableBinding tmp = NtcipComm.core.getValue(t_oid, NtcipComm.controller);
			int res = tmp.getVariable().toInt();
			maxVehicleDetectorStatusGroups = res;
			return res;
		} catch (Exception ex){
			System.out.println("Error in getMaxVehicleDetectorStatusGroups:"+ex.getMessage());
			return -1;
		}
	}
	
	
	public boolean getDetectorStatusGroupTableParams(int det_grp_idx)
	{
		PDU pdu = new PDU();
		OID t_oid;
		
		t_oid = (OID)vehicleDetectorStatusGroupActiveOID.clone();
		t_oid.append(det_grp_idx);
		pdu.add(new VariableBinding(t_oid));
		t_oid = (OID)vehicleDetectorStatusGroupAlarmsOID.clone();
		t_oid.append(det_grp_idx);
		pdu.add(new VariableBinding(t_oid));
		
		pdu.setType(PDU.GET);
		ResponseEvent ret = NtcipComm.core.sendPDUS(pdu, NtcipComm.controller.getIP(),NtcipComm.controller.getPort());
		
		if ( ret != null && ret.getResponse() != null )
		{
			Vector<VariableBinding> bindings = (Vector<VariableBinding>) ret.getResponse().getVariableBindings();
			if ( bindings.size() != 2)
			{
				System.out.println("Get detector status group table params, return size error, size="+bindings.size());
				return false;
				//return bindings.elementAt(0);
			}else
			{
				vehicleDetectorStatusGroupActive[det_grp_idx-1]= (byte)bindings.elementAt(0).getVariable().toInt();
				vehicleDetectorStatusGroupAlarms[det_grp_idx-1]= (byte)bindings.elementAt(1).getVariable().toInt();
									
			}
		}
		return true;
	}
	
	public int getMaxPedestrianDetectors()
	{
		OID t_oid = maxPedestrianDetectorsOID;
		
		try {
			VariableBinding tmp = NtcipComm.core.getValue(t_oid, NtcipComm.controller);
			int res = tmp.getVariable().toInt();
			maxPedestrianDetectors = res;
			return res;
		} catch (Exception ex){
			System.out.println("Error in getMaxPedestrianDetectors:"+ex.getMessage());
			return -1;
		}
	}
	
	public boolean getPedestrianDetectorTableParams(int det_idx)
	{
		PDU pdu = new PDU();
		OID t_oid;
		
		t_oid = (OID)pedestrianDetectorCallPhaseOID.clone();
		t_oid.append(det_idx);
		pdu.add(new VariableBinding(t_oid));
		t_oid = (OID)pedestrianDetectorNoActivityOID.clone();
		t_oid.append(det_idx);
		pdu.add(new VariableBinding(t_oid));
		t_oid = (OID)pedestrianDetectorMaxPresenceOID.clone();
		t_oid.append(det_idx);
		pdu.add(new VariableBinding(t_oid));
		t_oid = (OID)pedestrianDetectorErraticCountsOID.clone();
		t_oid.append(det_idx);
		pdu.add(new VariableBinding(t_oid));
		t_oid = (OID)pedestrianDetectorAlarmsOID.clone();
		t_oid.append(det_idx);
		pdu.add(new VariableBinding(t_oid));
				
		pdu.setType(PDU.GET);
		ResponseEvent ret = NtcipComm.core.sendPDUS(pdu, NtcipComm.controller.getIP(),NtcipComm.controller.getPort());
		
		if ( ret != null && ret.getResponse() != null )
		{
			Vector<VariableBinding> bindings = (Vector<VariableBinding>) ret.getResponse().getVariableBindings();
			if ( bindings.size() != 5)
			{
				System.out.println("Get ped detector table params1, return size error, size="+bindings.size());
				return false;
				//return bindings.elementAt(0);
			}else
			{
				pedestrianDetectorCallPhase[det_idx-1]= (byte)bindings.elementAt(0).getVariable().toInt();
				pedestrianDetectorNoActivity[det_idx-1]= (byte)bindings.elementAt(1).getVariable().toInt();
				pedestrianDetectorMaxPresence[det_idx-1]= (byte)bindings.elementAt(2).getVariable().toInt();
				pedestrianDetectorErraticCounts[det_idx-1]= (byte)bindings.elementAt(3).getVariable().toInt();
				pedestrianDetectorAlarms[det_idx-1]= (byte)bindings.elementAt(4).getVariable().toInt();
			}
		}
		
		return true;
	}
	
	
	public boolean setPedestrianDetectorTableParams(int det_idx)
	{
		PDU pdu = new PDU();
		OID t_oid;
		
		t_oid = (OID)pedestrianDetectorCallPhaseOID.clone();
		t_oid.append(det_idx);
		pdu.add(new VariableBinding(t_oid,new Integer32(pedestrianDetectorCallPhase[det_idx-1])));
		t_oid = (OID)pedestrianDetectorNoActivityOID.clone();
		t_oid.append(det_idx);
		pdu.add(new VariableBinding(t_oid,new Integer32(pedestrianDetectorNoActivity[det_idx-1])));
		t_oid = (OID)pedestrianDetectorMaxPresenceOID.clone();
		t_oid.append(det_idx);
		pdu.add(new VariableBinding(t_oid,new Integer32(pedestrianDetectorMaxPresence[det_idx-1])));
		t_oid = (OID)pedestrianDetectorErraticCountsOID.clone();
		t_oid.append(det_idx);
		pdu.add(new VariableBinding(t_oid,new Integer32(pedestrianDetectorErraticCounts[det_idx-1])));
		
		pdu.setType(PDU.SET);
		ResponseEvent ret = NtcipComm.core.sendPDUS(pdu, NtcipComm.controller.getIP(),NtcipComm.controller.getPort());

		return true;
	}
	
	public void testGet()
	{
		getMaxVehicleDetectors();
		int i;
		for (i=1;i<maxVehicleDetectors+1;i++)
			getVehicleDetectorTableParams(i);
		
		getMaxVehicleDetectorStatusGroups();
		for (i=1;i<maxVehicleDetectorStatusGroups+1;i++)
			getDetectorStatusGroupTableParams(i);
		
		getMaxPedestrianDetectors();
		for (i=1;i<maxPedestrianDetectors+1;i++)
			getPedestrianDetectorTableParams(i);

	}
	
	public void testSet()
	{
		getMaxVehicleDetectors();
		int i;
		for (i=1;i<maxVehicleDetectors+1;i++)
			setVehicleDetectorTableParams(i);
		
		getMaxPedestrianDetectors();
		for (i=1;i<maxPedestrianDetectors+1;i++)
			setPedestrianDetectorTableParams(i);
	}

	
}
