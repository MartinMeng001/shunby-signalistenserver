package com.smp.sysSet.service;

import com.smp.sysSet.domain.BasVideo;
import java.util.List;
import java.util.Set;

public abstract interface IBasVedioService
{
  public abstract void Update(Set<BasVideo> paramSet)
    throws Exception;

  public abstract List<BasVideo> FindById(Integer paramInteger)
    throws Exception;
}
