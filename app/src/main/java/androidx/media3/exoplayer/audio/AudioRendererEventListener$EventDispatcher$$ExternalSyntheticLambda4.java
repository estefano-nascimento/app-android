package androidx.media3.exoplayer.audio;

import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.audio.AudioRendererEventListener;
import androidx.media3.exoplayer.audio.AudioSink;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class AudioRendererEventListener$EventDispatcher$$ExternalSyntheticLambda4 implements Runnable {
    public final /* synthetic */ AudioSink.AudioTrackConfig FlutterError;
    public final /* synthetic */ AudioRendererEventListener.EventDispatcher IsEnabledMessageCompanion;

    @Override // java.lang.Runnable
    public final void run() {
        AudioRendererEventListener.EventDispatcher eventDispatcher = this.IsEnabledMessageCompanion;
        ((AudioRendererEventListener) Util.ColorUtilsCompanion(eventDispatcher.ColorUtils)).FlutterError(this.FlutterError);
    }

    public /* synthetic */ AudioRendererEventListener$EventDispatcher$$ExternalSyntheticLambda4(AudioRendererEventListener.EventDispatcher eventDispatcher, AudioSink.AudioTrackConfig audioTrackConfig) {
        this.IsEnabledMessageCompanion = eventDispatcher;
        this.FlutterError = audioTrackConfig;
    }
}
