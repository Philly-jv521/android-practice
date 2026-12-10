package com.derry.tttptest;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    // TextView组件，用于显示信息
    private TextView mTextview;
    // EditText组件，用于输入网页地址
    private EditText mEditIpadress;
    // Button组件，用于触发访问网页地址的操作
    private Button mBtnHttp;
    // TextView组件，用于显示访问网页地址后的具体内容
    private TextView mTextviewContent;
    // HttpListener接口对象，用于处理HTTP请求的回调
    private HttpListener mHttpListener;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        initView();//初始化视图
        initData();//初始化数据
    }

    private void initView() {
        // TODO: 2023/8/3 组件初始化
        // 通过其ID获取文本视图组件，用于显示文本。
        mTextview = (TextView) findViewById(R.id.textview);
        // 通过其ID获取编辑文本组件，用于用户输入IP地址。
        mEditIpadress = (EditText) findViewById(R.id.edit_ipadress);
        // 通过其ID获取按钮组件，用于触发HTTP请求。
        mBtnHttp = (Button) findViewById(R.id.btn_http);
        // 通过其ID获取文本视图组件，用于显示内容。
        mTextviewContent = (TextView) findViewById(R.id.textview_content);
        // 设置按钮的点击事件监听器，当按钮被点击时，调用submit方法。
        mBtnHttp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                submit();
            }
        });
    }
    // TODO: 2023/8/3 初始化数据
    private void initData() {
        // TODO: 2023/8/3  http回调函数初始化

        mHttpListener = new HttpListener() {
            // TODO: 2023/8/3 实现 onSuccess接口函数
            @Override
            public void onSuccess(final String strResponse) {
                // TODO: 2023/8/3 http网络访问成功后将数据显示
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        mTextviewContent.setText(strResponse);
                    }
                });
            }

            // TODO: 2023/8/3 实现 onFailed接口函数
            @Override
            public void onFailed(final String strResponse) {
                // TODO: 2023/8/3 http网络访问失败后将数据显示
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        mTextviewContent.setText(strResponse);
                    }
                });
            }
        };
    }


    private void submit() {
        // TODO: 2022/7/25 输入的ip地址前面添加https:// 例如 https://www.sohu.com 可以返回html文本
        String ipadress = mEditIpadress.getText().toString().trim();
        if (TextUtils.isEmpty(ipadress)) {
            Toast.makeText(this, "ip地址不能为空", Toast.LENGTH_SHORT).show();
            return;
        }
        mTextviewContent.setText("");
        // TODO: 2023/8/3 新建http访问线程对象
        HttpThread mHttpThread = new HttpThread(ipadress, mHttpListener);
        // TODO: 2023/8/3 http访问开始
        mHttpThread.start();
    }
}

