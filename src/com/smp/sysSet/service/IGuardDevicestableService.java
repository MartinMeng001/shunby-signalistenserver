package com.smp.sysSet.service;

import java.util.List;

import com.smp.sysSet.domain.Guarddevicestable;

public abstract interface IGuardDevicestableService {
	public abstract String save(Guarddevicestable param) throws Exception;

	public abstract String delete(Integer paramInteger) throws Exception;

	public abstract String Update(Guarddevicestable param) throws Exception;

	public abstract List<Guarddevicestable> findAll() throws Exception;

	public abstract List<Guarddevicestable> findBetween(int fromindex, int toindex) throws Exception;
    public abstract List<Guarddevicestable> findByCrossid(int crossid) throws Exception;
    public abstract Guarddevicestable findByDeviceId(String deviceid) throws Exception;
}
