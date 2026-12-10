package com.derry.jsonhttpviewmodel;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

/**
 * 主活动类，负责显示天气信息和刷新数据。
 */
public class MainActivity extends AppCompatActivity {
    // 用于显示当天日期的文本视图
    private TextView mTextviewToday;
    // 用于显示一周天气的文本视图
    private TextView mTextviewWeek;
    // 刷新按钮
    private Button mBtnFresh;
    // 主活动的视图模型，用于处理数据逻辑
    private MainActivityViewModel mViewModel;

    /**
     * 在活动创建时调用，设置活动布局并初始化视图。
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        initView(); // 初始化视图组件
        mViewModel = new ViewModelProvider(this).get(MainActivityViewModel.class); // 实例化视图模型

        // 观察视图模型中的日期数据变化，并更新UI
        mViewModel.getmTextDate().observe(MainActivity.this, new Observer<String>() {
            @Override
            public void onChanged(String s) {
                mTextviewToday.setText(s);
            }
        });

        // 观察视图模型中的天气数据变化，并更新UI
        mViewModel.getmTextWeather().observe(MainActivity.this, new Observer<String>() {
            @Override
            public void onChanged(String s) {
                mTextviewWeek.setText(s);
            }
        });
    }

    /**
     * 初始化视图组件。
     */
    private void initView() {
        mTextviewToday = (TextView) findViewById(R.id.tv_tody); // 找到显示当天日期的文本视图
        mTextviewWeek = (TextView) findViewById(R.id.tv_week); // 找到显示一周天气的文本视图
        mBtnFresh = (Button) findViewById(R.id.btn_fresh); // 找到刷新按钮
        // 设置按钮点击事件监听器，预留点击事件处理逻辑
        mBtnFresh.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 刷新数据的逻辑将在此处实现
            }
        });
    }

}

