package com.smp2.simpleFunctions;

import java.util.ArrayList;
import java.util.List;

public class Scheme {
	private List<Integer> greentime = new ArrayList<>();
	private List<Integer> mingreentime = new ArrayList<>();
	private List<Integer> maxgreentime = new ArrayList<>();
	
	protected void initAllData() {
		greentime.clear();
		mingreentime.clear();
		maxgreentime.clear();
	}
	public void setGreentimeData(int[] gntime, int[] mingntime, int[] maxgntime) {
		initAllData();
		if(gntime!=null) {
			for(int i=0;i<gntime.length;i++)greentime.add(gntime[i]);
		}
		if(mingntime!=null) {
			for(int i=0;i<mingntime.length;i++)mingreentime.add(mingntime[i]);
		}
		if(maxgntime!=null) {
			for(int i=0;i<maxgntime.length;i++)maxgreentime.add(maxgntime[i]);
		}
	}
	public int getCycleValue() {
		int ret = 0;
		for(int i=0;i<greentime.size();i++)ret+=greentime.get(i);
		return ret;
	}
	public int getMinCycleValue() {
		int ret = 0;
		for(int i=0;i<mingreentime.size();i++) ret+=mingreentime.get(i);
		return ret;
	}
	public int getMaxCycleValue() {
		int ret = 0;
		for(int i=0;i<maxgreentime.size();i++) ret+=maxgreentime.get(i);
		return ret;
	}
}
