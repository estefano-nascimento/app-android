package com.bumptech.glide.request.target;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.RemoteViews;
import com.bumptech.glide.request.transition.Transition;
import com.bumptech.glide.util.Preconditions;

/* JADX INFO: loaded from: classes9.dex */
public class NotificationTarget extends CustomTarget<Bitmap> {
    private final RemoteViews ColorUtils;
    private final int ColorUtilsCompanion;
    private final Notification FlutterError;
    private final Context IsEnabledMessage;
    private final String IsEnabledMessageCompanion;
    private final int Messages_gKt;

    @Override // com.bumptech.glide.request.target.Target
    public final /* synthetic */ void ColorUtilsCompanion(Object obj, Transition transition) {
        IsEnabledMessage((Bitmap) obj);
    }

    @Override // com.bumptech.glide.request.target.Target
    public final void ColorUtils(Drawable drawable) {
        IsEnabledMessage((Bitmap) null);
    }

    private void IsEnabledMessage(Bitmap bitmap) {
        this.ColorUtils.setImageViewBitmap(this.Messages_gKt, bitmap);
        ((NotificationManager) Preconditions.IsEnabledMessage((NotificationManager) this.IsEnabledMessage.getSystemService("notification"))).notify(this.IsEnabledMessageCompanion, this.ColorUtilsCompanion, this.FlutterError);
    }
}
