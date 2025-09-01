package com.smp2.annuniatorService.toolsZX;

public class RequestMessage {
	public RequestMessage()
    {
        Version = "1.0";
        Type = "REQUEST";
        Body = new RequestCmdOperationBase();
    }
    public String Version;
    public String Token;
    public String From;
    public String To;
    public String Type;
    public String Seq;//20210518103812001xxx   20位 年月日时分秒毫秒（3位）随机数 （3位）
    public RequestCmdOperationBase Body;
}
