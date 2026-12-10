package com.derry.study10;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.RadioGroup;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private RadioGroup mRgImageType;
    private ImageView mImg;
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
        mRgImageType = findViewById(R.id.rg_image_type);
        mImg = findViewById(R.id.img);
        mImg.setImageResource(R.drawable.robot);
        mRgImageType.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                if (checkedId == R.id.rb_matrix){
                    mImg.setImageResource(ImageView.ScaleType.MATRIX);
                }
                if (checkedId == R.id.rb_fit_center){
                    mImg.setImageResource(ImageView.ScaleType.FIT_CENTER);
                }
                if (checkedId == R.id.rb_fit_end){
                    mImg.setImageResource(ImageView.ScaleType.FIT_END);
                }
                if (checkedId == R.id.rb_fit_start){
                    mImg.setImageResource(ImageView.ScaleType.FIT_START);
                }
                if (checkedId == R.id.rb_fit_xy){
                    mImg.setImageResource(ImageView.ScaleType.FIT_XY);
                }
                if (checkedId == R.id.rb_center){
                    mImg.setImageResource(ImageView.ScaleType.CENTER);
                }
                if (checkedId == R.id.rb_center_crop){
                    mImg.setImageResource(ImageView.ScaleType.CENTER_CROP);
                }
                if (checkedId == R.id.rb_center_inside){
                    mImg.setImageResource(ImageView.ScaleType.CENTER_INSIDE);
                }
            }
        });
    }
}