package br.com.xpinc.viewbinding;

import android.view.LayoutInflater;
import androidx.fragment.app.Fragment;
import androidx.viewbinding.ViewBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0007\u0010\bJ$\u0010\f\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00020\t2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\nH\u0096\u0002¢\u0006\u0004\b\f\u0010\rR \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/viewbinding/FragmentInflaterViewBindingDelegate;", "Landroidx/viewbinding/ViewBinding;", "VB", "Lbr/com/xpinc/viewbinding/LifecycleViewBindingDelegate;", "Lkotlin/Function1;", "Landroid/view/LayoutInflater;", "p0", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "Landroidx/fragment/app/Fragment;", "Lkotlin/reflect/KProperty;", "p1", "IsEnabledMessageCompanion", "(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KProperty;)Landroidx/viewbinding/ViewBinding;", "FlutterError", "Lkotlin/jvm/functions/Function1;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FragmentInflaterViewBindingDelegate<VB extends ViewBinding> extends LifecycleViewBindingDelegate<VB> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Function1<LayoutInflater, VB> ColorUtils;

    @Override // kotlin.properties.ReadOnlyProperty
    public final /* synthetic */ Object getValue(Fragment fragment, KProperty kProperty) {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        IsEnabledMessageCompanion = i2 % 128;
        Fragment fragment2 = fragment;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion(fragment2, kProperty);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ViewBinding viewBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(fragment2, kProperty);
        int i3 = ColorUtils + 67;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 63 / 0;
        }
        return viewBindingIsEnabledMessageCompanion;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FragmentInflaterViewBindingDelegate(Function1<? super LayoutInflater, ? extends VB> function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.ColorUtils = function1;
    }

    public final VB IsEnabledMessageCompanion(Fragment p0, KProperty<?> p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            ColorUtils();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        VB vbColorUtils = ColorUtils();
        if (vbColorUtils != null) {
            return vbColorUtils;
        }
        if (!FlutterError(p0)) {
            IsEnabledMessageCompanion(p0);
            Function1<LayoutInflater, VB> function1 = this.ColorUtils;
            LayoutInflater layoutInflater = p0.getLayoutInflater();
            Intrinsics.checkNotNullExpressionValue(layoutInflater, "");
            VB vbInvoke = function1.invoke(layoutInflater);
            FlutterError(vbInvoke);
            return vbInvoke;
        }
        int i3 = ColorUtils + 97;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        System.out.println((Object) "Should not attempt to get bindings when Fragment views are destroyed.");
        Function1<LayoutInflater, VB> function12 = this.ColorUtils;
        LayoutInflater layoutInflater2 = p0.getLayoutInflater();
        Intrinsics.checkNotNullExpressionValue(layoutInflater2, "");
        return function12.invoke(layoutInflater2);
    }
}
