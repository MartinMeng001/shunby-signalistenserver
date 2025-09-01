/*****需要修改的表*****
BAS_Holiday  
BAS_MapGeograph
BAS_Region
BAS_Road
BAS_Route
BAS_Special
BAS_SpecialPeriod
CoordinationLine
PUB_Actor
PUB_User
SignalPhaseLab
coorregion
recommendrec
signal
signaldayplan
signaldayplanLab
signaldayschedule
signaldayscheduleLab
signalperiodschedule
signalscheme
signalschemeLab
stagetable
stagetableLab
**********************/

-------------------------------------------------------------------
alter table stagetableLab  add isactive_temp number;
alter table  stagetableLab  modify isactive null;
update  stagetableLab  set isactive_temp=isactive,isactive=null;
commit;
alter table  stagetableLab  modify isactive char(1);
update  stagetableLab  set isactive=isactive_temp,isactive_temp=null;
commit;
alter table  stagetableLab  drop column isactive_temp;
alter table  stagetableLab  modify isactive default 1 not null;


-------------------------------------------------------------------
alter table stagetable  add isactive_temp number;
alter table  stagetable  modify isactive null;
update  stagetable  set isactive_temp=isactive,isactive=null;
commit;
alter table  stagetable  modify isactive char(1);
update  stagetable  set isactive=isactive_temp,isactive_temp=null;
commit;
alter table  stagetable  drop column isactive_temp;
alter table  stagetable  modify isactive default 1 not null;

-------------------------------------------------------------------
alter table signalschemeLab  add isactive_temp number;
alter table  signalschemeLab  modify isactive null;
update  signalschemeLab  set isactive_temp=isactive,isactive=null;
commit;
alter table  signalschemeLab  modify isactive char(1);
update  signalschemeLab  set isactive=isactive_temp,isactive_temp=null;
commit;
alter table  signalschemeLab  drop column isactive_temp;
alter table  signalschemeLab  modify isactive default 1 not null;

-------------------------------------------------------------------
alter table signalscheme  add isactive_temp number;
alter table  signalscheme  modify isactive null;
update  signalscheme  set isactive_temp=isactive,isactive=null;
commit;
alter table  signalscheme  modify isactive char(1);
update  signalscheme  set isactive=isactive_temp,isactive_temp=null;
commit;
alter table  signalscheme  drop column isactive_temp;
alter table  signalscheme  modify isactive default 1 not null;

-------------------------------------------------------------------
alter table signalperiodschedule  add isactive_temp number;
alter table  signalperiodschedule  modify isactive null;
update  signalperiodschedule  set isactive_temp=isactive,isactive=null;
commit;
alter table  signalperiodschedule  modify isactive char(1);
update  signalperiodschedule  set isactive=isactive_temp,isactive_temp=null;
commit;
alter table  signalperiodschedule  drop column isactive_temp;
alter table  signalperiodschedule  modify isactive default 1 not null;

-------------------------------------------------------------------
alter table signaldayscheduleLab  add isactive_temp number;
alter table  signaldayscheduleLab  modify isactive null;
update  signaldayscheduleLab  set isactive_temp=isactive,isactive=null;
commit;
alter table  signaldayscheduleLab  modify isactive char(1);
update  signaldayscheduleLab  set isactive=isactive_temp,isactive_temp=null;
commit;
alter table  signaldayscheduleLab  drop column isactive_temp;
alter table  signaldayscheduleLab  modify isactive default 1 not null;

-------------------------------------------------------------------
alter table signaldayschedule  add isactive_temp number;
alter table  signaldayschedule  modify isactive null;
update  signaldayschedule  set isactive_temp=isactive,isactive=null;
commit;
alter table  signaldayschedule  modify isactive char(1);
update  signaldayschedule  set isactive=isactive_temp,isactive_temp=null;
commit;
alter table  signaldayschedule  drop column isactive_temp;
alter table  signaldayschedule  modify isactive default 1 not null;

