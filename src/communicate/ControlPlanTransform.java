package communicate;


import java.util.Vector;

import communicate.ntcipCommand.ChannelCommand;
import communicate.ntcipCommand.DBManagementCommand;
import communicate.ntcipCommand.PatternCommand;
import communicate.ntcipCommand.PhaseCommand;

public class ControlPlanTransform {
	public byte output_map[][];
	public OwnFixedTimeControlPlan fixedTimePlan;
	public int planNumber;
	public OwnActuatedControlPlan actuatedPlan;
	public OwnLineCoordinateControlPlan lineCoordinatePlan;
	PhaseCommand phaseCommand;
	ChannelCommand channelCommand;
	PatternCommand patternCommand;
	DBManagementCommand dbmanagementCommand;
	
	int max_ntcip_ft_plans,max_ntcip_actuated_plans,max_ntcip_coordinate_plans;
	int ntcip_ft_plan_start_no,ntcip_actuated_plan_start_no,ntcip_coordinate_plan_start_no;
	
	
	public int resCode;
	
	public ControlPlanTransform()
	{
		output_map = new byte[4][8];
		channelCommand = new ChannelCommand();
		phaseCommand = new PhaseCommand();
		patternCommand = new PatternCommand();
		dbmanagementCommand = new DBManagementCommand();
		
		fixedTimePlan = new OwnFixedTimeControlPlan();
		fixedTimePlan.phaseInfo = new Vector<OwnFixedTimePhaseConfig>();
		actuatedPlan = new OwnActuatedControlPlan();
		actuatedPlan.phaseInfo = new Vector<OwnActuatedPhaseConfig>();
		lineCoordinatePlan = new OwnLineCoordinateControlPlan();
		lineCoordinatePlan.phaseInfo = new Vector<OwnLineCoordinatePhaseConfig>();
		resCode = 0;
		
		max_ntcip_ft_plans =64;
		max_ntcip_actuated_plans =64;
		max_ntcip_coordinate_plans =64;
		ntcip_ft_plan_start_no =1;
		ntcip_actuated_plan_start_no =65;
		ntcip_coordinate_plan_start_no =129;
	}

	public boolean ntcipSetOutputConfig()
	{
		int n_ph_no = 0;
		int i, j,k;
		int m_ch,idx;
		for (i = 0; i < 4; i++) {
			for (j = 0; j < 8; j++) {
				if (output_map[i][j]!=0) 
				{
					if (output_map[i][j]==1 || output_map[i][j]==2||output_map[i][j]==3||output_map[i][j]==6)
					{
						n_ph_no++;
						channelCommand.channelControlSource[i*8+j] = (byte) n_ph_no;
						channelCommand.channelControlType[i*8+j] = 2;
						phaseCommand.phaseOptions[n_ph_no-1] = 1;
					}
					
				} else
					channelCommand.channelControlSource[i * 8 + j] = 0;
			}
			//printf(";");
		}
		//printf("\n");

		for (i=0;i<4;i++)
			for (j=0;j<8;j++)
			{
				if (output_map[i][j]!=0)
				{
					if (output_map[i][j]==4)
					{
						if (i==0)
							idx = 3;
						else
							idx = i-1;
						m_ch = 0;
						for (k=0;k<8;k++)
							if   (output_map[idx][k]==1)
								m_ch =  idx*8+k+1;
						if (m_ch==0)
							for (k=0;k<8;k++)
								if  (output_map[idx][k]==2)
									m_ch =  idx*8+k+1;
						if (m_ch==0){
							System.out.println("ped phase is 0, i="+i+",j="+j+",idx="+idx);
							resCode = 1;
							return false;
						}
						channelCommand.channelControlType[i*8+j] = 3;//pedestrian
						channelCommand.channelControlSource[i*8+j] = channelCommand.channelControlSource[m_ch-1];
						
					} else if (output_map[i][j]==5)
					{
						idx=i;
						m_ch = 0;
						for (k=0;k<8;k++)
							if  (output_map[idx][k]==1)
								m_ch =  idx*8+k+1;
						if (m_ch==0)
							for (k=0;k<8;k++)
								if  (output_map[idx][k]==2)
									m_ch =  idx*8+k+1;
						if (m_ch==0){
							System.out.println("ped phase is 0, i="+i+",j="+j+",idx="+idx);
							resCode = 2;
							return false;
						}
						channelCommand.channelControlType[i*8+j] = 1; // bike
						channelCommand.channelControlSource[i*8+j] = channelCommand.channelControlSource[m_ch-1];
						
					}
					
				}
			}

			
		for (i = n_ph_no; i < phaseCommand.maxPhases; i++)
			phaseCommand.phaseOptions[i] = 0;
		

		for (i = 0; i < channelCommand.maxChannels; i++) {
			channelCommand.channelDim[i] = 0;
			channelCommand.channelFlash[i] = 0;
		}

		for (i = 0; i < channelCommand.maxChannels; i++) 
			channelCommand.setChannelTableParams(i+1);
		
		
		for (i = 0; i < phaseCommand.maxPhases; i++)
			phaseCommand.setPhaseTableParams(i+1);
		
		return true;
	}
	
