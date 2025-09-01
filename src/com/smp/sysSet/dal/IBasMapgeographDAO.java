package com.smp.sysSet.dal;

import com.smp.sysSet.domain.BasMapgeograph;
import java.util.List;

public abstract interface IBasMapgeographDAO
{
  public abstract void save(BasMapgeograph paramBasMapgeograph);

  public abstract List findAll();

  public abstract void delete(BasMapgeograph paramBasMapgeograph);

  public abstract void update(BasMapgeograph paramBasMapgeograph);

  public abstract BasMapgeograph findById(int paramInt);
}

