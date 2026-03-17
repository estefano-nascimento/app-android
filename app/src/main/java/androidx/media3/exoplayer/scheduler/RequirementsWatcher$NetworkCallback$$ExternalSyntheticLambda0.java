package androidx.media3.exoplayer.scheduler;

import androidx.media3.exoplayer.scheduler.RequirementsWatcher;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class RequirementsWatcher$NetworkCallback$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ RequirementsWatcher.NetworkCallback IsEnabledMessage;

    @Override // java.lang.Runnable
    public final void run() {
        RequirementsWatcher.NetworkCallback networkCallback = this.IsEnabledMessage;
        if (networkCallback.FlutterError.FlutterError != null) {
            RequirementsWatcher.IsEnabledMessageCompanion(networkCallback.FlutterError);
        }
    }

    public /* synthetic */ RequirementsWatcher$NetworkCallback$$ExternalSyntheticLambda0(RequirementsWatcher.NetworkCallback networkCallback) {
        this.IsEnabledMessage = networkCallback;
    }
}
