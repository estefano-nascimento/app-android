package io.ktor.utils.io.streams;

import io.ktor.utils.io.pool.DefaultPool;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\" \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005\"\u0014\u0010\u0007\u001a\u00020\u00068\u0000X\u0081T¢\u0006\u0006\n\u0004\b\u0007\u0010\b"}, d2 = {"Lio/ktor/utils/io/pool/DefaultPool;", "", "ByteArrayPool", "Lio/ktor/utils/io/pool/DefaultPool;", "getByteArrayPool", "()Lio/ktor/utils/io/pool/DefaultPool;", "", "ByteArrayPoolBufferSize", "I"}, k = 2, mv = {1, 4, 1})
public final class ByteArraysKt {
    private static final DefaultPool<byte[]> ByteArrayPool;
    public static final int ByteArrayPoolBufferSize = 4096;

    static {
        final int i = 128;
        ByteArrayPool = new DefaultPool<byte[]>(i) { // from class: io.ktor.utils.io.streams.ByteArraysKt$ByteArrayPool$1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // io.ktor.utils.io.pool.DefaultPool
            public final void validateInstance(byte[] instance) {
                Intrinsics.checkNotNullParameter(instance, "");
                if (instance.length != 4096) {
                    StringBuilder sb = new StringBuilder("Unable to recycle buffer of wrong size: ");
                    sb.append(instance.length);
                    sb.append(" != 4096");
                    throw new IllegalArgumentException(sb.toString().toString());
                }
                super.validateInstance(instance);
            }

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
