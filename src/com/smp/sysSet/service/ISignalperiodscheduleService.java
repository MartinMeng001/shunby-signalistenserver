package com.smp.sysSet.service;

import com.smp.sysSet.domain.Signalperiodschedule;
import java.util.List;

public abstract interface ISignalperiodscheduleService
{
  public abstract String Update(List<Signalperiodschedule> paramList)
    throws Exception;

  public abstract String updateSchemeNo(Integer paramInteger)
    throws Exception;

  public abstract String Write(Integer paramInteger)
    throws Exception;

  public abstract List<Signalperiodschedule> FindBySingalId(Integer paramInteger)
    throws Exception;
}
