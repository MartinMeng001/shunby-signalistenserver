//根据年、月动态生成日
function DoDateChange(Month,Day)
{
    try
    {
        var Month=parseInt(document.getElementById(Month).value);
        switch(Month)
        {
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                BuildDays(31,Day);
                break;
            case 4:
            case 6:
            case 9:
            case 11:
                BuildDays(30,Day);
                break;
            case 2:
                BuildDays(29,Day);
                break;
        }
    }
    catch(Err)
    {
        //alert("脚本错误");
    }
}

//在日下拉列表中生成Num个日期
function BuildDays(Num,Day)
{
    var OptionDay=document.getElementById(Day);
   
    while(OptionDay.length>0) //清空原有项
    {
        OptionDay.remove(0);
    }
   
    for(var i=0;i<Num;i++)//生成新项
    {
        OptionDay.options[i]=new Option(i+1,i+1);
       
    }
}

