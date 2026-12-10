package com.derry.zhufeiyu_phonestatus;

import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.derry.zhufeiyu_phonestatus.beens.EventData;
import com.derry.zhufeiyu_phonestatus.broadcast.BatteryReceiver;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class MainActivity extends AppCompatActivity {
    private TextView mTvBatteryStatus, mTvChargeStatus, mTvNetworkStatus;
    private ProgressBar mProgressBarBattery;
    private ImageView mImgChargeStatus, mImgNetworkStatus;
    private BatteryReceiver batteryReceiver;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initView();
        initEventBusAndReceiver();

        EventBus.getDefault().register(this);
    }

    private void initView() {
        mTvBatteryStatus = findViewById(R.id.tv_battery);
        mTvChargeStatus = findViewById(R.id.tv_charge);
        mTvNetworkStatus = findViewById(R.id.tv_network);
        mProgressBarBattery = findViewById(R.id.progressBar_battery);
        mImgChargeStatus = findViewById(R.id.img_charge_stauts);
        mImgNetworkStatus = findViewById(R.id.img_network);
    }

    private void initEventBusAndReceiver() {
        batteryReceiver = new BatteryReceiver();
        IntentFilter filter = new IntentFilter(Intent.ACTION_BATTERY_CHANGED);
        registerReceiver(batteryReceiver, filter);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessageEvent(EventData event) {
        if (event.getEventCode() == EventData.EVENT_CODE_BATTERY) {
            int progress = event.getiBatterydata();
            mProgressBarBattery.setProgress(progress);
            mTvBatteryStatus.setText("电池电量：" + progress + "%");
        } else if (event.getEventCode() == EventData.EVENT_CODE_CHARGE) {
            boolean charging = event.isbCharge();
            mTvChargeStatus.setText("充电状态：" + (charging ? "正在充电" : "未充电"));
            mImgChargeStatus.setImageResource(charging ? R.drawable.charging : R.drawable.uncharge);
        } else if (event.getEventCode() == EventData.EVENT_CODE_NETWORK) {
            int netType = event.getiBatterydata();
            String status = "";
            switch (netType) {
                case 1: status = "WiFi"; break;
                case 2: status = "3G"; break;
                case 3: status = "4G"; break;
                default: status = "无网络"; break;
            }
            mTvNetworkStatus.setText("网络状态：" + status);
            mImgNetworkStatus.setImageResource(
                    netType > 0 ? (netType == 1 ? R.drawable.wifi : R.drawable.mobile) : R.drawable.disconnent
            );
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        unregisterReceiver(batteryReceiver);
        EventBus.getDefault().unregister(this);
    }
}
