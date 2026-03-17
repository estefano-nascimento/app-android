package androidx.profileinstaller;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import androidx.biometric.auth.Class2BiometricAuthExtensionsKt$$ExternalSyntheticLambda0;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes6.dex */
public class ProfileInstaller {
    private static final DiagnosticsCallback IsEnabledMessageCompanion = new DiagnosticsCallback() { // from class: androidx.profileinstaller.ProfileInstaller.1
        @Override // androidx.profileinstaller.ProfileInstaller.DiagnosticsCallback
        public final void FlutterError(int i, Object obj) {
        }

        @Override // androidx.profileinstaller.ProfileInstaller.DiagnosticsCallback
        public final void IsEnabledMessageCompanion(int i, Object obj) {
        }
    };
    static final DiagnosticsCallback IsEnabledMessage = new DiagnosticsCallback() { // from class: androidx.profileinstaller.ProfileInstaller.2
        @Override // androidx.profileinstaller.ProfileInstaller.DiagnosticsCallback
        public final void IsEnabledMessageCompanion(int i, Object obj) {
        }

        @Override // androidx.profileinstaller.ProfileInstaller.DiagnosticsCallback
        public final void FlutterError(int i, Object obj) {
            if (i == 6 || i == 7 || i == 8) {
            }
        }
    };

    /* JADX INFO: loaded from: classes2.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface DiagnosticCode {
    }

    public interface DiagnosticsCallback {
        void FlutterError(int i, Object obj);

        void IsEnabledMessageCompanion(int i, Object obj);
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface ResultCode {
    }

    private ProfileInstaller() {
    }

    private static boolean FlutterError(PackageInfo packageInfo, File file, DiagnosticsCallback diagnosticsCallback) {
        File file2 = new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat");
        if (!file2.exists()) {
            return false;
        }
        try {
            DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file2));
            try {
                long j = dataInputStream.readLong();
                dataInputStream.close();
                boolean z = j == packageInfo.lastUpdateTime;
                if (z) {
                    diagnosticsCallback.FlutterError(2, null);
                }
                return z;
            } finally {
            }
        } catch (IOException unused) {
            return false;
        }
    }

    private static void IsEnabledMessageCompanion(PackageInfo packageInfo, File file) {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } finally {
            }
        } catch (IOException unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean FlutterError(android.content.res.AssetManager r8, java.lang.String r9, android.content.pm.PackageInfo r10, java.io.File r11, java.lang.String r12, java.util.concurrent.Executor r13, androidx.profileinstaller.ProfileInstaller.DiagnosticsCallback r14) {
        /*
            java.io.File r7 = new java.io.File
            java.io.File r0 = new java.io.File
            java.lang.String r1 = "/data/misc/profiles/cur/0"
            r0.<init>(r1, r9)
            java.lang.String r9 = "primary.prof"
            r7.<init>(r0, r9)
            androidx.profileinstaller.DeviceProfileWriter r9 = new androidx.profileinstaller.DeviceProfileWriter
            java.lang.String r5 = "dexopt/baseline.prof"
            java.lang.String r6 = "dexopt/baseline.profm"
            r0 = r9
            r1 = r8
            r2 = r13
            r3 = r14
            r4 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            boolean r8 = r9.IsEnabledMessageCompanion()
            if (r8 != 0) goto L24
            r8 = 0
            return r8
        L24:
            boolean r8 = r9.FlutterError
            if (r8 == 0) goto L6d
            byte[] r8 = r9.ColorUtilsCompanion
            if (r8 == 0) goto L5f
            android.content.res.AssetManager r8 = r9.IsEnabledMessage
            java.io.InputStream r8 = r9.ColorUtilsCompanion(r8)
            if (r8 == 0) goto L3a
            androidx.profileinstaller.DexProfileData[] r8 = r9.IsEnabledMessageCompanion(r8)
            r9.ColorUtils = r8
        L3a:
            androidx.profileinstaller.DexProfileData[] r8 = r9.ColorUtils
            if (r8 == 0) goto L5f
            int r12 = android.os.Build.VERSION.SDK_INT
            r13 = 24
            if (r12 < r13) goto L5f
            int r12 = android.os.Build.VERSION.SDK_INT
            r14 = 34
            if (r12 > r14) goto L5f
            int r12 = android.os.Build.VERSION.SDK_INT
            if (r12 == r13) goto L56
            r13 = 25
            if (r12 == r13) goto L56
            switch(r12) {
                case 31: goto L56;
                case 32: goto L56;
                case 33: goto L56;
                case 34: goto L56;
                default: goto L55;
            }
        L55:
            goto L5f
        L56:
            byte[] r12 = r9.ColorUtilsCompanion
            androidx.profileinstaller.DeviceProfileWriter r8 = r9.FlutterError(r8, r12)
            if (r8 == 0) goto L5f
            r9 = r8
        L5f:
            androidx.profileinstaller.DeviceProfileWriter r8 = r9.ColorUtils()
            boolean r8 = r8.ColorUtilsCompanion()
            if (r8 == 0) goto L6c
            IsEnabledMessageCompanion(r10, r11)
        L6c:
            return r8
        L6d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "This device doesn't support aot. Did you call deviceSupportsAotProfile()?"
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.profileinstaller.ProfileInstaller.FlutterError(android.content.res.AssetManager, java.lang.String, android.content.pm.PackageInfo, java.io.File, java.lang.String, java.util.concurrent.Executor, androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback):boolean");
    }

    public static void IsEnabledMessageCompanion(Context context) {
        ColorUtils(context, new Class2BiometricAuthExtensionsKt$$ExternalSyntheticLambda0(), IsEnabledMessageCompanion, false);
    }

    static void ColorUtils(Context context, Executor executor, DiagnosticsCallback diagnosticsCallback, boolean z) {
        Context applicationContext = context.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        ApplicationInfo applicationInfo = applicationContext.getApplicationInfo();
        AssetManager assets = applicationContext.getAssets();
        String name = new File(applicationInfo.sourceDir).getName();
        boolean z2 = false;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            File filesDir = context.getFilesDir();
            if (z || !FlutterError(packageInfo, filesDir, diagnosticsCallback)) {
                if (FlutterError(assets, packageName, packageInfo, filesDir, name, executor, diagnosticsCallback) && z) {
                    z2 = true;
                }
                ProfileVerifier.IsEnabledMessage(context, z2);
                return;
            }
            ProfileVerifier.IsEnabledMessage(context, false);
        } catch (PackageManager.NameNotFoundException e) {
            diagnosticsCallback.FlutterError(7, e);
            ProfileVerifier.IsEnabledMessage(context, false);
        }
    }

    static void ColorUtilsCompanion(Context context, Executor executor, DiagnosticsCallback diagnosticsCallback) {
        try {
            IsEnabledMessageCompanion(context.getPackageManager().getPackageInfo(context.getApplicationContext().getPackageName(), 0), context.getFilesDir());
            executor.execute(new ProfileInstaller$$ExternalSyntheticLambda0(diagnosticsCallback, 10, null));
        } catch (PackageManager.NameNotFoundException e) {
            executor.execute(new ProfileInstaller$$ExternalSyntheticLambda0(diagnosticsCallback, 7, e));
        }
    }

    static void IsEnabledMessageCompanion(Context context, Executor executor, DiagnosticsCallback diagnosticsCallback) {
        new File(context.getFilesDir(), "profileinstaller_profileWrittenFor_lastUpdateTime.dat").delete();
        executor.execute(new ProfileInstaller$$ExternalSyntheticLambda0(diagnosticsCallback, 11, null));
    }
}