	public boolean ntcipInitOutputConfig()
	{
		int n_ph_no = 0;
		int i, j,k;
		int m_ch,idx;
		for (i = 0; i < 4; i++) {
			for (j = 0; j < 8; j++) {
				if (output_map[i][j]!=0) 
				{
					if (output_map[i][j]==1 || output_map[i][j]==2||output_map[i][j]==3||output_map[i][j]==6)
					{
						n_ph_no++;
						channelCommand.channelControlSource[i*8+j] = (byte) n_ph_no;
						channelCommand.channelControlType[i*8+j] = 2;
						phaseCommand.phaseOptions[n_ph_no-1] = 1;
					}
					
				} else
					channelCommand.channelControlSource[i * 8 + j] = 0;
			}
			//printf(";");
		}
		//printf("\n");

		for (i=0;i<4;i++)
			for (j=0;j<8;j++)
			{
				if (output_map[i][j]!=0)
				{
					if (output_map[i][j]==4)
					{
						if (i==0)
							idx = 3;
						else
							idx = i-1;
						m_ch = 0;
						for (k=0;k<8;k++)
							if   (output_map[idx][k]==1)
								m_ch =  idx*8+k+1;
						if (m_ch==0)
							for (k=0;k<8;k++)
								if  (output_map[idx][k]==2)
									m_ch =  idx*8+k+1;
						if (m_ch==0){
							System.out.println("ped phase is 0, i="+i+",j="+j+",idx="+idx);
							resCode = 1;
							return false;
						}
						channelCommand.channelControlType[i*8+j] = 3;//pedestrian
						channelCommand.channelControlSource[i*8+j] = channelCommand.channelControlSource[m_ch-1];
						
					} else if (output_map[i][j]==5)
					{
						idx=i;
						m_ch = 0;
						for (k=0;k<8;k++)
							if  (output_map[idx][k]==1)
								m_ch =  idx*8+k+1;
						if (m_ch==0)
							for (k=0;k<8;k++)
								if  (output_map[idx][k]==2)
									m_ch =  idx*8+k+1;
						if (m_ch==0){
							System.out.println("ped phase is 0, i="+i+",j="+j+",idx="+idx);
							resCode = 2;
							return false;
						}
						channelCommand.channelControlType[i*8+j] = 1; // bike
						channelCommand.channelControlSource[i*8+j] = channelCommand.channelControlSource[m_ch-1];
						
					}
					
				}
			}

			
		for (i = n_ph_no; i < phaseCommand.maxPhases; i++)
			phaseCommand.phaseOptions[i] = 0;
		

		for (i = 0; i < channelCommand.maxChannels; i++) {
			channelCommand.channelDim[i] = 0;
			channelCommand.channelFlash[i] = 0;
		}

//		for (i = 0; i < channelCommand.maxChannels; i++) 
//			channelCommand.setChannelTableParams(i+1);
//		
//		
//		for (i = 0; i < phaseCommand.maxPhases; i++)
//			phaseCommand.setPhaseTableParams(i+1);
		
		return true;
	}
	
	
	private boolean checkOutputConfig()
	{
		int t_no=0,l_no=0,r_no=0,ped_no=0,bike_no=0,to_no=0;
		int i,j;
		
		for (i=0;i<4;i++) 
		{
			t_no=0;l_no=0;r_no=0;ped_no=0;bike_no=0;to_no=0;
			for (j=0;j<8;j++)
			{
				if (output_map[i][j]!=0)
				{
					switch (output_map[i][j]) 
					{
						case 1: 
							t_no++;
							break;
						case 2:
							l_no++;
							break;
						case 3:
							r_no++;
							break;
						case 4:
							ped_no++;
							break;
						case 5:
							bike_no++;
							break;
						case 6:
							to_no++;
							break;
					}
				}
			}
			if (t_no>1 || l_no>1 )
			{
				resCode = 3;
				System.out.println("channel config error, too much through or left in direction+"+(i+1)+"!");
				return false;
			};
			if ((ped_no>0 || bike_no>0)&& t_no==0 && l_no==0)
			{
				resCode = 4;
				System.out.println("neither through nor left for bike or pedestriaon in direction+"+(i+1)+"!");
				return false;
			}
		}
		return true;
	}
	
	
	private boolean outputIsPermit(int out_no, byte out_status[]) {
		if ((out_status[(out_no - 1) / 8] & (1 << ((out_no - 1) % 8)))!=0)
			return true;
		else
			return false;
	}
	
