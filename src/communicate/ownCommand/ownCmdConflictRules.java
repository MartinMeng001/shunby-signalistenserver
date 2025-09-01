package communicate.ownCommand;

import java.net.DatagramPacket;
import java.util.Vector;

import communicate.ownCommand.ownConflictRulesEntry.ConflicRule;
import communicate.ownCommand.ownConflictRulesEntry.Direction;
import communicate.ownCommand.ownConflictRulesEntry.Lanes;
import communicate.smpCommunicate.ownSignal;

public class ownCmdConflictRules extends ownCommandBase {

	public ownCmdConflictRules(ownCommandType CommandType,
			ownOperationObject OperationObject) {
		super(CommandType, ownOperationObject.ConflictRules);
	}
	public ownCmdConflictRules(ownCommandType CommandType) {
		super(CommandType, ownOperationObject.ConflictRules);
	}
	// 方法
	public ownConflictRulesEntry getValue(ownCommunicateCore core,ownSignal signal) throws Exception {
		return (ownConflictRulesEntry) super.getValue(core, signal);
	}

	public ownConflictRulesSetAnswer setValue(ownCommunicateCore core,ownSignal signal, ownConflictRulesEntry Entry) throws Exception {
		return (ownConflictRulesSetAnswer) super.setValue(core, signal, Entry);
	}

	protected byte[] BuildCommandPackage() throws Exception {
		if (this.cmdType == ownCommandType.InquireRequest) {
			return new byte[] {
					(byte) ownCommandType.InquireRequest.getIndex(),
					(byte) this.getOperationObject().getIndex() };
		} else if (this.cmdType == ownCommandType.SetUpRequest) {
			ownConflictRulesEntry entry = (ownConflictRulesEntry) this.downloadEntry;
			
			Vector<Integer> buffer = new Vector<Integer>();
			buffer.add(this.getCommandType().getIndex());
			buffer.add(this.getOperationObject().getIndex());
			 
			for ( int i = 0; i < 128; i++ )
			{ 
				Direction	tmpMasterDirection=Direction.IndexOf((i) / 32);
				Lanes tmpMasterLights=Lanes.IndexOf((i%32) / 4);
				Direction	tmpValidDirection=Direction.IndexOf((i)%4);
				
				int v = 0;
				for(int j=1;j<=8;j++)
				{  
					Lanes tmpValidLights=Lanes.IndexOf(j-1);
					if(entry.IndexOf(tmpMasterDirection,tmpMasterLights,tmpValidDirection,tmpValidLights)>=0)
					{
						v = (int) (v | Math.round( Math.pow(2, j-1 ) ));
					}													
				} 				 
				buffer.add(v);
			}
			return ConvertToByteArray( buffer );
		} else {
			return super.BuildCommandPackage();
		}
	}

	protected ownCommandEntry BuildResult(DatagramPacket receivePacket)
			throws Exception {
		if (this.cmdType == ownCommandType.InquireRequest) {
			byte[] tmp = this.GetResultData(receivePacket); 
			
			ownConflictRulesEntry ret = new ownConflictRulesEntry(tmp);
			 
			if (ret.objType == ownCommandType.InquireSucceedAnswer) {
 
				for(int i=2;i<tmp.length;i++)
				{ 
					Direction	tmpMasterDirection=Direction.IndexOf((i-2)/32);
					Lanes tmpMasterLights=Lanes.IndexOf(((i-2)%32)/4);
					
					Direction	tmpValidDirection=Direction.IndexOf((i-2)%4);
					byte tmpbyte=(byte)( tmp[i] & 0xFF);
					
					for(int j=1;j<=8;j++)
					{
						boolean flag=BitValue(tmpbyte,j);
						if(flag)
						{ 
							ConflicRule t = ret.NewConflicRule();
							t.MasterDirection=tmpMasterDirection;
							t.MasterLight=tmpMasterLights;
							t.ValidDirection=tmpValidDirection;
							t.ValidLight=Lanes.IndexOf(j-1);;
							ret.ConflicRules.add( t );
						} 
					} 
				} 
				return ret;
			}

			return ret;
		} else if (this.cmdType == ownCommandType.SetUpRequest) {
			return new ownConflictRulesSetAnswer(this
					.GetResultData(receivePacket));
		} else {
			return super.BuildResult(receivePacket);
		}
	}
	protected boolean BitValue( int Values, int BitIndex )
	{
		long target = Math.round( Math.pow(2, BitIndex - 1) );
		return ( ( Values & target ) == target );
	}
}
