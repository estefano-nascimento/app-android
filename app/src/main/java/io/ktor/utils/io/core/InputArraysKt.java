package io.ktor.utils.io.core;

import com.google.firebase.analytics.FirebaseAnalytics;
import io.ktor.utils.io.bits.Memory;
import io.ktor.utils.io.core.internal.ChunkBuffer;
import io.ktor.utils.io.core.internal.UnsafeKt;
import java.io.EOFException;
import java.nio.ByteBuffer;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u0013\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\u0017\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a,\u0010\b\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a,\u0010\b\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\tø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a#\u0010\b\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\u000e\u001a-\u0010\b\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\r\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\u0011\u001a-\u0010\b\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\r\u001a\u00020\u00122\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\u0013\u001a-\u0010\b\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\r\u001a\u00020\u00142\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\u0015\u001a-\u0010\b\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\r\u001a\u00020\u00162\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\u0017\u001a-\u0010\b\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\r\u001a\u00020\u00182\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\u0019\u001a-\u0010\b\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\r\u001a\u00020\u001a2\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\u001b\u001a,\u0010\u001f\u001a\u00020\u001c*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a,\u0010\u001f\u001a\u00020\u001c*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\tø\u0001\u0000¢\u0006\u0004\b \u0010!\u001a#\u0010\u001f\u001a\u00020\u001c*\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u001f\u0010\"\u001a-\u0010\u001f\u001a\u00020\u001c*\u00020\u00002\u0006\u0010\r\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u001f\u0010#\u001a-\u0010\u001f\u001a\u00020\u001c*\u00020\u00002\u0006\u0010\r\u001a\u00020\u00122\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u001f\u0010$\u001a-\u0010\u001f\u001a\u00020\u001c*\u00020\u00002\u0006\u0010\r\u001a\u00020\u00142\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u001f\u0010%\u001a-\u0010\u001f\u001a\u00020\u001c*\u00020\u00002\u0006\u0010\r\u001a\u00020\u00162\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u001f\u0010&\u001a-\u0010\u001f\u001a\u00020\u001c*\u00020\u00002\u0006\u0010\r\u001a\u00020\u00182\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u001f\u0010'\u001a-\u0010\u001f\u001a\u00020\u001c*\u00020\u00002\u0006\u0010\r\u001a\u00020\u001a2\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u001f\u0010(\u001aS\u0010-\u001a\u00020\u0003*\u00020\u00002\u0006\u0010)\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032-\u0010,\u001a)\u0012\t\u0012\u00070\f¢\u0006\u0002\b+\u0012\t\u0012\u00070\u0003¢\u0006\u0002\b+\u0012\t\u0012\u00070\u0003¢\u0006\u0002\b+\u0012\u0004\u0012\u00020\u001c0*H\u0082\b¢\u0006\u0004\b-\u0010.\u001aa\u0010-\u001a\u00020\t*\u00020\u00002\u0006\u0010)\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\t28\u0010,\u001a4\u0012\t\u0012\u00070\u0001¢\u0006\u0002\b+\u0012\t\u0012\u00070\t¢\u0006\u0002\b+\u0012\t\u0012\u00070\t¢\u0006\u0002\b+\u0012\t\u0012\u00070\u0003¢\u0006\u0002\b+\u0012\u0004\u0012\u00020\u001c0/H\u0082\bø\u0001\u0000¢\u0006\u0004\b-\u00100\u001a[\u00102\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u00101\u001a\u00020\u00032-\u0010,\u001a)\u0012\t\u0012\u00070\f¢\u0006\u0002\b+\u0012\t\u0012\u00070\u0003¢\u0006\u0002\b+\u0012\t\u0012\u00070\u0003¢\u0006\u0002\b+\u0012\u0004\u0012\u00020\u001c0*H\u0082\b¢\u0006\u0004\b2\u00103\u001a\u0014\u00104\u001a\u00020\u001c*\u00020\u0003H\u0082\b¢\u0006\u0004\b4\u00105\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lio/ktor/utils/io/core/Input;", "Lio/ktor/utils/io/bits/Memory;", FirebaseAnalytics.Param.DESTINATION, "", "destinationOffset", "length", "readAvailable-9JA4kaw", "(Lio/ktor/utils/io/core/Input;Ljava/nio/ByteBuffer;II)I", "readAvailable", "", "readAvailable-mCvI5oI", "(Lio/ktor/utils/io/core/Input;Ljava/nio/ByteBuffer;JJ)J", "Lio/ktor/utils/io/core/Buffer;", "dst", "(Lio/ktor/utils/io/core/Input;Lio/ktor/utils/io/core/Buffer;I)I", "", "offset", "(Lio/ktor/utils/io/core/Input;[BII)I", "", "(Lio/ktor/utils/io/core/Input;[DII)I", "", "(Lio/ktor/utils/io/core/Input;[FII)I", "", "(Lio/ktor/utils/io/core/Input;[III)I", "", "(Lio/ktor/utils/io/core/Input;[JII)I", "", "(Lio/ktor/utils/io/core/Input;[SII)I", "", "readFully-9JA4kaw", "(Lio/ktor/utils/io/core/Input;Ljava/nio/ByteBuffer;II)V", "readFully", "readFully-mCvI5oI", "(Lio/ktor/utils/io/core/Input;Ljava/nio/ByteBuffer;JJ)V", "(Lio/ktor/utils/io/core/Input;Lio/ktor/utils/io/core/Buffer;I)V", "(Lio/ktor/utils/io/core/Input;[BII)V", "(Lio/ktor/utils/io/core/Input;[DII)V", "(Lio/ktor/utils/io/core/Input;[FII)V", "(Lio/ktor/utils/io/core/Input;[III)V", "(Lio/ktor/utils/io/core/Input;[JII)V", "(Lio/ktor/utils/io/core/Input;[SII)V", "initialDstOffset", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "readBlock", "readFullyBytesTemplate", "(Lio/ktor/utils/io/core/Input;IILkotlin/jvm/functions/Function3;)I", "Lkotlin/Function4;", "(Lio/ktor/utils/io/core/Input;JJLkotlin/jvm/functions/Function4;)J", "componentSize", "readFullyTemplate", "(Lio/ktor/utils/io/core/Input;IIILkotlin/jvm/functions/Function3;)I", "requireNoRemaining", "(I)V"}, k = 2, mv = {1, 4, 1})
public final class InputArraysKt {
    public static /* synthetic */ void readFully$default(Input input, byte[] bArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = bArr.length - i;
        }
        readFully(input, bArr, i, i2);
    }

    public static /* synthetic */ void readFully$default(Input input, short[] sArr, int i, int i2, int i3, Object obj) throws Throwable {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = sArr.length - i;
        }
        readFully(input, sArr, i, i2);
    }

    public static /* synthetic */ void readFully$default(Input input, int[] iArr, int i, int i2, int i3, Object obj) throws Throwable {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = iArr.length - i;
        }
        readFully(input, iArr, i, i2);
    }

    public static /* synthetic */ void readFully$default(Input input, long[] jArr, int i, int i2, int i3, Object obj) throws Throwable {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = jArr.length - i;
        }
        readFully(input, jArr, i, i2);
    }

    public static /* synthetic */ void readFully$default(Input input, float[] fArr, int i, int i2, int i3, Object obj) throws Throwable {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = fArr.length - i;
        }
        readFully(input, fArr, i, i2);
    }

    public static /* synthetic */ void readFully$default(Input input, double[] dArr, int i, int i2, int i3, Object obj) throws Throwable {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = dArr.length - i;
        }
        readFully(input, dArr, i, i2);
    }

    /* JADX INFO: renamed from: readFully-9JA4kaw */
    public static final void m1787readFully9JA4kaw(Input input, ByteBuffer byteBuffer, int i, int i2) throws EOFException {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        m1788readFullymCvI5oI(input, byteBuffer, i, i2);
    }

    /* JADX INFO: renamed from: readFully-mCvI5oI */
    public static final void m1788readFullymCvI5oI(Input input, ByteBuffer byteBuffer, long j, long j2) throws EOFException {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        if (m1786readAvailablemCvI5oI(input, byteBuffer, j, j2) == j2) {
            return;
        }
        StringsKt.prematureEndOfStream(j2);
        throw new KotlinNothingValueException();
    }

    public static /* synthetic */ int readAvailable$default(Input input, byte[] bArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = bArr.length - i;
        }
        return readAvailable(input, bArr, i, i2);
    }

    public static /* synthetic */ int readAvailable$default(Input input, short[] sArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = sArr.length - i;
        }
        return readAvailable(input, sArr, i, i2);
    }

    public static /* synthetic */ int readAvailable$default(Input input, int[] iArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = iArr.length - i;
        }
        return readAvailable(input, iArr, i, i2);
    }

    public static /* synthetic */ int readAvailable$default(Input input, long[] jArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = jArr.length - i;
        }
        return readAvailable(input, jArr, i, i2);
    }

    public static /* synthetic */ int readAvailable$default(Input input, float[] fArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = fArr.length - i;
        }
        return readAvailable(input, fArr, i, i2);
    }

    public static /* synthetic */ int readAvailable$default(Input input, double[] dArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = dArr.length - i;
        }
        return readAvailable(input, dArr, i, i2);
    }

    /* JADX INFO: renamed from: readAvailable-9JA4kaw */
    public static final int m1785readAvailable9JA4kaw(Input input, ByteBuffer byteBuffer, int i, int i2) {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        return (int) m1786readAvailablemCvI5oI(input, byteBuffer, i, i2);
    }

    private static final void requireNoRemaining(int i) throws EOFException {
        if (i <= 0) {
            return;
        }
        StringsKt.prematureEndOfStream(i);
        throw new KotlinNothingValueException();
    }

    public static final void readFully(Input input, byte[] bArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(bArr, "");
        boolean z = true;
        ChunkBuffer chunkBufferM1863prepareReadFirstHead = UnsafeKt.m1863prepareReadFirstHead(input, 1);
        if (chunkBufferM1863prepareReadFirstHead != null) {
            while (true) {
                try {
                    ChunkBuffer chunkBuffer = chunkBufferM1863prepareReadFirstHead;
                    int iMin = Math.min(i2, chunkBuffer.getWritePosition() - chunkBuffer.getReadPosition());
                    BufferPrimitivesKt.readFully((Buffer) chunkBuffer, bArr, i, iMin);
                    i2 -= iMin;
                    i += iMin;
                    if (i2 > 0) {
                        try {
                            chunkBufferM1863prepareReadFirstHead = UnsafeKt.prepareReadNextHead(input, chunkBufferM1863prepareReadFirstHead);
                            if (chunkBufferM1863prepareReadFirstHead == null) {
                                break;
                            }
                        } catch (Throwable th) {
                            th = th;
                            z = false;
                            if (z) {
                                UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                            }
                            throw th;
                        }
                    } else {
                        UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                        break;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        }
        if (i2 <= 0) {
            return;
        }
        StringsKt.prematureEndOfStream(i2);
        throw new KotlinNothingValueException();
    }

    public static final void readFully(Input input, short[] sArr, int i, int i2) throws Throwable {
        ChunkBuffer chunkBuffer;
        ChunkBuffer chunkBufferPrepareReadNextHead;
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(sArr, "");
        boolean z = true;
        ChunkBuffer chunkBufferM1863prepareReadFirstHead = UnsafeKt.m1863prepareReadFirstHead(input, 1);
        if (chunkBufferM1863prepareReadFirstHead != null) {
            int i3 = 1;
            while (true) {
                try {
                    int writePosition = chunkBuffer.getWritePosition() - chunkBuffer.getReadPosition();
                    if (writePosition >= i3) {
                        try {
                            ChunkBuffer chunkBuffer2 = chunkBufferM1863prepareReadFirstHead;
                            int iMin = Math.min(i2, (chunkBuffer2.getWritePosition() - chunkBuffer2.getReadPosition()) / 2);
                            BufferPrimitivesKt.readFully((Buffer) chunkBuffer2, sArr, i, iMin);
                            i2 -= iMin;
                            i += iMin;
                            i3 = i2 > 0 ? 2 : 0;
                            ChunkBuffer chunkBuffer3 = chunkBufferM1863prepareReadFirstHead;
                            writePosition = chunkBuffer3.getWritePosition() - chunkBuffer3.getReadPosition();
                        } finally {
                        }
                    }
                    if (writePosition == 0) {
                        try {
                            chunkBufferPrepareReadNextHead = UnsafeKt.prepareReadNextHead(input, chunkBufferM1863prepareReadFirstHead);
                        } catch (Throwable th) {
                            th = th;
                            z = false;
                            if (z) {
                                UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                            }
                            throw th;
                        }
                    } else if (writePosition >= i3) {
                        ChunkBuffer chunkBuffer4 = chunkBufferM1863prepareReadFirstHead;
                        if (chunkBuffer4.getCapacity() - chunkBuffer4.getLimit() < 8) {
                            UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                            chunkBufferPrepareReadNextHead = UnsafeKt.m1863prepareReadFirstHead(input, i3);
                        } else {
                            chunkBufferPrepareReadNextHead = chunkBufferM1863prepareReadFirstHead;
                        }
                    } else {
                        UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                        chunkBufferPrepareReadNextHead = UnsafeKt.m1863prepareReadFirstHead(input, i3);
                    }
                    if (chunkBufferPrepareReadNextHead == null) {
                        z = false;
                        break;
                    } else {
                        chunkBufferM1863prepareReadFirstHead = chunkBufferPrepareReadNextHead;
                        if (i3 <= 0) {
                            break;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            if (z) {
                UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
            }
        }
        if (i2 <= 0) {
            return;
        }
        StringsKt.prematureEndOfStream(i2);
        throw new KotlinNothingValueException();
    }

    public static final void readFully(Input input, int[] iArr, int i, int i2) throws Throwable {
        ChunkBuffer chunkBuffer;
        ChunkBuffer chunkBufferPrepareReadNextHead;
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(iArr, "");
        boolean z = true;
        ChunkBuffer chunkBufferM1863prepareReadFirstHead = UnsafeKt.m1863prepareReadFirstHead(input, 1);
        if (chunkBufferM1863prepareReadFirstHead != null) {
            int i3 = 1;
            while (true) {
                try {
                    int writePosition = chunkBuffer.getWritePosition() - chunkBuffer.getReadPosition();
                    if (writePosition >= i3) {
                        try {
                            ChunkBuffer chunkBuffer2 = chunkBufferM1863prepareReadFirstHead;
                            int iMin = Math.min(i2, (chunkBuffer2.getWritePosition() - chunkBuffer2.getReadPosition()) / 4);
                            BufferPrimitivesKt.readFully((Buffer) chunkBuffer2, iArr, i, iMin);
                            i2 -= iMin;
                            i += iMin;
                            i3 = i2 > 0 ? 4 : 0;
                            ChunkBuffer chunkBuffer3 = chunkBufferM1863prepareReadFirstHead;
                            writePosition = chunkBuffer3.getWritePosition() - chunkBuffer3.getReadPosition();
                        } finally {
                        }
                    }
                    if (writePosition == 0) {
                        try {
                            chunkBufferPrepareReadNextHead = UnsafeKt.prepareReadNextHead(input, chunkBufferM1863prepareReadFirstHead);
                        } catch (Throwable th) {
                            th = th;
                            z = false;
                            if (z) {
                                UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                            }
                            throw th;
                        }
                    } else if (writePosition >= i3) {
                        ChunkBuffer chunkBuffer4 = chunkBufferM1863prepareReadFirstHead;
                        if (chunkBuffer4.getCapacity() - chunkBuffer4.getLimit() < 8) {
                            UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                            chunkBufferPrepareReadNextHead = UnsafeKt.m1863prepareReadFirstHead(input, i3);
                        } else {
                            chunkBufferPrepareReadNextHead = chunkBufferM1863prepareReadFirstHead;
                        }
                    } else {
                        UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                        chunkBufferPrepareReadNextHead = UnsafeKt.m1863prepareReadFirstHead(input, i3);
                    }
                    if (chunkBufferPrepareReadNextHead == null) {
                        z = false;
                        break;
                    } else {
                        chunkBufferM1863prepareReadFirstHead = chunkBufferPrepareReadNextHead;
                        if (i3 <= 0) {
                            break;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            if (z) {
                UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
            }
        }
        if (i2 <= 0) {
            return;
        }
        StringsKt.prematureEndOfStream(i2);
        throw new KotlinNothingValueException();
    }

    public static final void readFully(Input input, long[] jArr, int i, int i2) throws Throwable {
        ChunkBuffer chunkBuffer;
        ChunkBuffer chunkBufferPrepareReadNextHead;
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(jArr, "");
        boolean z = true;
        ChunkBuffer chunkBufferM1863prepareReadFirstHead = UnsafeKt.m1863prepareReadFirstHead(input, 1);
        if (chunkBufferM1863prepareReadFirstHead != null) {
            int i3 = 1;
            while (true) {
                try {
                    int writePosition = chunkBuffer.getWritePosition() - chunkBuffer.getReadPosition();
                    if (writePosition >= i3) {
                        try {
                            ChunkBuffer chunkBuffer2 = chunkBufferM1863prepareReadFirstHead;
                            int iMin = Math.min(i2, (chunkBuffer2.getWritePosition() - chunkBuffer2.getReadPosition()) / 8);
                            BufferPrimitivesKt.readFully((Buffer) chunkBuffer2, jArr, i, iMin);
                            i2 -= iMin;
                            i += iMin;
                            i3 = i2 > 0 ? 8 : 0;
                            ChunkBuffer chunkBuffer3 = chunkBufferM1863prepareReadFirstHead;
                            writePosition = chunkBuffer3.getWritePosition() - chunkBuffer3.getReadPosition();
                        } finally {
                        }
                    }
                    if (writePosition == 0) {
                        try {
                            chunkBufferPrepareReadNextHead = UnsafeKt.prepareReadNextHead(input, chunkBufferM1863prepareReadFirstHead);
                        } catch (Throwable th) {
                            th = th;
                            z = false;
                            if (z) {
                                UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                            }
                            throw th;
                        }
                    } else if (writePosition >= i3) {
                        ChunkBuffer chunkBuffer4 = chunkBufferM1863prepareReadFirstHead;
                        if (chunkBuffer4.getCapacity() - chunkBuffer4.getLimit() < 8) {
                            UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                            chunkBufferPrepareReadNextHead = UnsafeKt.m1863prepareReadFirstHead(input, i3);
                        } else {
                            chunkBufferPrepareReadNextHead = chunkBufferM1863prepareReadFirstHead;
                        }
                    } else {
                        UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                        chunkBufferPrepareReadNextHead = UnsafeKt.m1863prepareReadFirstHead(input, i3);
                    }
                    if (chunkBufferPrepareReadNextHead == null) {
                        z = false;
                        break;
                    } else {
                        chunkBufferM1863prepareReadFirstHead = chunkBufferPrepareReadNextHead;
                        if (i3 <= 0) {
                            break;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            if (z) {
                UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
            }
        }
        if (i2 <= 0) {
            return;
        }
        StringsKt.prematureEndOfStream(i2);
        throw new KotlinNothingValueException();
    }

    public static final void readFully(Input input, float[] fArr, int i, int i2) throws Throwable {
        ChunkBuffer chunkBuffer;
        ChunkBuffer chunkBufferPrepareReadNextHead;
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(fArr, "");
        boolean z = true;
        ChunkBuffer chunkBufferM1863prepareReadFirstHead = UnsafeKt.m1863prepareReadFirstHead(input, 1);
        if (chunkBufferM1863prepareReadFirstHead != null) {
            int i3 = 1;
            while (true) {
                try {
                    int writePosition = chunkBuffer.getWritePosition() - chunkBuffer.getReadPosition();
                    if (writePosition >= i3) {
                        try {
                            ChunkBuffer chunkBuffer2 = chunkBufferM1863prepareReadFirstHead;
                            int iMin = Math.min(i2, (chunkBuffer2.getWritePosition() - chunkBuffer2.getReadPosition()) / 4);
                            BufferPrimitivesKt.readFully((Buffer) chunkBuffer2, fArr, i, iMin);
                            i2 -= iMin;
                            i += iMin;
                            i3 = i2 > 0 ? 4 : 0;
                            ChunkBuffer chunkBuffer3 = chunkBufferM1863prepareReadFirstHead;
                            writePosition = chunkBuffer3.getWritePosition() - chunkBuffer3.getReadPosition();
                        } finally {
                        }
                    }
                    if (writePosition == 0) {
                        try {
                            chunkBufferPrepareReadNextHead = UnsafeKt.prepareReadNextHead(input, chunkBufferM1863prepareReadFirstHead);
                        } catch (Throwable th) {
                            th = th;
                            z = false;
                            if (z) {
                                UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                            }
                            throw th;
                        }
                    } else if (writePosition >= i3) {
                        ChunkBuffer chunkBuffer4 = chunkBufferM1863prepareReadFirstHead;
                        if (chunkBuffer4.getCapacity() - chunkBuffer4.getLimit() < 8) {
                            UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                            chunkBufferPrepareReadNextHead = UnsafeKt.m1863prepareReadFirstHead(input, i3);
                        } else {
                            chunkBufferPrepareReadNextHead = chunkBufferM1863prepareReadFirstHead;
                        }
                    } else {
                        UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                        chunkBufferPrepareReadNextHead = UnsafeKt.m1863prepareReadFirstHead(input, i3);
                    }
                    if (chunkBufferPrepareReadNextHead == null) {
                        z = false;
                        break;
                    } else {
                        chunkBufferM1863prepareReadFirstHead = chunkBufferPrepareReadNextHead;
                        if (i3 <= 0) {
                            break;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            if (z) {
                UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
            }
        }
        if (i2 <= 0) {
            return;
        }
        StringsKt.prematureEndOfStream(i2);
        throw new KotlinNothingValueException();
    }

    public static final void readFully(Input input, double[] dArr, int i, int i2) throws Throwable {
        ChunkBuffer chunkBuffer;
        ChunkBuffer chunkBufferPrepareReadNextHead;
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(dArr, "");
        boolean z = true;
        ChunkBuffer chunkBufferM1863prepareReadFirstHead = UnsafeKt.m1863prepareReadFirstHead(input, 1);
        if (chunkBufferM1863prepareReadFirstHead != null) {
            int i3 = 1;
            while (true) {
                try {
                    int writePosition = chunkBuffer.getWritePosition() - chunkBuffer.getReadPosition();
                    if (writePosition >= i3) {
                        try {
                            ChunkBuffer chunkBuffer2 = chunkBufferM1863prepareReadFirstHead;
                            int iMin = Math.min(i2, (chunkBuffer2.getWritePosition() - chunkBuffer2.getReadPosition()) / 8);
                            BufferPrimitivesKt.readFully(chunkBuffer2, dArr, i, iMin);
                            i2 -= iMin;
                            i += iMin;
                            i3 = i2 > 0 ? 8 : 0;
                            ChunkBuffer chunkBuffer3 = chunkBufferM1863prepareReadFirstHead;
                            writePosition = chunkBuffer3.getWritePosition() - chunkBuffer3.getReadPosition();
                        } finally {
                        }
                    }
                    if (writePosition == 0) {
                        try {
                            chunkBufferPrepareReadNextHead = UnsafeKt.prepareReadNextHead(input, chunkBufferM1863prepareReadFirstHead);
                        } catch (Throwable th) {
                            th = th;
                            z = false;
                            if (z) {
                                UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                            }
                            throw th;
                        }
                    } else if (writePosition >= i3) {
                        ChunkBuffer chunkBuffer4 = chunkBufferM1863prepareReadFirstHead;
                        if (chunkBuffer4.getCapacity() - chunkBuffer4.getLimit() < 8) {
                            UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                            chunkBufferPrepareReadNextHead = UnsafeKt.m1863prepareReadFirstHead(input, i3);
                        } else {
                            chunkBufferPrepareReadNextHead = chunkBufferM1863prepareReadFirstHead;
                        }
                    } else {
                        UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                        chunkBufferPrepareReadNextHead = UnsafeKt.m1863prepareReadFirstHead(input, i3);
                    }
                    if (chunkBufferPrepareReadNextHead == null) {
                        z = false;
                        break;
                    } else {
                        chunkBufferM1863prepareReadFirstHead = chunkBufferPrepareReadNextHead;
                        if (i3 <= 0) {
                            break;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            if (z) {
                UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
            }
        }
        if (i2 <= 0) {
            return;
        }
        StringsKt.prematureEndOfStream(i2);
        throw new KotlinNothingValueException();
    }

    public static final void readFully(Input input, Buffer buffer, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(buffer, "");
        boolean z = true;
        ChunkBuffer chunkBufferM1863prepareReadFirstHead = UnsafeKt.m1863prepareReadFirstHead(input, 1);
        if (chunkBufferM1863prepareReadFirstHead != null) {
            while (true) {
                try {
                    ChunkBuffer chunkBuffer = chunkBufferM1863prepareReadFirstHead;
                    int iMin = Math.min(i, chunkBuffer.getWritePosition() - chunkBuffer.getReadPosition());
                    BufferPrimitivesKt.readFully(chunkBuffer, buffer, iMin);
                    i -= iMin;
                    if (i > 0) {
                        try {
                            chunkBufferM1863prepareReadFirstHead = UnsafeKt.prepareReadNextHead(input, chunkBufferM1863prepareReadFirstHead);
                            if (chunkBufferM1863prepareReadFirstHead == null) {
                                break;
                            }
                        } catch (Throwable th) {
                            th = th;
                            z = false;
                            if (z) {
                                UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                            }
                            throw th;
                        }
                    } else {
                        UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                        break;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        }
        if (i <= 0) {
            return;
        }
        StringsKt.prematureEndOfStream(i);
        throw new KotlinNothingValueException();
    }

    public static /* synthetic */ void readFully$default(Input input, Buffer buffer, int i, int i2, Object obj) throws Throwable {
        if ((i2 & 2) != 0) {
            i = buffer.getLimit() - buffer.getWritePosition();
        }
        readFully(input, buffer, i);
    }

    public static final int readAvailable(Input input, byte[] bArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(bArr, "");
        boolean z = true;
        ChunkBuffer chunkBufferM1863prepareReadFirstHead = UnsafeKt.m1863prepareReadFirstHead(input, 1);
        int i3 = i2;
        if (chunkBufferM1863prepareReadFirstHead != null) {
            while (true) {
                try {
                    ChunkBuffer chunkBuffer = chunkBufferM1863prepareReadFirstHead;
                    int iMin = Math.min(i3, chunkBuffer.getWritePosition() - chunkBuffer.getReadPosition());
                    BufferPrimitivesKt.readFully((Buffer) chunkBuffer, bArr, i, iMin);
                    i3 -= iMin;
                    i += iMin;
                    if (i3 > 0) {
                        try {
                            chunkBufferM1863prepareReadFirstHead = UnsafeKt.prepareReadNextHead(input, chunkBufferM1863prepareReadFirstHead);
                            if (chunkBufferM1863prepareReadFirstHead == null) {
                                break;
                            }
                        } catch (Throwable th) {
                            th = th;
                            z = false;
                            if (z) {
                                UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                            }
                            throw th;
                        }
                    } else {
                        UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                        break;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        }
        return i2 - i3;
    }

    public static final int readAvailable(Input input, short[] sArr, int i, int i2) throws Throwable {
        ChunkBuffer chunkBuffer;
        ChunkBuffer chunkBufferPrepareReadNextHead;
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(sArr, "");
        boolean z = true;
        ChunkBuffer chunkBufferM1863prepareReadFirstHead = UnsafeKt.m1863prepareReadFirstHead(input, 1);
        int i3 = i2;
        if (chunkBufferM1863prepareReadFirstHead != null) {
            int i4 = 1;
            while (true) {
                try {
                    int writePosition = chunkBuffer.getWritePosition() - chunkBuffer.getReadPosition();
                    if (writePosition >= i4) {
                        try {
                            ChunkBuffer chunkBuffer2 = chunkBufferM1863prepareReadFirstHead;
                            int iMin = Math.min(i3, (chunkBuffer2.getWritePosition() - chunkBuffer2.getReadPosition()) / 2);
                            BufferPrimitivesKt.readFully((Buffer) chunkBuffer2, sArr, i, iMin);
                            i3 -= iMin;
                            i += iMin;
                            i4 = i3 > 0 ? 2 : 0;
                            ChunkBuffer chunkBuffer3 = chunkBufferM1863prepareReadFirstHead;
                            writePosition = chunkBuffer3.getWritePosition() - chunkBuffer3.getReadPosition();
                        } finally {
                        }
                    }
                    if (writePosition == 0) {
                        try {
                            chunkBufferPrepareReadNextHead = UnsafeKt.prepareReadNextHead(input, chunkBufferM1863prepareReadFirstHead);
                        } catch (Throwable th) {
                            th = th;
                            z = false;
                            if (z) {
                                UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                            }
                            throw th;
                        }
                    } else if (writePosition >= i4) {
                        ChunkBuffer chunkBuffer4 = chunkBufferM1863prepareReadFirstHead;
                        if (chunkBuffer4.getCapacity() - chunkBuffer4.getLimit() < 8) {
                            UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                            chunkBufferPrepareReadNextHead = UnsafeKt.m1863prepareReadFirstHead(input, i4);
                        } else {
                            chunkBufferPrepareReadNextHead = chunkBufferM1863prepareReadFirstHead;
                        }
                    } else {
                        UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                        chunkBufferPrepareReadNextHead = UnsafeKt.m1863prepareReadFirstHead(input, i4);
                    }
                    if (chunkBufferPrepareReadNextHead == null) {
                        z = false;
                        break;
                    }
                    chunkBufferM1863prepareReadFirstHead = chunkBufferPrepareReadNextHead;
                    if (i4 <= 0) {
                        break;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            if (z) {
                UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
            }
        }
        return i2 - i3;
    }

    public static final int readAvailable(Input input, int[] iArr, int i, int i2) throws Throwable {
        ChunkBuffer chunkBuffer;
        ChunkBuffer chunkBufferPrepareReadNextHead;
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(iArr, "");
        boolean z = true;
        ChunkBuffer chunkBufferM1863prepareReadFirstHead = UnsafeKt.m1863prepareReadFirstHead(input, 1);
        int i3 = i2;
        if (chunkBufferM1863prepareReadFirstHead != null) {
            int i4 = 1;
            while (true) {
                try {
                    int writePosition = chunkBuffer.getWritePosition() - chunkBuffer.getReadPosition();
                    if (writePosition >= i4) {
                        try {
                            ChunkBuffer chunkBuffer2 = chunkBufferM1863prepareReadFirstHead;
                            int iMin = Math.min(i3, (chunkBuffer2.getWritePosition() - chunkBuffer2.getReadPosition()) / 4);
                            BufferPrimitivesKt.readFully((Buffer) chunkBuffer2, iArr, i, iMin);
                            i3 -= iMin;
                            i += iMin;
                            i4 = i3 > 0 ? 4 : 0;
                            ChunkBuffer chunkBuffer3 = chunkBufferM1863prepareReadFirstHead;
                            writePosition = chunkBuffer3.getWritePosition() - chunkBuffer3.getReadPosition();
                        } finally {
                        }
                    }
                    if (writePosition == 0) {
                        try {
                            chunkBufferPrepareReadNextHead = UnsafeKt.prepareReadNextHead(input, chunkBufferM1863prepareReadFirstHead);
                        } catch (Throwable th) {
                            th = th;
                            z = false;
                            if (z) {
                                UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                            }
                            throw th;
                        }
                    } else if (writePosition >= i4) {
                        ChunkBuffer chunkBuffer4 = chunkBufferM1863prepareReadFirstHead;
                        if (chunkBuffer4.getCapacity() - chunkBuffer4.getLimit() < 8) {
                            UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                            chunkBufferPrepareReadNextHead = UnsafeKt.m1863prepareReadFirstHead(input, i4);
                        } else {
                            chunkBufferPrepareReadNextHead = chunkBufferM1863prepareReadFirstHead;
                        }
                    } else {
                        UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                        chunkBufferPrepareReadNextHead = UnsafeKt.m1863prepareReadFirstHead(input, i4);
                    }
                    if (chunkBufferPrepareReadNextHead == null) {
                        z = false;
                        break;
                    }
                    chunkBufferM1863prepareReadFirstHead = chunkBufferPrepareReadNextHead;
                    if (i4 <= 0) {
                        break;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            if (z) {
                UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
            }
        }
        return i2 - i3;
    }

    public static final int readAvailable(Input input, long[] jArr, int i, int i2) throws Throwable {
        ChunkBuffer chunkBuffer;
        ChunkBuffer chunkBufferPrepareReadNextHead;
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(jArr, "");
        boolean z = true;
        ChunkBuffer chunkBufferM1863prepareReadFirstHead = UnsafeKt.m1863prepareReadFirstHead(input, 1);
        int i3 = i2;
        if (chunkBufferM1863prepareReadFirstHead != null) {
            int i4 = 1;
            while (true) {
                try {
                    int writePosition = chunkBuffer.getWritePosition() - chunkBuffer.getReadPosition();
                    if (writePosition >= i4) {
                        try {
                            ChunkBuffer chunkBuffer2 = chunkBufferM1863prepareReadFirstHead;
                            int iMin = Math.min(i3, (chunkBuffer2.getWritePosition() - chunkBuffer2.getReadPosition()) / 8);
                            BufferPrimitivesKt.readFully((Buffer) chunkBuffer2, jArr, i, iMin);
                            i3 -= iMin;
                            i += iMin;
                            i4 = i3 > 0 ? 8 : 0;
                            ChunkBuffer chunkBuffer3 = chunkBufferM1863prepareReadFirstHead;
                            writePosition = chunkBuffer3.getWritePosition() - chunkBuffer3.getReadPosition();
                        } finally {
                        }
                    }
                    if (writePosition == 0) {
                        try {
                            chunkBufferPrepareReadNextHead = UnsafeKt.prepareReadNextHead(input, chunkBufferM1863prepareReadFirstHead);
                        } catch (Throwable th) {
                            th = th;
                            z = false;
                            if (z) {
                                UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                            }
                            throw th;
                        }
                    } else if (writePosition >= i4) {
                        ChunkBuffer chunkBuffer4 = chunkBufferM1863prepareReadFirstHead;
                        if (chunkBuffer4.getCapacity() - chunkBuffer4.getLimit() < 8) {
                            UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                            chunkBufferPrepareReadNextHead = UnsafeKt.m1863prepareReadFirstHead(input, i4);
                        } else {
                            chunkBufferPrepareReadNextHead = chunkBufferM1863prepareReadFirstHead;
                        }
                    } else {
                        UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                        chunkBufferPrepareReadNextHead = UnsafeKt.m1863prepareReadFirstHead(input, i4);
                    }
                    if (chunkBufferPrepareReadNextHead == null) {
                        z = false;
                        break;
                    }
                    chunkBufferM1863prepareReadFirstHead = chunkBufferPrepareReadNextHead;
                    if (i4 <= 0) {
                        break;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            if (z) {
                UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
            }
        }
        return i2 - i3;
    }

    public static final int readAvailable(Input input, float[] fArr, int i, int i2) throws Throwable {
        ChunkBuffer chunkBuffer;
        ChunkBuffer chunkBufferPrepareReadNextHead;
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(fArr, "");
        boolean z = true;
        ChunkBuffer chunkBufferM1863prepareReadFirstHead = UnsafeKt.m1863prepareReadFirstHead(input, 1);
        int i3 = i2;
        if (chunkBufferM1863prepareReadFirstHead != null) {
            int i4 = 1;
            while (true) {
                try {
                    int writePosition = chunkBuffer.getWritePosition() - chunkBuffer.getReadPosition();
                    if (writePosition >= i4) {
                        try {
                            ChunkBuffer chunkBuffer2 = chunkBufferM1863prepareReadFirstHead;
                            int iMin = Math.min(i3, (chunkBuffer2.getWritePosition() - chunkBuffer2.getReadPosition()) / 4);
                            BufferPrimitivesKt.readFully((Buffer) chunkBuffer2, fArr, i, iMin);
                            i3 -= iMin;
                            i += iMin;
                            i4 = i3 > 0 ? 4 : 0;
                            ChunkBuffer chunkBuffer3 = chunkBufferM1863prepareReadFirstHead;
                            writePosition = chunkBuffer3.getWritePosition() - chunkBuffer3.getReadPosition();
                        } finally {
                        }
                    }
                    if (writePosition == 0) {
                        try {
                            chunkBufferPrepareReadNextHead = UnsafeKt.prepareReadNextHead(input, chunkBufferM1863prepareReadFirstHead);
                        } catch (Throwable th) {
                            th = th;
                            z = false;
                            if (z) {
                                UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                            }
                            throw th;
                        }
                    } else if (writePosition >= i4) {
                        ChunkBuffer chunkBuffer4 = chunkBufferM1863prepareReadFirstHead;
                        if (chunkBuffer4.getCapacity() - chunkBuffer4.getLimit() < 8) {
                            UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                            chunkBufferPrepareReadNextHead = UnsafeKt.m1863prepareReadFirstHead(input, i4);
                        } else {
                            chunkBufferPrepareReadNextHead = chunkBufferM1863prepareReadFirstHead;
                        }
                    } else {
                        UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                        chunkBufferPrepareReadNextHead = UnsafeKt.m1863prepareReadFirstHead(input, i4);
                    }
                    if (chunkBufferPrepareReadNextHead == null) {
                        z = false;
                        break;
                    }
                    chunkBufferM1863prepareReadFirstHead = chunkBufferPrepareReadNextHead;
                    if (i4 <= 0) {
                        break;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            if (z) {
                UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
            }
        }
        return i2 - i3;
    }

    public static final int readAvailable(Input input, double[] dArr, int i, int i2) throws Throwable {
        ChunkBuffer chunkBuffer;
        ChunkBuffer chunkBufferPrepareReadNextHead;
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(dArr, "");
        boolean z = true;
        ChunkBuffer chunkBufferM1863prepareReadFirstHead = UnsafeKt.m1863prepareReadFirstHead(input, 1);
        int i3 = i2;
        if (chunkBufferM1863prepareReadFirstHead != null) {
            int i4 = 1;
            while (true) {
                try {
                    int writePosition = chunkBuffer.getWritePosition() - chunkBuffer.getReadPosition();
                    if (writePosition >= i4) {
                        try {
                            ChunkBuffer chunkBuffer2 = chunkBufferM1863prepareReadFirstHead;
                            int iMin = Math.min(i3, (chunkBuffer2.getWritePosition() - chunkBuffer2.getReadPosition()) / 8);
                            BufferPrimitivesKt.readFully(chunkBuffer2, dArr, i, iMin);
                            i3 -= iMin;
                            i += iMin;
                            i4 = i3 > 0 ? 8 : 0;
                            ChunkBuffer chunkBuffer3 = chunkBufferM1863prepareReadFirstHead;
                            writePosition = chunkBuffer3.getWritePosition() - chunkBuffer3.getReadPosition();
                        } finally {
                        }
                    }
                    if (writePosition == 0) {
                        try {
                            chunkBufferPrepareReadNextHead = UnsafeKt.prepareReadNextHead(input, chunkBufferM1863prepareReadFirstHead);
                        } catch (Throwable th) {
                            th = th;
                            z = false;
                            if (z) {
                                UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                            }
                            throw th;
                        }
                    } else if (writePosition >= i4) {
                        ChunkBuffer chunkBuffer4 = chunkBufferM1863prepareReadFirstHead;
                        if (chunkBuffer4.getCapacity() - chunkBuffer4.getLimit() < 8) {
                            UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                            chunkBufferPrepareReadNextHead = UnsafeKt.m1863prepareReadFirstHead(input, i4);
                        } else {
                            chunkBufferPrepareReadNextHead = chunkBufferM1863prepareReadFirstHead;
                        }
                    } else {
                        UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                        chunkBufferPrepareReadNextHead = UnsafeKt.m1863prepareReadFirstHead(input, i4);
                    }
                    if (chunkBufferPrepareReadNextHead == null) {
                        z = false;
                        break;
                    }
                    chunkBufferM1863prepareReadFirstHead = chunkBufferPrepareReadNextHead;
                    if (i4 <= 0) {
                        break;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            if (z) {
                UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
            }
        }
        return i2 - i3;
    }

    public static final int readAvailable(Input input, Buffer buffer, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(buffer, "");
        boolean z = true;
        ChunkBuffer chunkBufferM1863prepareReadFirstHead = UnsafeKt.m1863prepareReadFirstHead(input, 1);
        int i2 = i;
        if (chunkBufferM1863prepareReadFirstHead != null) {
            while (true) {
                try {
                    ChunkBuffer chunkBuffer = chunkBufferM1863prepareReadFirstHead;
                    int iMin = Math.min(i2, chunkBuffer.getWritePosition() - chunkBuffer.getReadPosition());
                    BufferPrimitivesKt.readFully(chunkBuffer, buffer, iMin);
                    i2 -= iMin;
                    if (i2 > 0) {
                        try {
                            chunkBufferM1863prepareReadFirstHead = UnsafeKt.prepareReadNextHead(input, chunkBufferM1863prepareReadFirstHead);
                            if (chunkBufferM1863prepareReadFirstHead == null) {
                                break;
                            }
                        } catch (Throwable th) {
                            th = th;
                            z = false;
                            if (z) {
                                UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                            }
                            throw th;
                        }
                    } else {
                        UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                        break;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        }
        return i - i2;
    }

    public static /* synthetic */ int readAvailable$default(Input input, Buffer buffer, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = buffer.getLimit() - buffer.getWritePosition();
        }
        return readAvailable(input, buffer, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0063  */
    /* JADX INFO: renamed from: readAvailable-mCvI5oI */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final long m1786readAvailablemCvI5oI(io.ktor.utils.io.core.Input r18, java.nio.ByteBuffer r19, long r20, long r22) throws java.lang.Throwable {
        /*
            r1 = r18
            java.lang.String r0 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r10 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            r11 = 1
            io.ktor.utils.io.core.internal.ChunkBuffer r0 = io.ktor.utils.io.core.internal.UnsafeKt.m1863prepareReadFirstHead(r1, r11)
            if (r0 == 0) goto L67
            r14 = r20
            r6 = r22
            r8 = r0
        L18:
            r0 = r8
            io.ktor.utils.io.core.Buffer r0 = (io.ktor.utils.io.core.Buffer) r0     // Catch: java.lang.Throwable -> L5e
            int r2 = r0.getWritePosition()     // Catch: java.lang.Throwable -> L5e
            int r3 = r0.getReadPosition()     // Catch: java.lang.Throwable -> L5e
            int r2 = r2 - r3
            long r2 = (long) r2     // Catch: java.lang.Throwable -> L5e
            long r2 = java.lang.Math.min(r6, r2)     // Catch: java.lang.Throwable -> L5e
            int r9 = (int) r2     // Catch: java.lang.Throwable -> L5e
            java.nio.ByteBuffer r2 = r0.getMemory()     // Catch: java.lang.Throwable -> L5e
            int r3 = r0.getReadPosition()     // Catch: java.lang.Throwable -> L5e
            long r4 = (long) r3
            long r11 = (long) r9
            r3 = r19
            r16 = r6
            r6 = r11
            r13 = r8
            r10 = r9
            r8 = r14
            io.ktor.utils.io.bits.Memory.m1595copyToiAfECsU(r2, r3, r4, r6, r8)     // Catch: java.lang.Throwable -> L5c
            r0.discardExact(r10)     // Catch: java.lang.Throwable -> L5c
            long r6 = r16 - r11
            long r14 = r14 + r11
            r2 = 0
            int r0 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r0 <= 0) goto L58
            io.ktor.utils.io.core.internal.ChunkBuffer r8 = io.ktor.utils.io.core.internal.UnsafeKt.prepareReadNextHead(r1, r13)     // Catch: java.lang.Throwable -> L55
            if (r8 == 0) goto L69
            r10 = r19
            r11 = 1
            goto L18
        L55:
            r0 = move-exception
            r11 = 0
            goto L61
        L58:
            io.ktor.utils.io.core.internal.UnsafeKt.completeReadHead(r1, r13)
            goto L69
        L5c:
            r0 = move-exception
            goto L60
        L5e:
            r0 = move-exception
            r13 = r8
        L60:
            r11 = 1
        L61:
            if (r11 == 0) goto L66
            io.ktor.utils.io.core.internal.UnsafeKt.completeReadHead(r1, r13)
        L66:
            throw r0
        L67:
            r6 = r22
        L69:
            long r2 = r22 - r6
            r4 = 0
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 != 0) goto L79
            boolean r0 = r18.isEmpty()
            if (r0 == 0) goto L79
            r2 = -1
        L79:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.core.InputArraysKt.m1786readAvailablemCvI5oI(io.ktor.utils.io.core.Input, java.nio.ByteBuffer, long, long):long");
    }

    private static final int readFullyBytesTemplate(Input input, int i, int i2, Function3<? super Buffer, ? super Integer, ? super Integer, Unit> function3) throws Throwable {
        boolean z;
        ChunkBuffer chunkBufferM1863prepareReadFirstHead = UnsafeKt.m1863prepareReadFirstHead(input, 1);
        if (chunkBufferM1863prepareReadFirstHead != null) {
            while (true) {
                try {
                    ChunkBuffer chunkBuffer = chunkBufferM1863prepareReadFirstHead;
                    int iMin = Math.min(i2, chunkBuffer.getWritePosition() - chunkBuffer.getReadPosition());
                    function3.invoke(chunkBuffer, Integer.valueOf(i), Integer.valueOf(iMin));
                    i2 -= iMin;
                    i += iMin;
                    if (i2 <= 0) {
                        z = true;
                        break;
                    }
                    z = false;
                    try {
                        ChunkBuffer chunkBufferPrepareReadNextHead = UnsafeKt.prepareReadNextHead(input, chunkBufferM1863prepareReadFirstHead);
                        if (chunkBufferPrepareReadNextHead == null) {
                            break;
                        }
                        chunkBufferM1863prepareReadFirstHead = chunkBufferPrepareReadNextHead;
                    } catch (Throwable th) {
                        th = th;
                        InlineMarker.finallyStart(1);
                        if (z) {
                            UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                        }
                        InlineMarker.finallyEnd(1);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    z = true;
                }
            }
            InlineMarker.finallyStart(1);
            if (z) {
                UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
            }
            InlineMarker.finallyEnd(1);
        }
        return i2;
    }

    private static final long readFullyBytesTemplate(Input input, long j, long j2, Function4<? super Memory, ? super Long, ? super Long, ? super Integer, Unit> function4) throws Throwable {
        boolean z;
        ChunkBuffer chunkBufferM1863prepareReadFirstHead = UnsafeKt.m1863prepareReadFirstHead(input, 1);
        if (chunkBufferM1863prepareReadFirstHead != null) {
            while (true) {
                try {
                    ChunkBuffer chunkBuffer = chunkBufferM1863prepareReadFirstHead;
                    int iMin = (int) Math.min(j2, chunkBuffer.getWritePosition() - chunkBuffer.getReadPosition());
                    function4.invoke(Memory.m1592boximpl(chunkBuffer.getMemory()), Long.valueOf(chunkBuffer.getReadPosition()), Long.valueOf(j), Integer.valueOf(iMin));
                    chunkBuffer.discardExact(iMin);
                    long j3 = iMin;
                    j2 -= j3;
                    j += j3;
                    if (j2 <= 0) {
                        z = true;
                        break;
                    }
                    z = false;
                    try {
                        ChunkBuffer chunkBufferPrepareReadNextHead = UnsafeKt.prepareReadNextHead(input, chunkBufferM1863prepareReadFirstHead);
                        if (chunkBufferPrepareReadNextHead == null) {
                            break;
                        }
                        chunkBufferM1863prepareReadFirstHead = chunkBufferPrepareReadNextHead;
                    } catch (Throwable th) {
                        th = th;
                        InlineMarker.finallyStart(1);
                        if (z) {
                            UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                        }
                        InlineMarker.finallyEnd(1);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    z = true;
                }
            }
            InlineMarker.finallyStart(1);
            if (z) {
                UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
            }
            InlineMarker.finallyEnd(1);
        }
        return j2;
    }

    private static final int readFullyTemplate(Input input, int i, int i2, int i3, Function3<? super Buffer, ? super Integer, ? super Integer, Unit> function3) throws Throwable {
        boolean z;
        ChunkBuffer chunkBufferPrepareReadNextHead;
        ChunkBuffer chunkBufferM1863prepareReadFirstHead = UnsafeKt.m1863prepareReadFirstHead(input, 1);
        if (chunkBufferM1863prepareReadFirstHead != null) {
            int i4 = 1;
            while (true) {
                try {
                    ChunkBuffer chunkBuffer = chunkBufferM1863prepareReadFirstHead;
                    int writePosition = chunkBuffer.getWritePosition() - chunkBuffer.getReadPosition();
                    z = false;
                    if (writePosition >= i4) {
                        try {
                            ChunkBuffer chunkBuffer2 = chunkBufferM1863prepareReadFirstHead;
                            int iMin = Math.min(i2, (chunkBuffer2.getWritePosition() - chunkBuffer2.getReadPosition()) / i3);
                            function3.invoke(chunkBuffer2, Integer.valueOf(i), Integer.valueOf(iMin));
                            i2 -= iMin;
                            i += iMin;
                            i4 = i2 > 0 ? i3 : 0;
                            InlineMarker.finallyStart(1);
                            ChunkBuffer chunkBuffer3 = chunkBufferM1863prepareReadFirstHead;
                            writePosition = chunkBuffer3.getWritePosition() - chunkBuffer3.getReadPosition();
                            InlineMarker.finallyEnd(1);
                        } finally {
                        }
                    }
                    if (writePosition == 0) {
                        try {
                            chunkBufferPrepareReadNextHead = UnsafeKt.prepareReadNextHead(input, chunkBufferM1863prepareReadFirstHead);
                        } catch (Throwable th) {
                            th = th;
                            InlineMarker.finallyStart(1);
                            if (z) {
                                UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                            }
                            InlineMarker.finallyEnd(1);
                            throw th;
                        }
                    } else if (writePosition >= i4) {
                        ChunkBuffer chunkBuffer4 = chunkBufferM1863prepareReadFirstHead;
                        if (chunkBuffer4.getCapacity() - chunkBuffer4.getLimit() < 8) {
                            UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                            chunkBufferPrepareReadNextHead = UnsafeKt.m1863prepareReadFirstHead(input, i4);
                        } else {
                            chunkBufferPrepareReadNextHead = chunkBufferM1863prepareReadFirstHead;
                        }
                    } else {
                        UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                        chunkBufferPrepareReadNextHead = UnsafeKt.m1863prepareReadFirstHead(input, i4);
                    }
                    if (chunkBufferPrepareReadNextHead == null) {
                        break;
                    }
                    if (i4 <= 0) {
                        z = true;
                        chunkBufferM1863prepareReadFirstHead = chunkBufferPrepareReadNextHead;
                        break;
                    }
                    chunkBufferM1863prepareReadFirstHead = chunkBufferPrepareReadNextHead;
                } catch (Throwable th2) {
                    th = th2;
                    z = true;
                }
            }
            InlineMarker.finallyStart(1);
            if (z) {
                UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
            }
            InlineMarker.finallyEnd(1);
        }
        return i2;
    }
}
