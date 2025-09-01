package com.smp.test;

import org.springframework.context.ApplicationContext;

import com.smp.sysSet.action.SignaldayplanAction;

public class SingleCommunctionTest extends BaseActionTest  {
	private ApplicationContext ctx = null;
//	private CommunicateListenAction ca = null;
	private SignaldayplanAction sa = null;

	protected void setUp() throws Exception {
		super.setUp();
		ctx = getApplicationContext();
		//ca = new CommunicateListenAction();
		sa = new SignaldayplanAction();
	
	}

	public final void testListenSignal()throws Exception {
		// ca.ListenSignal();
	}
	 
	public final void testdayplan()throws Exception {
		sa.UpdatePhaseCode();
	}
}
