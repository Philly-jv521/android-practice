package com.derry.jsonhttpviewmodel;

import java.util.List;

public class Weather {
    private String ERRMSG;
    private int WCurrent;
    private String RESULT;
    private List<ROWSDETAILDTO> ROWS_DETAIL;
    public String getERRMSG() {
        return ERRMSG;
    }
    public void setERRMSG(String ERRMSG) {
        this.ERRMSG = ERRMSG;
    }
    public int getWCurrent() {
        return WCurrent;
    }
    public void setWCurrent(int WCurrent) {
        this.WCurrent = WCurrent;
    }
    public String getRESULT() {
        return RESULT;
    }
    public void setRESULT(String RESULT) {
        this.RESULT = RESULT;
    }
    public List<ROWSDETAILDTO> getROWS_DETAIL() {
        return ROWS_DETAIL;
    }
    public void setROWS_DETAIL(List<ROWSDETAILDTO> ROWS_DETAIL) {
        this.ROWS_DETAIL = ROWS_DETAIL;
    }
    public static class ROWSDETAILDTO {
        private String temperature;
        private String WData;
        public String getTemperature() {
            return temperature;
        }
        public void setTemperature(String temperature) {
            this.temperature = temperature;
        }
        public String getWData() {
            return WData;
        }
        public void setWData(String WData) {
            this.WData = WData;
        }
    }
}

