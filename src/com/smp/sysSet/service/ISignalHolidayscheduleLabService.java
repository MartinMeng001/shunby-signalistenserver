package com.smp.sysSet.service;

import com.smp.sysSet.domain.Signaldayschedulelab;
import java.util.List;

public abstract interface ISignalHolidayscheduleLabService
{
  public abstract String Insert(Signaldayschedulelab paramSignaldayschedulelab)
    throws Exception;

  public abstract String Update(Signaldayschedulelab paramSignaldayschedulelab)
    throws Exception;

  public abstract String Delete(Integer paramInteger)
    throws Exception;

  public abstract Signaldayschedulelab FindById(Integer paramInteger)
    throws Exception;

  public abstract List<Signaldayschedulelab> FindAll()
    throws Exception;

  public abstract List<Signaldayschedulelab> FindByCondition(String paramString1, String paramString2)
    throws Exception;
}
