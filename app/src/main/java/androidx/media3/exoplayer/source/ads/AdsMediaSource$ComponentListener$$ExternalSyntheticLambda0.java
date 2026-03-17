package androidx.media3.exoplayer.source.ads;

import androidx.media3.common.AdPlaybackState;
import androidx.media3.exoplayer.source.ads.AdsMediaSource;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class AdsMediaSource$ComponentListener$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ AdPlaybackState FlutterError;
    public final /* synthetic */ AdsMediaSource.ComponentListener IsEnabledMessageCompanion;

    @Override // java.lang.Runnable
    public final void run() {
        AdsMediaSource.ComponentListener componentListener = this.IsEnabledMessageCompanion;
        AdPlaybackState adPlaybackState = this.FlutterError;
        if (componentListener.IsEnabledMessage) {
            return;
        }
        AdsMediaSource.FlutterError(AdsMediaSource.this, adPlaybackState);
    }
}
