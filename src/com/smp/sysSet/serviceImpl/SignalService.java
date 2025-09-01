package com.smp.sysSet.serviceImpl;

import com.smp.common.ApplicationContextFactory;
import com.smp.common.ErrorInfo;
import com.smp.common.dataobj.SignalData;
import com.smp.sysSet.dalImpl.SignalDAO;
import com.smp.sysSet.domain.BasCross;
import com.smp.sysSet.domain.Signal;
import com.smp.sysSet.service.ISignalService;

import EM.CoordinateConverter;

import java.util.ArrayList;
import java.util.List;

public class SignalService implements ISignalService {
	private SignalDAO signalDAO = new SignalDAO();

	public SignalDAO getSignalDAO() {
		return this.signalDAO;
	}

	public void setSignalDAO(SignalDAO signalDAO) {
		this.signalDAO = signalDAO;
	}

	public String SetAvailable(Integer id, String isAvailable) throws Exception {
		Signal persistentInstance = FindById(id);
		persistentInstance.setAvailable(isAvailable);
		SignalDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).update(persistentInstance);
		return ErrorInfo.GetErrorMessage(1);
	}

	public String Update(Signal persistentInstance) throws Exception {
		SignalDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).update(persistentInstance);
		return ErrorInfo.GetErrorMessage(1);
	}

	public String Save(Signal persistentInstance) throws Exception {
		SignalDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).save(persistentInstance);
		return ErrorInfo.GetErrorMessage(1);
	}

	public String Delete(Integer id) throws Exception {
		Signal persistentInstance = FindById(id);
		persistentInstance.setIsactive("0");
		SignalDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).update(persistentInstance);
		return ErrorInfo.GetErrorMessage(1);
	}

	public Signal FindById(Integer id) throws Exception {
		return SignalDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findById(id);
	}

	public List<Signal> FindAll() throws Exception {
		return SignalDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findAll();
	}

	@SuppressWarnings("unchecked")
	public List<Signal> FindAll_1() throws Exception {
		return signalDAO.findAll();
	}

	/**
	 * 根据IP添加或更新信号机及其关联的路口信息
	 * @param signalData 信号机数据对象，包含所有必要字段
	 * @return 操作结果消息
	 * @throws Exception
	 */
	public String addOrUpdateSignalByIP(SignalData signalData) throws Exception {
	    try {
	        // 1. 检查信号机是否存在
	        Signal existingSignal = findSignalByIP(signalData.getIp());
	        
	        if (existingSignal != null) {
	            // 信号机存在，更新操作
	            return updateExistingSignal(existingSignal, signalData);
	        } else {
	            // 信号机不存在，创建操作
	            return createNewSignalWithCross(signalData);
	        }
	    } catch (Exception e) {
	        throw new Exception("添加或更新信号机失败: " + e.getMessage(), e);
	    }
	}
	public String deleteSignalByIP(String ip) throws Exception {
		try {
	        // 1. 检查信号机是否存在
	        Signal existingSignal = findSignalByIP(ip);
	        
	        if (existingSignal != null) {
	        	existingSignal.setIsactive("0");
	            // 信号机存在，更新操作
	            return Update(existingSignal);
	        }
	        return "信号机不存在 - "+ip;
	    } catch (Exception e) {
	        throw new Exception("删除信号机失败: " + e.getMessage(), e);
	    }
	}
	/**
	 * 根据IP查找信号机
	 * @param ip 信号机IP地址
	 * @return 信号机对象，不存在返回null
	 * @throws Exception
	 */
	private Signal findSignalByIP(String ip) throws Exception {
	    if (ip == null || ip.trim().isEmpty()) {
	        return null;
	    }
	    
	    String sql = "SELECT * FROM SIGNAL WHERE ip = ? AND isactive = '1'";
	    List<Object> params = new ArrayList<>();
	    params.add(ip.trim());
	    
	    List<?> resultList = new CommonService().execSQLQuery(sql, params);
	    if (resultList != null && !resultList.isEmpty()) {
	        Object[] row = (Object[]) resultList.get(0);
	        Integer sigid = Integer.valueOf(String.valueOf(row[0]));
	        return FindById(sigid);
	    }
	    
	    return null;
	}
	/**
	 * 更新现有信号机和路口信息
	 * @param existingSignal 现有信号机对象
	 * @param signalData 新的信号机数据
	 * @return 操作结果
	 * @throws Exception
	 */
	private String updateExistingSignal(Signal existingSignal, SignalData signalData) throws Exception {
	    BasCrossService crossService = new BasCrossService();
	    
	    // 1. 更新路口信息
	    if (existingSignal.getBasCross() != null) {
	        BasCross cross = existingSignal.getBasCross();
	        updateCrossInfo(cross, signalData);
	        crossService.Update(cross);
	    }
	    
	    // 2. 更新信号机信息
	    updateSignalInfo(existingSignal, signalData);
	    Update(existingSignal);
	    
	    return "信号机更新成功，信号机ID: " + existingSignal.getSigid();
	}
	/**
	 * 创建新的信号机和路口
	 * @param signalData 信号机数据
	 * @return 操作结果
	 * @throws Exception
	 */
	private String createNewSignalWithCross(SignalData signalData) throws Exception {
	    BasCrossService crossService = new BasCrossService();
	    BasRegionService regionService = new BasRegionService();
	    
	    // 1. 先创建路口
	    BasCross newCross = createNewCross(signalData);
	    crossService.save(newCross);
	    
	    // 2. 再创建信号机
	    Signal newSignal = createNewSignal(signalData, newCross);
	    Save(newSignal);
	    
	    // 3. 将新创建的路口添加到"AcrossB"区域
	    try {
	        String regionResult = regionService.addCrossToAcrossBRegion(newCross.getCrossid());
	        System.out.println("区域添加结果: " + regionResult);
	    } catch (Exception e) {
	        // 区域添加失败不影响主要功能，只记录日志
	        System.err.println("添加路口到AcrossB区域失败: " + e.getMessage());
	    }
	    
	    return "信号机创建成功，路口ID: " + newCross.getCrossid() + "，信号机ID: " + newSignal.getSigid();
	}
	/**
	 * 创建新的信号机和路口，并添加到指定区域
	 * @param signalData 信号机数据
	 * @param regionName 区域名称
	 * @return 操作结果
	 * @throws Exception
	 */
	private String createNewSignalWithCrossInRegion(SignalData signalData, String regionName) throws Exception {
	    BasCrossService crossService = new BasCrossService();
	    BasRegionService regionService = new BasRegionService();
	    
	    // 1. 先创建路口
	    BasCross newCross = createNewCross(signalData);
	    crossService.save(newCross);
	    
	    // 2. 再创建信号机
	    Signal newSignal = createNewSignal(signalData, newCross);
	    Save(newSignal);
	    
	    // 3. 将新创建的路口添加到指定区域
	    String targetRegion = regionName != null ? regionName : "AcrossB";
	    try {
	        String regionResult = regionService.addCrossToRegionByName(targetRegion, newCross.getCrossid());
	        System.out.println("区域添加结果: " + regionResult);
	    } catch (Exception e) {
	        // 区域添加失败不影响主要功能，只记录日志
	        System.err.println("添加路口到区域" + targetRegion + "失败: " + e.getMessage());
	    }
	    
	    return "信号机创建成功，路口ID: " + newCross.getCrossid() + "，信号机ID: " + newSignal.getSigid();
	}
	/**
	 * 将现有路口添加到指定区域
	 * @param crossId 路口ID
	 * @param regionName 区域名称，默认为"AcrossB"
	 * @return 操作结果
	 * @throws Exception
	 */
	public String addExistingCrossToRegion(Integer crossId, String regionName) throws Exception {
	    BasRegionService regionService = new BasRegionService();
	    String targetRegion = regionName != null ? regionName : "AcrossB";
	    return regionService.addCrossToRegionByName(targetRegion, crossId);
	}
	/**
	 * 创建新路口对象
	 * @param signalData 信号机数据
	 * @return 新路口对象
	 */
	private BasCross createNewCross(SignalData signalData) {
	    BasCross cross = new BasCross();
	    
	    // 设置必填字段
	    cross.setName(signalData.getCrossName() != null ? signalData.getCrossName() : "路口-" + signalData.getIp());
	    cross.setCode(signalData.getCrossCode() != null ? signalData.getCrossCode() : generateCrossCode());
	    cross.setShape(signalData.getShape() != null ? signalData.getShape() : "1"); // 默认十字路口
	    
	    // 处理坐标转换 - 数据库中存储百度坐标
	    CoordinateConverter.Point baiduPoint = signalData.getBaiduCoordinate();
	    if (baiduPoint != null) {
	        cross.setLongtitude(baiduPoint.getLongitude());
	        cross.setLatitude(baiduPoint.getLatitude());
	    } else {
	        cross.setLongtitude(0.0);
	        cross.setLatitude(0.0);
	    }
	    
	    cross.setLength(signalData.getLength() != null ? signalData.getLength() : 20);
	    cross.setIsvalid("1");
	    cross.setIsactive("1");
	    cross.setIsown(signalData.getIsown() != null ? signalData.getIsown() : "0");
	    cross.setIp(signalData.getIp());
	    
	    // 设置可选字段
	    if (signalData.getNsaturation() != null) cross.setNsaturation(signalData.getNsaturation());
	    if (signalData.getEsaturation() != null) cross.setEsaturation(signalData.getEsaturation());
	    if (signalData.getSsaturation() != null) cross.setSsaturation(signalData.getSsaturation());
	    if (signalData.getWsaturation() != null) cross.setWsaturation(signalData.getWsaturation());
	    
	    return cross;
	}
	/**
	 * 创建新信号机对象
	 * @param signalData 信号机数据
	 * @param cross 关联的路口对象
	 * @return 新信号机对象
	 */
	private Signal createNewSignal(SignalData signalData, BasCross cross) {
	    Signal signal = new Signal();
	    
	    // 设置关联路口
	    signal.setBasCross(cross);
	    
	    // 设置必填字段
	    signal.setIp(signalData.getIp());
	    signal.setCode(signalData.getSignalCode() != null ? signalData.getSignalCode() : generateSignalCode());
	    signal.setAvailable("1");
	    signal.setIsactive("1");
	    signal.setHaswrite("1");
	    
	    // 设置其他字段
	    if (signalData.getMac() != null) signal.setMac(signalData.getMac());
	    if (signalData.getPort() != null) signal.setPort(signalData.getPort());
	    if (signalData.getServerip() != null) signal.setServerip(signalData.getServerip());
	    if (signalData.getServerport() != null) signal.setServerport(signalData.getServerport());
	    if (signalData.getNtcip() != null) signal.setNtcip(signalData.getNtcip());
	    if (signalData.getHightemperature() != null) signal.setHightemperature(signalData.getHightemperature());
	    if (signalData.getLowtemperature() != null) signal.setLowtemperature(signalData.getLowtemperature());
	    if (signalData.getDetectcycle() != null) signal.setDetectcycle(signalData.getDetectcycle());
	    if (signalData.getIsown() != null) signal.setIsown(signalData.getIsown());
	    if (signalData.getIp2() != null) signal.setIp2(signalData.getIp2());
	    if (signalData.getMac2() != null) signal.setMac2(signalData.getMac2());
	    
	    return signal;
	}
	/**
	 * 更新路口信息
	 * @param cross 路口对象
	 * @param signalData 信号机数据
	 */
	private void updateCrossInfo(BasCross cross, SignalData signalData) {
	    if (signalData.getCrossName() != null) cross.setName(signalData.getCrossName());
	    if (signalData.getCrossCode() != null) cross.setCode(signalData.getCrossCode());
	    if (signalData.getShape() != null) cross.setShape(signalData.getShape());
	    
	    // 处理坐标转换 - 数据库中存储百度坐标
	    CoordinateConverter.Point baiduPoint = signalData.getBaiduCoordinate();
	    if (baiduPoint != null) {
	        cross.setLongtitude(baiduPoint.getLongitude());
	        cross.setLatitude(baiduPoint.getLatitude());
	    }
	    
	    if (signalData.getLength() != null) cross.setLength(signalData.getLength());
	    if (signalData.getIsown() != null) cross.setIsown(signalData.getIsown());
	    if (signalData.getIp() != null) cross.setIp(signalData.getIp());
	    if (signalData.getNsaturation() != null) cross.setNsaturation(signalData.getNsaturation());
	    if (signalData.getEsaturation() != null) cross.setEsaturation(signalData.getEsaturation());
	    if (signalData.getSsaturation() != null) cross.setSsaturation(signalData.getSsaturation());
	    if (signalData.getWsaturation() != null) cross.setWsaturation(signalData.getWsaturation());
	}
	/**
	 * 更新信号机信息
	 * @param signal 信号机对象
	 * @param signalData 信号机数据
	 */
	private void updateSignalInfo(Signal signal, SignalData signalData) {
	    if (signalData.getSignalCode() != null) signal.setCode(signalData.getSignalCode());
	    if (signalData.getMac() != null) signal.setMac(signalData.getMac());
	    if (signalData.getPort() != null) signal.setPort(signalData.getPort());
	    if (signalData.getServerip() != null) signal.setServerip(signalData.getServerip());
	    if (signalData.getServerport() != null) signal.setServerport(signalData.getServerport());
	    if (signalData.getNtcip() != null) signal.setNtcip(signalData.getNtcip());
	    if (signalData.getHightemperature() != null) signal.setHightemperature(signalData.getHightemperature());
	    if (signalData.getLowtemperature() != null) signal.setLowtemperature(signalData.getLowtemperature());
	    if (signalData.getDetectcycle() != null) signal.setDetectcycle(signalData.getDetectcycle());
	    if (signalData.getIsown() != null) signal.setIsown(signalData.getIsown());
	    if (signalData.getIp2() != null) signal.setIp2(signalData.getIp2());
	    if (signalData.getMac2() != null) signal.setMac2(signalData.getMac2());
	    signal.setIsactive(signalData.isActive()?"1":"0");
	}
	/**
	 * 批量将信号机路口添加到指定区域
	 * @param signalIPs 信号机IP列表
	 * @param regionName 区域名称，默认为"AcrossB"
	 * @return 操作结果列表
	 * @throws Exception
	 */
	public List<String> batchAddSignalCrossesToRegion(List<String> signalIPs, String regionName) throws Exception {
	    List<String> results = new ArrayList<>();
	    String targetRegion = regionName != null ? regionName : "AcrossB";
	    
	    for (String ip : signalIPs) {
	        try {
	            // 根据IP查找信号机
	            Signal signal = findSignalByIP(ip);
	            if (signal != null && signal.getBasCross() != null) {
	                String result = addExistingCrossToRegion(signal.getBasCross().getCrossid(), targetRegion);
	                results.add("SUCCESS: IP=" + ip + ", " + result);
	            } else {
	                results.add("ERROR: IP=" + ip + ", 未找到对应的信号机或路口");
	            }
	        } catch (Exception e) {
	            results.add("ERROR: IP=" + ip + ", " + e.getMessage());
	        }
	    }
	    
	    return results;
	}
	/**
	 * 生成路口编码
	 * @return 路口编码
	 */
	private String generateCrossCode() {
	    // 可以根据业务规则生成编码，这里简单使用时间戳
	    return "C" + System.currentTimeMillis();
	}
	/**
	 * 生成信号机编码
	 * @return 信号机编码
	 */
	private String generateSignalCode() {
	    // 可以根据业务规则生成编码，这里简单使用时间戳
	    return "S" + System.currentTimeMillis();
	}
	
}
