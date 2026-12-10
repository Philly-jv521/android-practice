package com.derry.service;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "MainActivity";
    private DownloadBinder downloadBinder;
    private boolean isBound = false;

    private ServiceConnection serviceConnection = new ServiceConnection() {
        @Override
        public void onServiceConnected(ComponentName name, IBinder service) {
            downloadBinder = (DownloadBinder) service;
            isBound = true;
            Log.d(TAG, "服务已绑定");
        }

        @Override
        public void onServiceDisconnected(ComponentName name) {
            isBound = false;
            Log.d(TAG, "服务已解绑");
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnStartService = findViewById(R.id.btn_start_service);
        Button btnStopService = findViewById(R.id.btn_stop_service);
        Button btnBindService = findViewById(R.id.btn_bind_service);
        Button btnUnbindService = findViewById(R.id.btn_unbind_service);
        Button btnStartDownload = findViewById(R.id.btn_start_download);
        Button btnGetProgress = findViewById(R.id.btn_get_progress);

        // 开始服务
        btnStartService.setOnClickListener(v -> {
            Intent intent = new Intent(this, Myservice2.class);
            startService(intent);
        });

        // 停止服务
        btnStopService.setOnClickListener(v -> {
            Intent intent = new Intent(this, Myservice2.class);
            stopService(intent);
        });

        // 绑定服务
        btnBindService.setOnClickListener(v -> {
            Intent intent = new Intent(this, Myservice2.class);
            bindService(intent, serviceConnection, BIND_AUTO_CREATE);
        });

        // 解绑服务
        btnUnbindService.setOnClickListener(v -> {
            if (isBound) {
                unbindService(serviceConnection);
                isBound = false;
            }
        });

        // 开始下载
        btnStartDownload.setOnClickListener(v -> {
            if (isBound && downloadBinder != null) {
                downloadBinder.startDownload();
            } else {
                Log.w(TAG, "请先绑定服务");
            }
        });

        // 获取进度
        btnGetProgress.setOnClickListener(v -> {
            if (isBound && downloadBinder != null) {
                int progress = downloadBinder.getProgress();
                Log.d(TAG, "当前下载进度：" + progress + "%");
            } else {
                Log.w(TAG, "请先绑定服务");
            }
        });
    }
}