	public boolean fixedTimePlan2Ntcip() {
		int i, j, k;
		int pat_no;
		byte[] out_status, pre_out_status=null, next_out_status=null;
		int out_no, n_ph_no, ring_no, m_ring = 0;
		OwnFixedTimePhaseConfig phConfig;
		pat_no = planNumber;
		int n_pat_no = pat_no;

		if (checkOutputConfig()==false)
			return false;
		
		phaseCommand.clear();
		patternCommand.clearOnePattern(n_pat_no);
		patternCommand.patternSplitNumber[n_pat_no - 1] = n_pat_no;
		patternCommand.patternSequenceNumber[n_pat_no - 1] = n_pat_no;
		patternCommand.patternCycleTime[n_pat_no - 1] = 0;

		for (i = 0; i < fixedTimePlan.phaseNumber; i++) 
		{
			ring_no = 0;
			phConfig = fixedTimePlan.phaseInfo.get(i);
			out_status = phConfig.output;
			if (i > 0)
				pre_out_status = fixedTimePlan.phaseInfo.get(i-1).output;
			if (i < fixedTimePlan.phaseNumber - 1)
				next_out_status
						= fixedTimePlan.phaseInfo.get(i+1).output;

			patternCommand.patternCycleTime[n_pat_no - 1] += phConfig.PhaseGreenTime + phConfig.YellowTime
					+ phConfig.RedTime;
			for (j = 0; j < 4; j++)
				for (k = 0; k < 8; k++) 
				{
					if ((out_status[j] & (1 << k))!=0) 
					{
						if (output_map[j][k] == 1 || output_map[j][k] == 2
							|| output_map[j][k] == 3 || output_map[j][k] == 6) 
						{
							out_no = j * 8 + k + 1;
							n_ph_no = channelCommand.channelControlSource[j * 8 + k];
							ring_no++;
							patternCommand.splitTime[n_pat_no - 1][n_ph_no - 1] += phConfig.PhaseGreenTime
									+ phConfig.YellowTime + phConfig.RedTime;
							patternCommand.sequenceData[n_pat_no - 1][ring_no - 1][i] = (byte) n_ph_no;
							if (i == fixedTimePlan.phaseNumber - 1
									|| outputIsPermit(out_no, next_out_status) == false) {
								phaseCommand.phaseYellowChange[n_ph_no - 1] = (byte) (phConfig.YellowTime * 10);
								phaseCommand.phaseRedClear[n_ph_no - 1] = (byte)(phConfig.RedTime * 10);
							}
							if (i == 0 || outputIsPermit(out_no, pre_out_status)==false) {
								phaseCommand.phaseWalk[n_ph_no - 1] = (byte)(phConfig.PedestrianGreenTime);
								phaseCommand.phasePedestrianClear[n_ph_no - 1]
										= (byte)(phConfig.PedestrianGreenFlashTime);
							}
						}
					}
				}
			if (m_ring < ring_no)
				m_ring = ring_no;
		}

		for (i = 0; i < m_ring; i++)
			patternCommand.sequenceDataLen[n_pat_no - 1][i]
					= fixedTimePlan.phaseNumber;

		return true;
	}
	
	
	private boolean sequenceIsEmpty(int seq_no) {
		if (patternCommand.sequenceDataLen[seq_no - 1][0] == 0)
			return true;
		return false;
	}

