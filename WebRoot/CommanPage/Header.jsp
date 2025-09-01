<%@ page contentType="text/html; charset=gb2312"%>

<script language="javascript">
  function switchmodTag(modtag,modcontent,modk) {
    for(i=1; i <9; i++) {
      if (i==modk) {
        document.getElementById(modtag+i).className="menuOn";document.getElementById(modcontent+i).className="slidingList";}
      else {
        document.getElementById(modtag+i).className="menuNo";document.getElementById(modcontent+i).className="slidingList_none";}
    }
  }
</script>
<table width="1024" border="0" align="center" cellpadding="0"
	cellspacing="0">
	<tr>
	    <td>
		<table width="1024" border="0" align="center" cellpadding="0"
			cellspacing="0">
			<tr>
				<td style="height: 30px">
					<h2 style="color: #0077cb">
						协调控制式信号机管控平台
					</h2>
				</td>
			</tr>
			<tr>
				<td>
					<div id="slidingBlock">
						<div id="nav_box">
							<h4 class="menuOn" id="mod1"
								onmouseover="switchmodTag('mod','slidingList','1');this.blur();">
								首页
							</h4>
							<div id="line"></div>
							<h4 class="menuNo" id="mod2"
								onmouseover="switchmodTag('mod','slidingList','2');this.blur();">
								系统
							</h4>
							<div id="line"></div>
							<h4 class="menuNo" id="mod3"
								onmouseover="switchmodTag('mod','slidingList','3');this.blur();">
								监控
							</h4>
							<div id="line"></div>
							<h4 class="menuNo" id="mod4"
								onmouseover="switchmodTag('mod','slidingList','4');this.blur();">
								故障
							</h4>
							<div id="line"></div>
							<h4 class="menuNo" id="mod5"
								onmouseover="switchmodTag('mod','slidingList','5');this.blur();">
								仿真
							</h4>
							<div id="line"></div>
							<h4 class="menuNo" id="mod6"
								onmouseover="switchmodTag('mod','slidingList','6');this.blur();">
								分析
							</h4>
							<div id="line"></div>
							<h4 class="menuNo" id="mod7"
								onmouseover="switchmodTag('mod','slidingList','7');this.blur();">
								用户
							</h4>
							<div id="line"></div>
							<h4 class="menuNo" id="mod8"
								onmouseover="switchmodTag('mod','slidingList','8');this.blur();">
								关于
							</h4>
							<div id="line"></div>
						</div>
						<div class="slidingList" id="slidingList1">
							<ul>
							</ul>
						</div>
						<div class="slidingList_none" id="slidingList2">
							<ul>
							</ul>
						</div>
						<div class="slidingList_none" id="slidingList3">
							<ul>

							</ul>
						</div>
						<div class="slidingList_none" id="slidingList4">
							<ul>
								<li>
									<a href="/">信号机控制</a>
								</li>
								<li>
									<a href="/">方案库</a>
								</li>
								<li>
									<a href="/">信号机设计方案</a>
								</li>
								<li>
									<a href="/">干线协调控制</a>
								</li>
								<li>
									<a href="/">区域协调控制</a>
								</li>
								<li>
									<a href="/">特勤线路控制</a>
								</li>
								<li>
									<a href="/">手工控制</a>
								</li>
								<li>
									<a href="/">方案推荐</a>
								</li>
							</ul>
						</div>
						<div class="slidingList_none" id="slidingList5">
							<ul>
							</ul>
						</div>
						<div class="slidingList_none" id="slidingList6">
							<ul>
							</ul>
						</div>
						<div class="slidingList_none" id="slidingList7">
							<ul>

							</ul>
						</div>
						<div class="slidingList_none" id="slidingList8">
							<ul>

							</ul>
						</div>
						<div class="slidingList_none" id="slidingList9">
							<ul>

							</ul>
						</div>
						<div class="slidingList_none" id="slidingList10">
							<ul>
							</ul>
						</div>
						<div class="slidingList_none" id="slidingList11">
							<ul>
							</ul>
						</div>
						<div class="slidingList_none" id="slidingList12">
							<ul>
							</ul>
						</div>
					</div>
				</td>
			</tr>
		</table>
        </td>
	</tr>