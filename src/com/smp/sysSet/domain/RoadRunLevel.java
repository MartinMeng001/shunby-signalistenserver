 package com.smp.sysSet.domain;
 
 import java.util.ArrayList;
 import java.util.List;
 
 public class RoadRunLevel
 {
   private int RoadID;
   private String RoadName;
   public List<LevelClass> LevelClasses = new ArrayList();
 
   public int getRoadID()
   {
     return this.RoadID;
   }
   public void setRoadID(int roadID) {
     this.RoadID = roadID;
   }
   public String getRoadName() {
     return this.RoadName;
   }
   public void setRoadName(String roadName) {
     this.RoadName = roadName;
   }
 
   public List<LevelClass> getLevelClasses()
   {
     return this.LevelClasses;
   }
   public void setLevelClasses(List<LevelClass> levelClasses) {
     this.LevelClasses = levelClasses;
   }
 }

