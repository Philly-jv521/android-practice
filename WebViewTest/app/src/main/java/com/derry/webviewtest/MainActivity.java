package com.derry.webviewtest;

import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.EditText;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    // 声明一个WebView对象，用于显示网页内容
    private WebView mWebView;
    // 声明一个ImageView对象，用于作为加载网页的按钮
    private ImageView imageView;
    // 声明一个EditText对象，用于用户输入URL
    private EditText edtUrl;
    /**
     * 主活动的创建方法。负责初始化视图和数据。
     * @param savedInstanceState 如果存在之前的保存状态，则为该状态的Bundle对象；否则为null。
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        initView(); // 初始化视图
        initData(); // 初始化数据
    }

    /**
     * 初始化视图。负责找到布局中的WebView、ImageView和EditText，并设置ImageView的点击事件。
     */
    private void initView() {
        mWebView = (WebView) findViewById(R.id.web_view); // 找到WebView组件
        imageView=findViewById(R.id.imageView); // 找到ImageView组件
        edtUrl=findViewById(R.id.edt_url); // 找到EditText组件

        // 设置ImageView的点击事件，用于加载输入的URL
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 检查输入的URL是否为空，如果非空则加载到WebView
                if (edtUrl.getText().toString().length()>0){
                    // 如果URL没有以https://开头，则自动添加
                    if (!edtUrl.getText().toString().contains("https://")){
                        edtUrl.setText("https://" + edtUrl.getText().toString());
                    }
                    mWebView.loadUrl(edtUrl.getText().toString()); // 在WebView中加载URL
                }
            }
        });
    }

    /**
     * 初始化数据。负责设置WebView的设置，启用JavaScript，设置WebViewClient，并加载初始网页。
     */
    private void initData() {
        mWebView.getSettings().setJavaScriptEnabled(true); // 启用JavaScript支持
        mWebView.setWebViewClient(new WebViewClient()); // 设置WebView的客户端
        mWebView.loadUrl("https://www.sina.com.cn"); // 在WebView中加载初始网页
    }

}

