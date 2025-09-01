

 create or replace trigger TRG_BAS_Cross
  after insert on BAS_Cross
    for each row
declare
   maxid integer;
  begin
        select nvl(max(sigid),0)+1 into maxid from signal;  
        insert into signal
          (sigid, crossid, available, ntcip,code, ip, mac, detectcycle, hightemperature, lowtemperature, isactive, haswrite)
        values
          (maxid, :new.crossid, '0', '0',null, null, null, null, null, null, '1', '0');
   end ;
  
 

create or replace trigger TRG_Signal
 after insert on signal
 for each row
declare
 rdx integer;
 maxid integer;
 IsVMS char(1);
 seq integer;
 controlMode integer;
 v_name varchar(60);
 v_type char(1);
 
 v_SignalVideo integer:=4;                  -----�źŻ���Ƶ�����
 v_SignalExoutput_IsVMS integer:=32;        -----�źŻ���չ��� (�ɱ�) 
 v_SignalExoutput_NotVMS integer:=32;       -----�źŻ���չ��� (���ɱ�) 
 v_SignalDetector integer:=32;              -----���������
 v_SignalVMSContent integer:=10;            -----�յ���Ϣ
 v_SignalControlSeq integer:=14	;           -----��������˳��
 v_signallights integer:=32;                -----�źŻ����
 v_signallightsrule integer;                -----��ͻ�����
 v_SignalPhase integer:=8;                  -----Ԥ����λ
 v_stagetable integer:=40;                  -----�źŻ���λ����
 v_signalscheme integer:=252;               -----�źŻ�
 v_signaldayplan integer:=32;               -----�źŻ��ռƻ�
 v_signaldayschedule integer:=39;           -----�źŻ��յ��ȱ�
 v_signalperiodschedule integer:=32;         -----�źŻ�����ʱ�ε��ȱ�
 
 
begin    
   select nvl(max(itemid),0) into maxid from SignalVideo;
   for i in 1..v_SignalVideo loop
       insert into SignalVideo(itemid,sigid,code,Direction,ip,Mac,Haswrite,Available)
       values(maxid+i,:new.sigid,maxid+i,null,null,null,'0','0') ;   
     end loop;
   
   select nvl(max(itemid),0) into maxid from SignalExoutput;  
   for i in 1..(v_SignalExoutput_IsVMS+v_SignalExoutput_NotVMS) loop      
       if i<=v_SignalExoutput_NotVMS then
           IsVMS :='0';
           seq:=i;
        else
           IsVMS :='1';
           seq:=seq-32;
         end if;    
       insert into signalexoutput(itemid,sigid,code,seq,isvms,haswrite,available)
       values(maxid+i,:new.sigid,seq,seq,IsVMS,'0','0');
     end loop;  
   
   select nvl(max(itemid),0) into maxid from SignalVMSContent; 
   for i in 1..v_SignalVMSContent loop
       insert into SignalVMSContent(itemid,sigid,code,content,haswrite,available)
       values(maxid+i,:new.sigid,i,null,'0','0');
     end loop;
   
   select nvl(max(itemid),0) into maxid from SignalDetector;   
   for i in 1..v_SignalDetector loop
       insert into SignalDetector(itemid,sigid,code,seq,type,feature,direction,laneno,lengthtocross,haswrite,available)
       values(maxid+i,:new.sigid,i,i,null,null,null,null,null,'0','0');
     end loop;  
   
   select nvl(max(itemid),0) into maxid from SignalControlSeq;
   for i in 1..v_SignalControlSeq loop
       insert into SignalControlSeq(itemid,sigid,Controltype,seq,Isenable,codeno,Phaseno,haswrite,available)
       values(maxid+i,:new.sigid,i,i,'0',null,null,'0','0');
     end loop; 
     
    select nvl(max(itemid),0) into maxid from signallights; 
    for i in 1..v_signallights loop
        insert into signallights(itemid,sigid,code,lights,direction,seq,haswrite,available)
        values(maxid+i,:new.sigid,i,null,null,i,'0','0');
      end loop;
      
    select nvl(max(itemid),0) into maxid from SignalPhase;
    for i in 1..v_SignalPhase loop
        insert into SignalPhase(Itemid,sigid,Phaseno,phasename,nlight,Elight,Slight,wlight,haswrite,available)
        values(maxid+i,:new.sigid,i,null,null,null,null,null,'0','0');
      end loop;  
      
   select nvl(max(stagetableid),0) into maxid from stagetable;
    for i in 1..v_stagetable loop
        insert into stagetable(stagetableid,sigid,name,SourceType,haswrite)
        values(maxid+i,:new.sigid,i,1,'0');
      end loop;     
      
      
    select nvl(max(schemeid),0) into maxid from signalscheme;
    for i in 1..v_signalscheme loop
        if i<=50 then 
           controlMode:=1;      
         elsif i<=100 then
           controlMode:=2;    
         elsif i<=150 then
           controlMode:=3;
         elsif i<=200 then
           controlMode:=4;
         elsif i<=250 then 
           controlMode:=5;
         elsif i=251 then 
           controlMode:=6;
         else  
           controlMode:=7;
           end if;     
        insert into signalscheme(name,writecode,controlmode,isactive,sourcetype,haswrite,personpassmode,schemeid,sigid,stagetableid,available)
        values(i,null,controlmode,'1',null,'0',null,maxid+i,:new.sigid,null,'0');               
      end loop;
      
    select nvl(max(dayplanid),0) into maxid from signaldayplan;
    for i in 1..v_signaldayplan loop
        insert into signaldayplan(name,writecode,isactive,sourcetype,haswrite,dayplanid,sigid,available)
        values(i,null,'1','1','0',maxid+i,:new.sigid,'0');
      end loop;
    
    select nvl(max(itemid),0) into maxid from signaldayschedule;
    for i in 1..v_signaldayschedule loop
         if i=1 then
           v_name:='����һ';
           v_type:='0';
         elsif i=2 then
           v_name:='���ڶ�';
           v_type:='0'; 
         elsif i=3 then
           v_name:='������';
           v_type:='0'; 
         elsif i=4 then
           v_name:='������';
           v_type:='0'; 
         elsif i=5 then
           v_name:='������';
           v_type:='0'; 
         elsif i=6 then
           v_name:='������';
           v_type:='0'; 
         elsif i=7 then
           v_name:='������';
           v_type:='0';   
         else
           v_name:='����'||i;
           v_type:='1';      
           end if;
         insert into signaldayschedule(itemid,sigid,dayplanid,name,type,dayweek,month,day,writetcode,sourcetype,isactive,haswrite,available)
         values(maxid+i,:new.sigid,null,v_name,v_type,null,null,null,null,null,'1','0','0');
      end loop;
    
    select nvl(max(itemid),0) into maxid from signalperiodschedule;
    for i in 1..v_signalperiodschedule loop
        insert into signalperiodschedule(itemid,sigid,schemeid,name,month,day,writetcode,starthour,startminute,startsecond,endhour,endminute,endsecond,isactive,haswrite,available)
        values(maxid+i,:new.sigid,null,i,null,null,null,null,null,null,null,null,null,'1','0','0');
      end loop;
  end ;

  
 create or replace trigger TRG_BAS_Holiday
  after insert or update on BAS_Holiday
    for each row
