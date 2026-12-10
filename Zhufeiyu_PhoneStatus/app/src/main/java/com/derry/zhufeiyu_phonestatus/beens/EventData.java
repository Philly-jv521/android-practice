package com.derry.zhufeiyu_phonestatus.beens;

public class EventData {
    public static final int EVENT_CODE_BATTERY = 1;
    public static final int EVENT_CODE_CHARGE = 2;
    public static final int EVENT_CODE_NETWORK = 3;

    private int eventCode;
    private int iBatterydata;
    private boolean bCharge;

    public int getEventCode() { return eventCode; }
    public void setEventCode(int eventCode) { this.eventCode = eventCode; }

    public int getiBatterydata() { return iBatterydata; }
    public void setiBatterydata(int iBatterydata) { this.iBatterydata = iBatterydata; }

    public boolean isbCharge() { return bCharge; }
    public void setbCharge(boolean bCharge) { this.bCharge = bCharge; }
}





//package com.derry.zhufeiyu_phonestatus.beens;
//
//public class EventData {
//    private int eventCode;
//    private int iBatterydata;
//    private boolean bCharge;
//
//    public int getEventCode() {
//        return eventCode;
//    }
//
//    public void setEventCode(int eventCode) {
//        this.eventCode = eventCode;
//    }
//
//    public int getiBatterydata() {
//        return iBatterydata;
//    }
//
//    public void setiBatterydata(int iBatterydata) {
//        this.iBatterydata = iBatterydata;
//    }
//
//    public boolean isbCharge() {
//        return bCharge;
//    }
//
//    public void setbCharge(boolean bCharge) {
//        this.bCharge = bCharge;
//    }
//}