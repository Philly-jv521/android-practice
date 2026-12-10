package com.derry.contacts;

import android.Manifest;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.provider.ContactsContract;
import android.provider.Settings;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

/**
 * 主活动类，用于操作联系人
 */
public class MainActivity extends AppCompatActivity {
    private RecyclerView recyclerView; // RecyclerView组件
    private RecyclerView.Adapter adapter; // RecyclerView的适配器
    private ArrayList<String> arrayListContacts; // 存储联系人信息的列表
    private Button mBtnReadContact; // 读取联系人按钮
    private Button mBtnWriteContact; // 写入联系人按钮
    private Button mBtnDelContact; // 删除联系人按钮
    private Button mBtnChangeContact; // 修改联系人按钮

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        initView(); // 初始化视图
        initData(); // 初始化数据
        read(); // 读取通讯录
    }

    /**
     * 读取联系人操作
     */
    private void read() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_CONTACTS) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.READ_CONTACTS}, 1);
        } else {
            readContacts();
        }
    }

    /**
     * 处理权限申请结果
     */
    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        switch (requestCode) {
            case 1:
                if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                    readContacts();
                } else {
                    Toast.makeText(this, "You denied the permission", Toast.LENGTH_SHORT).show();
                }
                break;
            case 2:
                if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                    writeContacts();
                } else {
                    Toast.makeText(this, "You denied the permission", Toast.LENGTH_SHORT).show();
                    // 用户拒绝权限，提示用户并引导去应用设置页面
                    Toast.makeText(this, "You denied the permission", Toast.LENGTH_SHORT).show();
                    Intent intent=new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
                    Uri uri = Uri.fromParts("package", getPackageName(), null);
                    intent.setData(uri);

                }
                break;
            default:
        }
    }

    /**
     * 初始化联系人列表数据和RecyclerView适配器
     */
    /**
     * 初始化数据数组和适配器
     *
     * 本函数负责创建一个空的ArrayList来存储联系人信息，并初始化一个RecyclerView适配器
     * 用于后续填充和显示联系人信息
     */
    private void initData() {
        // 创建一个空的ArrayList来存储联系人信息
        arrayListContacts = new ArrayList<>();
        // 初始化RecyclerView的适配器
        adapter = new RecyclerView.Adapter() {
            /**当需要在一个父视图中创建一个新的ViewHolder时调用*
             * @param parent 父视图
             * @param viewType 视图类型
             * @return 返回一个新的ViewHolder             */
            @NonNull
            @Override
            public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
                // 从布局文件中inflate列表项视图，并将其包装在ViewHolder中返回
                View view = LayoutInflater.from(MainActivity.this).inflate(R.layout.recycler_view_item, parent, false);
                return new RecyclerView.ViewHolder(view) {};
            }
            /**将数据项绑定到指定的ViewHolder上
             * @param holder ViewHolder，用于显示数据项的视图
             * @param position 位置，数据集中项目在RecyclerView中的位置 */
            @Override
            public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
                // 获取当前位置对应的联系人信息，并设置到对应的TextView上
                String strContact = arrayListContacts.get(position);
                TextView tvContact = holder.itemView.findViewById(R.id.tv_contact);
                tvContact.setText(strContact);
            }
            /*** 返回数据集中的项目数量@return 数据集中的项目数量*/
            @Override
            public int getItemCount() {
                // 返回当前存储的联系人信息数量
                return arrayListContacts.size();
            }
        };
        // 设置RecyclerView的布局管理器为线性布局，垂直方向
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        // 添加一个DividerItemDecoration来为RecyclerView的列表项之间添加分割线
        recyclerView.addItemDecoration(new DividerItemDecoration(this, DividerItemDecoration.VERTICAL));
        // 设置RecyclerView的适配器
        recyclerView.setAdapter(adapter);
    }


    /**
     * 初始化视图组件
     */
    private void initView() {
        // 找到并初始化回收视图组件
        recyclerView = findViewById(R.id.rv);
        // 找到并初始化读取联系人按钮，以及它的点击监听器
        mBtnReadContact = findViewById(R.id.btn_read_contact);
        mBtnReadContact.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 当读取联系人按钮被点击时，调用读取方法
                read();
            }
        });
        // 找到并初始化写入联系人按钮，以及它的点击监听器
        mBtnWriteContact = findViewById(R.id.btn_write_contact);
        mBtnWriteContact.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 当写入联系人按钮被点击时，调用写入方法
                write();
            }
        });
        // 找到并初始化删除联系人按钮，以及它的点击监听器
        mBtnDelContact = findViewById(R.id.btn_del_contact);
        mBtnDelContact.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 当删除联系人按钮被点击时，调用删除方法
                deleteContact();
            }
        });
        // 找到并初始化修改联系人按钮，以及它的点击监听器
        mBtnChangeContact = findViewById(R.id.btn_change_contact);
        mBtnChangeContact.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 当修改联系人按钮被点击时，调用修改方法
                changeContact();
            }
        });
    }
    /**
     * 读取通讯录数据
     */
    /**
     * 从通讯录中读取联系人信息
     * 此方法通过查询系统提供的通讯录内容URI，获取所有存储在通讯录中的联系人及其电话号码
     * 使用了ContentResolver来执行查询操作，并通过Cursor对象遍历查询结果
     */
    private void readContacts() {
        Cursor cursor = null;
        try {
            // 获取ContentResolver对象，用于访问内容提供者
            ContentResolver mCR = getContentResolver();
            // 查询通讯录中的电话联系人数据
            cursor = mCR.query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, null, null, null, null);
            if (cursor != null) {
                // 清除现有的联系人列表数据，准备展示新的查询结果
                arrayListContacts.clear();
                // 遍历查询结果中的每一个联系人
                while (cursor.moveToNext()) {
                    // 获取当前联系人的显示名称索引
                    int displayIndex = cursor.getColumnIndex(ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME);
                    // 通过索引获取显示名称
                    String displayName = cursor.getString(displayIndex);
                    // 获取当前联系人的电话号码索引
                    int numberIndex = cursor.getColumnIndex(ContactsContract.CommonDataKinds.Phone.NUMBER);
                    // 通过索引获取电话号码
                    String number = cursor.getString(numberIndex);
                    // 将联系人名称和电话号码组合后添加到列表中
                    arrayListContacts.add(displayName + "\n" + number);
                }
                // 通知适配器数据已更改，需更新UI显示
                adapter.notifyDataSetChanged();
            }
        } catch (Exception e) {
            // 处理可能发生的异常，例如查询过程中出现问题
            e.printStackTrace();
        } finally {
            // 确保在完成后关闭Cursor，避免内存泄漏
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    /**
     * 写入联系人功能的封装方法
     * 此方法首先检查应用程序是否拥有写入联系人的权限
     * 如果没有该权限，则向用户请求权限
     * 如果已有该权限，则直接调用writeContacts方法写入联系人
     */
    private void write() {
        // 检查是否拥有写入联系人的权限
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.WRITE_CONTACTS) != PackageManager.PERMISSION_GRANTED) {
            // 如果没有该权限，则请求权限
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.WRITE_CONTACTS}, 2);
        } else {
            // 如果已有权限，则直接写入联系人
            writeContacts();
        }
    }

    /**
     * 写入通讯录数据
     */
    /**
     * 写入联系人信息
     * 此方法尝试向系统联系人中添加一个新的联系人记录，包括姓名、电话号码和电子邮件
     * 如果相同的电话号码已存在，则提示用户；否则，创建新的联系人记录
     */
    private void writeContacts() {
        // 设置联系人姓名和电话号码
        String name = "test";
        String number = "22222222";

        // 检查是否已存在相同电话号码的联系人
        Uri uri = Uri.parse("content://com.android.contacts/data/phones/" + "filter/" + number);
        ContentResolver resolver = getContentResolver();
        Cursor cursor = resolver.query(uri, new String[]{ContactsContract.Data.DISPLAY_NAME}, null, null, null);
        if (cursor == null) return;
        if (cursor.moveToFirst()) {
            // 如果存在相同电话号码，记录日志并提示用户
            Log.i("nn", "name=" + cursor.getString(0));
            Toast.makeText(this, "存在相同号码", Toast.LENGTH_SHORT).show();
        } else {
            // 如果不存在相同电话号码，开始插入新的联系人记录

            // 首先插入联系人基本信息
            uri = Uri.parse("content://com.android.contacts/raw_contacts");
            ContentValues values = new ContentValues();
            long contact_id = ContentUris.parseId(resolver.insert(uri, values));

            // 插入联系人姓名
            uri = Uri.parse("content://com.android.contacts/data");
            values.put("raw_contact_id", contact_id);
            values.put(ContactsContract.Data.MIMETYPE, "vnd.android.cursor.item/name");
            values.put("data2", name);
            resolver.insert(uri, values);
            values.clear();

            // 插入联系人电话号码
            values.put("raw_contact_id", contact_id);
            values.put(ContactsContract.Data.MIMETYPE, "vnd.android.cursor.item/phone_v2");
            values.put("data1", number);
            resolver.insert(uri, values);
            values.clear();

            // 插入联系人电子邮件
            values.put("raw_contact_id", contact_id);
            values.put(ContactsContract.Data.MIMETYPE, "vnd.android.cursor.item/email_v2");
            values.put("data1", "xxxx@qq.com");
            resolver.insert(uri, values);
            values.clear();

            // 插入联系人职位和公司信息
            values.put("raw_contact_id", contact_id);
            values.put(ContactsContract.Data.MIMETYPE, "vnd.android.cursor.item/organization");
            values.put("data4", "产品经理");
            values.put("data1", "腾讯科技");
            resolver.insert(uri, values);
            values.clear();

            // 提示用户插入成功
            Toast.makeText(this, "插入号码成功", Toast.LENGTH_SHORT).show();
        }
        cursor.close();
        read();
    }

    /**
     * 删除联系人
     */
    /**
     * 删除指定名称的联系人
     * 此方法通过查询联系人数据库，找到指定名称的联系人并删除
     */
    private void deleteContact() {
        // 指定要删除的联系人名称
        String name = "test";
        // 定义联系人原始联系人内容URI
        Uri uri = Uri.parse("content://com.android.contacts/raw_contacts");
        // 获取内容解析者，用于操作内容提供者
        ContentResolver resolver = getContentResolver();
        // 查询指定名称的联系人数据_ID，为之后的删除操作做准备
        Cursor cursor = resolver.query(uri, new String[]{ContactsContract.Data._ID}, "display_name=?", new String[]{name}, null);
        // 如果查询操作失败，直接返回
        if (cursor == null) return;
        // 如果找到匹配的联系人
        if (cursor.moveToFirst()) {
            // 获取联系人数据_ID的索引位置
            int index = cursor.getColumnIndex(ContactsContract.Data._ID);
            // 读取联系人数据_ID
            int id = cursor.getInt(index);
            // 删除指定名称的联系人
            resolver.delete(uri, "display_name=?", new String[]{name});
            // 切换到联系人数据URI，以便删除具体联系人数据
            uri = Uri.parse("content://com.android.contacts/data");
            // 根据原始联系人_ID删除所有相关数据
            resolver.delete(uri, "raw_contact_id=?", new String[]{id + ""});
            // 显示删除成功的提示信息
            Toast.makeText(this, "删除号码成功", Toast.LENGTH_SHORT).show();
        } else {
            // 显示未找到指定联系人的提示信息
            Toast.makeText(this, "没有找到号码", Toast.LENGTH_SHORT).show();
        }
        // 关闭游标，释放资源
        cursor.close();
        // 调用read方法，可能是为了刷新界面显示
        read();
    }

    /**
     * 修改联系人
     */
    /**
     * 更改联系人电话号码
     * 此方法用于在联系人数据库中查找指定联系人，并更改其电话号码
     */
    private void changeContact() {
        // 要更改的联系人姓名
        String name = "test";
        // 新的电话号码
        String newPhone = "18600000001";
        // 构建联系人内容提供者的URI
        Uri uri = Uri.parse("content://com.android.contacts/raw_contacts");
        // 获取内容解析者
        ContentResolver resolver = getContentResolver();
        // 查询指定姓名的联系人
        Cursor cursor = resolver.query(uri, new String[]{ContactsContract.Data._ID}, "display_name=?", new String[]{name}, null);

        // 如果查询返回为空，则直接返回
        if (cursor == null) return;

        // 如果找到匹配的联系人
        if (cursor.moveToFirst()) {
            // 获取联系人ID的索引
            int index = cursor.getColumnIndex(ContactsContract.Data._ID);
            // 获取联系人ID
            int id = cursor.getInt(index);
            // 创建要更改的内容对象
            ContentValues values = new ContentValues();
            // 设置新的电话号码
            values.put("data1", newPhone);
            // 构建数据内容提供者的URI
            uri = Uri.parse("content://com.android.contacts/data");
            // 更新联系人的电话号码
            resolver.update(uri, values, "mimetype=? and raw_contact_id=?", new String[]{"vnd.android.cursor.item/phone_v2", id + ""});
            // 显示更改成功的提示
            Toast.makeText(this, "更改联系人号码成功", Toast.LENGTH_SHORT).show();
        } else {
            // 如果没有找到指定的联系人，显示提示
            Toast.makeText(this, "没有找到号码", Toast.LENGTH_SHORT).show();
        }
        // 关闭游标
        cursor.close();
        // 读取联系人数据
        read();
    }

}


