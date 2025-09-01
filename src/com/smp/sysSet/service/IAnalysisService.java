package com.smp.sysSet.service;

import java.util.List;
import java.util.Map;

public abstract interface IAnalysisService
{
  public abstract List<Map> analysis(String paramString1, String paramString2, String paramString3, String paramString4, String paramString5, String paramString6)
    throws Exception;

  public abstract List<Map> analysisperiod(String paramString1, String paramString2, String paramString3, String paramString4)
    throws Exception;

  public abstract String signalCopy(String paramString1, String paramString2)
    throws Exception;
}
