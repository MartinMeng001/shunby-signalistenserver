package com.smp.sysSet.action;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import com.alibaba.fastjson.JSONObject;
import com.smp.sysSet.domain.Handcontrol;
import com.smp.sysSet.serviceImpl.HandControlService;

public class HandControlAction {

    private JSONObject resultObj;

    public String testAdd() throws Exception {
        Handcontrol handcontrol = new Handcontrol();
        handcontrol.setControl("1");
        handcontrol.setControltime(new Date());
        handcontrol.setPrephaseno((short)1);
        handcontrol.setRemoteid("10FF00");
        handcontrol.setSchemeno((short)1);

        HandControlService handControlService = new HandControlService();
        String result = handControlService.Insert(handcontrol);
        System.out.println(result);

        Map<String, String> map = new HashMap<>();
        map.put("result", result);
        resultObj = JSONObject.parseObject(JSONObject.toJSONString(map));
        return "ok";
    }

    // Getter for resultObj if needed
    public JSONObject getResultObj() {
        return resultObj;
    }
}