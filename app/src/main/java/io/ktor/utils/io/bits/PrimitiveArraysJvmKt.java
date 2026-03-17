package io.ktor.utils.io.bits;

import com.google.firebase.analytics.FirebaseAnalytics;
import io.ktor.utils.io.core.internal.NumbersKt;
import java.nio.ByteBuffer;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0013\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0010\u0016\n\u0002\b\u0005\n\u0002\u0010\u0017\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a8\u0010\n\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0001ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a8\u0010\n\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0001ø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u001a8\u0010\u0011\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u000e2\b\b\u0002\u0010\u0005\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0001ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a8\u0010\u0011\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u000e2\b\b\u0002\u0010\u0005\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0001ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a8\u0010\u0017\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00142\b\b\u0002\u0010\u0005\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0001ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a8\u0010\u0017\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00142\b\b\u0002\u0010\u0005\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0001ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a8\u0010\u001d\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u001a2\b\b\u0002\u0010\u0005\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0001ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a8\u0010\u001d\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u001a2\b\b\u0002\u0010\u0005\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0001ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001a8\u0010#\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020 2\b\b\u0002\u0010\u0005\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0001ø\u0001\u0000¢\u0006\u0004\b!\u0010\"\u001a8\u0010#\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020 2\b\b\u0002\u0010\u0005\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0001ø\u0001\u0000¢\u0006\u0004\b$\u0010%\u001a8\u0010)\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010&\u001a\u00020\u00032\b\b\u0002\u0010'\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0001ø\u0001\u0000¢\u0006\u0004\b(\u0010\t\u001a8\u0010)\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u00032\b\b\u0002\u0010'\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0001ø\u0001\u0000¢\u0006\u0004\b*\u0010\r\u001a8\u0010,\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010&\u001a\u00020\u000e2\b\b\u0002\u0010'\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0001ø\u0001\u0000¢\u0006\u0004\b+\u0010\u0010\u001a8\u0010,\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u000e2\b\b\u0002\u0010'\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0001ø\u0001\u0000¢\u0006\u0004\b-\u0010\u0013\u001a8\u0010/\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010&\u001a\u00020\u00142\b\b\u0002\u0010'\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0001ø\u0001\u0000¢\u0006\u0004\b.\u0010\u0016\u001a8\u0010/\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u00142\b\b\u0002\u0010'\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0001ø\u0001\u0000¢\u0006\u0004\b0\u0010\u0019\u001a8\u00102\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010&\u001a\u00020\u001a2\b\b\u0002\u0010'\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0001ø\u0001\u0000¢\u0006\u0004\b1\u0010\u001c\u001a8\u00102\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u001a2\b\b\u0002\u0010'\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0001ø\u0001\u0000¢\u0006\u0004\b3\u0010\u001f\u001a8\u00105\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010&\u001a\u00020 2\b\b\u0002\u0010'\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0001ø\u0001\u0000¢\u0006\u0004\b4\u0010\"\u001a8\u00105\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020 2\b\b\u0002\u0010'\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0001ø\u0001\u0000¢\u0006\u0004\b6\u0010%\u001a\u001c\u00108\u001a\u000207*\u0002072\u0006\u0010\u0002\u001a\u00020\u0001H\u0082\b¢\u0006\u0004\b8\u00109\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lio/ktor/utils/io/bits/Memory;", "", "offset", "", FirebaseAnalytics.Param.DESTINATION, "destinationOffset", "count", "", "loadDoubleArray-KUjKYZc", "(Ljava/nio/ByteBuffer;I[DII)V", "loadDoubleArray", "", "loadDoubleArray-XWWvNjo", "(Ljava/nio/ByteBuffer;J[DII)V", "", "loadFloatArray-4iahAcY", "(Ljava/nio/ByteBuffer;I[FII)V", "loadFloatArray", "loadFloatArray-ECwikis", "(Ljava/nio/ByteBuffer;J[FII)V", "", "loadIntArray-fL2E08M", "(Ljava/nio/ByteBuffer;I[III)V", "loadIntArray", "loadIntArray-yGba50k", "(Ljava/nio/ByteBuffer;J[III)V", "", "loadLongArray-v7_xXSA", "(Ljava/nio/ByteBuffer;I[JII)V", "loadLongArray", "loadLongArray-7oynhWg", "(Ljava/nio/ByteBuffer;J[JII)V", "", "loadShortArray-96Q0Wk8", "(Ljava/nio/ByteBuffer;I[SII)V", "loadShortArray", "loadShortArray-c7X_M7M", "(Ljava/nio/ByteBuffer;J[SII)V", "source", "sourceOffset", "storeDoubleArray-KUjKYZc", "storeDoubleArray", "storeDoubleArray-XWWvNjo", "storeFloatArray-4iahAcY", "storeFloatArray", "storeFloatArray-ECwikis", "storeIntArray-fL2E08M", "storeIntArray", "storeIntArray-yGba50k", "storeLongArray-v7_xXSA", "storeLongArray", "storeLongArray-7oynhWg", "storeShortArray-96Q0Wk8", "storeShortArray", "storeShortArray-c7X_M7M", "Ljava/nio/ByteBuffer;", "withOffset", "(Ljava/nio/ByteBuffer;I)Ljava/nio/ByteBuffer;"}, k = 2, mv = {1, 4, 1})
public final class PrimitiveArraysJvmKt {
    /* JADX INFO: renamed from: loadShortArray-c7X_M7M, reason: not valid java name */
    public static final void m1715loadShortArrayc7X_M7M(ByteBuffer byteBuffer, long j, short[] sArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(sArr, "");
        if (j < 2147483647L) {
            m1713loadShortArray96Q0Wk8(byteBuffer, (int) j, sArr, i, i2);
        } else {
            NumbersKt.failLongToIntConversion(j, "offset");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: loadIntArray-yGba50k, reason: not valid java name */
    public static final void m1707loadIntArrayyGba50k(ByteBuffer byteBuffer, long j, int[] iArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(iArr, "");
        if (j < 2147483647L) {
            m1705loadIntArrayfL2E08M(byteBuffer, (int) j, iArr, i, i2);
        } else {
            NumbersKt.failLongToIntConversion(j, "offset");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: loadLongArray-7oynhWg, reason: not valid java name */
    public static final void m1709loadLongArray7oynhWg(ByteBuffer byteBuffer, long j, long[] jArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(jArr, "");
        if (j < 2147483647L) {
            m1711loadLongArrayv7_xXSA(byteBuffer, (int) j, jArr, i, i2);
        } else {
            NumbersKt.failLongToIntConversion(j, "offset");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: loadFloatArray-ECwikis, reason: not valid java name */
    public static final void m1703loadFloatArrayECwikis(ByteBuffer byteBuffer, long j, float[] fArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(fArr, "");
        if (j < 2147483647L) {
            m1701loadFloatArray4iahAcY(byteBuffer, (int) j, fArr, i, i2);
        } else {
            NumbersKt.failLongToIntConversion(j, "offset");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: loadDoubleArray-XWWvNjo, reason: not valid java name */
    public static final void m1699loadDoubleArrayXWWvNjo(ByteBuffer byteBuffer, long j, double[] dArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(dArr, "");
        if (j < 2147483647L) {
            m1697loadDoubleArrayKUjKYZc(byteBuffer, (int) j, dArr, i, i2);
        } else {
            NumbersKt.failLongToIntConversion(j, "offset");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: storeShortArray-c7X_M7M, reason: not valid java name */
    public static final void m1735storeShortArrayc7X_M7M(ByteBuffer byteBuffer, long j, short[] sArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(sArr, "");
        if (j < 2147483647L) {
            m1733storeShortArray96Q0Wk8(byteBuffer, (int) j, sArr, i, i2);
        } else {
            NumbersKt.failLongToIntConversion(j, "offset");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: storeIntArray-yGba50k, reason: not valid java name */
    public static final void m1727storeIntArrayyGba50k(ByteBuffer byteBuffer, long j, int[] iArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(iArr, "");
        if (j < 2147483647L) {
            m1725storeIntArrayfL2E08M(byteBuffer, (int) j, iArr, i, i2);
        } else {
            NumbersKt.failLongToIntConversion(j, "offset");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: storeLongArray-7oynhWg, reason: not valid java name */
    public static final void m1729storeLongArray7oynhWg(ByteBuffer byteBuffer, long j, long[] jArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(jArr, "");
        if (j < 2147483647L) {
            m1731storeLongArrayv7_xXSA(byteBuffer, (int) j, jArr, i, i2);
        } else {
            NumbersKt.failLongToIntConversion(j, "offset");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: storeFloatArray-ECwikis, reason: not valid java name */
    public static final void m1723storeFloatArrayECwikis(ByteBuffer byteBuffer, long j, float[] fArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(fArr, "");
        if (j < 2147483647L) {
            m1721storeFloatArray4iahAcY(byteBuffer, (int) j, fArr, i, i2);
        } else {
            NumbersKt.failLongToIntConversion(j, "offset");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: storeDoubleArray-XWWvNjo, reason: not valid java name */
    public static final void m1719storeDoubleArrayXWWvNjo(ByteBuffer byteBuffer, long j, double[] dArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(dArr, "");
        if (j < 2147483647L) {
            m1717storeDoubleArrayKUjKYZc(byteBuffer, (int) j, dArr, i, i2);
        } else {
            NumbersKt.failLongToIntConversion(j, "offset");
            throw new KotlinNothingValueException();
        }
    }

    private static final ByteBuffer withOffset(ByteBuffer byteBuffer, int i) {
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        Intrinsics.checkNotNull(byteBufferDuplicate);
        byteBufferDuplicate.position(i);
        return byteBufferDuplicate;
    }

    /* JADX INFO: renamed from: loadShortArray-96Q0Wk8, reason: not valid java name */
    public static final void m1713loadShortArray96Q0Wk8(ByteBuffer byteBuffer, int i, short[] sArr, int i2, int i3) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(sArr, "");
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        Intrinsics.checkNotNull(byteBufferDuplicate);
        byteBufferDuplicate.position(i);
        byteBufferDuplicate.asShortBuffer().get(sArr, i2, i3);
    }

    /* JADX INFO: renamed from: loadIntArray-fL2E08M, reason: not valid java name */
    public static final void m1705loadIntArrayfL2E08M(ByteBuffer byteBuffer, int i, int[] iArr, int i2, int i3) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(iArr, "");
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        Intrinsics.checkNotNull(byteBufferDuplicate);
        byteBufferDuplicate.position(i);
        byteBufferDuplicate.asIntBuffer().get(iArr, i2, i3);
    }

    /* JADX INFO: renamed from: loadLongArray-v7_xXSA, reason: not valid java name */
    public static final void m1711loadLongArrayv7_xXSA(ByteBuffer byteBuffer, int i, long[] jArr, int i2, int i3) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(jArr, "");
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        Intrinsics.checkNotNull(byteBufferDuplicate);
        byteBufferDuplicate.position(i);
        byteBufferDuplicate.asLongBuffer().get(jArr, i2, i3);
    }

    /* JADX INFO: renamed from: loadFloatArray-4iahAcY, reason: not valid java name */
    public static final void m1701loadFloatArray4iahAcY(ByteBuffer byteBuffer, int i, float[] fArr, int i2, int i3) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(fArr, "");
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        Intrinsics.checkNotNull(byteBufferDuplicate);
        byteBufferDuplicate.position(i);
        byteBufferDuplicate.asFloatBuffer().get(fArr, i2, i3);
    }

    /* JADX INFO: renamed from: loadDoubleArray-KUjKYZc, reason: not valid java name */
    public static final void m1697loadDoubleArrayKUjKYZc(ByteBuffer byteBuffer, int i, double[] dArr, int i2, int i3) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(dArr, "");
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        Intrinsics.checkNotNull(byteBufferDuplicate);
        byteBufferDuplicate.position(i);
        byteBufferDuplicate.asDoubleBuffer().get(dArr, i2, i3);
    }

    /* JADX INFO: renamed from: storeShortArray-96Q0Wk8, reason: not valid java name */
    public static final void m1733storeShortArray96Q0Wk8(ByteBuffer byteBuffer, int i, short[] sArr, int i2, int i3) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(sArr, "");
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        Intrinsics.checkNotNull(byteBufferDuplicate);
        byteBufferDuplicate.position(i);
        byteBufferDuplicate.asShortBuffer().put(sArr, i2, i3);
    }

    /* JADX INFO: renamed from: storeIntArray-fL2E08M, reason: not valid java name */
    public static final void m1725storeIntArrayfL2E08M(ByteBuffer byteBuffer, int i, int[] iArr, int i2, int i3) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(iArr, "");
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        Intrinsics.checkNotNull(byteBufferDuplicate);
        byteBufferDuplicate.position(i);
        byteBufferDuplicate.asIntBuffer().put(iArr, i2, i3);
    }

    /* JADX INFO: renamed from: storeLongArray-v7_xXSA, reason: not valid java name */
    public static final void m1731storeLongArrayv7_xXSA(ByteBuffer byteBuffer, int i, long[] jArr, int i2, int i3) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(jArr, "");
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        Intrinsics.checkNotNull(byteBufferDuplicate);
        byteBufferDuplicate.position(i);
        byteBufferDuplicate.asLongBuffer().put(jArr, i2, i3);
    }

    /* JADX INFO: renamed from: storeFloatArray-4iahAcY, reason: not valid java name */
    public static final void m1721storeFloatArray4iahAcY(ByteBuffer byteBuffer, int i, float[] fArr, int i2, int i3) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(fArr, "");
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        Intrinsics.checkNotNull(byteBufferDuplicate);
        byteBufferDuplicate.position(i);
        byteBufferDuplicate.asFloatBuffer().put(fArr, i2, i3);
    }

    /* JADX INFO: renamed from: storeDoubleArray-KUjKYZc, reason: not valid java name */
    public static final void m1717storeDoubleArrayKUjKYZc(ByteBuffer byteBuffer, int i, double[] dArr, int i2, int i3) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(dArr, "");
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        Intrinsics.checkNotNull(byteBufferDuplicate);
        byteBufferDuplicate.position(i);
        byteBufferDuplicate.asDoubleBuffer().put(dArr, i2, i3);
    }

    /* JADX INFO: renamed from: storeShortArray-c7X_M7M$default, reason: not valid java name */
    public static /* synthetic */ void m1736storeShortArrayc7X_M7M$default(ByteBuffer byteBuffer, long j, short[] sArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i = 0;
        }
        int i4 = i;
        if ((i3 & 8) != 0) {
            i2 = sArr.length - i4;
        }
        m1735storeShortArrayc7X_M7M(byteBuffer, j, sArr, i4, i2);
    }

    /* JADX INFO: renamed from: storeShortArray-96Q0Wk8$default, reason: not valid java name */
    public static /* synthetic */ void m1734storeShortArray96Q0Wk8$default(ByteBuffer byteBuffer, int i, short[] sArr, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = sArr.length - i2;
        }
        m1733storeShortArray96Q0Wk8(byteBuffer, i, sArr, i2, i3);
    }

    /* JADX INFO: renamed from: storeLongArray-v7_xXSA$default, reason: not valid java name */
    public static /* synthetic */ void m1732storeLongArrayv7_xXSA$default(ByteBuffer byteBuffer, int i, long[] jArr, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = jArr.length - i2;
        }
        m1731storeLongArrayv7_xXSA(byteBuffer, i, jArr, i2, i3);
    }

    /* JADX INFO: renamed from: storeLongArray-7oynhWg$default, reason: not valid java name */
    public static /* synthetic */ void m1730storeLongArray7oynhWg$default(ByteBuffer byteBuffer, long j, long[] jArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i = 0;
        }
        int i4 = i;
        if ((i3 & 8) != 0) {
            i2 = jArr.length - i4;
        }
        m1729storeLongArray7oynhWg(byteBuffer, j, jArr, i4, i2);
    }

    /* JADX INFO: renamed from: storeIntArray-yGba50k$default, reason: not valid java name */
    public static /* synthetic */ void m1728storeIntArrayyGba50k$default(ByteBuffer byteBuffer, long j, int[] iArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i = 0;
        }
        int i4 = i;
        if ((i3 & 8) != 0) {
            i2 = iArr.length - i4;
        }
        m1727storeIntArrayyGba50k(byteBuffer, j, iArr, i4, i2);
    }

    /* JADX INFO: renamed from: storeIntArray-fL2E08M$default, reason: not valid java name */
    public static /* synthetic */ void m1726storeIntArrayfL2E08M$default(ByteBuffer byteBuffer, int i, int[] iArr, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = iArr.length - i2;
        }
        m1725storeIntArrayfL2E08M(byteBuffer, i, iArr, i2, i3);
    }

    /* JADX INFO: renamed from: storeFloatArray-ECwikis$default, reason: not valid java name */
    public static /* synthetic */ void m1724storeFloatArrayECwikis$default(ByteBuffer byteBuffer, long j, float[] fArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i = 0;
        }
        int i4 = i;
        if ((i3 & 8) != 0) {
            i2 = fArr.length - i4;
        }
        m1723storeFloatArrayECwikis(byteBuffer, j, fArr, i4, i2);
    }

    /* JADX INFO: renamed from: storeFloatArray-4iahAcY$default, reason: not valid java name */
    public static /* synthetic */ void m1722storeFloatArray4iahAcY$default(ByteBuffer byteBuffer, int i, float[] fArr, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = fArr.length - i2;
        }
        m1721storeFloatArray4iahAcY(byteBuffer, i, fArr, i2, i3);
    }

