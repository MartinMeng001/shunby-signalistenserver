package com.smp.sysSet.service;

import com.smp.sysSet.domain.Signal;
import com.smp.sysSet.domain.Specialline;
import com.smp.sysSet.domain.Specialservicecontrol;
import com.smp.sysSet.domain.Specialservicecross;
import java.util.List;

public abstract interface ISpecialLineService
{
  public abstract String Insert(Specialline paramSpecialline)
    throws Exception;

  public abstract String Merge(Specialline paramSpecialline)
    throws Exception;

  public abstract String Update(Specialline paramSpecialline)
    throws Exception;

  public abstract String Delete(Integer paramInteger)
    throws Exception;

  public abstract Specialline FindById(Integer paramInteger)
    throws Exception;

  public abstract List<Specialline> FindAll()
    throws Exception;

  public abstract List<Signal> FindByLineId(Integer paramInteger)
    throws Exception;

  public abstract String SaveItem(Integer paramInteger, List<Specialservicecross> paramList)
    throws Exception;

  public abstract List<Specialservicecross> FindItemById(Integer paramInteger)
    throws Exception;

  public abstract String InsertControl(Integer paramInteger, List<Specialservicecontrol> paramList)
    throws Exception;

  public abstract String UpdateControl(Integer paramInteger, List<Specialservicecontrol> paramList)
    throws Exception;

  public abstract List<Specialservicecontrol> FindAllControl(Integer paramInteger)
    throws Exception;

  public abstract String WriteControl(Integer paramInteger)
    throws Exception;
}
