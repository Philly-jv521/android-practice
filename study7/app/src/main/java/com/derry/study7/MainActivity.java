package com.derry.study7;

import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.Switch;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private CheckBox mCbself;

    private CheckBox mCbSavePwd;

    private Switch mSwself;

    private Switch mSwSavePwd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        initView();
        initSwitch();
    }
    private void initView() {
        mCbself = findViewById(R.id.cb_self);
        mCbSavePwd = findViewById(R.id.cb_save_pwd);
        mCbSavePwd.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(){
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    Toast.makeText(MainActivity.this, "保存密码", Toast.LENGTH_LONG).show();
                } else {
                    Toast.makeText(MainActivity.this, "不保存密码", Toast.LENGTH_LONG).show();
                }
            }
        });
        mCbself.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(){
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    Toast.makeText(MainActivity.this, "自定义组件被选中", Toast.LENGTH_LONG).show();
                } else {
                    Toast.makeText(MainActivity.this, "自定义组件未被选中", Toast.LENGTH_LONG).show();
                }
            }
        });
    }
    private void initSwitch() {
        mSwself = findViewById(R.id.sw_self);
        mSwSavePwd = findViewById(R.id.sw_save_pwd);
        mSwSavePwd.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    Toast.makeText(MainActivity.this, "启用保存密码模式", Toast.LENGTH_LONG).show();
                } else {
                    Toast.makeText(MainActivity.this, "取消保存密码模式", Toast.LENGTH_LONG).show();
                }
            }
        });
        mSwself.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    Toast.makeText(MainActivity.this, "启动自定义开关模式", Toast.LENGTH_LONG).show();
                } else {
                    Toast.makeText(MainActivity.this, "取消自定义开关模式", Toast.LENGTH_LONG).show();
                }
            }
        });
    }
}