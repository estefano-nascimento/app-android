package androidx.collection.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0016\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0000\u001a'\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a'\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0005\u0010\t\u001a#\u0010\f\u001a\u00020\u000b2\b\u0010\u0001\u001a\u0004\u0018\u00010\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u0017\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u000e\u001a\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\f\u0010\u000e\"\u0014\u0010\u0011\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\"\u0014\u0010\f\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012\"\u001c\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00138\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014"}, d2 = {"", "p0", "", "p1", "p2", "IsEnabledMessageCompanion", "([III)I", "", "", "([JIJ)I", "", "", "ColorUtils", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "(I)I", "FlutterError", "[I", "IsEnabledMessage", "[J", "", "[Ljava/lang/Object;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ContainerHelpersKt {
    public static final int[] FlutterError = new int[0];
    public static final long[] IsEnabledMessage = new long[0];
    public static final Object[] IsEnabledMessageCompanion = new Object[0];

    public static final int IsEnabledMessageCompanion(int i) {
        int i2 = i * 4;
        int i3 = 4;
        while (true) {
            if (i3 >= 32) {
                break;
            }
            int i4 = (1 << i3) - 12;
            if (i2 <= i4) {
                i2 = i4;
                break;
            }
            i3++;
        }
        return i2 / 4;
    }

    public static final int ColorUtils(int i) {
        int i2 = i * 8;
        int i3 = 4;
        while (true) {
            if (i3 >= 32) {
                break;
            }
            int i4 = (1 << i3) - 12;
            if (i2 <= i4) {
                i2 = i4;
                break;
            }
            i3++;
        }
        return i2 / 8;
    }

    public static final boolean ColorUtils(Object obj, Object obj2) {
        return Intrinsics.areEqual(obj, obj2);
    }

    public static final int IsEnabledMessageCompanion(int[] iArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(iArr, "");
        int i3 = i - 1;
        int i4 = 0;
        while (i4 <= i3) {
            int i5 = (i4 + i3) >>> 1;
            int i6 = iArr[i5];
            if (i6 < i2) {
                i4 = i5 + 1;
            } else {
                if (i6 <= i2) {
                    return i5;
                }
                i3 = i5 - 1;
            }
        }
        return ~i4;
    }

    public static final int IsEnabledMessageCompanion(long[] jArr, int i, long j) {
        Intrinsics.checkNotNullParameter(jArr, "");
        int i2 = i - 1;
        int i3 = 0;
        while (i3 <= i2) {
            int i4 = (i3 + i2) >>> 1;
            long j2 = jArr[i4];
            if (j2 < j) {
                i3 = i4 + 1;
            } else {
                if (j2 <= j) {
                    return i4;
                }
                i2 = i4 - 1;
            }
        }
        return ~i3;
    }
}
