package com.smp.sysSet.serviceImpl;

import java.util.List;

import com.smp.common.ApplicationContextFactory;
import com.smp.common.ErrorInfo;
import com.smp.sysSet.dalImpl.AlphaGuardLineCrossesDAO;
import com.smp.sysSet.domain.AlphaGuardLineCrosses;
import com.smp.sysSet.service.IAlphaGuardLineCrossesService;

public class AlphaGuardLineCrossesService implements IAlphaGuardLineCrossesService {

	@Override
	public String save(AlphaGuardLineCrosses paramGuardLines) throws Exception {
	     try
	     {
	    	 AlphaGuardLineCrossesDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).save(paramGuardLines);
	    	 return ErrorInfo.GetErrorMessage(1); 
	     } catch (Exception e) {
	    	 System.out.println("AlphaGuardLineCrossesService save exception: "+e.toString());
	     }
	     return ErrorInfo.GetErrorMessage(2);
	}

	@Override
	public String delete(Integer paramInteger) throws Exception {
	     try
	     {
	    	 AlphaGuardLineCrosses transientInstance = AlphaGuardLineCrossesDAO.getFromApplicationContext(
	         ApplicationContextFactory.CreateInstance()).findById((long)paramInteger.intValue());
	       //transientInstance.setIsactive("0");
	    	 AlphaGuardLineCrossesDAO.getFromApplicationContext(
	         ApplicationContextFactory.CreateInstance()).delete(
	         transientInstance);
	       return ErrorInfo.GetErrorMessage(1); } catch (Exception e) {
	     }
	     return ErrorInfo.GetErrorMessage(2);
	}

	@Override
	public AlphaGuardLineCrosses findById(long id) throws Exception {
	     try
	     {
	    	 return AlphaGuardLineCrossesDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findById(id);
	     } catch (Exception e) {
	     }
	     return null;
	}

	@Override
	public String Update(AlphaGuardLineCrosses paramGuardLines) throws Exception {
	     try
	     {
	    	 AlphaGuardLineCrossesDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).update(paramGuardLines);
	       return ErrorInfo.GetErrorMessage(1); } catch (Exception e) {
	     }
	     return ErrorInfo.GetErrorMessage(2);
	}

	@Override
	public List<AlphaGuardLineCrosses> findByGuardLineSeqId(long seqid) throws Exception {
	     try
	     {
	    	 return AlphaGuardLineCrossesDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findByGuardLineSeqId(seqid);
	     } catch (Exception e) {
	     }
	     return null;
	}

	@Override
	public List<AlphaGuardLineCrosses> findAll() throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

}
