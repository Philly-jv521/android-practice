package com.derry.jsonhttpviewmodel;

import android.util.Log;

import androidx.annotation.NonNull;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.google.gson.Gson;

import java.io.IOException;

import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.Call;
import okhttp3.Callback;

/**
 * 主活动的ViewModel类，用于处理与天气相关的网络请求和数据解析
 */
public class MainActivityViewModel extends ViewModel {
    // 用于存储日期信息的可变直播数据
    private final MutableLiveData<String> mTextDate;
    // 用于存储天气信息的可变直播数据
    private final MutableLiveData<String> mTextWeather;
    // 网络请求的回调
    private okhttp3.Callback callback;
    // 控制线程循环的标志
    private boolean bTreadFlag=false;
    /**
     * 构造函数，初始化直播数据和线程
     */
    public MainActivityViewModel() {
        this.mTextDate = new MutableLiveData<>();
        this.mTextWeather = new MutableLiveData<>();
        initThread();
    }
    /**
     * 获取存储日期信息的直播数据
     * @return 日期信息的MutableLiveData对象
     */
    public MutableLiveData<String> getmTextDate() {
        return mTextDate;
    }
    /**
     * 获取存储天气信息的直播数据
     * @return 天气信息的MutableLiveData对象
     */
    public MutableLiveData<String> getmTextWeather() {
        return mTextWeather;
    }
    /**
     * 初始化线程，用于定期发送网络请求
     */
    private void initThread() {
        // 设置网络请求的回调
        callback=new Callback() {
            @Override
            public void onFailure(@NonNull Call call, @NonNull IOException e) {
                // 处理请求失败情况
            }
            @Override
            public void onResponse(@NonNull Call call, @NonNull Response response) throws IOException {
                // 处理请求成功情况，解析JSON数据
                parseJsonWithGson(response.body().string());
            }
        };
        // 启动一个线程，定期发送网络请求
        Thread thread=new Thread(new Runnable() {
            @Override
            public void run() {
                bTreadFlag=true;
                while (bTreadFlag){
                    sendHttpRequest();
                    try {
                        Thread.sleep(3000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        });
        thread.start();
    }

    /**
     * 使用Gson解析JSON数据，并更新UI数据
     * @param strJsonData 从网络获取的JSON字符串
     */
    private void parseJsonWithGson(String strJsonData) {
        Gson mGson = new Gson();
        WeatherCity weatherCity = mGson.fromJson(strJsonData, WeatherCity.class);

        // 构造日期信息字符串
        String strDate=String.valueOf(weatherCity.getCityInfo().getCity()) + " "+
                weatherCity.getDate()+ " "+weatherCity.getData().getForecast().get(0).getLow()+"~"+
                weatherCity.getData().getForecast().get(0).getHigh();
        mTextDate.postValue(strDate);

        // 构造天气信息字符串
        String strWeek="";
        for(int i=0;i<weatherCity.getData().getForecast().size();i++)
        {
            strWeek+=weatherCity.getData().getForecast().get(i).getYmd()+":"+
                    weatherCity.getData().getForecast().get(i).getLow()+"~"+
                    weatherCity.getData().getForecast().get(i).getHigh();
            strWeek+="\n";
        }
        mTextWeather.postValue(strWeek);
    }

    /**
     * 发送网络请求
     */
    private void sendHttpRequest() {
        OkHttpClient client = new OkHttpClient();
        MediaType mediaType = MediaType.parse("application/json");

        // 构建请求对象
        okhttp3.Request request = new okhttp3.Request.Builder()
                .url("http://t.weather.sojson.com/api/weather/city/101280601")
                .build();

        // 发送请求，并使用预先设置的回调处理响应
        client.newCall(request).enqueue(callback);
    }

    /**
     * 当ViewModel被清除时调用，用于释放资源或进行清理工作
     */
    @Override
    protected void onCleared() {
        Log.d("MainActivityViewModel", "onCleared: ");
        super.onCleared();
        // 设置标志位，停止线程的运行
        bTreadFlag=false;
    }
}
