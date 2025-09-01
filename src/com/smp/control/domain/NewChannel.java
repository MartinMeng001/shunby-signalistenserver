package com.smp.control.domain;

public class NewChannel {
	
	public NewChannel()
	{	}
		private String Direction; //通道方向
		private String Light;     //通道转向

		public String getDirection() {
			return Direction;
		}
		public void setDirection(String direction) {
			Direction = direction;
		}
		public String getLight() {
			return Light;
		}
		public void setLight(String light) {
			Light = light;
		}
		public NewChannel(String Direction,String Light)
		{	this.Direction=Direction;
			this.Light=Light;	
		}
		
		@Override
		public boolean equals(Object obj) {
			// TODO Auto-generated method stub
			//return super.equals(obj);
			if (this == obj)
			{
				return true;
			}
			if (obj != null &&
				obj.getClass() == NewChannel.class)
			{
				NewChannel temp = (NewChannel)obj;
				return this.getDirection().equals(temp.getDirection())
					&& this.getLight().equals(temp.getLight());
			}
			return false;
		}
	}                            