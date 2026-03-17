package androidx.media3.exoplayer.mediacodec;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Bundle;
import androidx.media3.common.Format;
import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.TimedValueQueue;
import androidx.media3.common.util.TraceUtil;
import androidx.media3.common.util.Util;
import androidx.media3.container.NalUnitUtil;
import androidx.media3.decoder.CryptoConfig;
import androidx.media3.decoder.CryptoInfo;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.BaseRenderer;
import androidx.media3.exoplayer.DecoderCounters;
import androidx.media3.exoplayer.DecoderReuseEvaluation;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.FormatHolder;
import androidx.media3.exoplayer.Renderer;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.audio.OggOpusAudioPacketizer;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.drm.FrameworkCryptoConfig;
import androidx.media3.exoplayer.mediacodec.MediaCodecAdapter;
import androidx.media3.exoplayer.mediacodec.MediaCodecUtil;
import androidx.media3.extractor.OpusUtil;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.appsamurai.storyly.exoplayer2.common.PlaybackException;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.common.base.Ascii;
import com.tencent.turingface.sdk.mfa_pri.ITuringIoTFeatureMap;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class MediaCodecRenderer extends BaseRenderer {
    private static final byte[] IsEnabledMessage = {0, 0, 1, 103, 66, -64, Ascii.VT, -38, 37, -112, 0, 0, 1, 104, -50, Ascii.SI, 19, 32, 0, 0, 1, 101, -120, -124, Ascii.CR, -50, 113, Ascii.CAN, -96, 0, 47, ByteSourceJsonBootstrapper.UTF8_BOM_3, Ascii.FS, 49, -61, 39, 93, 120};
    private final MediaCodecAdapter.Factory ArtificialStackFrames;
    private Format AudioAttributesCompatParcelizer;
    private boolean AudioAttributesImplApi21Parcelizer;
    private int AudioAttributesImplApi26Parcelizer;
    private boolean AudioAttributesImplBaseParcelizer;
    private ArrayDeque<MediaCodecInfo> ColorUtils;
    private DrmSession CoroutineDebuggingKt;
    private final float FlutterError;
    private MediaCodecInfo ICustomTabsCallback;
    private long ICustomTabsCallbackDefault;
    private boolean ICustomTabsCallbackStub;
    private boolean ICustomTabsCallbackStubProxy;
    private Format ICustomTabsCallback_Parcel;
    private boolean ICustomTabsService;
    private boolean ICustomTabsServiceDefault;
    private boolean ICustomTabsServiceStub;
    private boolean ICustomTabsServiceStubProxy;
    private boolean ICustomTabsService_Parcel;
    private boolean IEngagementSignalsCallback;
    private boolean IEngagementSignalsCallbackDefault;
    private float IEngagementSignalsCallbackStub;
    private boolean IEngagementSignalsCallbackStubProxy;
    private boolean IEngagementSignalsCallback_Parcel;
    private long INotificationSideChannel;
    private final MediaCodecSelector INotificationSideChannelDefault;
    private final DecoderInputBuffer INotificationSideChannelStub;
    private boolean INotificationSideChannelStubProxy;
    private final OggOpusAudioPacketizer INotificationSideChannel_Parcel;
    private boolean IPostMessageService;
    private MediaFormat IPostMessageServiceDefault;
    private float IPostMessageServiceStub;
    private final boolean IPostMessageServiceStubProxy;
    private int IPostMessageService_Parcel;
    private boolean ITrustedWebActivityCallback;
    private boolean ITrustedWebActivityCallbackDefault;
    private boolean ITrustedWebActivityCallbackStub;
    private boolean ITrustedWebActivityCallbackStubProxy;
    private boolean ITrustedWebActivityCallback_Parcel;
    private int ITrustedWebActivityService;
    private Format ITrustedWebActivityServiceDefault;
    private long ITrustedWebActivityServiceStub;
    private MediaCrypto ITrustedWebActivityServiceStubProxy;
    private long ITrustedWebActivityService_Parcel;
    private OutputStreamInfo IconCompatParcelizer;
    protected DecoderCounters IsEnabledMessageCompanion;
    private final ArrayDeque<OutputStreamInfo> MediaBrowserCompat;
    private long MediaBrowserCompatApi21Impl;
    private DecoderInitializationException MediaBrowserCompatCallbackHandler;
    private ExoPlaybackException MediaBrowserCompatConnectionCallback;
    private boolean MediaBrowserCompatConnectionCallbackConnectionCallbackApi21;
    private float MediaBrowserCompatCustomActionCallback;
    private Renderer.WakeupListener MediaBrowserCompatCustomActionResultReceiver;
    private DrmSession MediaBrowserCompatItemCallback;
    private final BatchBuffer Messages_gKt;
    private ByteBuffer RemoteActionCompatParcelizer;
    private boolean ToggleMessage;
    private final DecoderInputBuffer ToggleMessageCompanion;
    private final DecoderInputBuffer WakelockPlusApi;
    private boolean WakelockPlusApiCodec;
    private boolean WakelockPlusApiCompanion;
    private int WakelockPlusApiCompanionExternalSyntheticLambda0;
    private int WakelockPlusApiCompanionExternalSyntheticLambda1;
    private MediaCodecAdapter WakelockPlusApiCompanioncodec2;
    private boolean _BOUNDARY;
    private int _CREATION;
    private final MediaCodec.BufferInfo read;
    private boolean write;

    protected float ColorUtils(float f, Format[] formatArr) {
        return -1.0f;
    }

    protected int ColorUtils(DecoderInputBuffer decoderInputBuffer) {
        return 0;
    }

    protected abstract MediaCodecAdapter.Configuration ColorUtils(MediaCodecInfo mediaCodecInfo, Format format, MediaCrypto mediaCrypto, float f);

    protected void ColorUtils(long j) {
    }

    protected void ColorUtils(Exception exc) {
    }

    protected void ColorUtils(String str) {
    }

    protected void ColorUtils(String str, long j, long j2) {
    }

    protected boolean ColorUtilsCompanion(MediaCodecInfo mediaCodecInfo) {
        return true;
    }

    protected abstract List<MediaCodecInfo> FlutterError(MediaCodecSelector mediaCodecSelector, Format format, boolean z) throws MediaCodecUtil.DecoderQueryException;

    protected void FlutterError(Format format) throws ExoPlaybackException {
    }

    protected void FlutterError(DecoderInputBuffer decoderInputBuffer) throws ExoPlaybackException {
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public void ICustomTabsCallbackStubProxy() {
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public void ICustomTabsServiceDefault() {
    }

    @Override // androidx.media3.exoplayer.BaseRenderer, androidx.media3.exoplayer.RendererCapabilities
    public final int IEngagementSignalsCallbackStub() {
        return 8;
    }

    public void IEngagementSignalsCallbackStubProxy() {
    }

    protected void IPostMessageServiceStubProxy() throws ExoPlaybackException {
    }

    protected boolean ITrustedWebActivityCallbackDefault() {
        return false;
    }

    protected abstract int IsEnabledMessage(MediaCodecSelector mediaCodecSelector, Format format) throws MediaCodecUtil.DecoderQueryException;

    protected void IsEnabledMessage(DecoderInputBuffer decoderInputBuffer) throws ExoPlaybackException {
    }

    protected abstract boolean IsEnabledMessage(long j, long j2, MediaCodecAdapter mediaCodecAdapter, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, Format format) throws ExoPlaybackException;

    protected void IsEnabledMessageCompanion(Format format, MediaFormat mediaFormat) throws ExoPlaybackException {
    }

    protected boolean IsEnabledMessageCompanion(Format format) {
        return false;
    }

    public static class DecoderInitializationException extends Exception {
        public final DecoderInitializationException ColorUtils;
        public final boolean ColorUtilsCompanion;
        public final String FlutterError;
        public final MediaCodecInfo IsEnabledMessage;
        public final String IsEnabledMessageCompanion;

        public DecoderInitializationException(Format format, Throwable th, boolean z, int i) {
            StringBuilder sb = new StringBuilder("Decoder init failed: [");
            sb.append(i);
            sb.append("], ");
            sb.append(format);
            String string = sb.toString();
            String str = format.MediaBrowserCompatApi21Impl;
            String str2 = i < 0 ? "neg_" : "";
            StringBuilder sb2 = new StringBuilder("androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_");
            sb2.append(str2);
            sb2.append(Math.abs(i));
            this(string, th, str, z, null, sb2.toString(), null);
        }

        public DecoderInitializationException(Format format, Throwable th, boolean z, MediaCodecInfo mediaCodecInfo) {
            StringBuilder sb = new StringBuilder("Decoder init failed: ");
            sb.append(mediaCodecInfo.WakelockPlusApi);
            sb.append(", ");
            sb.append(format);
            String string = sb.toString();
            String str = format.MediaBrowserCompatApi21Impl;
            String diagnosticInfo = null;
            if (Util.ToggleMessage >= 21 && (th instanceof MediaCodec.CodecException)) {
                diagnosticInfo = ((MediaCodec.CodecException) th).getDiagnosticInfo();
            }
            this(string, th, str, z, mediaCodecInfo, diagnosticInfo, null);
        }

        private DecoderInitializationException(String str, Throwable th, String str2, boolean z, MediaCodecInfo mediaCodecInfo, String str3, DecoderInitializationException decoderInitializationException) {
            super(str, th);
            this.IsEnabledMessageCompanion = str2;
            this.ColorUtilsCompanion = z;
            this.IsEnabledMessage = mediaCodecInfo;
            this.FlutterError = str3;
            this.ColorUtils = decoderInitializationException;
        }

        static /* synthetic */ DecoderInitializationException FlutterError(DecoderInitializationException decoderInitializationException, DecoderInitializationException decoderInitializationException2) {
            return new DecoderInitializationException(decoderInitializationException.getMessage(), decoderInitializationException.getCause(), decoderInitializationException.IsEnabledMessageCompanion, decoderInitializationException.ColorUtilsCompanion, decoderInitializationException.IsEnabledMessage, decoderInitializationException.FlutterError, decoderInitializationException2);
        }
    }

    public MediaCodecRenderer(int i, MediaCodecAdapter.Factory factory, MediaCodecSelector mediaCodecSelector, boolean z, float f) {
        super(i);
        this.ArtificialStackFrames = factory;
        this.INotificationSideChannelDefault = (MediaCodecSelector) Assertions.FlutterError(mediaCodecSelector);
        this.IPostMessageServiceStubProxy = z;
        this.FlutterError = f;
        this.INotificationSideChannelStub = DecoderInputBuffer.ColorUtilsCompanion();
        this.ToggleMessageCompanion = new DecoderInputBuffer(0);
        this.WakelockPlusApi = new DecoderInputBuffer(2);
        BatchBuffer batchBuffer = new BatchBuffer();
        this.Messages_gKt = batchBuffer;
        this.read = new MediaCodec.BufferInfo();
        this.IPostMessageServiceStub = 1.0f;
        this.MediaBrowserCompatCustomActionCallback = 1.0f;
        this.MediaBrowserCompatApi21Impl = C.TIME_UNSET;
        this.MediaBrowserCompat = new ArrayDeque<>();
        this.IconCompatParcelizer = OutputStreamInfo.IsEnabledMessageCompanion;
        batchBuffer.ColorUtilsCompanion(0);
        batchBuffer.IsEnabledMessageCompanion.order(ByteOrder.nativeOrder());
        this.INotificationSideChannel_Parcel = new OggOpusAudioPacketizer();
        this.IEngagementSignalsCallbackStub = -1.0f;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
        this.IPostMessageService_Parcel = 0;
        this.ITrustedWebActivityService = -1;
        this.AudioAttributesImplApi26Parcelizer = -1;
        this.ICustomTabsCallbackDefault = C.TIME_UNSET;
        this.INotificationSideChannel = C.TIME_UNSET;
        this.ITrustedWebActivityService_Parcel = C.TIME_UNSET;
        this.ITrustedWebActivityServiceStub = C.TIME_UNSET;
        this._CREATION = 0;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
        this.IsEnabledMessageCompanion = new DecoderCounters();
    }

    @Override // androidx.media3.exoplayer.RendererCapabilities
    public final int IsEnabledMessage(Format format) throws ExoPlaybackException {
        try {
            return IsEnabledMessage(this.INotificationSideChannelDefault, format);
        } catch (MediaCodecUtil.DecoderQueryException e) {
            throw IsEnabledMessage(e, format, 4002);
        }
    }

    @Override // androidx.media3.exoplayer.BaseRenderer, androidx.media3.exoplayer.Renderer
    public final long ColorUtils(long j, long j2) {
        return ColorUtilsCompanion(this.ITrustedWebActivityCallback, j, j2);
    }

    public long ColorUtilsCompanion(boolean z, long j, long j2) {
        return super.ColorUtils(j, j2);
    }

    protected final void INotificationSideChannelDefault() throws ExoPlaybackException {
        Format format;
        if (this.WakelockPlusApiCompanioncodec2 != null || this.WakelockPlusApiCompanion || (format = this.ITrustedWebActivityServiceDefault) == null) {
            return;
        }
        if (this.MediaBrowserCompatItemCallback == null && IsEnabledMessageCompanion(format)) {
            ColorUtils(format);
            return;
        }
        DrmSession drmSession = this.MediaBrowserCompatItemCallback;
        DrmSession.CC.IsEnabledMessageCompanion(this.CoroutineDebuggingKt, drmSession);
        this.CoroutineDebuggingKt = drmSession;
        if (drmSession == null || read()) {
            try {
                DrmSession drmSession2 = this.CoroutineDebuggingKt;
                IsEnabledMessage(this.ITrustedWebActivityServiceStubProxy, drmSession2 != null && drmSession2.FlutterError((String) Assertions.IsEnabledMessageCompanion(format.MediaBrowserCompatApi21Impl)));
            } catch (DecoderInitializationException e) {
                throw IsEnabledMessage(e, format, 4001);
            }
        }
        MediaCrypto mediaCrypto = this.ITrustedWebActivityServiceStubProxy;
        if (mediaCrypto == null || this.WakelockPlusApiCompanioncodec2 != null) {
            return;
        }
        mediaCrypto.release();
        this.ITrustedWebActivityServiceStubProxy = null;
    }

    protected final boolean ColorUtilsCompanion(Format format) {
        return this.MediaBrowserCompatItemCallback == null && IsEnabledMessageCompanion(format);
    }

    protected final void FlutterError(long j) throws ExoPlaybackException {
        Format formatColorUtils = this.IconCompatParcelizer.ColorUtilsCompanion.ColorUtils(j);
        if (formatColorUtils == null && this.INotificationSideChannelStubProxy && this.IPostMessageServiceDefault != null) {
            formatColorUtils = this.IconCompatParcelizer.ColorUtilsCompanion.IsEnabledMessageCompanion();
        }
        if (formatColorUtils != null) {
            this.AudioAttributesCompatParcelizer = formatColorUtils;
        } else if (!this.IPostMessageService || this.AudioAttributesCompatParcelizer == null) {
            return;
        }
        IsEnabledMessageCompanion((Format) Assertions.FlutterError(this.AudioAttributesCompatParcelizer), this.IPostMessageServiceDefault);
        this.IPostMessageService = false;
        this.INotificationSideChannelStubProxy = false;
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public void FlutterError(boolean z, boolean z2) throws ExoPlaybackException {
        this.IsEnabledMessageCompanion = new DecoderCounters();
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0043, code lost:
    
        if (r7 >= r5) goto L16;
     */
    @Override // androidx.media3.exoplayer.BaseRenderer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ColorUtilsCompanion(androidx.media3.common.Format[] r13, long r14, long r16, androidx.media3.exoplayer.source.MediaSource.MediaPeriodId r18) throws androidx.media3.exoplayer.ExoPlaybackException {
        /*
            r12 = this;
            r0 = r12
            androidx.media3.exoplayer.mediacodec.MediaCodecRenderer$OutputStreamInfo r1 = r0.IconCompatParcelizer
            long r1 = r1.IsEnabledMessage
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            r2 = 1
            if (r1 != 0) goto L2d
            androidx.media3.exoplayer.mediacodec.MediaCodecRenderer$OutputStreamInfo r1 = new androidx.media3.exoplayer.mediacodec.MediaCodecRenderer$OutputStreamInfo
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5 = r1
            r8 = r14
            r10 = r16
            r5.<init>(r6, r8, r10)
            r0.IconCompatParcelizer = r1
            long r5 = r1.IsEnabledMessage
            int r3 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r3 == 0) goto L2c
            r0.INotificationSideChannelStubProxy = r2
            long r1 = r1.IsEnabledMessage
            r12.ColorUtils(r1)
        L2c:
            return
        L2d:
            java.util.ArrayDeque<androidx.media3.exoplayer.mediacodec.MediaCodecRenderer$OutputStreamInfo> r1 = r0.MediaBrowserCompat
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L6e
            long r5 = r0.INotificationSideChannel
            int r1 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r1 == 0) goto L45
            long r7 = r0.ITrustedWebActivityServiceStub
            int r1 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r1 == 0) goto L6e
            int r1 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r1 < 0) goto L6e
        L45:
            androidx.media3.exoplayer.mediacodec.MediaCodecRenderer$OutputStreamInfo r1 = new androidx.media3.exoplayer.mediacodec.MediaCodecRenderer$OutputStreamInfo
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5 = r1
            r8 = r14
            r10 = r16
            r5.<init>(r6, r8, r10)
            r0.IconCompatParcelizer = r1
            long r5 = r1.IsEnabledMessage
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r5 == 0) goto L62
            r0.INotificationSideChannelStubProxy = r2
            long r1 = r1.IsEnabledMessage
            r12.ColorUtils(r1)
        L62:
            androidx.media3.exoplayer.mediacodec.MediaCodecRenderer$OutputStreamInfo r1 = r0.IconCompatParcelizer
            long r1 = r1.IsEnabledMessage
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 == 0) goto L7e
            r12.IEngagementSignalsCallbackStubProxy()
            return
        L6e:
            java.util.ArrayDeque<androidx.media3.exoplayer.mediacodec.MediaCodecRenderer$OutputStreamInfo> r1 = r0.MediaBrowserCompat
            androidx.media3.exoplayer.mediacodec.MediaCodecRenderer$OutputStreamInfo r9 = new androidx.media3.exoplayer.mediacodec.MediaCodecRenderer$OutputStreamInfo
            long r3 = r0.INotificationSideChannel
            r2 = r9
            r5 = r14
            r7 = r16
            r2.<init>(r3, r5, r7)
            r1.add(r9)
        L7e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.mediacodec.MediaCodecRenderer.ColorUtilsCompanion(androidx.media3.common.Format[], long, long, androidx.media3.exoplayer.source.MediaSource$MediaPeriodId):void");
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public void ColorUtils(long j, boolean z) throws ExoPlaybackException {
        this.ITrustedWebActivityCallbackStubProxy = false;
        this.write = false;
        this.AudioAttributesImplApi21Parcelizer = false;
        if (this.WakelockPlusApiCompanion) {
            this.Messages_gKt.FlutterError();
            this.WakelockPlusApi.FlutterError();
            this.WakelockPlusApiCodec = false;
            OggOpusAudioPacketizer oggOpusAudioPacketizer = this.INotificationSideChannel_Parcel;
            oggOpusAudioPacketizer.ColorUtilsCompanion = AudioProcessor.IsEnabledMessageCompanion;
            oggOpusAudioPacketizer.ColorUtils = 0;
            oggOpusAudioPacketizer.FlutterError = 2;
        } else {
            IPostMessageServiceStub();
        }
        if (this.IconCompatParcelizer.ColorUtilsCompanion.ColorUtilsCompanion() > 0) {
            this.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21 = true;
        }
        TimedValueQueue<Format> timedValueQueue = this.IconCompatParcelizer.ColorUtilsCompanion;
        synchronized (timedValueQueue) {
            timedValueQueue.ColorUtils = 0;
            timedValueQueue.FlutterError = 0;
            Arrays.fill(timedValueQueue.IsEnabledMessage, (Object) null);
        }
        this.MediaBrowserCompat.clear();
    }

    @Override // androidx.media3.exoplayer.BaseRenderer, androidx.media3.exoplayer.Renderer
    public void IsEnabledMessage(float f, float f2) throws ExoPlaybackException {
        this.IPostMessageServiceStub = f;
        this.MediaBrowserCompatCustomActionCallback = f2;
        ToggleMessageCompanion(this.ICustomTabsCallback_Parcel);
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public void CoroutineDebuggingKt() {
        this.ITrustedWebActivityServiceDefault = null;
        OutputStreamInfo outputStreamInfo = OutputStreamInfo.IsEnabledMessageCompanion;
        this.IconCompatParcelizer = outputStreamInfo;
        if (outputStreamInfo.IsEnabledMessage != C.TIME_UNSET) {
            this.INotificationSideChannelStubProxy = true;
            ColorUtils(outputStreamInfo.IsEnabledMessage);
        }
        this.MediaBrowserCompat.clear();
        write();
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public void ICustomTabsCallbackStub() {
        try {
            INotificationSideChannel_Parcel();
            ITrustedWebActivityServiceStubProxy();
        } finally {
            DrmSession.CC.IsEnabledMessageCompanion(this.MediaBrowserCompatItemCallback, null);
            this.MediaBrowserCompatItemCallback = null;
        }
    }

    private void INotificationSideChannel_Parcel() {
        this.ToggleMessage = false;
        this.Messages_gKt.FlutterError();
        this.WakelockPlusApi.FlutterError();
        this.WakelockPlusApiCodec = false;
        this.WakelockPlusApiCompanion = false;
        OggOpusAudioPacketizer oggOpusAudioPacketizer = this.INotificationSideChannel_Parcel;
        oggOpusAudioPacketizer.ColorUtilsCompanion = AudioProcessor.IsEnabledMessageCompanion;
        oggOpusAudioPacketizer.ColorUtils = 0;
        oggOpusAudioPacketizer.FlutterError = 2;
    }

    protected final void ITrustedWebActivityServiceStubProxy() {
        try {
            MediaCodecAdapter mediaCodecAdapter = this.WakelockPlusApiCompanioncodec2;
            if (mediaCodecAdapter != null) {
                mediaCodecAdapter.IsEnabledMessageCompanion();
                this.IsEnabledMessageCompanion.ColorUtilsCompanion++;
                ColorUtils(((MediaCodecInfo) Assertions.FlutterError(this.ICustomTabsCallback)).WakelockPlusApi);
            }
            this.WakelockPlusApiCompanioncodec2 = null;
            try {
                MediaCrypto mediaCrypto = this.ITrustedWebActivityServiceStubProxy;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
            }
        } catch (Throwable th) {
            this.WakelockPlusApiCompanioncodec2 = null;
            try {
                MediaCrypto mediaCrypto2 = this.ITrustedWebActivityServiceStubProxy;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th;
            } finally {
            }
        }
    }

    @Override // androidx.media3.exoplayer.BaseRenderer, androidx.media3.exoplayer.PlayerMessage.Target
    public void FlutterError(int i, Object obj) throws ExoPlaybackException {
        if (i == 11) {
            this.MediaBrowserCompatCustomActionResultReceiver = (Renderer.WakeupListener) obj;
        } else {
            super.FlutterError(i, obj);
        }
    }

    @Override // androidx.media3.exoplayer.Renderer
    public void ColorUtilsCompanion(long j, long j2) throws ExoPlaybackException {
        boolean z = false;
        if (this.AudioAttributesImplApi21Parcelizer) {
            this.AudioAttributesImplApi21Parcelizer = false;
            IconCompatParcelizer();
        }
        ExoPlaybackException exoPlaybackException = this.MediaBrowserCompatConnectionCallback;
        if (exoPlaybackException != null) {
            this.MediaBrowserCompatConnectionCallback = null;
            throw exoPlaybackException;
        }
        try {
            if (this.write) {
                IPostMessageServiceStubProxy();
                return;
            }
            if (this.ITrustedWebActivityServiceDefault != null || FlutterError(2)) {
                INotificationSideChannelDefault();
                if (this.WakelockPlusApiCompanion) {
                    TraceUtil.IsEnabledMessageCompanion("bypassRender");
                    while (FlutterError(j, j2)) {
                    }
                    TraceUtil.IsEnabledMessage();
                } else if (this.WakelockPlusApiCompanioncodec2 != null) {
                    long jFlutterError = IsEnabledMessageCompanion().FlutterError();
                    TraceUtil.IsEnabledMessageCompanion("drainAndFeed");
                    while (IsEnabledMessageCompanion(j, j2) && Messages_gKt(jFlutterError)) {
                    }
                    while (INotificationSideChannelStub() && Messages_gKt(jFlutterError)) {
                    }
                    TraceUtil.IsEnabledMessage();
                } else {
                    this.IsEnabledMessageCompanion.WakelockPlusApi += ColorUtilsCompanion(j);
                    FlutterError(1);
                }
                this.IsEnabledMessageCompanion.ColorUtilsCompanion();
            }
        } catch (IllegalStateException e) {
            if (Util.ToggleMessage < 21 || !(e instanceof MediaCodec.CodecException)) {
                StackTraceElement[] stackTrace = e.getStackTrace();
                if (stackTrace.length <= 0 || !stackTrace[0].getClassName().equals("android.media.MediaCodec")) {
                    throw e;
                }
            }
            ColorUtils(e);
            if (Util.ToggleMessage >= 21 && (e instanceof MediaCodec.CodecException) && ((MediaCodec.CodecException) e).isRecoverable()) {
                z = true;
            }
            if (z) {
                ITrustedWebActivityServiceStubProxy();
            }
            MediaCodecDecoderException mediaCodecDecoderExceptionIsEnabledMessageCompanion = IsEnabledMessageCompanion(e, this.ICustomTabsCallback);
            throw ColorUtils(mediaCodecDecoderExceptionIsEnabledMessageCompanion, this.ITrustedWebActivityServiceDefault, z, mediaCodecDecoderExceptionIsEnabledMessageCompanion.IsEnabledMessage == 1101 ? ITuringIoTFeatureMap.CIOT_CHANNEL : 4003);
        }
    }

    protected final boolean IPostMessageServiceStub() throws ExoPlaybackException {
        boolean zWrite = write();
        if (zWrite) {
            INotificationSideChannelDefault();
        }
        return zWrite;
    }

    private boolean write() {
        if (this.WakelockPlusApiCompanioncodec2 == null) {
            return false;
        }
        int i = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        if (i == 3 || this.IEngagementSignalsCallbackDefault || ((this.ICustomTabsServiceStub && !this._BOUNDARY) || (this.ICustomTabsServiceDefault && this.IEngagementSignalsCallback_Parcel))) {
            ITrustedWebActivityServiceStubProxy();
            return true;
        }
        if (i == 2) {
            Assertions.FlutterError(Util.ToggleMessage >= 23);
            if (Util.ToggleMessage >= 23) {
                try {
                    AudioAttributesCompatParcelizer();
                } catch (ExoPlaybackException e) {
                    Log.IsEnabledMessage("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e);
                    ITrustedWebActivityServiceStubProxy();
                    return true;
                }
            }
        }
        try {
            ((MediaCodecAdapter) Assertions.IsEnabledMessageCompanion(this.WakelockPlusApiCompanioncodec2)).ColorUtils();
            return false;
        } finally {
            ITrustedWebActivityService_Parcel();
        }
    }

    public void ITrustedWebActivityService_Parcel() {
        this.ITrustedWebActivityService = -1;
        this.ToggleMessageCompanion.IsEnabledMessageCompanion = null;
        this.AudioAttributesImplApi26Parcelizer = -1;
        this.RemoteActionCompatParcelizer = null;
        this.ICustomTabsCallbackDefault = C.TIME_UNSET;
        this.IEngagementSignalsCallback_Parcel = false;
        this.IEngagementSignalsCallbackStubProxy = false;
        this.ICustomTabsCallbackStubProxy = false;
        this.AudioAttributesImplBaseParcelizer = false;
        this.ITrustedWebActivityCallback_Parcel = false;
        this.ITrustedWebActivityCallbackStub = false;
        this.INotificationSideChannel = C.TIME_UNSET;
        this.ITrustedWebActivityService_Parcel = C.TIME_UNSET;
        this.ITrustedWebActivityServiceStub = C.TIME_UNSET;
        this._CREATION = 0;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
        this.IPostMessageService_Parcel = this.ITrustedWebActivityCallbackDefault ? 1 : 0;
    }

    private void AudioAttributesImplApi21Parcelizer() {
        ITrustedWebActivityService_Parcel();
        this.MediaBrowserCompatConnectionCallback = null;
        this.ColorUtils = null;
        this.ICustomTabsCallback = null;
        this.ICustomTabsCallback_Parcel = null;
        this.IPostMessageServiceDefault = null;
        this.IPostMessageService = false;
        this._BOUNDARY = false;
        this.IEngagementSignalsCallbackStub = -1.0f;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
        this.ICustomTabsCallbackStub = false;
        this.IEngagementSignalsCallbackDefault = false;
        this.ICustomTabsServiceStub = false;
        this.ICustomTabsServiceDefault = false;
        this.ICustomTabsService_Parcel = false;
        this.ICustomTabsService = false;
        this.ICustomTabsServiceStubProxy = false;
        this.IEngagementSignalsCallback = false;
        this.ITrustedWebActivityCallback = false;
        this.ITrustedWebActivityCallbackDefault = false;
        this.IPostMessageService_Parcel = 0;
    }

    protected MediaCodecDecoderException IsEnabledMessageCompanion(Throwable th, MediaCodecInfo mediaCodecInfo) {
        return new MediaCodecDecoderException(th, mediaCodecInfo);
    }

    private boolean FlutterError(int i) throws ExoPlaybackException {
        FormatHolder formatHolderToggleMessage = ToggleMessage();
        this.INotificationSideChannelStub.FlutterError();
        int iColorUtils = ColorUtils(formatHolderToggleMessage, this.INotificationSideChannelStub, i | 4);
        if (iColorUtils == -5) {
            IsEnabledMessage(formatHolderToggleMessage);
            return true;
        }
        if (iColorUtils != -4 || (this.INotificationSideChannelStub.IsEnabledMessage & 4) != 4) {
            return false;
        }
        this.ITrustedWebActivityCallbackStubProxy = true;
        IconCompatParcelizer();
        return false;
    }

    @RequiresNonNull
    private boolean read() throws ExoPlaybackException {
        Assertions.FlutterError(this.ITrustedWebActivityServiceStubProxy == null);
        DrmSession drmSession = this.CoroutineDebuggingKt;
        CryptoConfig cryptoConfigIsEnabledMessageCompanion = drmSession.IsEnabledMessageCompanion();
        if (FrameworkCryptoConfig.ColorUtils && (cryptoConfigIsEnabledMessageCompanion instanceof FrameworkCryptoConfig)) {
            int iToggleMessage = drmSession.ToggleMessage();
            if (iToggleMessage == 1) {
                DrmSession.DrmSessionException drmSessionException = (DrmSession.DrmSessionException) Assertions.FlutterError(drmSession.ColorUtils());
                throw IsEnabledMessage(drmSessionException, this.ITrustedWebActivityServiceDefault, drmSessionException.IsEnabledMessage);
            }
            if (iToggleMessage != 4) {
                return false;
            }
        }
        if (cryptoConfigIsEnabledMessageCompanion == null) {
            return drmSession.ColorUtils() != null;
        }
        if (cryptoConfigIsEnabledMessageCompanion instanceof FrameworkCryptoConfig) {
            FrameworkCryptoConfig frameworkCryptoConfig = (FrameworkCryptoConfig) cryptoConfigIsEnabledMessageCompanion;
            try {
                this.ITrustedWebActivityServiceStubProxy = new MediaCrypto(frameworkCryptoConfig.ColorUtilsCompanion, frameworkCryptoConfig.IsEnabledMessage);
            } catch (MediaCryptoException e) {
                throw IsEnabledMessage(e, this.ITrustedWebActivityServiceDefault, PlaybackException.ERROR_CODE_DRM_SYSTEM_ERROR);
            }
        }
        return true;
    }

    private void IsEnabledMessage(MediaCrypto mediaCrypto, boolean z) throws DecoderInitializationException {
        int i;
        Format format = (Format) Assertions.FlutterError(this.ITrustedWebActivityServiceDefault);
        ArrayDeque<MediaCodecInfo> arrayDeque = null;
        byte b = 0;
        if (this.ColorUtils == null) {
            try {
                Format format2 = (Format) Assertions.FlutterError(this.ITrustedWebActivityServiceDefault);
                List<MediaCodecInfo> listFlutterError = FlutterError(this.INotificationSideChannelDefault, format2, z);
                if (listFlutterError.isEmpty() && z) {
                    listFlutterError = FlutterError(this.INotificationSideChannelDefault, format2, false);
                    if (!listFlutterError.isEmpty()) {
                        StringBuilder sb = new StringBuilder("Drm session requires secure decoder for ");
                        sb.append(format2.MediaBrowserCompatApi21Impl);
                        sb.append(", but no secure decoder available. Trying to proceed with ");
                        sb.append(listFlutterError);
                        sb.append(".");
                        Log.ColorUtils("MediaCodecRenderer", sb.toString());
                    }
                }
                ArrayDeque<MediaCodecInfo> arrayDeque2 = new ArrayDeque<>();
                this.ColorUtils = arrayDeque2;
                if (this.IPostMessageServiceStubProxy) {
                    arrayDeque2.addAll(listFlutterError);
                } else if (!listFlutterError.isEmpty()) {
                    this.ColorUtils.add(listFlutterError.get(0));
                }
                this.MediaBrowserCompatCallbackHandler = null;
            } catch (MediaCodecUtil.DecoderQueryException e) {
                throw new DecoderInitializationException(format, e, z, -49998);
            }
        }
        if (this.ColorUtils.isEmpty()) {
            throw new DecoderInitializationException(format, (Throwable) null, z, -49999);
        }
        ArrayDeque arrayDeque3 = (ArrayDeque) Assertions.FlutterError(this.ColorUtils);
        while (this.WakelockPlusApiCompanioncodec2 == null) {
            MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) Assertions.FlutterError((MediaCodecInfo) arrayDeque3.peekFirst());
            if (!ColorUtilsCompanion(mediaCodecInfo)) {
                return;
            }
            try {
                Format format3 = (Format) Assertions.FlutterError(this.ITrustedWebActivityServiceDefault);
                String str = mediaCodecInfo.WakelockPlusApi;
                float f = -1.0f;
                float fColorUtils = Util.ToggleMessage < 23 ? -1.0f : ColorUtils(this.MediaBrowserCompatCustomActionCallback, WakelockPlusApiCompanionExternalSyntheticLambda0());
                if (fColorUtils > this.FlutterError) {
                    f = fColorUtils;
                }
                FlutterError(format3);
                long jFlutterError = IsEnabledMessageCompanion().FlutterError();
                try {
                    MediaCodecAdapter.Configuration configurationColorUtils = ColorUtils(mediaCodecInfo, format3, mediaCrypto, f);
                    if (Util.ToggleMessage >= 31) {
                        Api31.ColorUtilsCompanion(configurationColorUtils, Messages_gKt());
                    }
                    try {
                        StringBuilder sb2 = new StringBuilder("createCodec:");
                        sb2.append(str);
                        TraceUtil.IsEnabledMessageCompanion(sb2.toString());
                        this.WakelockPlusApiCompanioncodec2 = this.ArtificialStackFrames.IsEnabledMessageCompanion(configurationColorUtils);
                        this.ITrustedWebActivityCallback = Util.ToggleMessage >= 21 && Api21.FlutterError(this.WakelockPlusApiCompanioncodec2, new MediaCodecRendererCodecAdapterListener(this, b));
                        TraceUtil.IsEnabledMessage();
                        long jFlutterError2 = IsEnabledMessageCompanion().FlutterError();
                        if (!mediaCodecInfo.IsEnabledMessage(format3)) {
                            Log.ColorUtils("MediaCodecRenderer", Util.IsEnabledMessage("Format exceeds selected codec's capabilities [%s, %s]", Format.ColorUtilsCompanion(format3), str));
                        }
                        this.ICustomTabsCallback = mediaCodecInfo;
                        this.IEngagementSignalsCallbackStub = f;
                        this.ICustomTabsCallback_Parcel = format3;
                        if (Util.ToggleMessage <= 25 && "OMX.Exynos.avc.dec.secure".equals(str) && (Util.Messages_gKt.startsWith("SM-T585") || Util.Messages_gKt.startsWith("SM-A510") || Util.Messages_gKt.startsWith("SM-A520") || Util.Messages_gKt.startsWith("SM-J700"))) {
                            i = 2;
                        } else {
                            i = (Util.ToggleMessage >= 24 || !(("OMX.Nvidia.h264.decode".equals(str) || "OMX.Nvidia.h264.decode.secure".equals(str)) && ("flounder".equals(Util.IsEnabledMessage) || "flounder_lte".equals(Util.IsEnabledMessage) || "grouper".equals(Util.IsEnabledMessage) || "tilapia".equals(Util.IsEnabledMessage)))) ? 0 : 1;
                        }
                        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = i;
                        this.ICustomTabsCallbackStub = Util.ToggleMessage < 21 && ((Format) Assertions.FlutterError(this.ICustomTabsCallback_Parcel)).INotificationSideChannelDefault.isEmpty() && "OMX.MTK.VIDEO.DECODER.AVC".equals(str);
                        this.IEngagementSignalsCallbackDefault = Util.ToggleMessage == 19 && Util.Messages_gKt.startsWith("SM-G800") && ("OMX.Exynos.avc.dec".equals(str) || "OMX.Exynos.avc.dec.secure".equals(str));
                        this.ICustomTabsServiceStub = Util.ToggleMessage == 29 && "c2.android.aac.decoder".equals(str);
                        this.ICustomTabsServiceDefault = (Util.ToggleMessage <= 23 && "OMX.google.vorbis.decoder".equals(str)) || (Util.ToggleMessage == 19 && (("hb2000".equals(Util.IsEnabledMessage) || "stvm8".equals(Util.IsEnabledMessage)) && ("OMX.amlogic.avc.decoder.awesome".equals(str) || "OMX.amlogic.avc.decoder.awesome.secure".equals(str))));
                        this.ICustomTabsService_Parcel = Util.ToggleMessage == 21 && "OMX.google.aac.decoder".equals(str);
                        this.ICustomTabsService = Util.ToggleMessage < 21 && "OMX.SEC.mp3.dec".equals(str) && "samsung".equals(Util.FlutterError) && (Util.IsEnabledMessage.startsWith("baffin") || Util.IsEnabledMessage.startsWith("grand") || Util.IsEnabledMessage.startsWith("fortuna") || Util.IsEnabledMessage.startsWith("gprimelte") || Util.IsEnabledMessage.startsWith("j2y18lte") || Util.IsEnabledMessage.startsWith("ms01"));
                        this.ICustomTabsServiceStubProxy = false;
                        String str2 = mediaCodecInfo.WakelockPlusApi;
                        this.IEngagementSignalsCallback = (Util.ToggleMessage <= 25 && "OMX.rk.video_decoder.avc".equals(str2)) || (Util.ToggleMessage <= 29 && ("OMX.broadcom.video_decoder.tunnel".equals(str2) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str2) || "OMX.bcm.vdec.avc.tunnel".equals(str2) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str2) || "OMX.bcm.vdec.hevc.tunnel".equals(str2) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str2))) || (("Amazon".equals(Util.FlutterError) && "AFTS".equals(Util.Messages_gKt) && mediaCodecInfo.WakelockPlusApiCompanion) || ITrustedWebActivityCallbackDefault());
                        if (WakelockPlusApiCompanionExternalSyntheticLambda1() == 2) {
                            this.ICustomTabsCallbackDefault = IsEnabledMessageCompanion().FlutterError() + 1000;
                        }
                        this.IsEnabledMessageCompanion.IsEnabledMessage++;
                        ColorUtils(str, jFlutterError2, jFlutterError2 - jFlutterError);
                    } catch (Throwable th) {
                        TraceUtil.IsEnabledMessage();
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                    StringBuilder sb3 = new StringBuilder("Failed to initialize decoder: ");
                    sb3.append(mediaCodecInfo);
                    Log.IsEnabledMessage("MediaCodecRenderer", sb3.toString(), e);
                    arrayDeque3.removeFirst();
                    DecoderInitializationException decoderInitializationException = new DecoderInitializationException(format, e, z, mediaCodecInfo);
                    ColorUtils(decoderInitializationException);
                    DecoderInitializationException decoderInitializationException2 = this.MediaBrowserCompatCallbackHandler;
                    if (decoderInitializationException2 == null) {
                        this.MediaBrowserCompatCallbackHandler = decoderInitializationException;
                    } else {
                        this.MediaBrowserCompatCallbackHandler = DecoderInitializationException.FlutterError(decoderInitializationException2, decoderInitializationException);
                    }
                    if (arrayDeque3.isEmpty()) {
                        throw this.MediaBrowserCompatCallbackHandler;
                    }
                }
            } catch (Exception e3) {
                e = e3;
            }
            arrayDeque = null;
        }
        this.ColorUtils = arrayDeque;
    }

    private void ColorUtils(Format format) {
        INotificationSideChannel_Parcel();
        String str = format.MediaBrowserCompatApi21Impl;
        if (MimeTypes.AUDIO_AAC.equals(str) || MimeTypes.AUDIO_MPEG.equals(str) || MimeTypes.AUDIO_OPUS.equals(str)) {
            BatchBuffer batchBuffer = this.Messages_gKt;
            Assertions.ColorUtilsCompanion(true);
            batchBuffer.WakelockPlusApi = 32;
        } else {
            BatchBuffer batchBuffer2 = this.Messages_gKt;
            Assertions.ColorUtilsCompanion(true);
            batchBuffer2.WakelockPlusApi = 1;
        }
        this.WakelockPlusApiCompanion = true;
    }

    private boolean Messages_gKt(long j) {
        return this.MediaBrowserCompatApi21Impl == C.TIME_UNSET || IsEnabledMessageCompanion().FlutterError() - j < this.MediaBrowserCompatApi21Impl;
    }

    private boolean INotificationSideChannelStub() throws ExoPlaybackException {
        MediaCodecAdapter mediaCodecAdapter = this.WakelockPlusApiCompanioncodec2;
        if (mediaCodecAdapter == null || this._CREATION == 2 || this.ITrustedWebActivityCallbackStubProxy) {
            return false;
        }
        MediaCodecAdapter mediaCodecAdapter2 = (MediaCodecAdapter) Assertions.FlutterError(mediaCodecAdapter);
        if (this.ITrustedWebActivityService < 0) {
            int iColorUtilsCompanion = mediaCodecAdapter2.ColorUtilsCompanion();
            this.ITrustedWebActivityService = iColorUtilsCompanion;
            if (iColorUtilsCompanion < 0) {
                return false;
            }
            this.ToggleMessageCompanion.IsEnabledMessageCompanion = mediaCodecAdapter2.IsEnabledMessage(iColorUtilsCompanion);
            this.ToggleMessageCompanion.FlutterError();
        }
        if (this._CREATION == 1) {
            if (!this.IEngagementSignalsCallback) {
                this.IEngagementSignalsCallback_Parcel = true;
                mediaCodecAdapter2.FlutterError(this.ITrustedWebActivityService, 0, 0L, 4);
                this.ITrustedWebActivityService = -1;
                this.ToggleMessageCompanion.IsEnabledMessageCompanion = null;
            }
            this._CREATION = 2;
            return false;
        }
        if (this.ICustomTabsCallbackStubProxy) {
            this.ICustomTabsCallbackStubProxy = false;
            ByteBuffer byteBuffer = (ByteBuffer) Assertions.FlutterError(this.ToggleMessageCompanion.IsEnabledMessageCompanion);
            byte[] bArr = IsEnabledMessage;
            byteBuffer.put(bArr);
            mediaCodecAdapter2.FlutterError(this.ITrustedWebActivityService, bArr.length, 0L, 0);
            this.ITrustedWebActivityService = -1;
            this.ToggleMessageCompanion.IsEnabledMessageCompanion = null;
            this.IEngagementSignalsCallbackStubProxy = true;
            return true;
        }
        if (this.IPostMessageService_Parcel == 1) {
            for (int i = 0; i < ((Format) Assertions.FlutterError(this.ICustomTabsCallback_Parcel)).INotificationSideChannelDefault.size(); i++) {
                ((ByteBuffer) Assertions.FlutterError(this.ToggleMessageCompanion.IsEnabledMessageCompanion)).put(this.ICustomTabsCallback_Parcel.INotificationSideChannelDefault.get(i));
            }
            this.IPostMessageService_Parcel = 2;
        }
        int iPosition = ((ByteBuffer) Assertions.FlutterError(this.ToggleMessageCompanion.IsEnabledMessageCompanion)).position();
        FormatHolder formatHolderToggleMessage = ToggleMessage();
        try {
            int iColorUtils = ColorUtils(formatHolderToggleMessage, this.ToggleMessageCompanion, 0);
            if (iColorUtils == -3) {
                if (ICustomTabsCallbackDefault()) {
                    this.ITrustedWebActivityService_Parcel = this.INotificationSideChannel;
                }
                return false;
            }
            if (iColorUtils == -5) {
                if (this.IPostMessageService_Parcel == 2) {
                    this.ToggleMessageCompanion.FlutterError();
                    this.IPostMessageService_Parcel = 1;
                }
                IsEnabledMessage(formatHolderToggleMessage);
                return true;
            }
            if ((this.ToggleMessageCompanion.IsEnabledMessage & 4) == 4) {
                this.ITrustedWebActivityService_Parcel = this.INotificationSideChannel;
                if (this.IPostMessageService_Parcel == 2) {
                    this.ToggleMessageCompanion.FlutterError();
                    this.IPostMessageService_Parcel = 1;
                }
                this.ITrustedWebActivityCallbackStubProxy = true;
                if (!this.IEngagementSignalsCallbackStubProxy) {
                    IconCompatParcelizer();
                    return false;
                }
                try {
                    if (!this.IEngagementSignalsCallback) {
                        this.IEngagementSignalsCallback_Parcel = true;
                        mediaCodecAdapter2.FlutterError(this.ITrustedWebActivityService, 0, 0L, 4);
                        this.ITrustedWebActivityService = -1;
                        this.ToggleMessageCompanion.IsEnabledMessageCompanion = null;
                    }
                    return false;
                } catch (MediaCodec.CryptoException e) {
                    throw IsEnabledMessage(e, this.ITrustedWebActivityServiceDefault, Util.ColorUtils(e.getErrorCode()));
                }
            }
            if (!this.IEngagementSignalsCallbackStubProxy && (this.ToggleMessageCompanion.IsEnabledMessage & 1) != 1) {
                this.ToggleMessageCompanion.FlutterError();
                if (this.IPostMessageService_Parcel == 2) {
                    this.IPostMessageService_Parcel = 1;
                }
                return true;
            }
            boolean zIsEnabledMessageCompanion = this.ToggleMessageCompanion.IsEnabledMessageCompanion();
            if (zIsEnabledMessageCompanion) {
                CryptoInfo cryptoInfo = this.ToggleMessageCompanion.ColorUtils;
                if (iPosition != 0) {
                    if (cryptoInfo.ToggleMessageCompanion == null) {
                        int[] iArr = new int[1];
                        cryptoInfo.ToggleMessageCompanion = iArr;
                        cryptoInfo.IsEnabledMessageCompanion.numBytesOfClearData = iArr;
                    }
                    int[] iArr2 = cryptoInfo.ToggleMessageCompanion;
                    iArr2[0] = iArr2[0] + iPosition;
                }
            }
            if (this.ICustomTabsCallbackStub && !zIsEnabledMessageCompanion) {
                NalUnitUtil.IsEnabledMessageCompanion((ByteBuffer) Assertions.FlutterError(this.ToggleMessageCompanion.IsEnabledMessageCompanion));
                if (((ByteBuffer) Assertions.FlutterError(this.ToggleMessageCompanion.IsEnabledMessageCompanion)).position() == 0) {
                    return true;
                }
                this.ICustomTabsCallbackStub = false;
            }
            long j = this.ToggleMessageCompanion.ToggleMessage;
            if (this.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21) {
                if (!this.MediaBrowserCompat.isEmpty()) {
                    this.MediaBrowserCompat.peekLast().ColorUtilsCompanion.IsEnabledMessage(j, (Format) Assertions.FlutterError(this.ITrustedWebActivityServiceDefault));
                } else {
                    this.IconCompatParcelizer.ColorUtilsCompanion.IsEnabledMessage(j, (Format) Assertions.FlutterError(this.ITrustedWebActivityServiceDefault));
                }
                this.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21 = false;
            }
            this.INotificationSideChannel = Math.max(this.INotificationSideChannel, j);
            if (ICustomTabsCallbackDefault() || (this.ToggleMessageCompanion.IsEnabledMessage & 536870912) == 536870912) {
                this.ITrustedWebActivityService_Parcel = this.INotificationSideChannel;
            }
            DecoderInputBuffer decoderInputBuffer = this.ToggleMessageCompanion;
            ByteBuffer byteBuffer2 = decoderInputBuffer.IsEnabledMessageCompanion;
            if (byteBuffer2 != null) {
                byteBuffer2.flip();
            }
            ByteBuffer byteBuffer3 = decoderInputBuffer.FlutterError;
            if (byteBuffer3 != null) {
                byteBuffer3.flip();
            }
            if ((this.ToggleMessageCompanion.IsEnabledMessage & 268435456) == 268435456) {
                FlutterError(this.ToggleMessageCompanion);
            }
            IsEnabledMessage(this.ToggleMessageCompanion);
            int iColorUtils2 = ColorUtils(this.ToggleMessageCompanion);
            try {
                if (zIsEnabledMessageCompanion) {
                    ((MediaCodecAdapter) Assertions.FlutterError(mediaCodecAdapter2)).FlutterError(this.ITrustedWebActivityService, this.ToggleMessageCompanion.ColorUtils, j, iColorUtils2);
                } else {
                    ((MediaCodecAdapter) Assertions.FlutterError(mediaCodecAdapter2)).FlutterError(this.ITrustedWebActivityService, ((ByteBuffer) Assertions.FlutterError(this.ToggleMessageCompanion.IsEnabledMessageCompanion)).limit(), j, iColorUtils2);
                }
                this.ITrustedWebActivityService = -1;
                this.ToggleMessageCompanion.IsEnabledMessageCompanion = null;
                this.IEngagementSignalsCallbackStubProxy = true;
                this.IPostMessageService_Parcel = 0;
                this.IsEnabledMessageCompanion.WakelockPlusApiCompanion++;
                return true;
            } catch (MediaCodec.CryptoException e2) {
                throw IsEnabledMessage(e2, this.ITrustedWebActivityServiceDefault, Util.ColorUtils(e2.getErrorCode()));
            }
        } catch (DecoderInputBuffer.InsufficientCapacityException e3) {
            ColorUtils(e3);
            FlutterError(0);
            try {
                ((MediaCodecAdapter) Assertions.IsEnabledMessageCompanion(this.WakelockPlusApiCompanioncodec2)).ColorUtils();
                return true;
            } finally {
                ITrustedWebActivityService_Parcel();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x0139  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public androidx.media3.exoplayer.DecoderReuseEvaluation IsEnabledMessage(androidx.media3.exoplayer.FormatHolder r13) throws androidx.media3.exoplayer.ExoPlaybackException {
        /*
            Method dump skipped, instruction units count: 426
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.mediacodec.MediaCodecRenderer.IsEnabledMessage(androidx.media3.exoplayer.FormatHolder):androidx.media3.exoplayer.DecoderReuseEvaluation");
    }

    public void IsEnabledMessage(long j) {
        this.ITrustedWebActivityServiceStub = j;
        while (!this.MediaBrowserCompat.isEmpty() && j >= this.MediaBrowserCompat.peek().FlutterError) {
            OutputStreamInfo outputStreamInfo = (OutputStreamInfo) Assertions.FlutterError(this.MediaBrowserCompat.poll());
            this.IconCompatParcelizer = outputStreamInfo;
            if (outputStreamInfo.IsEnabledMessage != C.TIME_UNSET) {
                this.INotificationSideChannelStubProxy = true;
                ColorUtils(outputStreamInfo.IsEnabledMessage);
            }
            IEngagementSignalsCallbackStubProxy();
        }
    }

    protected DecoderReuseEvaluation ColorUtilsCompanion(MediaCodecInfo mediaCodecInfo, Format format, Format format2) {
        return new DecoderReuseEvaluation(mediaCodecInfo.WakelockPlusApi, format, format2, 0, 1);
    }

    @Override // androidx.media3.exoplayer.Renderer
    public boolean IEngagementSignalsCallback_Parcel() {
        return this.ITrustedWebActivityServiceDefault != null && (_CREATION() || this.AudioAttributesImplApi26Parcelizer >= 0 || (this.ICustomTabsCallbackDefault != C.TIME_UNSET && IsEnabledMessageCompanion().FlutterError() < this.ICustomTabsCallbackDefault));
    }

    private boolean ToggleMessageCompanion(Format format) throws ExoPlaybackException {
        if (Util.ToggleMessage >= 23 && this.WakelockPlusApiCompanioncodec2 != null && this.WakelockPlusApiCompanionExternalSyntheticLambda0 != 3 && WakelockPlusApiCompanionExternalSyntheticLambda1() != 0) {
            float f = this.MediaBrowserCompatCustomActionCallback;
            float fColorUtils = ColorUtils(f, WakelockPlusApiCompanionExternalSyntheticLambda0());
            float f2 = this.IEngagementSignalsCallbackStub;
            if (f2 == fColorUtils) {
                return true;
            }
            if (fColorUtils == -1.0f) {
                if (this.IEngagementSignalsCallbackStubProxy) {
                    this._CREATION = 1;
                    this.WakelockPlusApiCompanionExternalSyntheticLambda0 = 3;
                    return false;
                }
                ITrustedWebActivityServiceStubProxy();
                INotificationSideChannelDefault();
                return false;
            }
            if (f2 == -1.0f && fColorUtils <= this.FlutterError) {
                return true;
            }
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", fColorUtils);
            ((MediaCodecAdapter) Assertions.FlutterError(this.WakelockPlusApiCompanioncodec2)).ColorUtils(bundle);
            this.IEngagementSignalsCallbackStub = fColorUtils;
        }
        return true;
    }

    private boolean RemoteActionCompatParcelizer() throws ExoPlaybackException {
        if (this.IEngagementSignalsCallbackStubProxy) {
            this._CREATION = 1;
            if (this.IEngagementSignalsCallbackDefault || this.ICustomTabsServiceDefault) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda0 = 3;
                return false;
            }
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = 2;
        } else {
            AudioAttributesCompatParcelizer();
        }
        return true;
    }

    private boolean IsEnabledMessageCompanion(long j, long j2) throws ExoPlaybackException {
        boolean z;
        boolean z2;
        boolean zIsEnabledMessage;
        int iColorUtilsCompanion;
        MediaCodecAdapter mediaCodecAdapter = (MediaCodecAdapter) Assertions.FlutterError(this.WakelockPlusApiCompanioncodec2);
        if (this.AudioAttributesImplApi26Parcelizer < 0) {
            if (this.ICustomTabsService_Parcel && this.IEngagementSignalsCallback_Parcel) {
                try {
                    iColorUtilsCompanion = mediaCodecAdapter.ColorUtilsCompanion(this.read);
                } catch (IllegalStateException unused) {
                    IconCompatParcelizer();
                    if (this.write) {
                        ITrustedWebActivityServiceStubProxy();
                    }
                    return false;
                }
            } else {
                iColorUtilsCompanion = mediaCodecAdapter.ColorUtilsCompanion(this.read);
            }
            if (iColorUtilsCompanion < 0) {
                if (iColorUtilsCompanion == -2) {
                    this._BOUNDARY = true;
                    MediaFormat mediaFormatIsEnabledMessage = ((MediaCodecAdapter) Assertions.FlutterError(this.WakelockPlusApiCompanioncodec2)).IsEnabledMessage();
                    if (this.WakelockPlusApiCompanionExternalSyntheticLambda1 != 0 && mediaFormatIsEnabledMessage.getInteger("width") == 32 && mediaFormatIsEnabledMessage.getInteger("height") == 32) {
                        this.AudioAttributesImplBaseParcelizer = true;
                    } else {
                        if (this.ICustomTabsServiceStubProxy) {
                            mediaFormatIsEnabledMessage.setInteger("channel-count", 1);
                        }
                        this.IPostMessageServiceDefault = mediaFormatIsEnabledMessage;
                        this.IPostMessageService = true;
                    }
                    return true;
                }
                if (this.IEngagementSignalsCallback && (this.ITrustedWebActivityCallbackStubProxy || this._CREATION == 2)) {
                    IconCompatParcelizer();
                }
                return false;
            }
            if (this.AudioAttributesImplBaseParcelizer) {
                this.AudioAttributesImplBaseParcelizer = false;
                mediaCodecAdapter.ColorUtils(iColorUtilsCompanion, false);
                return true;
            }
            if (this.read.size == 0 && (this.read.flags & 4) != 0) {
                IconCompatParcelizer();
                return false;
            }
            this.AudioAttributesImplApi26Parcelizer = iColorUtilsCompanion;
            ByteBuffer byteBufferColorUtils = mediaCodecAdapter.ColorUtils(iColorUtilsCompanion);
            this.RemoteActionCompatParcelizer = byteBufferColorUtils;
            if (byteBufferColorUtils != null) {
                byteBufferColorUtils.position(this.read.offset);
                this.RemoteActionCompatParcelizer.limit(this.read.offset + this.read.size);
            }
            if (this.ICustomTabsService && this.read.presentationTimeUs == 0 && (this.read.flags & 4) != 0 && this.INotificationSideChannel != C.TIME_UNSET) {
                this.read.presentationTimeUs = this.ITrustedWebActivityService_Parcel;
            }
            this.ITrustedWebActivityCallback_Parcel = this.read.presentationTimeUs < WakelockPlusApiCompanion();
            long j3 = this.ITrustedWebActivityService_Parcel;
            this.ITrustedWebActivityCallbackStub = j3 != C.TIME_UNSET && j3 <= this.read.presentationTimeUs;
            FlutterError(this.read.presentationTimeUs);
        }
        if (this.ICustomTabsService_Parcel && this.IEngagementSignalsCallback_Parcel) {
            try {
                z = false;
                z2 = true;
                try {
                    zIsEnabledMessage = IsEnabledMessage(j, j2, mediaCodecAdapter, this.RemoteActionCompatParcelizer, this.AudioAttributesImplApi26Parcelizer, this.read.flags, 1, this.read.presentationTimeUs, this.ITrustedWebActivityCallback_Parcel, this.ITrustedWebActivityCallbackStub, (Format) Assertions.FlutterError(this.AudioAttributesCompatParcelizer));
                } catch (IllegalStateException unused2) {
                    IconCompatParcelizer();
                    if (this.write) {
                        ITrustedWebActivityServiceStubProxy();
                    }
                    return z;
                }
            } catch (IllegalStateException unused3) {
                z = false;
            }
        } else {
            z = false;
            z2 = true;
            zIsEnabledMessage = IsEnabledMessage(j, j2, mediaCodecAdapter, this.RemoteActionCompatParcelizer, this.AudioAttributesImplApi26Parcelizer, this.read.flags, 1, this.read.presentationTimeUs, this.ITrustedWebActivityCallback_Parcel, this.ITrustedWebActivityCallbackStub, (Format) Assertions.FlutterError(this.AudioAttributesCompatParcelizer));
        }
        if (zIsEnabledMessage) {
            IsEnabledMessage(this.read.presentationTimeUs);
            boolean z3 = (this.read.flags & 4) != 0 ? z2 : z;
            this.AudioAttributesImplApi26Parcelizer = -1;
            this.RemoteActionCompatParcelizer = null;
            if (!z3) {
                return z2;
            }
            IconCompatParcelizer();
        }
        return z;
    }

    private void IconCompatParcelizer() throws ExoPlaybackException {
        int i = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        if (i == 1) {
            try {
                ((MediaCodecAdapter) Assertions.IsEnabledMessageCompanion(this.WakelockPlusApiCompanioncodec2)).ColorUtils();
                return;
            } finally {
            }
        }
        if (i == 2) {
            try {
                ((MediaCodecAdapter) Assertions.IsEnabledMessageCompanion(this.WakelockPlusApiCompanioncodec2)).ColorUtils();
                ITrustedWebActivityService_Parcel();
                AudioAttributesCompatParcelizer();
                return;
            } finally {
            }
        }
        if (i != 3) {
            this.write = true;
            IPostMessageServiceStubProxy();
        } else {
            ITrustedWebActivityServiceStubProxy();
            INotificationSideChannelDefault();
        }
    }

    protected final long ITrustedWebActivityServiceDefault() {
        return this.IconCompatParcelizer.IsEnabledMessage;
    }

    protected final long ITrustedWebActivityCallback_Parcel() {
        return this.IconCompatParcelizer.ColorUtils;
    }

    private void AudioAttributesCompatParcelizer() throws ExoPlaybackException {
        CryptoConfig cryptoConfigIsEnabledMessageCompanion = ((DrmSession) Assertions.FlutterError(this.MediaBrowserCompatItemCallback)).IsEnabledMessageCompanion();
        if (cryptoConfigIsEnabledMessageCompanion instanceof FrameworkCryptoConfig) {
            try {
                ((MediaCrypto) Assertions.FlutterError(this.ITrustedWebActivityServiceStubProxy)).setMediaDrmSession(((FrameworkCryptoConfig) cryptoConfigIsEnabledMessageCompanion).IsEnabledMessage);
            } catch (MediaCryptoException e) {
                throw IsEnabledMessage(e, this.ITrustedWebActivityServiceDefault, PlaybackException.ERROR_CODE_DRM_SYSTEM_ERROR);
            }
        }
        DrmSession drmSession = this.MediaBrowserCompatItemCallback;
        DrmSession.CC.IsEnabledMessageCompanion(this.CoroutineDebuggingKt, drmSession);
        this.CoroutineDebuggingKt = drmSession;
        this._CREATION = 0;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0324  */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [boolean, byte, int] */
    /* JADX WARN: Type inference failed for: r11v1, types: [int] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r14v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r23v0, types: [androidx.media3.exoplayer.BaseRenderer, androidx.media3.exoplayer.mediacodec.MediaCodecRenderer] */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [int] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11, types: [int] */
    /* JADX WARN: Type inference failed for: r5v26 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean FlutterError(long r24, long r26) throws androidx.media3.exoplayer.ExoPlaybackException {
        /*
            Method dump skipped, instruction units count: 865
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.mediacodec.MediaCodecRenderer.FlutterError(long, long):boolean");
    }

    private boolean IsEnabledMessage(long j, long j2) {
        Format format;
        return j2 < j && !((format = this.AudioAttributesCompatParcelizer) != null && Objects.equals(format.MediaBrowserCompatApi21Impl, MimeTypes.AUDIO_OPUS) && OpusUtil.FlutterError(j, j2));
    }

    static final class OutputStreamInfo {
        public static final OutputStreamInfo IsEnabledMessageCompanion = new OutputStreamInfo(C.TIME_UNSET, C.TIME_UNSET, C.TIME_UNSET);
        public final long ColorUtils;
        public final TimedValueQueue<Format> ColorUtilsCompanion = new TimedValueQueue<>();
        public final long FlutterError;
        public final long IsEnabledMessage;

        public OutputStreamInfo(long j, long j2, long j3) {
            this.FlutterError = j;
            this.ColorUtils = j2;
            this.IsEnabledMessage = j3;
        }
    }

    static final class Api21 {
        private Api21() {
        }

        public static boolean FlutterError(MediaCodecAdapter mediaCodecAdapter, MediaCodecRendererCodecAdapterListener mediaCodecRendererCodecAdapterListener) {
            return mediaCodecAdapter.IsEnabledMessage(mediaCodecRendererCodecAdapterListener);
        }
    }

    static final class Api31 {
        private Api31() {
        }

        public static void ColorUtilsCompanion(MediaCodecAdapter.Configuration configuration, PlayerId playerId) {
            LogSessionId logSessionId = ((PlayerId.LogSessionIdApi31) Assertions.FlutterError(playerId.ColorUtilsCompanion)).ColorUtilsCompanion;
            if (logSessionId.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            configuration.IsEnabledMessage.setString("log-session-id", logSessionId.getStringId());
        }
    }

    final class MediaCodecRendererCodecAdapterListener implements MediaCodecAdapter.OnBufferAvailableListener {
        private MediaCodecRendererCodecAdapterListener() {
        }

        /* synthetic */ MediaCodecRendererCodecAdapterListener(MediaCodecRenderer mediaCodecRenderer, byte b) {
            this();
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter.OnBufferAvailableListener
        public final void FlutterError() {
            if (MediaCodecRenderer.this.MediaBrowserCompatCustomActionResultReceiver != null) {
                MediaCodecRenderer.this.MediaBrowserCompatCustomActionResultReceiver.IsEnabledMessageCompanion();
            }
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter.OnBufferAvailableListener
        public final void IsEnabledMessage() {
            if (MediaCodecRenderer.this.MediaBrowserCompatCustomActionResultReceiver != null) {
                MediaCodecRenderer.this.MediaBrowserCompatCustomActionResultReceiver.IsEnabledMessageCompanion();
            }
        }
    }

    public final void ColorUtilsCompanion(ExoPlaybackException exoPlaybackException) {
        this.MediaBrowserCompatConnectionCallback = exoPlaybackException;
    }

    public final void INotificationSideChannelStubProxy() {
        this.AudioAttributesImplApi21Parcelizer = true;
    }

    @Override // androidx.media3.exoplayer.Renderer
    public boolean IPostMessageServiceDefault() {
        return this.write;
    }

    protected final boolean ITrustedWebActivityServiceStub() {
        return this.WakelockPlusApiCompanion;
    }

    public final Renderer.WakeupListener INotificationSideChannel() {
        return this.MediaBrowserCompatCustomActionResultReceiver;
    }

    protected final float ITrustedWebActivityCallbackStubProxy() {
        return this.IPostMessageServiceStub;
    }

    protected final long ITrustedWebActivityCallbackStub() {
        return this.ITrustedWebActivityService_Parcel;
    }

    protected final MediaFormat ITrustedWebActivityService() {
        return this.IPostMessageServiceDefault;
    }

    protected final MediaCodecInfo IPostMessageService_Parcel() {
        return this.ICustomTabsCallback;
    }

    public final MediaCodecAdapter ITrustedWebActivityCallback() {
        return this.WakelockPlusApiCompanioncodec2;
    }
}
