package androidx.media3.exoplayer.source.ads;

import androidx.media3.common.AdPlaybackState;
import androidx.media3.exoplayer.source.MediaSource;

/* JADX INFO: loaded from: classes6.dex */
public final class ServerSideAdInsertionUtil {
    private ServerSideAdInsertionUtil() {
    }

    public static long ColorUtilsCompanion(long j, int i, int i2, AdPlaybackState adPlaybackState) {
        int i3;
        int i4 = adPlaybackState.WakelockPlusApiCompanion;
        AdPlaybackState.AdGroup adGroup = i < i4 ? AdPlaybackState.FlutterError : adPlaybackState.ColorUtils[i - i4];
        long j2 = j - adGroup.Messages_gKt;
        int i5 = adPlaybackState.WakelockPlusApiCompanion;
        while (true) {
            i3 = 0;
            if (i5 >= i) {
                break;
            }
            int i6 = adPlaybackState.WakelockPlusApiCompanion;
            AdPlaybackState.AdGroup adGroup2 = i5 < i6 ? AdPlaybackState.FlutterError : adPlaybackState.ColorUtils[i5 - i6];
            while (i3 < FlutterError(adPlaybackState, i5)) {
                j2 -= adGroup2.ColorUtilsCompanion[i3];
                i3++;
            }
            j2 += adGroup2.IsEnabledMessageCompanion;
            i5++;
        }
        if (i2 < FlutterError(adPlaybackState, i)) {
            while (i3 < i2) {
                j2 -= adGroup.ColorUtilsCompanion[i3];
                i3++;
            }
        }
        return j2;
    }

    public static long ColorUtils(long j, int i, AdPlaybackState adPlaybackState) {
        if (i == -1) {
            i = adPlaybackState.ColorUtilsCompanion;
        }
        int i2 = adPlaybackState.WakelockPlusApiCompanion;
        long j2 = 0;
        while (i2 < i) {
            int i3 = adPlaybackState.WakelockPlusApiCompanion;
            AdPlaybackState.AdGroup adGroup = i2 < i3 ? AdPlaybackState.FlutterError : adPlaybackState.ColorUtils[i2 - i3];
            if (adGroup.Messages_gKt == Long.MIN_VALUE || adGroup.Messages_gKt > j - j2) {
                break;
            }
            for (int i4 = 0; i4 < FlutterError(adPlaybackState, i2); i4++) {
                j2 += adGroup.ColorUtilsCompanion[i4];
            }
            j2 -= adGroup.IsEnabledMessageCompanion;
            long j3 = j - j2;
            if (adGroup.Messages_gKt + adGroup.IsEnabledMessageCompanion > j3) {
                return Math.max(adGroup.Messages_gKt, j3);
            }
            i2++;
        }
        return j - j2;
    }

    private static int FlutterError(AdPlaybackState adPlaybackState, int i) {
        int i2 = adPlaybackState.WakelockPlusApiCompanion;
        AdPlaybackState.AdGroup adGroup = i < i2 ? AdPlaybackState.FlutterError : adPlaybackState.ColorUtils[i - i2];
        if (adGroup.FlutterError == -1) {
            return 0;
        }
        return adGroup.FlutterError;
    }

    public static long ColorUtilsCompanion(long j, MediaSource.MediaPeriodId mediaPeriodId, AdPlaybackState adPlaybackState) {
        if (mediaPeriodId.IsEnabledMessageCompanion != -1) {
            return ColorUtilsCompanion(j, mediaPeriodId.IsEnabledMessageCompanion, mediaPeriodId.FlutterError, adPlaybackState);
        }
        return ColorUtils(j, mediaPeriodId.ColorUtils, adPlaybackState);
    }

    public static long ColorUtils(long j, MediaSource.MediaPeriodId mediaPeriodId, AdPlaybackState adPlaybackState) {
        if (mediaPeriodId.IsEnabledMessageCompanion != -1) {
            int i = mediaPeriodId.IsEnabledMessageCompanion;
            int i2 = mediaPeriodId.FlutterError;
            int i3 = adPlaybackState.WakelockPlusApiCompanion;
            AdPlaybackState.AdGroup adGroup = i < i3 ? AdPlaybackState.FlutterError : adPlaybackState.ColorUtils[i - i3];
            long j2 = adGroup.Messages_gKt + j;
            int i4 = adPlaybackState.WakelockPlusApiCompanion;
            while (i4 < i) {
                int i5 = adPlaybackState.WakelockPlusApiCompanion;
                AdPlaybackState.AdGroup adGroup2 = i4 < i5 ? AdPlaybackState.FlutterError : adPlaybackState.ColorUtils[i4 - i5];
                for (int i6 = 0; i6 < FlutterError(adPlaybackState, i4); i6++) {
                    j2 += adGroup2.ColorUtilsCompanion[i6];
                }
                j2 -= adGroup2.IsEnabledMessageCompanion;
                i4++;
            }
            if (i2 < FlutterError(adPlaybackState, i)) {
                for (int i7 = 0; i7 < i2; i7++) {
                    j2 += adGroup.ColorUtilsCompanion[i7];
                }
            }
            return j2;
        }
        int i8 = mediaPeriodId.ColorUtils;
        if (i8 == -1) {
            i8 = adPlaybackState.ColorUtilsCompanion;
        }
        int i9 = adPlaybackState.WakelockPlusApiCompanion;
        long j3 = 0;
        while (i9 < i8) {
            int i10 = adPlaybackState.WakelockPlusApiCompanion;
            AdPlaybackState.AdGroup adGroup3 = i9 < i10 ? AdPlaybackState.FlutterError : adPlaybackState.ColorUtils[i9 - i10];
            if (adGroup3.Messages_gKt == Long.MIN_VALUE || adGroup3.Messages_gKt > j) {
                break;
            }
            long j4 = adGroup3.Messages_gKt;
            long j5 = j3;
            for (int i11 = 0; i11 < FlutterError(adPlaybackState, i9); i11++) {
                j5 += adGroup3.ColorUtilsCompanion[i11];
            }
            long j6 = j5 - adGroup3.IsEnabledMessageCompanion;
            if (adGroup3.Messages_gKt + adGroup3.IsEnabledMessageCompanion > j) {
                return Math.max(j4 + j3, j + j6);
            }
            i9++;
            j3 = j6;
        }
        return j + j3;
    }
}
