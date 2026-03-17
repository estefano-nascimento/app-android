package androidx.media3.exoplayer.video;

import androidx.media3.common.Format;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.util.Assertions;
import androidx.media3.exoplayer.video.CompositingVideoSinkProvider;
import androidx.media3.exoplayer.video.VideoSink;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class CompositingVideoSinkProvider$VideoSinkImpl$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ VideoFrameProcessingException ColorUtils;
    public final /* synthetic */ VideoSink.Listener FlutterError;
    public final /* synthetic */ CompositingVideoSinkProvider.VideoSinkImpl IsEnabledMessageCompanion;

    @Override // java.lang.Runnable
    public final void run() {
        this.FlutterError.IsEnabledMessage(new VideoSink.VideoSinkException(this.ColorUtils, (Format) Assertions.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion.IsEnabledMessageCompanion)));
    }
}
