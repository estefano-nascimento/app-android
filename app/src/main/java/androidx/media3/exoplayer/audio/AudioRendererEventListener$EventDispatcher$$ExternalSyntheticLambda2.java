package androidx.media3.exoplayer.audio;

import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.audio.AudioRendererEventListener;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class AudioRendererEventListener$EventDispatcher$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int ColorUtils;
    public final /* synthetic */ long ColorUtilsCompanion;
    public final /* synthetic */ long FlutterError;
    public final /* synthetic */ AudioRendererEventListener.EventDispatcher IsEnabledMessage;

    @Override // java.lang.Runnable
    public final void run() {
        AudioRendererEventListener.EventDispatcher eventDispatcher = this.IsEnabledMessage;
        ((AudioRendererEventListener) Util.ColorUtilsCompanion(eventDispatcher.ColorUtils)).IsEnabledMessage(this.ColorUtils, this.ColorUtilsCompanion, this.FlutterError);
    }

    public /* synthetic */ AudioRendererEventListener$EventDispatcher$$ExternalSyntheticLambda2(AudioRendererEventListener.EventDispatcher eventDispatcher, int i, long j, long j2) {
        this.IsEnabledMessage = eventDispatcher;
        this.ColorUtils = i;
        this.ColorUtilsCompanion = j;
        this.FlutterError = j2;
    }
}
