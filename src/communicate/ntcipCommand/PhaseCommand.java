package communicate.ntcipCommand;
import java.util.Vector;

import org.snmp4j.PDU;
import org.snmp4j.event.ResponseEvent;
import org.snmp4j.smi.Integer32;
import org.snmp4j.smi.OID;
import org.snmp4j.smi.OctetString;
import org.snmp4j.smi.VariableBinding;


public class PhaseCommand {

	public int maxPhases;
	public byte[] phaseWalk,phasePedestrianClear,phaseMinimumGreen,phasePassage,
	phaseMaximum1,phaseMaximum2,phaseYellowChange,phaseRedClear,phaseRedRevert,
	phaseAddedInitial,phaseMaximumInitial,phaseTimeBeforeReduction,phaseCarsBeforeReduction,
	phaseTimeToReduce,phaseReduceBy,phaseMinimumGap,phaseDynamicMaxLimit,phaseDynamicMaxStep,
	phaseStartup,phaseOptions,phaseRing;
	public byte[][] phaseConcurrency;
	public int[] phaseConcurrencyLen;
	
	private OID maxPhasesOID;
	private OID phaseWalkOID,phasePedestrianClearOID,phaseMinimumGreenOID,phasePassageOID,
		phaseMaximum1OID,phaseMaximum2OID,phaseYellowChangeOID,phaseRedClearOID,phaseRedRevertOID,
		phaseAddedInitialOID,phaseMaximumInitialOID,phaseTimeBeforeReductionOID,phaseCarsBeforeReductionOID,
		phaseTimeToReduceOID,phaseReduceByOID,phaseMinimumGapOID,phaseDynamicMaxLimitOID,phaseDynamicMaxStepOID,
		phaseStartupOID,phaseOptionsOID,phaseRingOID,phaseConcurrencyOID;
	
	public int maxPhaseStatusGroups;
	public byte[] phaseStatusGroupReds,phaseStatusGroupYellows,phaseStatusGroupGreens,
		phaseStatusGroupDontWalks,phaseStatusGroupPedClears,phaseStatusGroupWalks,phaseStatusGroupVehCalls,
		phaseStatusGroupPedCalls,phaseStatusGroupPhaseOns,phaseStatusGroupPhaseNexts;
	
	private OID maxPhaseStatusGroupsOID;
	private OID phaseStatusGroupRedsOID,phaseStatusGroupYellowsOID,phaseStatusGroupGreensOID,
		phaseStatusGroupDontWalksOID,phaseStatusGroupPedClearsOID,phaseStatusGroupWalksOID,phaseStatusGroupVehCallsOID,
		phaseStatusGroupPedCallsOID,phaseStatusGroupPhaseOnsOID,phaseStatusGroupPhaseNextsOID;
	
	public PhaseCommand()
	{
		init();
	}
	
	public void clear()
	{
		int i;
		for (i=0;i<maxPhases;i++)
		{
			phaseMinimumGreen[i]=0;
			phaseMaximum1[i] =0;
			phasePassage[i] = 0;
			phaseYellowChange[i] = 0;
			phaseRedClear[i] = 0;
			phaseWalk[i] = 0;
			phasePedestrianClear[i]= 0;
		}
	}
	
