package communicate.ownCommand;

import java.util.Vector;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;
import communicate.ownCommand.ownLaneDirection;

public class ownChannelConfigurationEntry extends ownCommandEntry {
   
	public ownChannelConfigurationEntry(byte[] deviceResultBuffer) 
	{
		super( ownCommandType.IndexOf(deviceResultBuffer[0]), ownOperationObject.ChannelConfiguration, deviceResultBuffer);
	}
	public ownChannelConfigurationEntry( ) 
	{
		this( new byte[] { (byte)ownCommandType.SetUpRequest.getIndex() } );
	}
	public Vector<ChannelConfiguration> channelConfigurationVector = new Vector<ChannelConfiguration>();
	public int GetChannelConfigurationVectorSize()
	{
		return channelConfigurationVector.size();
	}
	public ChannelConfiguration getChannelConfiguration()
	{
		return new ChannelConfiguration();
	}
	public class ChannelConfiguration
	{
		public ownDirectionLanesInfo northChanne= new ownDirectionLanesInfo(); 
		public ownDirectionLanesInfo eastChanne= new ownDirectionLanesInfo(); 
		public ownDirectionLanesInfo westChanne= new ownDirectionLanesInfo(); 
		public ownDirectionLanesInfo southChanne= new ownDirectionLanesInfo(); 
	}
	public class ownDirectionLanesInfo
	{		
		private ownLaneDirection laneDirection = new ownLaneDirection();

		public ownLaneDirection getLaneDirection() {
			return laneDirection;
		}

		public void setLaneDirection(ownLaneDirection laneDirection) {
			this.laneDirection = laneDirection;
		}

	}
}