	private boolean splitIsEmpty(int spl_no) {
		int i;
		for (i = 0; i < phaseCommand.maxPhases; i++)
			if (patternCommand.splitTime[spl_no-1][i] != 0)
				return false;
		return true;
	}
	
	
	boolean ntcip2FixedTimePlan(int pat_no) {
		int i, j;
		int seq_no = patternCommand.patternSequenceNumber[pat_no - 1];
		int spl_no = patternCommand.patternSplitNumber[pat_no - 1];
		int cyc_time = patternCommand.patternCycleTime[pat_no - 1];
		byte[] t_splits = new byte[phaseCommand.maxPhases];
		int ph, ch, ph2;
		int t_cyc = 0;

		if (checkOutputConfig()==false){
			resCode = 1;
			return false;
		}

		if (seq_no == 0 || sequenceIsEmpty(seq_no)){
			resCode = 2;
			return false;
		}
		if (spl_no == 0 || splitIsEmpty(spl_no)){
			resCode = 3;
			return false;
		}

		//memset(&NtcipFTControlPlan, 0, sizeof(NtcipFTControlPlan));
		for (i = 0; i < phaseCommand.maxPhases; i++)
			t_splits[i] = patternCommand.splitTime[spl_no - 1][i];
		fixedTimePlan.phaseNumber = patternCommand.sequenceDataLen[seq_no - 1][0];
		fixedTimePlan.phaseInfo = new Vector<OwnFixedTimePhaseConfig>();
		
		for (i = 0; i < fixedTimePlan.phaseNumber; i++) {
			OwnFixedTimePhaseConfig phConfig =  new OwnFixedTimePhaseConfig();
			int min_t = 0, min_idx=0;
			for (j = 0; j < patternCommand.maxRings; j++) {
				ph = patternCommand.sequenceData[seq_no - 1][j][i];
				if (ph == 0)
					continue;
				if (t_splits[ph - 1] == 0){
					resCode = 4;
					return false;
				}
				if (min_t == 0 || min_t > t_splits[ph - 1]) {
					min_t = t_splits[ph - 1];
					min_idx = j;
				}

				ch = channelCommand.findVehChannelForPhase(ph);
				if (ch != 0)
					phConfig.output[(ch - 1) / 8] |= (1	<< ((ch - 1) % 8));
			}
			ph = patternCommand.sequenceData[seq_no - 1][min_idx][i];			
			phConfig.YellowTime = phaseCommand.phaseYellowChange[ph - 1] / 10;
			phConfig.RedTime = phaseCommand.phaseRedClear[ph - 1] / 10;
			phConfig.PhaseGreenTime = t_splits[ph - 1] - phConfig.YellowTime	- phConfig.RedTime;
			for (j = 0; j < patternCommand.maxRings; j++) {
				ph2 = patternCommand.sequenceData[seq_no - 1][j][i];
				if (ph2 != 0) {
					ch = channelCommand.findBikeChannelForPhase(ph2);
					if (ch != 0 && (i == 0 || ph2 != patternCommand.sequenceData[seq_no - 1][j][i-1]))
						phConfig.output[(ch - 1) / 8] |= (1	<< ((ch - 1) % 8));
					ch = channelCommand.findPedChannelForPhase(ph2);
					if (ch != 0 && (i == 0 || ph2 != patternCommand.sequenceData[seq_no - 1][j][i - 1])) {
						phConfig.output[(ch - 1) / 8] |= (1	<< ((ch - 1) % 8));
						phConfig.PedestrianGreenTime = phaseCommand.phaseWalk[ph2- 1];
						phConfig.PedestrianGreenFlashTime
								= phConfig.PhaseGreenTime - phConfig.PedestrianGreenTime;
					}
					if (j != min_idx)
						t_splits[ph2 - 1] -= t_splits[ph - 1];
				}
			}
			t_cyc += t_splits[ph - 1];
			t_splits[ph - 1] = 0;
  			fixedTimePlan.phaseInfo.add(phConfig);
			//ped
		}

		if (t_cyc != cyc_time){
			resCode = 5;
			return false;
		}
		for (i = 0; i < phaseCommand.maxPhases; i++)
			if (t_splits[i] != 0){
				resCode = 6;
				return false;
			}

		return true;
	}
	
	public boolean ntcipGetFixedTimePlan(int p_no)
	{
		boolean res;
		int i;
		
		res = patternCommand.getPatternTableParams(p_no);
		if (res==false)
			return false;
		res =patternCommand.getSequenceTableParams(p_no);
		if (res==false)
			return false;
		res = patternCommand.getSplitTableParams(p_no);
		if (res==false)
			return false;
		
		for (i=0;i<phaseCommand.maxPhases;i++){
			res = phaseCommand.getPhaseTableParams(i+1);
			if (res==false)
				return false;
		}
		
		res = ntcip2FixedTimePlan(p_no);
		if (res==false)
			return false;
		
		return true;
		
	}
	
