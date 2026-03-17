package br.com.xpinc.mobile.soma.base;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import com.google.firebase.dynamiclinks.DynamicLink;
import java.text.NumberFormat;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0004*\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0011\u0010\t\u001a\u00020\b*\u00020\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u0011\u0010\u0005\u001a\u00020\b*\u00020\u0007¢\u0006\u0004\b\u0005\u0010\n\u001a\u0011\u0010\u0002\u001a\u00020\b*\u00020\u0007¢\u0006\u0004\b\u0002\u0010\n\u001a\u0011\u0010\f\u001a\u00020\u000b*\u00020\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u0019\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0005\u0010\u0010\u001a\u0019\u0010\u0002\u001a\u00020\u000e*\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0002\u0010\u0011\u001a\u0019\u0010\t\u001a\u00020\u0012*\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\t\u0010\u0013\u001a!\u0010\t\u001a\u00020\b*\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0001¢\u0006\u0004\b\t\u0010\u0015\u001a\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0016*\u00020\u0000H\u0086\u0010¢\u0006\u0004\b\u0005\u0010\u0017\u001a\u0019\u0010\f\u001a\u00020\b*\u00020\u00182\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\f\u0010\u0019\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0001¢\u0006\u0004\b\u0002\u0010\u001a\u001a\u0011\u0010\t\u001a\u00020\u0001*\u00020\u0004¢\u0006\u0004\b\t\u0010\u001b\u001a\u0019\u0010\u001c\u001a\u00020\u000e*\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0001¢\u0006\u0004\b\u001c\u0010\u001d\u001a!\u0010\u001c\u001a\u00020\u001e*\u00020\u001e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000e¢\u0006\u0004\b\u001c\u0010\u001f\u001a\u0019\u0010\u0005\u001a\u00020\u000e*\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u001d"}, d2 = {"Landroid/content/Context;", "", "IsEnabledMessageCompanion", "(Landroid/content/Context;)Ljava/lang/String;", "", "FlutterError", "(F)F", "Landroid/view/View;", "", "ColorUtilsCompanion", "(Landroid/view/View;)V", "Landroid/view/LayoutInflater;", "ColorUtils", "(Landroid/content/Context;)Landroid/view/LayoutInflater;", "", "p0", "(Landroid/content/Context;I)F", "(Landroid/content/Context;I)I", "Landroid/util/TypedValue;", "(Landroid/content/Context;I)Landroid/util/TypedValue;", "p1", "(Ljava/lang/String;Landroid/view/View;Ljava/lang/String;)V", "Landroid/app/Activity;", "(Landroid/content/Context;)Landroid/app/Activity;", "Landroid/widget/ImageView;", "(Landroid/widget/ImageView;I)V", "(Ljava/lang/String;)Ljava/lang/String;", "(F)Ljava/lang/String;", "IsEnabledMessage", "(Landroid/content/Context;Ljava/lang/String;)I", "Landroid/graphics/drawable/Drawable;", "(Landroid/graphics/drawable/Drawable;II)Landroid/graphics/drawable/Drawable;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ExtentionsKt {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i4;
        int i8 = ~i6;
        int i9 = (~(i8 | i3)) | i7;
        int i10 = ~i3;
        int i11 = ~(i8 | i10 | i4);
        int i12 = (~(i3 | i7)) | i8 | (~(i10 | i4));
        int i13 = i4 + i6 + i + (325770565 * i2) + ((-1284996642) * i5);
        int i14 = i13 * i13;
        int i15 = ((789042555 * i4) - 1205338112) + ((-1364710777) * i6) + (i9 * 1076876666) + (1076876666 * i11) + ((-1076876666) * i12) + ((-287834112) * i) + ((-667418624) * i2) + ((-145752064) * i5) + (1116340224 * i14);
        int i16 = (i4 * (-1991011123)) + 595473426 + (i6 * (-1991009311)) + (i9 * (-906)) + (i11 * (-906)) + (i12 * 906) + (i * (-1991010217)) + (i2 * (-1223611789)) + (i5 * (-291900814)) + (i14 * (-1931083776));
        int i17 = i15 + (i16 * i16 * (-1558839296));
        return i17 != 1 ? i17 != 2 ? IsEnabledMessageCompanion(objArr) : IsEnabledMessage(objArr) : ColorUtilsCompanion(objArr);
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Context context = (Context) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        String string = context.getResources().getString(R.string.IsEnabledMessageCompanion);
        Intrinsics.checkNotNullExpressionValue(string, "");
        int i4 = ColorUtils + 5;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 38 / 0;
        }
        return string;
    }

    public static final float FlutterError(float f) {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        float fApplyDimension = TypedValue.applyDimension(0, f, Resources.getSystem().getDisplayMetrics());
        int i4 = IsEnabledMessage + 117;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return fApplyDimension;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        int i = 0;
        View view = (View) objArr[0];
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 93;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            Intrinsics.checkNotNullParameter(view, "");
            i = 1;
        } else {
            Intrinsics.checkNotNullParameter(view, "");
        }
        view.setVisibility(i);
        int i4 = IsEnabledMessage + 51;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    public static final void FlutterError(View view) {
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 49;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            Intrinsics.checkNotNullParameter(view, "");
            i = 117;
        } else {
            Intrinsics.checkNotNullParameter(view, "");
            i = 8;
        }
        view.setVisibility(i);
    }

    public static final void IsEnabledMessageCompanion(View view) {
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtils + 91;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            Intrinsics.checkNotNullParameter(view, "");
            i = 3;
        } else {
            Intrinsics.checkNotNullParameter(view, "");
            i = 4;
        }
        view.setVisibility(i);
        int i4 = ColorUtils + 75;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final LayoutInflater ColorUtils(Context context) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(context, "");
            Object systemService = context.getSystemService("layout_inflater");
            Intrinsics.checkNotNull(systemService, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(context, "");
        Object systemService2 = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService2, "");
        LayoutInflater layoutInflater = (LayoutInflater) systemService2;
        int i3 = IsEnabledMessage + 91;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return layoutInflater;
    }

    public static final float FlutterError(Context context, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 43;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        float dimension = context.getResources().getDimension(i);
        int i5 = ColorUtils + 19;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return dimension;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final int IsEnabledMessageCompanion(Context context, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 57;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            Intrinsics.checkNotNullParameter(context, "");
            ContextCompat.getColor(context, i);
            throw null;
        }
        Intrinsics.checkNotNullParameter(context, "");
        int color = ContextCompat.getColor(context, i);
        int i4 = IsEnabledMessage + 15;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return color;
        }
        throw null;
    }

    public static final TypedValue ColorUtilsCompanion(Context context, int i) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i, typedValue, true);
        int i3 = IsEnabledMessage + 3;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return typedValue;
    }

    public static final void ColorUtilsCompanion(String str, View view, String str2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(view, "");
        Intrinsics.checkNotNullParameter(str2, "");
        ClipboardManager clipboardManager = (ClipboardManager) view.getContext().getSystemService("clipboard");
        ClipData clipDataNewPlainText = ClipData.newPlainText(str2, str);
        if (clipboardManager != null) {
            int i4 = ColorUtils + 77;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                clipboardManager.setPrimaryClip(clipDataNewPlainText);
                throw null;
            }
            clipboardManager.setPrimaryClip(clipDataNewPlainText);
        }
        view.performHapticFeedback(1, 2);
    }

    public static final Activity FlutterError(Context context) {
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(context, "");
            int i3 = 81 / 0;
        } else {
            Intrinsics.checkNotNullParameter(context, "");
        }
        while (!(context instanceof Activity)) {
            if (context instanceof ContextThemeWrapper) {
                int i4 = IsEnabledMessage + 119;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    ((ContextThemeWrapper) context).getBaseContext();
                    throw null;
                }
                context = ((ContextThemeWrapper) context).getBaseContext();
                if (context == null) {
                    return null;
                }
            } else if (!(context instanceof android.view.ContextThemeWrapper) || (context = ((android.view.ContextThemeWrapper) context).getBaseContext()) == null) {
                return null;
            }
        }
        int i5 = ColorUtils;
        int i6 = i5 + 17;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        Activity activity = (Activity) context;
        int i8 = i5 + 67;
        IsEnabledMessage = i8 % 128;
        int i9 = i8 % 2;
        return activity;
    }

    public static final void ColorUtils(ImageView imageView, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 115;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            Intrinsics.checkNotNullParameter(imageView, "");
            imageView.getDrawable();
            throw null;
        }
        Intrinsics.checkNotNullParameter(imageView, "");
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            imageView.setImageDrawable(DrawableCompat.WakelockPlusApi(drawable.mutate()));
            DrawableCompat.ColorUtils(imageView.getDrawable(), i);
            int i4 = ColorUtils + 63;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    public static final String IsEnabledMessageCompanion(String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        String strReplace = new Regex("\\s").replace(str, "");
        int i2 = IsEnabledMessage + 73;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return strReplace;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final String ColorUtilsCompanion(float f) {
        int i = 2 % 2;
        NumberFormat currencyInstance = NumberFormat.getCurrencyInstance(new Locale(DynamicLink.ItunesConnectAnalyticsParameters.KEY_ITUNES_CONNECT_PT, "BR"));
        currencyInstance.setMaximumFractionDigits(0);
        String str = currencyInstance.format(Float.valueOf(f));
        Intrinsics.checkNotNullExpressionValue(str, "");
        int i2 = IsEnabledMessage + 17;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public static final int IsEnabledMessage(Context context, String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(str, "");
        int identifier = context.getResources().getIdentifier(str, "drawable", context.getPackageName());
        int i4 = IsEnabledMessage + 85;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return identifier;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final Drawable IsEnabledMessage(Drawable drawable, int i, int i2) {
        Rect bounds;
        int i3;
        int i4 = 2 % 2;
        int i5 = IsEnabledMessage + 11;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            Intrinsics.checkNotNullParameter(drawable, "");
            bounds = drawable.getBounds();
            Intrinsics.checkNotNullExpressionValue(bounds, "");
            bounds.right = bounds.left / i;
            i3 = bounds.top - i2;
        } else {
            Intrinsics.checkNotNullParameter(drawable, "");
            bounds = drawable.getBounds();
            Intrinsics.checkNotNullExpressionValue(bounds, "");
            bounds.right = bounds.left + i;
            i3 = bounds.top + i2;
        }
        bounds.bottom = i3;
        drawable.setBounds(bounds);
        int i6 = ColorUtils + 31;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            return drawable;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Context context = (Context) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(str, "");
        int identifier = context.getResources().getIdentifier(str, TtmlNode.ATTR_TTS_COLOR, context.getPackageName());
        int i4 = IsEnabledMessage + 99;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return Integer.valueOf(identifier);
    }

    public static final void ColorUtilsCompanion(View view) {
        ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{view}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
    }

    public static final String IsEnabledMessageCompanion(Context context) {
        return (String) ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{context}, 1738735734, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -1738735734);
    }

    public static final int FlutterError(Context context, String str) {
        return ((Integer) ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{context, str}, -1496407392, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 1496407393)).intValue();
    }
}
