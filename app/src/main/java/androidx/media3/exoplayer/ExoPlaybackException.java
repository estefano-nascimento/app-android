package androidx.media3.exoplayer;

import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.media3.common.Format;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.source.MediaSource;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes6.dex */
public final class ExoPlaybackException extends PlaybackException {
    public final MediaSource.MediaPeriodId ColorUtilsCompanion;
    final boolean IsEnabledMessage;
    public final String Messages_gKt;
    public final int ToggleMessage;
    public final int ToggleMessageCompanion;
    public final int WakelockPlusApi;
    public final Format WakelockPlusApiCompanion;
    private static final String CoroutineDebuggingKt = Util.WakelockPlusApi(1001);
    private static final String WakelockPlusApiCompanioncodec2 = Util.WakelockPlusApi(1002);
    private static final String WakelockPlusApiCompanionExternalSyntheticLambda0 = Util.WakelockPlusApi(1003);
    private static final String WakelockPlusApiCompanionExternalSyntheticLambda1 = Util.WakelockPlusApi(1004);
    private static final String WakelockPlusApiCodec = Util.WakelockPlusApi(1005);
    private static final String ArtificialStackFrames = Util.WakelockPlusApi(1006);

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Type {
    }

    public static ExoPlaybackException IsEnabledMessageCompanion(IOException iOException, int i) {
        return new ExoPlaybackException(0, iOException, i);
    }

    public static ExoPlaybackException IsEnabledMessage(Throwable th, String str, int i, Format format, int i2, boolean z, int i3) {
        if (format == null) {
            i2 = 4;
        }
        return new ExoPlaybackException(1, th, i3, str, i, format, i2, z);
    }

    public static ExoPlaybackException ColorUtilsCompanion(RuntimeException runtimeException, int i) {
        return new ExoPlaybackException(2, runtimeException, i);
    }

    private ExoPlaybackException(int i, Throwable th, int i2) {
        this(i, th, i2, null, -1, null, 4, false);
    }

    private ExoPlaybackException(int i, Throwable th, int i2, String str, int i3, Format format, int i4, boolean z) {
        String string;
        if (i == 0) {
            string = "Source error";
        } else if (i != 1) {
            string = i != 3 ? "Unexpected runtime error" : "Remote error";
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(" error, index=");
            sb.append(i3);
            sb.append(", format=");
            sb.append(format);
            sb.append(", format_supported=");
            sb.append(Util.IsEnabledMessageCompanion(i4));
            string = sb.toString();
        }
        if (!TextUtils.isEmpty(null)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(string);
            sb2.append(": ");
            sb2.append((String) null);
            string = sb2.toString();
        }
        this(string, th, i2, i, str, i3, format, i4, null, SystemClock.elapsedRealtime(), z);
    }

    private ExoPlaybackException(String str, Throwable th, int i, int i2, String str2, int i3, Format format, int i4, MediaSource.MediaPeriodId mediaPeriodId, long j, boolean z) {
        super(str, th, i, Bundle.EMPTY, j);
        Assertions.ColorUtilsCompanion(!z || i2 == 1);
        Assertions.ColorUtilsCompanion(th != null || i2 == 3);
        this.ToggleMessage = i2;
        this.Messages_gKt = str2;
        this.ToggleMessageCompanion = i3;
        this.WakelockPlusApiCompanion = format;
        this.WakelockPlusApi = i4;
        this.ColorUtilsCompanion = mediaPeriodId;
        this.IsEnabledMessage = z;
    }

    final ExoPlaybackException IsEnabledMessageCompanion(MediaSource.MediaPeriodId mediaPeriodId) {
        return new ExoPlaybackException((String) Util.ColorUtilsCompanion(getMessage()), getCause(), this.IsEnabledMessageCompanion, this.ToggleMessage, this.Messages_gKt, this.ToggleMessageCompanion, this.WakelockPlusApiCompanion, this.WakelockPlusApi, mediaPeriodId, this.FlutterError, this.IsEnabledMessage);
    }
}
