package com.smp.sysSet.service;

import java.util.Date;
import java.util.List;

import com.smp.sysSet.domain.AlphaRemoteGuardEvent;

public abstract interface IAlphaRemoteGuardEventService {
	public abstract String save(AlphaRemoteGuardEvent remoteGuardEventItem)	throws Exception;
	public abstract List<AlphaRemoteGuardEvent> findAll() throws Exception;
	public abstract List<AlphaRemoteGuardEvent> findBetween(Date fromdate, Date todate) throws Exception;
	public abstract String delete(Integer paramInteger) throws Exception;
}
