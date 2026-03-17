package com.auth0.android.request.internal;

import com.adobe.marketing.mobile.internal.CoreConstants;
import com.auth0.android.Auth0Exception;
import com.auth0.android.request.ErrorAdapter;
import com.auth0.android.request.HttpMethod;
import com.auth0.android.request.JsonAdapter;
import com.auth0.android.request.NetworkingClient;
import com.auth0.android.request.Request;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0007\b\u0000\u0018\u0000 \u001d*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u0001\u001dJ[\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0001\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013JM\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0001\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0015R \u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0017\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001aR\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001b"}, d2 = {"Lcom/auth0/android/request/internal/RequestFactory;", "Lcom/auth0/android/Auth0Exception;", CoreConstants.Wrapper.Type.UNITY, "", "T", "Lcom/auth0/android/request/HttpMethod;", "p0", "", "p1", "Lcom/auth0/android/request/NetworkingClient;", "p2", "Lcom/auth0/android/request/JsonAdapter;", "p3", "Lcom/auth0/android/request/ErrorAdapter;", "p4", "Lcom/auth0/android/request/internal/ThreadSwitcher;", "p5", "Lcom/auth0/android/request/Request;", "IsEnabledMessageCompanion", "(Lcom/auth0/android/request/HttpMethod;Ljava/lang/String;Lcom/auth0/android/request/NetworkingClient;Lcom/auth0/android/request/JsonAdapter;Lcom/auth0/android/request/ErrorAdapter;Lcom/auth0/android/request/internal/ThreadSwitcher;)Lcom/auth0/android/request/Request;", "IsEnabledMessage", "(Lcom/auth0/android/request/HttpMethod;Ljava/lang/String;Lcom/auth0/android/request/JsonAdapter;Lcom/auth0/android/request/ErrorAdapter;)Lcom/auth0/android/request/Request;", "", "ColorUtilsCompanion", "Ljava/util/Map;", "FlutterError", "Lcom/auth0/android/request/NetworkingClient;", "Lcom/auth0/android/request/ErrorAdapter;", "ColorUtils", "Companion"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RequestFactory<U extends Auth0Exception> {
    private static final Companion Companion = new Companion(null);

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Map<String, String> FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public final ErrorAdapter<U> ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final NetworkingClient ColorUtilsCompanion;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/auth0/android/request/internal/RequestFactory$Companion;", "", "<init>", "()V"}, k = 1, mv = {1, 5, 1}, xi = 48)
    static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static <T> Request<T, U> IsEnabledMessageCompanion(HttpMethod p0, String p1, NetworkingClient p2, JsonAdapter<T> p3, ErrorAdapter<U> p4, ThreadSwitcher p5) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        Intrinsics.checkNotNullParameter(p3, "");
        Intrinsics.checkNotNullParameter(p4, "");
        Intrinsics.checkNotNullParameter(p5, "");
        return new BaseRequest(p0, p1, p2, p3, p4, p5);
    }

    public final <T> Request<T, U> IsEnabledMessage(HttpMethod p0, String p1, JsonAdapter<T> p2, ErrorAdapter<U> p3) {
        Request<T, U> requestIsEnabledMessageCompanion = IsEnabledMessageCompanion(p0, p1, this.ColorUtilsCompanion, p2, p3, CommonThreadSwitcher.INSTANCE.FlutterError());
        Map<String, String> map = this.FlutterError;
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            arrayList.add(requestIsEnabledMessageCompanion.FlutterError(entry.getKey(), entry.getValue()));
        }
        return requestIsEnabledMessageCompanion;
    }
}
