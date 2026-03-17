package br.com.xpinc.viewbinding;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0000"}, d2 = {}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ViewViewBindingDelegateKt {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    private static final ViewBinding FlutterError(Function3 function3, ViewGroup viewGroup, boolean z) {
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function3, "");
            Intrinsics.checkNotNullParameter(viewGroup, "");
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "");
            return (ViewBinding) function3.invoke(layoutInflaterFrom, viewGroup, Boolean.valueOf(z));
        }
        Intrinsics.checkNotNullParameter(function3, "");
        Intrinsics.checkNotNullParameter(viewGroup, "");
        LayoutInflater layoutInflaterFrom2 = LayoutInflater.from(viewGroup.getContext());
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom2, "");
        ViewBinding viewBinding = (ViewBinding) function3.invoke(layoutInflaterFrom2, viewGroup, Boolean.valueOf(z));
        int i3 = 37 / 0;
        return viewBinding;
    }

    public static /* synthetic */ ViewBinding ColorUtilsCompanion(Function3 function3, ViewGroup viewGroup, boolean z) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 57;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ViewBinding viewBindingFlutterError = FlutterError(function3, viewGroup, z);
        if (i3 != 0) {
            int i4 = 14 / 0;
        }
        return viewBindingFlutterError;
    }
}