	public boolean ntcipSetFixedTimePlan()
	{
		int i;
		try {
			if (fixedTimePlan2Ntcip()==false)
				return false;
			for (i=0;i<phaseCommand.maxPhases;i++)
				phaseCommand.setPhaseTableParams(i+1);
			patternCommand.setPatternTableParams(planNumber);
			patternCommand.setSequenceTableParams(planNumber);
			patternCommand.setSplitTableParams(planNumber);
			dbmanagementCommand.dbOperation();
		} catch (Exception e)
		{
			e.printStackTrace();
			return false;
			
		}
			
		return true;
	}
	
	
	boolean actuatedPlan2Ntcip() {
		int i, j, k;
		byte[] out_status,  pre_out_status =null;
		int out_no, n_ph_no, ring_no, m_ring = 0;
		OwnActuatedPhaseConfig phConfig;
		
		int pat_no = planNumber;
		int n_pat_no = pat_no + ntcip_actuated_plan_start_no - 1;

		if (checkOutputConfig() == false){
			resCode = 1;
			return false;
		}
				
		phaseCommand.clear();
		patternCommand.clearOnePattern(n_pat_no);
		patternCommand.patternSplitNumber[n_pat_no - 1] =  n_pat_no;
		patternCommand.patternSequenceNumber[n_pat_no - 1] =  n_pat_no;
		patternCommand.patternCycleTime[n_pat_no - 1] = 0;
		
		for (i = 0; i < actuatedPlan.phaseNumber; i++) {
			ring_no = 0;
			phConfig = actuatedPlan.phaseInfo.get(i);
			out_status = phConfig.output;
			if (i > 0)
				pre_out_status
						= actuatedPlan.phaseInfo.get(i - 1).output;
//			if (i < actuatedPlan.phaseNumber - 1)
//				next_out_status
//						= actuatedPlan.phaseInfo.get(i + 1).output;

			patternCommand.patternCycleTime[n_pat_no - 1] += phConfig.MinimumGreen + phConfig.YellowTime
					+ phConfig.RedTime; // no use/
			for (j = 0; j < 4; j++)
				for (k = 0; k < 8; k++) {
					if ((out_status[j] & (1 << k))!=0) {
						if (output_map[j][k] == 1 || output_map[j][k] == 2
								|| output_map[j][k] == 3 || output_map[j][k] == 6) {
							out_no = j * 8 + k + 1;
							n_ph_no = channelCommand.channelControlSource[j * 8 + k];
							ring_no++;
							//splitTime[pat_no-1][n_ph_no-1] +=  phConfig->green + phConfig->yellow + phConfig->allred;
							patternCommand.sequenceData[n_pat_no - 1][ring_no - 1][i] = (byte) n_ph_no;
							if (i == 0 || outputIsPermit(out_no, pre_out_status)== false) {
								phaseCommand.phaseMinimumGreen[n_ph_no - 1] = (byte) phConfig.MinimumGreen;
								phaseCommand.phaseMaximum1[n_ph_no - 1] = (byte) phConfig.MaximumGreen;
								phaseCommand.phasePassage[n_ph_no - 1] = (byte) (phConfig.InductionInterval*10);
								phaseCommand.phaseYellowChange[n_ph_no - 1] = (byte) (phConfig.YellowTime* 10);
								phaseCommand.phaseRedClear[n_ph_no - 1] = (byte) (phConfig.RedTime * 10);
								phaseCommand.phaseWalk[n_ph_no - 1] = (byte) phConfig.PedestrianGreenTime;
								phaseCommand.phasePedestrianClear[n_ph_no - 1]= (byte) phConfig.PedestrianGreenFlashTime;
							} else {
								phaseCommand.phaseYellowChange[n_ph_no - 1] = (byte) phConfig.YellowTime;
								phaseCommand.phaseRedClear[n_ph_no - 1] = (byte) phConfig.RedTime;
							}
						}
					}
				}
			if (m_ring < ring_no)
				m_ring = ring_no;
		}

		for (i = 0; i < m_ring; i++)
			patternCommand.sequenceDataLen[n_pat_no - 1][i]
					= actuatedPlan.phaseNumber;

		return true;

	}
	
	boolean ntcip2ActuatedPlan(int pat_no) {
		int i, j;
		int seq_no = patternCommand.patternSequenceNumber[pat_no - 1];
		int ph, ch;

		if (checkOutputConfig()==false){
			resCode =1;
			return false;
		}
		
		if (seq_no == 0 || sequenceIsEmpty(seq_no)){
			resCode =2;
			return false;
		}
		
		actuatedPlan.phaseNumber = patternCommand.sequenceDataLen[seq_no - 1][0];
		actuatedPlan.phaseInfo = new Vector<OwnActuatedPhaseConfig>();
		for (i = 0; i < actuatedPlan.phaseNumber; i++) {
			OwnActuatedPhaseConfig phConfig = new OwnActuatedPhaseConfig();
			for (j = 0; j < patternCommand.maxRings; j++) {
				ph = patternCommand.sequenceData[seq_no - 1][j][i];
				if (ph == 0)
					continue;
				ch = channelCommand.findVehChannelForPhase(ph);
				if (ch != 0) {
					phConfig.MinimumGreen = phaseCommand.phaseMinimumGreen[ph - 1];
					phConfig.MaximumGreen = phaseCommand.phaseMaximum1[ph - 1];
					phConfig.InductionInterval = phaseCommand.phasePassage[ph - 1] / 10;
					phConfig.YellowTime = phaseCommand.phaseYellowChange[ph - 1] / 10;
					phConfig.RedTime = phaseCommand.phaseRedClear[ph- 1] / 10;
					phConfig.output[(ch - 1) / 8]|= (1 << ((ch - 1) % 8));
					ch = channelCommand.findBikeChannelForPhase(ph);
					if (ch != 0)
						phConfig.output[(ch - 1) / 8]|= (1 << ((ch - 1) % 8));
					ch = channelCommand.findPedChannelForPhase(ph);
					if (ch != 0) {
						phConfig.output[(ch - 1) / 8] |= (1 << ((ch - 1) % 8));
						phConfig.PedestrianGreenTime = phaseCommand.phaseWalk[ph - 1];
						phConfig.PedestrianGreenFlashTime
								= phConfig.MinimumGreen - phConfig.PedestrianGreenTime;
					}
				}
			}
			actuatedPlan.phaseInfo.add(phConfig);
		}

		return true;
	}

