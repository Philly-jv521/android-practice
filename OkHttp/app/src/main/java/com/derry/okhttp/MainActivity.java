package com.derry.okhttp;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.io.IOException;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class MainActivity extends AppCompatActivity {
    // TODO: 2023/8/3 组件定义
    private TextView mTextView;
    private EditText mEditIpadress;
    private Button mBtnHttp;
    private TextView tvContent;
    // TODO: 2023/8/3 定义 okhttp3的访问回调接口函数对象
    private okhttp3.Callback mokhttp3CallBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        initView();//视图初始化
        initData();//数据初始化
    }
    // TODO: 2023/8/3 组件初始化
    private void initView() {
        // TODO: 2023/8/3 组件初始化
        mTextView = (TextView) findViewById(R.id.textview);
        mEditIpadress = (EditText) findViewById(R.id.edit_ipadress);
        mBtnHttp = (Button) findViewById(R.id.btn_http);
        tvContent = (TextView) findViewById(R.id.tv_result);
        // TODO: 2023/8/3 okHttp访问响应函数
        mBtnHttp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                submit();
            }
        });
    }

    // TODO: 2023/8/3  //数据初始化
    private void initData() {
        // TODO: 2022/7/26 okhttp3的访问回调接口函数对象初始化
        mokhttp3CallBack = new okhttp3.Callback() {
            // TODO: 2023/8/3 网络请求失败接口函数
            @Override
            public void onFailure(okhttp3.Call call, IOException e) {
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        tvContent.setText(e.toString());
                    }
                });
            }
            // TODO: 2023/8/3 网络请求成功接口函数
            @Override
            public void onResponse(okhttp3.Call call, Response response) throws IOException {
                runOnUiThread(new Runnable() {
                    String data=response.body().string();
                    @Override
                    public void run() {
                        tvContent.setText(data);
                    }
                });
            }
        };
    }

    private void submit() {
        // validate
        String ipadress = mEditIpadress.getText().toString().trim();
        if (TextUtils.isEmpty(ipadress)) {
            Toast.makeText(this, "192.168.1.2", Toast.LENGTH_SHORT).show();
            return;
        }
        tvContent.setText("");
        // TODO: 2023/8/3 创建 OkHttpClient客户端对象
        OkHttpClient okHttpClient = new OkHttpClient();
        // TODO: 2023/8/3 创建 Request请求对象
        Request request = new Request.Builder().url(ipadress).build();
        // TODO: 2023/8/3 通过 okHttpClient建立http访问连接，访问后数据提交给okhttp3的访问回调接口函数
        okHttpClient.newCall(request).enqueue(mokhttp3CallBack);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        //网络每3s刷新,Activity退出时bNetFlag设置false退出
        /*bNetFlag=false;*/
    }
}

