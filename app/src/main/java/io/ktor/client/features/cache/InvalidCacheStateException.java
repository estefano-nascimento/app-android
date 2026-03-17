package io.ktor.client.features.cache;

import io.ktor.http.Url;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lio/ktor/client/features/cache/InvalidCacheStateException;", "Ljava/lang/IllegalStateException;", "Lkotlin/Messages_gKt;", "Lio/ktor/http/Url;", "requestUrl", "<init>", "(Lio/ktor/http/Url;)V"}, k = 1, mv = {1, 4, 1})
public final class InvalidCacheStateException extends IllegalStateException {
    public InvalidCacheStateException(Url url) {
        Intrinsics.checkNotNullParameter(url, "");
        StringBuilder sb = new StringBuilder("The entry for url: ");
        sb.append(url);
        sb.append(" was removed from cache");
        super(sb.toString());
    }
}
