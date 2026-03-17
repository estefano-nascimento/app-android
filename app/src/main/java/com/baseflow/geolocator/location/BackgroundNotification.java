package com.baseflow.geolocator.location;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import com.appsamurai.storyly.exoplayer2.common.C;

/* JADX INFO: loaded from: classes9.dex */
public class BackgroundNotification {
    public NotificationCompat.Builder ColorUtils;
    public final Context ColorUtilsCompanion;
    private final Integer IsEnabledMessage;
    public final String IsEnabledMessageCompanion;

    public BackgroundNotification(Context context, String str, Integer num, ForegroundNotificationOptions foregroundNotificationOptions) {
        this.ColorUtilsCompanion = context;
        this.IsEnabledMessage = num;
        this.IsEnabledMessageCompanion = str;
        this.ColorUtils = new NotificationCompat.Builder(context, str).FlutterError(1);
        IsEnabledMessageCompanion(foregroundNotificationOptions, false);
    }

    private PendingIntent IsEnabledMessage() {
        Intent launchIntentForPackage = this.ColorUtilsCompanion.getPackageManager().getLaunchIntentForPackage(this.ColorUtilsCompanion.getPackageName());
        if (launchIntentForPackage == null) {
            return null;
        }
        launchIntentForPackage.setPackage(null);
        launchIntentForPackage.setFlags(270532608);
        return PendingIntent.getActivity(this.ColorUtilsCompanion, 0, launchIntentForPackage, Build.VERSION.SDK_INT > 23 ? 201326592 : C.BUFFER_FLAG_FIRST_SAMPLE);
    }

    public final void IsEnabledMessageCompanion(ForegroundNotificationOptions foregroundNotificationOptions, boolean z) {
        int identifier = this.ColorUtilsCompanion.getResources().getIdentifier(foregroundNotificationOptions.IsEnabledMessageCompanion.IsEnabledMessageCompanion, foregroundNotificationOptions.IsEnabledMessageCompanion.IsEnabledMessage, this.ColorUtilsCompanion.getPackageName());
        if (identifier == 0) {
            this.ColorUtilsCompanion.getResources().getIdentifier("ic_launcher.png", "mipmap", this.ColorUtilsCompanion.getPackageName());
        }
        this.ColorUtils = this.ColorUtils.ColorUtils((CharSequence) foregroundNotificationOptions.FlutterError).ColorUtils(identifier).FlutterError((CharSequence) foregroundNotificationOptions.ColorUtils).ColorUtilsCompanion(IsEnabledMessage()).IsEnabledMessage(foregroundNotificationOptions.WakelockPlusApi);
        if (z) {
            NotificationManagerCompat.FlutterError(this.ColorUtilsCompanion).FlutterError(this.IsEnabledMessage.intValue(), this.ColorUtils.FlutterError());
        }
    }
}
