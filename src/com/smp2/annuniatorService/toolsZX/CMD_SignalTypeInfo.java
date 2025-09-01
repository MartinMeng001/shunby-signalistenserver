package com.smp2.annuniatorService.toolsZX;

import java.util.ArrayList;

public class CMD_SignalTypeInfo extends RequestCmdOperationObject {
	public CMD_SignalTypeInfo(ArrayList<String> infoList) {
		super("SignalTypeInfo");
		if (infoList != null) {
			for (int i = 0; i < infoList.size(); i++) {
				String info = infoList.get(i);
				String[] infos = info.split("WKOV");
				if (infos.length == 4) {
					_SignalTypeInfo s = new _SignalTypeInfo(infos[0], infos[1], infos[2], infos[3]);
					SignalTypeInfos.add(s);
				}
				if (infos.length == 5) {
					_SignalTypeInfo s = new _SignalTypeInfo(infos[0], infos[1], infos[2], infos[3], infos[4]);
					SignalTypeInfos.add(s);
				}
			}
			/*try {
				Collections.sort(SignalTypeInfos, new Comparator<_SignalTypeInfo>() {
					@Override
					public int compare(_SignalTypeInfo o1, _SignalTypeInfo o2) {
						Integer iVal1 = Integer.parseInt("1");
						Integer iVal2 = Integer.parseInt("2");
						//if("".equals(o1.Ip) || "".equals(o2.Ip)) {
						//	return iVal1.compareTo(iVal2);
						//}
						String[] ip1 = o1.Ip.split("\\.");
						String[] ip2 = o2.Ip.split("\\.");
						//if(ip1.length < 4 || ip2.length < 4) {
						//	return iVal1.compareTo(iVal2);
						//}
						String strVal1 = String.format("%d%03d%03d", Integer.parseInt(ip1[1]), Integer.parseInt(ip1[2]),
								Integer.parseInt(ip1[3]));
						String strVal2 = String.format("%d%03d%03d", Integer.parseInt(ip2[1]), Integer.parseInt(ip2[2]),
								Integer.parseInt(ip2[3]));
						iVal1 = Integer.parseInt(strVal1);
						iVal2 = Integer.parseInt(strVal2);
						return iVal1.compareTo(iVal2);
						//return o1.Ip.compareTo(o2.Ip);
					}
				});
			} catch (Exception ex) {
				System.out.println("CMD_SignalTypeInfo compare err = " + ex.toString());
			}*/
		}
	}

	public ArrayList<_SignalTypeInfo> SignalTypeInfos = new ArrayList<_SignalTypeInfo>();

	public class _SignalTypeInfo {
		public _SignalTypeInfo(String signalIp, String signalType, String sigid, String crossname) {
			Ip = signalIp;
			Tp = Integer.parseInt(signalType);
			Id = Integer.parseInt(sigid);
			Name = crossname;
			Version = "";
		}
		public _SignalTypeInfo(String signalIp, String signalType, String sigid, String crossname, String version) {
			Ip = signalIp;
			Tp = Integer.parseInt(signalType);
			Id = Integer.parseInt(sigid);
			Name = crossname;
			Version = version;
		}

		public String Ip;
		public int Tp;
		public int Id;
		public String Name;
		public String Version;	// "" 按照原始逻辑解析，"Old"=按老协议解析，"New"=按新协议解析, "Vxx"=按照制定协议版本解析
	}
}
