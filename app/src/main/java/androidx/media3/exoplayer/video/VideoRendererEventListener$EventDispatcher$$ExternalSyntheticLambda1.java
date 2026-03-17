package androidx.media3.exoplayer.video;

import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.video.VideoRendererEventListener;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ VideoRendererEventListener.EventDispatcher ColorUtilsCompanion;
    public final /* synthetic */ long FlutterError;
    public final /* synthetic */ Object IsEnabledMessage;

    @Override // java.lang.Runnable
    public final void run() {
        VideoRendererEventListener.EventDispatcher eventDispatcher = this.ColorUtilsCompanion;
        ((VideoRendererEventListener) Util.ColorUtilsCompanion(eventDispatcher.IsEnabledMessageCompanion)).ColorUtils(this.IsEnabledMessage, this.FlutterError);
    }

    public /* synthetic */ VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda1(VideoRendererEventListener.EventDispatcher eventDispatcher, Object obj, long j) {
        this.ColorUtilsCompanion = eventDispatcher;
        this.IsEnabledMessage = obj;
        this.FlutterError = j;
    }
}
