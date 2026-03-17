package io.ktor.utils.io.core;

import io.ktor.utils.io.core.internal.DangerousInternalIoApi;
import io.ktor.utils.io.core.internal.RequireFailureCapture;
import java.io.EOFException;
import java.nio.ByteBuffer;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u0005\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0017\u0018\u0000 R2\u00020\u0001:\u0001RB\u0012\u0012\u0006\u0010\u0003\u001a\u00020\u0002ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u000f\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u000f\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\b2\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\nJ\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0014\u0010\nJ\u000f\u0010\u0015\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0000H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\bH\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\bH\u0000¢\u0006\u0004\b\u001f\u0010\u001eJ\u0017\u0010!\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u0006H\u0000¢\u0006\u0004\b!\u0010\nJ\u0015\u0010#\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\u0006¢\u0006\u0004\b#\u0010\nJ\u0015\u0010%\u001a\u00020\b2\u0006\u0010$\u001a\u00020\u0006¢\u0006\u0004\b%\u0010\nJ\u000f\u0010&\u001a\u00020\bH\u0016¢\u0006\u0004\b&\u0010\u001eJ\r\u0010'\u001a\u00020\b¢\u0006\u0004\b'\u0010\u001eJ\r\u0010(\u001a\u00020\b¢\u0006\u0004\b(\u0010\u001eJ\u0015\u0010(\u001a\u00020\b2\u0006\u0010)\u001a\u00020\u0006¢\u0006\u0004\b(\u0010\nJ\u0017\u0010*\u001a\u00020\b2\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b*\u0010\nJ\u000f\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b,\u0010-J\r\u0010.\u001a\u00020\u0006¢\u0006\u0004\b.\u0010/J\r\u00100\u001a\u00020\u0006¢\u0006\u0004\b0\u0010/J\u0015\u00102\u001a\u00020\b2\u0006\u00101\u001a\u00020\u001a¢\u0006\u0004\b2\u00103R.\u00109\u001a\u0004\u0018\u00010\u00012\b\u00101\u001a\u0004\u0018\u00010\u00018G@GX\u0087\u000e¢\u0006\u0012\u0012\u0004\b8\u0010\u001e\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u0014\u0010;\u001a\u00020:8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u001a\u0010=\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010/R\u0012\u0010\"\u001a\u00020\u00068Ç\u0002¢\u0006\u0006\u001a\u0004\b@\u0010/R$\u0010)\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u00068G@CX\u0086\u000e¢\u0006\f\u001a\u0004\bA\u0010/\"\u0004\bB\u0010\nR\u001d\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004ø\u0001\u0001¢\u0006\f\n\u0004\b\u0003\u0010C\u001a\u0004\bD\u0010ER$\u0010H\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u00068G@CX\u0086\u000e¢\u0006\f\u001a\u0004\bF\u0010/\"\u0004\bG\u0010\nR\u0012\u0010J\u001a\u00020\u00068Ç\u0002¢\u0006\u0006\u001a\u0004\bI\u0010/R$\u0010$\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u00068G@CX\u0086\u000e¢\u0006\f\u001a\u0004\bK\u0010/\"\u0004\bL\u0010\nR$\u0010O\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u00068G@CX\u0086\u000e¢\u0006\f\u001a\u0004\bM\u0010/\"\u0004\bN\u0010\nR\u0012\u0010Q\u001a\u00020\u00068Ç\u0002¢\u0006\u0006\u001a\u0004\bP\u0010/\u0082\u0002\b\n\u0002\b\u0019\n\u0002\b!"}, d2 = {"Lio/ktor/utils/io/core/Buffer;", "", "Lio/ktor/utils/io/bits/Memory;", "memory", "<init>", "(Ljava/nio/ByteBuffer;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "count", "", "commitWritten", "(I)V", "position", "", "commitWrittenUntilIndex", "(I)Z", "discard", "(I)I", "", "(J)J", "discardExact", "discardUntilIndex$ktor_io", "duplicate", "()Lio/ktor/utils/io/core/Buffer;", "copy", "duplicateTo", "(Lio/ktor/utils/io/core/Buffer;)V", "", "readByte", "()B", "releaseEndGap$ktor_io", "()V", "releaseGaps$ktor_io", "newReadPosition", "releaseStartGap$ktor_io", "endGap", "reserveEndGap", "startGap", "reserveStartGap", "reset", "resetForRead", "resetForWrite", "limit", "rewind", "", "toString", "()Ljava/lang/String;", "tryPeekByte", "()I", "tryReadByte", "value", "writeByte", "(B)V", "getAttachment", "()Ljava/lang/Object;", "setAttachment", "(Ljava/lang/Object;)V", "getAttachment$annotations", "attachment", "Lio/ktor/utils/io/core/BufferSharedState;", "bufferState", "Lio/ktor/utils/io/core/BufferSharedState;", "capacity", "I", "getCapacity", "getEndGap", "getLimit", "setLimit", "Ljava/nio/ByteBuffer;", "getMemory-SK3TCg8", "()Ljava/nio/ByteBuffer;", "getReadPosition", "setReadPosition", "readPosition", "getReadRemaining", "readRemaining", "getStartGap", "setStartGap", "getWritePosition", "setWritePosition", "writePosition", "getWriteRemaining", "writeRemaining", "Companion"}, k = 1, mv = {1, 4, 1})
@DangerousInternalIoApi
public class Buffer {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int ReservedSize = 8;
    private final BufferSharedState bufferState;
    private final int capacity;
    private final ByteBuffer memory;

