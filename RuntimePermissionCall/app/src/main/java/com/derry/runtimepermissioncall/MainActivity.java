package com.derry.runtimepermissioncall;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

/**
 * 主活动，处理拨打电话权限请求和拨号操作
 */
public class MainActivity extends AppCompatActivity {
    // 拨打电话按钮
    private Button mBtnMakeCall;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        // 初始化视图
        initView();
        // 获取当前API版本
        int currentapiVersion = Build.VERSION.SDK_INT;
        Log.d("MainActivity", Integer.toString(currentapiVersion));
    }

    /**
     * 初始化视图，设置按钮点击事件
     */
    private void initView() {
        // 找到拨打电话按钮
        mBtnMakeCall = findViewById(R.id.btn_make_call);
        // 为按钮设置点击事件监听器
        mBtnMakeCall.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                DealCall();
            }
        });
    }

    /**
     * 处理拨号操作
     */
    private void DealCall() {
        // 检查是否拥有拨打电话权限
        if (ContextCompat.checkSelfPermission(MainActivity.this, Manifest.permission.CALL_PHONE)
                != PackageManager.PERMISSION_GRANTED) {

            // 直接请求权限（首次运行也能触发）
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.CALL_PHONE}, 1);

        } else {
            // 权限已授予，直接拨号
            call();
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        // 根据请求码处理权限请求结果
        switch (requestCode) {
            case 1:
                if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                    // 权限被授予
                    call();
                } else {
                    // 权限被拒绝
                    Toast.makeText(this, "You denied the permission", Toast.LENGTH_SHORT).show();
                }
                break;
        }
    }

    /**
     * 拨打电话方法
     */
    private void call() {
        try {
            // 创建拨号Intent
            Intent intent = new Intent(Intent.ACTION_CALL);
            intent.setData(Uri.parse("tel:10086"));
            // 启动拨号活动
            startActivity(intent);
        } catch (SecurityException e) {
            e.printStackTrace();
        }
    }
}
