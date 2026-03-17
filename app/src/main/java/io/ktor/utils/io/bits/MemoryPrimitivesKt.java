package io.ktor.utils.io.bits;

import io.ktor.utils.io.core.internal.NumbersKt;
import java.nio.ByteBuffer;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.UShort;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u000f\u001a\u001f\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001f\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0007H\u0086\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u001f\u0010\r\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u001f\u0010\r\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0007H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001f\u0010\u0013\u001a\u00020\u0010*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001f\u0010\u0013\u001a\u00020\u0010*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0007H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a'\u0010\u001a\u001a\u00020\u0017*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u0003H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a'\u0010\u001a\u001a\u00020\u0017*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0003H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a'\u0010\u001f\u001a\u00020\u0017*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\nH\u0086\bø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a'\u0010\u001f\u001a\u00020\u0017*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\nH\u0086\bø\u0001\u0000¢\u0006\u0004\b \u0010!\u001a'\u0010$\u001a\u00020\u0017*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u0010H\u0086\bø\u0001\u0000¢\u0006\u0004\b\"\u0010#\u001a'\u0010$\u001a\u00020\u0017*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0010H\u0086\bø\u0001\u0000¢\u0006\u0004\b%\u0010&\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lio/ktor/utils/io/bits/Memory;", "", "offset", "Lkotlin/UInt;", "loadUIntAt-xtk156I", "(Ljava/nio/ByteBuffer;I)I", "loadUIntAt", "", "loadUIntAt-pkUVrfw", "(Ljava/nio/ByteBuffer;J)I", "Lkotlin/ULong;", "loadULongAt-xtk156I", "(Ljava/nio/ByteBuffer;I)J", "loadULongAt", "loadULongAt-pkUVrfw", "(Ljava/nio/ByteBuffer;J)J", "Lkotlin/UShort;", "loadUShortAt-xtk156I", "(Ljava/nio/ByteBuffer;I)S", "loadUShortAt", "loadUShortAt-pkUVrfw", "(Ljava/nio/ByteBuffer;J)S", "value", "", "storeUIntAt-sLALDiY", "(Ljava/nio/ByteBuffer;II)V", "storeUIntAt", "storeUIntAt-0Rnu8j8", "(Ljava/nio/ByteBuffer;JI)V", "storeULongAt-K5D3Yio", "(Ljava/nio/ByteBuffer;IJ)V", "storeULongAt", "storeULongAt-vUOAiV4", "(Ljava/nio/ByteBuffer;JJ)V", "storeUShortAt-OsIYvYc", "(Ljava/nio/ByteBuffer;IS)V", "storeUShortAt", "storeUShortAt-_uj5-7g", "(Ljava/nio/ByteBuffer;JS)V"}, k = 2, mv = {1, 4, 1})
public final class MemoryPrimitivesKt {
    /* JADX INFO: renamed from: loadUShortAt-xtk156I, reason: not valid java name */
    public static final short m1650loadUShortAtxtk156I(ByteBuffer byteBuffer, int i) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        return UShort.m2157constructorimpl(byteBuffer.getShort(i));
    }

    /* JADX INFO: renamed from: loadUShortAt-pkUVrfw, reason: not valid java name */
    public static final short m1649loadUShortAtpkUVrfw(ByteBuffer byteBuffer, long j) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        if (j < 2147483647L) {
            return UShort.m2157constructorimpl(byteBuffer.getShort((int) j));
        }
        NumbersKt.failLongToIntConversion(j, "offset");
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: storeUShortAt-OsIYvYc, reason: not valid java name */
    public static final void m1655storeUShortAtOsIYvYc(ByteBuffer byteBuffer, int i, short s) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        byteBuffer.putShort(i, s);
    }

    /* JADX INFO: renamed from: storeUShortAt-_uj5-7g, reason: not valid java name */
    public static final void m1656storeUShortAt_uj57g(ByteBuffer byteBuffer, long j, short s) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        if (j >= 2147483647L) {
            NumbersKt.failLongToIntConversion(j, "offset");
            throw new KotlinNothingValueException();
        }
        byteBuffer.putShort((int) j, s);
    }

    /* JADX INFO: renamed from: loadUIntAt-xtk156I, reason: not valid java name */
    public static final int m1646loadUIntAtxtk156I(ByteBuffer byteBuffer, int i) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        return UInt.m1971constructorimpl(byteBuffer.getInt(i));
    }

    /* JADX INFO: renamed from: loadUIntAt-pkUVrfw, reason: not valid java name */
    public static final int m1645loadUIntAtpkUVrfw(ByteBuffer byteBuffer, long j) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        if (j < 2147483647L) {
            return UInt.m1971constructorimpl(byteBuffer.getInt((int) j));
        }
        NumbersKt.failLongToIntConversion(j, "offset");
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: storeUIntAt-sLALDiY, reason: not valid java name */
    public static final void m1652storeUIntAtsLALDiY(ByteBuffer byteBuffer, int i, int i2) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        byteBuffer.putInt(i, i2);
    }

    /* JADX INFO: renamed from: storeUIntAt-0Rnu8j8, reason: not valid java name */
    public static final void m1651storeUIntAt0Rnu8j8(ByteBuffer byteBuffer, long j, int i) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        if (j >= 2147483647L) {
            NumbersKt.failLongToIntConversion(j, "offset");
            throw new KotlinNothingValueException();
        }
        byteBuffer.putInt((int) j, i);
    }

    /* JADX INFO: renamed from: loadULongAt-xtk156I, reason: not valid java name */
    public static final long m1648loadULongAtxtk156I(ByteBuffer byteBuffer, int i) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        return ULong.m2050constructorimpl(byteBuffer.getLong(i));
    }

    /* JADX INFO: renamed from: loadULongAt-pkUVrfw, reason: not valid java name */
    public static final long m1647loadULongAtpkUVrfw(ByteBuffer byteBuffer, long j) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        if (j < 2147483647L) {
            return ULong.m2050constructorimpl(byteBuffer.getLong((int) j));
        }
        NumbersKt.failLongToIntConversion(j, "offset");
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: storeULongAt-K5D3Yio, reason: not valid java name */
    public static final void m1653storeULongAtK5D3Yio(ByteBuffer byteBuffer, int i, long j) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        byteBuffer.putLong(i, j);
    }

    /* JADX INFO: renamed from: storeULongAt-vUOAiV4, reason: not valid java name */
    public static final void m1654storeULongAtvUOAiV4(ByteBuffer byteBuffer, long j, long j2) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        if (j >= 2147483647L) {
            NumbersKt.failLongToIntConversion(j, "offset");
            throw new KotlinNothingValueException();
        }
        byteBuffer.putLong((int) j, j2);
    }
}
