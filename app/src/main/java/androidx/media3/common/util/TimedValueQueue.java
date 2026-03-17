package androidx.media3.common.util;

import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public final class TimedValueQueue<V> {
    public int ColorUtils;
    public int FlutterError;
    public V[] IsEnabledMessage;
    private long[] IsEnabledMessageCompanion;

    public TimedValueQueue() {
        this((byte) 0);
    }

    private TimedValueQueue(byte b) {
        this.IsEnabledMessageCompanion = new long[10];
        this.IsEnabledMessage = (V[]) new Object[10];
    }

    public final void IsEnabledMessage(long j, V v) {
        synchronized (this) {
            if (this.FlutterError > 0) {
                int i = this.ColorUtils;
                if (j <= this.IsEnabledMessageCompanion[((i + r0) - 1) % this.IsEnabledMessage.length]) {
                    synchronized (this) {
                        this.ColorUtils = 0;
                        this.FlutterError = 0;
                        Arrays.fill(this.IsEnabledMessage, (Object) null);
                    }
                }
            }
            int length = this.IsEnabledMessage.length;
            if (this.FlutterError >= length) {
                int i2 = length * 2;
                long[] jArr = new long[i2];
                V[] vArr = (V[]) new Object[i2];
                int i3 = this.ColorUtils;
                int i4 = length - i3;
                System.arraycopy(this.IsEnabledMessageCompanion, i3, jArr, 0, i4);
                System.arraycopy(this.IsEnabledMessage, this.ColorUtils, vArr, 0, i4);
                int i5 = this.ColorUtils;
                if (i5 > 0) {
                    System.arraycopy(this.IsEnabledMessageCompanion, 0, jArr, i4, i5);
                    System.arraycopy(this.IsEnabledMessage, 0, vArr, i4, this.ColorUtils);
                }
                this.IsEnabledMessageCompanion = jArr;
                this.IsEnabledMessage = vArr;
                this.ColorUtils = 0;
            }
            int i6 = this.ColorUtils;
            int i7 = this.FlutterError;
            V[] vArr2 = this.IsEnabledMessage;
            int length2 = (i6 + i7) % vArr2.length;
            this.IsEnabledMessageCompanion[length2] = j;
            vArr2[length2] = v;
            this.FlutterError = i7 + 1;
        }
    }

    public final int ColorUtilsCompanion() {
        int i;
        synchronized (this) {
            i = this.FlutterError;
        }
        return i;
    }

    public final V IsEnabledMessageCompanion() {
        V vColorUtils;
        synchronized (this) {
            vColorUtils = this.FlutterError == 0 ? null : ColorUtils();
        }
        return vColorUtils;
    }

    public final V ColorUtils(long j) {
        V vColorUtilsCompanion;
        synchronized (this) {
            vColorUtilsCompanion = ColorUtilsCompanion(j, true);
        }
        return vColorUtilsCompanion;
    }

    public final V IsEnabledMessageCompanion(long j) {
        V vColorUtilsCompanion;
        synchronized (this) {
            vColorUtilsCompanion = ColorUtilsCompanion(j, false);
        }
        return vColorUtilsCompanion;
    }

    private V ColorUtilsCompanion(long j, boolean z) {
        V vColorUtils = null;
        long j2 = Long.MAX_VALUE;
        while (this.FlutterError > 0) {
            long j3 = j - this.IsEnabledMessageCompanion[this.ColorUtils];
            if (j3 < 0 && (z || (-j3) >= j2)) {
                break;
            }
            vColorUtils = ColorUtils();
            j2 = j3;
        }
        return vColorUtils;
    }

    private V ColorUtils() {
        Assertions.FlutterError(this.FlutterError > 0);
        V[] vArr = this.IsEnabledMessage;
        int i = this.ColorUtils;
        V v = vArr[i];
        vArr[i] = null;
        this.ColorUtils = (i + 1) % vArr.length;
        this.FlutterError--;
        return v;
    }
}
