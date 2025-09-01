package com.smp.sysSet.service;

import com.smp.sysSet.domain.Signalvideo;
import java.util.List;

public abstract interface ISignalVideoService
{
  public abstract String Update(List<Signalvideo> paramList)
    throws Exception;

  public abstract String Write(Integer paramInteger)
    throws Exception;

  public abstract List<Signalvideo> FindBySingalId(Integer paramInteger)
    throws Exception;
}
