package com.derry.asynctask;

/**
 * 事件数据类，用于封装事件的类型和进度信息
 */
public class EventData {
    // 事件类型
    int iType;
    // 事件进度
    int iProgress;
    /**
     * 获取事件类型
     *
     * @return 事件类型
     */
    public int getiType() {
        return iType;
    }
    /**
     * 设置事件类型
     *
     * @param iType 事件类型
     */
    public void setiType(int iType) {
        this.iType = iType;
    }
    /**
     * 获取事件进度
     *
     * @return 事件进度
     */
    public int getiProgress() {
        return iProgress;
    }
    /**
     * 设置事件进度
     *
     * @param iProgress 事件进度
     */
    public void setiProgress(int iProgress) {
        this.iProgress = iProgress;
    }
}

