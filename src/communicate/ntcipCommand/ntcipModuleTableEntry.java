package communicate.ntcipCommand;

public class ntcipModuleTableEntry {
	
	public int moduleNumber;
	public int moduleDeviceNode;
	public int moduleMake;
	public int moduleModel;
	public int moduleVersion;
	public smp_moduleType moduleType;

	public enum smp_moduleType
	{
		other( 1 ), hardware( 2 ), sortware( 3 );
		
		private int idx;
		private smp_moduleType( int Index )
		{
			this.idx = Index;
		}
		
		public void setIndex( int index )
		{
			this.idx = index;
		}
		
		public int getIndex ( )
		{
			return this.idx;
		}
		
		public static  smp_moduleType IndexOf( int Index )
		{
			switch ( Index )
			{
				case 2 : return smp_moduleType.hardware;
				case 3 : return smp_moduleType.sortware;
				default : return smp_moduleType.other;
			}
		}

	}
	
}
