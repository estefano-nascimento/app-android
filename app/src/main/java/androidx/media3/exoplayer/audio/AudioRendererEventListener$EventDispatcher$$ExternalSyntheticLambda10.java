package androidx.media3.exoplayer.audio;

import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.audio.AudioRendererEventListener;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class AudioRendererEventListener$EventDispatcher$$ExternalSyntheticLambda10 implements Runnable {
    public final /* synthetic */ Exception ColorUtils;
    public final /* synthetic */ AudioRendererEventListener.EventDispatcher IsEnabledMessage;

    @Override // java.lang.Runnable
    public final void run() {
        AudioRendererEventListener.EventDispatcher eventDispatcher = this.IsEnabledMessage;
        ((AudioRendererEventListener) Util.ColorUtilsCompanion(eventDispatcher.ColorUtils)).FlutterError(this.ColorUtils);
    }

    public /* synthetic */ AudioRendererEventListener$EventDispatcher$$ExternalSyntheticLambda10(AudioRendererEventListener.EventDispatcher eventDispatcher, Exception exc) {
        this.IsEnabledMessage = eventDispatcher;
        this.ColorUtils = exc;
    }
}
