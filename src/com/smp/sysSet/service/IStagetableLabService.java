package com.smp.sysSet.service;

import com.smp.sysSet.domain.Stagetablelab;
import java.util.List;

public abstract interface IStagetableLabService
{
  public abstract String Insert(Stagetablelab paramStagetablelab)
    throws Exception;

  public abstract String Update(Stagetablelab paramStagetablelab)
    throws Exception;

  public abstract String Delete(Integer paramInteger)
    throws Exception;

  public abstract Stagetablelab FindById(Integer paramInteger)
    throws Exception;

  public abstract List<Stagetablelab> FindAll()
    throws Exception;

  public abstract List<Stagetablelab> FindByCondition(String paramString1, String paramString2)
    throws Exception;
}
