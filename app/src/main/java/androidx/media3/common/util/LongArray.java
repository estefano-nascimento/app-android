package androidx.media3.common.util;

import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public final class LongArray {
    public int ColorUtils;
    private long[] IsEnabledMessageCompanion;

    public LongArray() {
        this((byte) 0);
    }

    private LongArray(byte b) {
        this.IsEnabledMessageCompanion = new long[32];
    }

    public final void ColorUtilsCompanion(long j) {
        int i = this.ColorUtils;
        long[] jArr = this.IsEnabledMessageCompanion;
        if (i == jArr.length) {
            this.IsEnabledMessageCompanion = Arrays.copyOf(jArr, i * 2);
        }
        long[] jArr2 = this.IsEnabledMessageCompanion;
        int i2 = this.ColorUtils;
        this.ColorUtils = i2 + 1;
        jArr2[i2] = j;
    }

    public final long ColorUtils(int i) {
        if (i < 0 || i >= this.ColorUtils) {
            StringBuilder sb = new StringBuilder("Invalid index ");
            sb.append(i);
            sb.append(", size is ");
            sb.append(this.ColorUtils);
            throw new IndexOutOfBoundsException(sb.toString());
        }
        return this.IsEnabledMessageCompanion[i];
    }
}
