package communicate.ntcipCommand;
import java.util.Vector;


import org.snmp4j.PDU;
import org.snmp4j.event.ResponseEvent;
import org.snmp4j.smi.Integer32;
import org.snmp4j.smi.OID;
import org.snmp4j.smi.OctetString;
import org.snmp4j.smi.VariableBinding;


public class PatternCommand {

	public int maxPatterns;
	public int[] patternCycleTime,patternOffsetTime,patternSplitNumber,patternSequenceNumber;
	
	public OID maxPatternsOID;
	public OID patternCycleTimeOID,patternOffsetTimeOID,
		patternSplitNumberOID,patternSequenceNumberOID; 
	
	public int maxSplits,maxPhases;
	public byte[][] splitTime,splitMode,splitCoordPhase;
	
	public OID maxSplitsOID;
	public OID splitTimeOID,splitModeOID,splitCoordPhaseOID; 
	
	public int maxRings,maxSequences;
	public byte[][][] sequenceData;
	public int[][] sequenceDataLen;
	
	public OID maxRingsOID,maxSequencesOID;
	public OID sequenceDataOID;
	
	public PatternCommand()
	{
		init();
	}
	
	public void init()
	{
		maxPatterns = 200;
		patternCycleTime = new int[maxPatterns];
		patternOffsetTime = new int[maxPatterns];
		patternSplitNumber = new int[maxPatterns];
		patternSequenceNumber = new int[maxPatterns];
		
		maxPatternsOID =  		new OID("1.3.6.1.4.1.1206.4.2.1.4.5.0");
		patternCycleTimeOID =  	new OID("1.3.6.1.4.1.1206.4.2.1.4.7.1.2");
		patternOffsetTimeOID =  new OID("1.3.6.1.4.1.1206.4.2.1.4.7.1.3");
		patternSplitNumberOID =	new OID("1.3.6.1.4.1.1206.4.2.1.4.7.1.4");
		patternSequenceNumberOID =  new OID("1.3.6.1.4.1.1206.4.2.1.4.7.1.5");
		
		maxSplits = 200;
		maxPhases = 16;
		splitTime = new byte[maxSplits][maxPhases];
		splitMode = new byte[maxSplits][maxPhases];
		splitCoordPhase = new byte[maxSplits][maxPhases];
										 
		maxSplitsOID =  		new OID("1.3.6.1.4.1.1206.4.2.1.4.8.0");
		splitTimeOID =  		new OID("1.3.6.1.4.1.1206.4.2.1.4.9.1.3");
		splitModeOID =  		new OID("1.3.6.1.4.1.1206.4.2.1.4.9.1.4");
		splitCoordPhaseOID =	new OID("1.3.6.1.4.1.1206.4.2.1.4.9.1.5");
		
		maxRings = 16;
		maxSequences = 200;
		sequenceData = new byte[maxSequences][maxRings][maxPhases];
		sequenceDataLen = new int[maxSequences][maxRings];
		
		maxRingsOID =		new OID("1.3.6.1.4.1.1206.4.2.1.7.1.0");
		maxSequencesOID = 	new OID("1.3.6.1.4.1.1206.4.2.1.7.2.0");
		sequenceDataOID = 	new OID("1.3.6.1.4.1.1206.4.2.1.7.3.1.3");
		
	}
	
	public void clearOnePattern(int pat_no)
	{
		int i,j;
				
		patternSplitNumber[pat_no - 1] = 0;
		patternSequenceNumber[pat_no - 1] = 0;
		patternCycleTime[pat_no - 1] = 0;

		for (i=0;i<maxPhases;i++){
			splitTime[pat_no-1][i]=0;
			splitMode[pat_no-1][i] =0;
			splitCoordPhase[pat_no][i]=0;
		}

		for (i=0;i<maxRings;i++){
			sequenceDataLen[pat_no-1][i]=0;
			for (j=0;j<maxPhases;j++)
				sequenceData[pat_no-1][i][j]=0;
		}
		
		
	}
	
