package com.smp.sysSet.service;

import com.smp.sysSet.domain.Signaldetector;
import java.util.List;

public abstract interface ISignalDetectorService
{
  public abstract String Update(List<Signaldetector> paramList)
    throws Exception;

  public abstract String Write(Integer paramInteger)
    throws Exception;

  public abstract List<Signaldetector> FindBySingalId(Integer paramInteger)
    throws Exception;
}

