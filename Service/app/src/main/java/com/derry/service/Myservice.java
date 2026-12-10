package com.derry.service;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.util.Log;

/**
 * 自定义服务类MyService，用于演示服务的各种生命周期方法
 */
public class Myservice extends Service {

    // 修改TAG以便区分日志来源
    private String TAG = "MainActivity-MyService";

    // Binder对象，用于客户端与服务的通信
    private final IBinder binder = new LocalBinder();

    /**
     * 提供给客户端获取当前服务实例的Binder类
     */
    public class LocalBinder extends Binder {
        Myservice getService() {
            return Myservice.this;
        }
    }

    @Override
    public void onCreate() {
        super.onCreate();
        Log.d(TAG, "onCreate: ");
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        Log.d(TAG, "onStartCommand: ");
        Log.d(TAG, "onStartCommand: Thread id is " + Thread.currentThread().getId());

        // 使用子线程执行耗时操作
        new Thread(() -> {
            Log.d(TAG, "文件下载开始");
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            Log.d(TAG, "文件下载完成");
        }).start();

        return START_STICKY;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "onDestroy: ");
    }

    @Override
    public IBinder onBind(Intent intent) {
        Log.d(TAG, "onBind: ");
        return binder; // 返回有效的IBinder供绑定使用
    }
}
