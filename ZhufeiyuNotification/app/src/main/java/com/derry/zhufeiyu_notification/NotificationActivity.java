package com.derry.zhufeiyu_notification;

import android.app.NotificationManager;
import android.content.Intent;
import android.os.Bundle;
import android.text.method.ScrollingMovementMethod;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class NotificationActivity extends AppCompatActivity {
    // 用于显示通知标题的文本视图
    private TextView tvTitle;
    // 用于显示通知内容的文本视图
    private TextView tvContent;
    /**
     * 活动创建时调用的方法
     * 初始化界面，设置内容视图，并取消特定的通知
     * @param savedInstanceState 如果活动之前被销毁，则此参数包含活动之前的状态信息，否则为null
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notification);
        // 获取系统的通知管理器服务
        NotificationManager manager = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
        // 初始化视图组件
        initView();
        // 取消之前的通知，为显示详细信息做准备
        manager.cancel(2);
    }

    /**
     * 初始化视图的方法
     * 从Intent中获取通知的标题和内容，并设置到相应的文本视图中
     */
    private void initView() {
        // 获取传递过来的Intent
        Intent intent=getIntent();
        // 找到并初始化标题文本视图，并设置其文本内容
        tvTitle= findViewById(R.id.tv_title);
        tvTitle.setText(intent.getStringExtra("Title"));
        // 找到并初始化内容文本视图，并设置其文本内容
        tvContent= findViewById(R.id.tv_content);
        tvContent.setText(intent.getStringExtra("Content"));
        // 设置内容文本视图的滚动方式，以便显示多行文本
        tvContent.setMovementMethod(ScrollingMovementMethod.getInstance());
    }
}
