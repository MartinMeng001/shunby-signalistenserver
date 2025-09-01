 package com.smp.sysSet.action;
 
 import java.util.Comparator;
 import java.util.Map;
 
 public class OrderByTwiceProperty
   implements Comparator<Map>
 {
   public int compare(Map o1, Map o2)
   {
     if (o1.get("starthour").toString().equals(o2.get("starthour").toString()))
     {
       return Integer.valueOf(o1.get("startminute").toString()).compareTo(Integer.valueOf(o2.get("startminute").toString()));
     }
 
     return Integer.valueOf(o1.get("starthour").toString()).compareTo(Integer.valueOf(o2.get("starthour").toString()));
   }
 }

