package androidx.media3.exoplayer.audio;

import android.media.AudioTrack;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.Util;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes6.dex */
final class AudioTrackPositionTracker {
    long ArtificialStackFrames;
    float ColorUtils;
    long ColorUtilsCompanion;
    int CoroutineDebuggingKt;
    int FlutterError;
    long ICustomTabsCallback;
    long ICustomTabsCallbackDefault;
    private Method ICustomTabsCallbackStub;
    private long ICustomTabsCallbackStubProxy;
    long ICustomTabsCallback_Parcel;
    long ICustomTabsService;
    long ICustomTabsServiceDefault;
    private long ICustomTabsServiceStub;
    private long ICustomTabsServiceStubProxy;
    private int ICustomTabsService_Parcel;
    private boolean IEngagementSignalsCallback;
    private long IEngagementSignalsCallbackDefault;
    private int IEngagementSignalsCallbackStub;
    private long IEngagementSignalsCallbackStubProxy;
    private long IEngagementSignalsCallback_Parcel;
    private boolean IPostMessageService;
    private final long[] IPostMessageServiceDefault;
    private long ITrustedWebActivityCallbackDefault;
    AudioTrack IsEnabledMessage;
    AudioTimestampPoller IsEnabledMessageCompanion;
    boolean Messages_gKt;
    Clock ToggleMessage;
    boolean ToggleMessageCompanion;
    long WakelockPlusApi;
    boolean WakelockPlusApiCodec;
    long WakelockPlusApiCompanion;
    boolean WakelockPlusApiCompanionExternalSyntheticLambda0;
    final Listener WakelockPlusApiCompanionExternalSyntheticLambda1;
    long WakelockPlusApiCompanioncodec2;
    long _BOUNDARY;
    int _CREATION;

    public interface Listener {
        void ColorUtils(long j);

        void ColorUtilsCompanion(int i, long j);

        void ColorUtilsCompanion(long j, long j2, long j3, long j4);

        void IsEnabledMessage(long j, long j2, long j3, long j4);

        void IsEnabledMessageCompanion(long j);
    }

