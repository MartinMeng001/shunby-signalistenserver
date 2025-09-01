package com.smp.sysSet.service;

import java.util.List;

import com.smp.sysSet.domain.BasicSignalphase;

public abstract interface IBasicSignalphaseService {
    public abstract String save(BasicSignalphase param) throws Exception;

	public abstract String delete(Integer paramInteger) throws Exception;

	public abstract String Update(BasicSignalphase param) throws Exception;

	public abstract List<BasicSignalphase> findAll() throws Exception;

	public abstract List<BasicSignalphase> findBetween(int fromindex, int toindex) throws Exception;
    public abstract List<BasicSignalphase> findByCrossid(int crossid) throws Exception;
    public abstract List<BasicSignalphase> findBySignalid(int sigid) throws Exception;
}
