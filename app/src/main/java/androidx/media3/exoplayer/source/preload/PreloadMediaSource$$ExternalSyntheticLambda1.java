package androidx.media3.exoplayer.source.preload;

import androidx.media3.common.Timeline;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class PreloadMediaSource$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ PreloadMediaSource ColorUtilsCompanion;
    public final /* synthetic */ Timeline FlutterError;

    @Override // java.lang.Runnable
    public final void run() {
        this.ColorUtilsCompanion.IsEnabledMessage(this.FlutterError);
    }

    public /* synthetic */ PreloadMediaSource$$ExternalSyntheticLambda1(PreloadMediaSource preloadMediaSource, Timeline timeline) {
        this.ColorUtilsCompanion = preloadMediaSource;
        this.FlutterError = timeline;
    }
}