	public int getMaxPatterns()
	{
		OID t_oid = maxPatternsOID;
		
		try {
			VariableBinding tmp = NtcipComm.core.getValue(t_oid, NtcipComm.controller);
			int res = tmp.getVariable().toInt();
			maxPatterns = res;
			return res;
		} catch (Exception ex){
			System.out.println("Error in getMaxPatterns:"+ex.getMessage());
			return -1;
		}
	}
	
	public boolean getPatternTableParams(int pa_idx)
	{
		PDU pdu = new PDU();
		OID t_oid;
		
		t_oid = (OID)patternCycleTimeOID.clone();
		t_oid.append(pa_idx);
		pdu.add(new VariableBinding(t_oid));
		t_oid = (OID)patternOffsetTimeOID.clone();
		t_oid.append(pa_idx);
		pdu.add(new VariableBinding(t_oid));
		t_oid = (OID)patternSplitNumberOID.clone();
		t_oid.append(pa_idx);
		pdu.add(new VariableBinding(t_oid));
		t_oid = (OID)patternSequenceNumberOID.clone();
		t_oid.append(pa_idx);
		pdu.add(new VariableBinding(t_oid));
				
		pdu.setType(PDU.GET);
		ResponseEvent ret = NtcipComm.core.sendPDUS(pdu, NtcipComm.controller.getIP(),NtcipComm.controller.getPort());
		
		if ( ret != null && ret.getResponse() != null )
		{
			Vector<VariableBinding> bindings = (Vector<VariableBinding>) ret.getResponse().getVariableBindings();
			if ( bindings.size() != 4)
			{
				System.out.println("Get pattern table params, return size error, size="+bindings.size());
				return false;
				//return bindings.elementAt(0);
			}else
			{
				patternCycleTime[pa_idx-1]= bindings.elementAt(0).getVariable().toInt();
				patternOffsetTime[pa_idx-1]= bindings.elementAt(1).getVariable().toInt();
				patternSplitNumber[pa_idx-1]= bindings.elementAt(2).getVariable().toInt();
				patternSequenceNumber[pa_idx-1]= bindings.elementAt(3).getVariable().toInt();
			}
		}
		
		return true;
	}
	
	
	public boolean setPatternTableParams(int pa_idx)
	{
		PDU pdu = new PDU();
		OID t_oid;
		
		t_oid = (OID)patternCycleTimeOID.clone();
		t_oid.append(pa_idx);
		pdu.add(new VariableBinding(t_oid,new Integer32(patternCycleTime[pa_idx-1])));
		t_oid = (OID)patternOffsetTimeOID.clone();
		t_oid.append(pa_idx);
		pdu.add(new VariableBinding(t_oid,new Integer32(patternOffsetTime[pa_idx-1])));
		t_oid = (OID)patternSplitNumberOID.clone();
		t_oid.append(pa_idx);
		pdu.add(new VariableBinding(t_oid,new Integer32(patternSplitNumber[pa_idx-1])));
		t_oid = (OID)patternSequenceNumberOID.clone();
		t_oid.append(pa_idx);
		pdu.add(new VariableBinding(t_oid,new Integer32(patternSequenceNumber[pa_idx-1])));
				
		pdu.setType(PDU.SET);
		ResponseEvent ret = NtcipComm.core.sendPDUS(pdu, NtcipComm.controller.getIP(),NtcipComm.controller.getPort());

		return true;
	}
	
	public void testGetPattern(int p_no)
	{
		getPatternTableParams(p_no);
		getSplitTableParams(p_no);
		getSequenceTableParams(p_no);
	}
	
	public void testGetPattern()
	{
		getMaxPatterns();
		int i;
		for (i=0;i<maxPatterns;i++)
			getPatternTableParams(i+1);
	}
	
	public void testSetPattern()
	{         
		getMaxPatterns();
		int i;
		for (i=0;i<maxPatterns;i++)
			setPatternTableParams(i+1);
	}

	
	public int getMaxSplits()
	{
		OID t_oid = maxSplitsOID;
		
		try {
			VariableBinding tmp = NtcipComm.core.getValue(t_oid, NtcipComm.controller);
			int res = tmp.getVariable().toInt();
			maxSplits = res;
			return res;
		} catch (Exception ex){
			System.out.println("Error in getMaxSplits:"+ex.getMessage());
			return -1;
		}
	}
	
