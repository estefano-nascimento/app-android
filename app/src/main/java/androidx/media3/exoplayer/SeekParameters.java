package androidx.media3.exoplayer;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;

/* JADX INFO: loaded from: classes6.dex */
public final class SeekParameters {
    public static final SeekParameters ColorUtils;
    public static final SeekParameters ColorUtilsCompanion;
    public static final SeekParameters FlutterError;
    public static final SeekParameters IsEnabledMessage;
    public static final SeekParameters IsEnabledMessageCompanion;
    public final long Messages_gKt;
    public final long ToggleMessage;

    static {
        SeekParameters seekParameters = new SeekParameters(0L, 0L);
        IsEnabledMessage = seekParameters;
        IsEnabledMessageCompanion = new SeekParameters(Long.MAX_VALUE, Long.MAX_VALUE);
        ColorUtils = new SeekParameters(Long.MAX_VALUE, 0L);
        ColorUtilsCompanion = new SeekParameters(0L, Long.MAX_VALUE);
        FlutterError = seekParameters;
    }

    public SeekParameters(long j, long j2) {
        Assertions.ColorUtilsCompanion(j >= 0);
        Assertions.ColorUtilsCompanion(j2 >= 0);
        this.ToggleMessage = j;
        this.Messages_gKt = j2;
    }

    public final long ColorUtilsCompanion(long j, long j2, long j3) {
        long j4 = this.ToggleMessage;
        if (j4 == 0 && this.Messages_gKt == 0) {
            return j;
        }
        long jFlutterError = Util.FlutterError(j, j4);
        long jIsEnabledMessageCompanion = Util.IsEnabledMessageCompanion(j, this.Messages_gKt);
        boolean z = false;
        boolean z2 = jFlutterError <= j2 && j2 <= jIsEnabledMessageCompanion;
        if (jFlutterError <= j3 && j3 <= jIsEnabledMessageCompanion) {
            z = true;
        }
        return (z2 && z) ? Math.abs(j2 - j) <= Math.abs(j3 - j) ? j2 : j3 : z2 ? j2 : z ? j3 : jFlutterError;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SeekParameters seekParameters = (SeekParameters) obj;
        return this.ToggleMessage == seekParameters.ToggleMessage && this.Messages_gKt == seekParameters.Messages_gKt;
    }

    public final int hashCode() {
        return (((int) this.ToggleMessage) * 31) + ((int) this.Messages_gKt);
    }
}
