package com.derry.zhufeiyu_phonestatus;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;

import com.derry.zhufeiyu_phonestatus.beens.EventData;

import org.greenrobot.eventbus.EventBus;

/**
 * 网络状态广播接收器
 * 用于监听网络状态的变化，并通过EventBus发送网络类型事件
 */
public class NetworkStatusReceiver extends BroadcastReceiver {

    /**
     * 当接收到广播时的处理方法
     * 主要监听网络连接的变化事件
     *
     * @param context 上下文环境，用于访问系统服务等
     * @param intent  广播数据，包含网络变化的信息
     */
    @Override
    public void onReceive(Context context, Intent intent) {
        // 检查广播是否为网络连接状态改变
        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
            // 获取当前的APN类型
            int iType = getAPNType(context);
            // 创建事件数据对象
            EventData mEventData = new EventData();
            // 设置事件代码为3，代表网络状态变化
            mEventData.setEventCode(3);
            // 将网络类型数据设置到事件对象中
            mEventData.setiBatterydata(iType);
            // 通过EventBus发送网络状态事件
            EventBus.getDefault().post(mEventData);
        }
    }

    /**
     * 获取当前网络的APN类型
     *
     * @param context 上下文环境，用于访问系统服务等
     * @return 返回网络类型代码，1代表WiFi，2代表3G，3代表4G，0代表无网络
     */
    public int getAPNType(Context context) {
        int netType = 0; // 默认无网络

        // 获取连接管理器对象
        ConnectivityManager connMgr = (ConnectivityManager) context
                .getSystemService(Context.CONNECTIVITY_SERVICE);

        // 获取当前活跃的网络信息
        NetworkInfo networkInfo = connMgr.getActiveNetworkInfo();

        // 如果没有活跃的网络，返回无网络类型
        if (networkInfo == null) {
            return netType;
        }

        // 获取网络类型
        int nType = networkInfo.getType();
        if (nType == ConnectivityManager.TYPE_WIFI) {
            // 如果是WiFi网络，设置网络类型为1
            netType = 1; // WiFi
        } else if (nType == ConnectivityManager.TYPE_MOBILE) {
            // 如果是移动网络，进一步区分3G和4G
            int nSubType = networkInfo.getSubtype();
            TelephonyManager mTelephony = (TelephonyManager) context
                    .getSystemService(Context.TELEPHONY_SERVICE);
            if (nSubType == TelephonyManager.NETWORK_TYPE_UMTS
                    && !mTelephony.isNetworkRoaming()) {
                // 如果是3G网络且非漫游状态，设置网络类型为2
                netType = 2; // 3G
            } else {
                // 其他移动网络情况，默认为4G
                netType = 3; // 4G
            }
        }
        return netType; // 返回确定的网络类型
    }
}
