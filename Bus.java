package BookMyBus;

public class Bus {
    private int busNo;
    private boolean ac;
    private int capcity;
    public Bus(int busNo,boolean ac,int capcity){
        this.busNo=busNo;
        this.ac=ac;
        this.capcity=capcity;
    }
    public boolean isAc() {
        return ac;
    }

    public void setAc(boolean ac) {
        this.ac = ac;
    }

    public int getCapcity() {
        return capcity;
    }

    public void setCapcity(int capcity) {
        this.capcity = capcity;
    }

    public int getBusNo() {
        return busNo;
    }

    public void setBusNo(int busNo) {
        this.busNo = busNo;
    }
public void displayBusInfo(){
     System.out.println("Bus No:"+busNo+" Ac:"+ac+"Total Capcity:"+capcity);
}

}
