package com.smp.sysSet.service;

import java.util.Date;
import java.util.List;

import com.smp.sysSet.domain.AlphaGuardLinesLog;

public interface IAlphaGuardLinesLogService {
	public abstract String save(AlphaGuardLinesLog paramGuardLinesLog) throws Exception;
	public abstract String delete(Integer paramInteger) throws Exception;
	public abstract AlphaGuardLinesLog findById(long id) throws Exception;
	public abstract List<AlphaGuardLinesLog> findAll() throws Exception;
	public abstract List<AlphaGuardLinesLog> findByGuardLineId(long guardlineid) throws Exception;
	public abstract List<AlphaGuardLinesLog> findByGuardLineName(String guardlinename) throws Exception;
	public abstract List<AlphaGuardLinesLog> findBetween(Date fromdate, Date todate) throws Exception;
}
