package androidx.media3.exoplayer;

import androidx.media3.common.Format;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.Util;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.Renderer;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.SampleStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseRenderer implements Renderer, RendererCapabilities {
    private Format[] ArtificialStackFrames;
    private RendererConfiguration ColorUtils;
    public boolean ColorUtilsCompanion;
    private int FlutterError;
    private Clock IsEnabledMessage;
    private RendererCapabilities.Listener ToggleMessage;
    private long ToggleMessageCompanion;
    private long WakelockPlusApiCodec;
    private PlayerId WakelockPlusApiCompanion;
    private int WakelockPlusApiCompanionExternalSyntheticLambda0;
    private boolean WakelockPlusApiCompanionExternalSyntheticLambda1;
    private SampleStream WakelockPlusApiCompanioncodec2;
    private final int _CREATION;
    private final Object Messages_gKt = new Object();
    private final FormatHolder IsEnabledMessageCompanion = new FormatHolder();
    private long WakelockPlusApi = Long.MIN_VALUE;
    private Timeline ICustomTabsCallback = Timeline.ColorUtilsCompanion;

    protected void ColorUtils(long j, boolean z) throws ExoPlaybackException {
    }

    public void ColorUtilsCompanion(Format[] formatArr, long j, long j2, MediaSource.MediaPeriodId mediaPeriodId) throws ExoPlaybackException {
    }

    protected void CoroutineDebuggingKt() {
    }

    @Override // androidx.media3.exoplayer.PlayerMessage.Target
    public void FlutterError(int i, Object obj) throws ExoPlaybackException {
    }

    protected void FlutterError(boolean z, boolean z2) throws ExoPlaybackException {
    }

    protected void ICustomTabsCallbackStub() {
    }

    protected void ICustomTabsCallbackStubProxy() {
    }

    public void ICustomTabsService() {
    }

    protected void ICustomTabsServiceDefault() throws ExoPlaybackException {
    }

    @Override // androidx.media3.exoplayer.RendererCapabilities
    public int IEngagementSignalsCallbackStub() throws ExoPlaybackException {
        return 0;
    }

    @Override // androidx.media3.exoplayer.Renderer
    public final RendererCapabilities IsEnabledMessage() {
        return this;
    }

    @Override // androidx.media3.exoplayer.Renderer
    public final void IsEnabledMessage(int i, PlayerId playerId, Clock clock) {
        this.FlutterError = i;
        this.WakelockPlusApiCompanion = playerId;
        this.IsEnabledMessage = clock;
    }

    @Override // androidx.media3.exoplayer.Renderer
    public MediaClock WakelockPlusApi() {
        return null;
    }

    public BaseRenderer(int i) {
        this._CREATION = i;
    }

    @Override // androidx.media3.exoplayer.Renderer
    public final void ColorUtilsCompanion(RendererConfiguration rendererConfiguration, Format[] formatArr, SampleStream sampleStream, boolean z, boolean z2, long j, long j2, MediaSource.MediaPeriodId mediaPeriodId) throws ExoPlaybackException {
        Assertions.FlutterError(this.WakelockPlusApiCompanionExternalSyntheticLambda0 == 0);
        this.ColorUtils = rendererConfiguration;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
        FlutterError(z, z2);
        FlutterError(formatArr, sampleStream, j, j2, mediaPeriodId);
        this.ColorUtilsCompanion = false;
        this.ToggleMessageCompanion = j;
        this.WakelockPlusApi = j;
        ColorUtils(j, z);
    }

    @Override // androidx.media3.exoplayer.Renderer
    public final void ICustomTabsServiceStubProxy() throws ExoPlaybackException {
        Assertions.FlutterError(this.WakelockPlusApiCompanionExternalSyntheticLambda0 == 1);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = 2;
        ICustomTabsServiceDefault();
    }

    @Override // androidx.media3.exoplayer.Renderer
    public final void FlutterError(Format[] formatArr, SampleStream sampleStream, long j, long j2, MediaSource.MediaPeriodId mediaPeriodId) throws ExoPlaybackException {
        Assertions.FlutterError(!this.ColorUtilsCompanion);
        this.WakelockPlusApiCompanioncodec2 = sampleStream;
        if (this.WakelockPlusApi == Long.MIN_VALUE) {
            this.WakelockPlusApi = j;
        }
        this.ArtificialStackFrames = formatArr;
        this.WakelockPlusApiCodec = j2;
        ColorUtilsCompanion(formatArr, j, j2, mediaPeriodId);
    }

    @Override // androidx.media3.exoplayer.Renderer
    public final void ICustomTabsCallback() throws IOException {
        ((SampleStream) Assertions.FlutterError(this.WakelockPlusApiCompanioncodec2)).D_();
    }

    @Override // androidx.media3.exoplayer.Renderer
    public final void IsEnabledMessage(Timeline timeline) {
        if (Util.IsEnabledMessageCompanion(this.ICustomTabsCallback, timeline)) {
            return;
        }
        this.ICustomTabsCallback = timeline;
    }

    @Override // androidx.media3.exoplayer.Renderer
    public final void IsEnabledMessageCompanion(long j) throws ExoPlaybackException {
        this.ColorUtilsCompanion = false;
        this.ToggleMessageCompanion = j;
        this.WakelockPlusApi = j;
        ColorUtils(j, false);
    }

    @Override // androidx.media3.exoplayer.Renderer
    public final void ICustomTabsServiceStub() {
        Assertions.FlutterError(this.WakelockPlusApiCompanionExternalSyntheticLambda0 == 2);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
        ICustomTabsCallbackStubProxy();
    }

    @Override // androidx.media3.exoplayer.Renderer
    public final void FlutterError() {
        Assertions.FlutterError(this.WakelockPlusApiCompanionExternalSyntheticLambda0 == 1);
        FormatHolder formatHolder = this.IsEnabledMessageCompanion;
        formatHolder.ColorUtilsCompanion = null;
        formatHolder.IsEnabledMessageCompanion = null;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
        this.WakelockPlusApiCompanioncodec2 = null;
        this.ArtificialStackFrames = null;
        this.ColorUtilsCompanion = false;
        CoroutineDebuggingKt();
    }

    @Override // androidx.media3.exoplayer.Renderer
    public final void IEngagementSignalsCallback() {
        Assertions.FlutterError(this.WakelockPlusApiCompanionExternalSyntheticLambda0 == 0);
        FormatHolder formatHolder = this.IsEnabledMessageCompanion;
        formatHolder.ColorUtilsCompanion = null;
        formatHolder.IsEnabledMessageCompanion = null;
        ICustomTabsCallbackStub();
    }

    @Override // androidx.media3.exoplayer.Renderer
    public final void ICustomTabsService_Parcel() {
        Assertions.FlutterError(this.WakelockPlusApiCompanionExternalSyntheticLambda0 == 0);
        ICustomTabsService();
    }

    @Override // androidx.media3.exoplayer.RendererCapabilities
    public final void FlutterError(RendererCapabilities.Listener listener) {
        synchronized (this.Messages_gKt) {
            this.ToggleMessage = listener;
        }
    }

    @Override // androidx.media3.exoplayer.RendererCapabilities
    public final void ColorUtils() {
        synchronized (this.Messages_gKt) {
            this.ToggleMessage = null;
        }
    }

    protected final Format[] WakelockPlusApiCompanionExternalSyntheticLambda0() {
        return (Format[]) Assertions.FlutterError(this.ArtificialStackFrames);
    }

    protected final RendererConfiguration ToggleMessageCompanion() {
        return (RendererConfiguration) Assertions.FlutterError(this.ColorUtils);
    }

    protected final PlayerId Messages_gKt() {
        return (PlayerId) Assertions.FlutterError(this.WakelockPlusApiCompanion);
    }

    protected final Clock IsEnabledMessageCompanion() {
        return (Clock) Assertions.FlutterError(this.IsEnabledMessage);
    }

    public final ExoPlaybackException IsEnabledMessage(Throwable th, Format format, int i) {
        return ColorUtils(th, format, false, i);
    }

    protected final ExoPlaybackException ColorUtils(Throwable th, Format format, boolean z, int i) {
        int iColorUtils;
        if (format == null || this.WakelockPlusApiCompanionExternalSyntheticLambda1) {
            iColorUtils = 4;
        } else {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = true;
            try {
                iColorUtils = RendererCapabilities.CC.ColorUtils(IsEnabledMessage(format));
            } catch (ExoPlaybackException unused) {
                iColorUtils = 4;
            } finally {
                this.WakelockPlusApiCompanionExternalSyntheticLambda1 = false;
            }
        }
        return ExoPlaybackException.IsEnabledMessage(th, IPostMessageService(), this.FlutterError, format, iColorUtils, z, i);
    }

    protected final int ColorUtils(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i) {
        int iColorUtilsCompanion = ((SampleStream) Assertions.FlutterError(this.WakelockPlusApiCompanioncodec2)).ColorUtilsCompanion(formatHolder, decoderInputBuffer, i);
        if (iColorUtilsCompanion == -4) {
            if ((decoderInputBuffer.IsEnabledMessage & 4) == 4) {
                this.WakelockPlusApi = Long.MIN_VALUE;
                return !this.ColorUtilsCompanion ? -3 : -4;
            }
            decoderInputBuffer.ToggleMessage += this.WakelockPlusApiCodec;
            this.WakelockPlusApi = Math.max(this.WakelockPlusApi, decoderInputBuffer.ToggleMessage);
        } else if (iColorUtilsCompanion == -5) {
            Format format = (Format) Assertions.FlutterError(formatHolder.IsEnabledMessageCompanion);
            if (format.MediaBrowserCompat != Long.MAX_VALUE) {
                Format.Builder builder = new Format.Builder(format, (byte) 0);
                builder.IPostMessageService = format.MediaBrowserCompat + this.WakelockPlusApiCodec;
                formatHolder.IsEnabledMessageCompanion = new Format(builder, (byte) 0);
            }
        }
        return iColorUtilsCompanion;
    }

    protected final int ColorUtilsCompanion(long j) {
        return ((SampleStream) Assertions.FlutterError(this.WakelockPlusApiCompanioncodec2)).FlutterError(j - this.WakelockPlusApiCodec);
    }

    public final void ICustomTabsCallback_Parcel() {
        RendererCapabilities.Listener listener;
        synchronized (this.Messages_gKt) {
            listener = this.ToggleMessage;
        }
        if (listener != null) {
            listener.ColorUtils(this);
        }
    }

    protected final FormatHolder ToggleMessage() {
        FormatHolder formatHolder = this.IsEnabledMessageCompanion;
        formatHolder.ColorUtilsCompanion = null;
        formatHolder.IsEnabledMessageCompanion = null;
        return this.IsEnabledMessageCompanion;
    }

    protected final boolean _CREATION() {
        return this.WakelockPlusApi == Long.MIN_VALUE ? this.ColorUtilsCompanion : ((SampleStream) Assertions.FlutterError(this.WakelockPlusApiCompanioncodec2)).C_();
    }

    @Override // androidx.media3.exoplayer.Renderer
    public /* synthetic */ void IsEnabledMessage(float f, float f2) throws ExoPlaybackException {
        Renderer.CC.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.exoplayer.Renderer
    public final void IEngagementSignalsCallbackDefault() {
        this.ColorUtilsCompanion = true;
    }

    @Override // androidx.media3.exoplayer.Renderer
    public final boolean _BOUNDARY() {
        return this.ColorUtilsCompanion;
    }

    @Override // androidx.media3.exoplayer.Renderer
    public final boolean ICustomTabsCallbackDefault() {
        return this.WakelockPlusApi == Long.MIN_VALUE;
    }

    @Override // androidx.media3.exoplayer.Renderer, androidx.media3.exoplayer.RendererCapabilities
    public final int WakelockPlusApiCompanioncodec2() {
        return this._CREATION;
    }

    @Override // androidx.media3.exoplayer.Renderer
    public final SampleStream WakelockPlusApiCodec() {
        return this.WakelockPlusApiCompanioncodec2;
    }

    @Override // androidx.media3.exoplayer.Renderer
    public final int WakelockPlusApiCompanionExternalSyntheticLambda1() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    @Override // androidx.media3.exoplayer.Renderer
    public final long ArtificialStackFrames() {
        return this.WakelockPlusApi;
    }

    protected final long WakelockPlusApiCompanion() {
        return this.ToggleMessageCompanion;
    }

    @Override // androidx.media3.exoplayer.Renderer
    public /* synthetic */ long ColorUtils(long j, long j2) {
        return Renderer.CC.FlutterError();
    }

    @Override // androidx.media3.exoplayer.Renderer
    public /* synthetic */ void ColorUtilsCompanion() {
        Renderer.CC.ColorUtilsCompanion();
    }
}
