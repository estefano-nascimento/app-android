package androidx.media3.extractor.mp4;

import androidx.media3.common.Format;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes6.dex */
public final class Track {
    public final int ColorUtils;
    public final Format ColorUtilsCompanion;
    public final long[] FlutterError;
    public final long IsEnabledMessage;
    public final long[] IsEnabledMessageCompanion;
    public final int Messages_gKt;
    public final long ToggleMessage;
    public final int ToggleMessageCompanion;
    public final long WakelockPlusApi;
    final TrackEncryptionBox[] WakelockPlusApiCompanion;
    public final int WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Transformation {
    }

    public Track(int i, int i2, long j, long j2, long j3, Format format, int i3, TrackEncryptionBox[] trackEncryptionBoxArr, int i4, long[] jArr, long[] jArr2) {
        this.ColorUtils = i;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = i2;
        this.WakelockPlusApi = j;
        this.ToggleMessage = j2;
        this.IsEnabledMessage = j3;
        this.ColorUtilsCompanion = format;
        this.Messages_gKt = i3;
        this.WakelockPlusApiCompanion = trackEncryptionBoxArr;
        this.ToggleMessageCompanion = i4;
        this.IsEnabledMessageCompanion = jArr;
        this.FlutterError = jArr2;
    }
}
