package com.smp.sysSet.action;

import java.util.Comparator;
import java.util.Map;

//import net.sourceforge.pinyin4j.PinyinHelper;

@SuppressWarnings("unchecked")
public class OrderByCrossName implements Comparator<Map> {

	public int compare(Map o1, Map o2) {
		char[] c1 = o1.get("name").toString().toCharArray();
		char[] c2 = o2.get("name").toString().toCharArray();
		
		StringBuffer sb1 = new StringBuffer();
		StringBuffer sb2 = new StringBuffer();
		
		//转换成拼音
		//转换成拼音
		for (int i = 0; i < c1.length; i++) {
			sb1.append(c1[i]);
//			if (vd(c1[i])) {
//				sb1.append(concatPinyinStringArray(PinyinHelper.toHanyuPinyinStringArray(c1[i])));
//			} else {
//				sb1.append(c1[i]);
//			}
		}
		
		for (int i = 0; i < c2.length; i++) {
			sb2.append(c2[i]);
//			if (vd(c2[i])) {
//				sb2.append(concatPinyinStringArray(PinyinHelper.toHanyuPinyinStringArray(c2[i])));
//			} else {
//				sb2.append(c2[i]);
//			}
		}
		
		String s1String = sb1.toString();
		String s2String = sb2.toString();
		
		return s1String.compareTo(s2String);
	}

	
	private String concatPinyinStringArray(String[] pinyinArray) {
		StringBuffer pinyinSbf = new StringBuffer();
		
		if ((pinyinArray != null) && (pinyinArray.length > 0)) {
			for (int i = 0; i < pinyinArray.length; i++) {
				pinyinSbf.append(pinyinArray[i]);
			}
		}

		return pinyinSbf.toString();
	}
	
	public boolean vd(char c)
	{
		boolean isGB2312=false;
		byte[] bytes=(""+c).getBytes();
		if(bytes.length==2)
		{
			int[] ints=new int[2];
			ints[0]=bytes[0]& 0xff;
			ints[1]=bytes[1]& 0xff;
			if(ints[0]>=0x81 && ints[0]<=0xFE && ints[1]>=0x40 && ints[1]<=0xFE)
			{
				isGB2312=true;
			}
		}
		return isGB2312;
	}
}
