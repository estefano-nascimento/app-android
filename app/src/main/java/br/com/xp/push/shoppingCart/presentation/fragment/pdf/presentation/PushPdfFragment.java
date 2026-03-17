package br.com.xp.push.shoppingCart.presentation.fragment.pdf.presentation;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import br.com.xp.base.BaseMvvmFragmentDeprecated;
import br.com.xp.push.R;
import br.com.xp.push.databinding.FragmentPushPdfBinding;
import br.com.xp.push.shoppingCart.data.model.XPDynamicPushPdf;
import br.com.xp.shared.viewmodel.SafeObserver;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.FragmentViewModelDelegate;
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
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0005\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0003R\u001b\u0010\u0014\u001a\u00020\u00118CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0017\u001a\u00020\u00168\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018"}, d2 = {"Lbr/com/xp/push/shoppingCart/presentation/fragment/pdf/presentation/PushPdfFragment;", "Lbr/com/xp/base/BaseMvvmFragmentDeprecated;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "p1", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "FlutterError", "Lbr/com/xp/push/shoppingCart/presentation/fragment/pdf/presentation/PushPdfViewModel;", "IsEnabledMessage", "Lbr/com/xpinc/mobile/commons/base/FragmentViewModelDelegate;", "IsEnabledMessageCompanion", "()Lbr/com/xp/push/shoppingCart/presentation/fragment/pdf/presentation/PushPdfViewModel;", "Lbr/com/xp/push/databinding/FragmentPushPdfBinding;", "ColorUtilsCompanion", "Lbr/com/xp/push/databinding/FragmentPushPdfBinding;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PushPdfFragment extends BaseMvvmFragmentDeprecated {
    static final /* synthetic */ KProperty<Object>[] ColorUtils = {Reflection.property1(new PropertyReference1Impl(PushPdfFragment.class, "vm", "getVm()Lbr/com/xp/push/shoppingCart/presentation/fragment/pdf/presentation/PushPdfViewModel;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion = 0;
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion;
    private FragmentPushPdfBinding ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final FragmentViewModelDelegate IsEnabledMessageCompanion;

    public PushPdfFragment() {
        final PushPdfFragment pushPdfFragment = this;
        this.IsEnabledMessageCompanion = new FragmentViewModelDelegate(Reflection.getOrCreateKotlinClass(PushPdfViewModel.class), pushPdfFragment, new Function0<DaggerViewModelFactory>() { // from class: br.com.xp.push.shoppingCart.presentation.fragment.pdf.presentation.PushPdfFragment$special$$inlined$appViewModel$1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            private DaggerViewModelFactory ColorUtils() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 33;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    return pushPdfFragment.getFactory();
                }
                int i3 = 63 / 0;
                return pushPdfFragment.getFactory();
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                DaggerViewModelFactory daggerViewModelFactoryColorUtils;
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 53;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 == 0) {
                    daggerViewModelFactoryColorUtils = ColorUtils();
                    int i3 = 58 / 0;
                } else {
                    daggerViewModelFactoryColorUtils = ColorUtils();
                }
                int i4 = IsEnabledMessage + 103;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return daggerViewModelFactoryColorUtils;
            }
        });
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/push/shoppingCart/presentation/fragment/pdf/presentation/PushPdfFragment$Companion;", "", "<init>", "()V", "Lbr/com/xp/push/shoppingCart/data/model/XPDynamicPushPdf;", "p0", "Lbr/com/xp/push/shoppingCart/presentation/fragment/pdf/presentation/PushPdfFragment;", "IsEnabledMessage", "(Lbr/com/xp/push/shoppingCart/data/model/XPDynamicPushPdf;)Lbr/com/xp/push/shoppingCart/presentation/fragment/pdf/presentation/PushPdfFragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        public static PushPdfFragment IsEnabledMessage(XPDynamicPushPdf p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            PushPdfFragment pushPdfFragment = new PushPdfFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("BUNDLE_PDF_URL", p0);
            pushPdfFragment.setArguments(bundle);
            int i2 = IsEnabledMessage + 67;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return pushPdfFragment;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = ToggleMessageCompanion + 87;
        Messages_gKt = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    private final PushPdfViewModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        PushPdfViewModel pushPdfViewModel = (PushPdfViewModel) this.IsEnabledMessageCompanion.FlutterError(this, ColorUtils[0]);
        int i4 = FlutterError + 65;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return pushPdfViewModel;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(p0);
        getLifecycle().addObserver(IsEnabledMessageCompanion());
        FlutterError();
        int i4 = FlutterError + 13;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        FragmentPushPdfBinding fragmentPushPdfBinding = (FragmentPushPdfBinding) DataBindingUtil.inflate(p0, R.layout.WakelockPlusApiCompanioncodec2, p1, false);
        this.ColorUtilsCompanion = fragmentPushPdfBinding;
        FragmentPushPdfBinding fragmentPushPdfBinding2 = null;
        if (fragmentPushPdfBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = IsEnabledMessageCompanion + 83;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            fragmentPushPdfBinding = null;
        }
        fragmentPushPdfBinding.setLifecycleOwner(this);
        FragmentPushPdfBinding fragmentPushPdfBinding3 = this.ColorUtilsCompanion;
        if (fragmentPushPdfBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentPushPdfBinding3 = null;
        }
        fragmentPushPdfBinding3.IsEnabledMessageCompanion(IsEnabledMessageCompanion());
        FragmentPushPdfBinding fragmentPushPdfBinding4 = this.ColorUtilsCompanion;
        if (fragmentPushPdfBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            fragmentPushPdfBinding2 = fragmentPushPdfBinding4;
        }
        View root = fragmentPushPdfBinding2.getRoot();
        int i6 = IsEnabledMessageCompanion + 99;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return root;
    }

    private final void FlutterError() {
        int i = 2 % 2;
        IsEnabledMessageCompanion().ColorUtilsCompanion().observe(this, new SafeObserver(new Function1() { // from class: br.com.xp.push.shoppingCart.presentation.fragment.pdf.presentation.PushPdfFragment$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 15;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                PushPdfFragment pushPdfFragment = this.FlutterError;
                PushPdfViewModelState pushPdfViewModelState = (PushPdfViewModelState) obj;
                if (i4 == 0) {
                    return PushPdfFragment.$r8$lambda$QYG7x18PY2Kda940wAnmSx11fbs(pushPdfFragment, pushPdfViewModelState);
                }
                PushPdfFragment.$r8$lambda$QYG7x18PY2Kda940wAnmSx11fbs(pushPdfFragment, pushPdfViewModelState);
                throw null;
            }
        }));
        int i2 = IsEnabledMessageCompanion + 71;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 62 / 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit IsEnabledMessageCompanion(final br.com.xp.push.shoppingCart.presentation.fragment.pdf.presentation.PushPdfFragment r12, br.com.xp.push.shoppingCart.presentation.fragment.pdf.presentation.PushPdfViewModelState r13) {
        /*
            Method dump skipped, instruction units count: 296
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.push.shoppingCart.presentation.fragment.pdf.presentation.PushPdfFragment.IsEnabledMessageCompanion(br.com.xp.push.shoppingCart.presentation.fragment.pdf.presentation.PushPdfFragment, br.com.xp.push.shoppingCart.presentation.fragment.pdf.presentation.PushPdfViewModelState):kotlin.Unit");
    }

    private static final void ColorUtilsCompanion(Throwable th) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        th.printStackTrace();
        int i4 = FlutterError + 83;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void FlutterError(PushPdfFragment pushPdfFragment) {
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pushPdfFragment, "");
        pushPdfFragment.hideLoading();
        int i4 = FlutterError + 47;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$mLkai_dls2QcXZwp0CvyMRzTINw(Throwable th) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(th);
        if (i3 == 0) {
            int i4 = 53 / 0;
        }
    }

    public static /* synthetic */ Unit $r8$lambda$QYG7x18PY2Kda940wAnmSx11fbs(PushPdfFragment pushPdfFragment, PushPdfViewModelState pushPdfViewModelState) {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(pushPdfFragment, pushPdfViewModelState);
        int i4 = IsEnabledMessageCompanion + 89;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return unitIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$AHXEPjD8nMmza3js43Um6frCrCk(PushPdfFragment pushPdfFragment, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 67;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        FlutterError(pushPdfFragment);
        if (i4 != 0) {
            int i5 = 60 / 0;
        }
        int i6 = FlutterError + 61;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
    }
}
