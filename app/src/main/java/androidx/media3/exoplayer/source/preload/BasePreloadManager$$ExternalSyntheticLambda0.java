package androidx.media3.exoplayer.source.preload;

import androidx.media3.exoplayer.source.MediaSource;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class BasePreloadManager$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ MediaSource ColorUtilsCompanion;
    public final /* synthetic */ BasePreloadManager IsEnabledMessage;

    @Override // java.lang.Runnable
    public final void run() {
        this.IsEnabledMessage.IsEnabledMessage(this.ColorUtilsCompanion);
    }

    public /* synthetic */ BasePreloadManager$$ExternalSyntheticLambda0(BasePreloadManager basePreloadManager, MediaSource mediaSource) {
        this.IsEnabledMessage = basePreloadManager;
        this.ColorUtilsCompanion = mediaSource;
    }
}
