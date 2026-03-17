package com.auth0.android.provider;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import androidx.browser.customtabs.CustomTabsClient;
import androidx.browser.customtabs.CustomTabsServiceConnection;
import androidx.browser.customtabs.CustomTabsSession;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes9.dex */
class CustomTabsController extends CustomTabsServiceConnection {
    final CustomTabsOptions ColorUtils;
    final String ColorUtilsCompanion;
    boolean IsEnabledMessage;
    final WeakReference<Context> IsEnabledMessageCompanion;
    final AtomicReference<CustomTabsSession> FlutterError = new AtomicReference<>();
    final CountDownLatch ToggleMessage = new CountDownLatch(1);

    CustomTabsController(Context context, CustomTabsOptions customTabsOptions) {
        this.IsEnabledMessageCompanion = new WeakReference<>(context);
        this.ColorUtils = customTabsOptions;
        PackageManager packageManager = context.getPackageManager();
        BrowserPicker browserPicker = customTabsOptions.browserPicker;
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("http://www.example.com"));
        ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(intent, C.DEFAULT_BUFFER_SEGMENT_SIZE);
        String str = resolveInfoResolveActivity != null ? resolveInfoResolveActivity.activityInfo.packageName : null;
        List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 131072);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        boolean z = browserPicker.allowedPackages != null;
        for (ResolveInfo resolveInfo : listQueryIntentActivities) {
            if (!z || browserPicker.allowedPackages.contains(resolveInfo.activityInfo.packageName)) {
                Intent intent2 = new Intent();
                intent2.setAction("android.support.customtabs.action.CustomTabsService");
                intent2.setPackage(resolveInfo.activityInfo.packageName);
                if (packageManager.resolveService(intent2, 0) != null) {
                    arrayList2.add(resolveInfo.activityInfo.packageName);
                } else {
                    arrayList.add(resolveInfo.activityInfo.packageName);
                }
            }
        }
        List arrayList3 = browserPicker.allowedPackages;
        if (arrayList3 == null) {
            arrayList3 = new ArrayList();
            if (str != null) {
                arrayList3.add(str);
            }
            arrayList3.addAll(BrowserPicker.CHROME_BROWSERS);
        }
        String strColorUtils = BrowserPicker.ColorUtils(arrayList2, arrayList3, str);
        this.ColorUtilsCompanion = strColorUtils == null ? BrowserPicker.ColorUtils(arrayList, arrayList3, str) : strColorUtils;
    }

    @Override // androidx.browser.customtabs.CustomTabsServiceConnection
    public void onCustomTabsServiceConnected(ComponentName componentName, CustomTabsClient customTabsClient) {
        customTabsClient.IsEnabledMessage();
        this.FlutterError.set(customTabsClient.IsEnabledMessage(null));
        this.ToggleMessage.countDown();
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        this.FlutterError.set(null);
    }
}
