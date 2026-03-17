package io.ktor.network.sockets;

import io.ktor.client.features.HttpTimeoutKt;
import io.ktor.client.request.HttpRequestData;
import io.ktor.util.ThrowableKt;
import io.ktor.utils.io.ByteChannel;
import io.ktor.utils.io.ByteChannelKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lio/ktor/client/request/HttpRequestData;", "request", "Lio/ktor/utils/io/ByteChannel;", "ByteChannelWithMappedExceptions", "(Lio/ktor/client/request/HttpRequestData;)Lio/ktor/utils/io/ByteChannel;"}, k = 2, mv = {1, 4, 1})
public final class TimeoutExceptionsKt {
    public static final ByteChannel ByteChannelWithMappedExceptions(final HttpRequestData httpRequestData) {
        Intrinsics.checkNotNullParameter(httpRequestData, "");
        return ByteChannelKt.ByteChannel$default(false, new Function1<Throwable, Throwable>() { // from class: io.ktor.network.sockets.TimeoutExceptionsKt.ByteChannelWithMappedExceptions.1
            @Override // kotlin.jvm.functions.Function1
            public final Throwable invoke(Throwable th) {
                return (th != null ? ThrowableKt.getRootCause(th) : null) instanceof java.net.SocketTimeoutException ? HttpTimeoutKt.SocketTimeoutException(httpRequestData, th) : th;
            }

            {
                super(1);
            }
        }, 1, null);
    }
}
