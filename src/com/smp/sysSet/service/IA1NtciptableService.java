package com.smp.sysSet.service;

import java.util.List;

import com.smp.sysSet.domain.A1Ntciptable;

public abstract interface IA1NtciptableService {
	public abstract String save(A1Ntciptable param) throws Exception;

	public abstract String delete(Integer paramInteger) throws Exception;

	public abstract String Update(A1Ntciptable param) throws Exception;

	public abstract List<A1Ntciptable> findAll() throws Exception;

	public abstract List<A1Ntciptable> findBetween(int fromindex, int toindex) throws Exception;
	// 根据sigid和oid来唯一确定需要查找的行
	public abstract A1Ntciptable findItem(int sigid, String oid) throws Exception;
}