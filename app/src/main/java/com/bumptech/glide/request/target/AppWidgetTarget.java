package com.bumptech.glide.request.target;

import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.RemoteViews;
import com.bumptech.glide.request.transition.Transition;

/* JADX INFO: loaded from: classes9.dex */
public class AppWidgetTarget extends CustomTarget<Bitmap> {
    private final ComponentName ColorUtils;
    private final int ColorUtilsCompanion;
    private final RemoteViews FlutterError;
    private final int[] IsEnabledMessage;
    private final Context IsEnabledMessageCompanion;

    @Override // com.bumptech.glide.request.target.Target
    public final /* bridge */ /* synthetic */ void ColorUtilsCompanion(Object obj, Transition transition) {
        ColorUtilsCompanion((Bitmap) obj);
    }

    @Override // com.bumptech.glide.request.target.Target
    public final void ColorUtils(Drawable drawable) {
        ColorUtilsCompanion((Bitmap) null);
    }

    private void ColorUtilsCompanion(Bitmap bitmap) {
        this.FlutterError.setImageViewBitmap(this.ColorUtilsCompanion, bitmap);
        AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(this.IsEnabledMessageCompanion);
        ComponentName componentName = this.ColorUtils;
        if (componentName != null) {
            appWidgetManager.updateAppWidget(componentName, this.FlutterError);
        } else {
            appWidgetManager.updateAppWidget(this.IsEnabledMessage, this.FlutterError);
        }
    }
}
