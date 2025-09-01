package com.smp.sysSet.serviceImpl;

import com.smp.common.ApplicationContextFactory;
import com.smp.common.ErrorInfo;
import com.smp.sysSet.dalImpl.BasRegionDAO;
import com.smp.sysSet.dalImpl.CommonDAO;
import com.smp.sysSet.domain.BasCross;
import com.smp.sysSet.domain.BasRegion;
import com.smp.sysSet.service.IBasRegionService;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BasRegionService implements IBasRegionService {
	public String Insert(BasRegion transientInstance) throws Exception {
		BasRegionDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).save(transientInstance);
		return ErrorInfo.GetErrorMessage(1);
	}

	public String Update(BasRegion persistentInstance) throws Exception {
		BasRegionDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance())
				.attachDirty(persistentInstance);
		return ErrorInfo.GetErrorMessage(1);
	}

	public String Delete(int id) throws Exception {
		BasRegionDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).delete(FindById(id));
		return ErrorInfo.GetErrorMessage(1);
	}

	public BasRegion FindById(int id) throws Exception {
		return BasRegionDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance())
				.findById(Integer.valueOf(id));
	}

	public List<BasRegion> FindAll() throws Exception {
		return BasRegionDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findAll();
	}

	public List<BasRegion> FindAuthorityAll(Object value) throws Exception {
		return BasRegionDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance())
				.findAuthorityAll(value);
	}

	public List<BasCross> FindByRegionId(int id) throws Exception {
		return CommonDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance())
				.Find("select a.* from Bas_Cross a join BAS_RegionAndCross c on c.crossid = a.crossid where c.id="
						+ String.valueOf(id), 5);
	}

	public ArrayList<BasRegion> GetListByActorID(int actorid) throws Exception {
		return BasRegionDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance())
				.GetListByActorID(actorid);
	}

	/**
	 * 根据区域名称查找区域
	 * 
	 * @param regionName 区域名称
	 * @return 区域对象，不存在返回null
	 * @throws Exception
	 */
	public BasRegion findByName(String regionName) throws Exception {
		if (regionName == null || regionName.trim().isEmpty()) {
			return null;
		}

		String sql = "SELECT * FROM BAS_REGION WHERE name = ? AND isactive = '1'";
		List<Object> params = new ArrayList<>();
		params.add(regionName.trim());

		List<?> resultList = new CommonService().execSQLQuery(sql, params);
		if (resultList != null && !resultList.isEmpty()) {
			Object[] row = (Object[]) resultList.get(0);
			Integer regionId = Integer.valueOf(String.valueOf(row[0]));
			return FindById(regionId);
		}

		return null;
	}
	/**
	 * 将路口添加到指定区域
	 * @param regionId 区域ID
	 * @param crossId 路口ID
	 * @return 操作结果
	 * @throws Exception
	 */
	public String addCrossToRegion(Integer regionId, Integer crossId) throws Exception {
	    try {
	        // 1. 检查区域是否存在
	        BasRegion region = FindById(regionId);
	        if (region == null) {
	            return "区域不存在，区域ID: " + regionId;
	        }
	        
	        // 2. 检查路口是否已经在该区域中
	        if (isCrossInRegion(regionId, crossId)) {
	            return "路口已在区域中，无需重复添加";
	        }
	        
	        // 3. 添加路口到区域
	        String sql = "INSERT INTO BAS_REGIONANDCROSS (id, crossid) VALUES (?, ?)";
	        List<Object> params = new ArrayList<>();
	        params.add(regionId);
	        params.add(crossId);
	        
	        new CommonService().ExecuteSQLParams(sql, params);
	        
	        return "成功将路口添加到区域: " + region.getName();
	        
	    } catch (Exception e) {
	        throw new Exception("添加路口到区域失败: " + e.getMessage(), e);
	    }
	}
	/**
	 * 检查路口是否已在指定区域中
	 * @param regionId 区域ID
	 * @param crossId 路口ID
	 * @return true表示已存在
	 * @throws Exception
	 */
	public boolean isCrossInRegion(Integer regionId, Integer crossId) throws Exception {
	    String sql = "SELECT COUNT(*) FROM BAS_REGIONANDCROSS WHERE id = ? AND crossid = ?";
	    List<Object> params = new ArrayList<>();
	    params.add(regionId);
	    params.add(crossId);
	    
	    List<?> resultList = new CommonService().execSQLQuery(sql, params);
	    if (resultList != null && !resultList.isEmpty()) {
	    	Object result = resultList.get(0);
	    	if (result instanceof Object[]) {
	    	    Object[] row = (Object[]) result;
	    	    return convertToInteger(row[0])>0;
	    	} else {
	    	    return convertToInteger(result)>0;  // 直接处理BigDecimal
	    	}
	    }
	    
	    return false;
	}
	private static Integer convertToInteger(Object value) {
	    if (value instanceof BigDecimal) {
	        return ((BigDecimal) value).intValue();
	    } else if (value instanceof Number) {
	        return ((Number) value).intValue();
	    } else {
	        return Integer.valueOf(value.toString());
	    }
	}
	/**
	 * 将路口添加到指定名称的区域，如果区域不存在则不添加
	 * @param regionName 区域名称
	 * @param crossId 路口ID
	 * @return 操作结果
	 * @throws Exception
	 */
	public String addCrossToRegionByName(String regionName, Integer crossId) throws Exception {
	    try {
	        // 1. 根据名称查找区域
	        BasRegion region = findByName(regionName);
	        if (region == null) {
	            return "未找到名称为 '" + regionName + "' 的区域";
	        }
	        
	        // 2. 添加路口到区域
	        return addCrossToRegion(region.getId(), crossId);
	        
	    } catch (Exception e) {
	        throw new Exception("根据区域名称添加路口失败: " + e.getMessage(), e);
	    }
	}
	/**
	 * 将路口添加到名称为"AcrossB"的区域（专用方法）
	 * @param crossId 路口ID
	 * @return 操作结果
	 * @throws Exception
	 */
	public String addCrossToAcrossBRegion(Integer crossId) throws Exception {
	    return addCrossToRegionByName("AcrossB", crossId);
	}
	/**
	 * 批量将路口添加到指定区域
	 * @param regionName 区域名称
	 * @param crossIds 路口ID列表
	 * @return 操作结果列表
	 * @throws Exception
	 */
	public List<String> batchAddCrossesToRegion(String regionName, List<Integer> crossIds) throws Exception {
	    List<String> results = new ArrayList<>();
	    
	    // 先查找区域
	    BasRegion region = findByName(regionName);
	    if (region == null) {
	        results.add("ERROR: 未找到名称为 '" + regionName + "' 的区域");
	        return results;
	    }
	    
	    // 批量添加路口
	    for (Integer crossId : crossIds) {
	        try {
	            String result = addCrossToRegion(region.getId(), crossId);
	            results.add("SUCCESS: 路口ID=" + crossId + ", " + result);
	        } catch (Exception e) {
	            results.add("ERROR: 路口ID=" + crossId + ", " + e.getMessage());
	        }
	    }
	    
	    return results;
	}
	/**
	 * 从区域中移除路口
	 * @param regionName 区域名称
	 * @param crossId 路口ID
	 * @return 操作结果
	 * @throws Exception
	 */
	public String removeCrossFromRegion(String regionName, Integer crossId) throws Exception {
	    try {
	        // 1. 根据名称查找区域
	        BasRegion region = findByName(regionName);
	        if (region == null) {
	            return "未找到名称为 '" + regionName + "' 的区域";
	        }
	        
	        // 2. 检查路口是否在该区域中
	        if (!isCrossInRegion(region.getId(), crossId)) {
	            return "路口不在指定区域中";
	        }
	        
	        // 3. 从区域中移除路口
	        String sql = "DELETE FROM BAS_REGIONANDCROSS WHERE id = ? AND crossid = ?";
	        List<Object> params = new ArrayList<>();
	        params.add(region.getId());
	        params.add(crossId);
	        
	        new CommonService().ExecuteSQLParams(sql, params);
	        
	        return "成功从区域中移除路口: " + region.getName();
	        
	    } catch (Exception e) {
	        throw new Exception("从区域移除路口失败: " + e.getMessage(), e);
	    }
	}
	/**
	 * 获取区域中的所有路口ID列表
	 * @param regionName 区域名称
	 * @return 路口ID列表
	 * @throws Exception
	 */
	public List<Integer> getCrossIdsByRegionName(String regionName) throws Exception {
	    List<Integer> crossIds = new ArrayList<>();
	    
	    try {
	        BasRegion region = findByName(regionName);
	        if (region == null) {
	            return crossIds; // 返回空列表
	        }
	        
	        String sql = "SELECT crossid FROM BAS_REGIONANDCROSS WHERE id = ?";
	        List<Object> params = new ArrayList<>();
	        params.add(region.getId());
	        
	        List<?> resultList = new CommonService().execSQLQuery(sql, params);
	        for (Object item : resultList) {
	            Object[] row = (Object[]) item;
	            crossIds.add(Integer.valueOf(String.valueOf(row[0])));
	        }
	        
	    } catch (Exception e) {
	        throw new Exception("获取区域路口列表失败: " + e.getMessage(), e);
	    }
	    
	    return crossIds;
	}
	/**
	 * 创建区域（如果不存在）并添加路口
	 * @param regionName 区域名称
	 * @param regionRemark 区域备注
	 * @param crossId 路口ID
	 * @return 操作结果
	 * @throws Exception
	 */
	public String createRegionIfNotExistsAndAddCross(String regionName, String regionRemark, Integer crossId) throws Exception {
	    try {
	        // 1. 检查区域是否存在
	        BasRegion region = findByName(regionName);
	        
	        if (region == null) {
	            // 2. 创建新区域
	            region = new BasRegion();
	            region.setName(regionName);
	            region.setRemark(regionRemark != null ? regionRemark : "自动创建的区域");
	            region.setIsactive("1");
	            
	            // 生成新的区域ID（需要根据实际情况调整）
	            Integer newRegionId = generateNewRegionId();
	            region.setId(newRegionId);
	            
	            Insert(region);
	            
	            System.out.println("创建新区域: " + regionName + ", ID: " + newRegionId);
	        }
	        
	        // 3. 添加路口到区域
	        return addCrossToRegion(region.getId(), crossId);
	        
	    } catch (Exception e) {
	        throw new Exception("创建区域并添加路口失败: " + e.getMessage(), e);
	    }
	}
	/**
	 * 生成新的区域ID
	 * @return 新的区域ID
	 * @throws Exception
	 */
	private Integer generateNewRegionId() throws Exception {
	    String sql = "SELECT NVL(MAX(id), 0) + 1 FROM BAS_REGION";
	    List<?> resultList = new CommonService().execSQLQuery(sql, null);
	    
	    if (resultList != null && !resultList.isEmpty()) {
	        Object[] row = (Object[]) resultList.get(0);
	        return Integer.valueOf(String.valueOf(row[0]));
	    }
	    
	    return 1; // 默认从1开始
	}
	/**
	 * 获取所有区域的基本信息
	 * @return 区域信息列表
	 * @throws Exception
	 */
	public List<Map<String, Object>> getAllRegionInfo() throws Exception {
	    List<Map<String, Object>> regionInfoList = new ArrayList<>();
	    
	    try {
	        List<BasRegion> regions = FindAll();
	        for (BasRegion region : regions) {
	            Map<String, Object> info = new HashMap<>();
	            info.put("id", region.getId());
	            info.put("name", region.getName());
	            info.put("remark", region.getRemark());
	            info.put("isactive", region.getIsactive());
	            
	            // 获取该区域的路口数量
	            List<Integer> crossIds = getCrossIdsByRegionName(region.getName());
	            info.put("crossCount", crossIds.size());
	            info.put("crossIds", crossIds);
	            
	            regionInfoList.add(info);
	        }
	    } catch (Exception e) {
	        throw new Exception("获取区域信息失败: " + e.getMessage(), e);
	    }
	    
	    return regionInfoList;
	}
}
