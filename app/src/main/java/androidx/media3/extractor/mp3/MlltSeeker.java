package androidx.media3.extractor.mp3;

import android.util.Pair;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.SeekPoint;
import androidx.media3.extractor.metadata.id3.MlltFrame;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: loaded from: classes6.dex */
final class MlltSeeker implements Seeker {
    private final long ColorUtils;
    private final long[] FlutterError;
    private final long[] IsEnabledMessageCompanion;

    @Override // androidx.media3.extractor.mp3.Seeker
    public final long ColorUtils() {
        return -1L;
    }

    @Override // androidx.media3.extractor.SeekMap
    public final boolean ColorUtilsCompanion() {
        return true;
    }

    @Override // androidx.media3.extractor.mp3.Seeker
    public final int IsEnabledMessage() {
        return C.RATE_UNSET_INT;
    }

    public static MlltSeeker ColorUtilsCompanion(long j, MlltFrame mlltFrame, long j2) {
        int length = mlltFrame.bytesDeviations.length;
        int i = length + 1;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        jArr[0] = j;
        long j3 = 0;
        jArr2[0] = 0;
        for (int i2 = 1; i2 <= length; i2++) {
            int i3 = i2 - 1;
            j += (long) (mlltFrame.bytesBetweenReference + mlltFrame.bytesDeviations[i3]);
            j3 += (long) (mlltFrame.millisecondsBetweenReference + mlltFrame.millisecondsDeviations[i3]);
            jArr[i2] = j;
            jArr2[i2] = j3;
        }
        return new MlltSeeker(jArr, jArr2, j2);
    }

    private MlltSeeker(long[] jArr, long[] jArr2, long j) {
        this.IsEnabledMessageCompanion = jArr;
        this.FlutterError = jArr2;
        this.ColorUtils = j == C.TIME_UNSET ? Util.ColorUtilsCompanion(jArr2[jArr2.length - 1]) : j;
    }

    @Override // androidx.media3.extractor.SeekMap
    public final SeekMap.SeekPoints ColorUtils(long j) {
        Pair<Long, Long> pairColorUtils = ColorUtils(Util.ColorUtils(Util.IsEnabledMessage(j, 0L, this.ColorUtils)), this.FlutterError, this.IsEnabledMessageCompanion);
        return new SeekMap.SeekPoints(new SeekPoint(Util.ColorUtilsCompanion(((Long) pairColorUtils.first).longValue()), ((Long) pairColorUtils.second).longValue()));
    }

    @Override // androidx.media3.extractor.mp3.Seeker
    public final long FlutterError(long j) {
        return Util.ColorUtilsCompanion(((Long) ColorUtils(j, this.IsEnabledMessageCompanion, this.FlutterError).second).longValue());
    }

    private static Pair<Long, Long> ColorUtils(long j, long[] jArr, long[] jArr2) {
        int iColorUtilsCompanion = Util.ColorUtilsCompanion(jArr, j, true);
        long j2 = jArr[iColorUtilsCompanion];
        long j3 = jArr2[iColorUtilsCompanion];
        int i = iColorUtilsCompanion + 1;
        if (i == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((jArr[i] == j2 ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : (j - j2) / (r6 - j2)) * (jArr2[i] - j3))) + j3));
    }

    @Override // androidx.media3.extractor.SeekMap
    public final long FlutterError() {
        return this.ColorUtils;
    }
}
