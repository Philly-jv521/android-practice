package com.derry.zhufeiyu_phonestatus.broadcast;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.BatteryManager;
import android.os.Bundle;

import com.derry.zhufeiyu_phonestatus.beens.EventData;
import org.greenrobot.eventbus.EventBus;

public class BatteryReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        if (Intent.ACTION_BATTERY_CHANGED.equals(intent.getAction())) {
            Bundle bundle = intent.getExtras();
            int level = bundle.getInt(BatteryManager.EXTRA_LEVEL, -1);
            EventData event = new EventData();
            event.setEventCode(1);
            event.setiBatterydata(level);
            EventBus.getDefault().post(event);
        }
    }
}
