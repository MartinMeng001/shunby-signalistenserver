package com.smp.sysSet.service;

import com.smp.sysSet.domain.Signalexoutput;
import java.util.List;

public abstract interface ISignalExoutputService
{
  public abstract String Update(List<Signalexoutput> paramList)
    throws Exception;

  public abstract String Write(Integer paramInteger)
    throws Exception;

  public abstract String UpdateOne(Signalexoutput paramSignalexoutput)
    throws Exception;

  public abstract List<Signalexoutput> FindBySingalId(Integer paramInteger)
    throws Exception;

  public abstract Signalexoutput FindById(Integer paramInteger)
    throws Exception;
}
