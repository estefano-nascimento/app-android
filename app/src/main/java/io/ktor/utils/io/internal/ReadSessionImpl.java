package io.ktor.utils.io.internal;

import com.appsflyer.AppsFlyerProperties;
import io.ktor.utils.io.ByteBufferChannel;
import io.ktor.utils.io.SuspendableReadSession;
import io.ktor.utils.io.core.IoBuffer;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00068WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0016\u0010\u001a\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001c\u001a\u00020\u000e8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lio/ktor/utils/io/internal/ReadSessionImpl;", "Lio/ktor/utils/io/SuspendableReadSession;", "Lio/ktor/utils/io/ByteBufferChannel;", AppsFlyerProperties.CHANNEL, "<init>", "(Lio/ktor/utils/io/ByteBufferChannel;)V", "", "atLeast", "", "await", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "completed", "()V", "Lio/ktor/utils/io/core/IoBuffer;", "newView", "(Lio/ktor/utils/io/core/IoBuffer;)V", "n", "discard", "(I)I", "request", "(I)Lio/ktor/utils/io/core/IoBuffer;", "getAvailableForRead", "()I", "availableForRead", "Lio/ktor/utils/io/ByteBufferChannel;", "lastAvailable", "I", "lastView", "Lio/ktor/utils/io/core/IoBuffer;"}, k = 1, mv = {1, 4, 1})
public final class ReadSessionImpl implements SuspendableReadSession {
    private final ByteBufferChannel channel;
    private int lastAvailable;
    private IoBuffer lastView;

    public ReadSessionImpl(ByteBufferChannel byteBufferChannel) {
        Intrinsics.checkNotNullParameter(byteBufferChannel, "");
        this.channel = byteBufferChannel;
        this.lastView = IoBuffer.INSTANCE.getEmpty();
    }

    public final void completed() {
        completed(IoBuffer.INSTANCE.getEmpty());
    }

    private final void completed(IoBuffer newView) {
        int i = this.lastAvailable;
        IoBuffer ioBuffer = this.lastView;
        int writePosition = i - (ioBuffer.getWritePosition() - ioBuffer.getReadPosition());
        if (writePosition > 0) {
            this.channel.consumed(writePosition);
        }
        this.lastView = newView;
        IoBuffer ioBuffer2 = newView;
        this.lastAvailable = ioBuffer2.getWritePosition() - ioBuffer2.getReadPosition();
    }

    @Override // io.ktor.utils.io.ReadSession
    public final int getAvailableForRead() {
        return this.channel.getAvailableForRead();
    }

    @Override // io.ktor.utils.io.ReadSession
    public final int discard(int n) {
        completed();
        int iMin = Math.min(getAvailableForRead(), n);
        this.channel.consumed(iMin);
        return iMin;
    }

    @Override // io.ktor.utils.io.ReadSession
    public final IoBuffer request(int atLeast) {
        ByteBuffer byteBufferRequest = this.channel.request(0, atLeast);
        if (byteBufferRequest == null) {
            return null;
        }
        IoBuffer ioBuffer = new IoBuffer(byteBufferRequest);
        ioBuffer.resetForRead();
        completed(ioBuffer);
        return ioBuffer;
    }

    @Override // io.ktor.utils.io.SuspendableReadSession
    public final Object await(int i, Continuation<? super Boolean> continuation) {
        completed();
        return this.channel.awaitAtLeast(i, continuation);
    }
}
