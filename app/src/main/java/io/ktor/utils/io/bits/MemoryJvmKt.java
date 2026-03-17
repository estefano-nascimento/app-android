package io.ktor.utils.io.bits;

import com.google.firebase.analytics.FirebaseAnalytics;
import io.ktor.utils.io.core.internal.NumbersKt;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\b\n\u0002\u0010\u0005\n\u0002\b\f\u001a$\u0010\b\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a$\u0010\b\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\tø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a4\u0010\b\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0003ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a4\u0010\b\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0003ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a$\u0010\b\u001a\u00020\u0005*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0007\u001a,\u0010\u0019\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0015ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a,\u0010\u0019\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0015ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0014\u0010\u001c\u001a\u00020\u0001*\u00020\u0001H\u0082\b¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0014\u0010\u001e\u001a\u00020\u0001*\u00020\u0001H\u0082\b¢\u0006\u0004\b\u001e\u0010\u001d\u001a#\u0010\u001f\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u001f\u0010 \u001a\u0014\u0010!\u001a\u00020\u0001*\u00020\u0001H\u0082\b¢\u0006\u0004\b!\u0010\u001d\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lio/ktor/utils/io/bits/Memory;", "Ljava/nio/ByteBuffer;", FirebaseAnalytics.Param.DESTINATION, "", "offset", "", "copyTo-jqM8g04", "(Ljava/nio/ByteBuffer;Ljava/nio/ByteBuffer;I)V", "copyTo", "", "copyTo-rB7MWs8", "(Ljava/nio/ByteBuffer;Ljava/nio/ByteBuffer;J)V", "", "length", "destinationOffset", "copyTo-Fs5fovk", "(Ljava/nio/ByteBuffer;[BIII)V", "copyTo-odTdu9Q", "(Ljava/nio/ByteBuffer;[BJII)V", "copyTo-rDIWIdE", "count", "", "value", "fill-Bd10AMI", "(Ljava/nio/ByteBuffer;IIB)V", "fill", "fill-syO9epc", "(Ljava/nio/ByteBuffer;JJB)V", "myDuplicate", "(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;", "mySlice", "sliceSafe", "(Ljava/nio/ByteBuffer;II)Ljava/nio/ByteBuffer;", "suppressNullCheck"}, k = 2, mv = {1, 4, 1})
public final class MemoryJvmKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final ByteBuffer suppressNullCheck(ByteBuffer byteBuffer) {
        return byteBuffer;
    }

    /* JADX INFO: renamed from: copyTo-Fs5fovk, reason: not valid java name */
    public static final void m1610copyToFs5fovk(ByteBuffer byteBuffer, byte[] bArr, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(bArr, "");
        if (byteBuffer.hasArray() && !byteBuffer.isReadOnly()) {
            System.arraycopy(byteBuffer.array(), byteBuffer.arrayOffset() + i, bArr, i3, i2);
        } else {
            byteBuffer.duplicate().get(bArr, i3, i2);
        }
    }

    /* JADX INFO: renamed from: copyTo-odTdu9Q, reason: not valid java name */
    public static final void m1612copyToodTdu9Q(ByteBuffer byteBuffer, byte[] bArr, long j, int i, int i2) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(bArr, "");
        if (j < 2147483647L) {
            m1610copyToFs5fovk(byteBuffer, bArr, (int) j, i, i2);
        } else {
            NumbersKt.failLongToIntConversion(j, "offset");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: copyTo-jqM8g04, reason: not valid java name */
    public static final void m1611copyTojqM8g04(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, int i) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(byteBuffer2, "");
        int iRemaining = byteBuffer2.remaining();
        if (byteBuffer.hasArray() && !byteBuffer.isReadOnly() && byteBuffer2.hasArray() && !byteBuffer2.isReadOnly()) {
            int iPosition = byteBuffer2.position();
            System.arraycopy(byteBuffer.array(), byteBuffer.arrayOffset() + i, byteBuffer2.array(), byteBuffer2.arrayOffset() + iPosition, iRemaining);
            byteBuffer2.position(iPosition + iRemaining);
            return;
        }
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        byteBufferDuplicate.limit(iRemaining + i);
        byteBufferDuplicate.position(i);
        byteBuffer2.put(byteBufferDuplicate);
    }

    /* JADX INFO: renamed from: copyTo-rB7MWs8, reason: not valid java name */
    public static final void m1613copyTorB7MWs8(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, long j) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(byteBuffer2, "");
        if (j < 2147483647L) {
            m1611copyTojqM8g04(byteBuffer, byteBuffer2, (int) j);
        } else {
            NumbersKt.failLongToIntConversion(j, "offset");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: copyTo-rDIWIdE, reason: not valid java name */
    public static final void m1614copyTorDIWIdE(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, int i) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(byteBuffer2, "");
        if (byteBuffer.hasArray() && !byteBuffer.isReadOnly()) {
            byte[] bArrArray = byteBuffer.array();
            Intrinsics.checkNotNullExpressionValue(bArrArray, "");
            int iArrayOffset = byteBuffer.arrayOffset();
            int iPosition = byteBuffer.position();
            int iRemaining = byteBuffer.remaining();
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArrArray, iArrayOffset + iPosition, iRemaining).slice().order(ByteOrder.BIG_ENDIAN);
            Intrinsics.checkNotNullExpressionValue(byteBufferOrder, "");
            Memory.m1594copyTof5Ywojk(Memory.m1593constructorimpl(byteBufferOrder), byteBuffer2, 0, iRemaining, i);
            byteBuffer.position(byteBuffer.limit());
            return;
        }
        sliceSafe(byteBuffer2, i, byteBuffer.remaining()).put(byteBuffer);
    }

    private static final ByteBuffer myDuplicate(ByteBuffer byteBuffer) {
        return byteBuffer.duplicate();
    }

    private static final ByteBuffer mySlice(ByteBuffer byteBuffer) {
        return byteBuffer.slice();
    }

    /* JADX INFO: renamed from: fill-syO9epc, reason: not valid java name */
    public static final void m1616fillsyO9epc(ByteBuffer byteBuffer, long j, long j2, byte b) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        if (j >= 2147483647L) {
            NumbersKt.failLongToIntConversion(j, "offset");
            throw new KotlinNothingValueException();
        }
        int i = (int) j;
        if (j2 < 2147483647L) {
            m1615fillBd10AMI(byteBuffer, i, (int) j2, b);
        } else {
            NumbersKt.failLongToIntConversion(j2, "count");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: fill-Bd10AMI, reason: not valid java name */
    public static final void m1615fillBd10AMI(ByteBuffer byteBuffer, int i, int i2, byte b) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        for (int i3 = i; i3 < i2 + i; i3++) {
            byteBuffer.put(i3, b);
        }
    }

    public static final ByteBuffer sliceSafe(ByteBuffer byteBuffer, int i, int i2) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        byteBufferDuplicate.position(i);
        byteBufferDuplicate.limit(i + i2);
        return byteBufferDuplicate.slice();
    }
}
