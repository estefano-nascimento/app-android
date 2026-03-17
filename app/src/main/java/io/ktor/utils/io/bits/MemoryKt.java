package io.ktor.utils.io.bits;

import com.google.firebase.analytics.FirebaseAnalytics;
import io.ktor.utils.io.core.internal.NumbersKt;
import java.nio.ByteBuffer;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a,\u0010\t\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a,\u0010\t\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0003ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u001f\u0010\u0011\u001a\u00020\u000e*\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0086\nø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001f\u0010\u0011\u001a\u00020\u000e*\u00020\u00002\u0006\u0010\r\u001a\u00020\nH\u0086\nø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a'\u0010\u0017\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u000eH\u0086\nø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a'\u0010\u0017\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u000eH\u0086\nø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a'\u0010\u001c\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u001aH\u0086\bø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u0016\u001a'\u0010\u001c\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u001aH\u0086\bø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u0019\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lio/ktor/utils/io/bits/Memory;", "", FirebaseAnalytics.Param.DESTINATION, "", "offset", "length", "", "copyTo-ylBjBJw", "(Ljava/nio/ByteBuffer;[BII)V", "copyTo", "", "copyTo-f8252NU", "(Ljava/nio/ByteBuffer;[BJI)V", FirebaseAnalytics.Param.INDEX, "", "get-xtk156I", "(Ljava/nio/ByteBuffer;I)B", "get", "get-pkUVrfw", "(Ljava/nio/ByteBuffer;J)B", "value", "set-bxgQ-Fg", "(Ljava/nio/ByteBuffer;IB)V", "set", "set-sgt2R-Q", "(Ljava/nio/ByteBuffer;JB)V", "Lkotlin/UByte;", "storeAt-Fn34HUQ", "storeAt", "storeAt-SVZKsBI"}, k = 2, mv = {1, 4, 1})
public final class MemoryKt {
    /* JADX INFO: renamed from: copyTo-ylBjBJw, reason: not valid java name */
    public static final void m1618copyToylBjBJw(ByteBuffer byteBuffer, byte[] bArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(bArr, "");
        MemoryJvmKt.m1610copyToFs5fovk(byteBuffer, bArr, i, i2, 0);
    }

    /* JADX INFO: renamed from: copyTo-f8252NU, reason: not valid java name */
    public static final void m1617copyTof8252NU(ByteBuffer byteBuffer, byte[] bArr, long j, int i) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(bArr, "");
        MemoryJvmKt.m1612copyToodTdu9Q(byteBuffer, bArr, j, i, 0);
    }

    /* JADX INFO: renamed from: get-xtk156I, reason: not valid java name */
    public static final byte m1620getxtk156I(ByteBuffer byteBuffer, int i) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        return byteBuffer.get(i);
    }

    /* JADX INFO: renamed from: get-pkUVrfw, reason: not valid java name */
    public static final byte m1619getpkUVrfw(ByteBuffer byteBuffer, long j) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        if (j < 2147483647L) {
            return byteBuffer.get((int) j);
        }
        NumbersKt.failLongToIntConversion(j, FirebaseAnalytics.Param.INDEX);
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: set-sgt2R-Q, reason: not valid java name */
    public static final void m1622setsgt2RQ(ByteBuffer byteBuffer, long j, byte b) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        if (j < 2147483647L) {
            byteBuffer.put((int) j, b);
        } else {
            NumbersKt.failLongToIntConversion(j, FirebaseAnalytics.Param.INDEX);
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: set-bxgQ-Fg, reason: not valid java name */
    public static final void m1621setbxgQFg(ByteBuffer byteBuffer, int i, byte b) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        byteBuffer.put(i, b);
    }

    /* JADX INFO: renamed from: storeAt-SVZKsBI, reason: not valid java name */
    public static final void m1624storeAtSVZKsBI(ByteBuffer byteBuffer, long j, byte b) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        if (j < 2147483647L) {
            byteBuffer.put((int) j, b);
        } else {
            NumbersKt.failLongToIntConversion(j, FirebaseAnalytics.Param.INDEX);
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: storeAt-Fn34HUQ, reason: not valid java name */
    public static final void m1623storeAtFn34HUQ(ByteBuffer byteBuffer, int i, byte b) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        byteBuffer.put(i, b);
    }
}
