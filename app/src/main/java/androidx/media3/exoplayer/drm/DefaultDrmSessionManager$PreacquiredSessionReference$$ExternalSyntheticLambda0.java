package androidx.media3.exoplayer.drm;

import androidx.media3.exoplayer.drm.DefaultDrmSessionManager;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class DefaultDrmSessionManager$PreacquiredSessionReference$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ DefaultDrmSessionManager.PreacquiredSessionReference FlutterError;

    @Override // java.lang.Runnable
    public final void run() {
        DefaultDrmSessionManager.PreacquiredSessionReference preacquiredSessionReference = this.FlutterError;
        if (preacquiredSessionReference.IsEnabledMessageCompanion) {
            return;
        }
        DrmSession drmSession = preacquiredSessionReference.FlutterError;
        if (drmSession != null) {
            drmSession.IsEnabledMessageCompanion(preacquiredSessionReference.ColorUtils);
        }
        DefaultDrmSessionManager.this.ICustomTabsCallback.remove(preacquiredSessionReference);
        preacquiredSessionReference.IsEnabledMessageCompanion = true;
    }

    public /* synthetic */ DefaultDrmSessionManager$PreacquiredSessionReference$$ExternalSyntheticLambda0(DefaultDrmSessionManager.PreacquiredSessionReference preacquiredSessionReference) {
        this.FlutterError = preacquiredSessionReference;
    }
}
