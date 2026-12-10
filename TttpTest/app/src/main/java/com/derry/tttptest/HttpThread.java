package com.derry.tttptest;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class HttpThread extends Thread {
    // TODO: 2023/8/3 http访问回调接口
    private HttpListener mHttpListener;
    // TODO: 2023/8/3 http访问网络地址
    private String strUrl;
    // TODO: 2023/8/3 构造函数
    public HttpThread(String strUrl,HttpListener mHttpListener)
    {
        this.strUrl=strUrl;
        this.mHttpListener=mHttpListener;
    }
    // TODO: 2023/8/3  线程运行函数
    @Override
    public void run() {
        super.run();
        // TODO: 2023/8/3 定义http连接对象
        HttpURLConnection mHttpURLConnection = null;
        // TODO: 2023/8/3 线程缓存区
        BufferedReader mBufferedReader = null;
        // TODO: 2023/8/3 定义文件输入流
        InputStream in=null;
        try {
            // TODO: 2023/8/3 初始化URL对象
            URL mUrl = new URL(strUrl);
            // TODO: 2023/8/3 通过url对象建立http连接
            mHttpURLConnection = (HttpURLConnection) mUrl.openConnection();
            // TODO: 2023/8/3设置超时时间
            mHttpURLConnection.setConnectTimeout(5000);
            // TODO: 2023/8/3 指定请求方式为GET方式
            mHttpURLConnection.setRequestMethod("GET");
            // TODO: 2023/8/3 指定请求超时时间
            mHttpURLConnection.setReadTimeout(5000);
            // TODO: 2023/8/3 通过url连接获取文件输入流
            in= mHttpURLConnection.getInputStream();
            // TODO: 2023/8/3 文件输入流读入缓存区
            mBufferedReader = new BufferedReader(new InputStreamReader(in));
            // TODO: 2023/8/3 新建字符串处理对象 和数据流
            StringBuilder response = new StringBuilder();
            String line;
            // TODO: 2023/8/3 从 缓存区逐行读取字符串，并依次将字符串添加到字符串处理对象中
            while ((line = mBufferedReader.readLine()) != null) {
                response.append(line);
            }
            // TODO: 2023/8/3 网络数据读取完成后使用 http访问成功回调接口处理数据
            mHttpListener.onSuccess(response.toString());
        } catch (Exception e) {
            // TODO: 2023/8/3 异常情况下打印堆栈信息 使用 http访问失败回调接口处理数据
            e.printStackTrace();
            mHttpListener.onFailed(e.toString());
        }finally {
            // TODO: 2023/8/3 缓存区不为空 关闭缓冲区，输入流和http连接对象
            if (mBufferedReader!=null)
            {
                try {
                    mBufferedReader.close();
                    in.close();
                }catch (IOException e)
                {
                    e.printStackTrace();
                }
                if(mHttpURLConnection!=null)
                {
                    mHttpURLConnection.disconnect();
                }
            }
        }
    }
}

