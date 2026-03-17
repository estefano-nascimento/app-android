package br.com.xp.xpcharts.chart.util;

import android.content.Context;
import android.util.TypedValue;
import androidx.core.content.ContextCompat;
import br.com.xp.xpcharts.chart.R;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\u001a%\u0010\u0004\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a#\u0010\n\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Landroid/content/Context;", "", "p0", "p1", "FlutterError", "(Landroid/content/Context;II)I", "", "ColorUtils", "(Landroid/content/Context;I)Z", "", "ColorUtilsCompanion", "(Landroid/content/Context;II)F"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ContextExtKt {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    public static /* synthetic */ int FlutterError$default(Context context, int i, int i2, int i3, Object obj) {
        int i4 = 2 % 2;
        int i5 = ColorUtils + 101;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0 ? (i3 & 2) != 0 : (i3 & 3) != 0) {
            i2 = R.color.ToggleMessageCompanion;
            int i6 = FlutterError + 97;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
        }
        int iFlutterError = FlutterError(context, i, i2);
        int i8 = ColorUtils + 23;
        FlutterError = i8 % 128;
        int i9 = i8 % 2;
        return iFlutterError;
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Utilize a função do Soma com.xpinc.soma.utils.getColorFromAttr")
    private static int FlutterError(Context context, int i, int i2) {
        int color;
        int i3 = 2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        try {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(i, typedValue, true);
            color = ContextCompat.getColor(context, typedValue.resourceId);
            int i4 = ColorUtils + 115;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        } catch (Exception unused) {
            color = ContextCompat.getColor(context, i2);
        }
        int i6 = FlutterError + 81;
        ColorUtils = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 99 / 0;
        }
        return color;
    }

    public static final boolean ColorUtils(Context context, int i) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        TypedValue typedValue = new TypedValue();
        boolean z = true;
        context.getTheme().resolveAttribute(i, typedValue, true);
        if (typedValue.data == 0) {
            int i3 = ColorUtils + 29;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                z = false;
            }
        }
        int i4 = FlutterError + 67;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public static /* synthetic */ float ColorUtilsCompanion$default(Context context, int i, int i2, int i3, Object obj) {
        int i4 = 2 % 2;
        int i5 = ColorUtils + 85;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        if ((i3 & 2) != 0) {
            i2 = R.dimen.ToggleMessage;
        }
        float fColorUtilsCompanion = ColorUtilsCompanion(context, i, i2);
        int i7 = FlutterError + 5;
        ColorUtils = i7 % 128;
        int i8 = i7 % 2;
        return fColorUtilsCompanion;
    }

    private static float ColorUtilsCompanion(Context context, int i, int i2) {
        float dimension;
        int i3 = 2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        try {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(i, typedValue, true);
            dimension = context.getResources().getDimension(typedValue.resourceId);
        } catch (Exception unused) {
            dimension = context.getResources().getDimension(i2);
        }
        int i4 = ColorUtils + 43;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return dimension;
    }
}