    public AudioTrackPositionTracker(Listener listener) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = (Listener) Assertions.FlutterError(listener);
        try {
            this.ICustomTabsCallbackStub = AudioTrack.class.getMethod("getLatency", null);
        } catch (NoSuchMethodException unused) {
        }
        this.IPostMessageServiceDefault = new long[10];
        this.ToggleMessage = Clock.ColorUtilsCompanion;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long FlutterError(boolean r26) {
        /*
            Method dump skipped, instruction units count: 683
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.audio.AudioTrackPositionTracker.FlutterError(boolean):long");
    }

    public final void IsEnabledMessage() {
        if (this.ICustomTabsServiceDefault != C.TIME_UNSET) {
            this.ICustomTabsServiceDefault = Util.ColorUtilsCompanion(this.ToggleMessage.FlutterError());
        }
        AudioTimestampPoller audioTimestampPoller = (AudioTimestampPoller) Assertions.FlutterError(this.IsEnabledMessageCompanion);
        if (audioTimestampPoller.ColorUtils != null) {
            audioTimestampPoller.IsEnabledMessageCompanion(0);
        }
    }

    public final boolean IsEnabledMessageCompanion(long j) {
        return j > Util.IsEnabledMessageCompanion(FlutterError(false), this._CREATION) || (this.WakelockPlusApiCodec && ((AudioTrack) Assertions.FlutterError(this.IsEnabledMessage)).getPlayState() == 2 && FlutterError() == 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final long FlutterError() {
        /*
            r11 = this;
            androidx.media3.common.util.Clock r0 = r11.ToggleMessage
            long r0 = r0.FlutterError()
            long r2 = r11.ICustomTabsServiceDefault
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r3 = 2
            if (r2 == 0) goto L40
            android.media.AudioTrack r2 = r11.IsEnabledMessage
            java.lang.Object r2 = androidx.media3.common.util.Assertions.FlutterError(r2)
            android.media.AudioTrack r2 = (android.media.AudioTrack) r2
            int r2 = r2.getPlayState()
            if (r2 != r3) goto L23
            long r0 = r11.ICustomTabsService
            return r0
        L23:
            long r0 = androidx.media3.common.util.Util.ColorUtilsCompanion(r0)
            long r2 = r11.ICustomTabsServiceDefault
            float r4 = r11.ColorUtils
            long r0 = r0 - r2
            long r0 = androidx.media3.common.util.Util.IsEnabledMessageCompanion(r0, r4)
            int r2 = r11._CREATION
            long r0 = androidx.media3.common.util.Util.IsEnabledMessageCompanion(r0, r2)
            long r2 = r11.WakelockPlusApiCompanion
            long r4 = r11.ICustomTabsService
            long r4 = r4 + r0
            long r0 = java.lang.Math.min(r2, r4)
            return r0
        L40:
            long r6 = r11.ICustomTabsServiceStubProxy
            long r6 = r0 - r6
            r8 = 5
            int r2 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r2 < 0) goto Lb3
            android.media.AudioTrack r2 = r11.IsEnabledMessage
            java.lang.Object r2 = androidx.media3.common.util.Assertions.FlutterError(r2)
            android.media.AudioTrack r2 = (android.media.AudioTrack) r2
            int r6 = r2.getPlayState()
            r7 = 1
            if (r6 == r7) goto Lb1
            int r2 = r2.getPlaybackHeadPosition()
            long r7 = (long) r2
            r9 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r7 = r7 & r9
            boolean r2 = r11.WakelockPlusApiCodec
            r9 = 0
            if (r2 == 0) goto L77
            if (r6 != r3) goto L74
            int r2 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r2 != 0) goto L74
            long r2 = r11.ICustomTabsCallbackDefault
            r11.ICustomTabsCallback = r2
        L74:
            long r2 = r11.ICustomTabsCallback
            long r7 = r7 + r2
        L77:
            int r2 = androidx.media3.common.util.Util.ToggleMessage
            r3 = 29
            if (r2 > r3) goto L95
            int r2 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r2 != 0) goto L93
            long r2 = r11.ICustomTabsCallbackDefault
            int r2 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            if (r2 <= 0) goto L93
            r2 = 3
            if (r6 != r2) goto L93
            long r2 = r11.WakelockPlusApi
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto Lb1
            r11.WakelockPlusApi = r0
            goto Lb1
        L93:
            r11.WakelockPlusApi = r4
        L95:
            long r2 = r11.ICustomTabsCallbackDefault
            int r4 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r4 <= 0) goto Laf
            boolean r4 = r11.Messages_gKt
            if (r4 == 0) goto La8
            long r4 = r11.ICustomTabsCallback_Parcel
            long r4 = r4 + r2
            r11.ICustomTabsCallback_Parcel = r4
            r2 = 0
            r11.Messages_gKt = r2
            goto Laf
        La8:
            long r2 = r11._BOUNDARY
            r4 = 1
            long r2 = r2 + r4
            r11._BOUNDARY = r2
        Laf:
            r11.ICustomTabsCallbackDefault = r7
        Lb1:
            r11.ICustomTabsServiceStubProxy = r0
        Lb3:
            long r0 = r11.ICustomTabsCallbackDefault
            long r2 = r11.ICustomTabsCallback_Parcel
            long r0 = r0 + r2
            long r2 = r11._BOUNDARY
            r4 = 32
            long r2 = r2 << r4
            long r0 = r0 + r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.audio.AudioTrackPositionTracker.FlutterError():long");
    }

    final void ColorUtilsCompanion() {
        this.ITrustedWebActivityCallbackDefault = 0L;
        this.IEngagementSignalsCallbackStub = 0;
        this.ICustomTabsService_Parcel = 0;
        this.ICustomTabsCallbackStubProxy = 0L;
        this.IEngagementSignalsCallbackDefault = 0L;
        this.IEngagementSignalsCallback_Parcel = 0L;
        this.IPostMessageService = false;
    }
}
