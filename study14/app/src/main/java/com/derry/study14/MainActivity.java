package com.derry.study14;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.derry.study14.ItemBean;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MainActivity extends AppCompatActivity {
    private int[] iPic = {R.drawable.door,R.drawable.lib,R.drawable.science,R.drawable.rest,
            R.drawable.lake,R.drawable.medium,R.drawable.night};
    private String[] strName = {"大门","图书馆","科学馆","宿舍楼","天鹅湖","体育场","夜景"};
    private String[] strContent = {"美丽大运村","美丽图书馆","美丽科技馆","美丽宿舍楼","美丽天鹅湖",
            "美丽体育场","美丽夜景"};
    private ListView mListview;
    private ArrayList<ItemBean> mArrayList;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        initView();
        initData();
    }
    private void initData(){
        mArrayList = new ArrayList<>();
        for (int i=0;i<iPic.length;i++){
            ItemBean mItemBean = new ItemBean();
            mItemBean.setiPic(iPic[i]);
            mItemBean.setStrName(strName[i]);
            mItemBean.setStrContent(strContent[i]);
            mItemBean.setbChecked(true);
            mArrayList.add(mItemBean);
        }
        ChatActivity chatActivity = new ChatActivity(this,mArrayList);
        mListview.setAdapter(chatActivity);
    }
    private void initView(){
        mListview = (ListView) findViewById(R.id.ListView);
        mListview.setOnItemClickListener(new AdapterView.OnItemClickListener(){
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                if(mArrayList.get(position).getbChecked()) {
                    Toast.makeText(MainActivity.this,"CheckBox被选中", Toast.LENGTH_LONG).show();
                }
                Toast.makeText(MainActivity.this, "选择了解" + (position + 1) + "个子选项", Toast.LENGTH_LONG).show();
            }
        });
    }
}