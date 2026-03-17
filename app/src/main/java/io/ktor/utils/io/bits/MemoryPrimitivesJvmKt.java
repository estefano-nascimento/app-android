package io.ktor.utils.io.bits;

import io.ktor.utils.io.core.internal.NumbersKt;
import java.nio.ByteBuffer;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0010\n\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0019\u001a\u001f\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001f\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0007H\u0086\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u001f\u0010\r\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u001f\u0010\r\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0007H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001f\u0010\u0012\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001f\u0010\u0012\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0007H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001f\u0010\u0017\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001f\u0010\u0017\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0007H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001f\u0010\u001d\u001a\u00020\u001a*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001f\u0010\u001d\u001a\u00020\u001a*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0007H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001a'\u0010$\u001a\u00020!*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010 \u001a\u00020\u0003H\u0086\bø\u0001\u0000¢\u0006\u0004\b\"\u0010#\u001a'\u0010$\u001a\u00020!*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0003H\u0086\bø\u0001\u0000¢\u0006\u0004\b%\u0010&\u001a'\u0010)\u001a\u00020!*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010 \u001a\u00020\nH\u0086\bø\u0001\u0000¢\u0006\u0004\b'\u0010(\u001a'\u0010)\u001a\u00020!*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\nH\u0086\bø\u0001\u0000¢\u0006\u0004\b*\u0010+\u001a'\u0010.\u001a\u00020!*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010 \u001a\u00020\u0001H\u0086\bø\u0001\u0000¢\u0006\u0004\b,\u0010-\u001a'\u0010.\u001a\u00020!*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0001H\u0086\bø\u0001\u0000¢\u0006\u0004\b/\u00100\u001a'\u00103\u001a\u00020!*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010 \u001a\u00020\u0007H\u0086\bø\u0001\u0000¢\u0006\u0004\b1\u00102\u001a'\u00103\u001a\u00020!*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0007H\u0086\bø\u0001\u0000¢\u0006\u0004\b4\u00105\u001a'\u00108\u001a\u00020!*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010 \u001a\u00020\u001aH\u0086\bø\u0001\u0000¢\u0006\u0004\b6\u00107\u001a'\u00108\u001a\u00020!*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u001aH\u0086\bø\u0001\u0000¢\u0006\u0004\b9\u0010:\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lio/ktor/utils/io/bits/Memory;", "", "offset", "", "loadDoubleAt-xtk156I", "(Ljava/nio/ByteBuffer;I)D", "loadDoubleAt", "", "loadDoubleAt-pkUVrfw", "(Ljava/nio/ByteBuffer;J)D", "", "loadFloatAt-xtk156I", "(Ljava/nio/ByteBuffer;I)F", "loadFloatAt", "loadFloatAt-pkUVrfw", "(Ljava/nio/ByteBuffer;J)F", "loadIntAt-xtk156I", "(Ljava/nio/ByteBuffer;I)I", "loadIntAt", "loadIntAt-pkUVrfw", "(Ljava/nio/ByteBuffer;J)I", "loadLongAt-xtk156I", "(Ljava/nio/ByteBuffer;I)J", "loadLongAt", "loadLongAt-pkUVrfw", "(Ljava/nio/ByteBuffer;J)J", "", "loadShortAt-xtk156I", "(Ljava/nio/ByteBuffer;I)S", "loadShortAt", "loadShortAt-pkUVrfw", "(Ljava/nio/ByteBuffer;J)S", "value", "", "storeDoubleAt-Zzg3DGc", "(Ljava/nio/ByteBuffer;ID)V", "storeDoubleAt", "storeDoubleAt-KOHjTOE", "(Ljava/nio/ByteBuffer;JD)V", "storeFloatAt-r2iD9jY", "(Ljava/nio/ByteBuffer;IF)V", "storeFloatAt", "storeFloatAt-t3dZL90", "(Ljava/nio/ByteBuffer;JF)V", "storeIntAt-5Mw_xsg", "(Ljava/nio/ByteBuffer;II)V", "storeIntAt", "storeIntAt-Ywqd6oY", "(Ljava/nio/ByteBuffer;JI)V", "storeLongAt-USuK2a8", "(Ljava/nio/ByteBuffer;IJ)V", "storeLongAt", "storeLongAt-PxUP_Lw", "(Ljava/nio/ByteBuffer;JJ)V", "storeShortAt-tJtnceY", "(Ljava/nio/ByteBuffer;IS)V", "storeShortAt", "storeShortAt-zC5p9Kc", "(Ljava/nio/ByteBuffer;JS)V"}, k = 2, mv = {1, 4, 1})
public final class MemoryPrimitivesJvmKt {
    /* JADX INFO: renamed from: loadShortAt-xtk156I, reason: not valid java name */
    public static final short m1634loadShortAtxtk156I(ByteBuffer byteBuffer, int i) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        return byteBuffer.getShort(i);
    }

    /* JADX INFO: renamed from: loadShortAt-pkUVrfw, reason: not valid java name */
    public static final short m1633loadShortAtpkUVrfw(ByteBuffer byteBuffer, long j) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        if (j < 2147483647L) {
            return byteBuffer.getShort((int) j);
        }
        NumbersKt.failLongToIntConversion(j, "offset");
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: loadIntAt-xtk156I, reason: not valid java name */
    public static final int m1630loadIntAtxtk156I(ByteBuffer byteBuffer, int i) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        return byteBuffer.getInt(i);
    }

    /* JADX INFO: renamed from: loadIntAt-pkUVrfw, reason: not valid java name */
    public static final int m1629loadIntAtpkUVrfw(ByteBuffer byteBuffer, long j) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        if (j < 2147483647L) {
            return byteBuffer.getInt((int) j);
        }
        NumbersKt.failLongToIntConversion(j, "offset");
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: loadLongAt-xtk156I, reason: not valid java name */
    public static final long m1632loadLongAtxtk156I(ByteBuffer byteBuffer, int i) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        return byteBuffer.getLong(i);
    }

    /* JADX INFO: renamed from: loadLongAt-pkUVrfw, reason: not valid java name */
    public static final long m1631loadLongAtpkUVrfw(ByteBuffer byteBuffer, long j) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        if (j < 2147483647L) {
            return byteBuffer.getLong((int) j);
        }
        NumbersKt.failLongToIntConversion(j, "offset");
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: loadFloatAt-xtk156I, reason: not valid java name */
    public static final float m1628loadFloatAtxtk156I(ByteBuffer byteBuffer, int i) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        return byteBuffer.getFloat(i);
    }

    /* JADX INFO: renamed from: loadFloatAt-pkUVrfw, reason: not valid java name */
    public static final float m1627loadFloatAtpkUVrfw(ByteBuffer byteBuffer, long j) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        if (j < 2147483647L) {
            return byteBuffer.getFloat((int) j);
        }
        NumbersKt.failLongToIntConversion(j, "offset");
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: loadDoubleAt-xtk156I, reason: not valid java name */
    public static final double m1626loadDoubleAtxtk156I(ByteBuffer byteBuffer, int i) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        return byteBuffer.getDouble(i);
    }

    /* JADX INFO: renamed from: loadDoubleAt-pkUVrfw, reason: not valid java name */
    public static final double m1625loadDoubleAtpkUVrfw(ByteBuffer byteBuffer, long j) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        if (j < 2147483647L) {
            return byteBuffer.getDouble((int) j);
        }
        NumbersKt.failLongToIntConversion(j, "offset");
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: storeIntAt-5Mw_xsg, reason: not valid java name */
    public static final void m1639storeIntAt5Mw_xsg(ByteBuffer byteBuffer, int i, int i2) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        byteBuffer.putInt(i, i2);
    }

    /* JADX INFO: renamed from: storeShortAt-tJtnceY, reason: not valid java name */
    public static final void m1643storeShortAttJtnceY(ByteBuffer byteBuffer, int i, short s) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        byteBuffer.putShort(i, s);
    }

    /* JADX INFO: renamed from: storeLongAt-USuK2a8, reason: not valid java name */
    public static final void m1642storeLongAtUSuK2a8(ByteBuffer byteBuffer, int i, long j) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        byteBuffer.putLong(i, j);
    }

    /* JADX INFO: renamed from: storeFloatAt-r2iD9jY, reason: not valid java name */
    public static final void m1637storeFloatAtr2iD9jY(ByteBuffer byteBuffer, int i, float f) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        byteBuffer.putFloat(i, f);
    }

    /* JADX INFO: renamed from: storeDoubleAt-Zzg3DGc, reason: not valid java name */
    public static final void m1636storeDoubleAtZzg3DGc(ByteBuffer byteBuffer, int i, double d) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        byteBuffer.putDouble(i, d);
    }

    /* JADX INFO: renamed from: storeIntAt-Ywqd6oY, reason: not valid java name */
    public static final void m1640storeIntAtYwqd6oY(ByteBuffer byteBuffer, long j, int i) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        if (j >= 2147483647L) {
            NumbersKt.failLongToIntConversion(j, "offset");
            throw new KotlinNothingValueException();
        }
        byteBuffer.putInt((int) j, i);
    }

    /* JADX INFO: renamed from: storeShortAt-zC5p9Kc, reason: not valid java name */
    public static final void m1644storeShortAtzC5p9Kc(ByteBuffer byteBuffer, long j, short s) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        if (j >= 2147483647L) {
            NumbersKt.failLongToIntConversion(j, "offset");
            throw new KotlinNothingValueException();
        }
        byteBuffer.putShort((int) j, s);
    }

    /* JADX INFO: renamed from: storeLongAt-PxUP_Lw, reason: not valid java name */
    public static final void m1641storeLongAtPxUP_Lw(ByteBuffer byteBuffer, long j, long j2) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        if (j >= 2147483647L) {
            NumbersKt.failLongToIntConversion(j, "offset");
            throw new KotlinNothingValueException();
        }
        byteBuffer.putLong((int) j, j2);
    }

    /* JADX INFO: renamed from: storeFloatAt-t3dZL90, reason: not valid java name */
    public static final void m1638storeFloatAtt3dZL90(ByteBuffer byteBuffer, long j, float f) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        if (j >= 2147483647L) {
            NumbersKt.failLongToIntConversion(j, "offset");
            throw new KotlinNothingValueException();
        }
        byteBuffer.putFloat((int) j, f);
    }

    /* JADX INFO: renamed from: storeDoubleAt-KOHjTOE, reason: not valid java name */
    public static final void m1635storeDoubleAtKOHjTOE(ByteBuffer byteBuffer, long j, double d) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        if (j >= 2147483647L) {
            NumbersKt.failLongToIntConversion(j, "offset");
            throw new KotlinNothingValueException();
        }
        byteBuffer.putDouble((int) j, d);
    }
}
