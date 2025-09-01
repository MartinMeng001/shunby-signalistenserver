package com.smp.test;

//import org.apache.struts2.StrutsSpringTestCase;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.FileSystemXmlApplicationContext;

public class BaseActionTest {
	private ApplicationContext context = null;

	protected void setUp() throws Exception
	{
		//super.setUp();
		context = new FileSystemXmlApplicationContext(new String[]
		{ "WebRoot/WEB-INF/applicationContext.xml" });
	}

	public ApplicationContext getApplicationContext()
	{
		return context;
	}

}
