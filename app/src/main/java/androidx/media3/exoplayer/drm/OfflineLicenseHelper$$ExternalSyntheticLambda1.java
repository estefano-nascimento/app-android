package androidx.media3.exoplayer.drm;

import androidx.media3.exoplayer.drm.DrmSession;
import com.google.common.util.concurrent.SettableFuture;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class OfflineLicenseHelper$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ SettableFuture ColorUtils;
    public final /* synthetic */ DrmSession ColorUtilsCompanion;
    public final /* synthetic */ OfflineLicenseHelper IsEnabledMessage;

    @Override // java.lang.Runnable
    public final void run() {
        OfflineLicenseHelper offlineLicenseHelper = this.IsEnabledMessage;
        DrmSession drmSession = this.ColorUtilsCompanion;
        SettableFuture settableFuture = this.ColorUtils;
        try {
            DrmSession.DrmSessionException drmSessionExceptionColorUtils = drmSession.ColorUtils();
            if (drmSession.ToggleMessage() == 1) {
                drmSession.IsEnabledMessageCompanion(offlineLicenseHelper.FlutterError);
                offlineLicenseHelper.ColorUtils.ColorUtilsCompanion();
            }
            settableFuture.set(drmSessionExceptionColorUtils);
        } catch (Throwable th) {
            settableFuture.setException(th);
            drmSession.IsEnabledMessageCompanion(offlineLicenseHelper.FlutterError);
            offlineLicenseHelper.ColorUtils.ColorUtilsCompanion();
        }
    }
}
