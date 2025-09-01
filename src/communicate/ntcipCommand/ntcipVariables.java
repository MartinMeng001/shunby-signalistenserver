package communicate.ntcipCommand;

import java.util.Vector;

import org.snmp4j.smi.Variable;


public class ntcipVariables extends Vector<ntcipVariable> {

	private static final long serialVersionUID = 1L;
	private int rowCount = 0;
	
	public int getRowCount() {
		return rowCount;
	}

	public void setRowCount(int rowCount) {
		this.rowCount = rowCount;
	}

	public ntcipVariables ()
	{
		
	}

	public static Variable getFirst( ntcipVariables values ) throws Exception
	{
		if ( values.size() > 0 )
		{
			return values.elementAt(0).getValue();
		}
		else
		{
			throw new Exception("ªÒ»° ß∞‹°£");
		}
	}
	
}
