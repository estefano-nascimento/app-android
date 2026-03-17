package androidx.core.content.pm;

import android.content.pm.PackageInfo;
import android.os.Build;

/* JADX INFO: loaded from: classes6.dex */
public final class PackageInfoCompat {
    public static long ColorUtilsCompanion(PackageInfo packageInfo) {
        if (Build.VERSION.SDK_INT >= 28) {
            return Api28Impl.IsEnabledMessageCompanion(packageInfo);
        }
        return packageInfo.versionCode;
    }

    private PackageInfoCompat() {
    }

    static class Api28Impl {
        private Api28Impl() {
        }

        static long IsEnabledMessageCompanion(PackageInfo packageInfo) {
            return packageInfo.getLongVersionCode();
        }
    }
}
