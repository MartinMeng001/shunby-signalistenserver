package AcutatedForitop;


public class acuted {
	  protected  static byte phaseno;
	  protected  static byte lastphaseno;
	  protected  static byte CurrentPhaseGreenTime;
	  protected  static byte GreenTime;	
	  protected  static int NodeType; //路口类型 1; 十字路口 2; 西丁字路叄1�7 3; 南丁字路叄1�7 4; 东丁字路叄1�7 5; 北丁字路叄1�7
	  protected  static int linknum=4;
	  protected  static byte [][]lamp;//0直行＄1�7�转＄1�7//15全红＄1�7�灯＄1�7�灯
	  protected  static int [][]detdata=new int[linknum][2] ;//0直行＄1�7�转；非零为有车，零为无轄1�7
	  //acuted
	  newblackboard bb=new newblackboard();
	  acutedAglorithm a;
	  public acuted( byte _phaseno, byte _lastphaseno, byte _CurrentPhaseGreenTime, byte _GreenTime, int _NodeType){
		//Tmaxth\Tmin朄1�7大时闄1�7,DetectOn每个支道，每个车道的棄1�7测器状�1�7�1�7,detdata每个支道的检测状怄1�7
		//phaseno 当前相位,lastphaseno 上一相位,GreenTime 绿灯持续时间,CurrentPhaseGreenTime为当前相位允许绿灯时闄1�7,NodeType路口形状
		//linknum 是方向，比如十字丄1�7�丁字为3
		  phaseno=_phaseno;
		  lastphaseno=_lastphaseno;
		  CurrentPhaseGreenTime=_CurrentPhaseGreenTime;
		  GreenTime=_GreenTime;	
		  NodeType=_NodeType;
		  a=new acutedAglorithm(_phaseno,_CurrentPhaseGreenTime,_GreenTime,_NodeType,linknum,_lastphaseno);
	  }
	  
	public byte [][] action(int [][]detdata) {
				//System.out.println("Agent is working!!!!");			
				//for (int j=0;j<linknum;j++)  
	        	{
	    	  	//System.out.println("detdata:"+detdata[j][0]+","+detdata[j][1]);   
	        	}		  
				lamp=a.acuted(detdata);
				CurrentPhaseGreenTime=a.returninformation()[0];
				GreenTime=a.returninformation()[1];
				phaseno=a.returninformation()[2];
				lastphaseno=a.returninformation()[3];
				//System.out.println("work is done!!!!");	
				return lamp;//当十字路口lamp0~3均有值，当丁孄1�72有�1�7�1�7
			}
}

