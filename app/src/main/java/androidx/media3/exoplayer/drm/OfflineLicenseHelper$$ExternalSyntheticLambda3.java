package androidx.media3.exoplayer.drm;

import com.google.common.util.concurrent.SettableFuture;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class OfflineLicenseHelper$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ OfflineLicenseHelper ColorUtils;
    public final /* synthetic */ SettableFuture ColorUtilsCompanion;

    @Override // java.lang.Runnable
    public final void run() {
        OfflineLicenseHelper offlineLicenseHelper = this.ColorUtils;
        SettableFuture settableFuture = this.ColorUtilsCompanion;
        try {
            offlineLicenseHelper.ColorUtils.ColorUtilsCompanion();
            settableFuture.set(null);
        } catch (Throwable th) {
            settableFuture.setException(th);
        }
    }
}
