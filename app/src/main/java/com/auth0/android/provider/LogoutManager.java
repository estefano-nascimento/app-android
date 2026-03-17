package com.auth0.android.provider;

import com.auth0.android.authentication.AuthenticationException;
import com.auth0.android.callback.Callback;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \r2\u00020\u0001:\u0001\rJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\"\u0010\f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\t0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lcom/auth0/android/provider/LogoutManager;", "Lcom/auth0/android/provider/ResumableManager;", "Lcom/auth0/android/provider/AuthorizeResult;", "p0", "", "ColorUtils", "(Lcom/auth0/android/provider/AuthorizeResult;)Z", "Lcom/auth0/android/callback/Callback;", "Ljava/lang/Void;", "Lcom/auth0/android/authentication/AuthenticationException;", "IsEnabledMessage", "Lcom/auth0/android/callback/Callback;", "IsEnabledMessageCompanion", "Companion"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class LogoutManager extends ResumableManager {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Callback<Void, AuthenticationException> IsEnabledMessageCompanion;
    private static final String ColorUtils = "LogoutManager";

    @Override // com.auth0.android.provider.ResumableManager
    public final boolean ColorUtils(AuthorizeResult p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        if (p0.IsEnabledMessageCompanion()) {
            this.IsEnabledMessageCompanion.FlutterError(new AuthenticationException("a0.authentication_canceled", "The user closed the browser app so the logout was cancelled."));
            return true;
        }
        this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(null);
        return true;
    }
}
