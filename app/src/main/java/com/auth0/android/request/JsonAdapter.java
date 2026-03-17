package com.auth0.android.request;

import java.io.IOException;
import java.io.Reader;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0017\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/auth0/android/request/JsonAdapter;", "T", "", "Ljava/io/Reader;", "p0", "IsEnabledMessage", "(Ljava/io/Reader;)Ljava/lang/Object;"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface JsonAdapter<T> {
    T IsEnabledMessage(Reader p0) throws IOException;
}
