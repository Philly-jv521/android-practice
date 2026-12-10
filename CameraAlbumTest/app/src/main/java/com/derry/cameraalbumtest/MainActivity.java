package com.derry.cameraalbumtest;

import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.provider.Settings;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.FileProvider;

import java.io.File;
import java.io.IOException;

public class MainActivity extends AppCompatActivity {
    private Button mBtnTakePhoto; // 拍照按钮
    private Button mBtnChooseFromAlbum; // 选择图片按钮
    private ImageView mImgPhoto; // 图片组件
    private Uri mImageUri; // 图片的URI地址

    // 拍照回调
    ActivityResultLauncher<Intent> takePhotoActivityResultLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK) {
                    try {
                        Bitmap bitmap = BitmapFactory.decodeStream(getContentResolver().openInputStream(mImageUri));
                        mImgPhoto.setImageBitmap(bitmap);
                    } catch (Exception e) {
                        e.printStackTrace();
                        Toast.makeText(this, "加载图片失败", Toast.LENGTH_SHORT).show();
                    }
                }
            });

    // 从相册选择回调
    ActivityResultLauncher<Intent> choosePhotoActivityResultLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK) {
                    handleImageOnKitKat(result.getData());
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        initView(); // 初始化视图
        getSdPermissions(); // 获取文件管理权限
    }

    private void initView() {
        // 组件初始化
        mBtnTakePhoto = findViewById(R.id.btn_take_photo);
        mBtnChooseFromAlbum = findViewById(R.id.btn_choose_from_album);
        mImgPhoto = findViewById(R.id.img_photo);

        // 点击事件绑定
        mBtnTakePhoto.setOnClickListener(v -> takePhoto());
        mBtnChooseFromAlbum.setOnClickListener(v -> openAlbum());
    }

    // 申请存储权限
    private void getSdPermissions() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            if (!Environment.isExternalStorageManager()) {
                Intent intent = new Intent(Settings.ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION);
                intent.setData(Uri.parse("package:" + getPackageName()));
                ActivityResultLauncher<Intent> permissionLauncher = registerForActivityResult(
                        new ActivityResultContracts.StartActivityForResult(),
                        result -> {
                            if (Environment.isExternalStorageManager()) {
                                Toast.makeText(this, "权限已授予", Toast.LENGTH_SHORT).show();
                            } else {
                                Toast.makeText(this, "权限未授予", Toast.LENGTH_SHORT).show();
                            }
                        });
                permissionLauncher.launch(intent);
            }
        }
    }

    // 打开相册
    private void openAlbum() {
        Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
        intent.setType("image/*");
        choosePhotoActivityResultLauncher.launch(intent);
    }

    // 拍照功能
    private void takePhoto() {
        File mOutputImage = new File(getExternalCacheDir(), "kunkun.png");
        try {
            if (mOutputImage.exists()) mOutputImage.delete();
            mOutputImage.createNewFile();
        } catch (IOException e) {
            e.printStackTrace();
        }

        if (Build.VERSION.SDK_INT < 24) {
            mImageUri = Uri.fromFile(mOutputImage);
        } else {
            mImageUri = FileProvider.getUriForFile(this,
                    "com.derry.cameraalbumtest.fileprovider", mOutputImage);
        }

        Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        intent.putExtra(MediaStore.EXTRA_OUTPUT, mImageUri);
        takePhotoActivityResultLauncher.launch(intent);
    }

    // 处理相册返回的图片数据
    private void handleImageOnKitKat(Intent data) {
        Uri uri = data.getData();
        String imagePath = null;

        if ("content".equalsIgnoreCase(uri.getScheme())) {
            imagePath = getImagePath(uri, null);
        } else if ("file".equalsIgnoreCase(uri.getScheme())) {
            imagePath = uri.getPath();
        }

        displayImage(imagePath);
    }

    // 获取图片路径
    private String getImagePath(Uri uri, String selection) {
        String path = null;
        Cursor cursor = getContentResolver().query(uri, null, selection, null, null);
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                int index = cursor.getColumnIndex(MediaStore.MediaColumns.DISPLAY_NAME);
                if (index > -1) {
                    path = cursor.getString(index);
                }
            }
            cursor.close();
        }
        return path;
    }

    // 显示图片
    private void displayImage(String imagePath) {
        if (imagePath != null) {
            Bitmap bitmap = BitmapFactory.decodeFile(imagePath);
            if (bitmap != null) {
                mImgPhoto.setImageBitmap(bitmap);
            } else {
                Toast.makeText(this, "无法解析图片", Toast.LENGTH_SHORT).show();
            }
        } else {
            Toast.makeText(this, "获取图片失败", Toast.LENGTH_SHORT).show();
        }
    }
}
