package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import androidx.profileinstaller.ProfileInstallReceiver;
import java.io.File;

/* JADX INFO: loaded from: classes6.dex */
class BenchmarkOperation {
    private BenchmarkOperation() {
    }

    static void ColorUtilsCompanion(Context context, ProfileInstallReceiver.ResultDiagnostics resultDiagnostics) {
        File fileColorUtils;
        if (Build.VERSION.SDK_INT >= 24) {
            fileColorUtils = Api24ContextHelper.ColorUtils(context);
        } else {
            fileColorUtils = Api21ContextHelper.ColorUtils(context);
        }
        if (FlutterError(fileColorUtils)) {
            ProfileInstaller.IsEnabledMessage.FlutterError(14, null);
            ProfileInstallReceiver.this.setResultCode(14);
        } else {
            ProfileInstaller.IsEnabledMessage.FlutterError(15, null);
            ProfileInstallReceiver.this.setResultCode(15);
        }
    }

    private static boolean FlutterError(File file) {
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                return false;
            }
            boolean z = true;
            for (File file2 : fileArrListFiles) {
                z = FlutterError(file2) && z;
            }
            return z;
        }
        file.delete();
        return true;
    }

    static class Api21ContextHelper {
        private Api21ContextHelper() {
        }

        static File ColorUtils(Context context) {
            return context.getCodeCacheDir();
        }
    }

    static class Api24ContextHelper {
        private Api24ContextHelper() {
        }

        static File ColorUtils(Context context) {
            return context.createDeviceProtectedStorageContext().getCodeCacheDir();
        }
    }
}
