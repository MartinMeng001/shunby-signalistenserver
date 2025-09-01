package com.smp.sysSet.service;

import com.smp.sysSet.domain.Signaloperation;
import java.util.List;

public abstract interface ISignaloperation
{
  public abstract List<Signaloperation> FindAll()
    throws Exception;

  public abstract void Update(Signaloperation paramSignaloperation)
    throws Exception;
}

