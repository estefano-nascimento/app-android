package com.auth0.android.callback;

import com.adobe.marketing.mobile.internal.CoreConstants;
import com.auth0.android.Auth0Exception;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\u00020\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00028\u0001H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00028\u0000H&¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lcom/auth0/android/callback/Callback;", "T", "Lcom/auth0/android/Auth0Exception;", CoreConstants.Wrapper.Type.UNITY, "", "p0", "", "FlutterError", "(Lcom/auth0/android/Auth0Exception;)V", "IsEnabledMessageCompanion", "(Ljava/lang/Object;)V"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface Callback<T, U extends Auth0Exception> {
    void FlutterError(U p0);

    void IsEnabledMessageCompanion(T p0);
}
