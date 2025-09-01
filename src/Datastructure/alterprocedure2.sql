/*
        p_Statistics 参数 TimeUnits的含义 1：1分钟，2：5分钟，3：15分钟，4：1小时，5：日（1天），6：月（1月），7：年（1年）
        p_ExcludeStatistics 参数 TimeUnits的含义 3:平均 ，2：周，1：天
*/

create or replace package pag_DetectionDataStatistics
as
       type t_Statistics  is ref cursor;
       procedure p_Statistics
                (
                       Sigids in varchar2,
                       FromDate varchar2,
                       ToDate varchar2,
                       TimeUnits varchar2,
                       cut_Total out t_Statistics
                );
                
       procedure p_ExcludeStatistics
                (
                       Sigids in varchar2,
                       FromDate varchar2,
                       ToDate varchar2,
                       TimeUnits varchar2,
                       ExcludeFrom varchar2,
                       ExcludeTo varchar2,
                       cut_Total out t_Statistics
                );
       
       procedure p_Direction  
                 (
                       Sigids in varchar2,
                       FromDate varchar2,
                       ToDate varchar2,
                       cut_Total out t_Statistics
                 );       
                 
       procedure p_GetDetails  
                 (
                       Sigids in varchar2,
                       FromDate varchar2,
                       ToDate varchar2,
                       cut_Total out t_Statistics
                 );           
                
end pag_DetectionDataStatistics;
/

create or replace package body pag_DetectionDataStatistics
as
  procedure p_Statistics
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
        
      v_start:=to_date(FromDate,'yyyy-mm-dd hh24:mi:ss');
      delete from temp_period;
      while v_start<to_date(ToDate,'yyyy-mm-dd hh24:mi:ss') loop    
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
            
             if v_nextdate>to_date(ToDate,'yyyy-mm-dd hh24:mi:ss') then
                v_nextdate:=to_date(ToDate,'yyyy-mm-dd hh24:mi:ss');
             end if;  
            
                           
            insert into temp_period(period,fromdate,todate)
            values(TimeUnits,v_start,v_nextdate);
            v_start:=v_nextdate;             
      end loop;
     
      v_sql:=
      'select T.period,T.fromdate,T.todate,avg(T.speed) as Avg_Speed,sum(T.flow) as Sum_Flow,avg(T.flow) as Avg_Flow '|| 
      '  from(  select distinct b.period,b.fromdate,b.todate,a.speed,a.flow '|| 
      '        from detectiondata a '||
      '        join temp_period b on a.time >= b.fromdate and a.time< b.todate '||
      '        where a.sigid in ('||Sigids||') '||
      '      ) T group by T.period,T.fromdate,T.todate order by T.period,T.fromdate,T.todate ';
      open cut_Total for v_sql;
    end p_Statistics;
 
