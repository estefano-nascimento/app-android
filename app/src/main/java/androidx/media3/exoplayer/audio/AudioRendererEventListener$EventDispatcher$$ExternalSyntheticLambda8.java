package androidx.media3.exoplayer.audio;

import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.audio.AudioRendererEventListener;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class AudioRendererEventListener$EventDispatcher$$ExternalSyntheticLambda8 implements Runnable {
    public final /* synthetic */ AudioRendererEventListener.EventDispatcher IsEnabledMessage;
    public final /* synthetic */ boolean IsEnabledMessageCompanion;

    @Override // java.lang.Runnable
    public final void run() {
        AudioRendererEventListener.EventDispatcher eventDispatcher = this.IsEnabledMessage;
        ((AudioRendererEventListener) Util.ColorUtilsCompanion(eventDispatcher.ColorUtils)).FlutterError(this.IsEnabledMessageCompanion);
    }

    public /* synthetic */ AudioRendererEventListener$EventDispatcher$$ExternalSyntheticLambda8(AudioRendererEventListener.EventDispatcher eventDispatcher, boolean z) {
        this.IsEnabledMessage = eventDispatcher;
        this.IsEnabledMessageCompanion = z;
    }
}
