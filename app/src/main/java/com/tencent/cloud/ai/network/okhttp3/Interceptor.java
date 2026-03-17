package com.tencent.cloud.ai.network.okhttp3;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes10.dex */
public interface Interceptor {

    public interface Chain {
        int ColorUtils();

        Chain ColorUtilsCompanion(int i, TimeUnit timeUnit);

        int FlutterError();

        Chain FlutterError(int i, TimeUnit timeUnit);

        Request IsEnabledMessage();

        Response IsEnabledMessage(Request request);

        int IsEnabledMessageCompanion();

        Chain IsEnabledMessageCompanion(int i, TimeUnit timeUnit);
    }

    Response intercept(Chain chain);
}
