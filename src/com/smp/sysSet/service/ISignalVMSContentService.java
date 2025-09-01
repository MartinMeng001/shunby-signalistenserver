package com.smp.sysSet.service;

import com.smp.sysSet.domain.Signalvmscontent;
import java.util.List;

public abstract interface ISignalVMSContentService
{
  public abstract String Update(List<Signalvmscontent> paramList)
    throws Exception;

  public abstract String Write(Integer paramInteger)
    throws Exception;

  public abstract List<Signalvmscontent> FindBySingalId(Integer paramInteger)
    throws Exception;
}
