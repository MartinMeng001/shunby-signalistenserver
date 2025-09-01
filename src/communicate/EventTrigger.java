package communicate;

public class EventTrigger {
	public final static int TRIGGERSTATUS_CHANGE2ON=1;
	public final static int TRIGGERSTATUS_CHANGE2OFF=2;
	public final static int TRIGGERSTATUS_NOCHANGE=0;
	private int currentStatus=0;	// 存储当前状态，用于判断是否存在状态变化事件
	private int triggerStatus=TRIGGERSTATUS_NOCHANGE;	// 存储状态改变事件，存在3个值，初始状态，上一事件为变高，上一事件为变低
	private boolean beProcessed=true;	// 存储当前事件是否被处理
	public EventTrigger() {
		this.currentStatus=0;
		this.triggerStatus=TRIGGERSTATUS_NOCHANGE;
		this.beProcessed=true;
	}
	public String ip = "";//zx--
	public String online_type = "----";//zx--
	// 接口
	// 设置当前状态
	public int setCurrentStatus(int status,String type) {
		online_type = type;
		return eventTriggerLogic(status);
	}
	// 获取未被处理的事件
	public int getEvent() {
		if(beProcessed == false) {
			setEventProcessed();
			return triggerStatus;
		}
		return TRIGGERSTATUS_NOCHANGE;
	}
	// 方法
	// 基本事件判断逻辑方法
	protected int eventTriggerLogic(int status) {
		int trigger = checkCurrentStatus(status);
		if(trigger==TRIGGERSTATUS_NOCHANGE) return 0;
		int event = checkTriggerStatus(trigger);
		if(event==0) return 0;
		setWaitProcessing();
		return 1;
	}
	// 判断状态是否改变
	protected int checkCurrentStatus(int status) {
		if(status!=currentStatus) {
			currentStatus=status;
			if(currentStatus==1) return TRIGGERSTATUS_CHANGE2ON;
			else return TRIGGERSTATUS_CHANGE2OFF;
		}
		return TRIGGERSTATUS_NOCHANGE;
	}
	// 判断是否触发事件
	protected int checkTriggerStatus(int statusChange) {
		if(statusChange==TRIGGERSTATUS_NOCHANGE) return 0;
		
		if(triggerStatus!=statusChange) {
			if(statusChange==TRIGGERSTATUS_CHANGE2OFF) {
				if(triggerStatus==TRIGGERSTATUS_NOCHANGE) {
					triggerStatus=statusChange;
					return 0;
				}
			}
			triggerStatus=statusChange;
			return 1;
		}
		return 0;
	}
	// 设置存在未处理的事件
	protected void setWaitProcessing() {
		beProcessed = false;
	}
	// 设置事件已处理
	protected void setEventProcessed() {
		beProcessed = true;
	}
}
