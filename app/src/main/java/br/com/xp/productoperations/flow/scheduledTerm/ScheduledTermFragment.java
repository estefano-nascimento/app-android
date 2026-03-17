package br.com.xp.productoperations.flow.scheduledTerm;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.viewbinding.ViewBinding;
import br.com.xp.productoperations.R;
import br.com.xp.productoperations.databinding.FragmentInvestmentFlowScheduledTermBinding;
import br.com.xp.productoperations.databinding.FragmentInvestmentFlowScheduledTermTreasuryBinding;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.buttons.SomaButton;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0016\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017"}, d2 = {"Lbr/com/xp/productoperations/flow/scheduledTerm/ScheduledTermFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/content/Context;", "", "onAttach", "(Landroid/content/Context;)V", "Lbr/com/xp/productoperations/flow/scheduledTerm/ScheduledTermCallback;", "ColorUtils", "Lbr/com/xp/productoperations/flow/scheduledTerm/ScheduledTermCallback;", "ColorUtilsCompanion", "Landroidx/viewbinding/ViewBinding;", "IsEnabledMessageCompanion", "Landroidx/viewbinding/ViewBinding;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ScheduledTermFragment extends Fragment {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int Messages_gKt = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private ScheduledTermCallback ColorUtilsCompanion;
    private ViewBinding IsEnabledMessageCompanion;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/productoperations/flow/scheduledTerm/ScheduledTermFragment$Companion;", "", "<init>", "()V", "", "p0", "Landroidx/fragment/app/Fragment;", "IsEnabledMessage", "(I)Landroidx/fragment/app/Fragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        private Companion() {
        }

        public static Fragment IsEnabledMessage(int p0) {
            int i = 2 % 2;
            ScheduledTermFragment scheduledTermFragment = new ScheduledTermFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("BUNDLE_LAYOUT_TO_INFLATE", p0);
            scheduledTermFragment.setArguments(bundle);
            ScheduledTermFragment scheduledTermFragment2 = scheduledTermFragment;
            int i2 = ColorUtils + 89;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return scheduledTermFragment2;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final void IsEnabledMessageCompanion(ScheduledTermFragment scheduledTermFragment) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        IsEnabledMessage = i2 % 128;
        ScheduledTermCallback scheduledTermCallback = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(scheduledTermFragment, "");
            ScheduledTermCallback scheduledTermCallback2 = scheduledTermFragment.ColorUtilsCompanion;
            scheduledTermCallback.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(scheduledTermFragment, "");
        ScheduledTermCallback scheduledTermCallback3 = scheduledTermFragment.ColorUtilsCompanion;
        if (scheduledTermCallback3 == null) {
            int i3 = ColorUtilsCompanion + 115;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i4 == 0) {
                scheduledTermCallback.hashCode();
                throw null;
            }
        } else {
            scheduledTermCallback = scheduledTermCallback3;
        }
        scheduledTermCallback.WakelockPlusApiCompanionExternalSyntheticLambda0();
        int i5 = ColorUtilsCompanion + 117;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    private static final void ColorUtilsCompanion(ScheduledTermFragment scheduledTermFragment) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(scheduledTermFragment, "");
        ScheduledTermCallback scheduledTermCallback = scheduledTermFragment.ColorUtilsCompanion;
        if (scheduledTermCallback == null) {
            int i2 = IsEnabledMessage + 115;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Object obj = null;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i3 != 0) {
                obj.hashCode();
                throw null;
            }
            int i4 = ColorUtilsCompanion + 55;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            scheduledTermCallback = null;
        }
        scheduledTermCallback.WakelockPlusApiCompanionExternalSyntheticLambda0();
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i;
        FragmentInvestmentFlowScheduledTermBinding fragmentInvestmentFlowScheduledTermBinding;
        FragmentInvestmentFlowScheduledTermTreasuryBinding fragmentInvestmentFlowScheduledTermTreasuryBinding;
        SomaButton somaButton;
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Bundle arguments = getArguments();
        if (arguments != null) {
            i = arguments.getInt("BUNDLE_LAYOUT_TO_INFLATE");
            int i3 = ColorUtilsCompanion + 93;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
        } else {
            i = R.layout._BOUNDARY;
        }
        if (i == R.layout.ICustomTabsCallbackDefault) {
            FragmentInvestmentFlowScheduledTermTreasuryBinding fragmentInvestmentFlowScheduledTermTreasuryBindingColorUtils = FragmentInvestmentFlowScheduledTermTreasuryBinding.ColorUtils(p0, p1);
            Intrinsics.checkNotNull(fragmentInvestmentFlowScheduledTermTreasuryBindingColorUtils);
            fragmentInvestmentFlowScheduledTermBinding = fragmentInvestmentFlowScheduledTermTreasuryBindingColorUtils;
        } else {
            FragmentInvestmentFlowScheduledTermBinding fragmentInvestmentFlowScheduledTermBindingFlutterError = FragmentInvestmentFlowScheduledTermBinding.FlutterError(p0, p1);
            Intrinsics.checkNotNull(fragmentInvestmentFlowScheduledTermBindingFlutterError);
            fragmentInvestmentFlowScheduledTermBinding = fragmentInvestmentFlowScheduledTermBindingFlutterError;
        }
        this.IsEnabledMessageCompanion = fragmentInvestmentFlowScheduledTermBinding;
        ViewBinding viewBinding = null;
        if (fragmentInvestmentFlowScheduledTermBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentInvestmentFlowScheduledTermBinding = null;
        }
        FragmentInvestmentFlowScheduledTermBinding fragmentInvestmentFlowScheduledTermBinding2 = fragmentInvestmentFlowScheduledTermBinding instanceof FragmentInvestmentFlowScheduledTermBinding ? (FragmentInvestmentFlowScheduledTermBinding) fragmentInvestmentFlowScheduledTermBinding : null;
        if (fragmentInvestmentFlowScheduledTermBinding2 != null && (somaButton = fragmentInvestmentFlowScheduledTermBinding2.ColorUtilsCompanion) != null) {
            somaButton.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.productoperations.flow.scheduledTerm.ScheduledTermFragment$$ExternalSyntheticLambda0
                private static int FlutterError = 1;
                private static int IsEnabledMessage;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i5 = 2 % 2;
                    int i6 = FlutterError + 23;
                    IsEnabledMessage = i6 % 128;
                    if (i6 % 2 != 0) {
                        ScheduledTermFragment.$r8$lambda$o_GKrQMJE8FL7F4ZNigwBxVYEhE(this.ColorUtils, view);
                        Object obj = null;
                        obj.hashCode();
                        throw null;
                    }
                    ScheduledTermFragment.$r8$lambda$o_GKrQMJE8FL7F4ZNigwBxVYEhE(this.ColorUtils, view);
                    int i7 = FlutterError + 91;
                    IsEnabledMessage = i7 % 128;
                    int i8 = i7 % 2;
                }
            });
        }
        ViewBinding viewBinding2 = this.IsEnabledMessageCompanion;
        if (viewBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            viewBinding2 = null;
        }
        if (!(viewBinding2 instanceof FragmentInvestmentFlowScheduledTermTreasuryBinding)) {
            int i5 = ColorUtilsCompanion + 121;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            fragmentInvestmentFlowScheduledTermTreasuryBinding = null;
        } else {
            fragmentInvestmentFlowScheduledTermTreasuryBinding = (FragmentInvestmentFlowScheduledTermTreasuryBinding) viewBinding2;
        }
        if (fragmentInvestmentFlowScheduledTermTreasuryBinding != null) {
            int i7 = IsEnabledMessage + 107;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            SomaButton somaButton2 = fragmentInvestmentFlowScheduledTermTreasuryBinding.ColorUtils;
            if (somaButton2 != null) {
                somaButton2.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.productoperations.flow.scheduledTerm.ScheduledTermFragment$$ExternalSyntheticLambda1
                    private static int ColorUtilsCompanion = 0;
                    private static int FlutterError = 1;

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i9 = 2 % 2;
                        int i10 = ColorUtilsCompanion + 85;
                        FlutterError = i10 % 128;
                        int i11 = i10 % 2;
                        ScheduledTermFragment.$r8$lambda$a7wp21qYbBIQfXfYNPGP9GdQRaU(this.ColorUtils, view);
                        int i12 = ColorUtilsCompanion + 21;
                        FlutterError = i12 % 128;
                        int i13 = i12 % 2;
                    }
                });
                int i9 = ColorUtilsCompanion + 97;
                IsEnabledMessage = i9 % 128;
                int i10 = i9 % 2;
            }
        }
        ViewBinding viewBinding3 = this.IsEnabledMessageCompanion;
        if (viewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            viewBinding = viewBinding3;
        }
        View root = viewBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "");
        return root;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        ColorUtilsCompanion = i2 % 128;
        try {
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                super.onAttach(p0);
                this.ColorUtilsCompanion = (ScheduledTermCallback) p0;
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            super.onAttach(p0);
            this.ColorUtilsCompanion = (ScheduledTermCallback) p0;
            int i3 = IsEnabledMessage + 77;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
        } catch (ClassCastException unused) {
            StringBuilder sb = new StringBuilder();
            sb.append(p0);
            sb.append(" must implement ScheduledTermCallback");
            throw new ClassCastException(sb.toString());
        }
    }

    private static /* synthetic */ void IsEnabledMessageCompanion(ScheduledTermFragment scheduledTermFragment, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 87;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                ColorUtilsCompanion(scheduledTermFragment);
            } else {
                ColorUtilsCompanion(scheduledTermFragment);
                Callback.onClick_exit();
                throw null;
            }
        } finally {
            Callback.onClick_exit();
        }
    }

    private static /* synthetic */ void IsEnabledMessage(ScheduledTermFragment scheduledTermFragment, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessageCompanion(scheduledTermFragment);
            Callback.onClick_exit();
            int i4 = IsEnabledMessage + 71;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = FlutterError + 107;
        Messages_gKt = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$o_GKrQMJE8FL7F4ZNigwBxVYEhE(ScheduledTermFragment scheduledTermFragment, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(scheduledTermFragment, view);
        int i4 = IsEnabledMessage + 85;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 16 / 0;
        }
    }

    public static /* synthetic */ void $r8$lambda$a7wp21qYbBIQfXfYNPGP9GdQRaU(ScheduledTermFragment scheduledTermFragment, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(scheduledTermFragment, view);
        if (i3 != 0) {
            int i4 = 16 / 0;
        }
        int i5 = ColorUtilsCompanion + 109;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 61 / 0;
        }
    }
}
