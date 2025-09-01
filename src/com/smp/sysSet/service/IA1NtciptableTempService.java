package com.smp.sysSet.service;

import java.util.List;

import com.smp.sysSet.domain.A1NtciptableTemp;

public abstract interface IA1NtciptableTempService {
	public abstract String save(A1NtciptableTemp param) throws Exception;

	public abstract String delete(Integer paramInteger) throws Exception;

	public abstract String Update(A1NtciptableTemp param) throws Exception;

	public abstract List<A1NtciptableTemp> findAll() throws Exception;
	public abstract List<A1NtciptableTemp> findAll(String guid) throws Exception;

	public abstract List<A1NtciptableTemp> findBetween(int fromindex, int toindex) throws Exception;
}