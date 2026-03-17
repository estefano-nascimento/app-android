package br.com.xpinc.widgets.shared.extensions;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u001a\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\u0004\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\u0007"}, d2 = {"Landroid/content/Context;", "", "p0", "Landroid/graphics/drawable/Drawable;", "IsEnabledMessageCompanion", "(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;", "", "(Landroid/content/Context;Ljava/lang/String;)I"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ContextExtensionKt {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    public static final Drawable IsEnabledMessageCompanion(Context context, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 61;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        Drawable drawable = ContextCompat.getDrawable(context, i);
        int i5 = ColorUtils + 47;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 54 / 0;
        }
        return drawable;
    }

    public static final int IsEnabledMessageCompanion(Context context, String str) {
        int identifier;
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(context, "");
            Intrinsics.checkNotNullParameter(str, "");
            identifier = context.getResources().getIdentifier(str, "drawable", context.getPackageName());
            int i3 = 28 / 0;
        } else {
            Intrinsics.checkNotNullParameter(context, "");
            Intrinsics.checkNotNullParameter(str, "");
            identifier = context.getResources().getIdentifier(str, "drawable", context.getPackageName());
        }
        int i4 = ColorUtilsCompanion + 103;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return identifier;
    }
}
