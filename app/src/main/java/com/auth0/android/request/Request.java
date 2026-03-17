package com.auth0.android.request;

import com.adobe.marketing.mobile.internal.CoreConstants;
import com.auth0.android.Auth0Exception;
import com.auth0.android.callback.Callback;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\bf\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\u00020\u0004J+\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tJ+\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H&¢\u0006\u0004\b\n\u0010\tJ/\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000bH&¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\n\u001a\u00028\u0000H&¢\u0006\u0004\b\n\u0010\u000eJ#\u0010\n\u001a\u00020\u00102\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000fH&¢\u0006\u0004\b\n\u0010\u0011"}, d2 = {"Lcom/auth0/android/request/Request;", "T", "Lcom/auth0/android/Auth0Exception;", CoreConstants.Wrapper.Type.UNITY, "", "", "p0", "p1", "FlutterError", "(Ljava/lang/String;Ljava/lang/String;)Lcom/auth0/android/request/Request;", "ColorUtils", "", "IsEnabledMessage", "(Ljava/util/Map;)Lcom/auth0/android/request/Request;", "()Ljava/lang/Object;", "Lcom/auth0/android/callback/Callback;", "", "(Lcom/auth0/android/callback/Callback;)V"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface Request<T, U extends Auth0Exception> {
    Request<T, U> ColorUtils(String p0, String p1);

    T ColorUtils() throws Auth0Exception;

    void ColorUtils(Callback<T, U> p0);

    Request<T, U> FlutterError(String p0, String p1);

    Request<T, U> IsEnabledMessage(Map<String, String> p0);
}
