package com.smp.common;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

public class ArrayParser {
    public static class DirFlow {
        private int dir;
        private int flow;
        
        public DirFlow(int dir, int flow) {
            this.dir = dir;
            this.flow = flow;
        }
        
        public int getDir() {
            return dir;
        }
        
        public int getFlow() {
            return flow;
        }
        
        @Override
        public String toString() {
            return "{" + dir + "," + flow + "}";
        }
        
        public JSONObject toJSONObject(int type){
        	String direction = getDirection();
        	String lane = getLane(type);
        	if(direction==null || lane==null) return null;
        	//System.out.println("direction="+direction+" lane="+lane);
        	JSONObject obj = new JSONObject();
        	obj.put("Direction", direction);
        	obj.put("Lane", lane);
        	return obj;
        }
        protected String getDirection() {
        	if(dir==1) return "North";
        	else if(dir==2) return "East";
        	else if(dir==3) return "South";
        	else if(dir==4) return "West";
        	return null;
        }
        protected String getLane(int type) {
        	if(flow==1) return "Left";
        	else if(flow==2) return "Go";
        	else if(flow==3) return "Right";
        	else if(flow==4) {
        		if(type==3||type==4) return "Foot1";
        		return "Sidewalk";
        	}
        	else if(flow==5) return "Foot2";
        	else if(flow==6) return "NonDrive";
        	return null;
        }
    }
    
    public static List<DirFlow> parseString(String input) {
        List<DirFlow> result = new ArrayList<>();
        
        // 移除所有空白字符
        input = input.replaceAll("\\s+", "");
        
        // 使用正则表达式匹配{数字,数字}的模式
        Pattern pattern = Pattern.compile("\\{(\\d+),(\\d+)\\}");
        Matcher matcher = pattern.matcher(input);
        
        while (matcher.find()) {
        	System.out.println("matcher="+matcher);
            int dir = Integer.parseInt(matcher.group(1));
            int flow = Integer.parseInt(matcher.group(2));
            result.add(new DirFlow(dir, flow));
        }
        
        return result;
    }
    public static JSONArray parseString2JSON(String input, int type) {
    	List<DirFlow> items = parseString(input);
    	if(items==null) return null;
    	JSONArray array = new JSONArray();
    	for(DirFlow item: items) {
    		System.out.println("item="+item);
    		JSONObject obj = item.toJSONObject(type);
    		if(obj==null) continue;
    		array.add(obj);
    	}
    	return array;
    }
    
    // 测试方法
    public static void main(String[] args) {
        String testInput = "[{1,2},{3,4},{5,6}]";
        List<DirFlow> parsed = parseString(testInput);
        
        for (DirFlow df : parsed) {
            System.out.println(df);
        }
    }
}