package androidx.media3.common.util;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes6.dex */
public final class LongArrayQueue {
    public int ColorUtils;
    public int ColorUtilsCompanion;
    public long[] FlutterError;
    public int IsEnabledMessage;
    private int IsEnabledMessageCompanion;

    public LongArrayQueue() {
        this((byte) 0);
    }

    private LongArrayQueue(byte b) {
        Assertions.ColorUtilsCompanion(true);
        int iHighestOneBit = Integer.bitCount(16) != 1 ? Integer.highestOneBit(15) << 1 : 16;
        this.IsEnabledMessage = 0;
        this.ColorUtils = -1;
        this.ColorUtilsCompanion = 0;
        this.FlutterError = new long[iHighestOneBit];
        this.IsEnabledMessageCompanion = iHighestOneBit - 1;
    }

    public final long IsEnabledMessage() {
        int i = this.ColorUtilsCompanion;
        if (i == 0) {
            throw new NoSuchElementException();
        }
        long[] jArr = this.FlutterError;
        int i2 = this.IsEnabledMessage;
        long j = jArr[i2];
        this.IsEnabledMessage = this.IsEnabledMessageCompanion & (i2 + 1);
        this.ColorUtilsCompanion = i - 1;
        return j;
    }
}
