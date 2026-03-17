package br.com.xp.productoperations.flow.digitalaccount.presentation;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.view.LifecycleOwner;
import br.com.xp.productoperations.databinding.FragmentDigitalAccountBinding;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.FragmentViewModelDelegate;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import com.dynatrace.android.callback.Callback;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0003R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00118CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001b\u001a\u00020\u00188CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u0017\u0010\u001a"}, d2 = {"Lbr/com/xp/productoperations/flow/digitalaccount/presentation/DigitalAccountFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroy", "Lbr/com/xp/productoperations/databinding/FragmentDigitalAccountBinding;", "IsEnabledMessage", "Lbr/com/xp/productoperations/databinding/FragmentDigitalAccountBinding;", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "()Lbr/com/xp/productoperations/databinding/FragmentDigitalAccountBinding;", "ColorUtils", "Lbr/com/xp/productoperations/flow/digitalaccount/presentation/DigitalAccountViewModel;", "Lbr/com/xpinc/mobile/commons/base/FragmentViewModelDelegate;", "()Lbr/com/xp/productoperations/flow/digitalaccount/presentation/DigitalAccountViewModel;", "FlutterError", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DigitalAccountFragment extends BaseMvvmFragment {
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    static final /* synthetic */ KProperty<Object>[] FlutterError = {Reflection.property1(new PropertyReference1Impl(DigitalAccountFragment.class, "viewModel", "getViewModel()Lbr/com/xp/productoperations/flow/digitalaccount/presentation/DigitalAccountViewModel;", 0))};
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final FragmentViewModelDelegate FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private FragmentDigitalAccountBinding IsEnabledMessageCompanion;

    @Inject
    public DigitalAccountFragment() {
        final DigitalAccountFragment digitalAccountFragment = this;
        this.FlutterError = new FragmentViewModelDelegate(Reflection.getOrCreateKotlinClass(DigitalAccountViewModel.class), digitalAccountFragment, new Function0<DaggerViewModelFactory>() { // from class: br.com.xp.productoperations.flow.digitalaccount.presentation.DigitalAccountFragment$special$$inlined$appViewModel$1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            private DaggerViewModelFactory FlutterError() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 99;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory factory = digitalAccountFragment.getFactory();
                int i4 = ColorUtilsCompanion + 101;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 44 / 0;
                }
                return factory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 59;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryFlutterError = FlutterError();
                int i4 = ColorUtilsCompanion + 95;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    return daggerViewModelFactoryFlutterError;
                }
                throw null;
            }
        });
    }

    private final FragmentDigitalAccountBinding ColorUtilsCompanion() {
        FragmentDigitalAccountBinding fragmentDigitalAccountBinding;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            fragmentDigitalAccountBinding = this.IsEnabledMessageCompanion;
            Intrinsics.checkNotNull(fragmentDigitalAccountBinding);
            int i3 = 50 / 0;
        } else {
            fragmentDigitalAccountBinding = this.IsEnabledMessageCompanion;
            Intrinsics.checkNotNull(fragmentDigitalAccountBinding);
        }
        int i4 = IsEnabledMessageCompanion + 41;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return fragmentDigitalAccountBinding;
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = ToggleMessage + 97;
        WakelockPlusApi = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    private final DigitalAccountViewModel ColorUtils() {
        FragmentViewModelDelegate fragmentViewModelDelegate;
        DigitalAccountFragment digitalAccountFragment;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            fragmentViewModelDelegate = this.FlutterError;
            digitalAccountFragment = this;
            kProperty = FlutterError[0];
        } else {
            fragmentViewModelDelegate = this.FlutterError;
            digitalAccountFragment = this;
            kProperty = FlutterError[0];
        }
        return (DigitalAccountViewModel) fragmentViewModelDelegate.FlutterError(digitalAccountFragment, kProperty);
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/productoperations/flow/digitalaccount/presentation/DigitalAccountFragment$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xp/productoperations/flow/digitalaccount/presentation/DigitalAccountFragment;", "ColorUtils", "(Ljava/lang/String;)Lbr/com/xp/productoperations/flow/digitalaccount/presentation/DigitalAccountFragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        public static DigitalAccountFragment ColorUtils(String p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            DigitalAccountFragment digitalAccountFragment = new DigitalAccountFragment();
            Bundle bundle = new Bundle();
            bundle.putString("message", p0);
            digitalAccountFragment.setArguments(bundle);
            int i2 = IsEnabledMessage + 39;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return digitalAccountFragment;
            }
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.IsEnabledMessageCompanion = FragmentDigitalAccountBinding.ColorUtils(p0, p1);
            Intrinsics.checkNotNullExpressionValue(ColorUtilsCompanion().FlutterError(), "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessageCompanion = FragmentDigitalAccountBinding.ColorUtils(p0, p1);
        ConstraintLayout constraintLayoutFlutterError = ColorUtilsCompanion().FlutterError();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFlutterError, "");
        return constraintLayoutFlutterError;
    }

    private static final void IsEnabledMessage(DigitalAccountFragment digitalAccountFragment) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountFragment, "");
        digitalAccountFragment.ColorUtils().IsEnabledMessageCompanion();
        int i4 = ColorUtilsCompanion + 63;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 39 / 0;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        String string;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        Bundle arguments = getArguments();
        if (arguments != null) {
            int i4 = IsEnabledMessageCompanion + 121;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            string = arguments.getString("message");
        } else {
            string = null;
        }
        ColorUtilsCompanion().IsEnabledMessage.setText(string);
        ColorUtilsCompanion().IsEnabledMessageCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.productoperations.flow.digitalaccount.presentation.DigitalAccountFragment$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessage + 5;
                FlutterError = i7 % 128;
                if (i7 % 2 != 0) {
                    DigitalAccountFragment.m292$r8$lambda$N9Zk2thtbu21Vw0IW7ET1PEHv8(this.IsEnabledMessageCompanion, view);
                    int i8 = 51 / 0;
                } else {
                    DigitalAccountFragment.m292$r8$lambda$N9Zk2thtbu21Vw0IW7ET1PEHv8(this.IsEnabledMessageCompanion, view);
                }
                int i9 = FlutterError + 103;
                IsEnabledMessage = i9 % 128;
                int i10 = i9 % 2;
            }
        });
        SingleLiveEvent<String> singleLiveEventColorUtils = ColorUtils().ColorUtils();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "");
        singleLiveEventColorUtils.observe(viewLifecycleOwner, new DigitalAccountFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xp.productoperations.flow.digitalaccount.presentation.DigitalAccountFragment$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit$r8$lambda$KNWgxJuLghMGhtosP31YDapP2kQ;
                int i6 = 2 % 2;
                int i7 = IsEnabledMessage + 7;
                ColorUtils = i7 % 128;
                if (i7 % 2 != 0) {
                    unit$r8$lambda$KNWgxJuLghMGhtosP31YDapP2kQ = DigitalAccountFragment.$r8$lambda$KNWgxJuLghMGhtosP31YDapP2kQ(this.IsEnabledMessageCompanion, (String) obj);
                    int i8 = 8 / 0;
                } else {
                    unit$r8$lambda$KNWgxJuLghMGhtosP31YDapP2kQ = DigitalAccountFragment.$r8$lambda$KNWgxJuLghMGhtosP31YDapP2kQ(this.IsEnabledMessageCompanion, (String) obj);
                }
                int i9 = IsEnabledMessage + 47;
                ColorUtils = i9 % 128;
                if (i9 % 2 == 0) {
                    return unit$r8$lambda$KNWgxJuLghMGhtosP31YDapP2kQ;
                }
                throw null;
            }
        }));
    }

    private static final Unit IsEnabledMessageCompanion(Intent intent) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(intent, "");
        intent.addFlags(67108864);
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 105;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private static final Unit ColorUtilsCompanion(DigitalAccountFragment digitalAccountFragment, String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountFragment, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intent intentFlutterError = DeeplinkExtensionsKt.FlutterError(DeeplinkExtensionsKt.IsEnabledMessageCompanion(str), (Function1<? super Intent, Unit>) new Function1() { // from class: br.com.xp.productoperations.flow.digitalaccount.presentation.DigitalAccountFragment$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 93;
                IsEnabledMessage = i3 % 128;
                Object obj2 = null;
                Intent intent = (Intent) obj;
                if (i3 % 2 == 0) {
                    DigitalAccountFragment.m293$r8$lambda$SYG6Kc7aiRThcAmCAt5ykwxWKI(intent);
                    throw null;
                }
                Unit unitM293$r8$lambda$SYG6Kc7aiRThcAmCAt5ykwxWKI = DigitalAccountFragment.m293$r8$lambda$SYG6Kc7aiRThcAmCAt5ykwxWKI(intent);
                int i4 = IsEnabledMessage + 43;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return unitM293$r8$lambda$SYG6Kc7aiRThcAmCAt5ykwxWKI;
                }
                obj2.hashCode();
                throw null;
            }
        });
        Context contextRequireContext = digitalAccountFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
        DeeplinkExtensionsKt.IsEnabledMessage(intentFlutterError, contextRequireContext);
        Unit unit = Unit.INSTANCE;
        int i2 = IsEnabledMessageCompanion + 79;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 26 / 0;
        }
        return unit;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onDestroy();
        this.IsEnabledMessageCompanion = null;
        if (i3 == 0) {
            int i4 = 95 / 0;
        }
        int i5 = ColorUtilsCompanion + 29;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    private static /* synthetic */ void ColorUtilsCompanion(DigitalAccountFragment digitalAccountFragment, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessage(digitalAccountFragment);
            Callback.onClick_exit();
            int i4 = IsEnabledMessageCompanion + 95;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$SYG-6Kc7aiRThcAmCAt5ykwxWKI, reason: not valid java name */
    public static /* synthetic */ Unit m293$r8$lambda$SYG6Kc7aiRThcAmCAt5ykwxWKI(Intent intent) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion(intent);
        }
        IsEnabledMessageCompanion(intent);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$N9Zk2thtbu21Vw0IW-7ET1PEHv8, reason: not valid java name */
    public static /* synthetic */ void m292$r8$lambda$N9Zk2thtbu21Vw0IW7ET1PEHv8(DigitalAccountFragment digitalAccountFragment, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(digitalAccountFragment, view);
        if (i3 == 0) {
            int i4 = 8 / 0;
        }
    }

    public static /* synthetic */ Unit $r8$lambda$KNWgxJuLghMGhtosP31YDapP2kQ(DigitalAccountFragment digitalAccountFragment, String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 121;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(digitalAccountFragment, str);
        int i4 = ColorUtilsCompanion + 97;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unitColorUtilsCompanion;
        }
        throw null;
    }
}
