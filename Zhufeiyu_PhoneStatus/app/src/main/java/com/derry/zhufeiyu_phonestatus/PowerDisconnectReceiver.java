package com.derry.zhufeiyu_phonestatus;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

import com.derry.zhufeiyu_phonestatus.beens.EventData;

import org.greenrobot.eventbus.EventBus;

/**
 * PowerDisconnectReceiver类继承了BroadcastReceiver，用于处理广播事件
 * 主要用于监听电源断开的广播，并在事件发生时发送特定的EventBus事件
 */
public class PowerDisconnectReceiver extends BroadcastReceiver {

    /**
     * 当接收到广播事件时触发此方法
     * 主要用来处理电源断开的广播，并通过EventBus发送一条事件数据
     *
     * @param context 上下文环境，可用于访问系统资源
     * @param intent 广播Intent，包含了动作信息
     */
    @Override
    public void onReceive(Context context, Intent intent) {
        // 检查广播Intent的动作是否为电源断开
        if (Intent.ACTION_POWER_DISCONNECTED.equals(intent.getAction())) {
            // 创建并配置事件数据对象
            EventData mEventData=new EventData();
            // 设置事件代码为2，表示特定的事件类型
            mEventData.setEventCode(2);
            // 设置充电状态为false，表示电源已断开
            mEventData.setbCharge(false);
            // 通过EventBus发布事件
            EventBus.getDefault().post(mEventData);
        }
    }
}
