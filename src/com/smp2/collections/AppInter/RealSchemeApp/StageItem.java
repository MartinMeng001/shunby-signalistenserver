package com.smp2.collections.AppInter.RealSchemeApp;

import java.util.Date;
import java.util.concurrent.CopyOnWriteArrayList;

public class StageItem {
    public int schemeid;
    public int stageid;
    public CopyOnWriteArrayList<ChannelItem> stage = new CopyOnWriteArrayList<>();
    public StageItem(){
        stage.clear();
    }
    // 设置绿损将触发写入数据库
    public ChannelItem setGreenLosing(int channel, int greenlosing){
        for(int i=0;i<stage.size();i++){
            ChannelItem item = stage.get(i);
            if(item.channelid == channel){
                item.greenLosingtime = greenlosing;
                item.greenLosingOntime = new Date();
                stage.set(i, item);
                // TODO-MARTIN: 增加绿损存储项在此处
                return item;
            }
        }
        return null;
    }
    public ChannelItem setGreenLosing(int channel, int greenlosing, int greentime){
        for(int i=0;i<stage.size();i++){
            ChannelItem item = stage.get(i);
            if(item.channelid == channel){
                item.greenLosingtime = greenlosing;
                item.greentime = greentime;
                item.greenLosingOntime = new Date();
                stage.set(i, item);
                // TODO-MARTIN: 增加绿损存储项在此处
                return item;
            }
        }
        return null;
    }
    public void setSchemeid(int shemeid){
        if(this.schemeid!=shemeid){
            stage.clear();
            this.schemeid = schemeid;
        }
    }
    public int setGreenTime(int channel, int greentime){
        int existed = 0;
        for(int i=0;i<stage.size();i++){
            ChannelItem item = stage.get(i);
            if(item.channelid == channel){
                existed = 1;
                item.greentime = greentime;
                stage.set(i, item);
                break;
            }
        }
        if(existed==0){
            ChannelItem item = new ChannelItem();
            item.channelid = channel;
            item.greentime = greentime;
            item.greenLosingtime = 0;
            stage.add(item);
        }
        return 1;
    }
}
