
var property={
	inputId:"sId",//控件中隐藏INPUT的ID,不填时，默认为div控件的ID+“input” ("divid_input")
	inputName:"sName",//控件中隐藏INPUT的Name,可不填
	//initValue:500,//控件中隐藏INPUT的初始值，默认为minValue
	minValue:0,//最小值
	maxValue:1000,//最大值
	length:90,//游标可滑动的长度/高度，(单位像素),建议其值能被(maxValue-minValue)整除
	direction:"h",//Slider的方向，水平为h，垂直为v
	snapMode:100,//该属性的存在与否确定了控件是否使用SNAP模式:SNAP模式时，每次游标步进的实际范围值，与像素无关
	calStep:15,//该属性的存在与否确定了控件是否有刻度，当使用刻度时，单位刻度的长度（单位像素）,必须能被length整除
	fill:true,//是否用颜色填充游标经过的区域
	autoUpdate:true,//是否在游标拖动时,实时更新,默认为FALSE,只在鼠标释放时更新VALUE
	showTip:""//在拖动时是否用TIP显示数值(数值的单位)如果为FALSE或者NULL,则为不显示TIP
};

$(document).ready(function(){
	var ceshi=$.createGooSlider($("#light"),property);

	
});
