package br.com.xpinc.stock.home.myadvisory.presentation.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.FragmentViewModelDelegate;
import br.com.xpinc.mobile.commons.widgets.data.WidgetsCache;
import br.com.xpinc.stock.home.myadvisory.databinding.MyAdvisoryFragmentBinding;
import br.com.xpinc.stock.home.myadvisory.presentation.viewmodel.MyAdvisoryViewModel;
import br.com.xpinc.stock.home.myadvisory.presentation.viewmodel.ScreenState;
import com.xpinc.soma.cards.SomaCardText;
import com.xpinc.soma.view.StateComponent;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 !2\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0003R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001b\u0010\u0011\u001a\u00020\u00168CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\"\u0010\u001b\u001a\u00020\u001a8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 "}, d2 = {"Lbr/com/xpinc/stock/home/myadvisory/presentation/view/MyAdvisoryFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "FlutterError", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/home/myadvisory/databinding/MyAdvisoryFragmentBinding;", "ColorUtils", "Lbr/com/xpinc/stock/home/myadvisory/databinding/MyAdvisoryFragmentBinding;", "Lbr/com/xpinc/stock/home/myadvisory/presentation/viewmodel/MyAdvisoryViewModel;", "Lbr/com/xpinc/mobile/commons/base/FragmentViewModelDelegate;", "IsEnabledMessage", "()Lbr/com/xpinc/stock/home/myadvisory/presentation/viewmodel/MyAdvisoryViewModel;", "Lbr/com/xpinc/mobile/commons/widgets/data/WidgetsCache;", "widgetsCache", "Lbr/com/xpinc/mobile/commons/widgets/data/WidgetsCache;", "getWidgetsCache", "()Lbr/com/xpinc/mobile/commons/widgets/data/WidgetsCache;", "setWidgetsCache", "(Lbr/com/xpinc/mobile/commons/widgets/data/WidgetsCache;)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyAdvisoryFragment extends BaseMvvmFragment {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private static int Messages_gKt = 0;
    private static int WakelockPlusApiCompanion = 1;
    private MyAdvisoryFragmentBinding ColorUtils;
    private final FragmentViewModelDelegate FlutterError;

    @Inject
    public WidgetsCache widgetsCache;
    static final /* synthetic */ KProperty<Object>[] IsEnabledMessage = {Reflection.property1(new PropertyReference1Impl(MyAdvisoryFragment.class, "viewModel", "getViewModel()Lbr/com/xpinc/stock/home/myadvisory/presentation/viewmodel/MyAdvisoryViewModel;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public MyAdvisoryFragment() {
        final MyAdvisoryFragment myAdvisoryFragment = this;
        this.FlutterError = new FragmentViewModelDelegate(Reflection.getOrCreateKotlinClass(MyAdvisoryViewModel.class), myAdvisoryFragment, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.stock.home.myadvisory.presentation.view.MyAdvisoryFragment$special$$inlined$appViewModel$1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            private DaggerViewModelFactory IsEnabledMessageCompanion() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 79;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    return myAdvisoryFragment.getFactory();
                }
                myAdvisoryFragment.getFactory();
                throw null;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 53;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryIsEnabledMessageCompanion = IsEnabledMessageCompanion();
                if (i3 == 0) {
                    int i4 = 29 / 0;
                }
                return daggerViewModelFactoryIsEnabledMessageCompanion;
            }
        });
    }

    static {
        int i = WakelockPlusApiCompanion + 9;
        Messages_gKt = i % 128;
        int i2 = i % 2;
    }

    private final MyAdvisoryViewModel IsEnabledMessage() {
        FragmentViewModelDelegate fragmentViewModelDelegate;
        MyAdvisoryFragment myAdvisoryFragment;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            fragmentViewModelDelegate = this.FlutterError;
            myAdvisoryFragment = this;
            kProperty = IsEnabledMessage[1];
        } else {
            fragmentViewModelDelegate = this.FlutterError;
            myAdvisoryFragment = this;
            kProperty = IsEnabledMessage[0];
        }
        MyAdvisoryViewModel myAdvisoryViewModel = (MyAdvisoryViewModel) fragmentViewModelDelegate.FlutterError(myAdvisoryFragment, kProperty);
        int i3 = ColorUtilsCompanion + 57;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return myAdvisoryViewModel;
    }

    public final WidgetsCache getWidgetsCache() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        WidgetsCache widgetsCache = this.widgetsCache;
        if (widgetsCache != null) {
            return widgetsCache;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i4 = IsEnabledMessageCompanion + 7;
        ColorUtilsCompanion = i4 % 128;
        Object obj = null;
        if (i4 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 87;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            MyAdvisoryFragmentBinding myAdvisoryFragmentBindingColorUtils = MyAdvisoryFragmentBinding.ColorUtils(getLayoutInflater());
            this.ColorUtils = myAdvisoryFragmentBindingColorUtils;
            Intrinsics.checkNotNullExpressionValue(myAdvisoryFragmentBindingColorUtils.ColorUtils(), "");
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        MyAdvisoryFragmentBinding myAdvisoryFragmentBindingColorUtils2 = MyAdvisoryFragmentBinding.ColorUtils(getLayoutInflater());
        this.ColorUtils = myAdvisoryFragmentBindingColorUtils2;
        FrameLayout frameLayoutColorUtils = myAdvisoryFragmentBindingColorUtils2.ColorUtils();
        Intrinsics.checkNotNullExpressionValue(frameLayoutColorUtils, "");
        FrameLayout frameLayout = frameLayoutColorUtils;
        int i3 = IsEnabledMessageCompanion + 25;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return frameLayout;
        }
        obj.hashCode();
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        IsEnabledMessage().IsEnabledMessage().observe(getViewLifecycleOwner(), new MyAdvisoryFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.stock.home.myadvisory.presentation.view.MyAdvisoryFragment$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 69;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    MyAdvisoryFragment.FlutterError(this.FlutterError, (ScreenState) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitFlutterError = MyAdvisoryFragment.FlutterError(this.FlutterError, (ScreenState) obj);
                int i4 = IsEnabledMessageCompanion + 19;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return unitFlutterError;
            }
        }));
        int i2 = ColorUtilsCompanion + 27;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 49 / 0;
        }
    }

    private static final Unit IsEnabledMessage(MyAdvisoryFragment myAdvisoryFragment, ScreenState screenState) {
        int i;
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(myAdvisoryFragment, "");
        if (Intrinsics.areEqual(screenState, ScreenState.Idle.INSTANCE)) {
            int i3 = IsEnabledMessageCompanion + 7;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                myAdvisoryFragment.FlutterError();
                i = 3;
                int i4 = i / 0;
            } else {
                myAdvisoryFragment.FlutterError();
            }
        } else {
            if (!Intrinsics.areEqual(screenState, ScreenState.InitWidget.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            int i5 = IsEnabledMessageCompanion + 71;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                myAdvisoryFragment.IsEnabledMessageCompanion();
                i = 65;
                int i42 = i / 0;
            } else {
                myAdvisoryFragment.IsEnabledMessageCompanion();
            }
        }
        Unit unit = Unit.INSTANCE;
        int i6 = IsEnabledMessageCompanion + 95;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return unit;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onDestroyView();
        this.ColorUtils = null;
        int i4 = ColorUtilsCompanion + 49;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void FlutterError() {
        int i = 2 % 2;
        MyAdvisoryFragmentBinding myAdvisoryFragmentBinding = this.ColorUtils;
        if (myAdvisoryFragmentBinding != null) {
            int i2 = IsEnabledMessageCompanion + 23;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            SomaCardText somaCardText = myAdvisoryFragmentBinding.IsEnabledMessage;
            if (somaCardText != null) {
                int i4 = ColorUtilsCompanion + 61;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                somaCardText.setCurrentState(StateComponent.State.WakelockPlusApi);
            }
        }
        int i6 = ColorUtilsCompanion + 125;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        MyAdvisoryFragmentBinding myAdvisoryFragmentBinding = this.ColorUtils;
        if (myAdvisoryFragmentBinding != null) {
            int i2 = ColorUtilsCompanion + 17;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            SomaCardText somaCardText = myAdvisoryFragmentBinding.IsEnabledMessage;
            if (somaCardText != null) {
                int i4 = ColorUtilsCompanion + 65;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                somaCardText.setCurrentState(StateComponent.State.ColorUtilsCompanion);
                if (i5 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/stock/home/myadvisory/presentation/view/MyAdvisoryFragment$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/stock/home/myadvisory/presentation/view/MyAdvisoryFragment;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/stock/home/myadvisory/presentation/view/MyAdvisoryFragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        public static MyAdvisoryFragment IsEnabledMessageCompanion() {
            int i = 2 % 2;
            MyAdvisoryFragment myAdvisoryFragment = new MyAdvisoryFragment();
            int i2 = IsEnabledMessage + 61;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return myAdvisoryFragment;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void setWidgetsCache(WidgetsCache widgetsCache) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 49;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(widgetsCache, "");
        this.widgetsCache = widgetsCache;
        int i4 = ColorUtilsCompanion + 73;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 1 / 0;
        }
    }

    public static /* synthetic */ Unit FlutterError(MyAdvisoryFragment myAdvisoryFragment, ScreenState screenState) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(myAdvisoryFragment, screenState);
        if (i3 != 0) {
            int i4 = 96 / 0;
        }
        return unitIsEnabledMessage;
    }
}
