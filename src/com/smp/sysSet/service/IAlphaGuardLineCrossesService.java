package com.smp.sysSet.service;

import java.util.List;

import com.smp.sysSet.domain.AlphaGuardLineCrosses;

public interface IAlphaGuardLineCrossesService {
	public abstract String save(AlphaGuardLineCrosses paramGuardLines) throws Exception;

	public abstract String delete(Integer paramInteger) throws Exception;
	public abstract AlphaGuardLineCrosses findById(long id) throws Exception;
	public abstract String Update(AlphaGuardLineCrosses paramGuardLines) throws Exception;
	public abstract List<AlphaGuardLineCrosses> findByGuardLineSeqId(long seqid) throws Exception;
	public abstract List<AlphaGuardLineCrosses> findAll() throws Exception;
}
