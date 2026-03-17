package androidx.profileinstaller;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import androidx.biometric.auth.Class2BiometricAuthExtensionsKt$$ExternalSyntheticLambda0;
import androidx.profileinstaller.ProfileInstaller;

/* JADX INFO: loaded from: classes6.dex */
public class ProfileInstallReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Bundle extras;
        if (intent == null) {
            return;
        }
        String action = intent.getAction();
        if ("androidx.profileinstaller.action.INSTALL_PROFILE".equals(action)) {
            ProfileInstaller.ColorUtils(context, new Class2BiometricAuthExtensionsKt$$ExternalSyntheticLambda0(), new ResultDiagnostics(), true);
            return;
        }
        if ("androidx.profileinstaller.action.SKIP_FILE".equals(action)) {
            Bundle extras2 = intent.getExtras();
            if (extras2 != null) {
                String string = extras2.getString("EXTRA_SKIP_FILE_OPERATION");
                if ("WRITE_SKIP_FILE".equals(string)) {
                    ProfileInstaller.ColorUtilsCompanion(context, new Class2BiometricAuthExtensionsKt$$ExternalSyntheticLambda0(), new ResultDiagnostics());
                    return;
                } else {
                    if ("DELETE_SKIP_FILE".equals(string)) {
                        ProfileInstaller.IsEnabledMessageCompanion(context, new Class2BiometricAuthExtensionsKt$$ExternalSyntheticLambda0(), new ResultDiagnostics());
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if ("androidx.profileinstaller.action.SAVE_PROFILE".equals(action)) {
            ResultDiagnostics resultDiagnostics = new ResultDiagnostics();
            if (Build.VERSION.SDK_INT >= 24) {
                Process.sendSignal(Process.myPid(), 10);
                resultDiagnostics.FlutterError(12, null);
                return;
            } else {
                resultDiagnostics.FlutterError(13, null);
                return;
            }
        }
        if (!"androidx.profileinstaller.action.BENCHMARK_OPERATION".equals(action) || (extras = intent.getExtras()) == null) {
            return;
        }
        String string2 = extras.getString("EXTRA_BENCHMARK_OPERATION");
        ResultDiagnostics resultDiagnostics2 = new ResultDiagnostics();
        if ("DROP_SHADER_CACHE".equals(string2)) {
            BenchmarkOperation.ColorUtilsCompanion(context, resultDiagnostics2);
        } else {
            ProfileInstaller.IsEnabledMessage.FlutterError(16, null);
            ProfileInstallReceiver.this.setResultCode(16);
        }
    }

    class ResultDiagnostics implements ProfileInstaller.DiagnosticsCallback {
        ResultDiagnostics() {
        }

        @Override // androidx.profileinstaller.ProfileInstaller.DiagnosticsCallback
        public final void IsEnabledMessageCompanion(int i, Object obj) {
            ProfileInstaller.IsEnabledMessage.IsEnabledMessageCompanion(i, obj);
        }

        @Override // androidx.profileinstaller.ProfileInstaller.DiagnosticsCallback
        public final void FlutterError(int i, Object obj) {
            ProfileInstaller.IsEnabledMessage.FlutterError(i, obj);
            ProfileInstallReceiver.this.setResultCode(i);
        }
    }
}
