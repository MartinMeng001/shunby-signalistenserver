package com.smp.test;

import java.util.ArrayList;
import java.util.List;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp.control.domain.CrossSignalControl;
import com.smp.control.domain.NewPhase;

public class test {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		CrossSignalControl c = new CrossSignalControl();
		c.setCrossingName("123");
		NewPhase tet= new NewPhase();
		tet.setSeq(1);
		List<NewPhase> dd = new ArrayList();
		dd.add(tet);
		c.setPhaselist(dd);
		System.out.println(c.getCrossingName());
		JSONObject testObj = new JSONObject();
		JSONArray array = new JSONArray();
		List<Integer> testlist = new ArrayList<>();
		//array.add(testlist);
		testObj.put("Test", testlist);
		System.out.println(testObj.toJSONString());
		try {
			CrossSignalControl c2 = (CrossSignalControl)c.clone();
			c.setCrossingName("456");
			c.getPhaselist().get(0).setSeq(2);
			System.out.println(c2.getPhaselist().get(0).getSeq());
		} catch (CloneNotSupportedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
