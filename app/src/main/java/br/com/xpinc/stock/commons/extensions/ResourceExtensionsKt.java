package br.com.xpinc.stock.commons.extensions;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroid/content/res/Resources;", "", "p0", "Landroid/graphics/drawable/Drawable;", "ColorUtils", "(Landroid/content/res/Resources;I)Landroid/graphics/drawable/Drawable;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ResourceExtensionsKt {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    public static final Drawable ColorUtils(Resources resources, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 91;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(resources, "");
        Drawable drawable = resources.getDrawable(i, null);
        int i5 = ColorUtils + 87;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return drawable;
    }
}
