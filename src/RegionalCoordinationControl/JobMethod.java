package RegionalCoordinationControl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.context.ApplicationContext;

import com.smp.common.MyApplicationContextUtil;
import com.smp.sysSet.domain.Signallights;
import com.smp.sysSet.domain.Signalscheme;
import com.smp.sysSet.domain.Signalstagetable;
import com.smp.sysSet.serviceImpl.CommonService;
import com.smp.sysSet.serviceImpl.SignallightsService;
import com.smp.sysSet.serviceImpl.SignalschemeService;

import communicate.ownCommand.ownControlSchemeConfigurationEntry;
import communicate.ownCommand.ownControlSchemeConfigurationEntry.ownControlSchemeControlMode;
import communicate.ownCommand.ownControlSchemeConfigurationEntry.ownPhaseConfiguration;
import communicate.smpCommunicate.ownSignal;

public class JobMethod {

	//存储 相位配置
	public static List<ownControlSchemeConfigurationEntry> ownControlSchemeConfigurationEntryList = new ArrayList<ownControlSchemeConfigurationEntry>();
	//存储信号机
	public static List<Object[]> Objects =  new ArrayList<Object[]>();
	
	//get all coor signal
	public List<Object[]> GetAllSignals() throws Exception {

		ApplicationContext context = MyApplicationContextUtil.getContext();
		CommonService _CommonService = (CommonService) context
				.getBean("CommonService");

		String sql = "select d.sigid , max(d.ip) ip " + " from coorregion a "
				+ " join coorregionperiod b on a.rid = b.rid "
				+ " join coorregionperiodcontrol c on c.itemid = b.itemid "
				+ " join signal d on c.sigid= d.sigid  " + " group by d.sigid ";

		return _CommonService.getCommonDAO().execSQLQuery(sql, null);

	}
	
	//get all signal
	public List<Object[]> GetSignals() throws Exception {

		ApplicationContext context = MyApplicationContextUtil.getContext();
		CommonService _CommonService = (CommonService) context
				.getBean("CommonService");

		String sql = "select a.sigid , a.ip, a.port " + " from signal a "			
				+ " where a.isactive = 1 and length(a.ip)>0 and length(a.port)>0";

		return _CommonService.getCommonDAO().execSQLQuery(sql, null);

	}

	public List<Object[]> GetNeighbours(int sigid) throws Exception {

		ApplicationContext context = MyApplicationContextUtil.getContext();
		CommonService _CommonService = (CommonService) context
				.getBean("CommonService");

		String sql = "  select a.crossid,c.direction,d.outcrossid "
				+ " from signal a join bas_cross b on a.crossid=b.crossid and b.isactive='1'"
				+ " join bas_channelization c on b.crossid=c.crossid and c.isin='1'"
				+ " join bas_route d on c.routeid=d.routeid and d.isactive='1'"
				+ " where a.sigid=? and d.outcrossid is not null and a.isactive='1'";

		// 取前5分钟的数据平均
		List<Object> params = new ArrayList<Object>();
		params.add(sigid);

		return _CommonService.getCommonDAO().execSQLQuery(sql, params);

	}

