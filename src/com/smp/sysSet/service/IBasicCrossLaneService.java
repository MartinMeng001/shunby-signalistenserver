package com.smp.sysSet.service;

import java.util.List;

import com.smp.sysSet.domain.BasicCrosslane;

public abstract interface IBasicCrossLaneService {
	public abstract String save(BasicCrosslane param) throws Exception;

	public abstract String delete(Integer paramInteger) throws Exception;

	public abstract String Update(BasicCrosslane param) throws Exception;

	public abstract List<BasicCrosslane> findAll() throws Exception;

	public abstract List<BasicCrosslane> findBetween(int fromindex, int toindex) throws Exception;
    public abstract List<BasicCrosslane> findByCrossid(int crossid) throws Exception;
}
