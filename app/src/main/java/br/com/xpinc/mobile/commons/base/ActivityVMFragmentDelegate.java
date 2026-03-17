package br.com.xpinc.mobile.commons.base;

import androidx.fragment.app.Fragment;
import androidx.view.ViewModelProvider;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0003B#\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\r\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00020\u00042\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\fH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0018\u0010\r\u001a\u0004\u0018\u00018\u00008\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014"}, d2 = {"Lbr/com/xpinc/mobile/commons/base/ActivityVMFragmentDelegate;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "T", "Lkotlin/properties/ReadOnlyProperty;", "Landroidx/fragment/app/Fragment;", "Lkotlin/reflect/KClass;", "p0", "Lkotlin/Function0;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "p1", "<init>", "(Lkotlin/reflect/KClass;Lkotlin/jvm/functions/Function0;)V", "Lkotlin/reflect/KProperty;", "IsEnabledMessage", "(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KProperty;)Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lkotlin/reflect/KClass;", "FlutterError", "ColorUtils", "Lkotlin/jvm/functions/Function0;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ActivityVMFragmentDelegate<T extends BaseViewModel> implements ReadOnlyProperty<Fragment, T> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final Function0<ViewModelProvider.Factory> ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final KClass<T> FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public T IsEnabledMessage;

    /* JADX WARN: Multi-variable type inference failed */
    public ActivityVMFragmentDelegate(KClass<T> kClass, Function0<? extends ViewModelProvider.Factory> function0) {
        Intrinsics.checkNotNullParameter(kClass, "");
        Intrinsics.checkNotNullParameter(function0, "");
        this.FlutterError = kClass;
        this.ColorUtils = function0;
    }

    @Override // kotlin.properties.ReadOnlyProperty
    public final /* synthetic */ Object getValue(Fragment fragment, KProperty kProperty) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        BaseViewModel baseViewModelIsEnabledMessage = IsEnabledMessage(fragment, kProperty);
        if (i3 == 0) {
            int i4 = 57 / 0;
        }
        return baseViewModelIsEnabledMessage;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0029 A[PHI: r5
      0x0029: PHI (r5v2 T extends br.com.xpinc.mobile.commons.base.BaseViewModel) = 
      (r5v1 T extends br.com.xpinc.mobile.commons.base.BaseViewModel)
      (r5v9 T extends br.com.xpinc.mobile.commons.base.BaseViewModel)
     binds: [B:47:0x0027, B:44:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final T IsEnabledMessage(androidx.fragment.app.Fragment r4, kotlin.reflect.KProperty<?> r5) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.commons.base.ActivityVMFragmentDelegate.ColorUtilsCompanion
            int r1 = r1 + 115
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.base.ActivityVMFragmentDelegate.FlutterError = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L1f
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            T extends br.com.xpinc.mobile.commons.base.BaseViewModel r5 = r3.IsEnabledMessage
            r1 = 70
            int r1 = r1 / 0
            if (r5 == 0) goto L33
            goto L29
        L1f:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            T extends br.com.xpinc.mobile.commons.base.BaseViewModel r5 = r3.IsEnabledMessage
            if (r5 == 0) goto L33
        L29:
            int r4 = br.com.xpinc.mobile.commons.base.ActivityVMFragmentDelegate.FlutterError
            int r4 = r4 + 9
            int r1 = r4 % 128
            br.com.xpinc.mobile.commons.base.ActivityVMFragmentDelegate.ColorUtilsCompanion = r1
        L31:
            int r4 = r4 % r0
            goto L6e
        L33:
            r5 = r3
            br.com.xpinc.mobile.commons.base.ActivityVMFragmentDelegate r5 = (br.com.xpinc.mobile.commons.base.ActivityVMFragmentDelegate) r5
            androidx.fragment.app.FragmentActivity r4 = r4.requireActivity()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r2)
            androidx.lifecycle.ViewModelProvider r5 = new androidx.lifecycle.ViewModelProvider
            r1 = r4
            androidx.lifecycle.ViewModelStoreOwner r1 = (androidx.view.ViewModelStoreOwner) r1
            kotlin.jvm.functions.Function0<androidx.lifecycle.ViewModelProvider$Factory> r2 = r3.ColorUtils
            java.lang.Object r2 = r2.invoke()
            androidx.lifecycle.ViewModelProvider$Factory r2 = (androidx.lifecycle.ViewModelProvider.Factory) r2
            r5.<init>(r1, r2)
            kotlin.reflect.KClass<T extends br.com.xpinc.mobile.commons.base.BaseViewModel> r1 = r3.FlutterError
            java.lang.Class r1 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r1)
            androidx.lifecycle.ViewModel r5 = r5.get(r1)
            br.com.xpinc.mobile.commons.base.BaseViewModel r5 = (br.com.xpinc.mobile.commons.base.BaseViewModel) r5
            androidx.lifecycle.Lifecycle r4 = r4.getLifecycle()
            r1 = r5
            androidx.lifecycle.LifecycleObserver r1 = (androidx.view.LifecycleObserver) r1
            r4.addObserver(r1)
            r3.IsEnabledMessage = r5
            int r4 = br.com.xpinc.mobile.commons.base.ActivityVMFragmentDelegate.ColorUtilsCompanion
            int r4 = r4 + 5
            int r1 = r4 % 128
            br.com.xpinc.mobile.commons.base.ActivityVMFragmentDelegate.FlutterError = r1
            goto L31
        L6e:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.base.ActivityVMFragmentDelegate.IsEnabledMessage(androidx.fragment.app.Fragment, kotlin.reflect.KProperty):br.com.xpinc.mobile.commons.base.BaseViewModel");
    }
}
