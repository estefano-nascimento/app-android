package com.auth0.android.request;

import com.auth0.android.Auth0Exception;
import com.auth0.android.authentication.AuthenticationException;
import com.auth0.android.callback.Callback;
import com.auth0.android.result.Authentication;
import com.auth0.android.result.Credentials;
import com.auth0.android.result.UserProfile;
import com.google.common.net.HttpHeaders;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u000f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u000fJ#\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0007\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00030\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\r"}, d2 = {"Lcom/auth0/android/request/ProfileRequest;", "Lcom/auth0/android/request/Request;", "Lcom/auth0/android/result/Authentication;", "Lcom/auth0/android/authentication/AuthenticationException;", "Lcom/auth0/android/callback/Callback;", "p0", "", "ColorUtils", "(Lcom/auth0/android/callback/Callback;)V", "Lcom/auth0/android/request/AuthenticationRequest;", "IsEnabledMessageCompanion", "Lcom/auth0/android/request/AuthenticationRequest;", "Lcom/auth0/android/result/UserProfile;", "Lcom/auth0/android/request/Request;", "ColorUtilsCompanion", "Companion"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ProfileRequest implements Request<Authentication, AuthenticationException> {
    private static final Companion Companion = new Companion(null);

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Request<UserProfile, AuthenticationException> ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final AuthenticationRequest ColorUtils;

    @Override // com.auth0.android.request.Request
    public final /* synthetic */ Request ColorUtils(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.ColorUtils.ColorUtils(str, str2);
        return this;
    }

    @Override // com.auth0.android.request.Request
    public final /* synthetic */ Authentication ColorUtils() {
        Credentials credentialsColorUtils = this.ColorUtils.ColorUtils();
        return new Authentication(this.ColorUtilsCompanion.FlutterError(HttpHeaders.AUTHORIZATION, Intrinsics.stringPlus("Bearer ", credentialsColorUtils.getFlutterError())).ColorUtils(), credentialsColorUtils);
    }

    @Override // com.auth0.android.request.Request
    public final /* synthetic */ Request FlutterError(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.ColorUtils.FlutterError(str, str2);
        return this;
    }

    @Override // com.auth0.android.request.Request
    public final /* synthetic */ Request IsEnabledMessage(Map map) {
        Intrinsics.checkNotNullParameter(map, "");
        this.ColorUtils.IsEnabledMessage(map);
        return this;
    }

    @Override // com.auth0.android.request.Request
    public final void ColorUtils(final Callback<Authentication, AuthenticationException> p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtils.ColorUtils(new Callback<Credentials, AuthenticationException>() { // from class: com.auth0.android.request.ProfileRequest$start$1
            @Override // com.auth0.android.callback.Callback
            public final /* synthetic */ void FlutterError(Auth0Exception auth0Exception) {
                AuthenticationException authenticationException = (AuthenticationException) auth0Exception;
                Intrinsics.checkNotNullParameter(authenticationException, "");
                p0.FlutterError(authenticationException);
            }

            @Override // com.auth0.android.callback.Callback
            public final /* synthetic */ void IsEnabledMessageCompanion(Credentials credentials) {
                final Credentials credentials2 = credentials;
                Intrinsics.checkNotNullParameter(credentials2, "");
                Request requestFlutterError = this.FlutterError.ColorUtilsCompanion.FlutterError(HttpHeaders.AUTHORIZATION, Intrinsics.stringPlus("Bearer ", credentials2.getFlutterError()));
                final Callback<Authentication, AuthenticationException> callback = p0;
                requestFlutterError.ColorUtils(new Callback<UserProfile, AuthenticationException>() { // from class: com.auth0.android.request.ProfileRequest$start$1$onSuccess$1
                    @Override // com.auth0.android.callback.Callback
                    public final /* synthetic */ void FlutterError(Auth0Exception auth0Exception) {
                        AuthenticationException authenticationException = (AuthenticationException) auth0Exception;
                        Intrinsics.checkNotNullParameter(authenticationException, "");
                        callback.FlutterError(authenticationException);
                    }

                    @Override // com.auth0.android.callback.Callback
                    public final /* synthetic */ void IsEnabledMessageCompanion(UserProfile userProfile) {
                        UserProfile userProfile2 = userProfile;
                        Intrinsics.checkNotNullParameter(userProfile2, "");
                        callback.IsEnabledMessageCompanion(new Authentication(userProfile2, credentials2));
                    }
                });
            }
        });
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/auth0/android/request/ProfileRequest$Companion;", "", "<init>", "()V"}, k = 1, mv = {1, 5, 1}, xi = 48)
    static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}
