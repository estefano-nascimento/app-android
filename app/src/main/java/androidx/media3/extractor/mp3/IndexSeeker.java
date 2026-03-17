package androidx.media3.extractor.mp3;

import androidx.media3.common.util.LongArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.SeekPoint;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.math.RoundingMode;

/* JADX INFO: loaded from: classes6.dex */
final class IndexSeeker implements Seeker {
    private final int ColorUtils;
    final LongArray ColorUtilsCompanion;
    private final long FlutterError;
    long IsEnabledMessage;
    final LongArray IsEnabledMessageCompanion;

    @Override // androidx.media3.extractor.SeekMap
    public final boolean ColorUtilsCompanion() {
        return true;
    }

    public IndexSeeker(long j, long j2, long j3) {
        this.IsEnabledMessage = j;
        this.FlutterError = j3;
        LongArray longArray = new LongArray();
        this.ColorUtilsCompanion = longArray;
        LongArray longArray2 = new LongArray();
        this.IsEnabledMessageCompanion = longArray2;
        longArray.ColorUtilsCompanion(0L);
        longArray2.ColorUtilsCompanion(j2);
        int i = C.RATE_UNSET_INT;
        if (j == C.TIME_UNSET) {
            this.ColorUtils = C.RATE_UNSET_INT;
            return;
        }
        long jFlutterError = Util.FlutterError(j2 - j3, 8L, j, RoundingMode.HALF_UP);
        if (jFlutterError > 0 && jFlutterError <= 2147483647L) {
            i = (int) jFlutterError;
        }
        this.ColorUtils = i;
    }

    @Override // androidx.media3.extractor.mp3.Seeker
    public final long FlutterError(long j) {
        return this.ColorUtilsCompanion.ColorUtils(Util.IsEnabledMessage(this.IsEnabledMessageCompanion, j));
    }

    @Override // androidx.media3.extractor.SeekMap
    public final SeekMap.SeekPoints ColorUtils(long j) {
        int iIsEnabledMessage = Util.IsEnabledMessage(this.ColorUtilsCompanion, j);
        SeekPoint seekPoint = new SeekPoint(this.ColorUtilsCompanion.ColorUtils(iIsEnabledMessage), this.IsEnabledMessageCompanion.ColorUtils(iIsEnabledMessage));
        if (seekPoint.ColorUtilsCompanion == j || iIsEnabledMessage == this.ColorUtilsCompanion.ColorUtils - 1) {
            return new SeekMap.SeekPoints(seekPoint);
        }
        int i = iIsEnabledMessage + 1;
        return new SeekMap.SeekPoints(seekPoint, new SeekPoint(this.ColorUtilsCompanion.ColorUtils(i), this.IsEnabledMessageCompanion.ColorUtils(i)));
    }

    public final boolean ColorUtilsCompanion(long j) {
        LongArray longArray = this.ColorUtilsCompanion;
        return j - longArray.ColorUtils(longArray.ColorUtils - 1) < 100000;
    }

    @Override // androidx.media3.extractor.SeekMap
    public final long FlutterError() {
        return this.IsEnabledMessage;
    }

    @Override // androidx.media3.extractor.mp3.Seeker
    public final long ColorUtils() {
        return this.FlutterError;
    }

    @Override // androidx.media3.extractor.mp3.Seeker
    public final int IsEnabledMessage() {
        return this.ColorUtils;
    }
}
