package androidx.media3.exoplayer;

import android.os.SystemClock;
import androidx.media3.common.MediaItem;
import androidx.media3.common.util.Util;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.primitives.Longs;

/* JADX INFO: loaded from: classes6.dex */
public final class DefaultLivePlaybackSpeedControl implements LivePlaybackSpeedControl {
    private final long ArtificialStackFrames;
    private float ColorUtils;
    private final float ColorUtilsCompanion;
    private long CoroutineDebuggingKt;
    private long FlutterError;
    private long ICustomTabsCallback;
    private long IsEnabledMessage;
    private final float IsEnabledMessageCompanion;
    private final long Messages_gKt;
    private long ToggleMessage;
    private float ToggleMessageCompanion;
    private long WakelockPlusApi;
    private float WakelockPlusApiCodec;
    private long WakelockPlusApiCompanion;
    private final float WakelockPlusApiCompanionExternalSyntheticLambda0;
    private long WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final float WakelockPlusApiCompanioncodec2;
    private final long _BOUNDARY;
    private long _CREATION;

    /* synthetic */ DefaultLivePlaybackSpeedControl(float f, float f2, long j, float f3, long j2, long j3, float f4, byte b) {
        this(f, f2, j, f3, j2, j3, f4);
    }

    public static final class Builder {
        public float ColorUtils = 0.97f;
        public float IsEnabledMessage = 1.03f;
        public long FlutterError = 1000;
        public float WakelockPlusApiCompanion = 1.0E-7f;
        public long ColorUtilsCompanion = Util.ColorUtilsCompanion(20L);
        public long ToggleMessage = Util.ColorUtilsCompanion(500L);
        public float IsEnabledMessageCompanion = 0.999f;

        public final DefaultLivePlaybackSpeedControl FlutterError() {
            return new DefaultLivePlaybackSpeedControl(this.ColorUtils, this.IsEnabledMessage, this.FlutterError, this.WakelockPlusApiCompanion, this.ColorUtilsCompanion, this.ToggleMessage, this.IsEnabledMessageCompanion, (byte) 0);
        }
    }

    private DefaultLivePlaybackSpeedControl(float f, float f2, long j, float f3, long j2, long j3, float f4) {
        this.IsEnabledMessageCompanion = f;
        this.ColorUtilsCompanion = f2;
        this.ArtificialStackFrames = j;
        this.WakelockPlusApiCompanioncodec2 = f3;
        this.Messages_gKt = j2;
        this._BOUNDARY = j3;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = f4;
        this.ToggleMessage = C.TIME_UNSET;
        this.CoroutineDebuggingKt = C.TIME_UNSET;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = C.TIME_UNSET;
        this.WakelockPlusApi = C.TIME_UNSET;
        this.WakelockPlusApiCodec = f;
        this.ToggleMessageCompanion = f2;
        this.ColorUtils = 1.0f;
        this.WakelockPlusApiCompanion = C.TIME_UNSET;
        this.FlutterError = C.TIME_UNSET;
        this.IsEnabledMessage = C.TIME_UNSET;
        this.ICustomTabsCallback = C.TIME_UNSET;
        this._CREATION = C.TIME_UNSET;
    }

