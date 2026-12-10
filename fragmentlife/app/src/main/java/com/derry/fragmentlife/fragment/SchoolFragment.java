package com.derry.fragmentlife.fragment;

import androidx.annotation.Nullable;
import androidx.annotation.NonNull;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.fragment.app.Fragment;



import com.derry.fragmentlife.databinding.FragmentSchoolBinding;

/**
 * 表示ViewPager中学校页面的Fragment。
 */
public class SchoolFragment extends Fragment {
    // 用于此Fragment的ViewModel
    private SchoolViewModel mViewModel;
    // 要显示的图像资源标识符
    private int picID;
    // Fragment布局的数据绑定对象
    private FragmentSchoolBinding binding;

    /**
     * 使用指定的图像资源ID构造SchoolFragment实例。
     *
     * @param picID 要在Fragment中显示的图像资源的标识符。
     */
    private static final String ARG_PIC_ID = "pic_id";

    public SchoolFragment() {
        // Required empty public constructor
    }

    public static SchoolFragment newInstance(int picID) {
        SchoolFragment fragment = new SchoolFragment();
        Bundle args = new Bundle();
        args.putInt(ARG_PIC_ID, picID);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            picID = getArguments().getInt(ARG_PIC_ID);
        }
    }


    /**
     * 创建具有指定图像资源ID的新SchoolFragment实例的静态工厂方法。
     *
     * @param picID 要在Fragment中显示的图像资源的标识符。
     * @return 新的SchoolFragment实例。
     */

    /**
     * 充气Fragment的视图并初始化ViewModel。
     *
     * @param inflater           用于创建Fragment视图的LayoutInflater对象。
     * @param container          Fragment的UI应附加到的父视图。
     * @param savedInstanceState 如果非空，此Fragment正从以前保存的状态重新构建。
     * @return 此Fragment的View，或null。
     */
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        // 初始化此Fragment的ViewModel
        mViewModel = new ViewModelProvider(this).get(SchoolViewModel.class);
        // 使用数据绑定充气此Fragment的布局
        binding=FragmentSchoolBinding.inflate(inflater,container,false);
        return binding.getRoot();
    }

    /**
     * 在Fragment附加到其上下文时调用。
     * 添加一个LifecycleEventObserver来监控活动的生命周期。
     *
     * @param context Fragment附加到的上下文。
     */
    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        // 添加一个观察者来监控活动的生命周期，处理特定的生命周期事件
        requireActivity().getLifecycle().addObserver(new LifecycleEventObserver() {
            @Override
            public void onStateChanged(@NonNull LifecycleOwner source, @NonNull Lifecycle.Event event) {
                // 在活动创建后移除观察者以避免内存泄漏
                if (event.getTargetState()==Lifecycle.State.CREATED){
                    requireActivity().getLifecycle().removeObserver(this);
                }
            }
        });
    }

    /**
     * 在onCreateView(Bundle)返回后立即调用，但在任何已保存的状态恢复到视图之前。
     * 设置Fragment布局中的ImageView的图像资源。
     *
     * @param view               通过它与UI交互的此Fragment的View。
     * @param savedInstanceState 如果非空，此Fragment正从以前保存的状态重新构建。
     */
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        // 根据传递的picID设置图像资源
        binding.img.setImageResource(picID);
    }
}
