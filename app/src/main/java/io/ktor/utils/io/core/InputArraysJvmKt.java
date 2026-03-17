package io.ktor.utils.io.core;

import io.ktor.utils.io.bits.MemoryJvmKt;
import io.ktor.utils.io.core.internal.ChunkBuffer;
import io.ktor.utils.io.core.internal.UnsafeKt;
import java.io.EOFException;
import java.nio.ByteBuffer;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a#\u0010\u0005\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006\u001a#\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lio/ktor/utils/io/core/Input;", "Ljava/nio/ByteBuffer;", "dst", "", "length", "readAvailable", "(Lio/ktor/utils/io/core/Input;Ljava/nio/ByteBuffer;I)I", "", "readFully", "(Lio/ktor/utils/io/core/Input;Ljava/nio/ByteBuffer;I)V"}, k = 2, mv = {1, 4, 1})
public final class InputArraysJvmKt {
    public static /* synthetic */ void readFully$default(Input input, ByteBuffer byteBuffer, int i, int i2, Object obj) throws EOFException {
        if ((i2 & 2) != 0) {
            i = byteBuffer.remaining();
        }
        readFully(input, byteBuffer, i);
    }

    public static final void readFully(Input input, ByteBuffer byteBuffer, int i) throws EOFException {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        if (readAvailable(input, byteBuffer, i) >= i) {
            return;
        }
        StringsKt.prematureEndOfStream(i);
        throw new KotlinNothingValueException();
    }

    public static /* synthetic */ int readAvailable$default(Input input, ByteBuffer byteBuffer, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = byteBuffer.remaining();
        }
        return readAvailable(input, byteBuffer, i);
    }

    public static final int readAvailable(Input input, ByteBuffer byteBuffer, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        boolean z = true;
        ChunkBuffer chunkBufferM1863prepareReadFirstHead = UnsafeKt.m1863prepareReadFirstHead(input, 1);
        if (chunkBufferM1863prepareReadFirstHead == null) {
            return 0;
        }
        int i2 = 0;
        do {
            try {
                ChunkBuffer chunkBuffer = chunkBufferM1863prepareReadFirstHead;
                int iLimit = byteBuffer.limit();
                byteBuffer.limit(Math.min(iLimit, byteBuffer.position() + (chunkBuffer.getWritePosition() - chunkBuffer.getReadPosition())));
                int iRemaining = byteBuffer.remaining();
                MemoryJvmKt.m1611copyTojqM8g04(chunkBuffer.getMemory(), byteBuffer, chunkBuffer.getReadPosition());
                byteBuffer.limit(iLimit);
                i2 += iRemaining;
                if (byteBuffer.hasRemaining() && i2 < i) {
                    try {
                        chunkBufferM1863prepareReadFirstHead = UnsafeKt.prepareReadNextHead(input, chunkBufferM1863prepareReadFirstHead);
                    } catch (Throwable th) {
                        th = th;
                        z = false;
                        if (z) {
                            UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                        }
                        throw th;
                    }
                } else {
                    UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                    break;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } while (chunkBufferM1863prepareReadFirstHead != null);
        return i2;
    }
}
