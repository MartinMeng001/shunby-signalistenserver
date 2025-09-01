 package com.smp.sysSet.action;
 
 import java.util.Comparator;
 import java.util.Map;
 
 public class OrderByCrossDirection
   implements Comparator<Map>
 {
   public int compare(Map o1, Map o2)
   {
     return o1.get("direction").toString().compareTo(o2.get("direction").toString());
   }
 }