-------------------------------------------------------------------
alter table signaldayplanLab  add isactive_temp number;
alter table  signaldayplanLab  modify isactive null;
update  signaldayplanLab  set isactive_temp=isactive,isactive=null;
commit;
alter table  signaldayplanLab  modify isactive char(1);
update  signaldayplanLab  set isactive=isactive_temp,isactive_temp=null;
commit;
alter table  signaldayplanLab  drop column isactive_temp;
alter table  signaldayplanLab  modify isactive default 1 not null;

-------------------------------------------------------------------
alter table signaldayplan  add isactive_temp number;
alter table  signaldayplan  modify isactive null;
update  signaldayplan  set isactive_temp=isactive,isactive=null;
commit;
alter table  signaldayplan  modify isactive char(1);
update  signaldayplan  set isactive=isactive_temp,isactive_temp=null;
commit;
alter table  signaldayplan  drop column isactive_temp;
alter table  signaldayplan  modify isactive default 1 not null;

-------------------------------------------------------------------
alter table signal  add isactive_temp number;
alter table  signal  modify isactive null;
update  signal  set isactive_temp=isactive,isactive=null;
commit;
alter table  signal  modify isactive char(1);
update  signal  set isactive=isactive_temp,isactive_temp=null;
commit;
alter table  signal  drop column isactive_temp;
alter table  signal  modify isactive default 1 not null;


-------------------------------------------------------------------
alter table recommendrec  add isactive_temp number;
alter table  recommendrec  modify isactive null;
update  recommendrec  set isactive_temp=isactive,isactive=null;
commit;
alter table  recommendrec  modify isactive char(1);
update  recommendrec  set isactive=isactive_temp,isactive_temp=null;
commit;
alter table  recommendrec  drop column isactive_temp;
alter table  recommendrec  modify isactive default 1 not null;

-------------------------------------------------------------------
alter table coorregion  add isactive_temp number;
alter table  coorregion  modify isactive null;
update  coorregion  set isactive_temp=isactive,isactive=null;
commit;
alter table  coorregion  modify isactive char(1);
update  coorregion  set isactive=isactive_temp,isactive_temp=null;
commit;
alter table  coorregion  drop column isactive_temp;
alter table  coorregion  modify isactive default 1 not null;

-------------------------------------------------------------------
alter table SignalPhaseLab  add isactive_temp number;
alter table  SignalPhaseLab  modify isactive null;
update  SignalPhaseLab  set isactive_temp=isactive,isactive=null;
commit;
alter table  SignalPhaseLab  modify isactive char(1);
update  SignalPhaseLab  set isactive=isactive_temp,isactive_temp=null;
commit;
alter table  SignalPhaseLab  drop column isactive_temp;
alter table  SignalPhaseLab  modify isactive default 1 not null;

-------------------------------------------------------------------
alter table PUB_User  add isactive_temp number;
alter table  PUB_User  modify isactive null;
update  PUB_User  set isactive_temp=isactive,isactive=null;
commit;
alter table  PUB_User  modify isactive char(1);
update  PUB_User  set isactive=isactive_temp,isactive_temp=null;
commit;
alter table  PUB_User  drop column isactive_temp;
alter table  PUB_User  modify isactive default 1 not null;


-------------------------------------------------------------------
alter table PUB_Actor  add isactive_temp number;
alter table  PUB_Actor  modify isactive null;
update  PUB_Actor  set isactive_temp=isactive,isactive=null;
commit;
alter table  PUB_Actor  modify isactive char(1);
update  PUB_Actor  set isactive=isactive_temp,isactive_temp=null;
commit;
alter table  PUB_Actor  drop column isactive_temp;
alter table  PUB_Actor  modify isactive default 1 not null;

