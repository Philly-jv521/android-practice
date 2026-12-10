package com.derry.service;

import android.os.Binder;
import android.util.Log;

public class DownloadBinder extends Binder {
    private String TAG = "DownloadBinder";

    public void startDownload() {
        new Thread(() -> {
            Log.d(TAG, "startDownload executed");
            try {
                Thread.sleep(3000); // 模拟下载
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            Log.d(TAG, "下载完成");
        }).start();
    }

    public int getProgress() {
        Log.d(TAG, "getProgress executed");
        return 50;
    }
}
