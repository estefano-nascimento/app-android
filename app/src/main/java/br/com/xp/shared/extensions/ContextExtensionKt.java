package br.com.xp.shared.extensions;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xp.shared.R;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import kotlin.Metadata;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0019\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0003\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0005¢\u0006\u0004\b\u0003\u0010\u0007\u001a\u0011\u0010\u0003\u001a\u00020\b*\u00020\u0000¢\u0006\u0004\b\u0003\u0010\t\u001a)\u0010\u000f\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010\u001a9\u0010\u0013\u001a\u0006*\u00028\u00008\u0000\"\b\b\u0000\u0010\u0012*\u00020\u0011*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0019\u0010\u000f\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0015\u001a\u001b\u0010\u0013\u001a\u0004\u0018\u00010\u0016*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0017\u001a\u0019\u0010\u0018\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0019\u0010\u0003\u001a\u00020\u001a*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\n¢\u0006\u0004\b\u0003\u0010\u001b\u001a\u001d\u0010\u001d\u001a\u00020\u001c*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u001d\u0010\u001e"}, d2 = {"Landroid/content/Context;", "", "p0", "ColorUtils", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;", "Landroid/view/View;", "", "(Landroid/content/Context;Landroid/view/View;)V", "Landroid/view/LayoutInflater;", "(Landroid/content/Context;)Landroid/view/LayoutInflater;", "", "Landroid/view/ViewGroup;", "p1", "", "p2", "FlutterError", "(Landroid/content/Context;ILandroid/view/ViewGroup;Z)Landroid/view/View;", "Landroidx/databinding/ViewDataBinding;", "T", "IsEnabledMessageCompanion", "(Landroid/content/Context;ILandroid/view/ViewGroup;Z)Landroidx/databinding/ViewDataBinding;", "(Landroid/content/Context;I)I", "Landroid/graphics/drawable/Drawable;", "(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;", "IsEnabledMessage", "(Landroid/content/Context;Ljava/lang/String;)I", "Landroid/util/TypedValue;", "(Landroid/content/Context;I)Landroid/util/TypedValue;", "Landroid/widget/ImageView;", "ColorUtilsCompanion", "(Landroid/content/Context;Ljava/lang/Integer;)Landroid/widget/ImageView;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ContextExtensionKt {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    public static /* synthetic */ Object IsEnabledMessage(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i6;
        int i8 = ~((~i3) | i7);
        int i9 = (~i2) | (~(i7 | i3));
        int i10 = i3 | i2 | i7;
        int i11 = i2 + i6 + i + (1635157569 * i4) + ((-1141649966) * i5);
        int i12 = i11 * i11;
        int i13 = (((-1186836012) * i2) - 711983104) + (488484398 * i6) + (i8 * 1309823443) + (1309823443 * i9) + ((-1309823443) * i10) + (1798307840 * i) + (1462763520 * i4) + (1566572544 * i5) + (1631846400 * i12);
        int i14 = (i2 * 1521345644) + 2088555610 + (i6 * 1521346098) + (i8 * (-227)) + (i9 * (-227)) + (i10 * 227) + (i * 1521345871) + (i4 * (-1382509809)) + (i5 * 37969358) + (i12 * (-671350784));
        return i13 + ((i14 * i14) * (-1069809664)) != 1 ? FlutterError(objArr) : ColorUtilsCompanion(objArr);
    }

    public static final String ColorUtils(Context context, String str) throws IOException {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(str, "");
        InputStream inputStreamOpen = context.getAssets().open(str);
        Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "");
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, Charsets.UTF_8), 8192);
        try {
            String text = TextStreamsKt.readText(bufferedReader);
            CloseableKt.closeFinally(bufferedReader, null);
            int i2 = ColorUtilsCompanion + 105;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return text;
        } finally {
        }
    }

    public static final void ColorUtils(Context context, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(view, "");
        Object systemService = context.getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(view.getWindowToken(), 0);
        int i4 = ColorUtilsCompanion + 9;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public static final LayoutInflater ColorUtils(Context context) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(context, "");
            Object systemService = context.getSystemService("layout_inflater");
            Intrinsics.checkNotNull(systemService, "");
            return (LayoutInflater) systemService;
        }
        Intrinsics.checkNotNullParameter(context, "");
        Object systemService2 = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService2, "");
        int i3 = 9 / 0;
        return (LayoutInflater) systemService2;
    }

    public static final View FlutterError(Context context, int i, ViewGroup viewGroup, boolean z) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 113;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(viewGroup, "");
        View viewInflate = ColorUtils(context).inflate(i, viewGroup, z);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "");
        int i5 = FlutterError + 75;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return viewInflate;
    }

    public static final <T extends ViewDataBinding> T IsEnabledMessageCompanion(Context context, int i, ViewGroup viewGroup, boolean z) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 77;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        T t = (T) DataBindingUtil.inflate(ColorUtils(context), i, viewGroup, z);
        int i5 = ColorUtilsCompanion + 31;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return t;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        int color;
        Context context = (Context) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 21;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(context, "");
            color = ContextCompat.getColor(context, iIntValue);
            int i3 = 60 / 0;
        } else {
            Intrinsics.checkNotNullParameter(context, "");
            color = ContextCompat.getColor(context, iIntValue);
        }
        int i4 = ColorUtilsCompanion + 101;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return Integer.valueOf(color);
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final Drawable IsEnabledMessageCompanion(Context context, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 41;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        Drawable drawable = ContextCompat.getDrawable(context, i);
        int i5 = FlutterError + 83;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 71 / 0;
        }
        return drawable;
    }

    public static final int IsEnabledMessage(Context context, String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(str, "");
        int identifier = context.getResources().getIdentifier(str, "drawable", context.getPackageName());
        int i4 = FlutterError + 49;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return identifier;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final TypedValue ColorUtils(Context context, int i) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i, typedValue, true);
        int i3 = FlutterError + 85;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return typedValue;
    }

    public static /* synthetic */ ImageView ColorUtilsCompanion$default(Context context, Integer num, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 99;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
            num = null;
        }
        ImageView imageView = (ImageView) IsEnabledMessage(new Object[]{context, num}, RxAppBarLayout.ColorUtilsCompanion(), -1601561324, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 1601561324);
        int i4 = ColorUtilsCompanion + 7;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return imageView;
        }
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Context context = (Context) objArr[0];
        Integer num = (Integer) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        ImageView imageView = new ImageView(context);
        int dimension = (int) context.getResources().getDimension(R.dimen.FlutterError);
        int dimension2 = (int) context.getResources().getDimension(R.dimen.IsEnabledMessage);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(dimension, dimension);
        layoutParams.gravity = 8388613;
        layoutParams.bottomMargin = dimension2;
        imageView.setLayoutParams(layoutParams);
        imageView.setImageResource(R.drawable.FlutterError);
        ExtentionsKt.ColorUtils(imageView, ((Integer) IsEnabledMessage(new Object[]{context, Integer.valueOf(ColorUtils(context, R.attr.ColorUtilsCompanion).resourceId)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
        if (num != null) {
            int i2 = FlutterError + 3;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                imageView.setId(num.intValue());
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            imageView.setId(num.intValue());
            int i3 = FlutterError + 85;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        return imageView;
    }

    private static ImageView ColorUtilsCompanion(Context context, Integer num) {
        return (ImageView) IsEnabledMessage(new Object[]{context, num}, RxAppBarLayout.ColorUtilsCompanion(), -1601561324, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 1601561324);
    }

    public static final int FlutterError(Context context, int i) {
        return ((Integer) IsEnabledMessage(new Object[]{context, Integer.valueOf(i)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue();
    }
}
