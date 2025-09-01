package com.smp.sysSet.service;

import java.util.List;

import com.smp.sysSet.domain.AdGreenlosingChanneltable;

public abstract interface IAdGreenlosingChanneltableService {
	public abstract String save(AdGreenlosingChanneltable param) throws Exception;

	public abstract String delete(Integer paramInteger) throws Exception;

	public abstract String Update(AdGreenlosingChanneltable param) throws Exception;

	public abstract List<AdGreenlosingChanneltable> findAll() throws Exception;

	public abstract List<AdGreenlosingChanneltable> findBetween(int fromindex, int toindex) throws Exception;
}