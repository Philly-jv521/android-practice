package com.derry.fragmentlife;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.NavigationUI;

import com.google.android.material.bottomnavigation.BottomNavigationView;

/**
 * MainActivity类是应用程序的主要活动入口点
 * 它管理四个Fragment（Fragment1到Fragment4）的切换
 */
public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2); // 设置活动的布局文件
        initView(); //TODO  初始化界面组件
    }
    /**
     * 初始化视图组件的方法
     * 这里主要负责设置 NavHostFragment 和底部导航栏的配置
     */
    private void initView() {
        // TODO 设置底部导航栏与 NavHostFragment 关联
        // 获取底部导航栏视图
        BottomNavigationView bottomNavigationView = findViewById(R.id.bottom_navigation_view);
        // 获取主导航碎片
        NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager().findFragmentById(R.id.nav_host_fragment);
        // 获取导航控制器
        NavController navController = navHostFragment.getNavController();
        // 将底部导航视图与导航控制器关联起来
        NavigationUI.setupWithNavController(bottomNavigationView, navController);
    }
}
