package com.derry.fragmentlife.fragment;

import com.derry.fragmentlife.R;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;

// TODO: 2023/8/22 使用AndroidViewModel的目的是为了使用Android系统资源
public class PartySpiritViewModel extends AndroidViewModel {
    // TODO: Implement the ViewModel
    // TODO: 2023/8/22 定义Fragment交互的数据管道：党史精神标题和内容
    private final MutableLiveData<String> mTextKey;
    private final MutableLiveData<String> mTextContent;
    // TODO: 2025/8/22 获取交互数据
    public MutableLiveData<String> getmTextKey() {
        return mTextKey;
    }
    public MutableLiveData<String> getmTextContent() {
        return mTextContent;
    }

    // TODO: 2025/8/22 设置线程的状态true为开启，false为关闭
    public void setbTreadFlag(boolean bTreadFlag) {
        this.bTreadFlag = bTreadFlag;
    }

    // TODO: 2025/8/22 初始化线程标识符
    private boolean bTreadFlag=false;
    // TODO: 2025/8/22 初始化党史精神的序号
    private int position=0;

    // TODO: 2025/8/22 初始化PartySpiritViewModel
    public PartySpiritViewModel(@NonNull Application application) {
        super(application);
        // TODO: 2025/8/22 与Fragment交互的管道数据初始化
        this.mTextKey = new MutableLiveData<>();
        this.mTextContent = new MutableLiveData<>();
        // TODO: 2025/8/22
        initData();
    }
    // TODO:初始化数据的获取流程
    private void initData() {
        // TODO: 2025/8/22 新建间隔5秒读取党史精神标题和内容的线程
        Thread thread=new Thread(new Runnable() {
            @Override
            public void run() {
                // TODO: 2025/8/22 线程标识符为true
                bTreadFlag=true;
                while (bTreadFlag){
                    // TODO: 2025/8/22 从配置文件中读取读取党史精神标题和内容的线程
                    // 修改为正确的资源名称
                    String[] strKeys = getApplication().getResources().getStringArray(R.array.PartySpiritKey2);
                    String[] strContents = getApplication().getResources().getStringArray(R.array.PartySpiritContent2);
                    // TODO: 2025/8/22 将党史精神标题和内容数据传递给 管道
                    mTextKey.postValue(strKeys[position]);
                    mTextContent.postValue(strContents[position]);
                    try {
                        Thread.sleep(5000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    // TODO: 2025/8/22 每5秒替换一次数据
                    position++;
                    if (position>=strKeys.length){
                        position=0;
                    }
                }
            }
        });
        // TODO: 2025/8/22 开启线程
        thread.start();
    }
}
