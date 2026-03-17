package androidx.compose.runtime.internal;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\r\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001c\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0013"}, d2 = {"Landroidx/compose/runtime/internal/ThreadMap;", "", "", "p0", "", "p1", "", "p2", "<init>", "(I[J[Ljava/lang/Object;)V", "", "IsEnabledMessage", "(J)I", "FlutterError", "(JLjava/lang/Object;)Landroidx/compose/runtime/internal/ThreadMap;", "ColorUtils", "[J", "ColorUtilsCompanion", "I", "[Ljava/lang/Object;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ThreadMap {
    private final long[] ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final int FlutterError;
    public final Object[] IsEnabledMessage;

    public ThreadMap(int i, long[] jArr, Object[] objArr) {
        this.FlutterError = i;
        this.ColorUtils = jArr;
        this.IsEnabledMessage = objArr;
    }

    public final int IsEnabledMessage(long p0) {
        int i = this.FlutterError - 1;
        if (i == -1) {
            return -1;
        }
        int i2 = 0;
        if (i == 0) {
            long j = this.ColorUtils[0];
            if (j == p0) {
                return 0;
            }
            return j > p0 ? -2 : -1;
        }
        while (i2 <= i) {
            int i3 = (i2 + i) >>> 1;
            long j2 = this.ColorUtils[i3] - p0;
            if (j2 < 0) {
                i2 = i3 + 1;
            } else {
                if (j2 <= 0) {
                    return i3;
                }
                i = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    public final ThreadMap FlutterError(long p0, Object p1) {
        int i = this.FlutterError;
        int i2 = 0;
        int i3 = 0;
        for (Object obj : this.IsEnabledMessage) {
            if (obj != null) {
                i3++;
            }
        }
        int i4 = i3 + 1;
        long[] jArr = new long[i4];
        Object[] objArr = new Object[i4];
        if (i4 > 1) {
            int i5 = 0;
            while (true) {
                if (i2 >= i4 || i5 >= i) {
                    break;
                }
                long j = this.ColorUtils[i5];
                Object obj2 = this.IsEnabledMessage[i5];
                if (j > p0) {
                    jArr[i2] = p0;
                    objArr[i2] = p1;
                    i2++;
                    break;
                }
                if (obj2 != null) {
                    jArr[i2] = j;
                    objArr[i2] = obj2;
                    i2++;
                }
                i5++;
            }
            if (i5 == i) {
                jArr[i3] = p0;
                objArr[i3] = p1;
            } else {
                while (i2 < i4) {
                    long j2 = this.ColorUtils[i5];
                    Object obj3 = this.IsEnabledMessage[i5];
                    if (obj3 != null) {
                        jArr[i2] = j2;
                        objArr[i2] = obj3;
                        i2++;
                    }
                    i5++;
                }
            }
        } else {
            jArr[0] = p0;
            objArr[0] = p1;
        }
        return new ThreadMap(i4, jArr, objArr);
    }
}