    /* JADX INFO: renamed from: storeDoubleArray-XWWvNjo$default, reason: not valid java name */
    public static /* synthetic */ void m1720storeDoubleArrayXWWvNjo$default(ByteBuffer byteBuffer, long j, double[] dArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i = 0;
        }
        int i4 = i;
        if ((i3 & 8) != 0) {
            i2 = dArr.length - i4;
        }
        m1719storeDoubleArrayXWWvNjo(byteBuffer, j, dArr, i4, i2);
    }

    /* JADX INFO: renamed from: storeDoubleArray-KUjKYZc$default, reason: not valid java name */
    public static /* synthetic */ void m1718storeDoubleArrayKUjKYZc$default(ByteBuffer byteBuffer, int i, double[] dArr, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = dArr.length - i2;
        }
        m1717storeDoubleArrayKUjKYZc(byteBuffer, i, dArr, i2, i3);
    }

    /* JADX INFO: renamed from: loadShortArray-c7X_M7M$default, reason: not valid java name */
    public static /* synthetic */ void m1716loadShortArrayc7X_M7M$default(ByteBuffer byteBuffer, long j, short[] sArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i = 0;
        }
        int i4 = i;
        if ((i3 & 8) != 0) {
            i2 = sArr.length - i4;
        }
        m1715loadShortArrayc7X_M7M(byteBuffer, j, sArr, i4, i2);
    }

    /* JADX INFO: renamed from: loadShortArray-96Q0Wk8$default, reason: not valid java name */
    public static /* synthetic */ void m1714loadShortArray96Q0Wk8$default(ByteBuffer byteBuffer, int i, short[] sArr, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = sArr.length - i2;
        }
        m1713loadShortArray96Q0Wk8(byteBuffer, i, sArr, i2, i3);
    }

    /* JADX INFO: renamed from: loadLongArray-v7_xXSA$default, reason: not valid java name */
    public static /* synthetic */ void m1712loadLongArrayv7_xXSA$default(ByteBuffer byteBuffer, int i, long[] jArr, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = jArr.length - i2;
        }
        m1711loadLongArrayv7_xXSA(byteBuffer, i, jArr, i2, i3);
    }

    /* JADX INFO: renamed from: loadLongArray-7oynhWg$default, reason: not valid java name */
    public static /* synthetic */ void m1710loadLongArray7oynhWg$default(ByteBuffer byteBuffer, long j, long[] jArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i = 0;
        }
        int i4 = i;
        if ((i3 & 8) != 0) {
            i2 = jArr.length - i4;
        }
        m1709loadLongArray7oynhWg(byteBuffer, j, jArr, i4, i2);
    }

    /* JADX INFO: renamed from: loadIntArray-yGba50k$default, reason: not valid java name */
    public static /* synthetic */ void m1708loadIntArrayyGba50k$default(ByteBuffer byteBuffer, long j, int[] iArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i = 0;
        }
        int i4 = i;
        if ((i3 & 8) != 0) {
            i2 = iArr.length - i4;
        }
        m1707loadIntArrayyGba50k(byteBuffer, j, iArr, i4, i2);
    }

    /* JADX INFO: renamed from: loadIntArray-fL2E08M$default, reason: not valid java name */
    public static /* synthetic */ void m1706loadIntArrayfL2E08M$default(ByteBuffer byteBuffer, int i, int[] iArr, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = iArr.length - i2;
        }
        m1705loadIntArrayfL2E08M(byteBuffer, i, iArr, i2, i3);
    }

    /* JADX INFO: renamed from: loadFloatArray-ECwikis$default, reason: not valid java name */
    public static /* synthetic */ void m1704loadFloatArrayECwikis$default(ByteBuffer byteBuffer, long j, float[] fArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i = 0;
        }
        int i4 = i;
        if ((i3 & 8) != 0) {
            i2 = fArr.length - i4;
        }
        m1703loadFloatArrayECwikis(byteBuffer, j, fArr, i4, i2);
    }

    /* JADX INFO: renamed from: loadFloatArray-4iahAcY$default, reason: not valid java name */
    public static /* synthetic */ void m1702loadFloatArray4iahAcY$default(ByteBuffer byteBuffer, int i, float[] fArr, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = fArr.length - i2;
        }
        m1701loadFloatArray4iahAcY(byteBuffer, i, fArr, i2, i3);
    }

    /* JADX INFO: renamed from: loadDoubleArray-XWWvNjo$default, reason: not valid java name */
    public static /* synthetic */ void m1700loadDoubleArrayXWWvNjo$default(ByteBuffer byteBuffer, long j, double[] dArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i = 0;
        }
        int i4 = i;
        if ((i3 & 8) != 0) {
            i2 = dArr.length - i4;
        }
        m1699loadDoubleArrayXWWvNjo(byteBuffer, j, dArr, i4, i2);
    }

    /* JADX INFO: renamed from: loadDoubleArray-KUjKYZc$default, reason: not valid java name */
    public static /* synthetic */ void m1698loadDoubleArrayKUjKYZc$default(ByteBuffer byteBuffer, int i, double[] dArr, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = dArr.length - i2;
        }
        m1697loadDoubleArrayKUjKYZc(byteBuffer, i, dArr, i2, i3);
    }
}
