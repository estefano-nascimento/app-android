package androidx.media3.exoplayer;

import androidx.media3.common.Format;
import androidx.media3.common.VideoSize;
import androidx.media3.exoplayer.RendererCapabilitiesList;
import androidx.media3.exoplayer.audio.AudioRendererEventListener;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.video.VideoRendererEventListener;

/* JADX INFO: loaded from: classes6.dex */
public final class DefaultRendererCapabilitiesList implements RendererCapabilitiesList {
    private final Renderer[] ColorUtils;

    @Override // androidx.media3.exoplayer.RendererCapabilitiesList
    public final RendererCapabilities[] IsEnabledMessageCompanion() {
        RendererCapabilities[] rendererCapabilitiesArr = new RendererCapabilities[this.ColorUtils.length];
        int i = 0;
        while (true) {
            Renderer[] rendererArr = this.ColorUtils;
            if (i >= rendererArr.length) {
                return rendererCapabilitiesArr;
            }
            rendererCapabilitiesArr[i] = rendererArr[i].IsEnabledMessage();
            i++;
        }
    }

    @Override // androidx.media3.exoplayer.RendererCapabilitiesList
    public final int ColorUtilsCompanion() {
        return this.ColorUtils.length;
    }

    public static final class Factory implements RendererCapabilitiesList.Factory {
        static /* synthetic */ void ColorUtils() {
        }

        static /* synthetic */ void IsEnabledMessage() {
        }

        /* JADX INFO: renamed from: androidx.media3.exoplayer.DefaultRendererCapabilitiesList$Factory$2, reason: invalid class name */
        class AnonymousClass2 implements AudioRendererEventListener {
            @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
            public final /* synthetic */ void FlutterError(boolean z) {
                AudioRendererEventListener.CC.WakelockPlusApiCompanionExternalSyntheticLambda0();
            }

            @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
            public final /* synthetic */ void IsEnabledMessage(int i, long j, long j2) {
                AudioRendererEventListener.CC.ArtificialStackFrames();
            }

            @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
            public final /* synthetic */ void IsEnabledMessageCompanion(AudioSink.AudioTrackConfig audioTrackConfig) {
                AudioRendererEventListener.CC.ToggleMessage();
            }

            @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
            public final /* synthetic */ void FlutterError(AudioSink.AudioTrackConfig audioTrackConfig) {
                AudioRendererEventListener.CC.ToggleMessageCompanion();
            }

            @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
            public final /* synthetic */ void FlutterError(Exception exc) {
                AudioRendererEventListener.CC.WakelockPlusApi();
            }

            @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
            public final /* synthetic */ void FlutterError(long j) {
                AudioRendererEventListener.CC.WakelockPlusApiCompanion();
            }

            @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
            public final /* synthetic */ void FlutterError(Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
                AudioRendererEventListener.CC.Messages_gKt();
            }

            @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
            public final /* synthetic */ void ColorUtils(DecoderCounters decoderCounters) {
                AudioRendererEventListener.CC.IsEnabledMessage();
            }

            @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
            public final /* synthetic */ void FlutterError(DecoderCounters decoderCounters) {
                AudioRendererEventListener.CC.FlutterError();
            }

            @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
            public final /* synthetic */ void FlutterError(String str) {
                AudioRendererEventListener.CC.IsEnabledMessageCompanion();
            }

            @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
            public final /* synthetic */ void ColorUtils(String str, long j, long j2) {
                AudioRendererEventListener.CC.ColorUtilsCompanion();
            }

            @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
            public final /* synthetic */ void ColorUtilsCompanion(Exception exc) {
                AudioRendererEventListener.CC.ColorUtils();
            }
        }

        /* JADX INFO: renamed from: androidx.media3.exoplayer.DefaultRendererCapabilitiesList$Factory$1, reason: invalid class name */
        class AnonymousClass1 implements VideoRendererEventListener {
            @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
            public final /* synthetic */ void ColorUtils(VideoSize videoSize) {
                VideoRendererEventListener.CC.ToggleMessage();
            }

            @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
            public final /* synthetic */ void a_(Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
                VideoRendererEventListener.CC.WakelockPlusApiCompanion();
            }

            @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
            public final /* synthetic */ void IsEnabledMessage(long j, int i) {
                VideoRendererEventListener.CC.WakelockPlusApi();
            }

            @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
            public final /* synthetic */ void IsEnabledMessage(DecoderCounters decoderCounters) {
                VideoRendererEventListener.CC.Messages_gKt();
            }

            @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
            public final /* synthetic */ void a_(DecoderCounters decoderCounters) {
                VideoRendererEventListener.CC.ToggleMessageCompanion();
            }

            @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
            public final /* synthetic */ void ColorUtils(String str) {
                VideoRendererEventListener.CC.ColorUtils();
            }

            @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
            public final /* synthetic */ void IsEnabledMessage(String str, long j, long j2) {
                VideoRendererEventListener.CC.ColorUtilsCompanion();
            }

            @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
            public final /* synthetic */ void IsEnabledMessageCompanion(Exception exc) {
                VideoRendererEventListener.CC.IsEnabledMessageCompanion();
            }

            @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
            public final /* synthetic */ void ColorUtils(Object obj, long j) {
                VideoRendererEventListener.CC.IsEnabledMessage();
            }

            @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
            public final /* synthetic */ void FlutterError(int i, long j) {
                VideoRendererEventListener.CC.FlutterError();
            }
        }
    }
}
