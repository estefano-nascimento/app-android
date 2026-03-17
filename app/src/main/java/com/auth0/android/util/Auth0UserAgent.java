package com.auth0.android.util;

import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import com.adobe.marketing.mobile.internal.eventhub.EventHubConstants;
import com.auth0.android.request.internal.GsonProvider;
import com.dynatrace.android.agent.events.eventsapi.EventMetricsAggregator;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\b\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u001d\b\u0016\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0007B%\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0002\u0010\tR\u001f\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\n8\u0006¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0011\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0011\u0010\u0010\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\u0010\u0010\u000e"}, d2 = {"Lcom/auth0/android/util/Auth0UserAgent;", "", "<init>", "()V", "", "p0", "p1", "(Ljava/lang/String;Ljava/lang/String;)V", "p2", "(Ljava/lang/String;Ljava/lang/String;B)V", "", "FlutterError", "Ljava/util/Map;", "ColorUtils", "Ljava/lang/String;", "IsEnabledMessageCompanion", "IsEnabledMessage", "ColorUtilsCompanion", "Companion"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class Auth0UserAgent {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final String IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Map<String, String> ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final String ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final String IsEnabledMessage;

    private Auth0UserAgent(String str, String str2, byte b) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.IsEnabledMessageCompanion = TextUtils.isEmpty(str) ? "Auth0.Android" : str;
        this.ColorUtilsCompanion = TextUtils.isEmpty(str2) ? "2.7.0" : str2;
        HashMap map = new HashMap();
        map.put(EventMetricsAggregator.TECHNOLOGY_TYPE, String.valueOf(Build.VERSION.SDK_INT));
        if (!TextUtils.isEmpty(null)) {
            map.put("auth0.android", null);
        }
        Map<String, String> mapUnmodifiableMap = Collections.unmodifiableMap(map);
        Intrinsics.checkNotNullExpressionValue(mapUnmodifiableMap, "");
        this.ColorUtils = mapUnmodifiableMap;
        HashMap map2 = new HashMap();
        map2.put("name", str);
        map2.put(EventHubConstants.EventDataKeys.VERSION, str2);
        map2.put("env", mapUnmodifiableMap);
        GsonProvider gsonProvider = GsonProvider.INSTANCE;
        String json = GsonProvider.IsEnabledMessageCompanion().toJson(map2);
        Intrinsics.checkNotNullExpressionValue(json, "");
        Charset charset = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(charset, "");
        byte[] bytes = json.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "");
        byte[] bArrEncode = Base64.encode(bytes, 10);
        Intrinsics.checkNotNullExpressionValue(bArrEncode, "");
        Charset charset2 = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(charset2, "");
        this.IsEnabledMessage = new String(bArrEncode, charset2);
    }

    public Auth0UserAgent() {
        this("Auth0.Android", "2.7.0");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private Auth0UserAgent(String str, String str2) {
        this(str, str2, (byte) 0);
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
    }
}
