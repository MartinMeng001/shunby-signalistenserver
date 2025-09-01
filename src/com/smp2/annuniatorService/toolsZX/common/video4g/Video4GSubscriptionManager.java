package com.smp2.annuniatorService.toolsZX.common.video4g;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

import com.smp2.annuniatorService.toolsZX.DataPublishModeJsonStyleA;

/**
 * 订阅管理类，实现订阅的添加、更新、清理和获取功能
 */
public class Video4GSubscriptionManager {
	private Map<String, Video4GSubscribeItem> subscriptions;
    private long validDurationInMinutes;
    private ScheduledExecutorService scheduler;
    
    public Video4GSubscriptionManager(long validDurationInMinutes) {
    	this.subscriptions = new HashMap<>();
    	this.validDurationInMinutes = validDurationInMinutes;
    	this.scheduler = Executors.newScheduledThreadPool(1);
    	
    	// 启动定期清理任务
    	startCleanupTask();
    }
    /**
     * 添加新订阅或更新现有订阅
     * @param ip 订阅的IP地址
     * @param isSubscribed 是否被订阅
     * @return 是否为新增订阅
     */
    public boolean addOrUpdateSubscription(String ip, boolean isSubscribed) {
        boolean isNew = !subscriptions.containsKey(ip);
        
        if (isNew) {
            // 添加新订阅
            subscriptions.put(ip, new Video4GSubscribeItem(ip, isSubscribed));
        } else {
            // 更新现有订阅
        	Video4GSubscribeItem existing = subscriptions.get(ip);
            existing.updateSubscription();
        }
        
        return isNew;
    }
    /**
     * 获取当前订阅列表
     * @return 所有当前有效的订阅列表
     */
    public List<Video4GSubscribeItem> getSubscriptions() {
        return new ArrayList<>(subscriptions.values());
    }
    /**
     * 启动定期清理过期订阅的任务
     */
    private void startCleanupTask() {
        // 每分钟检查一次过期订阅
        scheduler.scheduleAtFixedRate(this::cleanupExpiredSubscriptions, 1, 1, TimeUnit.MINUTES);
    }
    /**
     * 清理过期订阅
     */
    private void cleanupExpiredSubscriptions() {
        LocalDateTime now = LocalDateTime.now();
        
        // 创建一个要删除的IP列表
        List<String> expiredIps = new ArrayList<>();
        
        // 检查每个订阅
        for (Map.Entry<String, Video4GSubscribeItem> entry : subscriptions.entrySet()) {
        	Video4GSubscribeItem subscription = entry.getValue();
            LocalDateTime expirationTime = subscription.getSubscriptionTime().plusMinutes(validDurationInMinutes);
            
            // 如果订阅已过期，添加到删除列表
            if (now.isAfter(expirationTime)) {
                expiredIps.add(entry.getKey());
            }
        }
        
        // 删除过期订阅
        for (String ip : expiredIps) {
            subscriptions.remove(ip);
            try {
            	DataPublishModeJsonStyleA.SetSignalUnSubscription(ip);
            }catch(Exception e) {
            	e.printStackTrace();
            }
            System.out.println("已删除过期订阅: " + ip);
        }
    }
    /**
     * 关闭管理器
     */
    public void shutdown() {
        scheduler.shutdown();
    }
}
