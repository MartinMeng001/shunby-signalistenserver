package communicate;

public class Annuniator_status_online {
	private boolean beOnline=false;
	private boolean be4GOnline=false;
	public void setOnline(boolean beOn)
	{
		beOnline=beOn;
	}
	public boolean getOnline()
	{
		return beOnline;
	}
	public void set4GOnline(boolean beOn) {
		be4GOnline=beOn;
	}
	public boolean get4GOnline() {
		return be4GOnline;
	}
}
