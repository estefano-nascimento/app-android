package com.auth0.android.authentication;

import com.auth0.android.Auth0;
import com.auth0.android.authentication.ParameterBuilder;
import com.auth0.android.request.HttpMethod;
import com.auth0.android.request.Request;
import com.auth0.android.request.internal.GsonAdapter;
import com.auth0.android.request.internal.RequestFactory;
import com.auth0.android.result.Credentials;
import com.google.gson.Gson;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013J!\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0007\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Lcom/auth0/android/authentication/AuthenticationAPIClient;", "", "", "p0", "Lcom/auth0/android/request/Request;", "Lcom/auth0/android/result/Credentials;", "Lcom/auth0/android/authentication/AuthenticationException;", "ColorUtilsCompanion", "(Ljava/lang/String;)Lcom/auth0/android/request/Request;", "Lcom/auth0/android/Auth0;", "FlutterError", "Lcom/auth0/android/Auth0;", "Lcom/auth0/android/request/internal/RequestFactory;", "Lcom/auth0/android/request/internal/RequestFactory;", "ColorUtils", "Lcom/google/gson/Gson;", "IsEnabledMessage", "Lcom/google/gson/Gson;", "IsEnabledMessageCompanion", "Companion"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AuthenticationAPIClient {
    private static final Companion Companion = new Companion(null);

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public final RequestFactory<AuthenticationException> ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public final Auth0 ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public final Gson IsEnabledMessageCompanion;

    public final Request<Credentials, AuthenticationException> ColorUtilsCompanion(String p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        ParameterBuilder.Companion companion = ParameterBuilder.INSTANCE;
        ParameterBuilder parameterBuilderIsEnabledMessage = ParameterBuilder.Companion.IsEnabledMessage();
        String str = this.ColorUtilsCompanion.ColorUtils;
        Intrinsics.checkNotNullParameter(str, "");
        ParameterBuilder parameterBuilderFlutterError = parameterBuilderIsEnabledMessage.FlutterError("client_id", str);
        Intrinsics.checkNotNullParameter(p0, "");
        ParameterBuilder parameterBuilderFlutterError2 = parameterBuilderFlutterError.FlutterError("refresh_token", p0);
        Intrinsics.checkNotNullParameter("refresh_token", "");
        Map<String, String> map = MapsKt.toMap(parameterBuilderFlutterError2.FlutterError("grant_type", "refresh_token").ColorUtilsCompanion);
        HttpUrl httpUrlBuild = HttpUrl.Companion.get(String.valueOf(this.ColorUtilsCompanion.IsEnabledMessageCompanion)).newBuilder().addPathSegment("oauth").addPathSegment("token").build();
        GsonAdapter gsonAdapter = new GsonAdapter(Credentials.class, this.IsEnabledMessageCompanion);
        RequestFactory<AuthenticationException> requestFactory = this.ColorUtils;
        String string = httpUrlBuild.toString();
        GsonAdapter gsonAdapter2 = gsonAdapter;
        Intrinsics.checkNotNullParameter(string, "");
        Intrinsics.checkNotNullParameter(gsonAdapter2, "");
        return requestFactory.IsEnabledMessage(HttpMethod.POST.INSTANCE, string, gsonAdapter2, requestFactory.ColorUtils).IsEnabledMessage(map);
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/auth0/android/authentication/AuthenticationAPIClient$Companion;", "", "<init>", "()V"}, k = 1, mv = {1, 5, 1}, xi = 48)
    static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}