procedure p_ExcludeStatistics
                (
                       Sigids in varchar2,
                       FromDate varchar2,
                       ToDate varchar2,
                       TimeUnits varchar2,
                       ExcludeFrom varchar2,
                       ExcludeTo varchar2,
                       cut_Total out t_Statistics
                )
  as 
    v_sql varchar2(4000);
    v_exclude varchar2(200);
    v_from date:=to_date(FromDate,'yyyy-mm-dd hh24:mi:ss');
    v_to date:=to_date(ToDate,'yyyy-mm-dd hh24:mi:ss');
  begin
       if(ExcludeFrom is not null and ExcludeTo is null) then
          v_exclude:=' and a.time<= to_date('''||ExcludeFrom||''',''yyyy-mm-dd hh24:mi:ss'')';
       elsif(ExcludeFrom is not null and ExcludeTo is not null) then                
          v_exclude:=' and a.time not between to_date('''||ExcludeFrom||''',''yyyy-mm-dd hh24:mi:ss'') and to_date('''|| 
          ExcludeTo||''',''yyyy-mm-dd hh24:mi:ss'')';
       elsif(ExcludeFrom is null and ExcludeTo is not null) then
          v_exclude:=' and a.time>= to_date('''||ExcludeTo||''',''yyyy-mm-dd hh24:mi:ss'')';    
       end if;     
       if TimeUnits=3 then    
          v_sql:=   
                ' select '|| TimeUnits||' as TimeUnits ,null as time,avg(a.speed) as Avg_Speed,sum(a.flow) as Sum_Flow,avg(a.flow) as Avg_Flow from detectiondata a '||
                ' where a.sigid in ('||Sigids||') and a.time between to_date('''||FromDate||''',''yyyy-mm-dd hh24:mi:ss'') and to_date('''|| 
                ToDate||''',''yyyy-mm-dd hh24:mi:ss'')';    
       elsif TimeUnits=2 then
          v_sql:=
          ' select B.TimeUnits,A.time,B.Avg_Speed,B.Sum_Flow,B.Avg_Flow from  '||   
          '(select ''星期一'' as time,1 as seq from dual union select ''星期二'',2 as seq from dual union select ''星期三'',3 as seq from dual union select ''星期四'',4 as seq from dual '||
          ' union select ''星期五'',5 as seq from dual union select ''星期六'',6 as seq from dual union select ''星期日'',7 as seq from dual ) A '||
          ' left join  '||
          '( select '||TimeUnits||' as TimeUnits ,to_char(a.time,''day'') as time,avg(a.speed) as Avg_Speed,sum(a.flow) as Sum_Flow,avg(a.flow) as Avg_Flow from detectiondata a'||
          ' where a.sigid in ('||Sigids||') and a.time between to_date('''||FromDate||''',''yyyy-mm-dd hh24:mi:ss'') and to_date('''|| 
          ToDate||''',''yyyy-mm-dd hh24:mi:ss'') '||v_exclude||
          'group by '|| TimeUnits||',to_char(a.time,''day'') ) B ' ||
          ' on a.time=b.time order by A.seq  ';
                
       elsif TimeUnits=1 then
          delete from temp_period;
          while ROUND(TO_NUMBER(v_to - v_from))>=0  loop           
                insert into temp_period(period,fromdate)
                values(TimeUnits,v_from);
                v_from:=v_from+1;
            end loop;
           
          v_sql:= 
                ' select A.period as TimeUnits,to_char(A.fromdate,''yyyy-mm-dd'') as time,B.Avg_Speed,B.Sum_Flow,B.Avg_Flow from temp_period A left join  '||                    
                '( select '||TimeUnits||' as TimeUnits,to_char(a.time,''yyyy-mm-dd'') as time,avg(a.speed) as Avg_Speed,sum(a.flow) as Sum_Flow,avg(a.flow) as Avg_Flow from detectiondata a'|| 
                ' where a.sigid in ('||Sigids||') and a.time between to_date('''||FromDate||''',''yyyy-mm-dd hh24:mi:ss'') and to_date('''|| 
                ToDate||''',''yyyy-mm-dd hh24:mi:ss'') '||v_exclude||
                'group by '|| TimeUnits||',to_char(a.time,''yyyy-mm-dd'') ) B'|| 
                ' on to_char(A.fromdate,''yyyy-mm-dd'')=B.time order by A.fromdate';       
       end if;         
       open cut_Total for v_sql;
   /*    dbms_output.put_line(v_sql);*/
       
    end p_ExcludeStatistics;                    
    
    procedure p_Direction  
                 (
                       Sigids in varchar2,
                       FromDate varchar2,
                       ToDate varchar2,
                       cut_Total out t_Statistics
                 )
    as
     v_sql varchar2(4000);
     v_sql1 varchar2(4000);
     
     type vt_dirs is ref cursor;
     v_dirs vt_dirs;
     
     v_direction varchar2(2);
     v_day varchar2(20);
    begin
            
        select to_char(fromdate,'yyyy-mm-dd') into v_day  from ex_period where ROWNUM=1;
    
         v_sql:=' select distinct direction from detectiondata '||
                  ' where sigid in ('||Sigids||') and time between to_date('''||FromDate||''',''yyyy-mm-dd hh24:mi:ss'') and to_date('''|| 
                  ToDate||''',''yyyy-mm-dd hh24:mi:ss'') order by direction  ';
                  
          v_sql1:=' select fromtime,totime  ';
          open v_dirs for v_sql; 
          loop
             fetch v_dirs into v_direction;
             exit when v_dirs%notfound;
             v_sql1:=v_sql1|| ',' || 'SUM(DECODE(direction,''' || v_direction ||
               ''',flow,0)) AS ' ||'flow'||v_direction;
          end loop;
          
          v_sql1:=v_sql1||' from  '||
          '(select to_char(B.FROMDATE,''hh24:mi:ss'') as fromtime,to_char(B.TODATE,''hh24:mi:ss'') as totime,direction,ceil(avg(flow)) as flow from '|| 
         ' ( select direction,to_date('''||v_day||' ''||to_char(time,''hh24:mi:ss''),''yyyy-mm-dd hh24:mi:ss'') as time,flow from detectiondata  '||
                ' where sigid in ('||Sigids||') and time between to_date('''||FromDate||''',''yyyy-mm-dd hh24:mi:ss'') and to_date('''|| 
                ToDate||''',''yyyy-mm-dd hh24:mi:ss'') ) A  ' ||
         ' join Ex_Period B on A.time>=B.FROMDATE and A.time<B.TODATE '||
        ' group by to_char(B.FROMDATE,''hh24:mi:ss''),to_char(B.TODATE,''hh24:mi:ss''),direction ) T'||
        ' group by fromtime,totime order by fromtime,totime ';
         
        open cut_Total for v_sql1;                  
    end p_Direction;    
    
    
    procedure p_GetDetails  
                 (
                       Sigids in varchar2,
                       FromDate varchar2,
                       ToDate varchar2,
                       cut_Total out t_Statistics
                 )
    as
      v_sql varchar2(4000);
    begin
         
         v_sql:=' select * from detectiondata '||
                ' where sigid in ('||Sigids||') and time between to_date('''||FromDate||''',''yyyy-mm-dd hh24:mi:ss'') and to_date('''|| 
                ToDate||''',''yyyy-mm-dd hh24:mi:ss'')  order by time desc ';
         open cut_Total for v_sql;        
      end p_GetDetails;                        
    
    
end pag_DetectionDataStatistics;
/

create or replace package body pag_DetectionDataStatistics
as
  procedure p_Statistics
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

      v_start:=to_date(FromDate,'yyyy-mm-dd hh24:mi:ss');
      delete from temp_period;
      while v_start<to_date(ToDate,'yyyy-mm-dd hh24:mi:ss') loop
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

             if v_nextdate>to_date(ToDate,'yyyy-mm-dd hh24:mi:ss') then
                v_nextdate:=to_date(ToDate,'yyyy-mm-dd hh24:mi:ss');
             end if;


            insert into temp_period(period,fromdate,todate)
            values(TimeUnits,v_start,v_nextdate);
            v_start:=v_nextdate;
      end loop;

      v_sql:=
      'select T.period,T.fromdate,T.todate,avg(T.speed) as Avg_Speed,sum(T.flow) as Sum_Flow,avg(T.flow) as Avg_Flow '||
      '  from(  select distinct b.period,b.fromdate,b.todate,a.speed,a.flow '||
      '        from detectiondata a '||
      '        join temp_period b on a.time >= b.fromdate and a.time< b.todate '||
      '        where a.sigid in ('||Sigids||') '||
      '      ) T group by T.period,T.fromdate,T.todate order by T.period,T.fromdate,T.todate ';
      open cut_Total for v_sql;
    end p_Statistics;

procedure p_ExcludeStatistics
                (
                       Sigids in varchar2,
                       FromDate varchar2,
                       ToDate varchar2,
                       TimeUnits varchar2,
                       ExcludeFrom varchar2,
                       ExcludeTo varchar2,
                       cut_Total out t_Statistics
                )
  as
    v_sql varchar2(4000);
    v_exclude varchar2(200);
    v_from date:=to_date(FromDate,'yyyy-mm-dd hh24:mi:ss');
    v_to date:=to_date(ToDate,'yyyy-mm-dd hh24:mi:ss');
  begin
       if(ExcludeFrom is not null and ExcludeTo is null) then
          v_exclude:=' and a.time<= to_date('''||ExcludeFrom||''',''yyyy-mm-dd hh24:mi:ss'')';
       elsif(ExcludeFrom is not null and ExcludeTo is not null) then
          v_exclude:=' and a.time not between to_date('''||ExcludeFrom||''',''yyyy-mm-dd hh24:mi:ss'') and to_date('''||
          ExcludeTo||''',''yyyy-mm-dd hh24:mi:ss'')';
       elsif(ExcludeFrom is null and ExcludeTo is not null) then
          v_exclude:=' and a.time>= to_date('''||ExcludeTo||''',''yyyy-mm-dd hh24:mi:ss'')';
       end if;
       if TimeUnits=3 then
          v_sql:=
                ' select '|| TimeUnits||' as TimeUnits ,null as time,avg(a.speed) as Avg_Speed,sum(a.flow) as Sum_Flow,avg(a.flow) as Avg_Flow from detectiondata a '||
                ' where a.sigid in ('||Sigids||') and a.time between to_date('''||FromDate||''',''yyyy-mm-dd hh24:mi:ss'') and to_date('''||
                ToDate||''',''yyyy-mm-dd hh24:mi:ss'')';
       elsif TimeUnits=2 then
          v_sql:=
          ' select B.TimeUnits,A.time,B.Avg_Speed,B.Sum_Flow,B.Avg_Flow from  '||
          '(select ''星期一'' as time,1 as seq from dual union select ''星期二'',2 as seq from dual union select ''星期三'',3 as seq from dual union select ''星期四'',4 as seq from dual '||
          ' union select ''星期五'',5 as seq from dual union select ''星期六'',6 as seq from dual union select ''星期日'',7 as seq from dual ) A '||
          ' left join  '||
          '( select '||TimeUnits||' as TimeUnits ,to_char(a.time,''day'') as time,avg(a.speed) as Avg_Speed,sum(a.flow) as Sum_Flow,avg(a.flow) as Avg_Flow from detectiondata a'||
          ' where a.sigid in ('||Sigids||') and a.time between to_date('''||FromDate||''',''yyyy-mm-dd hh24:mi:ss'') and to_date('''||
          ToDate||''',''yyyy-mm-dd hh24:mi:ss'') '||v_exclude||
          'group by '|| TimeUnits||',to_char(a.time,''day'') ) B ' ||
          ' on a.time=b.time order by A.seq  ';

       elsif TimeUnits=1 then
          delete from temp_period;
          while ROUND(TO_NUMBER(v_to - v_from))>=0  loop
                insert into temp_period(period,fromdate)
                values(TimeUnits,v_from);
                v_from:=v_from+1;
            end loop;

          v_sql:=
                ' select A.period as TimeUnits,to_char(A.fromdate,''yyyy-mm-dd'') as time,B.Avg_Speed,B.Sum_Flow,B.Avg_Flow from temp_period A left join  '||
                '( select '||TimeUnits||' as TimeUnits,to_char(a.time,''yyyy-mm-dd'') as time,avg(a.speed) as Avg_Speed,sum(a.flow) as Sum_Flow,avg(a.flow) as Avg_Flow from detectiondata a'||
                ' where a.sigid in ('||Sigids||') and a.time between to_date('''||FromDate||''',''yyyy-mm-dd hh24:mi:ss'') and to_date('''||
                ToDate||''',''yyyy-mm-dd hh24:mi:ss'') '||v_exclude||
                'group by '|| TimeUnits||',to_char(a.time,''yyyy-mm-dd'') ) B'||
                ' on to_char(A.fromdate,''yyyy-mm-dd'')=B.time order by A.fromdate';
       end if;
       open cut_Total for v_sql;
   /*    dbms_output.put_line(v_sql);*/

    end p_ExcludeStatistics;

    procedure p_Direction
                 (
                       Sigids in varchar2,
                       FromDate varchar2,
                       ToDate varchar2,
                       cut_Total out t_Statistics
                 )
    as
     v_sql varchar2(4000);
     v_sql1 varchar2(4000);

     type vt_dirs is ref cursor;
     v_dirs vt_dirs;

     v_direction varchar2(2);
     v_day varchar2(20);
    begin

        select to_char(fromdate,'yyyy-mm-dd') into v_day  from ex_period where ROWNUM=1;

         v_sql:=' select distinct direction from detectiondata '||
                  ' where sigid in ('||Sigids||') and time between to_date('''||FromDate||''',''yyyy-mm-dd hh24:mi:ss'') and to_date('''||
                  ToDate||''',''yyyy-mm-dd hh24:mi:ss'') order by direction  ';

          v_sql1:=' select fromtime,totime  ';
          open v_dirs for v_sql;
          loop
             fetch v_dirs into v_direction;
             exit when v_dirs%notfound;
             v_sql1:=v_sql1|| ',' || 'SUM(DECODE(direction,''' || v_direction ||
               ''',flow,0)) AS ' ||'flow'||v_direction;
          end loop;

          v_sql1:=v_sql1||' from  '||
          '(select to_char(B.FROMDATE,''hh24:mi:ss'') as fromtime,to_char(B.TODATE,''hh24:mi:ss'') as totime,direction,ceil(avg(flow)) as flow from '||
         ' ( select direction,to_date('''||v_day||' ''||to_char(time,''hh24:mi:ss''),''yyyy-mm-dd hh24:mi:ss'') as time,flow from detectiondata  '||
                ' where sigid in ('||Sigids||') and time between to_date('''||FromDate||''',''yyyy-mm-dd hh24:mi:ss'') and to_date('''||
                ToDate||''',''yyyy-mm-dd hh24:mi:ss'') ) A  ' ||
         ' right join Ex_Period B on A.time>=B.FROMDATE and A.time<B.TODATE '||
        ' group by to_char(B.FROMDATE,''hh24:mi:ss''),to_char(B.TODATE,''hh24:mi:ss''),direction ) T'||
        ' group by fromtime,totime order by fromtime,totime ';

        open cut_Total for v_sql1;
    end p_Direction;


    procedure p_GetDetails
                 (
                       Sigids in varchar2,
                       FromDate varchar2,
                       ToDate varchar2,
                       cut_Total out t_Statistics
                 )
    as
      v_sql varchar2(4000);
    begin
         v_sql:=' select a.*, c.name from detectiondata a join signal b on a.sigid=b.sigid join bas_cross c on b.crossid=c.crossid   '||
                ' where a.sigid in ('||Sigids||') and time between to_date('''||FromDate||''',''yyyy-mm-dd hh24:mi:ss'') and to_date('''||
                ToDate||''',''yyyy-mm-dd hh24:mi:ss'')  and  (lanedirection is  null)  order by c.name asc , time desc ';
         open cut_Total for v_sql;
      end p_GetDetails;


end pag_DetectionDataStatistics;