declare
    rdx integer;
    maxid integer;
    v_start date;
    v_end date;
  begin
        select nvl(max(itemid),0) into maxid from bas_holidayitem;
        if inserting then          
           v_start:=to_date(to_char(Extract(year from sysdate),'9999')||'-'||to_char(:new.FromMonth,'99')||'-'||to_char(:new.FromDate,'99')||' 00:00:00','yyyy-mm-dd hh24:mi:ss');     
           v_end:=to_date(to_char(Extract(year from sysdate),'9999')||'-'||to_char(:new.ToMonth,'99')||'-'||to_char(:new.ToDate,'99')||' 00:00:00','yyyy-mm-dd hh24:mi:ss');   
        elsif updating then
              delete from bas_holidayitem where holidayid=:new.holidayid; 
              v_start:=to_date(to_char(Extract(year from sysdate),'9999')||'-'||to_char(:new.FromMonth,'99')||'-'||to_char(:new.FromDate,'99')||' 00:00:00','yyyy-mm-dd hh24:mi:ss');     
              v_end:=to_date(to_char(Extract(year from sysdate),'9999')||'-'||to_char(:new.ToMonth,'99')||'-'||to_char(:new.ToDate,'99')||' 00:00:00','yyyy-mm-dd hh24:mi:ss');          
        end if;
        
         if v_end<v_start then
              v_end:=add_months(v_end,12);
         end if;  
           for i in 1..ROUND(TO_NUMBER(v_end - v_start))+1 loop
               insert into bas_holidayitem
                 (itemid, holidayid, hmonth, hdate)
               values
                 (maxid+i, :new.holidayid, cast(to_char(v_start+i-1,'mm') as integer),cast(to_char(v_start+i-1,'dd') as integer));
             end loop;
    end ;
 

  
  
  create or replace trigger TRG_Signal
 after insert on signal
 for each row
declare
 rdx integer;
 maxid integer;
 IsVMS char(1);
 seq integer;
 controlMode integer;
 v_name varchar(60);
 v_type char(1);

 v_SignalVideo integer:=4;                  -----信号机视频检测器
 v_SignalExoutput_IsVMS integer:=32;        -----信号机扩展输出 (可变)
 v_SignalExoutput_NotVMS integer:=32;       -----信号机扩展输出 (不可变)
 v_SignalDetector integer:=32;              -----检测器设置
 v_SignalVMSContent integer:=8;             -----诱导信息
 v_SignalControlSeq integer:=16  ;           -----控制优先顺序
 v_signallights integer:=32;                -----信号机灯组
 v_signallightsrule integer;                -----冲突规则表
 v_SignalPhase integer:=8;                  -----预设相位
 v_signalscheme integer:=252;               -----信号机方案
 v_signaldayplan integer:=32;               -----信号机日计划
 v_signaldayschedule integer:=39;           -----信号机日调度表
 v_signalperiodschedule integer:=32;         -----信号机特殊时段调度表

