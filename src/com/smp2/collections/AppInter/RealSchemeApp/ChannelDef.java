package com.smp2.collections.AppInter.RealSchemeApp;

public enum ChannelDef {
    Ch_EastLeft("EastLeft", 1),
    Ch_EastGo("EastGo", 2),
    Ch_EastRight("EastRight", 3),
    Ch_EastBicycle("EastBicycle", 4),
    Ch_EastPedstrain("EastPedstrain", 5),
    Ch_WestLeft("WestLeft", 9),
    Ch_WestGo("WestGo", 10),
    Ch_WestRight("WestRight", 11),
    Ch_WestBicycle("WestBicycle", 12),
    Ch_WestPedstrain("WestPedstrain", 13),
    Ch_SouthLeft("SouthLeft", 17),
    Ch_SouthGo("SouthGo", 18),
    Ch_SouthRight("SouthRight", 19),
    Ch_SouthBicycle("SouthBicycle", 20),
    Ch_SouthPedstrain("SouthPedstrain", 21),
    Ch_NorthLeft("NorthLeft", 25),
    Ch_NorthGo("NorthGo", 26),
    Ch_NorthRight("NorthRight", 27),
    Ch_NorthBicycle("NorthBicycle", 28),
    Ch_NorthPedstrain("NorthPedstrain", 29);
    private final String channelName;
    private final int channel;
    ChannelDef(String channelName, int channel){
        this.channelName = channelName;
        this.channel = channel;
    }
    public String getName(){
        return channelName;
    }
    public int getIndex(){
        return channel;
    }
    public static String getNameByIndex(int index) {
    	for(ChannelDef channel : ChannelDef.values()) {
    		if(channel.getIndex()==index) return channel.getName();
    	}
    	return null;
    }
}
