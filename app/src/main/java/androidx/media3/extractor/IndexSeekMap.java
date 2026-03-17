package androidx.media3.extractor;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.SeekMap;

/* JADX INFO: loaded from: classes6.dex */
public final class IndexSeekMap implements SeekMap {
    private final long[] ColorUtilsCompanion;
    private final long[] FlutterError;
    private final long IsEnabledMessage;
    private final boolean IsEnabledMessageCompanion;

    public IndexSeekMap(long[] jArr, long[] jArr2, long j) {
        Assertions.ColorUtilsCompanion(jArr.length == jArr2.length);
        int length = jArr2.length;
        boolean z = length > 0;
        this.IsEnabledMessageCompanion = z;
        if (!z || jArr2[0] <= 0) {
            this.FlutterError = jArr;
            this.ColorUtilsCompanion = jArr2;
        } else {
            int i = length + 1;
            long[] jArr3 = new long[i];
            this.FlutterError = jArr3;
            long[] jArr4 = new long[i];
            this.ColorUtilsCompanion = jArr4;
            System.arraycopy(jArr, 0, jArr3, 1, length);
            System.arraycopy(jArr2, 0, jArr4, 1, length);
        }
        this.IsEnabledMessage = j;
    }

    @Override // androidx.media3.extractor.SeekMap
    public final SeekMap.SeekPoints ColorUtils(long j) {
        if (!this.IsEnabledMessageCompanion) {
            return new SeekMap.SeekPoints(SeekPoint.IsEnabledMessage);
        }
        int iColorUtilsCompanion = Util.ColorUtilsCompanion(this.ColorUtilsCompanion, j, true);
        SeekPoint seekPoint = new SeekPoint(this.ColorUtilsCompanion[iColorUtilsCompanion], this.FlutterError[iColorUtilsCompanion]);
        if (seekPoint.ColorUtilsCompanion != j) {
            long[] jArr = this.ColorUtilsCompanion;
            if (iColorUtilsCompanion != jArr.length - 1) {
                int i = iColorUtilsCompanion + 1;
                return new SeekMap.SeekPoints(seekPoint, new SeekPoint(jArr[i], this.FlutterError[i]));
            }
        }
        return new SeekMap.SeekPoints(seekPoint);
    }

    @Override // androidx.media3.extractor.SeekMap
    public final boolean ColorUtilsCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    @Override // androidx.media3.extractor.SeekMap
    public final long FlutterError() {
        return this.IsEnabledMessage;
    }
}
