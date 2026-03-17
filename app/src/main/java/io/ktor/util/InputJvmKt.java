package io.ktor.util;

import io.ktor.utils.io.core.Input;
import io.ktor.utils.io.core.InputArraysKt;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lio/ktor/utils/io/core/Input;", "Ljava/io/InputStream;", "asStream", "(Lio/ktor/utils/io/core/Input;)Ljava/io/InputStream;"}, k = 2, mv = {1, 4, 1})
public final class InputJvmKt {
    public static final InputStream asStream(final Input input) {
        Intrinsics.checkNotNullParameter(input, "");
        return new InputStream() { // from class: io.ktor.util.InputJvmKt.asStream.1
            @Override // java.io.InputStream
            public final int read() {
                if (input.isEmpty()) {
                    return -1;
                }
                return input.readByte();
            }

            @Override // java.io.InputStream
            public final int read(byte[] buffer, int offset, int length) {
                Intrinsics.checkNotNullParameter(buffer, "");
                if (input.isEmpty()) {
                    return -1;
                }
                return InputArraysKt.readAvailable(input, buffer, offset, length);
            }

            @Override // java.io.InputStream
            public final long skip(long count) {
                return input.discard(count);
            }

            @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                input.close();
            }
        };
    }
}