	public boolean init()
	{
		int i;
		maxPhases = 16;
		phaseWalk = new byte[maxPhases];
		phasePedestrianClear = new byte[maxPhases];
		phaseMinimumGreen= new byte[maxPhases];
		phasePassage= new byte[maxPhases];
		phaseMaximum1= new byte[maxPhases];
		phaseMaximum2= new byte[maxPhases];
		phaseYellowChange= new byte[maxPhases];
		phaseRedClear= new byte[maxPhases];
		phaseRedRevert= new byte[maxPhases];
		phaseAddedInitial= new byte[maxPhases];
		phaseMaximumInitial= new byte[maxPhases];
		phaseTimeBeforeReduction= new byte[maxPhases];
		phaseCarsBeforeReduction= new byte[maxPhases];
		phaseTimeToReduce= new byte[maxPhases];
		phaseReduceBy= new byte[maxPhases];
		phaseMinimumGap= new byte[maxPhases];
		phaseDynamicMaxLimit= new byte[maxPhases];
		phaseDynamicMaxStep= new byte[maxPhases];
		phaseStartup= new byte[maxPhases];
		phaseOptions= new byte[maxPhases];
		phaseRing= new byte[maxPhases];
		phaseConcurrency = new byte[maxPhases][maxPhases+1];
		phaseConcurrencyLen = new int[maxPhases];
		
		for (i=0;i<maxPhases;i++)
		{
			phaseWalk[i] = 0;
			phasePedestrianClear[i] = 0;
			phaseMinimumGreen[i] = 0;
			phasePassage[i] = 0;
			phaseMaximum1[i] = 0;
			phaseMaximum2[i] = 0;
			phaseYellowChange[i] = 0;
			phaseRedClear[i] = 0;
			phaseRedRevert[i] = 0;
			phaseAddedInitial[i] = 0;
			phaseMaximumInitial[i] = 0;
			phaseTimeBeforeReduction[i] = 0;
			phaseCarsBeforeReduction[i] = 0;
			phaseTimeToReduce[i] = 0;
			phaseReduceBy[i] = 0;
			phaseMinimumGap[i] = 0;
			phaseDynamicMaxLimit[i] = 0;
			phaseDynamicMaxStep[i] = 0;
			phaseStartup[i] = 0;
			phaseOptions[i] = 0;
			phaseRing[i] = 0;
			phaseConcurrencyLen[i] = 0;
		}
		
		maxPhasesOID =  new OID("1.3.6.1.4.1.1206.4.2.1.1.1.0" );
		phaseWalkOID = new OID("1.3.6.1.4.1.1206.4.2.1.1.2.1.2");
		phasePedestrianClearOID = new OID("1.3.6.1.4.1.1206.4.2.1.1.2.1.3");
		
		phaseMinimumGreenOID = new OID("1.3.6.1.4.1.1206.4.2.1.1.2.1.4");
		phasePassageOID = new OID("1.3.6.1.4.1.1206.4.2.1.1.2.1.5");
		phaseMaximum1OID = new OID("1.3.6.1.4.1.1206.4.2.1.1.2.1.6");
		phaseMaximum2OID = new OID("1.3.6.1.4.1.1206.4.2.1.1.2.1.7");
		phaseYellowChangeOID = new OID("1.3.6.1.4.1.1206.4.2.1.1.2.1.8");
		phaseRedClearOID = new OID("1.3.6.1.4.1.1206.4.2.1.1.2.1.9");
		phaseRedRevertOID = new OID("1.3.6.1.4.1.1206.4.2.1.1.2.1.10");
		phaseAddedInitialOID = new OID("1.3.6.1.4.1.1206.4.2.1.1.2.1.11");
		phaseMaximumInitialOID = new OID("1.3.6.1.4.1.1206.4.2.1.1.2.1.12");
		phaseTimeBeforeReductionOID = new OID("1.3.6.1.4.1.1206.4.2.1.1.2.1.13");
		phaseCarsBeforeReductionOID = new OID("1.3.6.1.4.1.1206.4.2.1.1.2.1.14");
		phaseTimeToReduceOID = new OID("1.3.6.1.4.1.1206.4.2.1.1.2.1.15");
		phaseReduceByOID = new OID("1.3.6.1.4.1.1206.4.2.1.1.2.1.16");
		phaseMinimumGapOID = new OID("1.3.6.1.4.1.1206.4.2.1.1.2.1.17");
		phaseDynamicMaxLimitOID = new OID("1.3.6.1.4.1.1206.4.2.1.1.2.1.18");
		phaseDynamicMaxStepOID = new OID("1.3.6.1.4.1.1206.4.2.1.1.2.1.19");
		phaseStartupOID = new OID("1.3.6.1.4.1.1206.4.2.1.1.2.1.20");
		phaseOptionsOID = new OID("1.3.6.1.4.1.1206.4.2.1.1.2.1.21");
		phaseRingOID = new OID("1.3.6.1.4.1.1206.4.2.1.1.2.1.22");
		phaseConcurrencyOID = new OID("1.3.6.1.4.1.1206.4.2.1.1.2.1.23");
		
		maxPhaseStatusGroups = 2;
		phaseStatusGroupReds = new byte[maxPhaseStatusGroups];
		phaseStatusGroupYellows= new byte[maxPhaseStatusGroups];
		phaseStatusGroupGreens= new byte[maxPhaseStatusGroups];
		phaseStatusGroupDontWalks= new byte[maxPhaseStatusGroups];
		phaseStatusGroupPedClears= new byte[maxPhaseStatusGroups];
		phaseStatusGroupWalks= new byte[maxPhaseStatusGroups];
		phaseStatusGroupVehCalls= new byte[maxPhaseStatusGroups];
		phaseStatusGroupPedCalls= new byte[maxPhaseStatusGroups];
		phaseStatusGroupPhaseOns= new byte[maxPhaseStatusGroups];
		phaseStatusGroupPhaseNexts= new byte[maxPhaseStatusGroups]
		                                     ;
		maxPhaseStatusGroupsOID = new OID("1.3.6.1.4.1.1206.4.2.1.1.3.0" );
		phaseStatusGroupRedsOID = new OID("1.3.6.1.4.1.1206.4.2.1.1.4.1.2");
		phaseStatusGroupYellowsOID = new OID("1.3.6.1.4.1.1206.4.2.1.1.4.1.3");
		phaseStatusGroupGreensOID = new OID("1.3.6.1.4.1.1206.4.2.1.1.4.1.4");
		phaseStatusGroupDontWalksOID = new OID("1.3.6.1.4.1.1206.4.2.1.1.4.1.5");
		phaseStatusGroupPedClearsOID = new OID("1.3.6.1.4.1.1206.4.2.1.1.4.1.6");
		phaseStatusGroupWalksOID = new OID("1.3.6.1.4.1.1206.4.2.1.1.4.1.7");
		phaseStatusGroupVehCallsOID = new OID("1.3.6.1.4.1.1206.4.2.1.1.4.1.8");
		phaseStatusGroupPedCallsOID = new OID("1.3.6.1.4.1.1206.4.2.1.1.4.1.9");
		phaseStatusGroupPhaseOnsOID = new OID("1.3.6.1.4.1.1206.4.2.1.1.4.1.10");
		phaseStatusGroupPhaseNextsOID = new OID("1.3.6.1.4.1.1206.4.2.1.1.4.1.11");
		
		return true;
	}
	
