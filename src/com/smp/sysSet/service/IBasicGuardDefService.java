package com.smp.sysSet.service;

import java.util.List;

import com.smp.sysSet.domain.BasicGuardDef;

public interface IBasicGuardDefService {
	public abstract String save(BasicGuardDef param) throws Exception;

	public abstract String delete(Integer paramInteger) throws Exception;

	public abstract String Update(BasicGuardDef param) throws Exception;

	public abstract List<BasicGuardDef> findAll() throws Exception;

	public abstract List<BasicGuardDef> findBetween(int fromindex, int toindex) throws Exception;
    public abstract List<BasicGuardDef> findByCrossid(int crossid) throws Exception;
    public abstract BasicGuardDef findOneBySignalAndGuard(Integer sigId, Integer guardId) throws Exception;
}
