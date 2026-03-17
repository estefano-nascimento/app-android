package androidx.media3.extractor;

import androidx.media3.common.util.Util;
import androidx.media3.extractor.SeekMap;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public final class ChunkIndex implements SeekMap {
    public final int ColorUtils;
    public final int[] ColorUtilsCompanion;
    public final long[] FlutterError;
    public final long[] IsEnabledMessage;
    public final long[] IsEnabledMessageCompanion;
    private final long ToggleMessageCompanion;

    @Override // androidx.media3.extractor.SeekMap
    public final boolean ColorUtilsCompanion() {
        return true;
    }

    public ChunkIndex(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.ColorUtilsCompanion = iArr;
        this.IsEnabledMessage = jArr;
        this.FlutterError = jArr2;
        this.IsEnabledMessageCompanion = jArr3;
        int length = iArr.length;
        this.ColorUtils = length;
        if (length <= 0) {
            this.ToggleMessageCompanion = 0L;
        } else {
            int i = length - 1;
            this.ToggleMessageCompanion = jArr2[i] + jArr3[i];
        }
    }

    @Override // androidx.media3.extractor.SeekMap
    public final SeekMap.SeekPoints ColorUtils(long j) {
        int iColorUtilsCompanion = Util.ColorUtilsCompanion(this.IsEnabledMessageCompanion, j, true);
        SeekPoint seekPoint = new SeekPoint(this.IsEnabledMessageCompanion[iColorUtilsCompanion], this.IsEnabledMessage[iColorUtilsCompanion]);
        if (seekPoint.ColorUtilsCompanion >= j || iColorUtilsCompanion == this.ColorUtils - 1) {
            return new SeekMap.SeekPoints(seekPoint);
        }
        int i = iColorUtilsCompanion + 1;
        return new SeekMap.SeekPoints(seekPoint, new SeekPoint(this.IsEnabledMessageCompanion[i], this.IsEnabledMessage[i]));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChunkIndex(length=");
        sb.append(this.ColorUtils);
        sb.append(", sizes=");
        sb.append(Arrays.toString(this.ColorUtilsCompanion));
        sb.append(", offsets=");
        sb.append(Arrays.toString(this.IsEnabledMessage));
        sb.append(", timeUs=");
        sb.append(Arrays.toString(this.IsEnabledMessageCompanion));
        sb.append(", durationsUs=");
        sb.append(Arrays.toString(this.FlutterError));
        sb.append(")");
        return sb.toString();
    }

    @Override // androidx.media3.extractor.SeekMap
    public final long FlutterError() {
        return this.ToggleMessageCompanion;
    }
}
