package io.ktor.client.request;

import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.http.URLBuilder;
import io.ktor.http.URLUtilsJvmKt;
import java.net.URL;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u001c\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\u0002\u001a\u00020\u0006*\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0002\u0010\u0007"}, d2 = {"Lio/ktor/client/request/HttpRequestBuilder$Companion;", "Ljava/net/URL;", "url", "Lio/ktor/client/request/HttpRequestBuilder;", "invoke", "(Lio/ktor/client/request/HttpRequestBuilder$Companion;Ljava/net/URL;)Lio/ktor/client/request/HttpRequestBuilder;", "Lio/ktor/http/URLBuilder;", "(Lio/ktor/client/request/HttpRequestBuilder;Ljava/net/URL;)Lio/ktor/http/URLBuilder;"}, k = 2, mv = {1, 4, 1})
public final class HttpRequestJvmKt {
    public static final URLBuilder url(HttpRequestBuilder httpRequestBuilder, URL url) {
        Intrinsics.checkNotNullParameter(httpRequestBuilder, "");
        Intrinsics.checkNotNullParameter(url, "");
        return URLUtilsJvmKt.takeFrom(httpRequestBuilder.getUrl(), url);
    }

    public static final HttpRequestBuilder invoke(HttpRequestBuilder.Companion companion, URL url) {
        Intrinsics.checkNotNullParameter(companion, "");
        Intrinsics.checkNotNullParameter(url, "");
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        url(httpRequestBuilder, url);
        return httpRequestBuilder;
    }
}
