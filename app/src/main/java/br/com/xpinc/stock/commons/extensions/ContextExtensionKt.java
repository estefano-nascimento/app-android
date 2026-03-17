package br.com.xpinc.stock.commons.extensions;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import kotlin.Metadata;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0019\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0011\u0010\u0003\u001a\u00020\u0005*\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0006\u001a\u0019\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\t\u001a9\u0010\b\u001a\u0006*\u00028\u00008\u0000\"\b\b\u0000\u0010\u000b*\u00020\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\b\u0010\u0010\u001a\u0019\u0010\u0011\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0007¢\u0006\u0004\b\u0011\u0010\t\u001a\u001b\u0010\u0013\u001a\u0004\u0018\u00010\u0012*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0019\u0010\u0016\u001a\u00020\u0015*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0007¢\u0006\u0004\b\u0016\u0010\u0017"}, d2 = {"Landroid/content/Context;", "", "p0", "IsEnabledMessageCompanion", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;", "Landroid/view/LayoutInflater;", "(Landroid/content/Context;)Landroid/view/LayoutInflater;", "", "IsEnabledMessage", "(Landroid/content/Context;I)I", "Landroidx/databinding/ViewDataBinding;", "T", "Landroid/view/ViewGroup;", "p1", "", "p2", "(Landroid/content/Context;ILandroid/view/ViewGroup;Z)Landroidx/databinding/ViewDataBinding;", "ColorUtils", "Landroid/graphics/drawable/Drawable;", "FlutterError", "(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;", "Landroid/util/TypedValue;", "ColorUtilsCompanion", "(Landroid/content/Context;I)Landroid/util/TypedValue;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ContextExtensionKt {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    public static final String IsEnabledMessageCompanion(Context context, String str) throws IOException {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(str, "");
        InputStream inputStreamOpen = context.getAssets().open(str);
        Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "");
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, Charsets.UTF_8), 8192);
        try {
            String text = TextStreamsKt.readText(bufferedReader);
            CloseableKt.closeFinally(bufferedReader, null);
            int i2 = ColorUtils + 77;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return text;
        } finally {
        }
    }

    public static final LayoutInflater IsEnabledMessageCompanion(Context context) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        ColorUtils = i2 % 128;
        Object obj = null;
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
        int i3 = IsEnabledMessage + 81;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            return layoutInflater;
        }
        obj.hashCode();
        throw null;
    }

    public static final int IsEnabledMessage(Context context, int i) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i, typedValue, true);
        int i3 = typedValue.resourceId;
        int i4 = ColorUtils + 97;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 7 / 0;
        }
        return i3;
    }

    public static final <T extends ViewDataBinding> T IsEnabledMessage(Context context, int i, ViewGroup viewGroup, boolean z) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 97;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            Intrinsics.checkNotNullParameter(context, "");
            DataBindingUtil.inflate(IsEnabledMessageCompanion(context), i, viewGroup, z);
            throw null;
        }
        Intrinsics.checkNotNullParameter(context, "");
        T t = (T) DataBindingUtil.inflate(IsEnabledMessageCompanion(context), i, viewGroup, z);
        int i4 = ColorUtils + 47;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 6 / 0;
        }
        return t;
    }

    public static final int ColorUtils(Context context, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 89;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        int color = ContextCompat.getColor(context, i);
        int i5 = IsEnabledMessage + 1;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return color;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final Drawable FlutterError(Context context, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 65;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        Drawable drawable = ContextCompat.getDrawable(context, i);
        int i5 = ColorUtils + 111;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return drawable;
    }

    public static final TypedValue ColorUtilsCompanion(Context context, int i) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i, typedValue, true);
        int i3 = ColorUtils + 117;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return typedValue;
    }
}
