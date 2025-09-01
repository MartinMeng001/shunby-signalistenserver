package com.smp2.statusUnit.statusExtension.KernelStatus.NormalMode;

import java.util.Vector;

public class PhaseInfo {
	public int PhaseGreenTime;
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
	
	public boolean CoordinationPhase;
	public int PhaseDifference;
	public Vector<PhaseItem> phases=new Vector<PhaseItem>();
}
