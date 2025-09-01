package com.smp.sysSet.service;

import java.util.List;

import com.smp.sysSet.domain.BaiduyunmapCrosstable;

public abstract interface IBaiduyunmapCrosstableService {
	public abstract String save(BaiduyunmapCrosstable param) throws Exception;

	public abstract String delete(Integer paramInteger) throws Exception;

	public abstract String Update(BaiduyunmapCrosstable param) throws Exception;

	public abstract List<BaiduyunmapCrosstable> findAll() throws Exception;

	public abstract List<BaiduyunmapCrosstable> findBetween(int fromindex, int toindex) throws Exception;
    public abstract List<BaiduyunmapCrosstable> findByCrossid(int crossid) throws Exception;
}
