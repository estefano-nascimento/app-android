package com.auth0.android.request;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001d\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00068\u0007¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0011\u0010\b\u001a\u00020\u00028\u0007¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001d\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u00068\u0007¢\u0006\u0006\n\u0004\b\f\u0010\t"}, d2 = {"Lcom/auth0/android/request/RequestOptions;", "", "Lcom/auth0/android/request/HttpMethod;", "p0", "<init>", "(Lcom/auth0/android/request/HttpMethod;)V", "", "", "ColorUtilsCompanion", "Ljava/util/Map;", "IsEnabledMessageCompanion", "Lcom/auth0/android/request/HttpMethod;", "FlutterError", "ColorUtils"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RequestOptions {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public final Map<String, String> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public final Map<String, Object> ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final HttpMethod ColorUtilsCompanion;

    public RequestOptions(HttpMethod httpMethod) {
        Intrinsics.checkNotNullParameter(httpMethod, "");
        this.ColorUtilsCompanion = httpMethod;
        this.ColorUtils = new LinkedHashMap();
        this.IsEnabledMessageCompanion = new LinkedHashMap();
    }
}
