package com.smp.sysSet.service;

import java.util.Date;
import java.util.List;

import com.smp.sysSet.domain.AlphaAnalysisResult;

public abstract interface IAlphaAnalysisResultService {
	  public abstract String save(AlphaAnalysisResult paramAnalysisResult)
		  throws Exception;

	  public abstract String delete(Integer paramInteger)
	    throws Exception;

	  public abstract String Update(AlphaAnalysisResult paramAnalysisResult)
	    throws Exception;

	  public abstract List<AlphaAnalysisResult> findAll()
	    throws Exception;
	  
	  public abstract List<AlphaAnalysisResult> findBetween(Date fromdate, Date todate)
	  	throws Exception;
}
