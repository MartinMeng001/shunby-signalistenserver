package com.smp.sysSet.service;

import com.smp.sysSet.domain.Signaldayschedule;
import java.util.List;

public abstract interface ISignalWeekscheduleService
{
  public abstract String Update(List<Signaldayschedule> paramList)
    throws Exception;

  public abstract String Write(Integer paramInteger)
    throws Exception;

  public abstract List<Signaldayschedule> FindBySingalId(Integer paramInteger)
    throws Exception;
}

