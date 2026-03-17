package com.tencent.cloud.ai.network.okhttp3.internal.cache;

import com.google.common.net.HttpHeaders;
import com.tencent.cloud.ai.network.okhttp3.Interceptor;
import com.tencent.cloud.ai.network.okhttp3.Response;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class CacheInterceptor implements Interceptor {

    @Nullable
    public final d IsEnabledMessage;

    public CacheInterceptor(@Nullable d dVar) {
        this.IsEnabledMessage = dVar;
    }

    private static boolean ColorUtils(String str) {
        return (HttpHeaders.CONNECTION.equalsIgnoreCase(str) || HttpHeaders.KEEP_ALIVE.equalsIgnoreCase(str) || HttpHeaders.PROXY_AUTHENTICATE.equalsIgnoreCase(str) || HttpHeaders.PROXY_AUTHORIZATION.equalsIgnoreCase(str) || HttpHeaders.TE.equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || HttpHeaders.TRANSFER_ENCODING.equalsIgnoreCase(str) || HttpHeaders.UPGRADE.equalsIgnoreCase(str)) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01c8  */
    @Override // com.tencent.cloud.ai.network.okhttp3.Interceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.cloud.ai.network.okhttp3.Response intercept(com.tencent.cloud.ai.network.okhttp3.Interceptor.Chain r28) {
        /*
            Method dump skipped, instruction units count: 1112
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.cloud.ai.network.okhttp3.internal.cache.CacheInterceptor.intercept(com.tencent.cloud.ai.network.okhttp3.Interceptor$Chain):com.tencent.cloud.ai.network.okhttp3.Response");
    }

    private static boolean ColorUtilsCompanion(String str) {
        return HttpHeaders.CONTENT_LENGTH.equalsIgnoreCase(str) || HttpHeaders.CONTENT_ENCODING.equalsIgnoreCase(str) || "Content-Type".equalsIgnoreCase(str);
    }

    private static Response ColorUtils(Response response) {
        if (response == null || response.ToggleMessageCompanion == null) {
            return response;
        }
        Response.Builder builder = new Response.Builder(response);
        builder.FlutterError = null;
        return builder.ColorUtils();
    }
}
