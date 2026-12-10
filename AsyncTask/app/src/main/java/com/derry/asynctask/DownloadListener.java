package com.derry.asynctask;

public interface DownloadListener {
    /**
     * 当下载进度更新时调用
     * @param progress 当前下载进度的百分比，范围为0-100
     */
    void onProgress(int progress);
    /**
     * 当下载成功完成时调用
     */
    void onSuccess();
    /**
     * 当下载失败时调用
     */
    void onFailed();
    /**
     * 当下载被暂停时调用
     */
    void onPaused();
    /**
     * 当下载被取消时调用
     */
    void onCanceled();
}
