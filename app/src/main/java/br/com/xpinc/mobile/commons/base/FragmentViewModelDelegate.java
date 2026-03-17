package br.com.xpinc.mobile.commons.base;

import androidx.fragment.app.Fragment;
import androidx.view.ViewModelProvider;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0003B+\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ$\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00020\u00042\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\rH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ,\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u00042\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\r2\u0006\u0010\n\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0018"}, d2 = {"Lbr/com/xpinc/mobile/commons/base/FragmentViewModelDelegate;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "T", "Lkotlin/properties/ReadWriteProperty;", "Landroidx/fragment/app/Fragment;", "Lkotlin/reflect/KClass;", "p0", "p1", "Lkotlin/Function0;", "Lbr/com/xpinc/mobile/commons/base/DaggerViewModelFactory;", "p2", "<init>", "(Lkotlin/reflect/KClass;Landroidx/fragment/app/Fragment;Lkotlin/jvm/functions/Function0;)V", "Lkotlin/reflect/KProperty;", "FlutterError", "(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KProperty;)Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "", "IsEnabledMessageCompanion", "(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KProperty;Lbr/com/xpinc/mobile/commons/base/BaseViewModel;)V", "ColorUtilsCompanion", "Lkotlin/reflect/KClass;", "IsEnabledMessage", "ColorUtils", "Landroidx/fragment/app/Fragment;", "Lkotlin/jvm/functions/Function0;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FragmentViewModelDelegate<T extends BaseViewModel> implements ReadWriteProperty<Fragment, T> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Fragment IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final KClass<T> IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Function0<DaggerViewModelFactory> ColorUtils;

    public FragmentViewModelDelegate(KClass<T> kClass, Fragment fragment, Function0<DaggerViewModelFactory> function0) {
        Intrinsics.checkNotNullParameter(kClass, "");
        Intrinsics.checkNotNullParameter(fragment, "");
        Intrinsics.checkNotNullParameter(function0, "");
        this.IsEnabledMessage = kClass;
        this.IsEnabledMessageCompanion = fragment;
        this.ColorUtils = function0;
    }

    @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
    public final /* synthetic */ Object getValue(Object obj, KProperty kProperty) {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        BaseViewModel baseViewModelFlutterError = FlutterError((Fragment) obj, kProperty);
        int i4 = FlutterError + 93;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return baseViewModelFlutterError;
        }
        throw null;
    }

    @Override // kotlin.properties.ReadWriteProperty
    public final /* synthetic */ void setValue(Fragment fragment, KProperty kProperty, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        FlutterError = i2 % 128;
        Fragment fragment2 = fragment;
        BaseViewModel baseViewModel = (BaseViewModel) obj;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(fragment2, kProperty, baseViewModel);
            return;
        }
        IsEnabledMessageCompanion(fragment2, kProperty, baseViewModel);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public final T FlutterError(Fragment p0, KProperty<?> p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        T t = (T) new ViewModelProvider(this.IsEnabledMessageCompanion, this.ColorUtils.invoke()).get(JvmClassMappingKt.getJavaClass((KClass) this.IsEnabledMessage));
        p0.getLifecycle().addObserver(t);
        int i2 = IsEnabledMessageCompanion + 93;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return t;
    }

    private static void IsEnabledMessageCompanion(Fragment p0, KProperty<?> p1, T p2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        if (i3 == 0) {
            Intrinsics.checkNotNullParameter(p2, "");
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p2, "");
        int i4 = IsEnabledMessageCompanion + 53;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }
}
