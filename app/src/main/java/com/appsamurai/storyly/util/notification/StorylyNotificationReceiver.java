package com.appsamurai.storyly.util.notification;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.view.ComponentDialog$$ExternalSyntheticApiModelOutline0;
import com.appsamurai.storyly.exoplayer2.common.C;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lcom/appsamurai/storyly/util/notification/StorylyNotificationReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V"}, k = 1, mv = {1, 5, 1})
public final class StorylyNotificationReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Intent launchIntentForPackage;
        if (intent == null) {
            return;
        }
        Object systemService = context == null ? null : context.getSystemService("notification");
        NotificationManager notificationManager = systemService instanceof NotificationManager ? (NotificationManager) systemService : null;
        if (notificationManager == null || (launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName())) == null) {
            return;
        }
        launchIntentForPackage.setPackage(context.getPackageName());
        launchIntentForPackage.setAction("com.appsamurai.storyly.ACTION_COUNTDOWN_NOTIFICATION");
        Bundle extras = intent.getExtras();
        launchIntentForPackage.putExtra("storyly-notification-outlink", extras == null ? null : extras.getString("storyly-notification-outlink"));
        launchIntentForPackage.setFlags(launchIntentForPackage.getFlags() | 32);
        Parcelable parcelableExtra = intent.getParcelableExtra("notification");
        Notification notification = parcelableExtra instanceof Notification ? (Notification) parcelableExtra : null;
        if (notification == null) {
            return;
        }
        notification.contentIntent = PendingIntent.getActivity(context, intent.getIntExtra("storyly-notification-id", 0), launchIntentForPackage, b.a(C.BUFFER_FLAG_FIRST_SAMPLE));
        if (Build.VERSION.SDK_INT >= 26) {
            notificationManager.createNotificationChannel(ComponentDialog$$ExternalSyntheticApiModelOutline0.ap_("storyly-notification-channel-id", "storyly-notification-channel-name", 4));
        }
        notificationManager.notify(intent.getIntExtra("storyly-notification-id", 0), notification);
    }
}
