package com.derry.study6;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private TextView tvProgress;
    private Button btn_auto;
    private Button btn_hand;
    private ProgressBar progressBar;

    private int progress = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        initView();
    }
    private void initView() {
        progressBar = (ProgressBar) findViewById(R.id.progressBar);
        tvProgress = (TextView)findViewById(R.id.textView);
        btn_auto = (Button)findViewById(R.id.btn_auto);
        btn_hand = (Button)findViewById(R.id.btn_hand);
        btn_hand.setOnClickListener (new View.OnClickListener(){
            @Override
            public void onClick(View v) {
                handCrease();
            }
        });
        btn_auto.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                autoCrease();
            }
        });
    }

    private void handCrease() {
        progress+=10;
        if(progress>100) {
            progress = 0;
        }
        progressBar.setProgress(progress);
    }
    private void autoCrease() {
        Thread thread = new Thread(new Runnable() {
            @Override
            public void run(){
                while(progress<100){
                    progress+=10;
                    progressBar.setProgress(progress);
                    tvProgress.setText("进度：" + progress + "%");
                    if(progress>100) {
                        return;
                    }
                    try {
                        Thread.sleep(200);
                        handCrease();
                    } catch (InterruptedException e){
                        e.printStackTrace();
                    }
                }
            }
        });
        thread.start();
    }
}
