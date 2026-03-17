package br.com.xpinc.widgets.shared.extensions;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001f\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroid/graphics/Bitmap;", "Landroid/content/Context;", "p0", "Landroid/graphics/drawable/Drawable;", "IsEnabledMessage", "(Landroid/graphics/Bitmap;Landroid/content/Context;)Landroid/graphics/drawable/Drawable;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class PicassoImageFetcherKt {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    public static final /* synthetic */ Drawable ColorUtils(Bitmap bitmap, Context context) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Drawable drawableIsEnabledMessage = IsEnabledMessage(bitmap, context);
        int i4 = ColorUtilsCompanion + 5;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 90 / 0;
        }
        return drawableIsEnabledMessage;
    }

    private static final Drawable IsEnabledMessage(Bitmap bitmap, Context context) {
        BitmapDrawable bitmapDrawable;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (bitmap != null) {
            bitmapDrawable = new BitmapDrawable(context.getResources(), bitmap);
            int i4 = ColorUtilsCompanion + 117;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        } else {
            bitmapDrawable = null;
        }
        return bitmapDrawable;
    }
}
