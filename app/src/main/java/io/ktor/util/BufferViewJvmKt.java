package io.ktor.util;

import io.ktor.utils.io.core.IoBuffer;
import io.ktor.utils.io.core.internal.RequireFailureCapture;
import io.ktor.utils.io.internal.jvm.ErrorsKt;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.WritableByteChannel;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0007\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Ljava/nio/channels/ReadableByteChannel;", "Lio/ktor/utils/io/core/IoBuffer;", "buffer", "", "read", "(Ljava/nio/channels/ReadableByteChannel;Lio/ktor/utils/io/core/IoBuffer;)I", "Ljava/nio/channels/WritableByteChannel;", "write", "(Ljava/nio/channels/WritableByteChannel;Lio/ktor/utils/io/core/IoBuffer;)I"}, k = 2, mv = {1, 4, 1})
public final class BufferViewJvmKt {
    @InternalAPI
    public static final int read(ReadableByteChannel readableByteChannel, IoBuffer ioBuffer) throws IOException {
        Intrinsics.checkNotNullParameter(readableByteChannel, "");
        Intrinsics.checkNotNullParameter(ioBuffer, "");
        IoBuffer ioBuffer2 = ioBuffer;
        if (ioBuffer2.getLimit() - ioBuffer2.getWritePosition() == 0) {
            return 0;
        }
        final int limit = ioBuffer2.getLimit() - ioBuffer2.getWritePosition();
        final int i = 1;
        if (limit <= 0) {
            new RequireFailureCapture() { // from class: io.ktor.util.BufferViewJvmKt$read$$inlined$writeDirect$1
                @Override // io.ktor.utils.io.core.internal.RequireFailureCapture
                public final Void doFail() {
                    StringBuilder sb = new StringBuilder("size ");
                    sb.append(i);
                    sb.append(" is greater than buffer's remaining capacity ");
                    sb.append(limit);
                    throw new IllegalArgumentException(sb.toString());
                }
            }.doFail();
            throw new KotlinNothingValueException();
        }
        ByteBuffer byteBufferDuplicate = ioBuffer.getMemory().duplicate();
        Intrinsics.checkNotNull(byteBufferDuplicate);
        int writePosition = ioBuffer.getWritePosition();
        byteBufferDuplicate.limit(ioBuffer.getLimit());
        byteBufferDuplicate.position(writePosition);
        int i2 = readableByteChannel.read(byteBufferDuplicate);
        int iPosition = byteBufferDuplicate.position() - writePosition;
        if (iPosition < 0 || iPosition > limit) {
            ErrorsKt.wrongBufferPositionChangeError(iPosition, 1);
            throw new KotlinNothingValueException();
        }
        ioBuffer.commitWritten(iPosition);
        return i2;
    }

    @InternalAPI
    public static final int write(WritableByteChannel writableByteChannel, IoBuffer ioBuffer) throws IOException {
        Intrinsics.checkNotNullParameter(writableByteChannel, "");
        Intrinsics.checkNotNullParameter(ioBuffer, "");
        int readPosition = ioBuffer.getReadPosition();
        int writePosition = ioBuffer.getWritePosition();
        ByteBuffer byteBufferDuplicate = ioBuffer.getMemory().duplicate();
        Intrinsics.checkNotNull(byteBufferDuplicate);
        byteBufferDuplicate.limit(writePosition);
        byteBufferDuplicate.position(readPosition);
        int iWrite = writableByteChannel.write(byteBufferDuplicate);
        int iPosition = byteBufferDuplicate.position() - readPosition;
        if (iPosition < 0) {
            ErrorsKt.negativeShiftError(iPosition);
            throw new KotlinNothingValueException();
        }
        if (byteBufferDuplicate.limit() != writePosition) {
            ErrorsKt.limitChangeError();
            throw new KotlinNothingValueException();
        }
        ioBuffer.discard(iPosition);
        return iWrite;
    }
}
