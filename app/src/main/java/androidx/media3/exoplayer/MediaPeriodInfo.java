package androidx.media3.exoplayer;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.source.MediaSource;

/* JADX INFO: loaded from: classes6.dex */
final class MediaPeriodInfo {
    public final MediaSource.MediaPeriodId ColorUtils;
    public final long ColorUtilsCompanion;
    public final long FlutterError;
    public final boolean IsEnabledMessage;
    public final boolean IsEnabledMessageCompanion;
    public final long Messages_gKt;
    public final boolean ToggleMessageCompanion;
    public final boolean WakelockPlusApi;
    public final long WakelockPlusApiCompanion;

    MediaPeriodInfo(MediaSource.MediaPeriodId mediaPeriodId, long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5 = true;
        Assertions.ColorUtilsCompanion(!z4 || z2);
        Assertions.ColorUtilsCompanion(!z3 || z2);
        if (z && (z2 || z3 || z4)) {
            z5 = false;
        }
        Assertions.ColorUtilsCompanion(z5);
        this.ColorUtils = mediaPeriodId;
        this.WakelockPlusApiCompanion = j;
        this.Messages_gKt = j2;
        this.FlutterError = j3;
        this.ColorUtilsCompanion = j4;
        this.IsEnabledMessageCompanion = z;
        this.ToggleMessageCompanion = z2;
        this.WakelockPlusApi = z3;
        this.IsEnabledMessage = z4;
    }

    public final MediaPeriodInfo IsEnabledMessageCompanion(long j) {
        return j == this.WakelockPlusApiCompanion ? this : new MediaPeriodInfo(this.ColorUtils, j, this.Messages_gKt, this.FlutterError, this.ColorUtilsCompanion, this.IsEnabledMessageCompanion, this.ToggleMessageCompanion, this.WakelockPlusApi, this.IsEnabledMessage);
    }

    public final MediaPeriodInfo IsEnabledMessage(long j) {
        return j == this.Messages_gKt ? this : new MediaPeriodInfo(this.ColorUtils, this.WakelockPlusApiCompanion, j, this.FlutterError, this.ColorUtilsCompanion, this.IsEnabledMessageCompanion, this.ToggleMessageCompanion, this.WakelockPlusApi, this.IsEnabledMessage);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        MediaPeriodInfo mediaPeriodInfo = (MediaPeriodInfo) obj;
        return this.WakelockPlusApiCompanion == mediaPeriodInfo.WakelockPlusApiCompanion && this.Messages_gKt == mediaPeriodInfo.Messages_gKt && this.FlutterError == mediaPeriodInfo.FlutterError && this.ColorUtilsCompanion == mediaPeriodInfo.ColorUtilsCompanion && this.IsEnabledMessageCompanion == mediaPeriodInfo.IsEnabledMessageCompanion && this.ToggleMessageCompanion == mediaPeriodInfo.ToggleMessageCompanion && this.WakelockPlusApi == mediaPeriodInfo.WakelockPlusApi && this.IsEnabledMessage == mediaPeriodInfo.IsEnabledMessage && Util.IsEnabledMessageCompanion(this.ColorUtils, mediaPeriodInfo.ColorUtils);
    }

    public final int hashCode() {
        return ((((((((((((((((this.ColorUtils.hashCode() + 527) * 31) + ((int) this.WakelockPlusApiCompanion)) * 31) + ((int) this.Messages_gKt)) * 31) + ((int) this.FlutterError)) * 31) + ((int) this.ColorUtilsCompanion)) * 31) + (this.IsEnabledMessageCompanion ? 1 : 0)) * 31) + (this.ToggleMessageCompanion ? 1 : 0)) * 31) + (this.WakelockPlusApi ? 1 : 0)) * 31) + (this.IsEnabledMessage ? 1 : 0);
    }
}
