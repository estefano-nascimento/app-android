package io.ktor.utils.io.core;

import io.ktor.http.ContentDisposition;
import io.ktor.utils.io.bits.Memory;
import io.ktor.utils.io.core.internal.DangerousInternalIoApi;
import java.io.EOFException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u001a\u001f\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001f\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\u0005\u001a\u001f\u0010\t\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\t\u0010\u0005\u001a\u0014\u0010\f\u001a\u00020\u000b*\u00020\nH\u0086\b¢\u0006\u0004\b\f\u0010\r\u001a\u0014\u0010\u000e\u001a\u00020\u000b*\u00020\nH\u0086\b¢\u0006\u0004\b\u000e\u0010\r\u001a\u001b\u0010\u0011\u001a\u00020\u0010*\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001b\u0010\u0013\u001a\u00020\u0010*\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0013\u0010\u0012\u001a\u001b\u0010\u0014\u001a\u00020\u0010*\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0014\u0010\u0012\u001aS\u0010\u0019\u001a\u00020\u0000*\u00020\n2-\u0010\u0018\u001a)\u0012\t\u0012\u00070\u0016¢\u0006\u0002\b\u0017\u0012\t\u0012\u00070\u0000¢\u0006\u0002\b\u0017\u0012\t\u0012\u00070\u0000¢\u0006\u0002\b\u0017\u0012\u0004\u0012\u00020\u00000\u0015H\u0087\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001b\u0010\u001c\u001a\u00020\u0010*\u00020\n2\u0006\u0010\u001b\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u001c\u0010\u0012\u001a\u001b\u0010\u001e\u001a\u00020\u0003*\u00020\n2\u0006\u0010\u001d\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u001b\u0010 \u001a\u00020\u0003*\u00020\n2\u0006\u0010\u001d\u001a\u00020\u0000H\u0000¢\u0006\u0004\b \u0010\u001f\u001aS\u0010!\u001a\u00020\u0000*\u00020\n2-\u0010\u0018\u001a)\u0012\t\u0012\u00070\u0016¢\u0006\u0002\b\u0017\u0012\t\u0012\u00070\u0000¢\u0006\u0002\b\u0017\u0012\t\u0012\u00070\u0000¢\u0006\u0002\b\u0017\u0012\u0004\u0012\u00020\u00000\u0015H\u0087\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b!\u0010\u001a\u0082\u0002\u0007\n\u0005\b\u009920\u0001"}, d2 = {"", "count", "writeRemaining", "", "commitWrittenFailed", "(II)Ljava/lang/Void;", "readRemaining", "discardFailed", "rewindRemaining", "rewindFailed", "Lio/ktor/utils/io/core/Buffer;", "", "canRead", "(Lio/ktor/utils/io/core/Buffer;)Z", "canWrite", "endGap", "", "endGapReservationFailedDueToCapacity", "(Lio/ktor/utils/io/core/Buffer;I)V", "endGapReservationFailedDueToContent", "endGapReservationFailedDueToStartGap", "Lkotlin/Function3;", "Lio/ktor/utils/io/bits/Memory;", "Lkotlin/ParameterName;", "block", "read", "(Lio/ktor/utils/io/core/Buffer;Lkotlin/jvm/functions/Function3;)I", ContentDisposition.Parameters.Size, "restoreStartGap", "startGap", "startGapReservationFailed", "(Lio/ktor/utils/io/core/Buffer;I)Ljava/lang/Void;", "startGapReservationFailedDueToLimit", "write"}, k = 2, mv = {1, 4, 1})
public final class BufferKt {
    public static final boolean canRead(Buffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "");
        return buffer.getWritePosition() > buffer.getReadPosition();
    }

    public static final boolean canWrite(Buffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "");
        return buffer.getLimit() > buffer.getWritePosition();
    }

    @DangerousInternalIoApi
    public static final int read(Buffer buffer, Function3<? super Memory, ? super Integer, ? super Integer, Integer> function3) {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(function3, "");
        int iIntValue = function3.invoke(Memory.m1592boximpl(buffer.getMemory()), Integer.valueOf(buffer.getReadPosition()), Integer.valueOf(buffer.getWritePosition())).intValue();
        buffer.discardExact(iIntValue);
        return iIntValue;
    }

    @DangerousInternalIoApi
    public static final int write(Buffer buffer, Function3<? super Memory, ? super Integer, ? super Integer, Integer> function3) {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(function3, "");
        int iIntValue = function3.invoke(Memory.m1592boximpl(buffer.getMemory()), Integer.valueOf(buffer.getWritePosition()), Integer.valueOf(buffer.getLimit())).intValue();
        buffer.commitWritten(iIntValue);
        return iIntValue;
    }

    public static final Void discardFailed(int i, int i2) {
        StringBuilder sb = new StringBuilder("Unable to discard ");
        sb.append(i);
        sb.append(" bytes: only ");
        sb.append(i2);
        sb.append(" available for reading");
        throw new EOFException(sb.toString());
    }

    public static final Void commitWrittenFailed(int i, int i2) {
        StringBuilder sb = new StringBuilder("Unable to discard ");
        sb.append(i);
        sb.append(" bytes: only ");
        sb.append(i2);
        sb.append(" available for writing");
        throw new EOFException(sb.toString());
    }

    public static final Void rewindFailed(int i, int i2) {
        StringBuilder sb = new StringBuilder("Unable to rewind ");
        sb.append(i);
        sb.append(" bytes: only ");
        sb.append(i2);
        sb.append(" could be rewinded");
        throw new IllegalArgumentException(sb.toString());
    }

    public static final Void startGapReservationFailedDueToLimit(Buffer buffer, int i) {
        Intrinsics.checkNotNullParameter(buffer, "");
        if (i > buffer.getCapacity()) {
            StringBuilder sb = new StringBuilder("Start gap ");
            sb.append(i);
            sb.append(" is bigger than the capacity ");
            sb.append(buffer.getCapacity());
            throw new IllegalArgumentException(sb.toString());
        }
        StringBuilder sb2 = new StringBuilder("Unable to reserve ");
        sb2.append(i);
        sb2.append(" start gap: there are already ");
        sb2.append(buffer.getCapacity() - buffer.getLimit());
        sb2.append(" bytes reserved in the end");
        throw new IllegalStateException(sb2.toString());
    }

    public static final Void startGapReservationFailed(Buffer buffer, int i) {
        Intrinsics.checkNotNullParameter(buffer, "");
        StringBuilder sb = new StringBuilder("Unable to reserve ");
        sb.append(i);
        sb.append(" start gap: there are already ");
        sb.append(buffer.getWritePosition() - buffer.getReadPosition());
        sb.append(" content bytes starting at offset ");
        sb.append(buffer.getReadPosition());
        throw new IllegalStateException(sb.toString());
    }

    public static final void endGapReservationFailedDueToCapacity(Buffer buffer, int i) {
        Intrinsics.checkNotNullParameter(buffer, "");
        StringBuilder sb = new StringBuilder("End gap ");
        sb.append(i);
        sb.append(" is too big: capacity is ");
        sb.append(buffer.getCapacity());
        throw new IllegalArgumentException(sb.toString());
    }

    public static final void endGapReservationFailedDueToStartGap(Buffer buffer, int i) {
        Intrinsics.checkNotNullParameter(buffer, "");
        StringBuilder sb = new StringBuilder("End gap ");
        sb.append(i);
        sb.append(" is too big: there are already ");
        sb.append(buffer.getStartGap());
        sb.append(" bytes reserved in the beginning");
        throw new IllegalArgumentException(sb.toString());
    }

    public static final void endGapReservationFailedDueToContent(Buffer buffer, int i) {
        Intrinsics.checkNotNullParameter(buffer, "");
        StringBuilder sb = new StringBuilder("Unable to reserve end gap ");
        sb.append(i);
        sb.append(": there are already ");
        sb.append(buffer.getWritePosition() - buffer.getReadPosition());
        sb.append(" content bytes at offset ");
        sb.append(buffer.getReadPosition());
        throw new IllegalArgumentException(sb.toString());
    }

    public static final void restoreStartGap(Buffer buffer, int i) {
        Intrinsics.checkNotNullParameter(buffer, "");
        buffer.releaseStartGap$ktor_io(buffer.getReadPosition() - i);
    }
}
