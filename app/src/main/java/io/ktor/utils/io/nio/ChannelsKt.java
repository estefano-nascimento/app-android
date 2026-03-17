package io.ktor.utils.io.nio;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.ktor.utils.io.bits.Memory;
import io.ktor.utils.io.bits.MemoryJvmKt;
import io.ktor.utils.io.core.Buffer;
import io.ktor.utils.io.core.BytePacketBuilder;
import io.ktor.utils.io.core.ByteReadPacket;
import io.ktor.utils.io.core.IoBuffer;
import io.ktor.utils.io.core.PacketJVMKt;
import io.ktor.utils.io.core.StringsKt;
import io.ktor.utils.io.core.internal.ChunkBuffer;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.WritableByteChannel;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\u001a0\u0010\b\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001b\u0010\b\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\b\u0010\u000b\u001a\u001b\u0010\b\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\n\u001a\u00020\fH\u0007¢\u0006\u0004\b\b\u0010\r\u001a\u0019\u0010\u0011\u001a\u00020\u0010*\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0019\u0010\u0013\u001a\u00020\u0010*\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0012\u001a\u0019\u0010\u0014\u001a\u00020\u0010*\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0012\u001a#\u0010\u0017\u001a\u00020\u0010*\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a0\u0010\u001e\u001a\u00020\u0003*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00012\b\b\u0002\u0010\u001b\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001b\u0010\u001e\u001a\u00020\u0003*\u00020\u00192\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u001b\u0010\u001e\u001a\u00020\u0003*\u00020\u00192\u0006\u0010\n\u001a\u00020\fH\u0007¢\u0006\u0004\b\u001e\u0010 \u001a,\u0010&\u001a\u0004\u0018\u00010\u0010*\u00020\u00192\u0017\u0010%\u001a\u0013\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#0!¢\u0006\u0002\b$¢\u0006\u0004\b&\u0010'\u001a\u0019\u0010&\u001a\u00020)*\u00020\u00192\u0006\u0010(\u001a\u00020\u0010¢\u0006\u0004\b&\u0010*\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Ljava/nio/channels/ReadableByteChannel;", "Lio/ktor/utils/io/bits/Memory;", FirebaseAnalytics.Param.DESTINATION, "", "destinationOffset", "maxLength", "read-r2lQqvc", "(Ljava/nio/channels/ReadableByteChannel;Ljava/nio/ByteBuffer;II)I", "read", "Lio/ktor/utils/io/core/Buffer;", "buffer", "(Ljava/nio/channels/ReadableByteChannel;Lio/ktor/utils/io/core/Buffer;)I", "Lio/ktor/utils/io/core/IoBuffer;", "(Ljava/nio/channels/ReadableByteChannel;Lio/ktor/utils/io/core/IoBuffer;)I", "", "n", "Lio/ktor/utils/io/core/ByteReadPacket;", "readPacketAtLeast", "(Ljava/nio/channels/ReadableByteChannel;J)Lio/ktor/utils/io/core/ByteReadPacket;", "readPacketAtMost", "readPacketExact", "min", "max", "readPacketImpl", "(Ljava/nio/channels/ReadableByteChannel;JJ)Lio/ktor/utils/io/core/ByteReadPacket;", "Ljava/nio/channels/WritableByteChannel;", "source", "sourceOffset", "write-XQjEsr4", "(Ljava/nio/channels/WritableByteChannel;Ljava/nio/ByteBuffer;II)I", "write", "(Ljava/nio/channels/WritableByteChannel;Lio/ktor/utils/io/core/Buffer;)I", "(Ljava/nio/channels/WritableByteChannel;Lio/ktor/utils/io/core/IoBuffer;)I", "Lkotlin/Function1;", "Lio/ktor/utils/io/core/BytePacketBuilder;", "", "Lkotlin/ExtensionFunctionType;", "builder", "writePacket", "(Ljava/nio/channels/WritableByteChannel;Lkotlin/jvm/functions/Function1;)Lio/ktor/utils/io/core/ByteReadPacket;", TtmlNode.TAG_P, "", "(Ljava/nio/channels/WritableByteChannel;Lio/ktor/utils/io/core/ByteReadPacket;)Z"}, k = 2, mv = {1, 4, 1})
public final class ChannelsKt {
    public static final boolean writePacket(WritableByteChannel writableByteChannel, ByteReadPacket byteReadPacket) {
        int iWrite;
        Intrinsics.checkNotNullParameter(writableByteChannel, "");
        Intrinsics.checkNotNullParameter(byteReadPacket, "");
        do {
            try {
                ByteReadPacket byteReadPacket2 = byteReadPacket;
                ChunkBuffer chunkBufferPrepareRead = byteReadPacket2.prepareRead(1);
                if (chunkBufferPrepareRead == null) {
                    StringsKt.prematureEndOfStream(1);
                    throw new KotlinNothingValueException();
                }
                int readPosition = chunkBufferPrepareRead.getReadPosition();
                try {
                    ChunkBuffer chunkBuffer = chunkBufferPrepareRead;
                    ByteBuffer memory = chunkBuffer.getMemory();
                    int readPosition2 = chunkBuffer.getReadPosition();
                    int writePosition = chunkBuffer.getWritePosition() - readPosition2;
                    ByteBuffer byteBufferM1603sliceSK3TCg8 = Memory.m1603sliceSK3TCg8(memory, readPosition2, writePosition);
                    iWrite = writableByteChannel.write(byteBufferM1603sliceSK3TCg8);
                    if (byteBufferM1603sliceSK3TCg8.limit() != writePosition) {
                        throw new IllegalStateException("Buffer's limit change is not allowed".toString());
                    }
                    chunkBuffer.discardExact(byteBufferM1603sliceSK3TCg8.position());
                    int readPosition3 = chunkBufferPrepareRead.getReadPosition();
                    if (readPosition3 < readPosition) {
                        throw new IllegalStateException("Buffer's position shouldn't be rewinded");
                    }
                    if (readPosition3 == chunkBufferPrepareRead.getWritePosition()) {
                        byteReadPacket2.ensureNext(chunkBufferPrepareRead);
                    } else {
                        byteReadPacket2.setHeadPosition(readPosition3);
                    }
                    if (byteReadPacket.isEmpty()) {
                        return true;
                    }
                } catch (Throwable th) {
                    int readPosition4 = chunkBufferPrepareRead.getReadPosition();
                    if (readPosition4 < readPosition) {
                        throw new IllegalStateException("Buffer's position shouldn't be rewinded");
                    }
                    if (readPosition4 == chunkBufferPrepareRead.getWritePosition()) {
                        byteReadPacket2.ensureNext(chunkBufferPrepareRead);
                    } else {
                        byteReadPacket2.setHeadPosition(readPosition4);
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                byteReadPacket.release();
                throw th2;
            }
        } while (iWrite != 0);
        return false;
    }

    public static final ByteReadPacket readPacketExact(ReadableByteChannel readableByteChannel, long j) {
        Intrinsics.checkNotNullParameter(readableByteChannel, "");
        return readPacketImpl(readableByteChannel, j, j);
    }

    public static final ByteReadPacket readPacketAtLeast(ReadableByteChannel readableByteChannel, long j) {
        Intrinsics.checkNotNullParameter(readableByteChannel, "");
        return readPacketImpl(readableByteChannel, j, Long.MAX_VALUE);
    }

    public static final ByteReadPacket readPacketAtMost(ReadableByteChannel readableByteChannel, long j) {
        Intrinsics.checkNotNullParameter(readableByteChannel, "");
        return readPacketImpl(readableByteChannel, 1L, j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        return new io.ktor.utils.io.core.ByteReadPacket(r9, r7);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final io.ktor.utils.io.core.ByteReadPacket readPacketImpl(java.nio.channels.ReadableByteChannel r17, long r18, long r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 299
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.nio.ChannelsKt.readPacketImpl(java.nio.channels.ReadableByteChannel, long, long):io.ktor.utils.io.core.ByteReadPacket");
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public static final /* synthetic */ int read(ReadableByteChannel readableByteChannel, IoBuffer ioBuffer) {
        Intrinsics.checkNotNullParameter(readableByteChannel, "");
        Intrinsics.checkNotNullParameter(ioBuffer, "");
        IoBuffer ioBuffer2 = ioBuffer;
        if (ioBuffer2.getLimit() - ioBuffer2.getWritePosition() == 0) {
            return 0;
        }
        return readableByteChannel.read(ioBuffer.getWriteBuffer());
    }

    /* JADX INFO: renamed from: read-r2lQqvc, reason: not valid java name */
    public static final int m1864readr2lQqvc(ReadableByteChannel readableByteChannel, ByteBuffer byteBuffer, int i, int i2) {
        Intrinsics.checkNotNullParameter(readableByteChannel, "");
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        return readableByteChannel.read(MemoryJvmKt.sliceSafe(byteBuffer, i, i2));
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public static final /* synthetic */ int write(WritableByteChannel writableByteChannel, IoBuffer ioBuffer) {
        Intrinsics.checkNotNullParameter(writableByteChannel, "");
        Intrinsics.checkNotNullParameter(ioBuffer, "");
        return writableByteChannel.write(ioBuffer.getReadBuffer());
    }

    /* JADX INFO: renamed from: write-XQjEsr4, reason: not valid java name */
    public static final int m1866writeXQjEsr4(WritableByteChannel writableByteChannel, ByteBuffer byteBuffer, int i, int i2) {
        Intrinsics.checkNotNullParameter(writableByteChannel, "");
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        return writableByteChannel.write(MemoryJvmKt.sliceSafe(byteBuffer, i, i2));
    }

    public static final ByteReadPacket writePacket(WritableByteChannel writableByteChannel, Function1<? super BytePacketBuilder, Unit> function1) {
        Intrinsics.checkNotNullParameter(writableByteChannel, "");
        Intrinsics.checkNotNullParameter(function1, "");
        BytePacketBuilder BytePacketBuilder = PacketJVMKt.BytePacketBuilder(0);
        try {
            function1.invoke(BytePacketBuilder);
            ByteReadPacket byteReadPacketBuild = BytePacketBuilder.build();
            try {
                if (writePacket(writableByteChannel, byteReadPacketBuild)) {
                    return null;
                }
                return byteReadPacketBuild;
            } catch (Throwable th) {
                byteReadPacketBuild.release();
                throw th;
            }
        } catch (Throwable th2) {
            BytePacketBuilder.release();
            throw th2;
        }
    }

    @Deprecated(message = "Use read(Memory) instead.")
    public static final int read(ReadableByteChannel readableByteChannel, Buffer buffer) throws IOException {
        Intrinsics.checkNotNullParameter(readableByteChannel, "");
        Intrinsics.checkNotNullParameter(buffer, "");
        if (buffer.getLimit() - buffer.getWritePosition() == 0) {
            return 0;
        }
        ByteBuffer memory = buffer.getMemory();
        int writePosition = buffer.getWritePosition();
        int i = readableByteChannel.read(MemoryJvmKt.sliceSafe(memory, writePosition, buffer.getLimit() - writePosition));
        if (i == -1) {
            return -1;
        }
        buffer.commitWritten(i);
        return i;
    }

    /* JADX INFO: renamed from: read-r2lQqvc$default, reason: not valid java name */
    public static /* synthetic */ int m1865readr2lQqvc$default(ReadableByteChannel readableByteChannel, ByteBuffer byteBuffer, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = byteBuffer.limit() - i;
        }
        return m1864readr2lQqvc(readableByteChannel, byteBuffer, i, i2);
    }

    @Deprecated(message = "Use write(Memory) instead.")
    public static final int write(WritableByteChannel writableByteChannel, Buffer buffer) throws IOException {
        Intrinsics.checkNotNullParameter(writableByteChannel, "");
        Intrinsics.checkNotNullParameter(buffer, "");
        ByteBuffer memory = buffer.getMemory();
        int readPosition = buffer.getReadPosition();
        int iWrite = writableByteChannel.write(MemoryJvmKt.sliceSafe(memory, readPosition, buffer.getWritePosition() - readPosition));
        buffer.discardExact(iWrite);
        return iWrite;
    }

    /* JADX INFO: renamed from: write-XQjEsr4$default, reason: not valid java name */
    public static /* synthetic */ int m1867writeXQjEsr4$default(WritableByteChannel writableByteChannel, ByteBuffer byteBuffer, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = byteBuffer.limit() - i;
        }
        return m1866writeXQjEsr4(writableByteChannel, byteBuffer, i, i2);
    }
}
