package com.smp.sysSet.service;

import com.smp.sysSet.domain.Signaldayplan;
import java.util.List;

public abstract interface ISignaldayplanService
{
  public abstract String Insert(Signaldayplan paramSignaldayplan)
    throws Exception;

  public abstract String Update(Signaldayplan paramSignaldayplan)
    throws Exception;

  public abstract String updateSchemeNo(Integer paramInteger)
    throws Exception;

  public abstract String Delete(Integer paramInteger)
    throws Exception;

  public abstract String Write(Integer paramInteger)
    throws Exception;

  public abstract Signaldayplan FindById(Integer paramInteger)
    throws Exception;

  public abstract List<Signaldayplan> FindBySingalId(Integer paramInteger)
    throws Exception;

  public abstract List<Signaldayplan> FindBySingalIdEx(Integer paramInteger)
    throws Exception;

  public abstract List<Signaldayplan> findByPSignalAndAvailable(Integer paramInteger)
    throws Exception;
}

