package com.dynatrace.android.agent.metrics;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.util.SdkVersionProvider;
import com.dynatrace.android.agent.util.Utility;

/* JADX INFO: loaded from: classes.dex */
public class AppVersionTracker {
    private static final String LOGTAG = Global.LOG_PREFIX + "AppVersionTracker";
    private final Context context;
    private final SdkVersionProvider sdkVersionProvider;

    public AppVersionTracker(Context context, SdkVersionProvider sdkVersionProvider) {
        this.context = context;
        this.sdkVersionProvider = sdkVersionProvider;
    }

    public AppVersion determineAppVersion() {
        PackageInfo packageInfo;
        long longVersionCode;
        try {
            if (this.sdkVersionProvider.sdkVersion() >= 33) {
                packageInfo = this.context.getPackageManager().getPackageInfo(this.context.getPackageName(), PackageManager.PackageInfoFlags.of(0L));
            } else {
                packageInfo = this.context.getPackageManager().getPackageInfo(this.context.getPackageName(), 0);
            }
            if (packageInfo == null) {
                return null;
            }
            if (this.sdkVersionProvider.sdkVersion() >= 28) {
                longVersionCode = packageInfo.getLongVersionCode();
            } else {
                longVersionCode = packageInfo.versionCode;
            }
            return AppVersion.createAppVersion(longVersionCode, packageInfo.versionName);
        } catch (PackageManager.NameNotFoundException e) {
            if (Global.DEBUG) {
                Utility.zlogD(LOGTAG, "Failed to determine app version from PackageInfo", e);
            }
            return null;
        }
    }
}
