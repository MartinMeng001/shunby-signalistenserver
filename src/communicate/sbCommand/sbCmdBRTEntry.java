package communicate.sbCommand;
public class sbCmdBRTEntry extends sbCommandEntry{
    public sbCmdBRTEntry(sbCommandBase.sbOperationObject Command, byte[] deviceResultBuffer) {
        super(Command, deviceResultBuffer);
    }
    public sbCmdBRTEntry() {
        this(sbCommandBase.sbOperationObject.SetBRT, null);
    }
    @Override
    public boolean getSucceed() {
                    return ( devBuffer != null );
    }
	
    public sbBRTParams1Entry[] params1=new sbBRTParams1Entry[9];
    public sbBRTParams2Entry[] params2=new sbBRTParams2Entry[9];
    public int index=0;
    public int getIndex(){return this.index;}
    
    public void init()
    {
    	for(int i=0;i<9;i++)
    	{
    		params1[i]=new sbBRTParams1Entry();params2[i]=new sbBRTParams2Entry();
    		params1[i].init(); params2[i].init();
    	}
    }
    
    public class sbBRTParams1Entry
    {
    	private int priority;
    	private String name;
    	private int direction;
    	private int dirFrom, dirTo;// 1=east, 2=west, 3=south, 4=north
    	private int anthority;
    	private boolean switching;
    	

    	public void init()
    	{
    		this.priority=0; this.name=""; this.direction=0; this.anthority=0; this.switching=false;
    		this.dirFrom=0; this.dirTo=0;
    	}
    	
    	public int getPriority(){return this.priority;}
    	public String getName(){return this.name;}
    	public int getDirection(){return this.direction;}
    	public int getDirectionFrom(){return this.dirFrom;}
    	public int getDirectionTo(){return this.dirTo;}
    	public int getAnthority(){return this.anthority;}
    	public boolean getSwitching(){return this.switching;}

    	
    	public void setPriority(int prior){this.priority=prior;}
    	public void setName(String names){this.name=names;}
    	public void setDirection(int dir){this.direction=dir;}
    	public void setDirectionFrom(int dir){this.dirFrom=dir;}
    	public void setDirectionTo(int dir){this.dirTo=dir;}
    	public void setAnthority(int anthor){this.anthority=anthor;}
    	public void setSwitching(boolean beOpen){this.switching=beOpen;}
    	
    }
    public class sbBRTParams2Entry
    {
    	private int checkRadius;
    	private int step;
    	private int mingreen;
    	private int maxgreen;
    	private int speed;
    	private int positionX;
    	private int posXdir, posXv1, posXv2, posXv3;	// dir=0 east, 1 west, 
    	private int positionY;
    	private int posYdir, posYv1, posYv2, posYv3;	// dir=0 north, 1 south
    	
    	public void init()
    	{
    		this.checkRadius=0; this.step=0; this.mingreen=0; this.maxgreen=0; this.speed=0; this.positionX=0; this.positionY=0;
    		this.posXdir=0; this.posXv1=0; this.posXv2=0; this.posXv3=0;
    		this.posYdir=0; this.posYv1=0; this.posYv2=0; this.posYv3=0;
    	}
    	
    	public int getCheckRadius(){return this.checkRadius;}
    	public int getStep(){return this.step;}
    	public int getMinGreen(){return this.mingreen;}
    	public int getMaxGreen(){return this.maxgreen;}
    	public int getSpeed(){return this.speed;}
    	public int getPositionX(){return this.positionX;}
    	public int getPositionY(){return this.positionY;}
    	public int getposXdir(){return this.posXdir;}
    	public int getposXv1(){return this.posXv1;}
    	public int getposXv2(){return this.posXv2;}
    	public int getposXv3(){return this.posXv3;}
    	public int getposYdir(){return this.posYdir;}
    	public int getposYv1(){return this.posYv1;}
    	public int getposYv2(){return this.posYv2;}
    	public int getposYv3(){return this.posYv3;}
    	
    	public void setCheckRadius(int radius){this.checkRadius=radius;}
    	public void setStep(int secs){this.step=secs;}
    	public void setMinGreen(int secs){this.mingreen=secs;}
    	public void setMaxGreen(int secs){this.maxgreen=secs;}
    	public void setSpeed(int data){this.speed=data;}
    	public void setPosX(int pos){this.positionX=pos;}
    	public void setPosY(int pos){this.positionY=pos;}
    	public void setPosXdir(int dir){this.posXdir=dir;}
    	public void setPosXv1(int v){this.posXv1=v;}
    	public void setPosXv2(int v){this.posXv2=v;}
    	public void setPosXv3(int v){this.posXv3=v;}
    	public void setPosYdir(int dir){this.posYdir=dir;}
    	public void setPosYv1(int v){this.posYv1=v;}
    	public void setPosYv2(int v){this.posYv2=v;}
    	public void setPosYv3(int v){this.posYv3=v;}
    }
}
