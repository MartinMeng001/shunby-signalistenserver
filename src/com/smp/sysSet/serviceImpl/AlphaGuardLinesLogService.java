package com.smp.sysSet.serviceImpl;

import java.util.Date;
import java.util.List;

import com.smp.common.ApplicationContextFactory;
import com.smp.common.ErrorInfo;
import com.smp.sysSet.dalImpl.AlphaGuardLinesLogDAO;
import com.smp.sysSet.domain.AlphaGuardLinesLog;
import com.smp.sysSet.service.IAlphaGuardLinesLogService;

public class AlphaGuardLinesLogService implements IAlphaGuardLinesLogService {

	@Override
	public String save(AlphaGuardLinesLog paramGuardLinesLog) throws Exception {
		// TODO Auto-generated method stub
		try {
			AlphaGuardLinesLogDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).save(paramGuardLinesLog);
			return ErrorInfo.GetErrorMessage(1);
		}catch(Exception e) {
			System.out.println("AlphaGuardLinesLogService save exception: "+e.toString());
		}
		return ErrorInfo.GetErrorMessage(2);
	}

	@Override
	public String delete(Integer paramInteger) throws Exception {
		// TODO Auto-generated method stub
		try {
			AlphaGuardLinesLog transientInstance = AlphaGuardLinesLogDAO.getFromApplicationContext(
			         ApplicationContextFactory.CreateInstance()).findById((long)paramInteger.intValue());
			if(transientInstance!=null) {
				AlphaGuardLinesLogDAO.getFromApplicationContext(
				         ApplicationContextFactory.CreateInstance()).delete(
				         transientInstance);
			}
			return ErrorInfo.GetErrorMessage(1); 
		}catch(Exception e) {
			
		}
		return ErrorInfo.GetErrorMessage(2);
	}

	@Override
	public AlphaGuardLinesLog findById(long id) throws Exception {
		// TODO Auto-generated method stub
		try {
			return AlphaGuardLinesLogDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findById(id);
		} catch(Exception ex) {
			ex.printStackTrace();
		}
		return null;
	}

	@Override
	public List<AlphaGuardLinesLog> findAll() throws Exception {
		// TODO Auto-generated method stub
		try {
			System.out.println("AlphaGuardLinesLog findAll enter ");
			return AlphaGuardLinesLogDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findAll();
		} catch(Exception ex) {
			//ex.printStackTrace();
			System.out.println("AlphaGuardLinesLog findAll "+ex.toString());
		}
		return null;
	}

	@Override
	public List<AlphaGuardLinesLog> findByGuardLineId(long guardlineid) throws Exception {
		// TODO Auto-generated method stub
		try {
			return AlphaGuardLinesLogDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findByGuardLineId(guardlineid);
		} catch(Exception ex) {
			ex.printStackTrace();
		}
		return null;
	}

	@Override
	public List<AlphaGuardLinesLog> findByGuardLineName(String guardlinename) throws Exception {
		// TODO Auto-generated method stub
		try {
			return AlphaGuardLinesLogDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findByGuardLineName(guardlinename);
		} catch(Exception ex) {
			ex.printStackTrace();
		}
		return null;
	}

	@Override
	public List<AlphaGuardLinesLog> findBetween(Date fromdate, Date todate) throws Exception {
		// TODO Auto-generated method stub
		try {
			return AlphaGuardLinesLogDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findBetween(fromdate, todate);
		} catch(Exception ex) {
			ex.printStackTrace();
		}
		return null;
	}

}
