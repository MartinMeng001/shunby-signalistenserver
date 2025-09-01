package com.smp.sysSet.action;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.opensymphony.xwork2.ModelDriven;
import com.smp.sysSet.domain.BasicGuardDef;
import com.smp.sysSet.serviceImpl.BasicGuardDefServiceImpl;

public class BasicGuardDefAction implements ModelDriven<BasicGuardDef>{
	private static final long serialVersionUID = 1L;
	private BasicGuardDef basicGuardDef = new BasicGuardDef();
	private BasicGuardDefServiceImpl basicGuardDefService = new BasicGuardDefServiceImpl();
	
	public BasicGuardDefAction() {
		super();
	}
	public String parse(String params) {
		if(params == null) return "";
		JSONObject paramsobj = JSONObject.parseObject(params);
		if(paramsobj==null) return "";
		return parse(paramsobj.getString("action"), paramsobj.getJSONObject("params"));		
	}
	public String parse(String action, JSONObject obj) {
		try {
			if("add".equals(action)) {
				return add(obj);
			}else if("del".equals(action)) {
				return delete(obj.getIntValue("id"));
			}else if("update".equals(action)) {
				return update(obj);
			}else if("get".equals(action)) {
				return findBySigid(obj.getIntValue("sigId"));
			}
			return "unsupported";
		}catch(Exception e) {
			e.printStackTrace();
			return "Exception";
		}
	}
	/**
	 * 新增guard定义
	 * @return
	 * @throws Exception
	 */
	public String add(JSONObject obj) throws Exception {
		System.out.println("BasicGuardDefAction add");
		Map<String, Object> map = new HashMap<>();
		
		try {
			// 设置参数到model对象
			basicGuardDef.setSigId(obj.getInteger("sigId"));
			basicGuardDef.setGuardId(obj.getInteger("guardId"));
			basicGuardDef.setGuardName(obj.getString("guardName"));
			basicGuardDef.setGuardChannels(obj.getString("guardChannels"));
			basicGuardDef.setUsed(obj.getInteger("used"));
			
			String result = basicGuardDefService.save(basicGuardDef);
			map.put("success", "ok");
			map.put("message", result);
			map.put("data", basicGuardDef);
		} catch (Exception e) {
			e.printStackTrace();
			map.put("success", "");
			map.put("message", "添加失败：" + e.getMessage());
		}
		
		return JSONObject.toJSONString(map);
	}
	/**
	 * 删除guard定义
	 * @return
	 * @throws Exception
	 */
	public String delete(int id) throws Exception {
		System.out.println("BasicGuardDefAction delete, id: " + id);
		Map<String, Object> map = new HashMap<>();
		
		try {
			if (id == 0) {
				map.put("success", "");
				map.put("message", "ID参数不能为0");
			} else {
				String result = basicGuardDefService.delete(id);
				map.put("success", "ok");
				map.put("message", result);
			}
		} catch (Exception e) {
			e.printStackTrace();
			map.put("success", "");
			map.put("message", "删除失败：" + e.getMessage());
		}
		
		return JSONObject.toJSONString(map);
	}
	
	/**
	 * 更新guard定义
	 * @return
	 * @throws Exception
	 */
	public String update(JSONObject obj) throws Exception {
		System.out.println("BasicGuardDefAction update");
		Map<String, Object> map = new HashMap<>();
		
		try {

			basicGuardDef.setId(obj.getLong("id"));
			
			basicGuardDef.setSigId(obj.getInteger("sigId"));
			basicGuardDef.setGuardId(obj.getInteger("guardId"));
			basicGuardDef.setGuardName(obj.getString("guardName"));
			basicGuardDef.setGuardChannels(obj.getString("guardChannels"));
			basicGuardDef.setUsed(obj.getInteger("used"));
			
			String result = basicGuardDefService.Update(basicGuardDef);
			map.put("success", "ok");
			map.put("message", result);
			map.put("data", basicGuardDef);
		} catch (Exception e) {
			e.printStackTrace();
			map.put("success", "");
			map.put("message", "更新失败：" + e.getMessage());
		}
		
		return JSONObject.toJSONString(map);
	}
	
	/**
	 * 查询所有guard定义
	 * @return
	 * @throws Exception
	 */
	public String findAll() throws Exception {
		System.out.println("BasicGuardDefAction findAll");
		Map<String, Object> map = new HashMap<>();
		
		try {
			List<BasicGuardDef> list = basicGuardDefService.findAll();
			map.put("result", "success");
			map.put("message", "查询成功");
			map.put("data", list);
			map.put("total", list != null ? list.size() : 0);
		} catch (Exception e) {
			e.printStackTrace();
			map.put("result", "error");
			map.put("message", "查询失败：" + e.getMessage());
		}
		
		return JSONObject.toJSONString(map);
	}
	/**
	 * 根据路口ID查询guard定义
	 * @return
	 * @throws Exception
	 */
	public String findBySigid(int signalId) throws Exception {
		System.out.println("BasicGuardDefAction findBySigid, signalId: " + signalId);
		Map<String, Object> map = new HashMap<>();
		
		try {
			if (signalId == 0) {
				map.put("result", "error");
				map.put("message", "sigid不能为0");
			} else {
				List<BasicGuardDef> list = basicGuardDefService.findByCrossid(signalId);
				map.put("success", "ok");
				map.put("message", "查询成功");
				map.put("data", list);
				map.put("sigid", signalId);
			}
		} catch (Exception e) {
			e.printStackTrace();
			map.put("success", "");
			map.put("message", "查询失败：" + e.getMessage());
		}
		
		return JSONObject.toJSONString(map);
	}
	public String getCustomChannels(int sigid, int guardid) {
		try {
			BasicGuardDef guarddef = basicGuardDefService.findOneBySignalAndGuard(sigid, guardid);
			if(guarddef!=null) {
				String channels = guarddef.getGuardChannels();
				return channels;
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	public JSONArray stringToJsonArray(String numbersStr) {
	    if (numbersStr == null || numbersStr.isEmpty()) {
	        return null;
	    }
	    
	    return new JSONArray(
	        Arrays.stream(numbersStr.split(","))
	            .map(String::trim)
	            .filter(s -> !s.isEmpty())
	            .map(s -> {
	                try {
	                    return Integer.parseInt(s);
	                    // 或者如果需要 Long
	                    // return Long.parseLong(s);
	                } catch (NumberFormatException e) {
	                    e.printStackTrace();
	                    return null;
	                }
	            })
	            .filter(Objects::nonNull)
	            .collect(Collectors.toList())
	    );
	}
	public String testAdd() throws Exception{
		System.out.println("BasicGuardDefAction testAdd");
		BasicGuardDef guarddef = new BasicGuardDef();
		guarddef.setGuardChannels("1,2,3");
		guarddef.setGuardId(1);
		guarddef.setGuardName("东西直");
		guarddef.setSigId(123456);
		guarddef.setUsed(1);
		String sd = basicGuardDefService.save(guarddef);
		System.out.println("testAdd entered");
		Map<String, Object> map = new HashMap<>();
		map.put("return", sd);
		map.put("result", "ok");//sd.toString()
		//resultObj = JSONObject.fromObject(map);
		//System.out.println(resultObj.toString());
		return "success";
	}
	@Override
	public BasicGuardDef getModel() {
		// TODO Auto-generated method stub
		return this.basicGuardDef;
	}
}
