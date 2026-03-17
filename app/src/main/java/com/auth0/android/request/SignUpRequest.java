package com.auth0.android.request;

import com.auth0.android.Auth0Exception;
import com.auth0.android.authentication.AuthenticationException;
import com.auth0.android.callback.Callback;
import com.auth0.android.result.Credentials;
import com.auth0.android.result.DatabaseUser;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00040\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000e"}, d2 = {"Lcom/auth0/android/request/SignUpRequest;", "Lcom/auth0/android/request/AuthenticationRequest;", "Lcom/auth0/android/callback/Callback;", "Lcom/auth0/android/result/Credentials;", "Lcom/auth0/android/authentication/AuthenticationException;", "p0", "", "ColorUtils", "(Lcom/auth0/android/callback/Callback;)V", "IsEnabledMessage", "Lcom/auth0/android/request/AuthenticationRequest;", "ColorUtilsCompanion", "Lcom/auth0/android/request/Request;", "Lcom/auth0/android/result/DatabaseUser;", "Lcom/auth0/android/request/Request;"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SignUpRequest implements AuthenticationRequest {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Request<DatabaseUser, AuthenticationException> IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final AuthenticationRequest ColorUtilsCompanion;

    @Override // com.auth0.android.request.Request
    public final /* synthetic */ Request ColorUtils(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.IsEnabledMessage.ColorUtils(str, str2);
        this.ColorUtilsCompanion.ColorUtils(str, str2);
        return this;
    }

    @Override // com.auth0.android.request.Request
    public final /* bridge */ /* synthetic */ Credentials ColorUtils() {
        this.IsEnabledMessage.ColorUtils();
        return this.ColorUtilsCompanion.ColorUtils();
    }

    @Override // com.auth0.android.request.Request
    public final /* synthetic */ Request FlutterError(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.IsEnabledMessage.FlutterError(str, str2);
        this.ColorUtilsCompanion.FlutterError(str, str2);
        return this;
    }

    @Override // com.auth0.android.request.Request
    public final /* synthetic */ Request IsEnabledMessage(Map map) {
        Intrinsics.checkNotNullParameter(map, "");
        this.IsEnabledMessage.IsEnabledMessage(map);
        this.ColorUtilsCompanion.IsEnabledMessage(map);
        return this;
    }

    @Override // com.auth0.android.request.Request
    public final void ColorUtils(final Callback<Credentials, AuthenticationException> p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessage.ColorUtils(new Callback<DatabaseUser, AuthenticationException>() { // from class: com.auth0.android.request.SignUpRequest$start$1
            @Override // com.auth0.android.callback.Callback
            public final /* synthetic */ void FlutterError(Auth0Exception auth0Exception) {
                AuthenticationException authenticationException = (AuthenticationException) auth0Exception;
                Intrinsics.checkNotNullParameter(authenticationException, "");
                p0.FlutterError(authenticationException);
            }

            @Override // com.auth0.android.callback.Callback
            public final /* synthetic */ void IsEnabledMessageCompanion(DatabaseUser databaseUser) {
                Intrinsics.checkNotNullParameter(databaseUser, "");
                this.ColorUtils.ColorUtilsCompanion.ColorUtils(p0);
            }
        });
    }
}
