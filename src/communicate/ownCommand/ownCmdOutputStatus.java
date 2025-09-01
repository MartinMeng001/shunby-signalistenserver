package communicate.ownCommand;

import java.net.DatagramPacket;

import communicate.smpCommunicate.ownSignal;


public class ownCmdOutputStatus extends ownCommandBase {

	private ownCmdOutputStatus(ownCommandType CommandType, ownOperationObject OperationObject) 
	{
		super( ownCommandType.InquireRequest, ownOperationObject.OutputStatus );
	}
	public ownCmdOutputStatus( ownCommandType CommandType ) 
	{
		super( CommandType, ownOperationObject.OutputStatus );
	}
	
	
	// 方法
	public ownOutputStatusEntry getValue( ownCommunicateCore core, ownSignal signal ) throws Exception
	{
		return (ownOutputStatusEntry)super.getValue(core, signal);
	}
	
	public void response( ownCommunicateCore core, ownSignal signal ) throws Exception
	{
		super.response(core, signal);
	}
	public void response( ownCommunicateCore core, String IPAddress, int Port ) throws Exception
	{
		super.response(core, IPAddress, Port );
	}

	
	protected ownCommandEntry BuildResult ( DatagramPacket receivePacket ) throws Exception
	{
		byte[] tmp = this.GetResultData( receivePacket );
		// 此处特殊，因为 ownOutputStatusEntry 即使查询返回对象又是主动上传对象，
		// 故将对象的生成部分放在对象内部完成
		return new ownOutputStatusEntry( tmp );
	}
}
