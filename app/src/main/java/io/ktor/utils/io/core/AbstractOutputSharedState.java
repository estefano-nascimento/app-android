package io.ktor.utils.io.core;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import io.ktor.utils.io.bits.Memory;
import io.ktor.utils.io.core.internal.ChunkBuffer;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0005\u001a\u00020\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0012\u001a\u0004\u0018\u00010\u000b8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R\"\u0010\u0015\u001a\u00020\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0006\u001a\u0004\b\u0016\u0010\b\"\u0004\b\u0017\u0010\nR\"\u0010\u0018\u001a\u00020\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0006\u001a\u0004\b\u0019\u0010\b\"\u0004\b\u001a\u0010\nR%\u0010\u001c\u001a\u00020\u001b8\u0007@\u0007X\u0087\u000eø\u0001\u0000¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010\"\u001a\u00020\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u0006\u001a\u0004\b#\u0010\b\"\u0004\b$\u0010\n\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Lio/ktor/utils/io/core/AbstractOutputSharedState;", "", "<init>", "()V", "", "chainedSize", "I", "getChainedSize", "()I", "setChainedSize", "(I)V", "Lio/ktor/utils/io/core/internal/ChunkBuffer;", TtmlNode.TAG_HEAD, "Lio/ktor/utils/io/core/internal/ChunkBuffer;", "getHead", "()Lio/ktor/utils/io/core/internal/ChunkBuffer;", "setHead", "(Lio/ktor/utils/io/core/internal/ChunkBuffer;)V", "tail", "getTail", "setTail", "tailEndExclusive", "getTailEndExclusive", "setTailEndExclusive", "tailInitialPosition", "getTailInitialPosition", "setTailInitialPosition", "Lio/ktor/utils/io/bits/Memory;", "tailMemory", "Ljava/nio/ByteBuffer;", "getTailMemory-SK3TCg8", "()Ljava/nio/ByteBuffer;", "setTailMemory-3GNKZMM", "(Ljava/nio/ByteBuffer;)V", "tailPosition", "getTailPosition", "setTailPosition"}, k = 1, mv = {1, 4, 1})
public final class AbstractOutputSharedState {
    private int chainedSize;
    private ChunkBuffer head;
    private ChunkBuffer tail;
    private int tailEndExclusive;
    private int tailInitialPosition;
    private ByteBuffer tailMemory = Memory.INSTANCE.m1609getEmptySK3TCg8();
    private int tailPosition;

    public final void setTailPosition(int i) {
        this.tailPosition = i;
    }

    /* JADX INFO: renamed from: setTailMemory-3GNKZMM, reason: not valid java name */
    public final void m1748setTailMemory3GNKZMM(ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        this.tailMemory = byteBuffer;
    }

    public final void setTailInitialPosition(int i) {
        this.tailInitialPosition = i;
    }

    public final void setTailEndExclusive(int i) {
        this.tailEndExclusive = i;
    }

    public final void setTail(ChunkBuffer chunkBuffer) {
        this.tail = chunkBuffer;
    }

    public final void setHead(ChunkBuffer chunkBuffer) {
        this.head = chunkBuffer;
    }

    public final void setChainedSize(int i) {
        this.chainedSize = i;
    }

    public final int getTailPosition() {
        return this.tailPosition;
    }

    /* JADX INFO: renamed from: getTailMemory-SK3TCg8, reason: not valid java name and from getter */
    public final ByteBuffer getTailMemory() {
        return this.tailMemory;
    }

    public final int getTailInitialPosition() {
        return this.tailInitialPosition;
    }

    public final int getTailEndExclusive() {
        return this.tailEndExclusive;
    }

    public final ChunkBuffer getTail() {
        return this.tail;
    }

    public final ChunkBuffer getHead() {
        return this.head;
    }

    public final int getChainedSize() {
        return this.chainedSize;
    }
}