    @Override // androidx.media3.exoplayer.LivePlaybackSpeedControl
    public final void IsEnabledMessageCompanion(MediaItem.LiveConfiguration liveConfiguration) {
        this.ToggleMessage = Util.ColorUtilsCompanion(liveConfiguration.Messages_gKt);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = Util.ColorUtilsCompanion(liveConfiguration.ColorUtilsCompanion);
        this.WakelockPlusApi = Util.ColorUtilsCompanion(liveConfiguration.IsEnabledMessage);
        this.WakelockPlusApiCodec = liveConfiguration.FlutterError != -3.4028235E38f ? liveConfiguration.FlutterError : this.IsEnabledMessageCompanion;
        float f = liveConfiguration.ColorUtils != -3.4028235E38f ? liveConfiguration.ColorUtils : this.ColorUtilsCompanion;
        this.ToggleMessageCompanion = f;
        if (this.WakelockPlusApiCodec == 1.0f && f == 1.0f) {
            this.ToggleMessage = C.TIME_UNSET;
        }
        IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.exoplayer.LivePlaybackSpeedControl
    public final void ColorUtilsCompanion(long j) {
        this.CoroutineDebuggingKt = j;
        IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.exoplayer.LivePlaybackSpeedControl
    public final float ColorUtilsCompanion(long j, long j2) {
        if (this.ToggleMessage == C.TIME_UNSET) {
            return 1.0f;
        }
        long j3 = j - j2;
        long j4 = this.ICustomTabsCallback;
        if (j4 == C.TIME_UNSET) {
            this.ICustomTabsCallback = j3;
            this._CREATION = 0L;
        } else {
            float f = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            long jMax = Math.max(j3, (long) ((j4 * f) + ((1.0f - f) * j3)));
            this.ICustomTabsCallback = jMax;
            long jAbs = Math.abs(j3 - jMax);
            long j5 = this._CREATION;
            float f2 = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            this._CREATION = (long) ((j5 * f2) + ((1.0f - f2) * jAbs));
        }
        if (this.WakelockPlusApiCompanion != C.TIME_UNSET && SystemClock.elapsedRealtime() - this.WakelockPlusApiCompanion < this.ArtificialStackFrames) {
            return this.ColorUtils;
        }
        this.WakelockPlusApiCompanion = SystemClock.elapsedRealtime();
        long j6 = this.ICustomTabsCallback + (this._CREATION * 3);
        if (this.IsEnabledMessage > j6) {
            float fColorUtilsCompanion = Util.ColorUtilsCompanion(this.ArtificialStackFrames);
            this.IsEnabledMessage = Longs.max(j6, this.FlutterError, this.IsEnabledMessage - (((long) ((this.ColorUtils - 1.0f) * fColorUtilsCompanion)) + ((long) ((this.ToggleMessageCompanion - 1.0f) * fColorUtilsCompanion))));
        } else {
            long jIsEnabledMessage = Util.IsEnabledMessage(j - ((long) (Math.max(0.0f, this.ColorUtils - 1.0f) / this.WakelockPlusApiCompanioncodec2)), this.IsEnabledMessage, j6);
            this.IsEnabledMessage = jIsEnabledMessage;
            long j7 = this.WakelockPlusApi;
            if (j7 != C.TIME_UNSET && jIsEnabledMessage > j7) {
                this.IsEnabledMessage = j7;
            }
        }
        long j8 = j - this.IsEnabledMessage;
        if (Math.abs(j8) < this.Messages_gKt) {
            this.ColorUtils = 1.0f;
        } else {
            this.ColorUtils = Util.ColorUtilsCompanion((this.WakelockPlusApiCompanioncodec2 * j8) + 1.0f, this.WakelockPlusApiCodec, this.ToggleMessageCompanion);
        }
        return this.ColorUtils;
    }

    @Override // androidx.media3.exoplayer.LivePlaybackSpeedControl
    public final void ColorUtilsCompanion() {
        long j = this.IsEnabledMessage;
        if (j == C.TIME_UNSET) {
            return;
        }
        long j2 = j + this._BOUNDARY;
        this.IsEnabledMessage = j2;
        long j3 = this.WakelockPlusApi;
        if (j3 != C.TIME_UNSET && j2 > j3) {
            this.IsEnabledMessage = j3;
        }
        this.WakelockPlusApiCompanion = C.TIME_UNSET;
    }

    @Override // androidx.media3.exoplayer.LivePlaybackSpeedControl
    public final long IsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    private void IsEnabledMessageCompanion() {
        long j;
        long j2 = this.ToggleMessage;
        if (j2 != C.TIME_UNSET) {
            j = this.CoroutineDebuggingKt;
            if (j == C.TIME_UNSET) {
                long j3 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                if (j3 != C.TIME_UNSET && j2 < j3) {
                    j2 = j3;
                }
                j = this.WakelockPlusApi;
                if (j == C.TIME_UNSET || j2 <= j) {
                    j = j2;
                }
            }
        } else {
            j = -9223372036854775807L;
        }
        if (this.FlutterError == j) {
            return;
        }
        this.FlutterError = j;
        this.IsEnabledMessage = j;
        this.ICustomTabsCallback = C.TIME_UNSET;
        this._CREATION = C.TIME_UNSET;
        this.WakelockPlusApiCompanion = C.TIME_UNSET;
    }
}
