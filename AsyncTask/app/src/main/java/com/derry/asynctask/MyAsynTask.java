package com.derry.asynctask;

import android.os.AsyncTask;
import android.util.Log;

/**
 * 自定义的异步任务类，继承自Android的AsyncTask类
 * 该类用于在后台执行耗时操作，并在UI线程中更新进度
 */
public class MyAsynTask extends AsyncTask<String,Integer,String> {
    // 定义日志标签，用于标识日志消息的来源
    private String strTAG="MyAsyncTask";
    /**
     * 在后台任务执行前调用
     * 通常用于在UI线程中做一些执行前的准备工作
     */
    @Override
    protected void onPreExecute() {
        // 在UI线程中输出onPreExecute被调用的日志
        Log.i(strTAG, "onPreExecute");
        // 输出当前线程的ID
        Log.d(strTAG, "Thread id is:" + Thread.currentThread().getId());
    }
    /**
     * 在后台线程中执行耗时操作
     *
     * @param strings 从execute方法传入的参数数组
     * @return 返回给onPostExecute方法的结果
     */
    @Override
    protected String doInBackground(String... strings) {
        // 输出后台线程中执行的操作及传入的参数
        Log.i(strTAG, "doInBackground in:" + strings[0]);
        // 提交进度到UI线程，触发onProgressUpdate方法的调用
        publishProgress(1);

        // 输出后台线程中操作完成的日志
        Log.i(strTAG, "doInBackground out");
        // 输出当前线程的ID
        Log.d(strTAG, "Thread id is:" + Thread.currentThread().getId());
        // 返回操作结果，将被传递给onPostExecute方法
        return "over";
    }
    /**
     * 当后台任务被取消时调用
     */
    protected void onCancelled() {
        // 输出任务被取消的日志
        Log.i(strTAG, "onCancelled");
    }
    /**
     * 在后台任务执行完毕后，在UI线程中调用
     *
     * @param args3 从doInBackground方法返回的结果
     */
    protected void onPostExecute(String args3) {
        // 输出任务执行完毕后的日志及结果
        Log.i(strTAG, "onPostExecute:" + args3);
        // 输出当前线程的ID
        Log.d(strTAG, "Thread id is:" + Thread.currentThread().getId());
    }
    /**
     * 在后台任务执行期间，进度更新时在UI线程中调用
     *
     * @param args2 从publishProgress方法传入的进度值
     */
    @Override
    protected void onProgressUpdate(Integer... args2) {
        // 输出进度更新的日志及进度值
        Log.i(strTAG, "onProgressUpdate:" + args2[0]);
        // 输出当前线程的ID
        Log.d(strTAG, "Thread id is:" + Thread.currentThread().getId());
    }
}