	public boolean ntcipGetActuatedPlan(int p_no)
	{
		boolean res;
		int n_no = p_no+ntcip_actuated_plan_start_no-1;
		int i;
		
		res = patternCommand.getPatternTableParams(n_no);
		if (res==false)
			return false;
		res =patternCommand.getSequenceTableParams(n_no);
		if (res==false)
			return false;
		res = patternCommand.getSplitTableParams(n_no);
		if (res==false)
			return false;
		for (i=0;i<phaseCommand.maxPhases;i++){
			res = phaseCommand.getPhaseTableParams(i+1);
			if (res==false)
				return false;
		}
		res = ntcip2ActuatedPlan(n_no);
		if (res==false)
			return false;
		
		return true;
		
	}
	
	public boolean ntcipSetActuatedPlan()
	{
		int i,n_no;
		try {
			if (actuatedPlan2Ntcip()==false)
				return false;
			for (i=0;i<phaseCommand.maxPhases;i++)
				phaseCommand.setPhaseTableParams(i+1);
			n_no = planNumber + ntcip_actuated_plan_start_no-1;
			patternCommand.setPatternTableParams(n_no);
			patternCommand.setSequenceTableParams(n_no);
			patternCommand.setSplitTableParams(n_no);
			dbmanagementCommand.dbOperation();
		} catch (Exception e)
		{
			e.printStackTrace();
			return false;
			
		}
			
		return true;
	}
	
	
	boolean ntcip2LineCoordinatePlan(int pat_no) {
		int i, j;
		int seq_no = patternCommand.patternSequenceNumber[pat_no - 1];
		int spl_no = patternCommand.patternSplitNumber[pat_no - 1];
		int cyc_time = patternCommand.patternCycleTime[pat_no - 1];
		byte[] t_splits = new byte[phaseCommand.maxPhases];
		int ph, ch, ph2;
		int t_cyc = 0;

		if (checkOutputConfig()==false){
			resCode = 1;
			return false;
		}

		if (seq_no == 0 || sequenceIsEmpty(seq_no)){
			resCode = 2;
			return false;
		}
		if (spl_no == 0 || splitIsEmpty(spl_no)){
			resCode = 3;
			return false;
		}

		//memset(&NtcipFTControlPlan, 0, sizeof(NtcipFTControlPlan));
		for (i = 0; i < phaseCommand.maxPhases; i++)
			t_splits[i] = patternCommand.splitTime[spl_no - 1][i];
		lineCoordinatePlan.phaseNumber = patternCommand.sequenceDataLen[seq_no - 1][0];
		lineCoordinatePlan.phaseInfo = new Vector<OwnLineCoordinatePhaseConfig>();
		
		for (i = 0; i < lineCoordinatePlan.phaseNumber; i++) {
			OwnLineCoordinatePhaseConfig phConfig =  new OwnLineCoordinatePhaseConfig();
			int min_t = 0, min_idx=0;
			for (j = 0; j < patternCommand.maxRings; j++) {
				ph = patternCommand.sequenceData[seq_no - 1][j][i];
				if (ph == 0)
					continue;
				if (t_splits[ph - 1] == 0){
					resCode = 4;
					return false;
				}
				if (min_t == 0 || min_t > t_splits[ph - 1]) {
					min_t = t_splits[ph - 1];
					min_idx = j;
				}

				ch = channelCommand.findVehChannelForPhase(ph);
				if (ch != 0){
					phConfig.output[(ch - 1) / 8] |= (1	<< ((ch - 1) % 8));
					if (patternCommand.splitCoordPhase[spl_no - 1][ph - 1]==1) {
						phConfig.CoordinationPhase = true;
						phConfig.PhaseDifference = patternCommand.patternOffsetTime[pat_no - 1];
					}
				}
			}
			ph = patternCommand.sequenceData[seq_no - 1][min_idx][i];			
			phConfig.YellowTime = phaseCommand.phaseYellowChange[ph - 1] / 10;
			phConfig.RedTime = phaseCommand.phaseRedClear[ph - 1] / 10;
			phConfig.PhaseGreenTime = t_splits[ph - 1] - phConfig.YellowTime	- phConfig.RedTime;
			for (j = 0; j < patternCommand.maxRings; j++) {
				ph2 = patternCommand.sequenceData[seq_no - 1][j][i];
				if (ph2 != 0) {
					ch = channelCommand.findBikeChannelForPhase(ph2);
					if (ch != 0 && (i == 0 || ph2 != patternCommand.sequenceData[seq_no - 1][j][i-1]))
						phConfig.output[(ch - 1) / 8] |= (1	<< ((ch - 1) % 8));
					ch = channelCommand.findPedChannelForPhase(ph2);
					if (ch != 0 && (i == 0 || ph2 != patternCommand.sequenceData[seq_no - 1][j][i - 1])) {
						phConfig.output[(ch - 1) / 8] |= (1	<< ((ch - 1) % 8));
						phConfig.PedestrianGreenTime = phaseCommand.phaseWalk[ph2- 1];
						phConfig.PedestrianGreenFlashTime
								= phConfig.PhaseGreenTime - phConfig.PedestrianGreenTime;
					}
					if (j != min_idx)
						t_splits[ph2 - 1] -= t_splits[ph - 1];
				}
			}
			t_cyc += t_splits[ph - 1];
			t_splits[ph - 1] = 0;
			lineCoordinatePlan.phaseInfo.add(phConfig);
			//ped
		}

		if (t_cyc != cyc_time){
			resCode = 5;
			return false;
		}
		for (i = 0; i < phaseCommand.maxPhases; i++)
			if (t_splits[i] != 0){
				resCode = 6;
				return false;
			}

		return true;
	}
	
	
	public boolean lineCoordinatePlan2Ntcip() {
		int i, j, k;
		//int pat_no;
		byte[] out_status, pre_out_status=null, next_out_status=null;
		int out_no, n_ph_no, ring_no, m_ring = 0;
		OwnLineCoordinatePhaseConfig phConfig;
		//pat_no = planNumber;
		int n_pat_no = planNumber + ntcip_coordinate_plan_start_no-1;

		if (checkOutputConfig()==false)
			return false;
		
		phaseCommand.clear();
		patternCommand.clearOnePattern(n_pat_no);
		patternCommand.patternSplitNumber[n_pat_no - 1] = n_pat_no;
		patternCommand.patternSequenceNumber[n_pat_no - 1] = n_pat_no;
		patternCommand.patternCycleTime[n_pat_no - 1] = 0;
		for (i = 0; i < phaseCommand.maxPhases; i++)
			patternCommand.splitCoordPhase[n_pat_no - 1][i] = 0;
		
		for (i = 0; i < lineCoordinatePlan.phaseNumber; i++) 
		{
			ring_no = 0;
			phConfig = lineCoordinatePlan.phaseInfo.get(i);
			out_status = phConfig.output;
			if (i > 0)
				pre_out_status = lineCoordinatePlan.phaseInfo.get(i-1).output;
			if (i < lineCoordinatePlan.phaseNumber - 1)
				next_out_status
						= lineCoordinatePlan.phaseInfo.get(i+1).output;

			if (phConfig.CoordinationPhase)
				patternCommand.patternOffsetTime[n_pat_no - 1] =  phConfig.PhaseDifference;
			patternCommand.patternCycleTime[n_pat_no - 1] += phConfig.PhaseGreenTime + phConfig.YellowTime
					+ phConfig.RedTime;
			for (j = 0; j < 4; j++)
				for (k = 0; k < 8; k++) 
				{
					if ((out_status[j] & (1 << k))!=0) 
					{
						if (output_map[j][k] == 1 || output_map[j][k] == 2
							|| output_map[j][k] == 3 || output_map[j][k] == 6) 
						{
							out_no = j * 8 + k + 1;
							n_ph_no = channelCommand.channelControlSource[j * 8 + k];
							ring_no++;
							patternCommand.splitTime[n_pat_no - 1][n_ph_no - 1] += phConfig.PhaseGreenTime
									+ phConfig.YellowTime + phConfig.RedTime;
							patternCommand.sequenceData[n_pat_no - 1][ring_no - 1][i] = (byte) n_ph_no;
							if (i == lineCoordinatePlan.phaseNumber - 1
									|| outputIsPermit(out_no, next_out_status) == false) {
								phaseCommand.phaseYellowChange[n_ph_no - 1] = (byte) (phConfig.YellowTime * 10);
								phaseCommand.phaseRedClear[n_ph_no - 1] = (byte)(phConfig.RedTime * 10);
							}
							if (i == 0 || outputIsPermit(out_no, pre_out_status)==false) {
								phaseCommand.phaseWalk[n_ph_no - 1] = (byte)(phConfig.PedestrianGreenTime);
								phaseCommand.phasePedestrianClear[n_ph_no - 1]
										= (byte)(phConfig.PedestrianGreenFlashTime);
							}
							if (phConfig.CoordinationPhase)
								patternCommand.splitCoordPhase[n_pat_no - 1][n_ph_no - 1] = 1;
						}
					}
				}
			if (m_ring < ring_no)
				m_ring = ring_no;
		}

		for (i = 0; i < m_ring; i++)
			patternCommand.sequenceDataLen[n_pat_no - 1][i]
					= lineCoordinatePlan.phaseNumber;

		return true;
	}
	
