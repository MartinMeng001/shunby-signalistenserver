package com.smp.sysSet.service;

import com.smp.sysSet.domain.Detectiondata;
import java.util.List;
import java.util.Map;

public abstract interface IDetectionDataService
{
  public abstract String Insert(Detectiondata paramDetectiondata)
    throws Exception;

  public abstract List<Detectiondata> FindAll()
    throws Exception;

  public abstract List<Object[]> Query(String paramString1, String paramString2, String paramString3, int paramInt1, int paramInt2)
    throws Exception;

  public abstract List<Map> GetPeriod(String paramString1, String paramString2, String paramString3)
    throws Exception;
}

