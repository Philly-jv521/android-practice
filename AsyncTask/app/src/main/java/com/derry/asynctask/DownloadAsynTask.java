package com.derry.asynctask;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.AsyncTask;
import android.widget.Toast;

/**
 * 异步下载任务类，继承自 AsyncTask，用于异步下载操作
 * 该类实现了下载进度的显示和下载结果的处理
 */
public class DownloadAsynTask extends AsyncTask<Void,Integer,Boolean> {
    // 上下文对象，用于显示对话框和Toast
    private Context mCtx;
    // 下载进度对话框
    private ProgressDialog mPrProgressDialog;
    // 下载进度，初始化为0
    private int iPercent=0;
    /**
     * 构造函数，初始化上下文对象
     * @param mCtx 上下文对象，用于后续的UI操作
     */
    public DownloadAsynTask(Context mCtx) {
        super();
        this.mCtx=mCtx;
    }
    /**
     * 在任务执行前调用，用于显示下载进度对话框
     */
    @Override
    protected void onPreExecute() {
        super.onPreExecute();
        // 显示下载进度对话框
        mPrProgressDialog=ProgressDialog.show(mCtx,"下载","正在下载中...",true,false,null);
    }
    /**
     * 在任务完成后调用，用于关闭进度对话框并显示下载结果
     * @param aBoolean 下载成功与否的标志，true表示成功，false表示失败
     */
    @Override
    protected void onPostExecute(Boolean aBoolean) {
        super.onPostExecute(aBoolean);
        // 隐藏进度对话框
        mPrProgressDialog.dismiss();
        // 根据下载结果显示不同的Toast消息
        if (aBoolean) {
            Toast.makeText(mCtx,"下载成功",Toast.LENGTH_LONG).show();
        } else {
            Toast.makeText(mCtx,"下载失败",Toast.LENGTH_LONG).show();
        }
    }
    /**
     * 在任务执行期间，进度更新时调用
     * @param values 进度值数组，此处只使用第一个元素表示进度百分比
     */
    @Override
    protected void onProgressUpdate(Integer... values) {
        super.onProgressUpdate(values);
        // 更新进度对话框的消息，显示当前下载进度
        mPrProgressDialog.setMessage("下载进度"+values[0]+"%");
    }
    /**
     * 在任务取消时调用，用于清理资源或进行必要的操作
     * @param aBoolean 任务取消时的返回值，此处未使用
     */
    @Override
    protected void onCancelled(Boolean aBoolean) {
        super.onCancelled(aBoolean);
    }
    /**
     * 在任务取消且不带返回值时调用，用于清理资源或进行必要的操作
     */
    @Override
    protected void onCancelled() {
        super.onCancelled();
    }
    /**
     * 在后台线程中执行的任务，处理实际的下载逻辑
     * @param voids 无实际用途，表示任务无输入参数
     * @return 布尔值，表示下载任务是否成功
     */
    @Override
    protected Boolean doInBackground(Void... voids) {
        try {
            // 循环模拟下载过程，直到下载完成
            while (true) {
                // 获取当前的下载进度
                int iDownLoadPercent = getDownloadProgress();
                // 发布进度更新
                publishProgress(iDownLoadPercent);
                // 如果下载进度达到100%，则退出循环
                if (iDownLoadPercent >= 100) {
                    break;
                }
                // 短暂休眠，模拟下载过程
                Thread.sleep(100);
            }
        } catch(Exception e) {
            // 异常处理，打印堆栈信息
            e.printStackTrace();
            // 下载失败，返回false
            return false;
        }
        // 下载成功，返回true
        return true;
    }
    /**
     * 获取当前的下载进度的私有方法
     * 此方法用于模拟下载进度，每次调用增加1%的进度，直到达到100%
     * @return 当前的下载进度百分比
     */
    private int getDownloadProgress() {
        // 增加下载进度
        iPercent++;
        // 返回当前进度
        return iPercent;
    }
}