    @Deprecated(message = "Will be removed. Inherit Buffer and add required fields instead.")
    @ExperimentalIoApi
    public static /* synthetic */ void getAttachment$annotations() {
    }

    private Buffer(ByteBuffer byteBuffer) {
        this.memory = byteBuffer;
        this.bufferState = new BufferSharedState(byteBuffer.limit());
        this.capacity = byteBuffer.limit();
    }

    public /* synthetic */ Buffer(ByteBuffer byteBuffer, DefaultConstructorMarker defaultConstructorMarker) {
        this(byteBuffer);
    }

    public final int getReadPosition() {
        return this.bufferState.getReadPosition();
    }

    public final void setReadPosition(int i) {
        this.bufferState.setReadPosition(i);
    }

    public final int getWritePosition() {
        return this.bufferState.getWritePosition();
    }

    public final void setWritePosition(int i) {
        this.bufferState.setWritePosition(i);
    }

    public final int getStartGap() {
        return this.bufferState.getStartGap();
    }

    private final void setStartGap(int i) {
        this.bufferState.setStartGap(i);
    }

    public final int getLimit() {
        return this.bufferState.getLimit();
    }

    public final void setLimit(int i) {
        this.bufferState.setLimit(i);
    }

    public final int getEndGap() {
        return getCapacity() - getLimit();
    }

    public final int getReadRemaining() {
        return getWritePosition() - getReadPosition();
    }

    public final int getWriteRemaining() {
        return getLimit() - getWritePosition();
    }

    public final Object getAttachment() {
        return this.bufferState.getAttachment();
    }

    public final void setAttachment(Object obj) {
        this.bufferState.setAttachment(obj);
    }

    public final void discardExact(int count) {
        if (count == 0) {
            return;
        }
        int readPosition = getReadPosition() + count;
        if (count < 0 || readPosition > getWritePosition()) {
            BufferKt.discardFailed(count, getWritePosition() - getReadPosition());
            throw new KotlinNothingValueException();
        }
        setReadPosition(readPosition);
    }

    @DangerousInternalIoApi
    public final void commitWritten(int count) {
        int writePosition = getWritePosition() + count;
        if (count < 0 || writePosition > getLimit()) {
            BufferKt.commitWrittenFailed(count, getLimit() - getWritePosition());
            throw new KotlinNothingValueException();
        }
        setWritePosition(writePosition);
    }

    public final boolean commitWrittenUntilIndex(int position) {
        int limit = getLimit();
        if (position < getWritePosition()) {
            BufferKt.commitWrittenFailed(position - getWritePosition(), getLimit() - getWritePosition());
            throw new KotlinNothingValueException();
        }
        if (position < limit) {
            setWritePosition(position);
            return true;
        }
        if (position == limit) {
            setWritePosition(position);
            return false;
        }
        BufferKt.commitWrittenFailed(position - getWritePosition(), getLimit() - getWritePosition());
        throw new KotlinNothingValueException();
    }

