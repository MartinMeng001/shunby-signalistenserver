package com.smp2.annuniatorService.toolsZX;

public class CMD_Login extends RequestCmdOperationObject {
	public CMD_Login(String username, String pwd) {
		super("Login");
		Username = username;
		Password = pwd;
	}
	public String Username;
    public String Password;
}
