package androidx.webkit.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import androidx.webkit.WebViewCompat;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class StartupApiFeature {
    private static final Set<StartupApiFeature> ColorUtils = new HashSet();
    private final String IsEnabledMessage;
    private final String IsEnabledMessageCompanion;

    public abstract boolean ColorUtils();

    StartupApiFeature(String str, String str2) {
        this.IsEnabledMessageCompanion = str;
        this.IsEnabledMessage = str2;
        ColorUtils.add(this);
    }

    public boolean IsEnabledMessage(Context context) {
        return ColorUtils() || ColorUtilsCompanion(context);
    }

    public boolean ColorUtilsCompanion(Context context) {
        Bundle bundleFlutterError = FlutterError(context);
        if (bundleFlutterError == null) {
            return false;
        }
        return bundleFlutterError.containsKey(this.IsEnabledMessage);
    }

    public static Set<StartupApiFeature> FlutterError() {
        return Collections.unmodifiableSet(ColorUtils);
    }

    private static Bundle FlutterError(Context context) {
        PackageInfo packageInfoFlutterError = WebViewCompat.FlutterError(context);
        if (packageInfoFlutterError == null) {
            return null;
        }
        ComponentName componentName = new ComponentName(packageInfoFlutterError.packageName, "org.chromium.android_webview.services.StartupFeatureMetadataHolder");
        if (Build.VERSION.SDK_INT >= 33) {
            try {
                return ApiHelperForTiramisu.oD_(context.getPackageManager(), componentName, ApiHelperForTiramisu.oE_(640L)).metaData;
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        }
        try {
            return IsEnabledMessageCompanion(context, componentName, Build.VERSION.SDK_INT >= 24 ? 640 : 128).metaData;
        } catch (PackageManager.NameNotFoundException unused2) {
            return null;
        }
    }

    private static ServiceInfo IsEnabledMessageCompanion(Context context, ComponentName componentName, int i) throws PackageManager.NameNotFoundException {
        return context.getPackageManager().getServiceInfo(componentName, i);
    }

    public static class P extends StartupApiFeature {
        P(String str, String str2) {
            super(str, str2);
        }

        @Override // androidx.webkit.internal.StartupApiFeature
        public final boolean ColorUtils() {
            return Build.VERSION.SDK_INT >= 28;
        }
    }

    public static class NoFramework extends StartupApiFeature {
        @Override // androidx.webkit.internal.StartupApiFeature
        public final boolean ColorUtils() {
            return false;
        }

        NoFramework(String str, String str2) {
            super(str, str2);
        }
    }

    public String IsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}
