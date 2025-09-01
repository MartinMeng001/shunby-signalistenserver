package com.smp.common;

import org.quartz.SchedulerException;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.scheduling.quartz.SchedulerFactoryBean;

public class QuartzSchedulerManager extends SchedulerFactoryBean implements DisposableBean {
    
    @Override
    public void destroy() {
        // 确保等待所有作业完成
        try {
			if (getScheduler() != null && !getScheduler().isShutdown()) {
			    getScheduler().shutdown(true);
			}
			super.destroy();
		} catch (SchedulerException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}    
    }
}
