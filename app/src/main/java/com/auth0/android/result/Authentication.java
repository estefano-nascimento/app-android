package com.auth0.android.result;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\n\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0011\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Lcom/auth0/android/result/Authentication;", "", "Lcom/auth0/android/result/UserProfile;", "p0", "Lcom/auth0/android/result/Credentials;", "p1", "<init>", "(Lcom/auth0/android/result/UserProfile;Lcom/auth0/android/result/Credentials;)V", "FlutterError", "Lcom/auth0/android/result/Credentials;", "IsEnabledMessage", "ColorUtils", "Lcom/auth0/android/result/UserProfile;"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class Authentication {
    private final UserProfile ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Credentials IsEnabledMessage;

    public Authentication(UserProfile userProfile, Credentials credentials) {
        Intrinsics.checkNotNullParameter(userProfile, "");
        Intrinsics.checkNotNullParameter(credentials, "");
        this.ColorUtils = userProfile;
        this.IsEnabledMessage = credentials;
    }
}
