package com.bumptech.glide.load.resource.drawable;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;

/* JADX INFO: loaded from: classes4.dex */
public final class DrawableDecoderCompat {
    private static volatile boolean FlutterError = true;

    private DrawableDecoderCompat() {
    }

    public static Drawable FlutterError(Context context, Context context2, int i) {
        return ColorUtilsCompanion(context, context2, i, null);
    }

    public static Drawable FlutterError(Context context, int i, Resources.Theme theme) {
        return ColorUtilsCompanion(context, context, i, theme);
    }

    private static Drawable ColorUtilsCompanion(Context context, Context context2, int i, Resources.Theme theme) {
        try {
            if (FlutterError) {
                return AppCompatResources.ColorUtilsCompanion(theme != null ? new ContextThemeWrapper(context2, theme) : context2, i);
            }
        } catch (Resources.NotFoundException unused) {
        } catch (IllegalStateException e) {
            if (context.getPackageName().equals(context2.getPackageName())) {
                throw e;
            }
            return ContextCompat.getDrawable(context2, i);
        } catch (NoClassDefFoundError unused2) {
            FlutterError = false;
        }
        if (theme == null) {
            theme = context2.getTheme();
        }
        return ResourcesCompat.ColorUtilsCompanion(context2.getResources(), i, theme);
    }
}
