package br.com.xp.push.shoppingCart.presentation.fragment.sign.presentation;

import android.os.Bundle;
import br.com.xp.push.databinding.FragmentPushSignBinding;
import br.com.xp.push.shoppingCart.data.model.XPPushSignContent;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.FragmentViewModelDelegate;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0005\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0013\u001a\u00020\u00108CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0011\u001a\u00020\u00158\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017"}, d2 = {"Lbr/com/xp/push/shoppingCart/presentation/fragment/sign/presentation/PushSignFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "p1", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lbr/com/xp/push/shoppingCart/presentation/fragment/sign/presentation/PushSignViewModel;", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/base/FragmentViewModelDelegate;", "IsEnabledMessageCompanion", "()Lbr/com/xp/push/shoppingCart/presentation/fragment/sign/presentation/PushSignViewModel;", "Lbr/com/xp/push/databinding/FragmentPushSignBinding;", "ColorUtils", "Lbr/com/xp/push/databinding/FragmentPushSignBinding;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PushSignFragment extends BaseMvvmFragment {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private FragmentPushSignBinding ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final FragmentViewModelDelegate IsEnabledMessageCompanion;
    static final /* synthetic */ KProperty<Object>[] IsEnabledMessageCompanion = {Reflection.property1(new PropertyReference1Impl(PushSignFragment.class, "vm", "getVm()Lbr/com/xp/push/shoppingCart/presentation/fragment/sign/presentation/PushSignViewModel;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public PushSignFragment() {
        final PushSignFragment pushSignFragment = this;
        this.IsEnabledMessageCompanion = new FragmentViewModelDelegate(Reflection.getOrCreateKotlinClass(PushSignViewModel.class), pushSignFragment, new Function0<DaggerViewModelFactory>() { // from class: br.com.xp.push.shoppingCart.presentation.fragment.sign.presentation.PushSignFragment$special$$inlined$appViewModel$1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            private DaggerViewModelFactory ColorUtilsCompanion() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 37;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory factory = pushSignFragment.getFactory();
                int i4 = ColorUtilsCompanion + 73;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return factory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 85;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryColorUtilsCompanion = ColorUtilsCompanion();
                int i4 = IsEnabledMessage + 3;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return daggerViewModelFactoryColorUtilsCompanion;
                }
                throw null;
            }
        });
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/push/shoppingCart/presentation/fragment/sign/presentation/PushSignFragment$Companion;", "", "<init>", "()V", "Lbr/com/xp/push/shoppingCart/data/model/XPPushSignContent;", "p0", "Lbr/com/xp/push/shoppingCart/presentation/fragment/sign/presentation/PushSignFragment;", "ColorUtilsCompanion", "(Lbr/com/xp/push/shoppingCart/data/model/XPPushSignContent;)Lbr/com/xp/push/shoppingCart/presentation/fragment/sign/presentation/PushSignFragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        public static PushSignFragment ColorUtilsCompanion(XPPushSignContent p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            PushSignFragment pushSignFragment = new PushSignFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("BUNDLE_SING", p0);
            pushSignFragment.setArguments(bundle);
            int i2 = IsEnabledMessageCompanion + 59;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                return pushSignFragment;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = FlutterError + 77;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }

    private final PushSignViewModel IsEnabledMessageCompanion() {
        FragmentViewModelDelegate fragmentViewModelDelegate;
        PushSignFragment pushSignFragment;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = Messages_gKt + 33;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            fragmentViewModelDelegate = this.IsEnabledMessageCompanion;
            pushSignFragment = this;
            kProperty = IsEnabledMessageCompanion[1];
        } else {
            fragmentViewModelDelegate = this.IsEnabledMessageCompanion;
            pushSignFragment = this;
            kProperty = IsEnabledMessageCompanion[0];
        }
        return (PushSignViewModel) fragmentViewModelDelegate.FlutterError(pushSignFragment, kProperty);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 115;
        ToggleMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            super.onCreate(p0);
            getLifecycle().addObserver(IsEnabledMessageCompanion());
            int i3 = Messages_gKt + 103;
            ToggleMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                return;
            }
            obj.hashCode();
            throw null;
        }
        super.onCreate(p0);
        getLifecycle().addObserver(IsEnabledMessageCompanion());
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0032  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.View onCreateView(android.view.LayoutInflater r6, android.view.ViewGroup r7, android.os.Bundle r8) {
        /*
            r5 = this;
            r8 = 2
            int r0 = r8 % r8
            int r0 = br.com.xp.push.shoppingCart.presentation.fragment.sign.presentation.PushSignFragment.ToggleMessageCompanion
            int r0 = r0 + 95
            int r1 = r0 % 128
            br.com.xp.push.shoppingCart.presentation.fragment.sign.presentation.PushSignFragment.Messages_gKt = r1
            int r0 = r0 % r8
            r1 = 0
            r2 = 0
            java.lang.String r3 = ""
            if (r0 == 0) goto L23
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r3)
            int r0 = br.com.xp.push.R.layout.WakelockPlusApiCompanionExternalSyntheticLambda0
            r4 = 1
            androidx.databinding.ViewDataBinding r6 = androidx.databinding.DataBindingUtil.inflate(r6, r0, r7, r4)
            br.com.xp.push.databinding.FragmentPushSignBinding r6 = (br.com.xp.push.databinding.FragmentPushSignBinding) r6
            r5.ColorUtilsCompanion = r6
            if (r6 != 0) goto L36
            goto L32
        L23:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r3)
            int r0 = br.com.xp.push.R.layout.WakelockPlusApiCompanionExternalSyntheticLambda0
            androidx.databinding.ViewDataBinding r6 = androidx.databinding.DataBindingUtil.inflate(r6, r0, r7, r1)
            br.com.xp.push.databinding.FragmentPushSignBinding r6 = (br.com.xp.push.databinding.FragmentPushSignBinding) r6
            r5.ColorUtilsCompanion = r6
            if (r6 != 0) goto L36
        L32:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r6 = r2
        L36:
            r7 = r5
            androidx.lifecycle.LifecycleOwner r7 = (androidx.view.LifecycleOwner) r7
            r6.setLifecycleOwner(r7)
            br.com.xp.push.databinding.FragmentPushSignBinding r6 = r5.ColorUtilsCompanion
            if (r6 != 0) goto L52
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            int r6 = br.com.xp.push.shoppingCart.presentation.fragment.sign.presentation.PushSignFragment.Messages_gKt
            int r6 = r6 + 117
            int r7 = r6 % 128
            br.com.xp.push.shoppingCart.presentation.fragment.sign.presentation.PushSignFragment.ToggleMessageCompanion = r7
            int r6 = r6 % r8
            if (r6 != 0) goto L51
            r6 = 3
            int r6 = r6 % 5
        L51:
            r6 = r2
        L52:
            br.com.xp.push.shoppingCart.presentation.fragment.sign.presentation.PushSignViewModel r7 = r5.IsEnabledMessageCompanion()
            r6.ColorUtilsCompanion(r7)
            br.com.xp.push.databinding.FragmentPushSignBinding r6 = r5.ColorUtilsCompanion
            if (r6 != 0) goto L71
            int r6 = br.com.xp.push.shoppingCart.presentation.fragment.sign.presentation.PushSignFragment.ToggleMessageCompanion
            int r6 = r6 + 65
            int r7 = r6 % 128
            br.com.xp.push.shoppingCart.presentation.fragment.sign.presentation.PushSignFragment.Messages_gKt = r7
            int r6 = r6 % r8
            if (r6 == 0) goto L6d
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            int r1 = r1 / r1
            goto L72
        L6d:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            goto L72
        L71:
            r2 = r6
        L72:
            android.view.View r6 = r2.getRoot()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.push.shoppingCart.presentation.fragment.sign.presentation.PushSignFragment.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }
}
