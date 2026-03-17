package com.tencent.cloud.ai.network.okhttp3.internal.tls;

import java.security.cert.Certificate;
import java.util.List;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes10.dex */
public abstract class c {
    public static c IsEnabledMessageCompanion(X509TrustManager x509TrustManager) {
        return com.tencent.cloud.ai.network.okhttp3.internal.platform.c.ToggleMessage.ColorUtilsCompanion(x509TrustManager);
    }

    public abstract List<Certificate> IsEnabledMessage(List<Certificate> list, String str);
}
