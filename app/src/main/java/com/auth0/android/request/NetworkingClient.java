package com.auth0.android.request;

import java.io.IOException;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lcom/auth0/android/request/NetworkingClient;", "", "", "p0", "Lcom/auth0/android/request/RequestOptions;", "p1", "Lcom/auth0/android/request/ServerResponse;", "IsEnabledMessageCompanion", "(Ljava/lang/String;Lcom/auth0/android/request/RequestOptions;)Lcom/auth0/android/request/ServerResponse;"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface NetworkingClient {
    ServerResponse IsEnabledMessageCompanion(String p0, RequestOptions p1) throws IOException;
}
