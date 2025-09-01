package com.smp.sysSet.service;

import com.smp.sysSet.domain.Signaldayschedule;
import java.util.List;

public abstract interface ISignalWeekcheduleService
{
  public abstract String Update(List<Signaldayschedule> paramList);

  public abstract String Write(Integer paramInteger);

  public abstract List<Signaldayschedule> FindBySingalId(Integer paramInteger);
}
