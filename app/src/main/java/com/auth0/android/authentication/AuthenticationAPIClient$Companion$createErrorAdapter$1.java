package com.auth0.android.authentication;

import com.auth0.android.Auth0Exception;
import com.auth0.android.request.ErrorAdapter;
import com.auth0.android.request.internal.GsonAdapter;
import java.io.Reader;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001"}, d2 = {"Lcom/auth0/android/authentication/AuthenticationAPIClient$Companion$createErrorAdapter$1;", "Lcom/auth0/android/request/ErrorAdapter;", "Lcom/auth0/android/authentication/AuthenticationException;"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AuthenticationAPIClient$Companion$createErrorAdapter$1 implements ErrorAdapter<AuthenticationException> {
    final /* synthetic */ GsonAdapter<Map<String, Object>> ColorUtilsCompanion;

    @Override // com.auth0.android.request.ErrorAdapter
    public final /* synthetic */ AuthenticationException ColorUtils(int i, String str, Map map) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(map, "");
        return new AuthenticationException(str, i);
    }

    @Override // com.auth0.android.request.ErrorAdapter
    public final /* synthetic */ AuthenticationException ColorUtils(Throwable th) {
        Intrinsics.checkNotNullParameter(th, "");
        return new AuthenticationException("Something went wrong", new Auth0Exception("Something went wrong", th));
    }

    @Override // com.auth0.android.request.ErrorAdapter
    public final /* synthetic */ AuthenticationException IsEnabledMessageCompanion(int i, Reader reader) {
        Intrinsics.checkNotNullParameter(reader, "");
        GsonAdapter<Map<String, Object>> gsonAdapter = this.ColorUtilsCompanion;
        Intrinsics.checkNotNullParameter(reader, "");
        return new AuthenticationException((Map<String, ? extends Object>) gsonAdapter.IsEnabledMessage.fromJson(reader), i);
    }
}
