package template.threadMonitor;

import dataServer.mqtt.MqttExchangeSvr;

public class ThreadRebootable implements Runnable {
    // 线程管理
    private static int ThreadCounts=0;	// 用于表现当前线程运行的数量，当线程启动时+1，线程终止时-1
    public static void ThreadStopCounts() {
        if(ThreadCounts<0) {
            System.out.println("Error:ThreadCounts < 0");
        }else {
            if(ThreadCounts>0)ThreadCounts--;
        }
        //System.out.println("current Counts = "+ThreadCounts);
    }
    // 线程参数
    private boolean running = true;
    private ThreadProcess process=null;
    public ThreadRebootable() {

    }
    public ThreadRebootable(ThreadProcess process) {
        this.process = process;
    }
    public void stop() {
        running = false;
    }

    @Override
    public void run() {
        // TODO Auto-generated method stub
        if(process==null) {
            System.out.println("Thread:无效的线程，退出");
            return;
        }
        ThreadCounts++;
        // System.out.println("Thread run Count="+ThreadCounts);
        try {
            process.init();
        }catch(Exception e) {
            System.out.println("Thread:线程初始化时发生异常，重启");
            e.printStackTrace();
            running=false;
            restartThread();
            return;
        }
        while(running) {
            try {
                process.run();
//					byte[] aa = {1,2};
//					aa[3]=4;

            }catch(Exception e) {
                System.out.println("Thread:线程发生异常，进行重启");
                e.printStackTrace();
                running=false;
//					byte[] bb = {1,2};
//					bb[3]=4;
                restartThread();
                break;
            }
        }
    }

    public void restartThread() {
    	try {
            ThreadStopCounts();
            
            // 添加诊断信息
            System.out.println("\n=== 线程重启诊断信息 ===");
            if (process instanceof MqttExchangeSvr) {
                System.out.println("正在重启MQTT交换服务线程");
                // 可以添加额外的MQTT特定诊断
            }
            
            process.close();
            Thread currentThrd = Thread.currentThread();
            currentThrd.interrupt();
            this.running=true;
            
            // 添加重启延迟，避免立即重启可能导致的问题
            System.out.println("等待5秒后重启线程...");
            Thread.sleep(5000);
            
            Thread newThread = new Thread(this);
            newThread.setUncaughtExceptionHandler((t1, e)->{
                System.out.println("Thread:2线程发生未处理的异常，进行重启...");
                e.printStackTrace();
                this.restartThread();
            });
            newThread.start();
            System.out.println("线程已重启");
        } catch(Exception e) {
            System.out.println("Thread:线程重启发生未处理的异常，程序关闭...");
            e.printStackTrace();
        }
    }
}
