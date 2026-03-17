package io.ktor.client.features;

import com.dynatrace.android.agent.Global;
import io.ktor.client.features.HttpTimeout;
import io.ktor.client.request.HttpRequestBuilder;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lio/ktor/client/features/HttpRequestTimeoutException;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/FlutterError;", "Lio/ktor/client/request/HttpRequestBuilder;", "request", "<init>", "(Lio/ktor/client/request/HttpRequestBuilder;)V"}, k = 1, mv = {1, 4, 1})
public final class HttpRequestTimeoutException extends CancellationException {
    public HttpRequestTimeoutException(HttpRequestBuilder httpRequestBuilder) {
        Object requestTimeoutMillis;
        Intrinsics.checkNotNullParameter(httpRequestBuilder, "");
        StringBuilder sb = new StringBuilder("Request timeout has been expired [url=");
        sb.append(httpRequestBuilder.getUrl().buildString());
        sb.append(", request_timeout=");
        HttpTimeout.HttpTimeoutCapabilityConfiguration httpTimeoutCapabilityConfiguration = (HttpTimeout.HttpTimeoutCapabilityConfiguration) httpRequestBuilder.getCapabilityOrNull(HttpTimeout.INSTANCE);
        sb.append((httpTimeoutCapabilityConfiguration == null || (requestTimeoutMillis = httpTimeoutCapabilityConfiguration.getRequestTimeoutMillis()) == null) ? Global.UNKNOWN : requestTimeoutMillis);
        sb.append(" ms]");
        super(sb.toString());
    }
}
