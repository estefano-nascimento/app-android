package io.ktor.utils.io;

import io.ktor.utils.io.core.ByteOrder;
import io.ktor.utils.io.core.internal.ChunkBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0005\u001a\u00020\u00048\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0013\u001a\u00020\u00128\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u001a\u001a\u00020\u00198\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010!\u001a\u00020 8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010(\u001a\u00020'8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u0010.\u001a\u00020'8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b.\u0010)\u001a\u0004\b/\u0010+\"\u0004\b0\u0010-R\"\u00101\u001a\u00020 8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b1\u0010\"\u001a\u0004\b2\u0010$\"\u0004\b3\u0010&"}, d2 = {"Lio/ktor/utils/io/ByteChannelSequentialBaseSharedState;", "", "<init>", "()V", "", "closed", "Z", "getClosed", "()Z", "setClosed", "(Z)V", "", "closedCause", "Ljava/lang/Throwable;", "getClosedCause", "()Ljava/lang/Throwable;", "setClosedCause", "(Ljava/lang/Throwable;)V", "", "lastReadAvailable", "I", "getLastReadAvailable", "()I", "setLastReadAvailable", "(I)V", "Lio/ktor/utils/io/core/internal/ChunkBuffer;", "lastReadView", "Lio/ktor/utils/io/core/internal/ChunkBuffer;", "getLastReadView", "()Lio/ktor/utils/io/core/internal/ChunkBuffer;", "setLastReadView", "(Lio/ktor/utils/io/core/internal/ChunkBuffer;)V", "Lio/ktor/utils/io/core/ByteOrder;", "readByteOrder", "Lio/ktor/utils/io/core/ByteOrder;", "getReadByteOrder", "()Lio/ktor/utils/io/core/ByteOrder;", "setReadByteOrder", "(Lio/ktor/utils/io/core/ByteOrder;)V", "", "totalBytesRead", "J", "getTotalBytesRead", "()J", "setTotalBytesRead", "(J)V", "totalBytesWritten", "getTotalBytesWritten", "setTotalBytesWritten", "writeByteOrder", "getWriteByteOrder", "setWriteByteOrder"}, k = 1, mv = {1, 4, 1})
public final class ByteChannelSequentialBaseSharedState {
    private volatile boolean closed;
    private volatile Throwable closedCause;
    private volatile int lastReadAvailable;
    private volatile long totalBytesRead;
    private volatile long totalBytesWritten;
    private volatile ByteOrder readByteOrder = ByteOrder.BIG_ENDIAN;
    private volatile ByteOrder writeByteOrder = ByteOrder.BIG_ENDIAN;
    private volatile ChunkBuffer lastReadView = ChunkBuffer.INSTANCE.getEmpty();

    public final void setWriteByteOrder(ByteOrder byteOrder) {
        Intrinsics.checkNotNullParameter(byteOrder, "");
        this.writeByteOrder = byteOrder;
    }

    public final void setTotalBytesWritten(long j) {
        this.totalBytesWritten = j;
    }

    public final void setTotalBytesRead(long j) {
        this.totalBytesRead = j;
    }

    public final void setReadByteOrder(ByteOrder byteOrder) {
        Intrinsics.checkNotNullParameter(byteOrder, "");
        this.readByteOrder = byteOrder;
    }

    public final void setLastReadView(ChunkBuffer chunkBuffer) {
        Intrinsics.checkNotNullParameter(chunkBuffer, "");
        this.lastReadView = chunkBuffer;
    }

    public final void setLastReadAvailable(int i) {
        this.lastReadAvailable = i;
    }

    public final void setClosedCause(Throwable th) {
        this.closedCause = th;
    }

    public final void setClosed(boolean z) {
        this.closed = z;
    }

    public final ByteOrder getWriteByteOrder() {
        return this.writeByteOrder;
    }

    public final long getTotalBytesWritten() {
        return this.totalBytesWritten;
    }

    public final long getTotalBytesRead() {
        return this.totalBytesRead;
    }

    public final ByteOrder getReadByteOrder() {
        return this.readByteOrder;
    }

    public final ChunkBuffer getLastReadView() {
        return this.lastReadView;
    }

    public final int getLastReadAvailable() {
        return this.lastReadAvailable;
    }

    public final Throwable getClosedCause() {
        return this.closedCause;
    }

    public final boolean getClosed() {
        return this.closed;
    }
}
