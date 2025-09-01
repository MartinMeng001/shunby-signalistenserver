
---修改表名称
rename signalperiodchedule to signalperiodschedule;

---设置字段为可空
ALTER TABLE signalperiodschedule MODIFY (schemeid NULLz

--增加字段
ALTER TABLE signalperiodschedule Add (endmonth  integer  NULL);
ALTER TABLE signalperiodschedule Add (endday  integer  NULL);

ALTER TABLE signaldayschedule Add (endmonth  integer  NULL);
ALTER TABLE signaldayschedule Add (endday  integer  NULL);

ALTER TABLE signalperiodschedulelab Add (endmonth  integer  NULL);
ALTER TABLE signalperiodschedulelab Add (endday  integer  NULL);