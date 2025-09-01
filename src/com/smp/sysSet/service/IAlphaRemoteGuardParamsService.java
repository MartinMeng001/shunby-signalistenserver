package com.smp.sysSet.service;

import java.util.List;

import com.smp.sysSet.domain.AlphaRemoteGuardParams;

public abstract interface IAlphaRemoteGuardParamsService {
	public abstract String save(AlphaRemoteGuardParams remoteGuardParamsItem)	throws Exception;
	public abstract List<AlphaRemoteGuardParams> findAll() throws Exception;
	public abstract String delete(Integer paramInteger) throws Exception;
	public abstract String Update(AlphaRemoteGuardParams remoteGuardParamsItem) throws Exception;
	public abstract AlphaRemoteGuardParams queryItemByDeviceId(String deviceId) throws Exception;
	public abstract AlphaRemoteGuardParams likeItemByDeviceId(String deviceId) throws Exception;
	public abstract List<AlphaRemoteGuardParams> queryItemsByPerson(String personName) throws Exception;
	public abstract List<AlphaRemoteGuardParams> queryItemsByUnit(String unitName) throws Exception;
}
