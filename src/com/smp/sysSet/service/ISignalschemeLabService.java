package com.smp.sysSet.service;

import com.smp.sysSet.domain.Signalschemelab;
import java.util.List;

public abstract interface ISignalschemeLabService
{
  public abstract String Insert(Signalschemelab paramSignalschemelab)
    throws Exception;

  public abstract String Update(Signalschemelab paramSignalschemelab)
    throws Exception;

  public abstract String Delete(Integer paramInteger)
    throws Exception;

  public abstract Signalschemelab FindById(Integer paramInteger)
    throws Exception;

  public abstract List<Signalschemelab> FindAll()
    throws Exception;

  public abstract List<Signalschemelab> FindByCondition(String paramString1, String paramString2)
    throws Exception;
}