	public Signalscheme ReadRegionSchemeByNo(int id, int SchemeNo, String IP,ownSignal signal) throws Exception {
	
		ApplicationContext context = MyApplicationContextUtil.getContext();
		
		SignallightsService _SignallightsService = (SignallightsService) context.getBean("SignallightsService");
		List<Signallights> lightlist = _SignallightsService.FindBySingalIdForJob(id,context);

		CommonService _CommonService = (CommonService) context.getBean("CommonService");
		String sql = "select schemeid, 1 from signalscheme where sigid=? and controlmode = 5 order by writecode asc" ;
		List<Object> params = new ArrayList<Object>();			
		params.add(id);		
		List<Object[]> scmlist =   _CommonService.getCommonDAO().execSQLQuery(sql, params);
		
		Object[] o= scmlist.get(SchemeNo-1);

		Signalscheme signalscheme = new SignalschemeService().FindByIdForJob(Integer.valueOf(String.valueOf(o[0])),context);
		Integer inumber = 0;
				
		ownControlSchemeControlMode QueryMode = ownControlSchemeControlMode.RegionalCoordination;

		Set<Signalstagetable> signalstagetables = new HashSet<Signalstagetable>(0);
		ownControlSchemeConfigurationEntry rtn = signal.getControlSchemeConfiguration(QueryMode, SchemeNo);
		
		ownControlSchemeConfigurationEntryList.add(rtn);
		
		if (rtn.getSucceed()) {
			
			for (int i = 0; i < rtn.PhaseConfigurations.size(); i++) {
				Signalstagetable signalTab = new Signalstagetable();
				inumber = inumber + 1;
				ownPhaseConfiguration model = rtn.PhaseConfigurations.get(i);
				// todo

				if (QueryMode == ownControlSchemeControlMode.Timing|| QueryMode == ownControlSchemeControlMode.RegionalCoordination|| QueryMode == ownControlSchemeControlMode.RegionalCoordination) {
					signalTab.setGreentime(model.PhaseGreenTime);
				} 
				else if (QueryMode == ownControlSchemeControlMode.Sensing|| QueryMode == ownControlSchemeControlMode.AdaptiveControl) {
					signalTab.setMingreen(model.MinimumGreen);
					signalTab.setMaxgreen(model.MaximumGreen);
					signalTab.setSenseinterval(model.InductionInterval);
				} 
				else if (QueryMode == ownControlSchemeControlMode.LineCoordination) {
					signalTab.setIscoor(model.CoordinationPhase ? "1" : "0");
				}

				
				signalTab.setGreenflashtime(model.GreenFlashTime);
				signalTab.setYellowtime(model.YellowTime);
				signalTab.setAllredtime(model.RedTime);
				signalTab.setPedgreen(model.PedestrianGreenTime);
				signalTab.setPedgreenflash(model.PedestrianGreenFlashTime);
				signalTab.setPeddalay(model.PedestrianEarlyTime);
				signalTab.setPedearlyend(model.PedestrianSlowTime);

				String nlight = "";
				nlight += model.NorthLightGroup.getPassageStatus(1) == true ? "1": "0";
				nlight += model.NorthLightGroup.getPassageStatus(2) == true ? "1": "0";
				nlight += model.NorthLightGroup.getPassageStatus(3) == true ? "1": "0";
				nlight += model.NorthLightGroup.getPassageStatus(4) == true ? "1": "0";
				nlight += model.NorthLightGroup.getPassageStatus(5) == true ? "1": "0";
				nlight += model.NorthLightGroup.getPassageStatus(6) == true ? "1": "0";
				nlight += model.NorthLightGroup.getPassageStatus(7) == true ? "1": "0";
				nlight += model.NorthLightGroup.getPassageStatus(8) == true ? "1": "0";

				signalTab.setNlight(TranslatorSignalToDB(nlight,lightlist,"1"));

				String elight = "";
				elight += model.EastLightGroup.getPassageStatus(1) == true ? "1": "0";
				elight += model.EastLightGroup.getPassageStatus(2) == true ? "1": "0";
				elight += model.EastLightGroup.getPassageStatus(3) == true ? "1": "0";
				elight += model.EastLightGroup.getPassageStatus(4) == true ? "1": "0";
				elight += model.EastLightGroup.getPassageStatus(5) == true ? "1": "0";
				elight += model.EastLightGroup.getPassageStatus(6) == true ? "1": "0";
				elight += model.EastLightGroup.getPassageStatus(7) == true ? "1": "0";
				elight += model.EastLightGroup.getPassageStatus(8) == true ? "1": "0";

				signalTab.setElight(TranslatorSignalToDB(elight,lightlist,"4"));

				String slight = "";
				slight += model.SouthLightGroup.getPassageStatus(1) == true ? "1": "0";
				slight += model.SouthLightGroup.getPassageStatus(2) == true ? "1": "0";
				slight += model.SouthLightGroup.getPassageStatus(3) == true ? "1": "0";
				slight += model.SouthLightGroup.getPassageStatus(4) == true ? "1": "0";
				slight += model.SouthLightGroup.getPassageStatus(5) == true ? "1": "0";
				slight += model.SouthLightGroup.getPassageStatus(6) == true ? "1": "0";
				slight += model.SouthLightGroup.getPassageStatus(7) == true ? "1": "0";
				slight += model.SouthLightGroup.getPassageStatus(8) == true ? "1": "0";

				signalTab.setSlight(TranslatorSignalToDB(slight,lightlist,"7"));

				String wlight = "";
				wlight += model.WestLightGroup.getPassageStatus(1) == true ? "1": "0";
				wlight += model.WestLightGroup.getPassageStatus(2) == true ? "1": "0";
				wlight += model.WestLightGroup.getPassageStatus(3) == true ? "1": "0";
				wlight += model.WestLightGroup.getPassageStatus(4) == true ? "1": "0";
				wlight += model.WestLightGroup.getPassageStatus(5) == true ? "1": "0";
				wlight += model.WestLightGroup.getPassageStatus(6) == true ? "1": "0";
				wlight += model.WestLightGroup.getPassageStatus(7) == true ? "1": "0";
				wlight += model.WestLightGroup.getPassageStatus(8) == true ? "1": "0";

				signalTab.setWlight(TranslatorSignalToDB(wlight,lightlist,"A"));

				signalTab.setSeq(inumber);
				signalTab.setPhasename(String.valueOf(inumber));
				signalTab.setPhaseno(inumber);
				signalTab.setSignalscheme(signalscheme);
				signalstagetables.add(signalTab);
			}
			signalscheme.setSignalstagetables(signalstagetables);
			signalscheme.setavailable("1");
			//方案使用（下发后）一定要变为0状态， 0状态无更新 1 状态有更新 2状态全更新
			signalscheme.setHaswrite("0");
			String error=new SignalschemeService().UpdateForJob(signalscheme,context);
			 
		} else {
			 
		}
		return signalscheme;
	}

