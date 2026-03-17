package androidx.media3.exoplayer;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.LoadControl;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import androidx.media3.exoplayer.upstream.Allocator;
import androidx.media3.exoplayer.upstream.DefaultAllocator;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.dynatrace.android.agent.AdkSettings;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public class DefaultLoadControl implements LoadControl {
    private final long ColorUtilsCompanion;
    private final DefaultAllocator FlutterError;
    private final long IsEnabledMessage;
    private final long IsEnabledMessageCompanion;
    private final long Messages_gKt;
    private final HashMap<PlayerId, PlayerLoadingState> ToggleMessage;
    private final boolean ToggleMessageCompanion;
    private final boolean WakelockPlusApi;
    private final long WakelockPlusApiCompanion;
    private final int WakelockPlusApiCompanionExternalSyntheticLambda1;
    private long WakelockPlusApiCompanioncodec2;

    public static final class Builder {
        public boolean ColorUtils;
        private DefaultAllocator ToggleMessage;
        public int Messages_gKt = 50000;
        public int IsEnabledMessageCompanion = 50000;
        public int IsEnabledMessage = 2500;
        public int ColorUtilsCompanion = com.appsamurai.storyly.exoplayer2.core.DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_AFTER_REBUFFER_MS;
        public int WakelockPlusApi = -1;
        public boolean WakelockPlusApiCompanion = false;
        public int FlutterError = 0;
        public boolean ToggleMessageCompanion = false;

        public final DefaultLoadControl ColorUtils() {
            Assertions.FlutterError(!this.ColorUtils);
            this.ColorUtils = true;
            if (this.ToggleMessage == null) {
                this.ToggleMessage = new DefaultAllocator();
            }
            return new DefaultLoadControl(this.ToggleMessage, this.Messages_gKt, this.IsEnabledMessageCompanion, this.IsEnabledMessage, this.ColorUtilsCompanion, this.WakelockPlusApi, this.WakelockPlusApiCompanion, this.FlutterError, this.ToggleMessageCompanion);
        }
    }

    public DefaultLoadControl() {
        this(new DefaultAllocator(), 50000, 50000, 2500, com.appsamurai.storyly.exoplayer2.core.DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_AFTER_REBUFFER_MS, -1, false, 0, false);
    }

    protected DefaultLoadControl(DefaultAllocator defaultAllocator, int i, int i2, int i3, int i4, int i5, boolean z, int i6, boolean z2) {
        ColorUtils(i3, 0, "bufferForPlaybackMs", AdkSettings.PLATFORM_TYPE_MOBILE);
        ColorUtils(i4, 0, "bufferForPlaybackAfterRebufferMs", AdkSettings.PLATFORM_TYPE_MOBILE);
        ColorUtils(i, i3, "minBufferMs", "bufferForPlaybackMs");
        ColorUtils(i, i4, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        ColorUtils(i2, i, "maxBufferMs", "minBufferMs");
        ColorUtils(i6, 0, "backBufferDurationMs", AdkSettings.PLATFORM_TYPE_MOBILE);
        this.FlutterError = defaultAllocator;
        this.WakelockPlusApiCompanion = Util.ColorUtilsCompanion(i);
        this.Messages_gKt = Util.ColorUtilsCompanion(i2);
        this.IsEnabledMessage = Util.ColorUtilsCompanion(i3);
        this.IsEnabledMessageCompanion = Util.ColorUtilsCompanion(i4);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = i5;
        this.WakelockPlusApi = z;
        this.ColorUtilsCompanion = Util.ColorUtilsCompanion(i6);
        this.ToggleMessageCompanion = z2;
        this.ToggleMessage = new HashMap<>();
        this.WakelockPlusApiCompanioncodec2 = -1L;
    }

    @Override // androidx.media3.exoplayer.LoadControl
    public final void ColorUtilsCompanion(PlayerId playerId) {
        long id = Thread.currentThread().getId();
        long j = this.WakelockPlusApiCompanioncodec2;
        byte b = 0;
        Assertions.ColorUtilsCompanion(j == -1 || j == id, "Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).");
        this.WakelockPlusApiCompanioncodec2 = id;
        if (!this.ToggleMessage.containsKey(playerId)) {
            this.ToggleMessage.put(playerId, new PlayerLoadingState(b));
        }
        PlayerLoadingState playerLoadingState = (PlayerLoadingState) Assertions.FlutterError(this.ToggleMessage.get(playerId));
        int i = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (i == -1) {
            i = 13107200;
        }
        playerLoadingState.FlutterError = i;
        playerLoadingState.ColorUtilsCompanion = false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // androidx.media3.exoplayer.LoadControl
    public final void FlutterError(PlayerId playerId, Renderer[] rendererArr, ExoTrackSelection[] exoTrackSelectionArr) {
        PlayerLoadingState playerLoadingState = (PlayerLoadingState) Assertions.FlutterError(this.ToggleMessage.get(playerId));
        int iMax = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (iMax == -1) {
            int i = 0;
            int i2 = 0;
            while (true) {
                int i3 = 13107200;
                if (i < rendererArr.length) {
                    if (exoTrackSelectionArr[i] != null) {
                        switch (rendererArr[i].WakelockPlusApiCompanioncodec2()) {
                            case -2:
                                i3 = 0;
                                i2 += i3;
                                break;
                            case -1:
                            default:
                                throw new IllegalArgumentException();
                            case 0:
                                i3 = com.appsamurai.storyly.exoplayer2.core.DefaultLoadControl.DEFAULT_MUXED_BUFFER_SIZE;
                                i2 += i3;
                                break;
                            case 1:
                                i2 += i3;
                                break;
                            case 2:
                                i3 = com.appsamurai.storyly.exoplayer2.core.DefaultLoadControl.DEFAULT_VIDEO_BUFFER_SIZE;
                                i2 += i3;
                                break;
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                                i3 = 131072;
                                i2 += i3;
                                break;
                        }
                    }
                    i++;
                } else {
                    iMax = Math.max(13107200, i2);
                }
            }
        }
        playerLoadingState.FlutterError = iMax;
        ColorUtilsCompanion();
    }

    @Override // androidx.media3.exoplayer.LoadControl
    public final void FlutterError(PlayerId playerId) {
        if (this.ToggleMessage.remove(playerId) != null) {
            ColorUtilsCompanion();
        }
    }

    @Override // androidx.media3.exoplayer.LoadControl
    public final void IsEnabledMessage(PlayerId playerId) {
        if (this.ToggleMessage.remove(playerId) != null) {
            ColorUtilsCompanion();
        }
        if (this.ToggleMessage.isEmpty()) {
            this.WakelockPlusApiCompanioncodec2 = -1L;
        }
    }

    @Override // androidx.media3.exoplayer.LoadControl
    public final boolean IsEnabledMessageCompanion(LoadControl.Parameters parameters) {
        PlayerLoadingState playerLoadingState = (PlayerLoadingState) Assertions.FlutterError(this.ToggleMessage.get(parameters.ToggleMessage));
        boolean z = true;
        boolean z2 = this.FlutterError.IsEnabledMessageCompanion() >= IsEnabledMessage();
        long jMin = this.WakelockPlusApiCompanion;
        if (parameters.ColorUtilsCompanion > 1.0f) {
            jMin = Math.min(Util.IsEnabledMessageCompanion(jMin, parameters.ColorUtilsCompanion), this.Messages_gKt);
        }
        if (parameters.ColorUtils < Math.max(jMin, 500000L)) {
            if (!this.WakelockPlusApi && z2) {
                z = false;
            }
            playerLoadingState.ColorUtilsCompanion = z;
            if (!playerLoadingState.ColorUtilsCompanion && parameters.ColorUtils < 500000) {
                Log.ColorUtils("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (parameters.ColorUtils >= this.Messages_gKt || z2) {
            playerLoadingState.ColorUtilsCompanion = false;
        }
        return playerLoadingState.ColorUtilsCompanion;
    }

    @Override // androidx.media3.exoplayer.LoadControl
    public final boolean IsEnabledMessage(LoadControl.Parameters parameters) {
        long jIsEnabledMessage = Util.IsEnabledMessage(parameters.ColorUtils, parameters.ColorUtilsCompanion);
        long jMin = parameters.WakelockPlusApi ? this.IsEnabledMessageCompanion : this.IsEnabledMessage;
        if (parameters.Messages_gKt != C.TIME_UNSET) {
            jMin = Math.min(parameters.Messages_gKt / 2, jMin);
        }
        return jMin <= 0 || jIsEnabledMessage >= jMin || (!this.WakelockPlusApi && this.FlutterError.IsEnabledMessageCompanion() >= IsEnabledMessage());
    }

    private int IsEnabledMessage() {
        Iterator<PlayerLoadingState> it = this.ToggleMessage.values().iterator();
        int i = 0;
        while (it.hasNext()) {
            i += it.next().FlutterError;
        }
        return i;
    }

    private void ColorUtilsCompanion() {
        if (this.ToggleMessage.isEmpty()) {
            DefaultAllocator defaultAllocator = this.FlutterError;
            synchronized (defaultAllocator) {
                if (defaultAllocator.IsEnabledMessageCompanion) {
                    defaultAllocator.IsEnabledMessage(0);
                }
            }
            return;
        }
        this.FlutterError.IsEnabledMessage(IsEnabledMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ColorUtils(int i, int i2, String str, String str2) {
        boolean z = i >= i2;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" cannot be less than ");
        sb.append(str2);
        Assertions.FlutterError(z, sb.toString());
    }

    static class PlayerLoadingState {
        public boolean ColorUtilsCompanion;
        public int FlutterError;

        private PlayerLoadingState() {
        }

        /* synthetic */ PlayerLoadingState(byte b) {
            this();
        }
    }

    @Override // androidx.media3.exoplayer.LoadControl
    public final boolean IsEnabledMessageCompanion() {
        return this.ToggleMessageCompanion;
    }

    @Override // androidx.media3.exoplayer.LoadControl
    public final long FlutterError() {
        return this.ColorUtilsCompanion;
    }

    @Override // androidx.media3.exoplayer.LoadControl
    public final Allocator ColorUtils() {
        return this.FlutterError;
    }
}
