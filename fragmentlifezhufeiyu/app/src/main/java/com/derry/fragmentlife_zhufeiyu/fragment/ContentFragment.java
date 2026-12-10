package com.derry.fragmentlife_zhufeiyu.fragment;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;

import com.derry.fragmentlife_zhufeiyu.databinding.FragmentContentBinding;

public class ContentFragment extends Fragment {

    private static final String TAG = "Main-ContentFragment";
    private FragmentContentBinding fragmentContentBinding;

    public ContentFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        fragmentContentBinding = FragmentContentBinding.inflate(inflater, container, false);
        Log.d(TAG, "onCreateView:姓名+学号！ ");
        return fragmentContentBinding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        Log.d(TAG, "onViewCreated: 姓名+学号！");
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        Log.d(TAG, "onAttach:姓名+学号！ ");

        if (requireActivity().getLifecycle().getCurrentState() == Lifecycle.State.CREATED) {
            Log.d(TAG, "onStateChanged: 姓名+学号！Activity CREATED ");
        }
    }

    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        Log.d(TAG, "onActivityCreated: 姓名+学号！");
    }

    @Override
    public void onStart() {
        super.onStart();
        Log.d(TAG, "onStart:姓名+学号！ ");
    }

    @Override
    public void onResume() {
        super.onResume();
        Log.d(TAG, "onResume:姓名+学号！ ");
    }

    @Override
    public void onPause() {
        super.onPause();
        Log.d(TAG, "onPause:姓名+学号！ ");
    }

    @Override
    public void onStop() {
        super.onStop();
        Log.d(TAG, "onStop:姓名+学号！ ");
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        Log.d(TAG, "onDestroyView:姓名+学号！ ");
        fragmentContentBinding = null;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "onDestroy:姓名+学号！ ");
    }

    @Override
    public void onDetach() {
        super.onDetach();
        Log.d(TAG, "onDetach:姓名+学号！ ");
    }
}
