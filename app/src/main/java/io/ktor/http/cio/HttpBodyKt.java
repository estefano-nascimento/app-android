package io.ktor.http.cio;

import com.google.common.net.HttpHeaders;
import io.ktor.http.HttpMethod;
import io.ktor.http.cio.internals.CharsKt;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelJVMKt;
import io.ktor.utils.io.ByteWriteChannel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a;\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000b\u001a\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\n\u0010\u000e\u001a)\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0015\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000e\u001a+\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a?\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001b\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lio/ktor/http/HttpMethod;", "method", "", "contentLength", "", "transferEncoding", "Lio/ktor/http/cio/ConnectionOptions;", "connectionOptions", "contentType", "", "expectHttpBody", "(Lio/ktor/http/HttpMethod;JLjava/lang/CharSequence;Lio/ktor/http/cio/ConnectionOptions;Ljava/lang/CharSequence;)Z", "Lio/ktor/http/cio/Request;", "request", "(Lio/ktor/http/cio/Request;)Z", "upgrade", "expectHttpUpgrade", "(Lio/ktor/http/HttpMethod;Ljava/lang/CharSequence;Lio/ktor/http/cio/ConnectionOptions;)Z", "Lio/ktor/http/cio/HttpHeadersMap;", "headers", "Lio/ktor/utils/io/ByteReadChannel;", "input", "Lio/ktor/utils/io/ByteWriteChannel;", "out", "", "parseHttpBody", "(Lio/ktor/http/cio/HttpHeadersMap;Lio/ktor/utils/io/ByteReadChannel;Lio/ktor/utils/io/ByteWriteChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(JLjava/lang/CharSequence;Lio/ktor/http/cio/ConnectionOptions;Lio/ktor/utils/io/ByteReadChannel;Lio/ktor/utils/io/ByteWriteChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 2, mv = {1, 4, 1})
public final class HttpBodyKt {
    public static final boolean expectHttpUpgrade(HttpMethod httpMethod, CharSequence charSequence, ConnectionOptions connectionOptions) {
        Intrinsics.checkNotNullParameter(httpMethod, "");
        return Intrinsics.areEqual(httpMethod, HttpMethod.INSTANCE.getGet()) && charSequence != null && connectionOptions != null && connectionOptions.getUpgrade();
    }

    public static final boolean expectHttpUpgrade(Request request) {
        Intrinsics.checkNotNullParameter(request, "");
        return expectHttpUpgrade(request.getMethod(), request.getHeaders().get(HttpHeaders.UPGRADE), ConnectionOptions.INSTANCE.parse(request.getHeaders().get(HttpHeaders.CONNECTION)));
    }

    public static final boolean expectHttpBody(HttpMethod httpMethod, long j, CharSequence charSequence, ConnectionOptions connectionOptions, CharSequence charSequence2) {
        Intrinsics.checkNotNullParameter(httpMethod, "");
        if (charSequence != null) {
            return true;
        }
        if (j != -1) {
            return j > 0;
        }
        if (charSequence2 != null) {
            return true;
        }
        return (Intrinsics.areEqual(httpMethod, HttpMethod.INSTANCE.getGet()) || Intrinsics.areEqual(httpMethod, HttpMethod.INSTANCE.getHead()) || Intrinsics.areEqual(httpMethod, HttpMethod.INSTANCE.getOptions()) || connectionOptions == null || !connectionOptions.getClose()) ? false : true;
    }

    public static final boolean expectHttpBody(Request request) {
        Intrinsics.checkNotNullParameter(request, "");
        HttpMethod method = request.getMethod();
        CharSequence charSequence = request.getHeaders().get(HttpHeaders.CONTENT_LENGTH);
        return expectHttpBody(method, charSequence != null ? CharsKt.parseDecLong(charSequence) : -1L, request.getHeaders().get(HttpHeaders.TRANSFER_ENCODING), ConnectionOptions.INSTANCE.parse(request.getHeaders().get(HttpHeaders.CONNECTION)), request.getHeaders().get("Content-Type"));
    }

    public static final Object parseHttpBody(long j, CharSequence charSequence, ConnectionOptions connectionOptions, ByteReadChannel byteReadChannel, ByteWriteChannel byteWriteChannel, Continuation<? super Unit> continuation) {
        if (charSequence != null) {
            if (CharsKt.equalsLowerCase$default(charSequence, 0, 0, "chunked", 3, null)) {
                Object objDecodeChunked = ChunkedTransferEncodingKt.decodeChunked(byteReadChannel, byteWriteChannel, continuation);
                return objDecodeChunked == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDecodeChunked : Unit.INSTANCE;
            }
            if (!CharsKt.equalsLowerCase$default(charSequence, 0, 0, "identity", 3, null)) {
                StringBuilder sb = new StringBuilder("Unsupported transfer-encoding ");
                sb.append(charSequence);
                byteWriteChannel.close(new IllegalStateException(sb.toString()));
            }
        }
        if (j != -1) {
            Object objCopyTo = ByteReadChannelJVMKt.copyTo(byteReadChannel, byteWriteChannel, j, continuation);
            return objCopyTo == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCopyTo : Unit.INSTANCE;
        }
        if (connectionOptions != null && connectionOptions.getClose()) {
            Object objCopyTo2 = ByteReadChannelJVMKt.copyTo(byteReadChannel, byteWriteChannel, Long.MAX_VALUE, continuation);
            return objCopyTo2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCopyTo2 : Unit.INSTANCE;
        }
        byteWriteChannel.close(new IllegalStateException("Failed to parse request body: request body length should be specified,\nchunked transfer encoding should be used or\nkeep-alive should be disabled (connection: close)"));
        return Unit.INSTANCE;
    }

    public static final Object parseHttpBody(HttpHeadersMap httpHeadersMap, ByteReadChannel byteReadChannel, ByteWriteChannel byteWriteChannel, Continuation<? super Unit> continuation) {
        Long lBoxLong;
        CharSequence charSequence = httpHeadersMap.get(HttpHeaders.CONTENT_LENGTH);
        Object httpBody = parseHttpBody((charSequence == null || (lBoxLong = Boxing.boxLong(CharsKt.parseDecLong(charSequence))) == null) ? -1L : lBoxLong.longValue(), httpHeadersMap.get(HttpHeaders.TRANSFER_ENCODING), ConnectionOptions.INSTANCE.parse(httpHeadersMap.get(HttpHeaders.CONNECTION)), byteReadChannel, byteWriteChannel, continuation);
        return httpBody == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? httpBody : Unit.INSTANCE;
    }
}
