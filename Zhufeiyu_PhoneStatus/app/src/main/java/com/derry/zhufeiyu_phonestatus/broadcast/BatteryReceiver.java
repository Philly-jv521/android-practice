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





//package com.derry.zhufeiyu_phonestatus.broadcast;
//
//import android.content.BroadcastReceiver;
//import android.content.Context;
//import android.content.Intent;
//import android.os.Bundle;
//
//import com.derry.zhufeiyu_phonestatus.beens.EventData;
//
//public class BatteryReceiver extends BroadcastReceiver {
//    @Override
//    public void onReceive(android.content.Context context, android.content.Intent intent) {
//        String strAction = intent.getAction();
//        if(Intent.ACTION_BATTERY_CHANGED.equals(strAction)){
//            Bundle bundle = intent.getExtras();
//            int level = bundle.getInt(ButteryManager.EXTRA_LEVEL,-1);
//
//            EventData eventData = new EventData();
//            eventData.setEventCode(1);
//            eventData.setiBatterydata(level);
//            eventData.getDefault().post(eventData);
//        }
//    }
//}