	//return -1, error.
	//else success.
	public int getMaxPhases()
	{
		OID t_oid = maxPhasesOID;
		
		try {
			VariableBinding tmp = NtcipComm.core.getValue(t_oid, NtcipComm.controller);
			int res = tmp.getVariable().toInt();
			maxPhases = res;
			return res;
		} catch (Exception ex){
			System.out.println("Error in getMaxPhases:"+ex.getMessage());
			return -1;
		}
	}
	
	public boolean getPhaseTableParams(int ph_idx)
	{
		int i;
		PDU pdu = new PDU();
		OID t_oid;
		
		t_oid = (OID)phaseWalkOID.clone();
		t_oid.append(ph_idx);
		pdu.add(new VariableBinding(t_oid));
		t_oid = (OID)phasePedestrianClearOID.clone();
		t_oid.append(ph_idx);
		pdu.add(new VariableBinding(t_oid));
		t_oid = (OID)phaseMinimumGreenOID.clone();
		t_oid.append(ph_idx);
		pdu.add(new VariableBinding(t_oid));
		t_oid = (OID)phasePassageOID.clone();
		t_oid.append(ph_idx);
		pdu.add(new VariableBinding(t_oid));
		t_oid = (OID)phaseMaximum1OID.clone();
		t_oid.append(ph_idx);
		pdu.add(new VariableBinding(t_oid));
		t_oid = (OID)phaseMaximum2OID.clone();
		t_oid.append(ph_idx);
		pdu.add(new VariableBinding(t_oid));
		t_oid = (OID)phaseYellowChangeOID.clone();
		t_oid.append(ph_idx);
		pdu.add(new VariableBinding(t_oid));
		t_oid = (OID)phaseRedClearOID.clone();
		t_oid.append(ph_idx);
		pdu.add(new VariableBinding(t_oid));
		t_oid = (OID)phaseRedRevertOID.clone();
		t_oid.append(ph_idx);
		pdu.add(new VariableBinding(t_oid));
		t_oid = (OID)phaseAddedInitialOID.clone();
		t_oid.append(ph_idx);
		pdu.add(new VariableBinding(t_oid));
		t_oid = (OID)phaseMaximumInitialOID.clone();
		t_oid.append(ph_idx);
		pdu.add(new VariableBinding(t_oid));
		
		pdu.setType(PDU.GET);
		ResponseEvent ret = NtcipComm.core.sendPDUS(pdu, NtcipComm.controller.getIP(),NtcipComm.controller.getPort());
		
		if ( ret != null && ret.getResponse() != null )
		{
			Vector<VariableBinding> bindings = (Vector<VariableBinding>) ret.getResponse().getVariableBindings();
			if ( bindings.size() != 11 )
			{
				System.out.println("Get phase table params1, return size error, size="+bindings.size());
				return false;
				//return bindings.elementAt(0);
			}else
			{
				phaseWalk[ph_idx-1]= (byte)bindings.elementAt(0).getVariable().toInt();
				phasePedestrianClear[ph_idx-1]= (byte)bindings.elementAt(1).getVariable().toInt();
				phaseMinimumGreen[ph_idx-1]= (byte)bindings.elementAt(2).getVariable().toInt();
				phasePassage[ph_idx-1]= (byte)bindings.elementAt(3).getVariable().toInt();
				phaseMaximum1[ph_idx-1]= (byte)bindings.elementAt(4).getVariable().toInt();
				phaseMaximum2[ph_idx-1]= (byte)bindings.elementAt(5).getVariable().toInt();
				phaseYellowChange[ph_idx-1]= (byte)bindings.elementAt(6).getVariable().toInt();
				phaseRedClear[ph_idx-1]= (byte)bindings.elementAt(7).getVariable().toInt();
				phaseRedRevert[ph_idx-1]= (byte)bindings.elementAt(8).getVariable().toInt();
				phaseAddedInitial[ph_idx-1]= (byte)bindings.elementAt(9).getVariable().toInt();
				phaseMaximumInitial[ph_idx-1]= (byte)bindings.elementAt(10).getVariable().toInt();
								
			}
		}
			
		pdu = new PDU();
		t_oid = (OID)phaseTimeBeforeReductionOID.clone();
		t_oid.append(ph_idx);
		pdu.add(new VariableBinding(t_oid));
		t_oid = (OID)phaseCarsBeforeReductionOID.clone();
		t_oid.append(ph_idx);
		pdu.add(new VariableBinding(t_oid));
		t_oid = (OID)phaseTimeToReduceOID.clone();
		t_oid.append(ph_idx);
		pdu.add(new VariableBinding(t_oid));
		t_oid = (OID)phaseReduceByOID.clone();
		t_oid.append(ph_idx);
		pdu.add(new VariableBinding(t_oid));
		t_oid = (OID)phaseMinimumGapOID.clone();
		t_oid.append(ph_idx);
		pdu.add(new VariableBinding(t_oid));
		t_oid = (OID)phaseDynamicMaxLimitOID.clone();
		t_oid.append(ph_idx);
		pdu.add(new VariableBinding(t_oid));
		t_oid = (OID)phaseDynamicMaxStepOID.clone();
		t_oid.append(ph_idx);
		pdu.add(new VariableBinding(t_oid));
		t_oid = (OID)phaseStartupOID.clone();
		t_oid.append(ph_idx);
		pdu.add(new VariableBinding(t_oid));
		t_oid = (OID)phaseOptionsOID.clone();
		t_oid.append(ph_idx);
		pdu.add(new VariableBinding(t_oid));
		t_oid = (OID)phaseRingOID.clone();
		t_oid.append(ph_idx);
		pdu.add(new VariableBinding(t_oid));
		t_oid = (OID)phaseConcurrencyOID.clone();
		t_oid.append(ph_idx);
		pdu.add(new VariableBinding(t_oid));
		
		pdu.setType(PDU.GET);
		ret = NtcipComm.core.sendPDUS(pdu, NtcipComm.controller.getIP(),NtcipComm.controller.getPort());
		
		if ( ret != null && ret.getResponse() != null )
		{
			Vector<VariableBinding> bindings = (Vector<VariableBinding>) ret.getResponse().getVariableBindings();
			if ( bindings.size() != 11 )
			{
				System.out.println("Get phase table params2, return size error, size="+bindings.size());
				return false;
				//return bindings.elementAt(0);
			}else
			{
				phaseTimeBeforeReduction[ph_idx-1]= (byte)bindings.elementAt(0).getVariable().toInt();
				phaseCarsBeforeReduction[ph_idx-1]= (byte)bindings.elementAt(1).getVariable().toInt();
				phaseTimeToReduce[ph_idx-1]= (byte)bindings.elementAt(2).getVariable().toInt();
				phaseReduceBy[ph_idx-1]= (byte)bindings.elementAt(3).getVariable().toInt();
				phaseMinimumGap[ph_idx-1]= (byte)bindings.elementAt(4).getVariable().toInt();
				phaseDynamicMaxLimit[ph_idx-1]= (byte)bindings.elementAt(5).getVariable().toInt();
				phaseDynamicMaxStep[ph_idx-1]= (byte)bindings.elementAt(6).getVariable().toInt();
				phaseStartup[ph_idx-1]= (byte)bindings.elementAt(7).getVariable().toInt();
				phaseOptions[ph_idx-1]= (byte)bindings.elementAt(8).getVariable().toInt();
				phaseRing[ph_idx-1]= (byte)bindings.elementAt(9).getVariable().toInt();
				OctetString os = (OctetString)bindings.elementAt(10).getVariable();
				byte[] bs = os.toByteArray();
				for (i=0;i<bs.length;i++)
					phaseConcurrency[ph_idx-1][i] = bs[i];
				phaseConcurrencyLen[ph_idx-1] = bs.length;
								
			}
		}
		return true;
		
	}
	
