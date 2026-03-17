package com.auth0.android.request.internal;

import com.adobe.marketing.mobile.internal.CoreConstants;
import com.auth0.android.Auth0Exception;
import com.auth0.android.callback.Callback;
import com.auth0.android.request.ErrorAdapter;
import com.auth0.android.request.HttpMethod;
import com.auth0.android.request.JsonAdapter;
import com.auth0.android.request.NetworkingClient;
import com.auth0.android.request.Request;
import com.auth0.android.request.RequestOptions;
import com.auth0.android.request.ServerResponse;
import com.qualtrics.digital.RequestInterceptor;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004BE\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J/\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00042\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0015\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0015\u0010\u0019J#\u0010\u0015\u001a\u00020\u001b2\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001aH\u0016¢\u0006\u0004\b\u0015\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001dR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001fR\u0014\u0010\u0015\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010!R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u0017\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010$R\u0014\u0010'\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&"}, d2 = {"Lcom/auth0/android/request/internal/BaseRequest;", "T", "Lcom/auth0/android/Auth0Exception;", CoreConstants.Wrapper.Type.UNITY, "Lcom/auth0/android/request/Request;", "Lcom/auth0/android/request/HttpMethod;", "p0", "", "p1", "Lcom/auth0/android/request/NetworkingClient;", "p2", "Lcom/auth0/android/request/JsonAdapter;", "p3", "Lcom/auth0/android/request/ErrorAdapter;", "p4", "Lcom/auth0/android/request/internal/ThreadSwitcher;", "p5", "<init>", "(Lcom/auth0/android/request/HttpMethod;Ljava/lang/String;Lcom/auth0/android/request/NetworkingClient;Lcom/auth0/android/request/JsonAdapter;Lcom/auth0/android/request/ErrorAdapter;Lcom/auth0/android/request/internal/ThreadSwitcher;)V", "FlutterError", "(Ljava/lang/String;Ljava/lang/String;)Lcom/auth0/android/request/Request;", "ColorUtils", "", "IsEnabledMessage", "(Ljava/util/Map;)Lcom/auth0/android/request/Request;", "()Ljava/lang/Object;", "Lcom/auth0/android/callback/Callback;", "", "(Lcom/auth0/android/callback/Callback;)V", "Lcom/auth0/android/request/NetworkingClient;", "ColorUtilsCompanion", "Lcom/auth0/android/request/ErrorAdapter;", "Lcom/auth0/android/request/RequestOptions;", "Lcom/auth0/android/request/RequestOptions;", "IsEnabledMessageCompanion", "Lcom/auth0/android/request/JsonAdapter;", "Lcom/auth0/android/request/internal/ThreadSwitcher;", "WakelockPlusApiCompanion", "Ljava/lang/String;", "Messages_gKt"}, k = 1, mv = {1, 5, 1}, xi = 48)
public class BaseRequest<T, U extends Auth0Exception> implements Request<T, U> {
    private final RequestOptions ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ThreadSwitcher IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final NetworkingClient ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ErrorAdapter<U> FlutterError;
    private final JsonAdapter<T> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final String Messages_gKt;

