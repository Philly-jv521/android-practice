package com.derry.study12;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;

public class MyBaseAdapter extends BaseAdapter {
    private Context mCtx;
    private ArrayList<ItemBean> mArrayList;

    public MyBaseAdapter(Context mCtx, ArrayList<ItemBean> mArrayList) {
        this.mCtx = mCtx;
        this.mArrayList = mArrayList;
    }

    @Override
    public int getCount() {
        return mArrayList.size();
    }

    @Override
    public Object getItem(int i) {
        return mArrayList.get(i);
    }

    @Override
    public long getItemId(int i) {
        return i;
    }

    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        ViewHolder viewHolder;
        if (view == null) {
            view = LayoutInflater.from(mCtx).inflate(R.layout.list_item, null);
            viewHolder = new ViewHolder(view);
            view.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) view.getTag();
        }

        ItemBean itemBean = mArrayList.get(i);
        viewHolder.mImage1.setImageResource(itemBean.getiPic());
        viewHolder.mText1.setText(itemBean.getStrName());
        viewHolder.mText2.setText(itemBean.getStrContent());
        viewHolder.mCheckBox.setOnCheckedChangeListener(null); // 防止多次触发
        viewHolder.mCheckBox.setChecked(itemBean.getbChecked());
        viewHolder.mCheckBox.setOnCheckedChangeListener((buttonView, isChecked) -> {
            itemBean.setbChecked(isChecked);
            if (isChecked) {
                String message = String.format("选择了第%d个子选项：%s\n", i + 1, itemBean.getStrName());
                Toast.makeText(mCtx, message, Toast.LENGTH_LONG).show();
            }else {
                String message = String.format("取消了第%d个子选项：%s\n", i + 1, itemBean.getStrName());
                Toast.makeText(mCtx, message, Toast.LENGTH_LONG).show();
            }
        });

        return view;
    }

    static class ViewHolder {
        ImageView mImage1;
        TextView mText1;
        TextView mText2;
        CheckBox mCheckBox;

        ViewHolder(View rootView) {
            mImage1 = rootView.findViewById(R.id.image1);
            mText1 = rootView.findViewById(R.id.text1);
            mText2 = rootView.findViewById(R.id.text2);
            mCheckBox = rootView.findViewById(R.id.checkBox);
        }
    }
}
   