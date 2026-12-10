package com.derry.fragmentlife_zhufeiyu.fragment;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;

import com.derry.fragmentlife_zhufeiyu.databinding.FragmentTitleBinding;

public class TitleFragment extends Fragment {

    // 日志 TAG 统一声明在类顶部
    private static final String TAG = "Main-TitleFragment";

    // Fragment 参数，暂未使用，可保留或删除
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // 示例数据
    private String[] strTitle = {
            "人民日报：让各国人民共享经济全球化和世界经济增长成果",
            "美联储如期维持利率不变，明确进一步渐进加息"
    };
    private String[] strContent = {
            "    追求幸福生活是各国人民的共同愿望，顺应人民期待、推动人类进步是历史赋予的时代责任。\n" +
                    "    “推动经济全球化朝着更加开放、包容、普惠、平衡、共赢的方向发展，让各国人民共享经济全球化和世界经济增长成果。”在首届中国国际进口博览会开幕式主旨演讲中，习近平主席呼吁各国超越差异和分歧，发挥各自优势，推动包容发展，展现了中国作为负责任大国的道义与担当。\n" +
                    "    让各国人民共享经济全球化和世界经济增长成果，需要顺应经济全球化的历史大势。经济全球化为世界经济增长提供了强劲动力，造福了世界各国人民，是社会生产力发展的客观要求和科技进步的必然结果。这个大势不可逆转，不依人的意志为转移。面对保护主义、单边主义抬头，面对多边主义和自由贸易体制受到冲击，唯有顺应大势，共同应对风险挑战，才是正确选择。中国是经济全球化的受益者，更是贡献者。过去40年中国经济发展是在开放条件下取得的，未来中国经济实现高质量发展也必须在更加开放条件下进行。这是中国基于发展需要作出的战略抉择，同时也是在以实际行动推动经济全球化造福世界各国人民。中国顺应经济全球化大势的务实行动充分证明，中国不仅发展了自己，也造福了世界。",
            "    北京时间11月9日凌晨3时，美联储发布议息决议声明，维持联邦基金利率在2.00%-2.25%不变，符合市场预期。今年以来，美联储已经加息3次，分别在3月、6月和9月。此前市场预期，今年美联储还将加息一次，时间在12月。\n" +
                    "    此次会议声明较上次未有较大变化，值得一提的是，声明强调家庭支出持续强劲增长，但是固定资产投资较今年稍早时候的快速增长有所缓和。\n" +
                    "    关于劳动力市场和通胀目标方面，声明指出仍需进一步加息，强调公开市场委员会希望进一步持续加息能将联邦基金利率提升至与经济活动扩张一致的水平，强劲的劳动力市场和中期内接近对称目标2%的通胀水平。这一表述较9月的立场更为“鹰派”，在9月原文中的表述为，随着货币政策的进一步渐进调整，中期内，经济活动将持续扩张，劳动力市场情况将持续强劲。通胀在中期稳定在委员会对称目标2%附近。"
    };

    private FragmentTitleBinding fragmentTitleBinding;

    public TitleFragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment TitleFragment.
     */
    public static TitleFragment newInstance(String param1, String param2) {
        TitleFragment fragment = new TitleFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d(TAG, "onCreate:姓名+学号！ ");
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        fragmentTitleBinding = FragmentTitleBinding.inflate(inflater, container, false);
        Log.d(TAG, "onCreateView:姓名+学号！ ");
        return fragmentTitleBinding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        Log.d(TAG, "onViewCreated: 姓名+学号！");
    }

    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        Log.d(TAG, "onActivityCreated:姓名+学号！ ");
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
        fragmentTitleBinding = null; // 防止内存泄漏
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "onDestroy:姓名+学号！ ");
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        Log.d(TAG, "onAttach:姓名+学号！ ");

        // 直接判断当前生命周期状态，避免不必要的观察者注册
        if (requireActivity().getLifecycle().getCurrentState() == Lifecycle.State.CREATED) {
            Log.d(TAG, "onStateChanged: 姓名+学号！Activity CREATED ");
        }
    }

    @Override
    public void onDetach(@NonNull Context context) {
        super.onDetach(context);
        Log.d(TAG, "onDetach:姓名+学号！ ");
    }
}
