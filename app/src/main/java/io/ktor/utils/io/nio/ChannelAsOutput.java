package io.ktor.utils.io.nio;

import com.appsflyer.AppsFlyerProperties;
import io.ktor.utils.io.bits.MemoryJvmKt;
import io.ktor.utils.io.core.AbstractOutput;
import io.ktor.utils.io.core.internal.ChunkBuffer;
import io.ktor.utils.io.pool.ObjectPool;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u000bJ*\u0010\u0013\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0014ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0006\u001a\u00020\u00058\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lio/ktor/utils/io/nio/ChannelAsOutput;", "Lio/ktor/utils/io/core/AbstractOutput;", "Lio/ktor/utils/io/pool/ObjectPool;", "Lio/ktor/utils/io/core/internal/ChunkBuffer;", "pool", "Ljava/nio/channels/WritableByteChannel;", AppsFlyerProperties.CHANNEL, "<init>", "(Lio/ktor/utils/io/pool/ObjectPool;Ljava/nio/channels/WritableByteChannel;)V", "", "closeDestination", "()V", "Lio/ktor/utils/io/bits/Memory;", "source", "", "offset", "length", "flush-5Mw_xsg", "(Ljava/nio/ByteBuffer;II)V", "flush", "Ljava/nio/channels/WritableByteChannel;", "getChannel", "()Ljava/nio/channels/WritableByteChannel;"}, k = 1, mv = {1, 4, 1})
final class ChannelAsOutput extends AbstractOutput {
    private final WritableByteChannel channel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChannelAsOutput(ObjectPool<ChunkBuffer> objectPool, WritableByteChannel writableByteChannel) {
        super(objectPool);
        Intrinsics.checkNotNullParameter(objectPool, "");
        Intrinsics.checkNotNullParameter(writableByteChannel, "");
        this.channel = writableByteChannel;
    }

    @Override // io.ktor.utils.io.core.AbstractOutput
    /* JADX INFO: renamed from: flush-5Mw_xsg */
    public final void mo1744flush5Mw_xsg(ByteBuffer source, int offset, int length) throws IOException {
        Intrinsics.checkNotNullParameter(source, "");
        ByteBuffer byteBufferSliceSafe = MemoryJvmKt.sliceSafe(source, offset, length);
        while (byteBufferSliceSafe.hasRemaining()) {
            this.channel.write(byteBufferSliceSafe);
        }
    }

    @Override // io.ktor.utils.io.core.AbstractOutput
    public final void closeDestination() {
        this.channel.close();
    }

    public final WritableByteChannel getChannel() {
        return this.channel;
    }
}
