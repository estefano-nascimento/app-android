package br.com.xpinc.viewbinding;

import android.app.Activity;
import android.view.LayoutInflater;
import androidx.viewbinding.ViewBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Add missing generic type declarations: [VB] */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
public final class ActivityViewBindingDelegateKt$viewBinding$1<VB> implements Function0<VB> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    final /* synthetic */ Function1<LayoutInflater, VB> ColorUtils;
    final /* synthetic */ Activity FlutterError;

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Object invoke() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ViewBinding viewBindingColorUtils = ColorUtils();
        if (i3 == 0) {
            int i4 = 26 / 0;
        }
        return viewBindingColorUtils;
    }

    /* JADX WARN: Incorrect return type in method signature: ()TVB; */
    private ViewBinding ColorUtils() {
        ViewBinding viewBinding;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Function1<LayoutInflater, VB> function1 = this.ColorUtils;
            LayoutInflater layoutInflater = this.FlutterError.getLayoutInflater();
            Intrinsics.checkNotNullExpressionValue(layoutInflater, "");
            viewBinding = (ViewBinding) function1.invoke(layoutInflater);
            int i3 = 85 / 0;
        } else {
            Function1<LayoutInflater, VB> function12 = this.ColorUtils;
            LayoutInflater layoutInflater2 = this.FlutterError.getLayoutInflater();
            Intrinsics.checkNotNullExpressionValue(layoutInflater2, "");
            viewBinding = (ViewBinding) function12.invoke(layoutInflater2);
        }
        int i4 = IsEnabledMessageCompanion + 87;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return viewBinding;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
