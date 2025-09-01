package com.smp.sysSet.service;

import java.util.List;

public abstract interface ICommonService
{
  public abstract String UpdateSignalEvent(Integer paramInteger1, String paramString1, String paramString2, Integer paramInteger2, String paramString3, Integer paramInteger3, String paramString4, String paramString5)
    throws Exception;

  public abstract String UpdateDetectionData(String paramString, Object paramObject1, Object paramObject2, Object paramObject3, Object paramObject4, Object paramObject5, Object paramObject6, Object paramObject7, Object paramObject8, Object paramObject9, Object paramObject10, Object paramObject11, Object paramObject12, int paramInt)
    throws Exception;

  public abstract String GreenWaveAlgorithm(int paramInt, double paramDouble, String paramString1, String paramString2, String paramString3)
    throws Exception;

  public abstract String UpdateCoordinationCorss(int paramInt)
    throws Exception;

  public abstract List execSQLQuery(String paramString, List<Object> paramList)
    throws Exception;

  public abstract void execSQL(String paramString)
    throws Exception;

  public abstract void ExecuteSQLParams(String paramString, List<Object> paramList)
    throws Exception;

  public abstract String updateCoordinatorIssued(int paramInt)
    throws Exception;

  public abstract String updateCoordinatorRegionIssued(int paramInt)
    throws Exception;

  public abstract boolean isunique(String paramString, List<Object> paramList)
    throws Exception;
}
