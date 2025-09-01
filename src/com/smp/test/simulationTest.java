package com.smp.test;

import com.smp.control.action.Simulation;
import com.smp.sysSet.serviceImpl.BasCrossService;


public class simulationTest {
  
	private Simulation test = new Simulation();
	public void SimulationBase() throws Exception {
		test.SimulationBase();
	}
	public void BeatSimulationBase() throws Exception {
		test.BeatSimulationBase();
	}
	
	public void test() throws Exception
	{
		BasCrossService basCrossservice = new BasCrossService();
		basCrossservice.findAll();
	}
}
