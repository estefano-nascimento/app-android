package com.appsflyer;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.appsamurai.storyly.exoplayer2.core.ExoPlayer;
import com.appsflyer.internal.AFb1tSDK;

/* JADX INFO: loaded from: classes9.dex */
public class SingleInstallBroadcastReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String stringExtra;
        if (intent == null) {
            return;
        }
        try {
            stringExtra = intent.getStringExtra("referrer");
        } catch (Throwable th) {
            AFLogger.afErrorLog("error in BroadcastReceiver ", th);
            stringExtra = null;
        }
        if (stringExtra != null && AFb1tSDK.AFKeystoreWrapper(context).getString("referrer", null) != null) {
            AFb1tSDK.AFInAppEventType().valueOf(context, stringExtra);
            return;
        }
        String string = AppsFlyerProperties.getInstance().getString("referrer_timestamp");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (string == null || jCurrentTimeMillis - Long.parseLong(string) >= ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS) {
            AFLogger.afInfoLog("SingleInstallBroadcastReceiver called");
            AFb1tSDK.AFInAppEventType().AFInAppEventType(context, intent);
            AppsFlyerProperties.getInstance().set("referrer_timestamp", String.valueOf(System.currentTimeMillis()));
        }
    }
}
