package com.smp.sysSet.service;

import java.util.List;

import com.smp.sysSet.domain.AdGreenlosingPhasetable;

public abstract interface IAdGreenlosingPhasetableService {
	public abstract String save(AdGreenlosingPhasetable param) throws Exception;

	public abstract String delete(Integer paramInteger) throws Exception;

	public abstract String Update(AdGreenlosingPhasetable param) throws Exception;

	public abstract List<AdGreenlosingPhasetable> findAll() throws Exception;

	public abstract List<AdGreenlosingPhasetable> findBetween(int fromindex, int toindex) throws Exception;
}