package androidx.media3.exoplayer.audio;

import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.audio.AudioRendererEventListener;
import androidx.media3.exoplayer.audio.AudioSink;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class AudioRendererEventListener$EventDispatcher$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ AudioRendererEventListener.EventDispatcher ColorUtils;
    public final /* synthetic */ AudioSink.AudioTrackConfig ColorUtilsCompanion;

    @Override // java.lang.Runnable
    public final void run() {
        AudioRendererEventListener.EventDispatcher eventDispatcher = this.ColorUtils;
        ((AudioRendererEventListener) Util.ColorUtilsCompanion(eventDispatcher.ColorUtils)).IsEnabledMessageCompanion(this.ColorUtilsCompanion);
    }

    public /* synthetic */ AudioRendererEventListener$EventDispatcher$$ExternalSyntheticLambda0(AudioRendererEventListener.EventDispatcher eventDispatcher, AudioSink.AudioTrackConfig audioTrackConfig) {
        this.ColorUtils = eventDispatcher;
        this.ColorUtilsCompanion = audioTrackConfig;
    }
}
