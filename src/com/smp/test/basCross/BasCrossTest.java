package com.smp.test.basCross;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.smp.sysSet.domain.BasChannelization;
import com.smp.sysSet.domain.BasCross;
import com.smp.sysSet.serviceImpl.BasCrossService;

import junit.framework.TestCase;

public class BasCrossTest extends TestCase {

	private BasCrossService test = new BasCrossService();
	public void testSave() {
		BasCross mdl = new BasCross();
		mdl.setName("A2");
		mdl.setCode("B");
		mdl.setShape("C");
		mdl.setLongtitude((double)123);
		mdl.setLatitude((double)213);
		mdl.setLength(3);		
		mdl.setIsvalid("1");
		mdl.setIsactive("1");
	    
//		BasChannelization temp = new BasChannelization();
//		temp.setDirection("1");
//		temp.setIsin(1);
//		temp.setLanenum(2);
//		temp.setInchannel("2");
//		temp.setLenthtocenter(500);
//		temp.setBasCross(mdl);
//		Set bTemp = new HashSet();
//		bTemp.add(temp);
//		
//		mdl.setBasChannelizations(bTemp);
		
		//test.save(mdl);

	}
	public void testUpdate() {
		
		BasCross mdl = new BasCross();
		mdl.setName("A1");
		mdl.setCode("D");
		mdl.setShape("C");
		mdl.setLongtitude((double)123);
		mdl.setLatitude((double)213);
		mdl.setLength(3);		
		mdl.setIsvalid("1");
		mdl.setIsactive("1");
		mdl.setCrossid(92);
	    
		BasChannelization temp = new BasChannelization();
		temp.setDirection("1");
		temp.setIsin(1);
		temp.setLanenum(2);
		temp.setInchannel("2");
		temp.setLenthtocenter((double)900);
		temp.setBasCross(mdl);
		temp.setItemid(96);
		Set bTemp = new HashSet();
		bTemp.add(temp);
		
		mdl.setBasChannelizations(bTemp);
		
		//test.Update(mdl);
	}
	
	public void testDelete() {
		
         //test.delete(92);
	}
	public void testFindByid() {
		
		//BasCross mdl= test.findById(97);
		//System.out.println(mdl.getName()+"..........");
	}
	public void testFindAll() {
		
		//List<BasCross> mdl= test.findAll();
		//System.out.println(mdl.get(0).getName());
	}
}
