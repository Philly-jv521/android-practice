package com.derry.study15;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private int[] iPic = {R.drawable.door, R.drawable.lib, R.drawable.science, R.drawable.rest,
            R.drawable.lake, R.drawable.medium, R.drawable.night};
    private String[] strName = {"大门", "图书馆", "科技馆", "宿舍楼", "天鹅湖", "体育场", "夜景"};
    private String[] strContent = {"美丽大运村", "美丽图书馆", "美丽科技馆", "美丽宿舍楼",
            "美丽天鹅湖", "美丽体育场", "美丽夜景"};
    private RecyclerView recyclerView;
    private ArrayList<ItemBean> mArrayList;
    private static final int ITEM_TYPE_SCHOOLE = 1;
    private static final int ITEM_TYPE_PARTY = 2;
    private int iNum = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        initView();
        initData();
    }

    protected void initView() {
        recyclerView = findViewById(R.id.rv);
    }

    private void initData() {
        mArrayList = new ArrayList<>();
        for (int i = 0; i < iPic.length; i++) {
            ItemBean itemBean = new ItemBean();
            itemBean.setiPic(iPic[i]);
            itemBean.setStrName(strName[i]);
            itemBean.setStrContent(strContent[i]);
            itemBean.setbChecked(true);
            mArrayList.add(itemBean);
        }

        RecyclerView.Adapter<ReViewHolder> adapter = new RecyclerView.Adapter<ReViewHolder>() {
            @NonNull
            @Override
            public ReViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
                View itemView = null;
                switch (viewType) {
                    case ITEM_TYPE_SCHOOLE:
                        itemView = LayoutInflater.from(MainActivity.this).inflate(R.layout.item_school, parent, false);
                        break;
                    case ITEM_TYPE_PARTY:
                        itemView = LayoutInflater.from(MainActivity.this).inflate(R.layout.item_choose, parent, false);
                        break;
                    default:
                        throw new IllegalArgumentException("Invalid view type");
                }
                return new ReViewHolder(itemView);
            }

            @Override
            public void onBindViewHolder(@NonNull ReViewHolder holder, int position) {
                if (position < mArrayList.size()) {
                    ItemBean itemBean = mArrayList.get(position);
                    ImageView imageHead = holder.itemView.findViewById(R.id.img_head);
                    TextView tvName = holder.itemView.findViewById(R.id.tv_name);
                    TextView tvContent = holder.itemView.findViewById(R.id.tv_content);
                    CheckBox checkBox = holder.itemView.findViewById(R.id.checkBox);

                    holder.itemView.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            String msg = "选择了解" + (holder.getAdapterPosition() + 1) + "个子选项";
                            Toast.makeText(MainActivity.this, msg, Toast.LENGTH_SHORT).show();
                        }
                    });

                    imageHead.setImageResource(itemBean.getiPic());
                    tvName.setText(itemBean.getStrName());
                    tvContent.setText(itemBean.getStrContent());

                    checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                        @Override
                        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                            if (isChecked) {
                                iNum++;
                            } else {
                                iNum--;
                            }
                            notifyDataSetChanged(); // 刷新整个列表
                        }
                    });
                } else {
                    TextView tvNumber = holder.itemView.findViewById(R.id.tv_number);
                    tvNumber.setText("选择的数量为：" + iNum);
                }
            }

            @Override
            public int getItemViewType(int position) {
                if (position < mArrayList.size()) {
                    return ITEM_TYPE_SCHOOLE;
                } else {
                    return ITEM_TYPE_PARTY;
                }
            }

            @Override
            public int getItemCount() {
                return mArrayList.size() + 1; // 加1以显示选择数量的视图
            }
        };

        recyclerView.setLayoutManager(new LinearLayoutManager(MainActivity.this));
        recyclerView.setAdapter(adapter);
    }

    private static class ReViewHolder extends RecyclerView.ViewHolder {
        public ReViewHolder(View itemView) {
            super(itemView);
        }
    }
}
