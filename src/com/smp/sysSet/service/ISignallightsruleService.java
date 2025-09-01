package com.smp.sysSet.service;

import com.smp.sysSet.domain.Signallightsrule;
import java.util.List;

public abstract interface ISignallightsruleService
{
  public abstract String Clear(Integer paramInteger)
    throws Exception;

  public abstract String Clear(Integer paramInteger, String paramString)
    throws Exception;

  public abstract String exec(String paramString)
    throws Exception;

  public abstract String Set(List<Signallightsrule> paramList)
    throws Exception;

  public abstract String Write(Integer paramInteger)
    throws Exception;

  public abstract List<Signallightsrule> FindBySingalId(Integer paramInteger)
    throws Exception;
}