	private String TranslatorSignalToDB(String lights,
			List<Signallights> lightlist, String Direction) throws Exception {
		String Schemelight = "";
		String[] lightary = new String[6];
		for (int i = 0; i < lightary.length; i++) {
			lightary[i] = "0";
		}

		if (Direction.equals("1")) {
			int appendlight = 0;
			for (int index = 0; index < lights.length(); index++) {
				if (lights.charAt(index) == '1') {
					String lighthere = lightlist.get(index + appendlight)
							.getLights();
					if (lighthere.equals("1")) {
						lightary[2] = "1";
					}
					if (lighthere.equals("2")) {
						lightary[1] = "1";
					}
					if (lighthere.equals("3")) {
						lightary[5] = "1";
					}
					if (lighthere.equals("4")) {
						lightary[3] = "1";
					}
					if (lighthere.equals("5")) {
						lightary[4] = "1";
					}
					if (lighthere.equals("6")) {
						lightary[0] = "1";
					}
				}
			}
		}

		if (Direction.equals("4")) {
			int appendlight = 8;
			for (int index = 0; index < lights.length(); index++) {
				if (lights.charAt(index) == '1') {
					String lighthere = lightlist.get(index + appendlight)
							.getLights();
					if (lighthere.equals("1")) {
						lightary[2] = "1";
					}
					if (lighthere.equals("2")) {
						lightary[1] = "1";
					}
					if (lighthere.equals("3")) {
						lightary[5] = "1";
					}
					if (lighthere.equals("4")) {
						lightary[3] = "1";
					}
					if (lighthere.equals("5")) {
						lightary[4] = "1";
					}
					if (lighthere.equals("6")) {
						lightary[0] = "1";
					}
				}
			}
		}
		if (Direction.equals("7")) {
			int appendlight = 16;
			for (int index = 0; index < lights.length(); index++) {
				if (lights.charAt(index) == '1') {
					String lighthere = lightlist.get(index + appendlight)
							.getLights();
					if (lighthere.equals("1")) {
						lightary[2] = "1";
					}
					if (lighthere.equals("2")) {
						lightary[1] = "1";
					}
					if (lighthere.equals("3")) {
						lightary[5] = "1";
					}
					if (lighthere.equals("4")) {
						lightary[3] = "1";
					}
					if (lighthere.equals("5")) {
						lightary[4] = "1";
					}
					if (lighthere.equals("6")) {
						lightary[0] = "1";
					}
				}
			}
		}

		if (Direction.equals("A")) {
			int appendlight = 24;
			for (int index = 0; index < lights.length(); index++) {
				if (lights.charAt(index) == '1') {
					String lighthere = lightlist.get(index + appendlight)
							.getLights();
					if (lighthere.equals("1")) {
						lightary[2] = "1";
					}
					if (lighthere.equals("2")) {
						lightary[1] = "1";
					}
					if (lighthere.equals("3")) {
						lightary[5] = "1";
					}
					if (lighthere.equals("4")) {
						lightary[3] = "1";
					}
					if (lighthere.equals("5")) {
						lightary[4] = "1";
					}
					if (lighthere.equals("6")) {
						lightary[0] = "1";
					}
				}
			}
		}
		for (int i = 0; i < lightary.length; i++) {
			Schemelight = Schemelight + lightary[i];
		}
		Schemelight = Schemelight + "000000";
		return Schemelight;
	}

	public List<HashMap> GetLaneNumber(String sigid) throws Exception {

		ApplicationContext context = MyApplicationContextUtil.getContext();
		CommonService _CommonService = (CommonService) context
				.getBean("CommonService"); 

		return  _CommonService.getCommonDAO().GetlaneNumber(sigid);
		 

	}
}
