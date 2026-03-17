package com.auth0.android.request.internal;

import com.auth0.android.authentication.AuthenticationException;
import com.auth0.android.callback.Callback;
import com.auth0.android.request.AuthenticationRequest;
import com.auth0.android.request.Request;
import com.auth0.android.result.Credentials;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0010\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bR \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lcom/auth0/android/request/internal/BaseAuthenticationRequest;", "Lcom/auth0/android/request/AuthenticationRequest;", "Lcom/auth0/android/callback/Callback;", "Lcom/auth0/android/result/Credentials;", "Lcom/auth0/android/authentication/AuthenticationException;", "p0", "", "ColorUtils", "(Lcom/auth0/android/callback/Callback;)V", "Lcom/auth0/android/request/Request;", "ColorUtilsCompanion", "Lcom/auth0/android/request/Request;", "IsEnabledMessage"}, k = 1, mv = {1, 5, 1}, xi = 48)
public class BaseAuthenticationRequest implements AuthenticationRequest {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Request<Credentials, AuthenticationException> IsEnabledMessage;

    @Override // com.auth0.android.request.Request
    public final /* synthetic */ Request ColorUtils(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.IsEnabledMessage.ColorUtils(str, str2);
        return this;
    }

    @Override // com.auth0.android.request.Request
    public final /* bridge */ /* synthetic */ Credentials ColorUtils() {
        return this.IsEnabledMessage.ColorUtils();
    }

    @Override // com.auth0.android.request.Request
    public final /* synthetic */ Request FlutterError(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.IsEnabledMessage.FlutterError(str, str2);
        return this;
    }

    @Override // com.auth0.android.request.Request
    public final /* synthetic */ Request IsEnabledMessage(Map map) {
        Intrinsics.checkNotNullParameter(map, "");
        this.IsEnabledMessage.IsEnabledMessage(map);
        return this;
    }

    @Override // com.auth0.android.request.Request
    public final void ColorUtils(Callback<Credentials, AuthenticationException> p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessage.ColorUtils(p0);
    }
}
