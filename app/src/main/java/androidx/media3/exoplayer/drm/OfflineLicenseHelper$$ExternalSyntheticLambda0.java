package androidx.media3.exoplayer.drm;

import android.os.Looper;
import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.exoplayer.analytics.PlayerId;
import com.google.common.util.concurrent.SettableFuture;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class OfflineLicenseHelper$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ byte[] ColorUtils;
    public final /* synthetic */ Format ColorUtilsCompanion;
    public final /* synthetic */ OfflineLicenseHelper FlutterError;
    public final /* synthetic */ int IsEnabledMessage;
    public final /* synthetic */ SettableFuture IsEnabledMessageCompanion;

    @Override // java.lang.Runnable
    public final void run() {
        OfflineLicenseHelper offlineLicenseHelper = this.FlutterError;
        int i = this.IsEnabledMessage;
        byte[] bArr = this.ColorUtils;
        SettableFuture settableFuture = this.IsEnabledMessageCompanion;
        Format format = this.ColorUtilsCompanion;
        try {
            offlineLicenseHelper.ColorUtils.IsEnabledMessageCompanion((Looper) Assertions.FlutterError(Looper.myLooper()), PlayerId.IsEnabledMessage);
            offlineLicenseHelper.ColorUtils.ColorUtils();
            try {
                offlineLicenseHelper.ColorUtils.FlutterError(i, bArr);
                settableFuture.set((DrmSession) Assertions.FlutterError(offlineLicenseHelper.ColorUtils.ColorUtilsCompanion(offlineLicenseHelper.FlutterError, format)));
            } finally {
            }
        } catch (Throwable th) {
            settableFuture.setException(th);
        }
    }
}
