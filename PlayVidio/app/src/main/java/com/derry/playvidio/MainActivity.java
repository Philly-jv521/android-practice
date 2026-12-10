package com.derry.playvidio;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.Settings;
import android.view.View;
import android.widget.Button;
import android.widget.VideoView;
import androidx.activity.result.ActivityResult;


import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    // 播放按钮，用于控制视频播放
    private Button mBtnPlay;
    // 暂停按钮，用于控制视频暂停
    private Button mBtnPause;
    // 重播按钮，用于控制视频重新播放
    private Button mBtnReplay;
    // 视频播放视图，用于显示和控制视频文件的播放
    private VideoView mVideoView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        initView();//视图初始化
        getSdPermissions();//获取文件读取权限
        initVideoPath();//初始化播放器
    }
    // TODO: 2023/8/2 申请文件的读写权限
    private void getSdPermissions() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            // TODO: 2023/8/2 App没有文件权限
            if (!Environment.isExternalStorageManager()) {
                //跳转到设置界面引导用户打开文件管理权限
                Intent intent = new Intent(Settings.ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION);
                intent.setData(Uri.parse("package:" + getPackageName()));
                // TODO: 2023/8/2 注册回调函数
                ActivityResultLauncher<Intent> permissionActivityResultLauncher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback<ActivityResult>() {
                    @Override
                    public void onActivityResult(ActivityResult result) {
                    }
                });
                // TODO: 2023/8/2 跳转到申请文件权限界面
                permissionActivityResultLauncher.launch(intent);
            }
        }
    }

    // TODO: 2023/8/2 视频组件初始化
    private void initVideoPath() {
        // TODO: 2022/7/24 读取sd卡根目录下面的文件/storage/emulated/0/Movies/me and my motherland.mp4
        /*File file=new File(Environment.getExternalStorageDirectory()+"/Movies/","me and mymotherland.mp4");
        mVideoView.setVideoPath(file.getPath());*/
        // TODO: 2022/7/24 读取res/raw目录下面的文件，设置播放器组件
        String uri = "android.resource://" + getPackageName() + "/" + R.raw.fighting_is_hot;
        mVideoView.setVideoURI(Uri.parse(uri));
    }
    // TODO: 2023/8/2 组件初始化以及响应函数
    private void initView() {
        // TODO: 2023/8/2 组件初始化
        mBtnPlay = (Button) findViewById(R.id.btn_play);
        mBtnPause = (Button) findViewById(R.id.btn_pause);
        mBtnReplay = (Button) findViewById(R.id.btn_replay);
        mVideoView = (VideoView) findViewById(R.id.videoView);
        // TODO: 2023/8/2 播放功能
        mBtnPlay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // TODO: 2023/8/2 如果播放器没有启动 启动播放器
                if (!mVideoView.isPlaying()){
                    mVideoView.start();
                }
            }
        });
        // TODO: 2023/8/2 如果播放器启动 暂停播放器功能
        mBtnPause.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (mVideoView.isPlaying()){
                    mVideoView.pause();
                }
            }
        });
        // TODO: 2023/8/2 如果播放器启动 重新启动播放器
        mBtnReplay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (mVideoView.isPlaying()){
                    // mVideoView.resume();
                    mVideoView.seekTo(0);
                    mVideoView.start();

                }
            }
        });
    }
    // TODO: 2023/8/2 视图退出
    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mVideoView!=null){
            // TODO: 2023/8/2 关闭播放器并释放播放器资源
            mVideoView.suspend();
        }
    }

}

