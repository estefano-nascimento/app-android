package com.auth0.android.request;

import com.auth0.android.request.HttpMethod;
import com.dynatrace.android.callback.OkCallback;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\nR\u0014\u0010\u0007\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u000f8AX\u0080\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0010"}, d2 = {"Lcom/auth0/android/request/DefaultClient;", "Lcom/auth0/android/request/NetworkingClient;", "", "p0", "Lcom/auth0/android/request/RequestOptions;", "p1", "Lcom/auth0/android/request/ServerResponse;", "IsEnabledMessageCompanion", "(Ljava/lang/String;Lcom/auth0/android/request/RequestOptions;)Lcom/auth0/android/request/ServerResponse;", "", "Ljava/util/Map;", "IsEnabledMessage", "Lcom/google/gson/Gson;", "FlutterError", "Lcom/google/gson/Gson;", "Lokhttp3/OkHttpClient;", "Lokhttp3/OkHttpClient;", "ColorUtils", "Companion"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class DefaultClient implements NetworkingClient {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Gson IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final OkHttpClient ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Map<String, String> IsEnabledMessage;
    private static final MediaType ColorUtilsCompanion = MediaType.Companion.get("application/json; charset=utf-8");

    @Override // com.auth0.android.request.NetworkingClient
    public final ServerResponse IsEnabledMessageCompanion(String p0, RequestOptions p1) throws Exception {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        HttpUrl httpUrl = HttpUrl.Companion.get(p0);
        Request.Builder builder = new Request.Builder();
        HttpUrl.Builder builderNewBuilder = httpUrl.newBuilder();
        if (!(p1.ColorUtilsCompanion instanceof HttpMethod.GET)) {
            RequestBody.Companion companion = RequestBody.Companion;
            String json = this.IsEnabledMessageCompanion.toJson(p1.ColorUtils);
            Intrinsics.checkNotNullExpressionValue(json, "");
            builder.method(p1.ColorUtilsCompanion.toString(), companion.create(json, ColorUtilsCompanion));
        } else {
            Map<String, Object> map = p1.ColorUtils;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                if (entry.getValue() instanceof String) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            LinkedHashMap linkedHashMap2 = linkedHashMap;
            ArrayList arrayList = new ArrayList(linkedHashMap2.size());
            for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                arrayList.add(builderNewBuilder.addQueryParameter((String) entry2.getKey(), (String) entry2.getValue()));
            }
            builder.method(p1.ColorUtilsCompanion.toString(), null);
        }
        Response responseExecute = OkCallback.execute(this.ColorUtils.newCall(builder.url(builderNewBuilder.build()).headers(Headers.Companion.of(MapsKt.plus(this.IsEnabledMessage, p1.IsEnabledMessageCompanion))).build()));
        int iCode = responseExecute.code();
        ResponseBody responseBodyBody = responseExecute.body();
        Intrinsics.checkNotNull(responseBodyBody);
        return new ServerResponse(iCode, responseBodyBody.byteStream(), responseExecute.headers().toMultimap());
    }
}
