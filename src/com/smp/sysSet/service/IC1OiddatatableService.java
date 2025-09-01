package com.smp.sysSet.service;

import java.util.List;

import com.smp.sysSet.domain.C1Oiddatatable;

public abstract interface IC1OiddatatableService {
	public abstract String save(C1Oiddatatable param) throws Exception;

	public abstract String delete(Integer paramInteger) throws Exception;

	public abstract String Update(C1Oiddatatable param) throws Exception;

	public abstract List<C1Oiddatatable> findAll() throws Exception;

	public abstract List<C1Oiddatatable> findBetween(int fromindex, int toindex) throws Exception;
}