	public boolean setPhaseTableParams(int ph_idx)
	{
		PDU pdu = new PDU();
		OID t_oid;
		
		t_oid = (OID)phaseWalkOID.clone();
		t_oid.append(ph_idx);
		pdu.add(new VariableBinding(t_oid,new Integer32(phaseWalk[ph_idx-1])));
		t_oid = (OID)phasePedestrianClearOID.clone();
		t_oid.append(ph_idx);
		pdu.add(new VariableBinding(t_oid,new Integer32(phasePedestrianClear[ph_idx-1])));
		t_oid = (OID)phaseMinimumGreenOID.clone();
		t_oid.append(ph_idx);
		pdu.add(new VariableBinding(t_oid,new Integer32(phaseMinimumGreen[ph_idx-1])));
		t_oid = (OID)phasePassageOID.clone();
		t_oid.append(ph_idx);
		pdu.add(new VariableBinding(t_oid,new Integer32(phasePassage[ph_idx-1])));
		t_oid = (OID)phaseMaximum1OID.clone();
		t_oid.append(ph_idx);
		pdu.add(new VariableBinding(t_oid,new Integer32(phaseMaximum1[ph_idx-1])));
		t_oid = (OID)phaseMaximum2OID.clone();
		t_oid.append(ph_idx);
		pdu.add(new VariableBinding(t_oid,new Integer32(phaseMaximum2[ph_idx-1])));
		t_oid = (OID)phaseYellowChangeOID.clone();
		t_oid.append(ph_idx);
		pdu.add(new VariableBinding(t_oid,new Integer32(phaseYellowChange[ph_idx-1])));
		t_oid = (OID)phaseRedClearOID.clone();
		t_oid.append(ph_idx);
		pdu.add(new VariableBinding(t_oid,new Integer32(phaseRedClear[ph_idx-1])));
		t_oid = (OID)phaseRedRevertOID.clone();
		t_oid.append(ph_idx);
		pdu.add(new VariableBinding(t_oid,new Integer32(phaseRedRevert[ph_idx-1])));
		t_oid = (OID)phaseAddedInitialOID.clone();
		t_oid.append(ph_idx);
		pdu.add(new VariableBinding(t_oid,new Integer32(phaseAddedInitial[ph_idx-1])));
		t_oid = (OID)phaseMaximumInitialOID.clone();
		t_oid.append(ph_idx);
		pdu.add(new VariableBinding(t_oid,new Integer32(phaseMaximumInitial[ph_idx-1])));
		
		pdu.setType(PDU.SET);
		ResponseEvent ret = NtcipComm.core.sendPDUS(pdu, NtcipComm.controller.getIP(),NtcipComm.controller.getPort());

		pdu = new PDU();
		t_oid = (OID)phaseTimeBeforeReductionOID.clone();
		t_oid.append(ph_idx);
		pdu.add(new VariableBinding(t_oid,new Integer32(phaseTimeBeforeReduction[ph_idx-1])));
		t_oid = (OID)phaseCarsBeforeReductionOID.clone();
		t_oid.append(ph_idx);
		pdu.add(new VariableBinding(t_oid,new Integer32(phaseCarsBeforeReduction[ph_idx-1])));
		t_oid = (OID)phaseTimeToReduceOID.clone();
		t_oid.append(ph_idx);
		pdu.add(new VariableBinding(t_oid,new Integer32(phaseTimeToReduce[ph_idx-1])));
		t_oid = (OID)phaseReduceByOID.clone();
		t_oid.append(ph_idx);
		pdu.add(new VariableBinding(t_oid,new Integer32(phaseReduceBy[ph_idx-1])));
		t_oid = (OID)phaseMinimumGapOID.clone();
		t_oid.append(ph_idx);
		pdu.add(new VariableBinding(t_oid,new Integer32(phaseMinimumGap[ph_idx-1])));
		t_oid = (OID)phaseDynamicMaxLimitOID.clone();
		t_oid.append(ph_idx);
		pdu.add(new VariableBinding(t_oid,new Integer32(phaseDynamicMaxLimit[ph_idx-1])));
		t_oid = (OID)phaseDynamicMaxStepOID.clone();
		t_oid.append(ph_idx);
		pdu.add(new VariableBinding(t_oid,new Integer32(phaseDynamicMaxStep[ph_idx-1])));
		t_oid = (OID)phaseStartupOID.clone();
		t_oid.append(ph_idx);
		pdu.add(new VariableBinding(t_oid,new Integer32(phaseStartup[ph_idx-1])));
		t_oid = (OID)phaseOptionsOID.clone();
		t_oid.append(ph_idx);
		pdu.add(new VariableBinding(t_oid,new Integer32(phaseOptions[ph_idx-1])));
		t_oid = (OID)phaseRingOID.clone();
		t_oid.append(ph_idx);
		pdu.add(new VariableBinding(t_oid,new Integer32(phaseRing[ph_idx-1])));
		t_oid = (OID)phaseConcurrencyOID.clone();
		t_oid.append(ph_idx);
		OctetString os = new OctetString(phaseConcurrency[ph_idx-1],0,phaseConcurrencyLen[ph_idx-1]);
		pdu.add(new VariableBinding(t_oid,os));
		
		pdu.setType(PDU.SET);
		ret = NtcipComm.core.sendPDUS(pdu, NtcipComm.controller.getIP(),NtcipComm.controller.getPort());
		
		
		return true;
	}
	
	
	//return -1, error.
	//else success.
	public int getMaxPhaseStatusGroups()
	{
		OID t_oid = maxPhaseStatusGroupsOID;
		
		try {
			VariableBinding tmp = NtcipComm.core.getValue(t_oid, NtcipComm.controller);
			int res = tmp.getVariable().toInt();
			maxPhaseStatusGroups = res;
			return res;
		} catch (Exception ex){
			System.out.println("Error in getMaxPhases:"+ex.getMessage());
			return -1;
		}
	}
	
