package androidx.media3.exoplayer.drm;

import android.util.Pair;
import androidx.media3.common.util.Assertions;
import com.google.common.util.concurrent.SettableFuture;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class OfflineLicenseHelper$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ OfflineLicenseHelper ColorUtils;
    public final /* synthetic */ DrmSession ColorUtilsCompanion;
    public final /* synthetic */ SettableFuture FlutterError;

    @Override // java.lang.Runnable
    public final void run() {
        OfflineLicenseHelper offlineLicenseHelper = this.ColorUtils;
        try {
            this.FlutterError.set((Pair) Assertions.FlutterError(WidevineUtil.IsEnabledMessage(this.ColorUtilsCompanion)));
        } finally {
            try {
            } finally {
            }
        }
    }
}
