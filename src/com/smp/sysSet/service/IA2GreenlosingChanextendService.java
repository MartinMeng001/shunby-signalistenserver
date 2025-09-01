package com.smp.sysSet.service;

import java.util.List;

import com.smp.sysSet.domain.A2GreenlosingChanextend;

public abstract interface IA2GreenlosingChanextendService {
	
	public abstract Long save2(A2GreenlosingChanextend param) throws Exception;
	public abstract String save(A2GreenlosingChanextend param) throws Exception;

	public abstract String delete(Integer paramInteger) throws Exception;

	public abstract String Update(A2GreenlosingChanextend param) throws Exception;

	public abstract List<A2GreenlosingChanextend> findAll() throws Exception;

	public abstract List<A2GreenlosingChanextend> findBetween(int fromindex, int toindex) throws Exception;
}