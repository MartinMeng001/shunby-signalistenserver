package com.smp.sysSet.service;

import com.smp.sysSet.domain.Eventtype;
import java.util.List;

public abstract interface IEventtypeService
{
  public abstract Eventtype FindByCode(Short paramShort)
    throws Exception;

  public abstract List<Eventtype> FindAll()
    throws Exception;
}
