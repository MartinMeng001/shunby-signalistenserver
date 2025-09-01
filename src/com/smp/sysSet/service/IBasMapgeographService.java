package com.smp.sysSet.service;

import com.smp.sysSet.domain.BasMapgeograph;
import java.util.List;

public abstract interface IBasMapgeographService
{
  public abstract String save(BasMapgeograph paramBasMapgeograph)
    throws Exception;

  public abstract List findAll()
    throws Exception;

  public abstract String delete(Integer paramInteger)
    throws Exception;

  public abstract String Update(BasMapgeograph paramBasMapgeograph)
    throws Exception;

  public abstract BasMapgeograph findById(Integer paramInteger)
    throws Exception;

  public abstract BasMapgeograph findBydefault(Integer paramInteger)
    throws Exception;
}
