package com.smp.sysSet.service;

import com.smp.sysSet.domain.Signaldayplanlab;
import java.util.List;

public abstract interface ISignaldayplanLabService
{
  public abstract String Insert(Signaldayplanlab paramSignaldayplanlab)
    throws Exception;

  public abstract String Update(Signaldayplanlab paramSignaldayplanlab)
    throws Exception;

  public abstract String Delete(Integer paramInteger)
    throws Exception;

  public abstract Signaldayplanlab FindById(Integer paramInteger)
    throws Exception;

  public abstract List<Signaldayplanlab> FindAll()
    throws Exception;

  public abstract List<Signaldayplanlab> FindByCondition(String paramString1, String paramString2)
    throws Exception;
}
