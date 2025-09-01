package com.smp2.annuniatorService.toolsZX.common.video4g;

import java.time.LocalDateTime;

public class Video4GSubscribeItem {
	private String signalIp;
	private boolean beSubscribed;
	private LocalDateTime lastSubscribedTime;

    public Video4GSubscribeItem(String ip, boolean isSubscribed) {
        this.signalIp = ip;
        this.beSubscribed = isSubscribed;
        this.lastSubscribedTime = LocalDateTime.now();
    }

    public String getIp() {
        return signalIp;
    }

    public boolean isSubscribed() {
        return beSubscribed;
    }

    public LocalDateTime getSubscriptionTime() {
        return lastSubscribedTime;
    }

    public void updateSubscription() {
        this.lastSubscribedTime = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return "Subscription{" +
                "ip='" + signalIp + '\'' +
                ", isSubscribed=" + beSubscribed +
                ", subscriptionTime=" + lastSubscribedTime +
                '}';
    }
}
