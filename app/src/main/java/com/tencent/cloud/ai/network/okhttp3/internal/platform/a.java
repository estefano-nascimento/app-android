package com.tencent.cloud.ai.network.okhttp3.internal.platform;

import android.net.ssl.SSLSockets;
import android.os.Build;
import com.tencent.cloud.ai.network.okhttp3.q;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes10.dex */
public class a extends b {
    private a(Class<?> cls) {
        super(cls, null, null, null, null, null);
    }

    @Override // com.tencent.cloud.ai.network.okhttp3.internal.platform.b, com.tencent.cloud.ai.network.okhttp3.internal.platform.c
    public final void IsEnabledMessage(SSLSocket sSLSocket, String str, List<q> list) throws IOException {
        try {
            if (SSLSockets.isSupportedSocket(sSLSocket)) {
                SSLSockets.setUseSessionTickets(sSLSocket, true);
            }
            SSLParameters sSLParameters = sSLSocket.getSSLParameters();
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i = 0; i < size; i++) {
                q qVar = list.get(i);
                if (qVar != q.HTTP_1_0) {
                    arrayList.add(qVar.WakelockPlusApi);
                }
            }
            sSLParameters.setApplicationProtocols((String[]) arrayList.toArray(new String[0]));
            sSLSocket.setSSLParameters(sSLParameters);
        } catch (IllegalArgumentException e) {
            throw new IOException("Android internal error", e);
        }
    }

    @Override // com.tencent.cloud.ai.network.okhttp3.internal.platform.b, com.tencent.cloud.ai.network.okhttp3.internal.platform.c
    @Nullable
    public final String ColorUtilsCompanion(SSLSocket sSLSocket) {
        String applicationProtocol = sSLSocket.getApplicationProtocol();
        if (applicationProtocol == null || applicationProtocol.isEmpty()) {
            return null;
        }
        return applicationProtocol;
    }

    @Nullable
    public static c IsEnabledMessage() {
        if (!"Dalvik".equals(System.getProperty("java.vm.name"))) {
            return null;
        }
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                return new a(Class.forName("com.android.org.conscrypt.SSLParametersImpl"));
            }
        } catch (NoClassDefFoundError | ReflectiveOperationException unused) {
        }
        return null;
    }
}
