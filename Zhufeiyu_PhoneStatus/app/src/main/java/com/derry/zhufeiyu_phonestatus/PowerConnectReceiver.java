package com.derry.zhufeiyu_phonestatus;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

import com.derry.zhufeiyu_phonestatus.beens.EventData;

import org.greenrobot.eventbus.EventBus;

/**
 * 广播接收器类，用于接收设备电源连接相关的广播
 */
public class PowerConnectReceiver extends BroadcastReceiver {

    /**
     * 当接收到来自系统的广播时触发的方法
     * 主要用于检测是否是电源连接的广播，并作出相应处理
     *
     * @param context 上下文环境，用于访问系统资源和注册信息
     * @param intent  广播Intent，包含了广播的具体动作和数据
     */
    @Override
    public void onReceive(Context context, Intent intent) {
        // 检查广播Intent的动作是否为电源连接
        if (Intent.ACTION_POWER_CONNECTED.equals(intent.getAction())) {
            // 创建EventData对象，用于封装事件代码和充电状态
            EventData mEventData = new EventData();
            // 设置事件代码为2，表示电源连接事件
            mEventData.setEventCode(2);
            // 设置充电状态为true，表示设备正在充电
            mEventData.setbCharge(true);
            // 使用EventBus发布EventData对象，以便订阅此事件的组件可以进行处理
            EventBus.getDefault().post(mEventData);
        }
    }
}
