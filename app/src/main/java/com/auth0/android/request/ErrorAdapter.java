package com.auth0.android.request;

import java.io.IOException;
import java.io.Reader;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010$\n\u0002\u0010 \n\u0002\b\u0002\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0017\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000bJ9\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\f2\u0018\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000e0\rH&¢\u0006\u0004\b\u0005\u0010\u0010"}, d2 = {"Lcom/auth0/android/request/ErrorAdapter;", "T", "", "", "p0", "ColorUtils", "(Ljava/lang/Throwable;)Ljava/lang/Object;", "", "Ljava/io/Reader;", "p1", "IsEnabledMessageCompanion", "(ILjava/io/Reader;)Ljava/lang/Object;", "", "", "", "p2", "(ILjava/lang/String;Ljava/util/Map;)Ljava/lang/Object;"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface ErrorAdapter<T> {
    T ColorUtils(int p0, String p1, Map<String, ? extends List<String>> p2);

    T ColorUtils(Throwable p0);

    T IsEnabledMessageCompanion(int p0, Reader p1) throws IOException;
}
