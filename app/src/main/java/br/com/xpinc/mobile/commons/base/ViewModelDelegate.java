package br.com.xpinc.mobile.commons.base;

import androidx.fragment.app.FragmentActivity;
import androidx.view.ViewModelProvider;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0003B+\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ$\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00020\u00042\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\rH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ,\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u00042\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\r2\u0006\u0010\n\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0017"}, d2 = {"Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "T", "Lkotlin/properties/ReadWriteProperty;", "Landroidx/fragment/app/FragmentActivity;", "Lkotlin/reflect/KClass;", "p0", "p1", "Lkotlin/Function0;", "Lbr/com/xpinc/mobile/commons/base/DaggerViewModelFactory;", "p2", "<init>", "(Lkotlin/reflect/KClass;Landroidx/fragment/app/FragmentActivity;Lkotlin/jvm/functions/Function0;)V", "Lkotlin/reflect/KProperty;", "FlutterError", "(Landroidx/fragment/app/FragmentActivity;Lkotlin/reflect/KProperty;)Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "", "ColorUtilsCompanion", "(Landroidx/fragment/app/FragmentActivity;Lkotlin/reflect/KProperty;Lbr/com/xpinc/mobile/commons/base/BaseViewModel;)V", "Lkotlin/reflect/KClass;", "IsEnabledMessageCompanion", "Landroidx/fragment/app/FragmentActivity;", "IsEnabledMessage", "Lkotlin/jvm/functions/Function0;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ViewModelDelegate<T extends BaseViewModel> implements ReadWriteProperty<FragmentActivity, T> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final KClass<T> FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Function0<DaggerViewModelFactory> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final FragmentActivity IsEnabledMessage;

    public ViewModelDelegate(KClass<T> kClass, FragmentActivity fragmentActivity, Function0<DaggerViewModelFactory> function0) {
        Intrinsics.checkNotNullParameter(kClass, "");
        Intrinsics.checkNotNullParameter(fragmentActivity, "");
        Intrinsics.checkNotNullParameter(function0, "");
        this.FlutterError = kClass;
        this.IsEnabledMessage = fragmentActivity;
        this.IsEnabledMessageCompanion = function0;
    }

    @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
    public final /* synthetic */ Object getValue(Object obj, KProperty kProperty) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        BaseViewModel baseViewModelFlutterError = FlutterError((FragmentActivity) obj, kProperty);
        int i4 = ColorUtils + 83;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return baseViewModelFlutterError;
    }

    @Override // kotlin.properties.ReadWriteProperty
    public final /* synthetic */ void setValue(FragmentActivity fragmentActivity, KProperty kProperty, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(fragmentActivity, kProperty, (BaseViewModel) obj);
        int i4 = IsEnabledMessage + 79;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public final T FlutterError(FragmentActivity p0, KProperty<?> p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        T t = (T) new ViewModelProvider(this.IsEnabledMessage, this.IsEnabledMessageCompanion.invoke()).get(JvmClassMappingKt.getJavaClass((KClass) this.FlutterError));
        p0.getLifecycle().addObserver(t);
        int i2 = IsEnabledMessage + 89;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return t;
    }

    private static void ColorUtilsCompanion(FragmentActivity p0, KProperty<?> p1, T p2) {
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        int i4 = IsEnabledMessage + 35;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 26 / 0;
        }
    }
}