-------------------------------------------------------------------
alter table CoordinationLine  add isactive_temp number;
alter table  CoordinationLine  modify isactive null;
update  CoordinationLine  set isactive_temp=isactive,isactive=null;
commit;
alter table  CoordinationLine  modify isactive char(1);
update  CoordinationLine  set isactive=isactive_temp,isactive_temp=null;
commit;
alter table  CoordinationLine  drop column isactive_temp;
alter table  CoordinationLine  modify isactive default 1 not null;

-------------------------------------------------------------------
alter table BAS_Holiday  add isactive_temp number;
alter table  BAS_Holiday  modify isactive null;
update  BAS_Holiday  set isactive_temp=isactive,isactive=null;
commit;
alter table  BAS_Holiday  modify isactive char(1);
update  BAS_Holiday  set isactive=isactive_temp,isactive_temp=null;
commit;
alter table  BAS_Holiday  drop column isactive_temp;
alter table  BAS_Holiday  modify isactive default 1 not null;
-------------------------------------------------------------------
alter table BAS_MapGeograph  add isactive_temp number;
alter table  BAS_MapGeograph  modify isactive null;
update  BAS_MapGeograph  set isactive_temp=isactive,isactive=null;
commit;
alter table  BAS_MapGeograph  modify isactive char(1);
update  BAS_MapGeograph  set isactive=isactive_temp,isactive_temp=null;
commit;
alter table  BAS_MapGeograph  drop column isactive_temp;
alter table  BAS_MapGeograph  modify isactive default 1 not null;

-------------------------------------------------------------------
alter table BAS_Region  add isactive_temp number;
alter table  BAS_Region  modify isactive null;
update  BAS_Region  set isactive_temp=isactive,isactive=null;
commit;
alter table  BAS_Region  modify isactive char(1);
update  BAS_Region  set isactive=isactive_temp,isactive_temp=null;
commit;
alter table  BAS_Region  drop column isactive_temp;
alter table  BAS_Region  modify isactive default 1 not null;

-------------------------------------------------------------------
alter table BAS_Road  add isactive_temp number;
alter table  BAS_Road  modify isactive null;
update  BAS_Road  set isactive_temp=isactive,isactive=null;
commit;
alter table  BAS_Road  modify isactive char(1);
update  BAS_Road  set isactive=isactive_temp,isactive_temp=null;
commit;
alter table  BAS_Road  drop column isactive_temp;
alter table  BAS_Road  modify isactive default 1 not null;

-------------------------------------------------------------------
alter table BAS_Route  add isactive_temp number;
alter table  BAS_Route  modify isactive null;
update  BAS_Route  set isactive_temp=isactive,isactive=null;
commit;
alter table  BAS_Route  modify isactive char(1);
update  BAS_Route  set isactive=isactive_temp,isactive_temp=null;
commit;
alter table  BAS_Route  drop column isactive_temp;
alter table  BAS_Route  modify isactive default 1 not null;

-------------------------------------------------------------------
alter table BAS_Special  add isactive_temp number;
alter table  BAS_Special  modify isactive null;
update  BAS_Special  set isactive_temp=isactive,isactive=null;
commit;
alter table  BAS_Special  modify isactive char(1);
update  BAS_Special  set isactive=isactive_temp,isactive_temp=null;
commit;
alter table  BAS_Special  drop column isactive_temp;
alter table  BAS_Special  modify isactive default 1 not null;

-------------------------------------------------------------------
alter table BAS_SpecialPeriod  add isactive_temp number;
alter table  BAS_SpecialPeriod  modify isactive null;
update  BAS_SpecialPeriod  set isactive_temp=isactive,isactive=null;
commit;
alter table  BAS_SpecialPeriod  modify isactive char(1);
update  BAS_SpecialPeriod  set isactive=isactive_temp,isactive_temp=null;
commit;
alter table  BAS_SpecialPeriod  drop column isactive_temp;
alter table  BAS_SpecialPeriod  modify isactive default 1 not null;

















