package com.smp.sysSet.service;

import com.smp.sysSet.domain.Signallights;
import java.util.List;

public abstract interface ISignallightsService
{
  public abstract String Update(List<Signallights> paramList)
    throws Exception;

  public abstract String Write(Integer paramInteger)
    throws Exception;

  public abstract List<Signallights> FindBySingalId(Integer paramInteger)
    throws Exception;
}
