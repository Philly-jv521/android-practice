package com.derry.playaudio;

import android.content.Intent;
import android.content.res.AssetFileDescriptor;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.Settings;
import android.view.View;
import android.widget.Button;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.activity.result.ActivityResult;



import androidx.appcompat.app.AppCompatActivity;

import java.io.IOException;

public class MainActivity extends AppCompatActivity {

    // 播放按钮，用于控制媒体播放
    private Button mBtnPlay;
    // 暂停按钮，用于控制媒体播放
    private Button mBtnPause;
    // 停止按钮，用于控制媒体播放
    private Button mBtnStop;
    // MediaPlayer 对象，用于播放媒体资源
    private MediaPlayer mediaPlayer;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        initView();//初始化界面元素
        getSdPermissions();//请求SD卡权限
        initMediaPlay();//初始化媒体播放器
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

    // TODO: 2023/8/2 音频播放器初始化
    private void initMediaPlay() {
        try{
            // TODO: 2023/8/2 音频组件初始化
            mediaPlayer=new MediaPlayer();

            // TODO: 2022/7/24 读取Assets文件下面的文件
            AssetFileDescriptor descriptor = getAssets().openFd("Me and my motherland.mp3");
            // TODO: 2022/7/24 设置播放器源文件
            mediaPlayer.setDataSource(descriptor.getFileDescriptor(), descriptor.getStartOffset(), descriptor.getLength());
            // TODO: 2022/7/24 读取sd卡根目录下面的文件/storage/emulated/0/Music/Me and my motherland.mp3
            /*File file=new File(Environment.getExternalStorageDirectory()+"/Music/","Me and my motherland.mp3");
            mediaPlayer.setDataSource(file.getPath());*/
            // TODO: 2023/8/2 播放器进入准备状态
            mediaPlayer.prepare();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // TODO: 2023/8/2 组件初始化以及响应函数
    private void initView() {
        // TODO: 2023/8/2 组件初始化
        mBtnPlay = (Button) findViewById(R.id.btn_play);
        mBtnPause = (Button) findViewById(R.id.btn_pause);
        mBtnStop = (Button) findViewById(R.id.btn_stop);
        // TODO: 2023/8/2 播放功能
        mBtnPlay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // TODO: 2023/8/2 如果播放器没有启动 启动播放器
                if (!mediaPlayer.isPlaying()){
                    mediaPlayer.start();
                }
            }
        });
        // TODO: 2023/8/2 如果播放器启动 暂停播放器功能
        mBtnPause.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (mediaPlayer.isPlaying()){
                    mediaPlayer.pause();
                }
            }
        });
        // TODO: 2023/8/2 如果播放器启动 停止播放 重新初始化播放器
        mBtnStop.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (mediaPlayer.isPlaying()){
                    mediaPlayer.reset();
                    initMediaPlay();
                }
            }
        });
    }

    // TODO: 2023/8/2 视图退出
    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mediaPlayer!=null){
            // TODO: 2023/8/2 关闭播放器并释放播放器资源
            mediaPlayer.stop();
            mediaPlayer.release();
        }
    }
}

