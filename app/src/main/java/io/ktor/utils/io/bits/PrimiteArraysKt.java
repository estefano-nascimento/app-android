package io.ktor.utils.io.bits;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.Metadata;
import kotlin.UByteArray;
import kotlin.UIntArray;
import kotlin.ULongArray;
import kotlin.UShortArray;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0016\u001a;\u0010\n\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0001H\u0086\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a;\u0010\n\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0001H\u0086\bø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u001a;\u0010\u0010\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u000e2\b\b\u0002\u0010\u0005\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0001H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\t\u001a;\u0010\u0010\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u000e2\b\b\u0002\u0010\u0005\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0001H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\r\u001a;\u0010\u0015\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00122\b\b\u0002\u0010\u0005\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0001H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a;\u0010\u0015\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00122\b\b\u0002\u0010\u0005\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0001H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a;\u0010\u001b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00182\b\b\u0002\u0010\u0005\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0001H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a;\u0010\u001b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00182\b\b\u0002\u0010\u0005\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0001H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a;\u0010!\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u001e2\b\b\u0002\u0010\u0005\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0001H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 \u001a;\u0010!\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u001e2\b\b\u0002\u0010\u0005\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0001H\u0086\bø\u0001\u0000¢\u0006\u0004\b\"\u0010#\u001a;\u0010'\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010$\u001a\u00020\u00032\b\b\u0002\u0010%\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0001H\u0086\bø\u0001\u0000¢\u0006\u0004\b&\u0010\t\u001a;\u0010'\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u00032\b\b\u0002\u0010%\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0001H\u0086\bø\u0001\u0000¢\u0006\u0004\b(\u0010\r\u001a;\u0010*\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010$\u001a\u00020\u000e2\b\b\u0002\u0010%\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0001H\u0086\bø\u0001\u0000¢\u0006\u0004\b)\u0010\t\u001a;\u0010*\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u000e2\b\b\u0002\u0010%\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0001H\u0086\bø\u0001\u0000¢\u0006\u0004\b+\u0010\r\u001a;\u0010-\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010$\u001a\u00020\u00122\b\b\u0002\u0010%\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0001H\u0086\bø\u0001\u0000¢\u0006\u0004\b,\u0010\u0014\u001a;\u0010-\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u00122\b\b\u0002\u0010%\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0001H\u0086\bø\u0001\u0000¢\u0006\u0004\b.\u0010\u0017\u001a;\u00100\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010$\u001a\u00020\u00182\b\b\u0002\u0010%\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0001H\u0086\bø\u0001\u0000¢\u0006\u0004\b/\u0010\u001a\u001a;\u00100\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u00182\b\b\u0002\u0010%\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0001H\u0086\bø\u0001\u0000¢\u0006\u0004\b1\u0010\u001d\u001a;\u00103\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010$\u001a\u00020\u001e2\b\b\u0002\u0010%\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0001H\u0086\bø\u0001\u0000¢\u0006\u0004\b2\u0010 \u001a;\u00103\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u001e2\b\b\u0002\u0010%\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0001H\u0086\bø\u0001\u0000¢\u0006\u0004\b4\u0010#\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lio/ktor/utils/io/bits/Memory;", "", "offset", "", FirebaseAnalytics.Param.DESTINATION, "destinationOffset", "count", "", "loadByteArray-1sQv-GY", "(Ljava/nio/ByteBuffer;I[BII)V", "loadByteArray", "", "loadByteArray-tS5kjXo", "(Ljava/nio/ByteBuffer;J[BII)V", "Lkotlin/UByteArray;", "loadUByteArray-MNnqWwU", "loadUByteArray", "loadUByteArray-zUZJq0w", "Lkotlin/UIntArray;", "loadUIntArray-c9ghqu0", "(Ljava/nio/ByteBuffer;I[III)V", "loadUIntArray", "loadUIntArray-IiM6BKY", "(Ljava/nio/ByteBuffer;J[III)V", "Lkotlin/ULongArray;", "loadULongArray--ReD1cY", "(Ljava/nio/ByteBuffer;I[JII)V", "loadULongArray", "loadULongArray-LZRIK90", "(Ljava/nio/ByteBuffer;J[JII)V", "Lkotlin/UShortArray;", "loadUShortArray-Fd_0kgM", "(Ljava/nio/ByteBuffer;I[SII)V", "loadUShortArray", "loadUShortArray-ItsHwlw", "(Ljava/nio/ByteBuffer;J[SII)V", "source", "sourceOffset", "storeByteArray-1sQv-GY", "storeByteArray", "storeByteArray-tS5kjXo", "storeUByteArray-MNnqWwU", "storeUByteArray", "storeUByteArray-zUZJq0w", "storeUIntArray-c9ghqu0", "storeUIntArray", "storeUIntArray-IiM6BKY", "storeULongArray--ReD1cY", "storeULongArray", "storeULongArray-LZRIK90", "storeUShortArray-Fd_0kgM", "storeUShortArray", "storeUShortArray-ItsHwlw"}, k = 2, mv = {1, 4, 1})
public final class PrimiteArraysKt {
    /* JADX INFO: renamed from: loadByteArray-1sQv-GY$default, reason: not valid java name */
    public static /* synthetic */ void m1658loadByteArray1sQvGY$default(ByteBuffer byteBuffer, int i, byte[] bArr, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = bArr.length - i2;
        }
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(bArr, "");
        MemoryJvmKt.m1610copyToFs5fovk(byteBuffer, bArr, i, i3, i2);
    }

    /* JADX INFO: renamed from: loadByteArray-1sQv-GY, reason: not valid java name */
    public static final void m1657loadByteArray1sQvGY(ByteBuffer byteBuffer, int i, byte[] bArr, int i2, int i3) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(bArr, "");
        MemoryJvmKt.m1610copyToFs5fovk(byteBuffer, bArr, i, i3, i2);
    }

    /* JADX INFO: renamed from: loadByteArray-tS5kjXo$default, reason: not valid java name */
    public static /* synthetic */ void m1660loadByteArraytS5kjXo$default(ByteBuffer byteBuffer, long j, byte[] bArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i = 0;
        }
        int i4 = i;
        if ((i3 & 8) != 0) {
            i2 = bArr.length - i4;
        }
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(bArr, "");
        MemoryJvmKt.m1612copyToodTdu9Q(byteBuffer, bArr, j, i2, i4);
    }

    /* JADX INFO: renamed from: loadByteArray-tS5kjXo, reason: not valid java name */
    public static final void m1659loadByteArraytS5kjXo(ByteBuffer byteBuffer, long j, byte[] bArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(bArr, "");
        MemoryJvmKt.m1612copyToodTdu9Q(byteBuffer, bArr, j, i2, i);
    }

    /* JADX INFO: renamed from: loadUByteArray-MNnqWwU$default, reason: not valid java name */
    public static /* synthetic */ void m1662loadUByteArrayMNnqWwU$default(ByteBuffer byteBuffer, int i, byte[] bArr, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = UByteArray.m1953getSizeimpl(bArr) - i2;
        }
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(bArr, "");
        MemoryJvmKt.m1610copyToFs5fovk(byteBuffer, bArr, i, i3, i2);
    }

    /* JADX INFO: renamed from: loadUByteArray-MNnqWwU, reason: not valid java name */
    public static final void m1661loadUByteArrayMNnqWwU(ByteBuffer byteBuffer, int i, byte[] bArr, int i2, int i3) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(bArr, "");
        MemoryJvmKt.m1610copyToFs5fovk(byteBuffer, bArr, i, i3, i2);
    }

    /* JADX INFO: renamed from: loadUByteArray-zUZJq0w$default, reason: not valid java name */
    public static /* synthetic */ void m1664loadUByteArrayzUZJq0w$default(ByteBuffer byteBuffer, long j, byte[] bArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i = 0;
        }
        int i4 = i;
        if ((i3 & 8) != 0) {
            i2 = UByteArray.m1953getSizeimpl(bArr) - i4;
        }
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(bArr, "");
        MemoryJvmKt.m1612copyToodTdu9Q(byteBuffer, bArr, j, i2, i4);
    }

    /* JADX INFO: renamed from: loadUByteArray-zUZJq0w, reason: not valid java name */
    public static final void m1663loadUByteArrayzUZJq0w(ByteBuffer byteBuffer, long j, byte[] bArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(bArr, "");
        MemoryJvmKt.m1612copyToodTdu9Q(byteBuffer, bArr, j, i2, i);
    }

    /* JADX INFO: renamed from: loadUShortArray-Fd_0kgM$default, reason: not valid java name */
    public static /* synthetic */ void m1674loadUShortArrayFd_0kgM$default(ByteBuffer byteBuffer, int i, short[] sArr, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = UShortArray.m2216getSizeimpl(sArr) - i2;
        }
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(sArr, "");
        PrimitiveArraysJvmKt.m1713loadShortArray96Q0Wk8(byteBuffer, i, sArr, i2, i3);
    }

    /* JADX INFO: renamed from: loadUShortArray-Fd_0kgM, reason: not valid java name */
    public static final void m1673loadUShortArrayFd_0kgM(ByteBuffer byteBuffer, int i, short[] sArr, int i2, int i3) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(sArr, "");
        PrimitiveArraysJvmKt.m1713loadShortArray96Q0Wk8(byteBuffer, i, sArr, i2, i3);
    }

    /* JADX INFO: renamed from: loadUShortArray-ItsHwlw$default, reason: not valid java name */
    public static /* synthetic */ void m1676loadUShortArrayItsHwlw$default(ByteBuffer byteBuffer, long j, short[] sArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i = 0;
        }
        int i4 = i;
        if ((i3 & 8) != 0) {
            i2 = UShortArray.m2216getSizeimpl(sArr) - i4;
        }
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(sArr, "");
        PrimitiveArraysJvmKt.m1715loadShortArrayc7X_M7M(byteBuffer, j, sArr, i4, i2);
    }

    /* JADX INFO: renamed from: loadUShortArray-ItsHwlw, reason: not valid java name */
    public static final void m1675loadUShortArrayItsHwlw(ByteBuffer byteBuffer, long j, short[] sArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(sArr, "");
        PrimitiveArraysJvmKt.m1715loadShortArrayc7X_M7M(byteBuffer, j, sArr, i, i2);
    }

    /* JADX INFO: renamed from: loadUIntArray-c9ghqu0$default, reason: not valid java name */
    public static /* synthetic */ void m1668loadUIntArrayc9ghqu0$default(ByteBuffer byteBuffer, int i, int[] iArr, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = UIntArray.m2032getSizeimpl(iArr) - i2;
        }
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(iArr, "");
        PrimitiveArraysJvmKt.m1705loadIntArrayfL2E08M(byteBuffer, i, iArr, i2, i3);
    }

    /* JADX INFO: renamed from: loadUIntArray-c9ghqu0, reason: not valid java name */
    public static final void m1667loadUIntArrayc9ghqu0(ByteBuffer byteBuffer, int i, int[] iArr, int i2, int i3) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(iArr, "");
        PrimitiveArraysJvmKt.m1705loadIntArrayfL2E08M(byteBuffer, i, iArr, i2, i3);
    }

    /* JADX INFO: renamed from: loadUIntArray-IiM6BKY$default, reason: not valid java name */
    public static /* synthetic */ void m1666loadUIntArrayIiM6BKY$default(ByteBuffer byteBuffer, long j, int[] iArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i = 0;
        }
        int i4 = i;
        if ((i3 & 8) != 0) {
            i2 = UIntArray.m2032getSizeimpl(iArr) - i4;
        }
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(iArr, "");
        PrimitiveArraysJvmKt.m1707loadIntArrayyGba50k(byteBuffer, j, iArr, i4, i2);
    }

    /* JADX INFO: renamed from: loadUIntArray-IiM6BKY, reason: not valid java name */
    public static final void m1665loadUIntArrayIiM6BKY(ByteBuffer byteBuffer, long j, int[] iArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(iArr, "");
        PrimitiveArraysJvmKt.m1707loadIntArrayyGba50k(byteBuffer, j, iArr, i, i2);
    }

    /* JADX INFO: renamed from: loadULongArray--ReD1cY$default, reason: not valid java name */
    public static /* synthetic */ void m1670loadULongArrayReD1cY$default(ByteBuffer byteBuffer, int i, long[] jArr, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = ULongArray.m2111getSizeimpl(jArr) - i2;
        }
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(jArr, "");
        PrimitiveArraysJvmKt.m1711loadLongArrayv7_xXSA(byteBuffer, i, jArr, i2, i3);
    }

    /* JADX INFO: renamed from: loadULongArray--ReD1cY, reason: not valid java name */
    public static final void m1669loadULongArrayReD1cY(ByteBuffer byteBuffer, int i, long[] jArr, int i2, int i3) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(jArr, "");
        PrimitiveArraysJvmKt.m1711loadLongArrayv7_xXSA(byteBuffer, i, jArr, i2, i3);
    }

    /* JADX INFO: renamed from: loadULongArray-LZRIK90$default, reason: not valid java name */
    public static /* synthetic */ void m1672loadULongArrayLZRIK90$default(ByteBuffer byteBuffer, long j, long[] jArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i = 0;
        }
        int i4 = i;
        if ((i3 & 8) != 0) {
            i2 = ULongArray.m2111getSizeimpl(jArr) - i4;
        }
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(jArr, "");
        PrimitiveArraysJvmKt.m1709loadLongArray7oynhWg(byteBuffer, j, jArr, i4, i2);
    }

    /* JADX INFO: renamed from: loadULongArray-LZRIK90, reason: not valid java name */
    public static final void m1671loadULongArrayLZRIK90(ByteBuffer byteBuffer, long j, long[] jArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(jArr, "");
        PrimitiveArraysJvmKt.m1709loadLongArray7oynhWg(byteBuffer, j, jArr, i, i2);
    }

    /* JADX INFO: renamed from: storeByteArray-1sQv-GY$default, reason: not valid java name */
    public static /* synthetic */ void m1678storeByteArray1sQvGY$default(ByteBuffer byteBuffer, int i, byte[] bArr, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = bArr.length - i2;
        }
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(bArr, "");
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr, i2, i3).slice().order(ByteOrder.BIG_ENDIAN);
        Intrinsics.checkNotNullExpressionValue(byteBufferOrder, "");
        Memory.m1594copyTof5Ywojk(Memory.m1593constructorimpl(byteBufferOrder), byteBuffer, 0, i3, i);
    }

    /* JADX INFO: renamed from: storeByteArray-tS5kjXo$default, reason: not valid java name */
    public static /* synthetic */ void m1680storeByteArraytS5kjXo$default(ByteBuffer byteBuffer, long j, byte[] bArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i = 0;
        }
        if ((i3 & 8) != 0) {
            i2 = bArr.length - i;
        }
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(bArr, "");
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr, i, i2).slice().order(ByteOrder.BIG_ENDIAN);
        Intrinsics.checkNotNullExpressionValue(byteBufferOrder, "");
        Memory.m1595copyToiAfECsU(Memory.m1593constructorimpl(byteBufferOrder), byteBuffer, 0L, i2, j);
    }

    /* JADX INFO: renamed from: storeUByteArray-MNnqWwU$default, reason: not valid java name */
    public static /* synthetic */ void m1682storeUByteArrayMNnqWwU$default(ByteBuffer byteBuffer, int i, byte[] bArr, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = UByteArray.m1953getSizeimpl(bArr) - i2;
        }
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(bArr, "");
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr, i2, i3).slice().order(ByteOrder.BIG_ENDIAN);
        Intrinsics.checkNotNullExpressionValue(byteBufferOrder, "");
        Memory.m1594copyTof5Ywojk(Memory.m1593constructorimpl(byteBufferOrder), byteBuffer, 0, i3, i);
    }

    /* JADX INFO: renamed from: storeUByteArray-zUZJq0w$default, reason: not valid java name */
    public static /* synthetic */ void m1684storeUByteArrayzUZJq0w$default(ByteBuffer byteBuffer, long j, byte[] bArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i = 0;
        }
        if ((i3 & 8) != 0) {
            i2 = UByteArray.m1953getSizeimpl(bArr) - i;
        }
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(bArr, "");
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr, i, i2).slice().order(ByteOrder.BIG_ENDIAN);
        Intrinsics.checkNotNullExpressionValue(byteBufferOrder, "");
        Memory.m1595copyToiAfECsU(Memory.m1593constructorimpl(byteBufferOrder), byteBuffer, 0L, i2, j);
    }

    /* JADX INFO: renamed from: storeUShortArray-Fd_0kgM$default, reason: not valid java name */
    public static /* synthetic */ void m1694storeUShortArrayFd_0kgM$default(ByteBuffer byteBuffer, int i, short[] sArr, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = UShortArray.m2216getSizeimpl(sArr) - i2;
        }
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(sArr, "");
        PrimitiveArraysJvmKt.m1733storeShortArray96Q0Wk8(byteBuffer, i, sArr, i2, i3);
    }

    /* JADX INFO: renamed from: storeUShortArray-Fd_0kgM, reason: not valid java name */
    public static final void m1693storeUShortArrayFd_0kgM(ByteBuffer byteBuffer, int i, short[] sArr, int i2, int i3) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(sArr, "");
        PrimitiveArraysJvmKt.m1733storeShortArray96Q0Wk8(byteBuffer, i, sArr, i2, i3);
    }

    /* JADX INFO: renamed from: storeUShortArray-ItsHwlw$default, reason: not valid java name */
    public static /* synthetic */ void m1696storeUShortArrayItsHwlw$default(ByteBuffer byteBuffer, long j, short[] sArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i = 0;
        }
        int i4 = i;
        if ((i3 & 8) != 0) {
            i2 = UShortArray.m2216getSizeimpl(sArr) - i4;
        }
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(sArr, "");
        PrimitiveArraysJvmKt.m1735storeShortArrayc7X_M7M(byteBuffer, j, sArr, i4, i2);
    }

    /* JADX INFO: renamed from: storeUShortArray-ItsHwlw, reason: not valid java name */
    public static final void m1695storeUShortArrayItsHwlw(ByteBuffer byteBuffer, long j, short[] sArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(sArr, "");
        PrimitiveArraysJvmKt.m1735storeShortArrayc7X_M7M(byteBuffer, j, sArr, i, i2);
    }

    /* JADX INFO: renamed from: storeUIntArray-c9ghqu0$default, reason: not valid java name */
    public static /* synthetic */ void m1688storeUIntArrayc9ghqu0$default(ByteBuffer byteBuffer, int i, int[] iArr, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = UIntArray.m2032getSizeimpl(iArr) - i2;
        }
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(iArr, "");
        PrimitiveArraysJvmKt.m1725storeIntArrayfL2E08M(byteBuffer, i, iArr, i2, i3);
    }

    /* JADX INFO: renamed from: storeUIntArray-c9ghqu0, reason: not valid java name */
    public static final void m1687storeUIntArrayc9ghqu0(ByteBuffer byteBuffer, int i, int[] iArr, int i2, int i3) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(iArr, "");
        PrimitiveArraysJvmKt.m1725storeIntArrayfL2E08M(byteBuffer, i, iArr, i2, i3);
    }

    /* JADX INFO: renamed from: storeUIntArray-IiM6BKY$default, reason: not valid java name */
    public static /* synthetic */ void m1686storeUIntArrayIiM6BKY$default(ByteBuffer byteBuffer, long j, int[] iArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i = 0;
        }
        int i4 = i;
        if ((i3 & 8) != 0) {
            i2 = UIntArray.m2032getSizeimpl(iArr) - i4;
        }
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(iArr, "");
        PrimitiveArraysJvmKt.m1727storeIntArrayyGba50k(byteBuffer, j, iArr, i4, i2);
    }

    /* JADX INFO: renamed from: storeUIntArray-IiM6BKY, reason: not valid java name */
    public static final void m1685storeUIntArrayIiM6BKY(ByteBuffer byteBuffer, long j, int[] iArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(iArr, "");
        PrimitiveArraysJvmKt.m1727storeIntArrayyGba50k(byteBuffer, j, iArr, i, i2);
    }

    /* JADX INFO: renamed from: storeULongArray--ReD1cY$default, reason: not valid java name */
    public static /* synthetic */ void m1690storeULongArrayReD1cY$default(ByteBuffer byteBuffer, int i, long[] jArr, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = ULongArray.m2111getSizeimpl(jArr) - i2;
        }
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(jArr, "");
        PrimitiveArraysJvmKt.m1731storeLongArrayv7_xXSA(byteBuffer, i, jArr, i2, i3);
    }

    /* JADX INFO: renamed from: storeULongArray--ReD1cY, reason: not valid java name */
    public static final void m1689storeULongArrayReD1cY(ByteBuffer byteBuffer, int i, long[] jArr, int i2, int i3) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(jArr, "");
        PrimitiveArraysJvmKt.m1731storeLongArrayv7_xXSA(byteBuffer, i, jArr, i2, i3);
    }

    /* JADX INFO: renamed from: storeULongArray-LZRIK90$default, reason: not valid java name */
    public static /* synthetic */ void m1692storeULongArrayLZRIK90$default(ByteBuffer byteBuffer, long j, long[] jArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i = 0;
        }
        int i4 = i;
        if ((i3 & 8) != 0) {
            i2 = ULongArray.m2111getSizeimpl(jArr) - i4;
        }
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(jArr, "");
        PrimitiveArraysJvmKt.m1729storeLongArray7oynhWg(byteBuffer, j, jArr, i4, i2);
    }

    /* JADX INFO: renamed from: storeULongArray-LZRIK90, reason: not valid java name */
    public static final void m1691storeULongArrayLZRIK90(ByteBuffer byteBuffer, long j, long[] jArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(jArr, "");
        PrimitiveArraysJvmKt.m1729storeLongArray7oynhWg(byteBuffer, j, jArr, i, i2);
    }

    /* JADX INFO: renamed from: storeByteArray-1sQv-GY, reason: not valid java name */
    public static final void m1677storeByteArray1sQvGY(ByteBuffer byteBuffer, int i, byte[] bArr, int i2, int i3) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(bArr, "");
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr, i2, i3).slice().order(ByteOrder.BIG_ENDIAN);
        Intrinsics.checkNotNullExpressionValue(byteBufferOrder, "");
        Memory.m1594copyTof5Ywojk(Memory.m1593constructorimpl(byteBufferOrder), byteBuffer, 0, i3, i);
    }

    /* JADX INFO: renamed from: storeByteArray-tS5kjXo, reason: not valid java name */
    public static final void m1679storeByteArraytS5kjXo(ByteBuffer byteBuffer, long j, byte[] bArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(bArr, "");
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr, i, i2).slice().order(ByteOrder.BIG_ENDIAN);
        Intrinsics.checkNotNullExpressionValue(byteBufferOrder, "");
        Memory.m1595copyToiAfECsU(Memory.m1593constructorimpl(byteBufferOrder), byteBuffer, 0L, i2, j);
    }

    /* JADX INFO: renamed from: storeUByteArray-MNnqWwU, reason: not valid java name */
    public static final void m1681storeUByteArrayMNnqWwU(ByteBuffer byteBuffer, int i, byte[] bArr, int i2, int i3) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(bArr, "");
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr, i2, i3).slice().order(ByteOrder.BIG_ENDIAN);
        Intrinsics.checkNotNullExpressionValue(byteBufferOrder, "");
        Memory.m1594copyTof5Ywojk(Memory.m1593constructorimpl(byteBufferOrder), byteBuffer, 0, i3, i);
    }

    /* JADX INFO: renamed from: storeUByteArray-zUZJq0w, reason: not valid java name */
    public static final void m1683storeUByteArrayzUZJq0w(ByteBuffer byteBuffer, long j, byte[] bArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(bArr, "");
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr, i, i2).slice().order(ByteOrder.BIG_ENDIAN);
        Intrinsics.checkNotNullExpressionValue(byteBufferOrder, "");
        Memory.m1595copyToiAfECsU(Memory.m1593constructorimpl(byteBufferOrder), byteBuffer, 0L, i2, j);
    }
}
