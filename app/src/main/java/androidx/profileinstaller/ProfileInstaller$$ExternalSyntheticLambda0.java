package androidx.profileinstaller;

import androidx.profileinstaller.ProfileInstaller;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class ProfileInstaller$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int ColorUtilsCompanion;
    public final /* synthetic */ ProfileInstaller.DiagnosticsCallback FlutterError;
    public final /* synthetic */ Object IsEnabledMessage;

    @Override // java.lang.Runnable
    public final void run() {
        this.FlutterError.FlutterError(this.ColorUtilsCompanion, this.IsEnabledMessage);
    }

    public /* synthetic */ ProfileInstaller$$ExternalSyntheticLambda0(ProfileInstaller.DiagnosticsCallback diagnosticsCallback, int i, Object obj) {
        this.FlutterError = diagnosticsCallback;
        this.ColorUtilsCompanion = i;
        this.IsEnabledMessage = obj;
    }
}