    public final void discardUntilIndex$ktor_io(int position) {
        if (position < 0 || position > getWritePosition()) {
            BufferKt.discardFailed(position - getReadPosition(), getWritePosition() - getReadPosition());
            throw new KotlinNothingValueException();
        }
        if (getReadPosition() != position) {
            setReadPosition(position);
        }
    }

    public static /* synthetic */ void rewind$default(Buffer buffer, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: rewind");
        }
        if ((i2 & 1) != 0) {
            i = buffer.getReadPosition() - buffer.getStartGap();
        }
        buffer.rewind(i);
    }

    public final void rewind(int count) {
        int readPosition = getReadPosition() - count;
        if (readPosition < getStartGap()) {
            BufferKt.rewindFailed(count, getReadPosition() - getStartGap());
            throw new KotlinNothingValueException();
        }
        setReadPosition(readPosition);
    }

    public final void reserveStartGap(final int startGap) {
        if (startGap >= 0) {
            if (getReadPosition() >= startGap) {
                setStartGap(startGap);
                return;
            }
            if (getReadPosition() == getWritePosition()) {
                if (startGap > getLimit()) {
                    BufferKt.startGapReservationFailedDueToLimit(this, startGap);
                    throw new KotlinNothingValueException();
                }
                setWritePosition(startGap);
                setReadPosition(startGap);
                setStartGap(startGap);
                return;
            }
            BufferKt.startGapReservationFailed(this, startGap);
            throw new KotlinNothingValueException();
        }
        new RequireFailureCapture() { // from class: io.ktor.utils.io.core.Buffer$reserveStartGap$$inlined$require$1
            @Override // io.ktor.utils.io.core.internal.RequireFailureCapture
            public final Void doFail() {
                StringBuilder sb = new StringBuilder("startGap shouldn't be negative: ");
                sb.append(startGap);
                throw new IllegalArgumentException(sb.toString());
            }
        }.doFail();
        throw new KotlinNothingValueException();
    }

    public final void reserveEndGap(final int endGap) {
        if (endGap >= 0) {
            int i = this.capacity - endGap;
            if (i >= getWritePosition()) {
                setLimit(i);
                return;
            }
            if (i < 0) {
                BufferKt.endGapReservationFailedDueToCapacity(this, endGap);
            }
            if (i < getStartGap()) {
                BufferKt.endGapReservationFailedDueToStartGap(this, endGap);
            }
            if (getReadPosition() == getWritePosition()) {
                setLimit(i);
                setReadPosition(i);
                setWritePosition(i);
                return;
            }
            BufferKt.endGapReservationFailedDueToContent(this, endGap);
            return;
        }
        new RequireFailureCapture() { // from class: io.ktor.utils.io.core.Buffer$reserveEndGap$$inlined$require$1
            @Override // io.ktor.utils.io.core.internal.RequireFailureCapture
            public final Void doFail() {
                StringBuilder sb = new StringBuilder("endGap shouldn't be negative: ");
                sb.append(endGap);
                throw new IllegalArgumentException(sb.toString());
            }
        }.doFail();
        throw new KotlinNothingValueException();
    }

    public final void resetForRead() {
        setStartGap(0);
        setReadPosition(0);
        setWritePosition(this.capacity);
    }

    public final void resetForWrite() {
        resetForWrite(this.capacity - getStartGap());
    }

    public final void resetForWrite(int limit) {
        int startGap = getStartGap();
        setReadPosition(startGap);
        setWritePosition(startGap);
        setLimit(limit);
    }

    public final void releaseGaps$ktor_io() {
        releaseStartGap$ktor_io(0);
        releaseEndGap$ktor_io();
    }

    public final void releaseEndGap$ktor_io() {
        setLimit(this.capacity);
    }

    public final void releaseStartGap$ktor_io(final int newReadPosition) {
        if (newReadPosition >= 0) {
            if (newReadPosition <= getReadPosition()) {
                setReadPosition(newReadPosition);
                if (getStartGap() > newReadPosition) {
                    setStartGap(newReadPosition);
                    return;
                }
                return;
            }
            new RequireFailureCapture() { // from class: io.ktor.utils.io.core.Buffer$releaseStartGap$$inlined$require$2
                @Override // io.ktor.utils.io.core.internal.RequireFailureCapture
                public final Void doFail() {
                    StringBuilder sb = new StringBuilder("newReadPosition shouldn't be ahead of the read position: ");
                    sb.append(newReadPosition);
                    sb.append(" > ");
                    sb.append(this.this$0.getReadPosition());
                    throw new IllegalArgumentException(sb.toString());
                }
            }.doFail();
            throw new KotlinNothingValueException();
        }
        new RequireFailureCapture() { // from class: io.ktor.utils.io.core.Buffer$releaseStartGap$$inlined$require$1
            @Override // io.ktor.utils.io.core.internal.RequireFailureCapture
            public final Void doFail() {
                StringBuilder sb = new StringBuilder("newReadPosition shouldn't be negative: ");
                sb.append(newReadPosition);
                throw new IllegalArgumentException(sb.toString());
            }
        }.doFail();
        throw new KotlinNothingValueException();
    }

    protected void duplicateTo(Buffer copy) {
        Intrinsics.checkNotNullParameter(copy, "");
        copy.setLimit(getLimit());
        copy.setStartGap(getStartGap());
        copy.setReadPosition(getReadPosition());
        copy.setWritePosition(getWritePosition());
    }

    /* JADX INFO: renamed from: duplicate */
    public Buffer makeView() {
        Buffer buffer = new Buffer(this.memory, null);
        buffer.duplicateTo(buffer);
        return buffer;
    }

    public final int tryPeekByte() {
        int readPosition = getReadPosition();
        if (readPosition == getWritePosition()) {
            return -1;
        }
        return this.memory.get(readPosition) & 255;
    }

    public final int tryReadByte() {
        int readPosition = getReadPosition();
        if (readPosition == getWritePosition()) {
            return -1;
        }
        setReadPosition(readPosition + 1);
        return this.memory.get(readPosition) & 255;
    }

    public final byte readByte() throws EOFException {
        int readPosition = getReadPosition();
        if (readPosition == getWritePosition()) {
            throw new EOFException("No readable bytes available.");
        }
        setReadPosition(readPosition + 1);
        return this.memory.get(readPosition);
    }

    public final void writeByte(byte value) {
        int writePosition = getWritePosition();
        if (writePosition == getLimit()) {
            throw new InsufficientSpaceException("No free space in the buffer to write a byte");
        }
        this.memory.put(writePosition, value);
        setWritePosition(writePosition + 1);
    }

    public void reset() {
        releaseGaps$ktor_io();
        resetForWrite();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Buffer(");
        sb.append(getWritePosition() - getReadPosition());
        sb.append(" used, ");
        sb.append(getLimit() - getWritePosition());
        sb.append(" free, ");
        sb.append(getStartGap() + (getCapacity() - getLimit()));
        sb.append(" reserved of ");
        sb.append(this.capacity);
        sb.append(')');
        return sb.toString();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\b\u001a\u00020\u00048G¢\u0006\f\u0012\u0004\b\u0007\u0010\u0003\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087T¢\u0006\f\n\u0004\b\n\u0010\u000b\u0012\u0004\b\f\u0010\u0003"}, d2 = {"Lio/ktor/utils/io/core/Buffer$Companion;", "", "<init>", "()V", "Lio/ktor/utils/io/core/Buffer;", "getEmpty", "()Lio/ktor/utils/io/core/Buffer;", "getEmpty$annotations", "Empty", "", "ReservedSize", "I", "getReservedSize$annotations"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        public static /* synthetic */ void getEmpty$annotations() {
        }

        @DangerousInternalIoApi
        public static /* synthetic */ void getReservedSize$annotations() {
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Buffer getEmpty() {
            return IoBuffer.INSTANCE.getEmpty();
        }
    }

    public static /* synthetic */ void discardExact$default(Buffer buffer, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: discardExact");
        }
        if ((i2 & 1) != 0) {
            i = buffer.getWritePosition() - buffer.getReadPosition();
        }
        buffer.discardExact(i);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Use discardExact instead.")
    public final int discard(int count) {
        int iMin = Math.min(count, getWritePosition() - getReadPosition());
        discardExact(iMin);
        return iMin;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Use discardExact instead.")
    public final long discard(long count) {
        int iMin = (int) Math.min(count, getWritePosition() - getReadPosition());
        discardExact(iMin);
        return iMin;
    }

    /* JADX INFO: renamed from: getMemory-SK3TCg8, reason: from getter */
    public final ByteBuffer getMemory() {
        return this.memory;
    }

    public final int getCapacity() {
        return this.capacity;
    }
}
