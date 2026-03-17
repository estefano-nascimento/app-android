package br.com.xp.push.shoppingCart.presentation.fragment.order.presentation;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import br.com.xp.push.R;
import br.com.xp.push.databinding.FragmentPushOrderBinding;
import br.com.xp.push.shoppingCart.data.model.XPDynamicPushOrder;
import br.com.xp.push.shoppingCart.data.model.XPDynamicPushRolloutOrder;
import br.com.xp.push.shoppingCart.presentation.fragment.order.presentation.PushOrderViewModelState;
import br.com.xp.push.shoppingCart.presentation.fragment.order.presentation.adapter.OrderAdapter;
import br.com.xp.shared.viewmodel.SafeObserver;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.FragmentViewModelDelegate;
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
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0005\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0003R\u001b\u0010\u0014\u001a\u00020\u00118CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0010\u001a\u00020\u00168\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018"}, d2 = {"Lbr/com/xp/push/shoppingCart/presentation/fragment/order/presentation/PushOrderFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "p1", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "ColorUtils", "Lbr/com/xp/push/shoppingCart/presentation/fragment/order/presentation/PushOrderViewModel;", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/base/FragmentViewModelDelegate;", "IsEnabledMessage", "()Lbr/com/xp/push/shoppingCart/presentation/fragment/order/presentation/PushOrderViewModel;", "Lbr/com/xp/push/databinding/FragmentPushOrderBinding;", "FlutterError", "Lbr/com/xp/push/databinding/FragmentPushOrderBinding;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PushOrderFragment extends BaseMvvmFragment {
    static final /* synthetic */ KProperty<Object>[] ColorUtils = {Reflection.property1(new PropertyReference1Impl(PushOrderFragment.class, "vm", "getVm()Lbr/com/xp/push/shoppingCart/presentation/fragment/order/presentation/PushOrderViewModel;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final FragmentViewModelDelegate IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private FragmentPushOrderBinding ColorUtils;

    public PushOrderFragment() {
        final PushOrderFragment pushOrderFragment = this;
        this.IsEnabledMessage = new FragmentViewModelDelegate(Reflection.getOrCreateKotlinClass(PushOrderViewModel.class), pushOrderFragment, new Function0<DaggerViewModelFactory>() { // from class: br.com.xp.push.shoppingCart.presentation.fragment.order.presentation.PushOrderFragment$special$$inlined$appViewModel$1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            private DaggerViewModelFactory ColorUtils() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 93;
                ColorUtilsCompanion = i2 % 128;
                Object obj = null;
                if (i2 % 2 == 0) {
                    pushOrderFragment.getFactory();
                    obj.hashCode();
                    throw null;
                }
                DaggerViewModelFactory factory = pushOrderFragment.getFactory();
                int i3 = IsEnabledMessageCompanion + 69;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    return factory;
                }
                obj.hashCode();
                throw null;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 7;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryColorUtils = ColorUtils();
                int i4 = IsEnabledMessageCompanion + 9;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 81 / 0;
                }
                return daggerViewModelFactoryColorUtils;
            }
        });
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lbr/com/xp/push/shoppingCart/presentation/fragment/order/presentation/PushOrderFragment$Companion;", "", "<init>", "()V", "BUNDLE_ORDER", "", "BUNDLE_ROLLOUT_ORDER", "TAG", "newInstance", "Lbr/com/xp/push/shoppingCart/presentation/fragment/order/presentation/PushOrderFragment;", "order", "Lbr/com/xp/push/shoppingCart/data/model/XPDynamicPushOrder;", "rolloutOrder", "Lbr/com/xp/push/shoppingCart/data/model/XPDynamicPushRolloutOrder;", "push_ricoRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        public static /* synthetic */ PushOrderFragment newInstance$default(Companion companion, XPDynamicPushOrder xPDynamicPushOrder, XPDynamicPushRolloutOrder xPDynamicPushRolloutOrder, int i, Object obj) {
            int i2 = 2 % 2;
            Object obj2 = null;
            if ((i & 1) != 0) {
                int i3 = IsEnabledMessageCompanion + 107;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    int i4 = 23 / 0;
                }
                xPDynamicPushOrder = null;
            }
            if ((i & 2) != 0) {
                int i5 = FlutterError + 29;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    obj2.hashCode();
                    throw null;
                }
                xPDynamicPushRolloutOrder = null;
            }
            return ColorUtils(xPDynamicPushOrder, xPDynamicPushRolloutOrder);
        }

        public static PushOrderFragment ColorUtils(XPDynamicPushOrder xPDynamicPushOrder, XPDynamicPushRolloutOrder xPDynamicPushRolloutOrder) {
            int i = 2 % 2;
            PushOrderFragment pushOrderFragment = new PushOrderFragment();
            Bundle bundle = new Bundle();
            if (xPDynamicPushOrder != null) {
                bundle.putParcelable("BUNDLE_ORDER_URL", xPDynamicPushOrder);
            }
            if (xPDynamicPushRolloutOrder != null) {
                int i2 = FlutterError + 79;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                bundle.putParcelable("BUNDLE_ROLLOUT_ORDER_URL", xPDynamicPushRolloutOrder);
            }
            pushOrderFragment.setArguments(bundle);
            int i4 = FlutterError + 119;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 0 / 0;
            }
            return pushOrderFragment;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = WakelockPlusApiCompanion + 85;
        WakelockPlusApi = i % 128;
        int i2 = i % 2;
    }

    private final PushOrderViewModel IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PushOrderViewModel pushOrderViewModel = (PushOrderViewModel) this.IsEnabledMessage.FlutterError(this, ColorUtils[0]);
        int i4 = IsEnabledMessageCompanion + 121;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return pushOrderViewModel;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(p0);
        getLifecycle().addObserver(IsEnabledMessage());
        ColorUtils();
        int i4 = IsEnabledMessage + 63;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        FragmentPushOrderBinding fragmentPushOrderBinding = (FragmentPushOrderBinding) DataBindingUtil.inflate(p0, R.layout.WakelockPlusApiCodec, p1, false);
        this.ColorUtils = fragmentPushOrderBinding;
        FragmentPushOrderBinding fragmentPushOrderBinding2 = null;
        if (fragmentPushOrderBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i2 = IsEnabledMessageCompanion + 31;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 5 / 5;
            }
            fragmentPushOrderBinding = null;
        }
        fragmentPushOrderBinding.setLifecycleOwner(this);
        FragmentPushOrderBinding fragmentPushOrderBinding3 = this.ColorUtils;
        if (fragmentPushOrderBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentPushOrderBinding3 = null;
        }
        fragmentPushOrderBinding3.IsEnabledMessageCompanion(IsEnabledMessage());
        FragmentPushOrderBinding fragmentPushOrderBinding4 = this.ColorUtils;
        if (fragmentPushOrderBinding4 == null) {
            int i4 = IsEnabledMessage + 97;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i5 == 0) {
                int i6 = 53 / 0;
            }
        } else {
            fragmentPushOrderBinding2 = fragmentPushOrderBinding4;
        }
        return fragmentPushOrderBinding2.getRoot();
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        IsEnabledMessage().IsEnabledMessage().observe(this, new SafeObserver(new Function1() { // from class: br.com.xp.push.shoppingCart.presentation.fragment.order.presentation.PushOrderFragment$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 43;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitM384$r8$lambda$F5u0S2mc3n6DU5rtxys88hzudA = PushOrderFragment.m384$r8$lambda$F5u0S2mc3n6DU5rtxys88hzudA(this.IsEnabledMessage, (PushOrderViewModelState) obj);
                int i5 = FlutterError + 75;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitM384$r8$lambda$F5u0S2mc3n6DU5rtxys88hzudA;
            }
        }));
        int i2 = IsEnabledMessage + 25;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static final Unit IsEnabledMessageCompanion(PushOrderFragment pushOrderFragment, PushOrderViewModelState pushOrderViewModelState) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(pushOrderFragment, "");
        if (!(pushOrderViewModelState instanceof PushOrderViewModelState.InflateAdapter)) {
            throw new NoWhenBranchMatchedException();
        }
        int i2 = IsEnabledMessageCompanion + 37;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        FragmentPushOrderBinding fragmentPushOrderBinding = pushOrderFragment.ColorUtils;
        if (fragmentPushOrderBinding == null) {
            int i5 = i3 + 75;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i6 = 96 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            fragmentPushOrderBinding = null;
        }
        fragmentPushOrderBinding.IsEnabledMessage.setAdapter(new OrderAdapter(((PushOrderViewModelState.InflateAdapter) pushOrderViewModelState).ColorUtils()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: $r8$lambda$F5u0S2mc3n6D-U5rtxys88hzudA, reason: not valid java name */
    public static /* synthetic */ Unit m384$r8$lambda$F5u0S2mc3n6DU5rtxys88hzudA(PushOrderFragment pushOrderFragment, PushOrderViewModelState pushOrderViewModelState) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(pushOrderFragment, pushOrderViewModelState);
        int i4 = IsEnabledMessageCompanion + 97;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 85 / 0;
        }
        return unitIsEnabledMessageCompanion;
    }
}