begin
   select nvl(max(itemid),0) into maxid from SignalVideo;
   for i in 1..v_SignalVideo loop
       insert into SignalVideo(itemid,sigid,code,Direction,ip,Mac,Haswrite,Available)
       values(maxid+i,:new.sigid,maxid+i,null,null,null,'0','0') ;
     end loop;

   select nvl(max(itemid),0) into maxid from SignalExoutput;
   for i in 1..(v_SignalExoutput_IsVMS+v_SignalExoutput_NotVMS) loop
       if i<=v_SignalExoutput_NotVMS then
           IsVMS :='0';
           seq:=i;
        else
           IsVMS :='1';
           seq:=seq-32;
         end if;
       insert into signalexoutput(itemid,sigid,code,seq,isvms,haswrite,available)
       values(maxid+i,:new.sigid,seq,seq,IsVMS,'0','0');
     end loop;

   select nvl(max(itemid),0) into maxid from SignalVMSContent;
   for i in 1..v_SignalVMSContent loop
       insert into SignalVMSContent(itemid,sigid,code,content,haswrite,available)
       values(maxid+i,:new.sigid,i,null,'0','0');
     end loop;

   select nvl(max(itemid),0) into maxid from SignalDetector;
   for i in 1..v_SignalDetector loop
       insert into SignalDetector(itemid,sigid,code,seq,type,feature,direction,laneno,lengthtocross,haswrite,available)
       values(maxid+i,:new.sigid,i,i,null,null,null,null,null,'0','0');
     end loop;

   select nvl(max(itemid),0) into maxid from SignalControlSeq;
   for i in 1..v_SignalControlSeq loop
       insert into SignalControlSeq(itemid,sigid,Controltype,seq,Isenable,codeno,Phaseno,haswrite,available)
       values(maxid+i,:new.sigid,i,i,'0',null,null,'0','0');
     end loop;

    select nvl(max(itemid),0) into maxid from signallights;
    for i in 1..v_signallights loop
        insert into signallights(itemid,sigid,code,lights,direction,seq,haswrite,available)
        values(maxid+i,:new.sigid,i,null,null,i,'0','0');
      end loop;

    select nvl(max(itemid),0) into maxid from SignalPhase;
    for i in 1..v_SignalPhase loop
        insert into SignalPhase(Itemid,sigid,Phaseno,phasename,nlight,Elight,Slight,wlight,haswrite,available)
        values(maxid+i,:new.sigid,i,null,null,null,null,null,'0','0');
      end loop;

    select nvl(max(schemeid),0) into maxid from signalscheme;
    for i in 1..v_signalscheme loop
        if i<=50 then
           controlMode:=1;
         elsif i<=100 then
           controlMode:=2;
         elsif i<=150 then
           controlMode:=3;
         elsif i<=200 then
           controlMode:=4;
         elsif i<=250 then
           controlMode:=5;
         elsif i=251 then
           controlMode:=6;
         else
           controlMode:=7;
           end if;
        insert into signalscheme(name,writecode,controlmode,isactive,sourcetype,haswrite,personpassmode,schemeid,sigid,stagetableid,available)
        values(i,null,controlmode,'1',null,'0',null,maxid+i,:new.sigid,null,'0');
      end loop;

    select nvl(max(dayplanid),0) into maxid from signaldayplan;
    for i in 1..v_signaldayplan loop
        insert into signaldayplan(name,writecode,isactive,sourcetype,haswrite,dayplanid,sigid,available)
        values(i,null,'1','1','0',maxid+i,:new.sigid,'0');
      end loop;

    select nvl(max(itemid),0) into maxid from signaldayschedule;
    for i in 1..v_signaldayschedule loop
         if i=1 then
           v_name:='星期一';
           v_type:='0';
         elsif i=2 then
           v_name:='星期二';
           v_type:='0';
         elsif i=3 then
           v_name:='星期三';
           v_type:='0';
         elsif i=4 then
           v_name:='星期四';
           v_type:='0';
         elsif i=5 then
           v_name:='星期五';
           v_type:='0';
         elsif i=6 then
           v_name:='星期六';
           v_type:='0';
         elsif i=7 then
           v_name:='星期日';
           v_type:='0';
         else
           v_name:='星期'||i;
           v_type:='1';
           end if;
         insert into signaldayschedule(itemid,sigid,dayplanid,name,type,dayweek,month,day,writetcode,sourcetype,isactive,haswrite,available)
         values(maxid+i,:new.sigid,null,v_name,v_type,null,null,null,null,null,'1','0','0');
      end loop;

    select nvl(max(itemid),0) into maxid from signalperiodschedule;
    for i in 1..v_signalperiodschedule loop
        insert into signalperiodschedule(itemid,sigid,schemeid,name,month,day,writetcode,starthour,startminute,startsecond,endhour,endminute,endsecond,isactive,haswrite,available)
        values(maxid+i,:new.sigid,null,i,null,null,null,null,null,null,null,null,null,'1','0','0');
      end loop;
  end ;
  
  
  
  
  
  
  
  