	public boolean ntcipGetLineCoordinatePlan(int p_no)
	{
		boolean res;
		int n_no = p_no+ntcip_coordinate_plan_start_no-1;
		int i;
		
		res = patternCommand.getPatternTableParams(n_no);
		if (res==false)
			return false;
		res =patternCommand.getSequenceTableParams(n_no);
		if (res==false)
			return false;
		res = patternCommand.getSplitTableParams(n_no);
		if (res==false)
			return false;
		for (i=0;i<phaseCommand.maxPhases;i++){
			res = phaseCommand.getPhaseTableParams(i+1);
			if (res==false)
				return false;
		}
		res = ntcip2LineCoordinatePlan(n_no);
		if (res==false)
			return false;
		
		return true;
		
	}
	
	public boolean ntcipSetLineCoordinatedPlan()
	{
		int i,n_no;
		try {
			if (lineCoordinatePlan2Ntcip()==false)
				return false;
			for (i=0;i<phaseCommand.maxPhases;i++)
				phaseCommand.setPhaseTableParams(i+1);
			n_no = planNumber + ntcip_coordinate_plan_start_no-1;
			patternCommand.setPatternTableParams(n_no);
			patternCommand.setSequenceTableParams(n_no);
			patternCommand.setSplitTableParams(n_no);
			dbmanagementCommand.dbOperation();
		} catch (Exception e)
		{
			e.printStackTrace();
			return false;
			
		}
			
		return true;
	}
	
	

