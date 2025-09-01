package com.smp.sysSet.action;

import java.util.Comparator;
import java.util.Map;

//import net.sourceforge.pinyin4j.PinyinHelper;

@SuppressWarnings("unchecked")
public class OrderByCrossCode implements Comparator<Map> {

	public int compare(Map o1, Map o2) {
		return o1.get("code").toString().compareTo(o2.get("code").toString());
//		char[] c1 = o1.get("code").toString().toCharArray();
//		char[] c2 = o2.get("code").toString().toCharArray();
//		
//		StringBuffer sb1 = new StringBuffer();
//		StringBuffer sb2 = new StringBuffer();
//		
//		//转换成拼音
//		//转换成拼音
//		for (int i = 0; i < c1.length; i++) {
//			if (vd(c1[i])) {
//				sb1.append(concatPinyinStringArray(PinyinHelper.toHanyuPinyinStringArray(c1[i])));
//			} else {
//				sb1.append(c1[i]);
//			}
//		}
//		
//		for (int i = 0; i < c2.length; i++) {
//			if (vd(c2[i])) {
//				sb2.append(concatPinyinStringArray(PinyinHelper.toHanyuPinyinStringArray(c2[i])));
//			} else {
//				sb2.append(c2[i]);
//			}
//		}
//		
//		String s1String = sb1.toString();
//		String s2String = sb2.toString();
//		
//		return s1String.compareTo(s2String);
	}

}
