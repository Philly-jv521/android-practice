package com.derry.asynctask;

import android.os.AsyncTask;

import org.greenrobot.eventbus.EventBus;

/**
 * 下载任务类，继承自AsyncTask以支持异步下载操作
 */
public class DownloadTask extends AsyncTask<String, Integer, Integer> {
    // 下载任务成功
    public static final int TYPE_SUCCESS = 0;
    // 下载任务失败
    public static final int TYPE_FAILED = 1;
    // 下载任务暂停
    public static final int TYPE_PAUSED = 2;
    // 下载任务取消
    public static final int TYPE_CANCELED = 3;
    // 下载任务数据更新
    public static final int TYPE_DATA = 4;
    //任务开始标志
    private boolean isStarted = false;
    // 任务取消标志
    private boolean isCanceled = false;
    // 任务暂停标志
    private boolean isPaused = false;
    // 上次的进度值
    private int lastProgress;
    // 当前下载百分比
    private int iPercent = 0;
    /**
     * 默认构造函数
     */
    public DownloadTask() {
    }
    /**
     * 异步执行的任务主体
     *
     * @param params 开始执行任务时的参数
     * @return 任务完成后的结果状态
     */
    @Override
    protected Integer doInBackground(String... params) {
        try {
            while (true) {
                // 如果启动标志为false，表明尚未启动，跳过当前循环迭代
                if (!isStarted) {
                    continue;
                }

                // 检查任务是否被取消
                if (isCanceled) {
                    return TYPE_CANCELED;
                } else if (isPaused) { // 检查任务是否暂停
                    continue;
                }
                // 获取当前下载进度
                int iDownLoadPercent = getDownloadProgress();
                // 发布进度更新
                publishProgress(iDownLoadPercent);
                if (iDownLoadPercent >= 100) { // 检查是否完成下载
                    break;
                }
                // 短暂休眠，模拟下载过程
                Thread.sleep(100);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return TYPE_FAILED; // 异常发生时返回失败状态
        }
        return TYPE_SUCCESS; // 下载成功
    }

    /**
     * 在每次publishProgress后调用，用于更新进度
     *
     * @param values 进度值数组
     */
    @Override
    protected void onProgressUpdate(Integer... values) {
        int progress = values[0];
        if (progress > lastProgress) { // 检查是否有进度更新
            sendEventData(TYPE_DATA, progress);
            lastProgress = progress;
        }
    }

    /**
     * 在异步任务完成后执行，用于处理任务结果
     *
     * @param status 任务完成后的状态
     */
    @Override
    protected void onPostExecute(Integer status) {
        sendEventData(status, 0);
    }
    /**
     * 开始下载任务
     */
    public void startDownload() {
        isStarted = true;//开始标志设为true
        isPaused = false; // 暂停标志置为false
        isCanceled = false; // 取消标志置为false
    }

    /**
     * 暂停下载任务
     */
    public void pauseDownload() {
        // TODO: 2025/5/31 暂停并不是关闭DownLoadTask任务
        /*isStarted = false;//开始标志设为false*/
        isPaused = true; // 暂停标志置为true
    }

    /**
     * 取消下载任务
     */
    public void cancelDownload() {
        // TODO: 2025/5/31 取消下载需要关闭任务 不能在这个设置为false，doInBackground会一直不执行
        /*isStarted = false;//开始标志设为false*/

        isCanceled = true; // 取消标志置为true
    }

    /**
     * 获取当前下载进度的模拟函数
     *
     * @return 当前模拟的下载进度百分比
     */
    private int getDownloadProgress() {
        iPercent++;
        return iPercent;
    }

    /**
     * 通过EventBus发送下载任务的事件数据
     *
     * @param iType   事件类型
     * @param iProgress 当前进度
     */
    void sendEventData(int iType, int iProgress) {
        EventData mEventData = new EventData();
        mEventData.setiType(iType);
        mEventData.setiProgress(iProgress);


        EventBus.getDefault().post(mEventData);
    }

    /**
     * 当任务因取消而终止时调用
     *
     * @param integer 任务取消时的结果，如果有
     */
    @Override
    protected void onCancelled(Integer integer) {
        super.onCancelled(integer);
    }
}