    public BaseRequest(HttpMethod httpMethod, String str, NetworkingClient networkingClient, JsonAdapter<T> jsonAdapter, ErrorAdapter<U> errorAdapter, ThreadSwitcher threadSwitcher) {
        Intrinsics.checkNotNullParameter(httpMethod, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(networkingClient, "");
        Intrinsics.checkNotNullParameter(jsonAdapter, "");
        Intrinsics.checkNotNullParameter(errorAdapter, "");
        Intrinsics.checkNotNullParameter(threadSwitcher, "");
        this.Messages_gKt = str;
        this.ColorUtilsCompanion = networkingClient;
        this.IsEnabledMessageCompanion = jsonAdapter;
        this.FlutterError = errorAdapter;
        this.IsEnabledMessage = threadSwitcher;
        this.ColorUtils = new RequestOptions(httpMethod);
    }

    @Override // com.auth0.android.request.Request
    public final Request<T, U> IsEnabledMessage(Map<String, String> p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        Map<? extends String, ? extends Object> mutableMap = MapsKt.toMutableMap(p0);
        if (p0.containsKey("scope")) {
            OidcUtils oidcUtils = OidcUtils.INSTANCE;
            mutableMap.put("scope", OidcUtils.IsEnabledMessageCompanion((String) MapsKt.getValue(p0, "scope")));
        }
        this.ColorUtils.ColorUtils.putAll(mutableMap);
        return this;
    }

    @Override // com.auth0.android.request.Request
    public final Request<T, U> ColorUtils(String p0, String p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        if (Intrinsics.areEqual(p0, "scope")) {
            OidcUtils oidcUtils = OidcUtils.INSTANCE;
            p1 = OidcUtils.IsEnabledMessageCompanion(p1);
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        this.ColorUtils.ColorUtils.put(p0, p1);
        return this;
    }

    @Override // com.auth0.android.request.Request
    public final void ColorUtils(final Callback<T, U> p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessage.IsEnabledMessageCompanion(new Runnable() { // from class: com.auth0.android.request.internal.BaseRequest$$ExternalSyntheticLambda0
            /* JADX INFO: Thrown type has an unknown type hierarchy: U */
            @Override // java.lang.Runnable
            public final void run() throws U {
                BaseRequest.ColorUtils(this.IsEnabledMessageCompanion, p0);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: U extends com.auth0.android.Auth0Exception */
    @Override // com.auth0.android.request.Request
    public final T ColorUtils() throws U, Auth0Exception {
        try {
            ServerResponse serverResponseIsEnabledMessageCompanion = this.ColorUtilsCompanion.IsEnabledMessageCompanion(this.Messages_gKt, this.ColorUtils);
            InputStreamReader inputStreamReader = new InputStreamReader(serverResponseIsEnabledMessageCompanion.ColorUtils, StandardCharsets.UTF_8);
            try {
                try {
                    InputStreamReader inputStreamReader2 = inputStreamReader;
                    int i = serverResponseIsEnabledMessageCompanion.FlutterError;
                    if (200 <= i && i < 300) {
                        try {
                            T tIsEnabledMessage = this.IsEnabledMessageCompanion.IsEnabledMessage(inputStreamReader2);
                            CloseableKt.closeFinally(inputStreamReader, null);
                            return tIsEnabledMessage;
                        } catch (Exception e) {
                            throw this.FlutterError.ColorUtils(e);
                        }
                    }
                    try {
                        Map<String, List<String>> map = serverResponseIsEnabledMessageCompanion.ColorUtilsCompanion;
                        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(map.size()));
                        Iterator<T> it = map.entrySet().iterator();
                        while (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            String str = (String) entry.getKey();
                            Locale locale = Locale.getDefault();
                            Intrinsics.checkNotNullExpressionValue(locale, "");
                            if (str == null) {
                                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                            }
                            String lowerCase = str.toLowerCase(locale);
                            Intrinsics.checkNotNullExpressionValue(lowerCase, "");
                            linkedHashMap.put(lowerCase, entry.getValue());
                        }
                        List list = (List) linkedHashMap.get(RequestInterceptor.CONTENT_TYPE);
                        if (list != null) {
                            Iterator<T> it2 = list.iterator();
                            while (it2.hasNext()) {
                                if (StringsKt.contains((CharSequence) it2.next(), (CharSequence) "application/json", true)) {
                                    throw this.FlutterError.IsEnabledMessageCompanion(serverResponseIsEnabledMessageCompanion.FlutterError, inputStreamReader2);
                                }
                            }
                        }
                        throw this.FlutterError.ColorUtils(serverResponseIsEnabledMessageCompanion.FlutterError, TextStreamsKt.readText(inputStreamReader2), serverResponseIsEnabledMessageCompanion.ColorUtilsCompanion);
                    } catch (Exception e2) {
                        throw this.FlutterError.ColorUtils(e2);
                    }
                } catch (Throwable th) {
                    throw th;
                }
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(inputStreamReader, th);
                throw th2;
            }
        } catch (IOException e3) {
            throw this.FlutterError.ColorUtils(e3);
        }
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Callback callback, Auth0Exception auth0Exception) {
        Intrinsics.checkNotNullParameter(callback, "");
        Intrinsics.checkNotNullParameter(auth0Exception, "");
        callback.FlutterError(auth0Exception);
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Callback callback, Object obj) {
        Intrinsics.checkNotNullParameter(callback, "");
        callback.IsEnabledMessageCompanion(obj);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: U */
    public static /* synthetic */ void ColorUtils(BaseRequest baseRequest, final Callback callback) throws U {
        Intrinsics.checkNotNullParameter(baseRequest, "");
        Intrinsics.checkNotNullParameter(callback, "");
        try {
            final Object objColorUtils = baseRequest.ColorUtils();
            baseRequest.IsEnabledMessage.FlutterError(new Runnable() { // from class: com.auth0.android.request.internal.BaseRequest$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    BaseRequest.IsEnabledMessageCompanion(callback, objColorUtils);
                }
            });
        } catch (Auth0Exception e) {
            baseRequest.IsEnabledMessage.FlutterError(new Runnable() { // from class: com.auth0.android.request.internal.BaseRequest$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    BaseRequest.IsEnabledMessageCompanion(callback, e);
                }
            });
        }
    }

    @Override // com.auth0.android.request.Request
    public final Request<T, U> FlutterError(String p0, String p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        this.ColorUtils.IsEnabledMessageCompanion.put(p0, p1);
        return this;
    }
}
