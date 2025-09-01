package com.smp.common;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import org.quartz.Scheduler;
import org.quartz.SchedulerException;
import org.quartz.impl.StdSchedulerFactory;

public class QuartzContextListener implements ServletContextListener {
    
    @Override
    public void contextInitialized(ServletContextEvent sce) {
        // 初始化时不需要特殊处理
    }
    
    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        try {
            // 关闭所有的 Quartz 调度器
            Scheduler scheduler = StdSchedulerFactory.getDefaultScheduler();
            if (scheduler != null && !scheduler.isShutdown()) {
                scheduler.shutdown(true);
            }
        } catch (SchedulerException e) {
            // 记录错误但继续执行
        }
    }
}
