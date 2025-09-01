package com.smp.sysSet.service;

import java.util.List;

import com.smp.sysSet.domain.HkradarvideoDevicetable;

public abstract interface IHkradarvideoDevicetableService {
	public abstract String save(HkradarvideoDevicetable param) throws Exception;

	public abstract String delete(Integer paramInteger) throws Exception;

	public abstract String Update(HkradarvideoDevicetable param) throws Exception;

	public abstract List<HkradarvideoDevicetable> findAll() throws Exception;

	public abstract List<HkradarvideoDevicetable> findBetween(int fromindex, int toindex) throws Exception;
}