	public boolean getPhaseStatusGroupTableParams(int ph_grp_idx)
	{
		PDU pdu = new PDU();
		OID t_oid;
		
		t_oid = (OID)phaseStatusGroupRedsOID.clone();
		t_oid.append(ph_grp_idx);
		pdu.add(new VariableBinding(t_oid));
		t_oid = (OID)phaseStatusGroupYellowsOID.clone();
		t_oid.append(ph_grp_idx);
		pdu.add(new VariableBinding(t_oid));
		t_oid = (OID)phaseStatusGroupGreensOID.clone();
		t_oid.append(ph_grp_idx);
		pdu.add(new VariableBinding(t_oid));
		t_oid = (OID)phaseStatusGroupDontWalksOID.clone();
		t_oid.append(ph_grp_idx);
		pdu.add(new VariableBinding(t_oid));
		t_oid = (OID)phaseStatusGroupPedClearsOID.clone();
		t_oid.append(ph_grp_idx);
		pdu.add(new VariableBinding(t_oid));
		t_oid = (OID)phaseStatusGroupWalksOID.clone();
		t_oid.append(ph_grp_idx);
		pdu.add(new VariableBinding(t_oid));
		t_oid = (OID)phaseStatusGroupVehCallsOID.clone();
		t_oid.append(ph_grp_idx);
		pdu.add(new VariableBinding(t_oid));
		t_oid = (OID)phaseStatusGroupPedCallsOID.clone();
		t_oid.append(ph_grp_idx);
		pdu.add(new VariableBinding(t_oid));
		t_oid = (OID)phaseStatusGroupPhaseOnsOID.clone();
		t_oid.append(ph_grp_idx);
		pdu.add(new VariableBinding(t_oid));
		t_oid = (OID)phaseStatusGroupPhaseNextsOID.clone();
		t_oid.append(ph_grp_idx);
		pdu.add(new VariableBinding(t_oid));
		
		pdu.setType(PDU.GET);
		ResponseEvent ret = NtcipComm.core.sendPDUS(pdu, NtcipComm.controller.getIP(),NtcipComm.controller.getPort());
		
		if ( ret != null && ret.getResponse() != null )
		{
			Vector<VariableBinding> bindings = (Vector<VariableBinding>) ret.getResponse().getVariableBindings();
			if ( bindings.size() != 10)
			{
				System.out.println("Get phase status group table params, return size error, size="+bindings.size());
				return false;
				//return bindings.elementAt(0);
			}else
			{
				phaseStatusGroupReds[ph_grp_idx-1]= (byte)bindings.elementAt(0).getVariable().toInt();
				phaseStatusGroupYellows[ph_grp_idx-1]= (byte)bindings.elementAt(1).getVariable().toInt();
				phaseStatusGroupGreens[ph_grp_idx-1]= (byte)bindings.elementAt(2).getVariable().toInt();
				phaseStatusGroupDontWalks[ph_grp_idx-1]= (byte)bindings.elementAt(3).getVariable().toInt();
				phaseStatusGroupPedClears[ph_grp_idx-1]= (byte)bindings.elementAt(4).getVariable().toInt();
				phaseStatusGroupWalks[ph_grp_idx-1]= (byte)bindings.elementAt(5).getVariable().toInt();
				phaseStatusGroupVehCalls[ph_grp_idx-1]= (byte)bindings.elementAt(6).getVariable().toInt();
				phaseStatusGroupPedCalls[ph_grp_idx-1]= (byte)bindings.elementAt(7).getVariable().toInt();
				phaseStatusGroupPhaseOns[ph_grp_idx-1]= (byte)bindings.elementAt(8).getVariable().toInt();
				phaseStatusGroupPhaseNexts[ph_grp_idx-1]= (byte)bindings.elementAt(9).getVariable().toInt();
								
			}
		}
		return true;
	}
	
	
	public void testGet()
	{
		getMaxPhases();
		int i;
		for (i=0;i<maxPhases;i++)
			getPhaseTableParams(i+1);
		
//		getMaxPhaseStatusGroups();
//		for (i=0;i<maxPhaseStatusGroups;i++)
//			getPhaseStatusGroupTableParams(i+1);
	}
	
