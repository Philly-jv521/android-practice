package com.derry.asynctask;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;

/**
 * 主活动类，用于演示异步任务的使用。
 */
public class MainActivity extends AppCompatActivity {

    // Start async task button
    private Button mBtnStartAsync;

    // Start download task button
    private Button mBtnStartDownload;

    // Additional start download task button
    private Button mBtnStartDownload2;

    // Text view for displaying download information
    private TextView mTextView;

    // Progress bar for displaying download progress
    private ProgressBar mProgressBar;

    // Button for starting download
    private ImageButton mBtnDownloadStart;

    // Button for pausing download
    private ImageButton mBtnDownloadPause;

    // Button for canceling download
    private ImageButton mBtnDownloadCancel;

    // Download task instance
    private DownloadTask mDownloadTask;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        initView();
        initData();
    }

    /**
     * 初始化数据，包括注册EventBus。
     */
    private void initData() {
        EventBus.getDefault().register(this);
    }

    /**
     * 初始化视图，包括找到各种视图组件并设置监听器。
     */
    private void initView() {
        // 获取“开始异步任务”按钮对象，并设置点击事件监听器
        mBtnStartAsync = (Button) findViewById(R.id.btn_start_async);
        mBtnStartAsync.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startAsync();
            }
        });
        // 获取“开始下载”按钮对象，并设置点击事件监听器
        mBtnStartDownload = (Button) findViewById(R.id.btn_start_download);
        mBtnStartDownload.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startDownLoadAsync();
            }
        });
        // 获取“开始下载2”按钮对象，并设置点击事件监听器
        mBtnStartDownload2 = (Button) findViewById(R.id.btn_start_download2);
        mBtnStartDownload2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 创建并执行DownloadTask实例
                mDownloadTask = new DownloadTask();
                mDownloadTask.execute("");
            }
        });
        // 获取显示下载信息的文本视图对象
        mTextView = (TextView) findViewById(R.id.textView);
        // 获取进度条对象
        mProgressBar = findViewById(R.id.progressBar);
        // 获取“开始下载”按钮对象，并设置点击事件监听器
        mBtnDownloadStart = (ImageButton) findViewById(R.id.btn_download_start);
        mBtnDownloadStart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 检查下载任务是否为空，非空则开始下载
                if (mDownloadTask == null) {
                    Toast.makeText(MainActivity.this, "请先开启下载任务后点击", Toast.LENGTH_LONG).show();
                    return;
                }
                mDownloadTask.startDownload();
            }
        });
        // 获取“暂停下载”按钮对象，并设置点击事件监听器
        mBtnDownloadPause = (ImageButton) findViewById(R.id.btn_download_pause);
        mBtnDownloadPause.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 检查下载任务是否为空，非空则暂停下载
                if (mDownloadTask == null) {
                    Toast.makeText(MainActivity.this, "请先开启下载任务后点击", Toast.LENGTH_LONG).show();
                    return;
                }
                mDownloadTask.pauseDownload();
            }
        });

        // 获取“取消下载”按钮对象，并设置点击事件监听器
        mBtnDownloadCancel = (ImageButton) findViewById(R.id.btn_download_cancel);
        mBtnDownloadCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 检查下载任务是否为空，非空则取消下载
                if (mDownloadTask == null) {
                    Toast.makeText(MainActivity.this, "请先开启下载任务后点击", Toast.LENGTH_LONG).show();
                    return;
                }
                mDownloadTask.cancelDownload();
            }
        });
    }

    /**
     * 启动下载的异步任务。
     */
    private void startDownLoadAsync() {
        DownloadAsynTask mDownLoadAsyncTask = new DownloadAsynTask(this);
        mDownLoadAsyncTask.execute();
    }

    /**
     * 启动一个示例异步任务。
     */
    private void startAsync() {
        Log.d("MainActivity-MyAsynTask", "startAsyn: ");
        Log.d("MainActivity-MyAsynTask", "Thread id is:" + Thread.currentThread().getId());
        MyAsynTask myAsyncTask = new MyAsynTask();
        myAsyncTask.execute("AsyncTask test");
    }

    /**
     * 处理EventBus事件，根据不同的事件类型更新UI。
     *
     * @param event 事件对象。
     */
    @Subscribe
    /**
     * 在主线程中处理事件
     * 这个方法根据接收到的事件类型更新UI状态，以反映下载任务的各种状态
     * @param event 事件数据对象，包含事件类型和下载进度
     */
    public void onEventMainThread(EventData event) {
        // 如果事件为空，则直接返回，不进行后续操作
        if (event == null) {
            return;
        }
        // 根据事件类型更新UI
        switch (event.getiType()) {
            case 0:
                // 当下载完成时，设置文本显示下载完成和进度百分比
                mTextView.setText("下载完成:" + "100%");
                break;
            case 1:
                // 当下载失败时，设置文本显示下载失败
                mTextView.setText("下载失败:");
                break;
            case 2:
                // 当下载暂停时，设置文本显示下载暂停
                mTextView.setText("下载暂停:");
                break;
            case 3:
                // 当下载取消时，设置文本显示下载取消
                mTextView.setText("下载取消:");
                break;
            case 4:
                // 当更新下载进度时，设置文本显示当前进度百分比，并更新进度条
                mTextView.setText("下载进度:" + event.getiProgress() + "%");
                mProgressBar.setProgress(event.getiProgress());
                break;
        }
    }

    /**
     * 当Activity被销毁时调用
     * 在Activity销毁时取消在这个Activity上注册的事件监听
     * 这是为了防止内存泄漏，确保当Activity不再使用时能正确地解除事件监听
     */
    @Override
    protected void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

}
