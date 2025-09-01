package com.smp.sysSet.service;

import com.smp.sysSet.domain.Stagetable;
import java.util.List;

public abstract interface IStagetableService
{
  public abstract String Insert(Stagetable paramStagetable)
    throws Exception;

  public abstract String Update(Stagetable paramStagetable)
    throws Exception;

  public abstract String Delete(Integer paramInteger)
    throws Exception;

  public abstract Stagetable FindById(Integer paramInteger)
    throws Exception;

  public abstract List<Stagetable> FindAll()
    throws Exception;

  public abstract List<Stagetable> FindBySignal(Integer paramInteger)
    throws Exception;
}
