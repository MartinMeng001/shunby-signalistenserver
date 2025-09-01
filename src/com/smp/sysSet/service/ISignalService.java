package com.smp.sysSet.service;

import com.smp.sysSet.domain.Signal;
import java.util.List;

public abstract interface ISignalService
{
  public abstract String SetAvailable(Integer paramInteger, String paramString)
    throws Exception;

  public abstract String Update(Signal paramSignal)
    throws Exception;

  public abstract String Delete(Integer paramInteger)
    throws Exception;

  public abstract Signal FindById(Integer paramInteger)
    throws Exception;

  public abstract List<Signal> FindAll()
    throws Exception;
}
