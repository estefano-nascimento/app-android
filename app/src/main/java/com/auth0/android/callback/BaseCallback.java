package com.auth0.android.callback;

import com.adobe.marketing.mobile.internal.CoreConstants;
import com.auth0.android.Auth0Exception;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated(message = "The contract of this interface has been migrated to the Callback interface", replaceWith = @ReplaceWith(expression = "Callback", imports = {}))
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\bg\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004"}, d2 = {"Lcom/auth0/android/callback/BaseCallback;", "T", "Lcom/auth0/android/Auth0Exception;", CoreConstants.Wrapper.Type.UNITY, "Lcom/auth0/android/callback/Callback;"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface BaseCallback<T, U extends Auth0Exception> extends Callback<T, U> {
}
