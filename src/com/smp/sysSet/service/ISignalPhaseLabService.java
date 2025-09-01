package com.smp.sysSet.service;

import com.smp.sysSet.domain.Signalphaselab;
import java.util.List;

public abstract interface ISignalPhaseLabService
{
  public abstract String Insert(Signalphaselab paramSignalphaselab)
    throws Exception;

  public abstract String Update(Signalphaselab paramSignalphaselab)
    throws Exception;

  public abstract String Delete(Integer paramInteger)
    throws Exception;

  public abstract Signalphaselab FindById(Integer paramInteger)
    throws Exception;

  public abstract List<Signalphaselab> FindAll()
    throws Exception;

  public abstract List<Signalphaselab> FindByCondition(String paramString1, String paramString2)
    throws Exception;
}
