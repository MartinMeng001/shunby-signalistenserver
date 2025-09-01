alter table signaldayschedule add(tomonth integer null,today integer null);
alter table signaldayplanitem add(endHour integer null,endMinute integer null,endSecond integer null);
alter table signaldayplanperiod add(endHour integer null,endMinute integer null,endSecond integer null);

alter table signaldayplanitem modify labid null;