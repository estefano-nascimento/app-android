package br.com.xpinc.widgets.core.extensions;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a5\u0010\f\u001a\u00028\u0000\"\b\b\u0000\u0010\u0005*\u00020\u0004*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\r\u001a\u001b\u0010\u000f\u001a\u0004\u0018\u00010\u0006*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010"}, d2 = {"Landroid/content/Context;", "Landroid/view/LayoutInflater;", "ColorUtilsCompanion", "(Landroid/content/Context;)Landroid/view/LayoutInflater;", "Landroidx/databinding/ViewDataBinding;", "T", "", "p0", "Landroid/view/ViewGroup;", "p1", "", "p2", "FlutterError", "(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroidx/databinding/ViewDataBinding;", "", "IsEnabledMessageCompanion", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/Integer;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ContextExtKt {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    private static LayoutInflater ColorUtilsCompanion(Context context) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "");
        LayoutInflater layoutInflater = (LayoutInflater) systemService;
        int i4 = ColorUtilsCompanion + 1;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return layoutInflater;
    }

    public static final <T extends ViewDataBinding> T FlutterError(Context context, int i, ViewGroup viewGroup) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 27;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        T t = (T) DataBindingUtil.inflate(ColorUtilsCompanion(context), i, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(t, "");
        int i5 = ColorUtilsCompanion + 93;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return t;
        }
        throw null;
    }

    public static final Integer IsEnabledMessageCompanion(Context context, String str) {
        Integer numValueOf;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        IsEnabledMessageCompanion = i2 % 128;
        Integer num = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(context, "");
            Intrinsics.checkNotNullParameter(str, "");
            context.getResources();
            throw null;
        }
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(str, "");
        Resources resources = context.getResources();
        if (resources != null) {
            numValueOf = Integer.valueOf(resources.getIdentifier(str, "style", context.getPackageName()));
        } else {
            int i3 = IsEnabledMessageCompanion + 47;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            numValueOf = null;
        }
        if (numValueOf == null || numValueOf.intValue() != 0) {
            num = numValueOf;
        }
        int i5 = ColorUtilsCompanion + 101;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }
}
