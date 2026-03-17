package androidx.media3.exoplayer.audio;

import android.os.Handler;
import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.decoder.Decoder;
import androidx.media3.decoder.DecoderException;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.decoder.SimpleDecoderOutputBuffer;
import androidx.media3.exoplayer.BaseRenderer;
import androidx.media3.exoplayer.MediaClock;
import androidx.media3.exoplayer.audio.AudioRendererEventListener;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.audio.DefaultAudioSink;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.base.MoreObjects;

/* JADX INFO: loaded from: classes6.dex */
public abstract class DecoderAudioRenderer<T extends Decoder<DecoderInputBuffer, ? extends SimpleDecoderOutputBuffer, ? extends DecoderException>> extends BaseRenderer implements MediaClock {
    private boolean ColorUtils;
    private final AudioSink FlutterError;
    private int IsEnabledMessage;
    boolean IsEnabledMessageCompanion;
    private final long[] Messages_gKt;
    private final DecoderInputBuffer ToggleMessage;
    private boolean ToggleMessageCompanion;
    private long WakelockPlusApi;
    private final AudioRendererEventListener.EventDispatcher WakelockPlusApiCompanion;

    static /* synthetic */ boolean ColorUtils(DecoderAudioRenderer decoderAudioRenderer) {
        decoderAudioRenderer.ToggleMessageCompanion = true;
        return true;
    }

    public DecoderAudioRenderer() {
        this(new AudioProcessor[0]);
    }

    private DecoderAudioRenderer(AudioProcessor... audioProcessorArr) {
        this((Handler) null, (AudioRendererEventListener) null, audioProcessorArr);
    }

    private DecoderAudioRenderer(Handler handler, AudioRendererEventListener audioRendererEventListener, AudioProcessor... audioProcessorArr) {
        DefaultAudioSink.Builder builder = new DefaultAudioSink.Builder();
        AudioCapabilities audioCapabilities = (AudioCapabilities) MoreObjects.firstNonNull(null, AudioCapabilities.IsEnabledMessage);
        Assertions.FlutterError(audioCapabilities);
        builder.ColorUtils = audioCapabilities;
        Assertions.FlutterError(audioProcessorArr);
        DefaultAudioSink.DefaultAudioProcessorChain defaultAudioProcessorChain = new DefaultAudioSink.DefaultAudioProcessorChain(audioProcessorArr);
        Assertions.FlutterError(defaultAudioProcessorChain);
        builder.IsEnabledMessageCompanion = defaultAudioProcessorChain;
        this((Handler) null, (AudioRendererEventListener) null, builder.FlutterError());
    }

    private DecoderAudioRenderer(Handler handler, AudioRendererEventListener audioRendererEventListener, AudioSink audioSink) {
        super(1);
        this.WakelockPlusApiCompanion = new AudioRendererEventListener.EventDispatcher(handler, audioRendererEventListener);
        this.FlutterError = audioSink;
        audioSink.IsEnabledMessage(new AudioSinkListener(this, (byte) 0));
        this.ToggleMessage = DecoderInputBuffer.ColorUtilsCompanion();
        this.IsEnabledMessage = 0;
        this.ColorUtils = true;
        this.WakelockPlusApi = C.TIME_UNSET;
        this.Messages_gKt = new long[10];
    }

    final class AudioSinkListener implements AudioSink.Listener {
        private AudioSinkListener() {
        }

        /* synthetic */ AudioSinkListener(DecoderAudioRenderer decoderAudioRenderer, byte b) {
            this();
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        public final void IsEnabledMessageCompanion() {
            DecoderAudioRenderer.ColorUtils(DecoderAudioRenderer.this);
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        public final void ColorUtils(long j) {
            AudioRendererEventListener.EventDispatcher eventDispatcher = DecoderAudioRenderer.this.WakelockPlusApiCompanion;
            Handler handler = eventDispatcher.FlutterError;
            if (handler != null) {
                handler.post(new AudioRendererEventListener$EventDispatcher$$ExternalSyntheticLambda7(eventDispatcher, j));
            }
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        public final void IsEnabledMessage(int i, long j, long j2) {
            AudioRendererEventListener.EventDispatcher eventDispatcher = DecoderAudioRenderer.this.WakelockPlusApiCompanion;
            Handler handler = eventDispatcher.FlutterError;
            if (handler != null) {
                handler.post(new AudioRendererEventListener$EventDispatcher$$ExternalSyntheticLambda2(eventDispatcher, i, j, j2));
            }
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        public final void IsEnabledMessage(boolean z) {
            AudioRendererEventListener.EventDispatcher eventDispatcher = DecoderAudioRenderer.this.WakelockPlusApiCompanion;
            Handler handler = eventDispatcher.FlutterError;
            if (handler != null) {
                handler.post(new AudioRendererEventListener$EventDispatcher$$ExternalSyntheticLambda8(eventDispatcher, z));
            }
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        public final void ColorUtilsCompanion(Exception exc) {
            Log.ColorUtilsCompanion("DecoderAudioRenderer", "Audio sink error", exc);
            AudioRendererEventListener.EventDispatcher eventDispatcher = DecoderAudioRenderer.this.WakelockPlusApiCompanion;
            Handler handler = eventDispatcher.FlutterError;
            if (handler != null) {
                handler.post(new AudioRendererEventListener$EventDispatcher$$ExternalSyntheticLambda10(eventDispatcher, exc));
            }
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        public final void IsEnabledMessageCompanion(AudioSink.AudioTrackConfig audioTrackConfig) {
            AudioRendererEventListener.EventDispatcher eventDispatcher = DecoderAudioRenderer.this.WakelockPlusApiCompanion;
            Handler handler = eventDispatcher.FlutterError;
            if (handler != null) {
                handler.post(new AudioRendererEventListener$EventDispatcher$$ExternalSyntheticLambda4(eventDispatcher, audioTrackConfig));
            }
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        public final void ColorUtilsCompanion(AudioSink.AudioTrackConfig audioTrackConfig) {
            AudioRendererEventListener.EventDispatcher eventDispatcher = DecoderAudioRenderer.this.WakelockPlusApiCompanion;
            Handler handler = eventDispatcher.FlutterError;
            if (handler != null) {
                handler.post(new AudioRendererEventListener$EventDispatcher$$ExternalSyntheticLambda0(eventDispatcher, audioTrackConfig));
            }
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        public final void ColorUtilsCompanion() {
            DecoderAudioRenderer.this.IsEnabledMessageCompanion = true;
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        public final /* synthetic */ void IsEnabledMessage() {
            AudioSink.Listener.CC.ColorUtils();
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        public final /* synthetic */ void FlutterError() {
            AudioSink.Listener.CC.IsEnabledMessage();
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        public final /* synthetic */ void ColorUtils() {
            AudioSink.Listener.CC.FlutterError();
        }
    }

    static final class Api23 {
        private Api23() {
        }
    }
}
