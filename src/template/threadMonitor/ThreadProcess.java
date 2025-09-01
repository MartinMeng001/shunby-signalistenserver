package template.threadMonitor;

public abstract class ThreadProcess {
    // 模板 - 功能初始化
    public abstract void init() throws Exception;
    // 模板 - 功能运行
    public abstract void run() throws Exception;
    // 模板 - 功能关闭
    public abstract void close() throws Exception;
}
