package com.derry.tttptest;

interface HttpListener {
    // TODO: 2023/8/3 成功回调接口
    void onSuccess(final String strResponse);
    // TODO: 2023/8/3 失败回调接口
    void onFailed(final String strResponse);
}