	public boolean getSplitTableParams(int sp_idx)
	{
		PDU pdu = new PDU();
		OID t_oid;
		int i;
		
		for (i=0;i<maxPhases;i++){
			t_oid = (OID)splitTimeOID.clone();
			t_oid.append(sp_idx);
			t_oid.append(i+1);
			pdu.add(new VariableBinding(t_oid));
		}
							
		pdu.setType(PDU.GET);
		ResponseEvent ret = NtcipComm.core.sendPDUS(pdu, NtcipComm.controller.getIP(),NtcipComm.controller.getPort());
		
		if ( ret != null && ret.getResponse() != null )
		{
			Vector<VariableBinding> bindings = (Vector<VariableBinding>) ret.getResponse().getVariableBindings();
			if ( bindings.size() != maxPhases)
			{
				System.out.println("Get split time table params, return size error, size="+bindings.size());
				return false;
				//return bindings.elementAt(0);
			}else
			{
				for (i=0;i<maxPhases;i++)
					splitTime[sp_idx-1][i]= (byte)bindings.elementAt(i).getVariable().toInt();
			}
		}
		
		pdu = new PDU();
		for (i=0;i<maxPhases;i++){
			t_oid = (OID)splitModeOID.clone();
			t_oid.append(sp_idx);
			t_oid.append(i+1);
			pdu.add(new VariableBinding(t_oid));
		}
							
		pdu.setType(PDU.GET);
		ret = NtcipComm.core.sendPDUS(pdu, NtcipComm.controller.getIP(),NtcipComm.controller.getPort());
		
		if ( ret != null && ret.getResponse() != null )
		{
			Vector<VariableBinding> bindings = (Vector<VariableBinding>) ret.getResponse().getVariableBindings();
			if ( bindings.size() != maxPhases)
			{
				System.out.println("Get split mode table params, return size error, size="+bindings.size());
				return false;
				//return bindings.elementAt(0);
			}else
			{
				for (i=0;i<maxPhases;i++)
					splitMode[sp_idx-1][i]= (byte)bindings.elementAt(i).getVariable().toInt();
			}
		}
		
		pdu = new PDU();
		for (i=0;i<maxPhases;i++){
			t_oid = (OID)splitCoordPhaseOID.clone();
			t_oid.append(sp_idx);
			t_oid.append(i+1);
			pdu.add(new VariableBinding(t_oid));
		}
							
		pdu.setType(PDU.GET);
		ret = NtcipComm.core.sendPDUS(pdu, NtcipComm.controller.getIP(),NtcipComm.controller.getPort());
		
		if ( ret != null && ret.getResponse() != null )
		{
			Vector<VariableBinding> bindings = (Vector<VariableBinding>) ret.getResponse().getVariableBindings();
			if ( bindings.size() != maxPhases)
			{
				System.out.println("Get split table params, return size error, size="+bindings.size());
				return false;
				//return bindings.elementAt(0);
			}else
			{
				for (i=0;i<maxPhases;i++)
					splitCoordPhase[sp_idx-1][i]= (byte)bindings.elementAt(i).getVariable().toInt();
			}
		}
		
		
		return true;
	}
	
	
	public boolean setSplitTableParams(int sp_idx)
	{
		PDU pdu = new PDU();
		OID t_oid;
		int i;
		
		for (i=0;i<maxPhases;i++){
			t_oid = (OID)splitTimeOID.clone();
			t_oid.append(sp_idx);
			t_oid.append(i+1);
			pdu.add(new VariableBinding(t_oid,new Integer32(splitTime[sp_idx-1][i])));
		}
		pdu.setType(PDU.SET);
		ResponseEvent ret = NtcipComm.core.sendPDUS(pdu, NtcipComm.controller.getIP(),NtcipComm.controller.getPort());

		pdu = new PDU();
		for (i=0;i<maxPhases;i++){
			t_oid = (OID)splitModeOID.clone();
			t_oid.append(sp_idx);
			t_oid.append(i+1);
			pdu.add(new VariableBinding(t_oid,new Integer32(splitMode[sp_idx-1][i])));
		}
		pdu.setType(PDU.SET);
		ret = NtcipComm.core.sendPDUS(pdu, NtcipComm.controller.getIP(),NtcipComm.controller.getPort());

		pdu = new PDU();
		for (i=0;i<maxPhases;i++){
			t_oid = (OID)splitCoordPhaseOID.clone();
			t_oid.append(sp_idx);
			t_oid.append(i+1);
			pdu.add(new VariableBinding(t_oid,new Integer32(splitCoordPhase[sp_idx-1][i])));
		}
		pdu.setType(PDU.SET);
		ret = NtcipComm.core.sendPDUS(pdu, NtcipComm.controller.getIP(),NtcipComm.controller.getPort());

		
		return true;
	}
	
