package com.smp.sysSet.service;

import java.util.List;

import com.smp.sysSet.domain.AlphaAlarmPhoneNumber;

public abstract interface IAlphaAlarmPhoneNumberService {
	public abstract String save(AlphaAlarmPhoneNumber paramAnalysisResult) throws Exception;

	public abstract String delete(Integer paramInteger) throws Exception;

	public abstract String Update(AlphaAlarmPhoneNumber paramAnalysisResult) throws Exception;

	public abstract List<AlphaAlarmPhoneNumber> findAll() throws Exception;

	public abstract List<AlphaAlarmPhoneNumber> findBetween(int fromindex, int toindex) throws Exception;
}
