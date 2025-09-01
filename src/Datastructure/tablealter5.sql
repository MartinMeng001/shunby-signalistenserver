
 

  
-----创建临时表 
/* 
create global temporary table temp_perid(period char(1),fromdate date,todate date)
ON COMMIT DELETE ROWS;

drop table temp_perid
*/

declare 
cut integer;
begin
select count(1) into cut from tab where tname=upper('temp_perid');
if cut<>0 then
  execute immediate '
  drop table temp_perid';
end if;  
execute immediate '
create global temporary table temp_perid 
(period char(1),fromdate date,todate date) on commit delete rows ';
end;
/

/*
        p_Statistics 参数 TimeUnits的含义 1：1分钟，2：5分钟，3：15分钟，4：1小时，5：日（1天），6：月（1月），7：年（1年）
        p_ExcludeStatistics 参数 TimeUnits的含义 1:平均 ，2：周，3：天
*/

create or replace package pag_Analysis
as
       type t_Statistics  is ref cursor;
       procedure P_AnalysisPeriod
                (
                       Sigids in varchar2,
                       FromDate varchar2,
                       ToDate varchar2,
                       TimeUnits varchar2,
                       cut_Total out t_Statistics
                );
       
                
end pag_Analysis;
/

create or replace package body pag_Analysis
as
  procedure P_AnalysisPeriod
  (
         Sigids in varchar2,
         FromDate varchar2,
         ToDate varchar2,
         TimeUnits varchar2,
         cut_Total out t_Statistics
  )
  as 
      v_start date;
      v_nextdate date;   
      v_sql varchar2(4000);    
  begin
        
      v_start:=  TO_DATE(FromDate, 'YYYY-MM-DD') ;
      delete from temp_perid;
      while v_start<TO_DATE(ToDate, 'YYYY-MM-DD')  loop    
            if TimeUnits=1 then      
                v_nextdate:=v_start+1/(24*60);        
            elsif TimeUnits=2 then       
                v_nextdate:=v_start+1/(24*12);
            elsif TimeUnits=3 then     
                v_nextdate:=v_start+1/(24*4);
            elsif TimeUnits=4 then          
                v_nextdate:=v_start+1/(24);
            elsif TimeUnits=5 then         
                v_nextdate:=v_start+1;
            elsif TimeUnits=6 then          
                v_nextdate:=add_months(v_start,1);      
            else              
                v_nextdate:=add_months(v_start,12);
            end if;      
            
             if v_nextdate>TO_DATE(ToDate, 'YYYY-MM-DD') then
                v_nextdate:=ToDate;
             end if;  
            
                           
            insert into temp_perid(period,fromdate,todate)
            values(TimeUnits,v_start,v_nextdate);
            v_start:=v_nextdate;             
      end loop;
     
      v_sql:=
      'select T.period,T.fromdate,T.todate,avg(T.speed) as Avg_Speed,sum(T.flow) as Sum_Flow,avg(T.flow) as Avg_Flow '|| 
      '  from(  select distinct b.period,b.fromdate,b.todate,a.speed,a.flow '|| 
      '        from detectiondata a '||
      '        join temp_perid b on a.time >= b.fromdate and a.time< b.todate '||
      '        where a.sigid in ('||Sigids||') '||
      '      ) T group by T.period,T.fromdate,T.todate order by T.period,T.fromdate,T.todate ';
      open cut_Total for v_sql;
    end P_AnalysisPeriod;
 
              
    
    
end pag_Analysis;
/


