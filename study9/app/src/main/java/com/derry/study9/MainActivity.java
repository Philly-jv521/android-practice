package com.derry.study9;

import android.os.Bundle;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private RadioGroup mRadioGroup1;
    private RadioGroup mRadioGroup2;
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
    }
    private void initView() {
        mRadioGroup1 = (RadioGroup) findViewById(R.id.radioGroup1);
        mRadioGroup1.check(R.id.rb_master);
        mRadioGroup2 = (RadioGroup) findViewById(R.id.radioGroup2);
        mRadioGroup2.check(R.id.rb_girl);
        mRadioGroup1.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                RadioButton mRadioButton = (RadioButton) findViewById(checkedId);
                String strMsg = "选择的学历为：" + mRadioButton.getText().toString();
                Toast.makeText(MainActivity.this,strMsg, Toast.LENGTH_SHORT).show();
            }
        });
        mRadioGroup2.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                RadioButton mRadioButton = (RadioButton) findViewById(group.getCheckedRadioButtonId());
                String strMsg = "选择的学历为：" + mRadioButton.getText().toString();
                Toast.makeText(MainActivity.this,strMsg, Toast.LENGTH_SHORT).show();
            }
        });
    }
}