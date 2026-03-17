package androidx.media3.exoplayer.video;

import androidx.media3.common.VideoSize;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.video.VideoRendererEventListener;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda8 implements Runnable {
    public final /* synthetic */ VideoSize FlutterError;
    public final /* synthetic */ VideoRendererEventListener.EventDispatcher IsEnabledMessage;

    @Override // java.lang.Runnable
    public final void run() {
        VideoRendererEventListener.EventDispatcher eventDispatcher = this.IsEnabledMessage;
        ((VideoRendererEventListener) Util.ColorUtilsCompanion(eventDispatcher.IsEnabledMessageCompanion)).ColorUtils(this.FlutterError);
    }

    public /* synthetic */ VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda8(VideoRendererEventListener.EventDispatcher eventDispatcher, VideoSize videoSize) {
        this.IsEnabledMessage = eventDispatcher;
        this.FlutterError = videoSize;
    }
}
