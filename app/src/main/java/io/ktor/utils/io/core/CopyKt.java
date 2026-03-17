package io.ktor.utils.io.core;

import io.ktor.utils.io.core.internal.ChunkBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0006\u0010\u0005"}, d2 = {"Lio/ktor/utils/io/core/Input;", "Lio/ktor/utils/io/core/Output;", "output", "", "copyTo", "(Lio/ktor/utils/io/core/Input;Lio/ktor/utils/io/core/Output;)J", "copyToFallback"}, k = 2, mv = {1, 4, 1})
public final class CopyKt {
    public static final long copyTo(Input input, Output output) {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(output, "");
        if (!(input instanceof AbstractInput) || !(output instanceof AbstractOutput)) {
            return copyToFallback(input, output);
        }
        long jRemainingAll = 0;
        while (true) {
            AbstractInput abstractInput = (AbstractInput) input;
            ChunkBuffer chunkBufferStealAll$ktor_io = abstractInput.stealAll$ktor_io();
            if (chunkBufferStealAll$ktor_io == null) {
                if (abstractInput.prepareRead(1) == null) {
                    return jRemainingAll;
                }
            } else {
                jRemainingAll += BuffersKt.remainingAll(chunkBufferStealAll$ktor_io);
                ((AbstractOutput) output).appendChain$ktor_io(chunkBufferStealAll$ktor_io);
            }
        }
    }

    private static final long copyToFallback(Input input, Output output) {
        ChunkBuffer chunkBufferBorrow = ChunkBuffer.INSTANCE.getPool().borrow();
        long j = 0;
        while (true) {
            try {
                chunkBufferBorrow.resetForWrite();
                int available$default = InputArraysKt.readAvailable$default(input, chunkBufferBorrow, 0, 2, null);
                if (available$default == -1) {
                    return j;
                }
                j += (long) available$default;
                OutputKt.writeFully$default(output, chunkBufferBorrow, 0, 2, (Object) null);
            } finally {
                chunkBufferBorrow.release(ChunkBuffer.INSTANCE.getPool());
            }
        }
    }
}
