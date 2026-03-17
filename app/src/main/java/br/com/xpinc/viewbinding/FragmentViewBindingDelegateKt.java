package br.com.xpinc.viewbinding;

import android.view.LayoutInflater;
import android.view.View;
import androidx.viewbinding.ViewBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a1\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a1\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Landroidx/viewbinding/ViewBinding;", "VB", "Lkotlin/Function1;", "Landroid/view/LayoutInflater;", "p0", "Lbr/com/xpinc/viewbinding/FragmentInflaterViewBindingDelegate;", "ColorUtilsCompanion", "(Lkotlin/jvm/functions/Function1;)Lbr/com/xpinc/viewbinding/FragmentInflaterViewBindingDelegate;", "Landroid/view/View;", "Lbr/com/xpinc/viewbinding/FragmentBindViewBindingDelegate;", "IsEnabledMessageCompanion", "(Lkotlin/jvm/functions/Function1;)Lbr/com/xpinc/viewbinding/FragmentBindViewBindingDelegate;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class FragmentViewBindingDelegateKt {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    public static final <VB extends ViewBinding> FragmentInflaterViewBindingDelegate<VB> ColorUtilsCompanion(Function1<? super LayoutInflater, ? extends VB> function1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        FragmentInflaterViewBindingDelegate<VB> fragmentInflaterViewBindingDelegate = new FragmentInflaterViewBindingDelegate<>(function1);
        int i2 = IsEnabledMessageCompanion + 93;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return fragmentInflaterViewBindingDelegate;
    }

    public static final <VB extends ViewBinding> FragmentBindViewBindingDelegate<VB> IsEnabledMessageCompanion(Function1<? super View, ? extends VB> function1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        FragmentBindViewBindingDelegate<VB> fragmentBindViewBindingDelegate = new FragmentBindViewBindingDelegate<>(function1);
        int i2 = IsEnabledMessageCompanion + 123;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return fragmentBindViewBindingDelegate;
    }
}
