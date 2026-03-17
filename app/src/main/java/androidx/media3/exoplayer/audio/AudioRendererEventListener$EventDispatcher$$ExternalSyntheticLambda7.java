package androidx.media3.exoplayer.audio;

import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.audio.AudioRendererEventListener;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class AudioRendererEventListener$EventDispatcher$$ExternalSyntheticLambda7 implements Runnable {
    public final /* synthetic */ AudioRendererEventListener.EventDispatcher ColorUtilsCompanion;
    public final /* synthetic */ long IsEnabledMessage;

    @Override // java.lang.Runnable
    public final void run() {
        AudioRendererEventListener.EventDispatcher eventDispatcher = this.ColorUtilsCompanion;
        ((AudioRendererEventListener) Util.ColorUtilsCompanion(eventDispatcher.ColorUtils)).FlutterError(this.IsEnabledMessage);
    }

    public /* synthetic */ AudioRendererEventListener$EventDispatcher$$ExternalSyntheticLambda7(AudioRendererEventListener.EventDispatcher eventDispatcher, long j) {
        this.ColorUtilsCompanion = eventDispatcher;
        this.IsEnabledMessage = j;
    }
}
