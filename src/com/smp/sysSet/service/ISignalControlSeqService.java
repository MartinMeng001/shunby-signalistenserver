package com.smp.sysSet.service;

import com.smp.sysSet.domain.Signalcontrolseq;
import java.util.List;

public abstract interface ISignalControlSeqService
{
  public abstract String Update(List<Signalcontrolseq> paramList)
    throws Exception;

  public abstract String Write(Integer paramInteger)
    throws Exception;

  public abstract List<Signalcontrolseq> FindBySingalId(Integer paramInteger)
    throws Exception;
}

