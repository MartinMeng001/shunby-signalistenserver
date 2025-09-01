package com.smp.test;

import java.util.HashSet;
import java.util.Set;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.FileSystemXmlApplicationContext;

import com.smp.sysSet.dalImpl.SignalexoutputDAO;
import com.smp.sysSet.domain.Signalexoutput;
import com.smp.sysSet.domain.Signalexoutputtime;

public class TestSingalOutput {

	protected void setUp() throws Exception {

	}

	public final void testAttachDirty() {
		ApplicationContext ctx = new FileSystemXmlApplicationContext("/WebRoot/WEB-INF/applicationContext.xml");
		SignalexoutputDAO tt =(SignalexoutputDAO)ctx.getBean("SignalexoutputDAO");
		Signalexoutput instance = tt.findById(9857);
		Signalexoutputtime output = new Signalexoutputtime();
		output.setEndhour(11);
		output.setEndminute(2);
		output.setEndsecond(2);
		output.setSignalexoutput(instance);
		output.setStarthour(2);
		output.setStartminute(23);
		output.setStartsecond(223);
		//output.setTimeid(null);
		Set signalexoutputtimes = new HashSet(0);
		signalexoutputtimes.add(output);
		instance.setSignalexoutputtimes(signalexoutputtimes);
		instance.setCode("4342");
		tt.update(instance);
	}

}