	public class OwnFixedTimePhaseConfig
	{
		public int PhaseGreenTime;
		public int GreenFlashTime;
		public int YellowTime;
		public int RedTime;
		public int PedestrianSlowTime;
		public int PedestrianEarlyTime;
		public int PedestrianGreenTime;
		public int PedestrianGreenFlashTime;
				
		public byte[] output;
		public boolean PedestrianButtonActivated;
		
		public OwnFixedTimePhaseConfig()
		{
			output = new byte[4];
		}
		
	}
	
	public class OwnActuatedPhaseConfig
	{
		public int GreenFlashTime;
		public int YellowTime;
		public int RedTime;
		public int PedestrianSlowTime;
		public int PedestrianEarlyTime;
		public int PedestrianGreenTime;
		public int PedestrianGreenFlashTime;
		
		public int MinimumGreen;
		public int MaximumGreen;
		public int InductionInterval;
		
		
		public byte output[];
		public boolean PedestrianButtonActivated;
		
		public OwnActuatedPhaseConfig()
		{
			output = new byte[4];
		}
		
	}
	
	public class OwnLineCoordinatePhaseConfig
	{
		public int PhaseGreenTime;
		public int GreenFlashTime;
		public int YellowTime;
		public int RedTime;
		public int PedestrianSlowTime;
		public int PedestrianEarlyTime;
		public int PedestrianGreenTime;
		public int PedestrianGreenFlashTime;
		
		public boolean CoordinationPhase;
		public int PhaseDifference;
		
		public byte output[];
		public boolean PedestrianButtonActivated;
		
		public OwnLineCoordinatePhaseConfig()
		{
			output = new byte[4];
		}
		
	}

	public class OwnFixedTimeControlPlan 
	{
		public int phaseNumber;
		public Vector<OwnFixedTimePhaseConfig> phaseInfo;
	}

	public class OwnActuatedControlPlan 
	{
		public int phaseNumber;
		public Vector<OwnActuatedPhaseConfig> phaseInfo;
	}
	
	public class OwnLineCoordinateControlPlan 
	{
		public int phaseNumber;
		public Vector<OwnLineCoordinatePhaseConfig> phaseInfo;
	}


	
	
}

