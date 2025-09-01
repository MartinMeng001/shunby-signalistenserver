package Monitor;


import java.util.HashSet;
import java.util.Set;

/**
 * BasRoad entity. @author MyEclipse Persistence Tools
 */

public class signalstatusmodel implements java.io.Serializable {

	// Fields

	private int sigid;
	private String status; 
	private String IP;
	// Constructors

	public String getIP() {
		return IP;
	}

	public void setIP(String iP) {
		IP = iP;
	}

	public int getSigid() {
		return sigid;
	}

	public void setSigid(int sigid) {
		this.sigid = sigid;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	/** default constructor */
	public signalstatusmodel() {
	}

	/** minimal constructor */
	
	public signalstatusmodel(int sigid, String status) {
		this.sigid = sigid;
		this.status = status;
	}

	public signalstatusmodel(String ip, String status) {
		this.IP = ip;
		this.status = status;
	}
}