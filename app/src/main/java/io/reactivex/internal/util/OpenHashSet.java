package io.reactivex.internal.util;

/* JADX INFO: loaded from: classes5.dex */
public final class OpenHashSet<T> {
    public final float ColorUtils;
    public int ColorUtilsCompanion;
    public int FlutterError;
    public int IsEnabledMessage;
    public T[] IsEnabledMessageCompanion;

    public static int ColorUtils(int i) {
        int i2 = i * (-1640531527);
        return i2 ^ (i2 >>> 16);
    }

    public OpenHashSet() {
        this((byte) 0);
    }

    private OpenHashSet(byte b) {
        this.ColorUtils = 0.75f;
        int iIsEnabledMessageCompanion = Pow2.IsEnabledMessageCompanion(16);
        this.IsEnabledMessage = iIsEnabledMessageCompanion - 1;
        this.ColorUtilsCompanion = (int) (iIsEnabledMessageCompanion * 0.75f);
        this.IsEnabledMessageCompanion = (T[]) new Object[iIsEnabledMessageCompanion];
    }

    public final boolean ColorUtilsCompanion(int i, T[] tArr, int i2) {
        int i3;
        T t;
        this.FlutterError--;
        while (true) {
            int i4 = i + 1;
            while (true) {
                i3 = i4 & i2;
                t = tArr[i3];
                if (t == null) {
                    tArr[i] = null;
                    return true;
                }
                int iHashCode = t.hashCode() * (-1640531527);
                int i5 = (iHashCode ^ (iHashCode >>> 16)) & i2;
                if (i <= i3) {
                    if (i >= i5 || i5 > i3) {
                        break;
                    }
                    i4 = i3 + 1;
                } else if (i < i5 || i5 <= i3) {
                    i4 = i3 + 1;
                }
            }
            tArr[i] = t;
            i = i3;
        }
    }
}
