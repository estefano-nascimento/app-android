package androidx.media3.exoplayer.text;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.media3.common.Format;
import androidx.media3.common.text.CueGroup;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.BaseRenderer;
import androidx.media3.exoplayer.FormatHolder;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.extractor.text.CueDecoder;
import androidx.media3.extractor.text.Subtitle;
import androidx.media3.extractor.text.SubtitleDecoder;
import androidx.media3.extractor.text.SubtitleDecoderException;
import androidx.media3.extractor.text.SubtitleInputBuffer;
import androidx.media3.extractor.text.SubtitleOutputBuffer;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import com.google.common.collect.ImmutableList;
import java.util.Objects;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import org.checkerframework.dataflow.qual.SideEffectFree;

/* JADX INFO: loaded from: classes6.dex */
public final class TextRenderer extends BaseRenderer implements Handler.Callback {
    private int ArtificialStackFrames;
    private CuesResolver ColorUtils;
    private SubtitleDecoder CoroutineDebuggingKt;
    public long FlutterError;
    private long ICustomTabsCallback;
    private SubtitleOutputBuffer ICustomTabsCallbackDefault;
    private final SubtitleDecoderFactory ICustomTabsCallbackStub;
    private boolean ICustomTabsCallbackStubProxy;
    private final CueDecoder IsEnabledMessage;
    private final DecoderInputBuffer IsEnabledMessageCompanion;
    private boolean Messages_gKt;
    private int ToggleMessage;
    private final FormatHolder ToggleMessageCompanion;
    private boolean WakelockPlusApi;
    private SubtitleInputBuffer WakelockPlusApiCodec;
    private long WakelockPlusApiCompanion;
    private SubtitleOutputBuffer WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final TextOutput WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final Handler WakelockPlusApiCompanioncodec2;
    private Format _BOUNDARY;
    private boolean _CREATION;

    @Override // androidx.media3.exoplayer.Renderer
    public final boolean IEngagementSignalsCallback_Parcel() {
        return true;
    }

    public TextRenderer(TextOutput textOutput, Looper looper) {
        this(textOutput, looper, SubtitleDecoderFactory.ColorUtilsCompanion);
    }

