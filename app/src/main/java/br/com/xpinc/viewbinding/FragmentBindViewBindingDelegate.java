package br.com.xpinc.viewbinding;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.Fragment;
import androidx.viewbinding.ViewBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0007\u0010\bJ$\u0010\f\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00020\t2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\nH\u0096\u0002¢\u0006\u0004\b\f\u0010\rR \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/viewbinding/FragmentBindViewBindingDelegate;", "Landroidx/viewbinding/ViewBinding;", "VB", "Lbr/com/xpinc/viewbinding/LifecycleViewBindingDelegate;", "Lkotlin/Function1;", "Landroid/view/View;", "p0", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "Landroidx/fragment/app/Fragment;", "Lkotlin/reflect/KProperty;", "p1", "ColorUtils", "(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KProperty;)Landroidx/viewbinding/ViewBinding;", "FlutterError", "Lkotlin/jvm/functions/Function1;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FragmentBindViewBindingDelegate<VB extends ViewBinding> extends LifecycleViewBindingDelegate<VB> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Function1<View, VB> ColorUtils;

    @Override // kotlin.properties.ReadOnlyProperty
    public final /* synthetic */ Object getValue(Fragment fragment, KProperty kProperty) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ViewBinding viewBindingColorUtils = ColorUtils(fragment, kProperty);
        int i4 = IsEnabledMessageCompanion + 79;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return viewBindingColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FragmentBindViewBindingDelegate(Function1<? super View, ? extends VB> function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.ColorUtils = function1;
    }

    public final VB ColorUtils(Fragment p0, KProperty<?> p1) {
        ViewParent parent;
        ViewParent parent2;
        VB vbInvoke;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        View view = p0.getView();
        if (view != null) {
            int i2 = IsEnabledMessage + 69;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                view.getParent();
                viewGroup.hashCode();
                throw null;
            }
            parent = view.getParent();
        } else {
            parent = null;
        }
        if (!Intrinsics.areEqual(parent, ColorUtilsCompanion())) {
            ColorUtilsCompanion(null);
            FlutterError((ViewBinding) null);
        }
        VB vbColorUtils = ColorUtils();
        if (vbColorUtils != null) {
            int i3 = IsEnabledMessage + 119;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return vbColorUtils;
        }
        if (FlutterError(p0)) {
            int i5 = IsEnabledMessage + 33;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                System.out.println((Object) "Should not attempt to get bindings when Fragment views are destroyed.");
                ColorUtilsCompanion(null);
                Function1<View, VB> function1 = this.ColorUtils;
                View viewRequireView = p0.requireView();
                Intrinsics.checkNotNullExpressionValue(viewRequireView, "");
                function1.invoke(viewRequireView);
                throw null;
            }
            System.out.println((Object) "Should not attempt to get bindings when Fragment views are destroyed.");
            ColorUtilsCompanion(null);
            Function1<View, VB> function12 = this.ColorUtils;
            View viewRequireView2 = p0.requireView();
            Intrinsics.checkNotNullExpressionValue(viewRequireView2, "");
            vbInvoke = function12.invoke(viewRequireView2);
        } else {
            View view2 = p0.getView();
            if (view2 != null) {
                parent2 = view2.getParent();
                int i6 = IsEnabledMessageCompanion + 43;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
            } else {
                int i8 = IsEnabledMessageCompanion + 53;
                IsEnabledMessage = i8 % 128;
                int i9 = i8 % 2;
                parent2 = null;
            }
            ColorUtilsCompanion(parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null);
            IsEnabledMessageCompanion(p0);
            Function1<View, VB> function13 = this.ColorUtils;
            View viewRequireView3 = p0.requireView();
            Intrinsics.checkNotNullExpressionValue(viewRequireView3, "");
            vbInvoke = function13.invoke(viewRequireView3);
            FlutterError(vbInvoke);
        }
        int i10 = IsEnabledMessage + 81;
        IsEnabledMessageCompanion = i10 % 128;
        int i11 = i10 % 2;
        return vbInvoke;
    }
}