	public void testSet()
	{
		phaseWalk[5] = 20;
		phasePedestrianClear[5] = 21;
		phaseMinimumGreen[5]= 22;
		phasePassage[5]= 23;
		phaseMaximum1[5]= 24;
		phaseMaximum2[5]= 25;
		phaseYellowChange[5]= 26;
		phaseRedClear[5]= 27;
		phaseRedRevert[5]= 28;
		phaseAddedInitial[5]= 29;
		phaseMaximumInitial[5]= 30;
		phaseTimeBeforeReduction[5]= 31;
		phaseCarsBeforeReduction[5]= 32;
		phaseTimeToReduce[5]= 33;
		phaseReduceBy[5]= 34;
		phaseMinimumGap[5]= 35;
		phaseDynamicMaxLimit[5]= 36;
		phaseDynamicMaxStep[5]= 37;
		phaseStartup[5]= 38;
		phaseOptions[5]= 39;
		phaseRing[5]= 1;
		
		phaseConcurrency[5][0]=6;
		phaseConcurrency[5][1]=7;
		phaseConcurrency[5][2]=8;
		phaseConcurrency[5][3]=9;
		phaseConcurrencyLen[5]=4;
		
		getMaxPhases();
		int i;
		for (i=0;i<maxPhases;i++)
			setPhaseTableParams(i+1);
	}
}
