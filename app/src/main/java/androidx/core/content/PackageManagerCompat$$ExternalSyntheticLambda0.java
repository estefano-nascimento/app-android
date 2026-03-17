package androidx.core.content;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class PackageManagerCompat$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ UnusedAppRestrictionsBackportServiceConnection FlutterError;

    @Override // java.lang.Runnable
    public final void run() {
        UnusedAppRestrictionsBackportServiceConnection unusedAppRestrictionsBackportServiceConnection = this.FlutterError;
        if (!unusedAppRestrictionsBackportServiceConnection.IsEnabledMessageCompanion) {
            throw new IllegalStateException("bindService must be called before unbind");
        }
        unusedAppRestrictionsBackportServiceConnection.IsEnabledMessageCompanion = false;
        unusedAppRestrictionsBackportServiceConnection.FlutterError.unbindService(unusedAppRestrictionsBackportServiceConnection);
    }
}