    private TextRenderer(TextOutput textOutput, Looper looper, SubtitleDecoderFactory subtitleDecoderFactory) {
        super(3);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = (TextOutput) Assertions.FlutterError(textOutput);
        this.WakelockPlusApiCompanioncodec2 = looper == null ? null : Util.FlutterError(looper, this);
        this.ICustomTabsCallbackStub = subtitleDecoderFactory;
        this.IsEnabledMessage = new CueDecoder();
        this.IsEnabledMessageCompanion = new DecoderInputBuffer(1);
        this.ToggleMessageCompanion = new FormatHolder();
        this.FlutterError = C.TIME_UNSET;
        this.ICustomTabsCallback = C.TIME_UNSET;
        this.WakelockPlusApiCompanion = C.TIME_UNSET;
        this.WakelockPlusApi = false;
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final void ColorUtilsCompanion(Format[] formatArr, long j, long j2, MediaSource.MediaPeriodId mediaPeriodId) {
        CuesResolver replacingCuesResolver;
        this.ICustomTabsCallback = j2;
        Format format = formatArr[0];
        this._BOUNDARY = format;
        if (!Objects.equals(format.MediaBrowserCompatApi21Impl, "application/x-media3-cues")) {
            IEngagementSignalsCallbackStubProxy();
            if (this.CoroutineDebuggingKt != null) {
                this.ToggleMessage = 1;
                return;
            } else {
                IPostMessageService_Parcel();
                return;
            }
        }
        if (this._BOUNDARY.IPostMessageServiceStubProxy == 1) {
            replacingCuesResolver = new MergingCuesResolver();
        } else {
            replacingCuesResolver = new ReplacingCuesResolver();
        }
        this.ColorUtils = replacingCuesResolver;
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final void ColorUtils(long j, boolean z) {
        this.WakelockPlusApiCompanion = j;
        CuesResolver cuesResolver = this.ColorUtils;
        if (cuesResolver != null) {
            cuesResolver.ColorUtilsCompanion();
        }
        IPostMessageServiceStub();
        this.Messages_gKt = false;
        this._CREATION = false;
        this.FlutterError = C.TIME_UNSET;
        Format format = this._BOUNDARY;
        if (format == null || Objects.equals(format.MediaBrowserCompatApi21Impl, "application/x-media3-cues")) {
            return;
        }
        if (this.ToggleMessage != 0) {
            ITrustedWebActivityCallback();
            return;
        }
        IPostMessageServiceStubProxy();
        SubtitleDecoder subtitleDecoder = (SubtitleDecoder) Assertions.FlutterError(this.CoroutineDebuggingKt);
        subtitleDecoder.IsEnabledMessage();
        subtitleDecoder.FlutterError(WakelockPlusApiCompanion());
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final void CoroutineDebuggingKt() {
        this._BOUNDARY = null;
        this.FlutterError = C.TIME_UNSET;
        IPostMessageServiceStub();
        this.ICustomTabsCallback = C.TIME_UNSET;
        this.WakelockPlusApiCompanion = C.TIME_UNSET;
        if (this.CoroutineDebuggingKt != null) {
            IPostMessageServiceStubProxy();
            ((SubtitleDecoder) Assertions.FlutterError(this.CoroutineDebuggingKt)).FlutterError();
            this.CoroutineDebuggingKt = null;
            this.ToggleMessage = 0;
        }
    }

    private void IPostMessageServiceStubProxy() {
        this.WakelockPlusApiCodec = null;
        this.ArtificialStackFrames = -1;
        SubtitleOutputBuffer subtitleOutputBuffer = this.ICustomTabsCallbackDefault;
        if (subtitleOutputBuffer != null) {
            subtitleOutputBuffer.ColorUtilsCompanion();
            this.ICustomTabsCallbackDefault = null;
        }
        SubtitleOutputBuffer subtitleOutputBuffer2 = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        if (subtitleOutputBuffer2 != null) {
            subtitleOutputBuffer2.ColorUtilsCompanion();
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = null;
        }
    }

    private void IPostMessageService_Parcel() {
        this.ICustomTabsCallbackStubProxy = true;
        SubtitleDecoder subtitleDecoderColorUtilsCompanion = this.ICustomTabsCallbackStub.ColorUtilsCompanion((Format) Assertions.FlutterError(this._BOUNDARY));
        this.CoroutineDebuggingKt = subtitleDecoderColorUtilsCompanion;
        subtitleDecoderColorUtilsCompanion.FlutterError(WakelockPlusApiCompanion());
    }

    private long ITrustedWebActivityCallbackDefault() {
        if (this.ArtificialStackFrames == -1) {
            return Long.MAX_VALUE;
        }
        Assertions.FlutterError(this.ICustomTabsCallbackDefault);
        if (this.ArtificialStackFrames >= ((Subtitle) Assertions.FlutterError(this.ICustomTabsCallbackDefault.WakelockPlusApi)).IsEnabledMessage()) {
            return Long.MAX_VALUE;
        }
        SubtitleOutputBuffer subtitleOutputBuffer = this.ICustomTabsCallbackDefault;
        return ((Subtitle) Assertions.FlutterError(subtitleOutputBuffer.WakelockPlusApi)).IsEnabledMessage(this.ArtificialStackFrames) + subtitleOutputBuffer.ToggleMessage;
    }

    private void IsEnabledMessageCompanion(CueGroup cueGroup) {
        Handler handler = this.WakelockPlusApiCompanioncodec2;
        if (handler != null) {
            handler.obtainMessage(1, cueGroup).sendToTarget();
        } else {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.FlutterError(cueGroup.ColorUtilsCompanion);
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtilsCompanion(cueGroup);
        }
    }

    private void IPostMessageServiceStub() {
        CueGroup cueGroup = new CueGroup(ImmutableList.of(), FlutterError(this.WakelockPlusApiCompanion));
        Handler handler = this.WakelockPlusApiCompanioncodec2;
        if (handler != null) {
            handler.obtainMessage(1, cueGroup).sendToTarget();
        } else {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.FlutterError(cueGroup.ColorUtilsCompanion);
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtilsCompanion(cueGroup);
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            CueGroup cueGroup = (CueGroup) message.obj;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.FlutterError(cueGroup.ColorUtilsCompanion);
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtilsCompanion(cueGroup);
            return true;
        }
        throw new IllegalStateException();
    }

    private void FlutterError(SubtitleDecoderException subtitleDecoderException) {
        StringBuilder sb = new StringBuilder("Subtitle decoding failed. streamFormat=");
        sb.append(this._BOUNDARY);
        Log.ColorUtilsCompanion("TextRenderer", sb.toString(), subtitleDecoderException);
        IPostMessageServiceStub();
        IPostMessageServiceStubProxy();
        ((SubtitleDecoder) Assertions.FlutterError(this.CoroutineDebuggingKt)).FlutterError();
        this.CoroutineDebuggingKt = null;
        this.ToggleMessage = 0;
        IPostMessageService_Parcel();
    }

    @SideEffectFree
    private long FlutterError(long j) {
        Assertions.FlutterError(j != C.TIME_UNSET);
        Assertions.FlutterError(this.ICustomTabsCallback != C.TIME_UNSET);
        return j - this.ICustomTabsCallback;
    }

    @RequiresNonNull
    private void IEngagementSignalsCallbackStubProxy() {
        boolean z = this.WakelockPlusApi || Objects.equals(this._BOUNDARY.MediaBrowserCompatApi21Impl, MimeTypes.APPLICATION_CEA608) || Objects.equals(this._BOUNDARY.MediaBrowserCompatApi21Impl, MimeTypes.APPLICATION_MP4CEA608) || Objects.equals(this._BOUNDARY.MediaBrowserCompatApi21Impl, MimeTypes.APPLICATION_CEA708);
        StringBuilder sb = new StringBuilder("Legacy decoding is disabled, can't handle ");
        sb.append(this._BOUNDARY.MediaBrowserCompatApi21Impl);
        sb.append(" samples (expected application/x-media3-cues).");
        Assertions.ColorUtilsCompanion(z, sb.toString());
    }

    private void ITrustedWebActivityCallback() {
        IPostMessageServiceStubProxy();
        ((SubtitleDecoder) Assertions.FlutterError(this.CoroutineDebuggingKt)).FlutterError();
        this.CoroutineDebuggingKt = null;
        this.ToggleMessage = 0;
        IPostMessageService_Parcel();
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01bd  */
    @Override // androidx.media3.exoplayer.Renderer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ColorUtilsCompanion(long r11, long r13) {
        /*
            Method dump skipped, instruction units count: 602
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.text.TextRenderer.ColorUtilsCompanion(long, long):void");
    }

    @Override // androidx.media3.exoplayer.RendererCapabilities
    public final int IsEnabledMessage(Format format) {
        if (Objects.equals(format.MediaBrowserCompatApi21Impl, "application/x-media3-cues") || this.ICustomTabsCallbackStub.FlutterError(format)) {
            return RendererCapabilities.CC.ColorUtilsCompanion(format.ITrustedWebActivityCallback == 0 ? 4 : 2);
        }
        if (androidx.media3.common.MimeTypes.ToggleMessage(format.MediaBrowserCompatApi21Impl)) {
            return RendererCapabilities.CC.ColorUtilsCompanion(1);
        }
        return RendererCapabilities.CC.ColorUtilsCompanion(0);
    }

    @Override // androidx.media3.exoplayer.Renderer
    public final boolean IPostMessageServiceDefault() {
        return this._CREATION;
    }

    @Override // androidx.media3.exoplayer.Renderer, androidx.media3.exoplayer.RendererCapabilities
    public final String IPostMessageService() {
        return "TextRenderer";
    }
}
