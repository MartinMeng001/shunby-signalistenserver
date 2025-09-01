package com.smp.sysSet.service;

import com.smp.sysSet.domain.Signalphase;
import java.util.List;

public abstract interface ISignalPhaseService
{
  public abstract String Update(List<Signalphase> paramList)
    throws Exception;

  public abstract String Write(Integer paramInteger)
    throws Exception;

  public abstract List<Signalphase> FindBySingalId(Integer paramInteger)
    throws Exception;
}

