package com.derry.fragmentlife.fragment;

import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import android.text.method.ScrollingMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModelProvider;

import com.derry.fragmentlife.databinding.FragmentPartySpiritBinding;
import com.derry.fragmentlife.fragment.PartySpiritViewModel;

public class PartySpiritFragment extends Fragment {
    // TODO: 2025/8/22 定义PartySpiritFragment布局对象
    private FragmentPartySpiritBinding binding;
    // TODO: 2025/8/22 定义PartySpiritViewModel对象
    private PartySpiritViewModel mViewModel;
    public static PartySpiritFragment newInstance() {
        return new PartySpiritFragment();
    }
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        // TODO: 2025/8/22 PartySpiritViewModel对象初始化
        mViewModel =
                new ViewModelProvider(this).get(PartySpiritViewModel.class);
        // TODO: 2025/8/22 Fragment对象动态加载布局
        binding = FragmentPartySpiritBinding.inflate(inflater, container, false);
        View root = binding.getRoot();
        // TODO: 2025/8/22 使用观察者模式 将Fragment中的组件与 partySpiritViewModel对象中的数据绑定
        mViewModel.getmTextKey().observe(getViewLifecycleOwner(), binding.tvKey::setText);
        mViewModel.getmTextContent().observe(getViewLifecycleOwner(), binding.tvContent::setText);
        /*partySpiritViewModel.getmTextContent().observe(getViewLifecycleOwner(), new Observer<String>() {
            @Override
            public void onChanged(String s) {
                binding.tvKey.setText(s);

            }
        });*/
        // TODO: 2025/8/22 初始化视图
        initView();
        return root;
    }
    // TODO: 2025/8/22 初始化视图
    private void initView() {
        // TODO: 22025/5/30 设置TextView可以滑动
        binding.tvContent.setMovementMethod(ScrollingMovementMethod.getInstance());
    }
    // TODO: 2025/8/22 视图退出关闭 partySpiritViewModel的线程
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        mViewModel.setbTreadFlag(false);
        binding = null;
    }
}
