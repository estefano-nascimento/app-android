package com.tencent.cloud.ai.network.helper;

import com.tencent.cloud.ai.network.helper.NetworkLogger;
import com.tencent.cloud.ai.network.okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes10.dex */
public class AiOkHttpHelper {
    public NetworkLoggerCallBack ColorUtilsCompanion;
    public OkHttpClient IsEnabledMessage;

    public static class AiOkHttpHelperHolder {
        public static final AiOkHttpHelper ColorUtilsCompanion = new AiOkHttpHelper();
    }

    public static void IsEnabledMessage(NetworkLogger.LOG_LEVEL log_level) {
        NetworkLogger.IsEnabledMessageCompanion(log_level);
    }

    public static AiOkHttpHelper IsEnabledMessageCompanion() {
        return AiOkHttpHelperHolder.ColorUtilsCompanion;
    }
}