	public void testGetSplits()
	{
		getMaxSplits();
		int i;
		for (i=0;i<maxSplits;i++)
			getSplitTableParams(i+1);
	}
	
	public void testSetSplits()
	{         
		getMaxSplits();
		int i;
		for (i=0;i<maxSplits;i++)
			setSplitTableParams(i+1);
	}

	public int getMaxSequences()
	{
		OID t_oid = maxSequencesOID;
		
		try {
			VariableBinding tmp = NtcipComm.core.getValue(t_oid, NtcipComm.controller);
			int res = tmp.getVariable().toInt();
			maxSequences = res;
		} catch (Exception ex){
			System.out.println("Error in getMaxSequence:"+ex.getMessage());
			return -1;
		}
		
		t_oid = maxRingsOID;
		try {
			VariableBinding tmp = NtcipComm.core.getValue(t_oid, NtcipComm.controller);
			int res = tmp.getVariable().toInt();
			maxRings = res;
		} catch (Exception ex){
			System.out.println("Error in getMaxRings:"+ex.getMessage());
			return -1;
		}
		return 0;
	}
	
	
	public boolean getSequenceTableParams(int se_idx)
	{
		PDU pdu = new PDU();
		OID t_oid;
		int i,j;
		
		for (i=0;i<maxRings;i++){
			t_oid = (OID)sequenceDataOID.clone();
			t_oid.append(se_idx);
			t_oid.append(i+1);
			pdu.add(new VariableBinding(t_oid));
		}
							
		pdu.setType(PDU.GET);
		ResponseEvent ret = NtcipComm.core.sendPDUS(pdu, NtcipComm.controller.getIP(),NtcipComm.controller.getPort());
		
		if ( ret != null && ret.getResponse() != null )
		{
			Vector<VariableBinding> bindings = (Vector<VariableBinding>) ret.getResponse().getVariableBindings();
			if ( bindings.size() != maxRings)
			{
				System.out.println("Get sequence data table params, return size error, size="+bindings.size());
				return false;
				//return bindings.elementAt(0);
			}else
			{
				for (i=0;i<maxRings;i++)
				{
					OctetString os = (OctetString)bindings.elementAt(i).getVariable();
					byte[] bs = os.toByteArray();
					for (j=0;j<bs.length;j++)
						sequenceData[se_idx-1][i][j] = bs[j];
					sequenceDataLen[se_idx-1][i] = bs.length;
					
				}
			}
		}
		
		return true;
	}
	
	
	public boolean setSequenceTableParams(int se_idx)
	{
		PDU pdu = new PDU();
		OID t_oid;
		int i;
		
		for (i=0;i<maxRings;i++){
			t_oid = (OID)sequenceDataOID.clone();
			t_oid.append(se_idx);
			t_oid.append(i+1);
			OctetString os = new OctetString(sequenceData[se_idx-1][i],0,sequenceDataLen[se_idx-1][i]);
			pdu.add(new VariableBinding(t_oid,os));
		}
		pdu.setType(PDU.SET);
		ResponseEvent ret = NtcipComm.core.sendPDUS(pdu, NtcipComm.controller.getIP(),NtcipComm.controller.getPort());

		
		return true;
	}
	
	public void testGetSequence()
	{
		getMaxSequences();
		int i;
		for (i=0;i<maxSequences;i++)
			getSequenceTableParams(i+1);
	}
	
	public void testSetSequence()
	{         
		getMaxSequences();
		int i;
		for (i=0;i<maxSequences;i++)
			setSequenceTableParams(i+1);
	}

	
}
