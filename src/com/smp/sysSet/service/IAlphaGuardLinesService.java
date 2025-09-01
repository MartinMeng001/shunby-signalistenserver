package com.smp.sysSet.service;

import java.util.Date;
import java.util.List;

import com.smp.sysSet.domain.AlphaGuardLines;

public interface IAlphaGuardLinesService {
	public abstract String save(AlphaGuardLines paramGuardLines) throws Exception;

	public abstract String delete(Integer paramInteger) throws Exception;

	public abstract String Update(AlphaGuardLines paramGuardLines) throws Exception;

	public abstract List<AlphaGuardLines> findAll() throws Exception;

	public abstract List<AlphaGuardLines> findBetween(Date fromdate, Date todate) throws Exception;
}
