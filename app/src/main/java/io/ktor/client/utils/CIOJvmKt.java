package io.ktor.client.utils;

import io.ktor.util.InternalAPI;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0006\" \u0010\u0001\u001a\u00020\u00008\u0007X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0001\u0010\u0002\u0012\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0003\u0010\u0004"}, d2 = {"Lio/ktor/utils/io/pool/ByteBufferPool;", "HttpClientDefaultPool", "Lio/ktor/utils/io/pool/ByteBufferPool;", "getHttpClientDefaultPool", "()Lio/ktor/utils/io/pool/ByteBufferPool;", "getHttpClientDefaultPool$annotations", "()V"}, k = 2, mv = {1, 4, 1})
public final class CIOJvmKt {
    private static final io.ktor.utils.io.pool.ByteBufferPool HttpClientDefaultPool = new io.ktor.utils.io.pool.ByteBufferPool(0, 0, 3, null);

    @InternalAPI
    public static /* synthetic */ void getHttpClientDefaultPool$annotations() {
    }

    public static final io.ktor.utils.io.pool.ByteBufferPool getHttpClientDefaultPool() {
        return HttpClientDefaultPool;
    }
}
