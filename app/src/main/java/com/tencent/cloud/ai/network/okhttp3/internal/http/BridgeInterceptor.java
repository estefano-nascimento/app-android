package com.tencent.cloud.ai.network.okhttp3.internal.http;

import com.google.common.net.HttpHeaders;
import com.tencent.cloud.ai.network.okhttp3.Interceptor;
import com.tencent.cloud.ai.network.okhttp3.MediaType;
import com.tencent.cloud.ai.network.okhttp3.Request;
import com.tencent.cloud.ai.network.okhttp3.RequestBody;
import com.tencent.cloud.ai.network.okhttp3.Response;
import com.tencent.cloud.ai.network.okhttp3.k;
import com.tencent.cloud.ai.network.okhttp3.l;
import com.tencent.cloud.ai.network.okhttp3.o;
import com.tencent.cloud.ai.network.okhttp3.p;
import com.tencent.cloud.ai.network.okio.r;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class BridgeInterceptor implements Interceptor {
    public final l FlutterError;

    public BridgeInterceptor(l lVar) {
        this.FlutterError = lVar;
    }

    @Override // com.tencent.cloud.ai.network.okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        boolean z;
        Request requestIsEnabledMessage = chain.IsEnabledMessage();
        Request.Builder builder = new Request.Builder(requestIsEnabledMessage);
        RequestBody requestBody = requestIsEnabledMessage.FlutterError;
        if (requestBody != null) {
            MediaType mediaTypeIsEnabledMessageCompanion = requestBody.IsEnabledMessageCompanion();
            if (mediaTypeIsEnabledMessageCompanion != null) {
                builder.IsEnabledMessage("Content-Type", mediaTypeIsEnabledMessageCompanion.toString());
            }
            long jIsEnabledMessage = requestBody.IsEnabledMessage();
            if (jIsEnabledMessage != -1) {
                builder.IsEnabledMessage(HttpHeaders.CONTENT_LENGTH, Long.toString(jIsEnabledMessage));
                builder.IsEnabledMessage.FlutterError(HttpHeaders.TRANSFER_ENCODING);
            } else {
                builder.IsEnabledMessage(HttpHeaders.TRANSFER_ENCODING, "chunked");
                builder.IsEnabledMessage.FlutterError(HttpHeaders.CONTENT_LENGTH);
            }
        }
        if (requestIsEnabledMessage.IsEnabledMessage.ColorUtils(HttpHeaders.HOST) == null) {
            builder.IsEnabledMessage(HttpHeaders.HOST, com.tencent.cloud.ai.network.okhttp3.internal.c.ColorUtils(requestIsEnabledMessage.ColorUtils, false));
        }
        if (requestIsEnabledMessage.IsEnabledMessage.ColorUtils(HttpHeaders.CONNECTION) == null) {
            builder.IsEnabledMessage(HttpHeaders.CONNECTION, HttpHeaders.KEEP_ALIVE);
        }
        if (requestIsEnabledMessage.IsEnabledMessage.ColorUtils(HttpHeaders.ACCEPT_ENCODING) == null && requestIsEnabledMessage.IsEnabledMessage.ColorUtils(HttpHeaders.RANGE) == null) {
            builder.IsEnabledMessage(HttpHeaders.ACCEPT_ENCODING, "gzip");
            z = true;
        } else {
            z = false;
        }
        l lVar = this.FlutterError;
        p pVar = requestIsEnabledMessage.ColorUtils;
        List listEmptyList = Collections.emptyList();
        if (!listEmptyList.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            int size = listEmptyList.size();
            for (int i = 0; i < size; i++) {
                if (i > 0) {
                    sb.append("; ");
                }
                k kVar = (k) listEmptyList.get(i);
                sb.append(kVar.ColorUtilsCompanion);
                sb.append('=');
                sb.append(kVar.WakelockPlusApi);
            }
            builder.IsEnabledMessage(HttpHeaders.COOKIE, sb.toString());
        }
        if (requestIsEnabledMessage.IsEnabledMessage.ColorUtils(HttpHeaders.USER_AGENT) == null) {
            builder.IsEnabledMessage(HttpHeaders.USER_AGENT, "okhttp/3.14.0");
        }
        if (builder.FlutterError == null) {
            throw new IllegalStateException("url == null");
        }
        Response responseIsEnabledMessage = chain.IsEnabledMessage(new Request(builder));
        c.IsEnabledMessage(this.FlutterError, requestIsEnabledMessage.ColorUtils, responseIsEnabledMessage.Messages_gKt);
        Response.Builder builder2 = new Response.Builder(responseIsEnabledMessage);
        builder2.WakelockPlusApiCompanionExternalSyntheticLambda0 = requestIsEnabledMessage;
        if (z) {
            String strColorUtils = responseIsEnabledMessage.Messages_gKt.ColorUtils(HttpHeaders.CONTENT_ENCODING);
            if (strColorUtils == null) {
                strColorUtils = null;
            }
            if ("gzip".equalsIgnoreCase(strColorUtils) && c.ColorUtilsCompanion(responseIsEnabledMessage)) {
                com.tencent.cloud.ai.network.okio.k kVar2 = new com.tencent.cloud.ai.network.okio.k(responseIsEnabledMessage.ToggleMessageCompanion.FlutterError());
                o oVar = responseIsEnabledMessage.Messages_gKt;
                o.a aVar = new o.a();
                Collections.addAll(aVar.ColorUtils, oVar.IsEnabledMessage);
                o oVar2 = new o(aVar.FlutterError(HttpHeaders.CONTENT_ENCODING).FlutterError(HttpHeaders.CONTENT_LENGTH));
                o.a aVar2 = new o.a();
                Collections.addAll(aVar2.ColorUtils, oVar2.IsEnabledMessage);
                builder2.WakelockPlusApi = aVar2;
                String strColorUtils2 = responseIsEnabledMessage.Messages_gKt.ColorUtils("Content-Type");
                builder2.FlutterError = new d(strColorUtils2 != null ? strColorUtils2 : null, -1L, new r(kVar2));
            }
        }
        return builder2.ColorUtils();
    }
}
