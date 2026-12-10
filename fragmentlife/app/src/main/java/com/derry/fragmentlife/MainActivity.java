package com.derry.fragmentlife;

import android.os.Bundle;
import android.widget.RadioGroup;
import androidx.fragment.app.Fragment;


import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;

import com.derry.fragmentlife.databinding.ActivityMainBinding;
import com.derry.fragmentlife.fragment.SchoolFragment;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    // 声明一个私有的ActivityMainBinding对象，用于绑定活动的视图和数据
    private ActivityMainBinding binding;

    // 声明并初始化一个私有的Fragment数组列表，用于存储多个片段对象
    private ArrayList<Fragment> fragmentArrayList;

    // 声明一个私有的整型数组，包含一系列图片资源的ID
    private int[] picIds = {
            R.drawable.school1,
            R.drawable.school2,
            R.drawable.school3,
            R.drawable.school4,
            R.drawable.school5,
            R.drawable.school6,
            R.drawable.school7
    };

    // 声明一个私有的字符串数组，包含一系列图片的标签
    private String[] strLabels = {
            "风景1",
            "风景2",
            "风景3",
            "风景4",
            "风景5",
            "风景6",
            "风景7"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // 初始化布局并获取根视图以设置为内容视图
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        // 将inflate后的视图设置为活动的内容视图
        setContentView(binding.getRoot());
        // 初始化视图，设置UI元素
        initView();
        // 初始化数据，准备活动所需的数据
        initData();
        // 初始化TabLayout，设置标签导航
        initTablayout();
    }

    private void initData() {
        // 初始化一个Fragment的ArrayList，用于存储Fragment实例
        fragmentArrayList = new ArrayList<>();
        // 遍历图片资源ID数组，创建相应数量的SchoolFragment实例，并将其添加到ArrayList中
        for (int i = 0; i < picIds.length; i++) {
            fragmentArrayList.add(SchoolFragment.newInstance(picIds[i]));
        }
        // 创建一个FragmentStateAdapter的匿名子类实例，用于管理ViewPager2的Fragment
        FragmentStateAdapter fragmentStateAdapter = new FragmentStateAdapter(getSupportFragmentManager(), getLifecycle()) {
            @NonNull
            @Override
            public Fragment createFragment(int position) {
                // 根据ViewPager2的当前位置返回相应的Fragment实例
                return fragmentArrayList.get(position);
            }

            @Override
            public int getItemCount() {
                // 返回FragmentArrayList的大小，即ViewPager2中Fragment的总数
                return fragmentArrayList.size();
            }
        };
        // 为ViewPager2组件设置FragmentStateAdapter，以管理其内部的Fragment
        binding.viewpager2.setAdapter(fragmentStateAdapter);
        // 设置ViewPager2的显示方向为水平方向
        binding.viewpager2.setOrientation(ViewPager2.ORIENTATION_HORIZONTAL);

    }

    private void initView() {
        // 为viewpager2注册页面滚动回调
        binding.viewpager2.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                super.onPageScrolled(position, positionOffset, positionOffsetPixels);
                // 当页面滑动时调用，position为当前页位置，positionOffset为当前页偏移比例，positionOffsetPixels为当前页偏移像素
            }

            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                // 当新页面被选中时调用，position为新选中页面的位置
                // 根据position获取radiogroup中对应的radiobutton，并将其设置为选中状态
                binding.radiogroup.check(binding.radiogroup.getChildAt(position).getId());
            }

            @Override
            public void onPageScrollStateChanged(int state) {
                super.onPageScrollStateChanged(state);
                // 当页面滚动状态改变时调用，state为新的滚动状态
            }
        });

        // 为radiogroup注册选中项改变监听器
        binding.radiogroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                // 当radiogroup的选中项发生变化时调用，group为发生改变的radiogroup，checkedId为新的选中项的id
                // 通过checkedId找到对应的radiobutton在radiogroup中的位置
                int positon = group.indexOfChild(findViewById(checkedId));
                // 根据位置positon设置viewpager2的当前页面
                binding.viewpager2.setCurrentItem(positon);
            }
        });
    }

    /**
     * 初始化TabLayout并关联ViewPager2
     * 通过TabLayoutMediator设置TabLayout和ViewPager2的联动，并设置Tab的标题
     */
    private void initTablayout() {
        // 创建TabLayoutMediator实例，参数包括TabLayout和ViewPager2实例
        TabLayoutMediator tabLayoutMediator = new TabLayoutMediator(binding.tabLayout, binding.viewpager2, true,
                // 指定Tab配置策略，用于设置每个Tab的属性
                new TabLayoutMediator.TabConfigurationStrategy() {
                    @Override
                    public void onConfigureTab(@NonNull TabLayout.Tab tab, int position) {
                        // 为每个Tab设置标题，根据位置从标题数组中获取对应标题
                        tab.setText(strLabels[position]);
                    }
                });
        // 完成TabLayoutMediator的设置并使之生效
        tabLayoutMediator.attach();
    }
}


