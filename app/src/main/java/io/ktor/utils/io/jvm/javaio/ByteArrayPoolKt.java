package io.ktor.utils.io.jvm.javaio;

import io.ktor.utils.io.pool.DefaultPool;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0004\" \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005"}, d2 = {"Lio/ktor/utils/io/pool/DefaultPool;", "", "ByteArrayPool", "Lio/ktor/utils/io/pool/DefaultPool;", "getByteArrayPool", "()Lio/ktor/utils/io/pool/DefaultPool;"}, k = 2, mv = {1, 4, 1})
public final class ByteArrayPoolKt {
    private static final DefaultPool<byte[]> ByteArrayPool;

    static {
        final int i = 128;
        ByteArrayPool = new DefaultPool<byte[]>(i) { // from class: io.ktor.utils.io.jvm.javaio.ByteArrayPoolKt$ByteArrayPool$1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // io.ktor.utils.io.pool.DefaultPool
            public final byte[] produceInstance() {
                return new byte[4096];
            }
        };
    }

    public static final DefaultPool<byte[]> getByteArrayPool() {
        return ByteArrayPool;
    }
}
