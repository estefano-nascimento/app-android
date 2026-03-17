package br.com.xpinc.riskgenius.scheduledterm.presentation;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.view.LiveData;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.FragmentViewModelDelegate;
import br.com.xpinc.mobile.commons.livedata.SafeObserver;
import br.com.xpinc.riskgenius.riskgenius.R;
import br.com.xpinc.riskgenius.riskgenius.databinding.WidgetPortfolioRiskScheduledTermBinding;
import br.com.xpinc.riskgenius.scheduledterm.domain.model.ScheduledTermResult;
import com.pichillilorenzo.flutter_inappwebview_android.types.UserContentController;
import com.xpinc.soma.dialog.SomaDialog;
import com.xpinc.soma.utils.ContextExtensionKt;
import com.xpinc.soma.utils.ViewExtentionKt;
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
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0003R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0013\u001a\u00020\u00128CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u0011\u001a\u00020\u00188CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0013\u0010\u001b"}, d2 = {"Lbr/com/xpinc/riskgenius/scheduledterm/presentation/PortfolioRiskScheduledTermWidgetFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "ColorUtilsCompanion", "Lbr/com/xpinc/riskgenius/riskgenius/databinding/WidgetPortfolioRiskScheduledTermBinding;", "ColorUtils", "Lbr/com/xpinc/riskgenius/riskgenius/databinding/WidgetPortfolioRiskScheduledTermBinding;", "IsEnabledMessageCompanion", "IsEnabledMessage", "()Lbr/com/xpinc/riskgenius/riskgenius/databinding/WidgetPortfolioRiskScheduledTermBinding;", "Lbr/com/xpinc/riskgenius/scheduledterm/presentation/PortfolioRiskScheduledTermWidgetViewModel;", "FlutterError", "Lbr/com/xpinc/mobile/commons/base/FragmentViewModelDelegate;", "()Lbr/com/xpinc/riskgenius/scheduledterm/presentation/PortfolioRiskScheduledTermWidgetViewModel;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PortfolioRiskScheduledTermWidgetFragment extends BaseMvvmFragment {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private WidgetPortfolioRiskScheduledTermBinding IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final FragmentViewModelDelegate ColorUtilsCompanion;
    static final /* synthetic */ KProperty<Object>[] IsEnabledMessage = {Reflection.property1(new PropertyReference1Impl(PortfolioRiskScheduledTermWidgetFragment.class, "viewModel", "getViewModel()Lbr/com/xpinc/riskgenius/scheduledterm/presentation/PortfolioRiskScheduledTermWidgetViewModel;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public PortfolioRiskScheduledTermWidgetFragment() {
        final PortfolioRiskScheduledTermWidgetFragment portfolioRiskScheduledTermWidgetFragment = this;
        this.ColorUtilsCompanion = new FragmentViewModelDelegate(Reflection.getOrCreateKotlinClass(PortfolioRiskScheduledTermWidgetViewModel.class), portfolioRiskScheduledTermWidgetFragment, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.riskgenius.scheduledterm.presentation.PortfolioRiskScheduledTermWidgetFragment$special$$inlined$appViewModel$1
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            private DaggerViewModelFactory FlutterError() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 103;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory factory = portfolioRiskScheduledTermWidgetFragment.getFactory();
                int i4 = IsEnabledMessage + 79;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return factory;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 15;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryFlutterError = FlutterError();
                int i4 = IsEnabledMessageCompanion + 65;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return daggerViewModelFactoryFlutterError;
            }
        });
    }

    private final WidgetPortfolioRiskScheduledTermBinding IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 17;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNull(this.IsEnabledMessageCompanion);
            throw null;
        }
        WidgetPortfolioRiskScheduledTermBinding widgetPortfolioRiskScheduledTermBinding = this.IsEnabledMessageCompanion;
        Intrinsics.checkNotNull(widgetPortfolioRiskScheduledTermBinding);
        return widgetPortfolioRiskScheduledTermBinding;
    }

    static {
        int i = Messages_gKt + 23;
        ToggleMessageCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    private final PortfolioRiskScheduledTermWidgetViewModel ColorUtils() {
        FragmentViewModelDelegate fragmentViewModelDelegate;
        PortfolioRiskScheduledTermWidgetFragment portfolioRiskScheduledTermWidgetFragment;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            fragmentViewModelDelegate = this.ColorUtilsCompanion;
            portfolioRiskScheduledTermWidgetFragment = this;
            kProperty = IsEnabledMessage[1];
        } else {
            fragmentViewModelDelegate = this.ColorUtilsCompanion;
            portfolioRiskScheduledTermWidgetFragment = this;
            kProperty = IsEnabledMessage[0];
        }
        return (PortfolioRiskScheduledTermWidgetViewModel) fragmentViewModelDelegate.FlutterError(portfolioRiskScheduledTermWidgetFragment, kProperty);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessageCompanion = (WidgetPortfolioRiskScheduledTermBinding) DataBindingUtil.inflate(LayoutInflater.from(getContext()), R.layout.ColorUtilsCompanion, p1, false);
        IsEnabledMessage();
        getLifecycle().addObserver(ColorUtils());
        View root = IsEnabledMessage().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "");
        int i4 = IsEnabledMessageCompanion + 101;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            super.onViewCreated(p0, p1);
            ColorUtilsCompanion();
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            super.onViewCreated(p0, p1);
            ColorUtilsCompanion();
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        super.onDestroyView();
        this.IsEnabledMessageCompanion = null;
        if (i3 == 0) {
            int i4 = 67 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 85;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        ((LiveData) PortfolioRiskScheduledTermWidgetViewModel.FlutterError(1259386571, UserContentController.AnonymousClass2.ColorUtilsCompanion(), -1259386570, new Object[]{ColorUtils()}, UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion())).observe(getViewLifecycleOwner(), new SafeObserver(new Function1() { // from class: br.com.xpinc.riskgenius.scheduledterm.presentation.PortfolioRiskScheduledTermWidgetFragment$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 115;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = PortfolioRiskScheduledTermWidgetFragment.ColorUtils(this.IsEnabledMessageCompanion, (ScheduledTermResult) obj);
                int i5 = IsEnabledMessage + 41;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitColorUtils;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        int i2 = ColorUtilsCompanion + 73;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit ColorUtilsCompanion(PortfolioRiskScheduledTermWidgetFragment portfolioRiskScheduledTermWidgetFragment, ScheduledTermResult scheduledTermResult) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(portfolioRiskScheduledTermWidgetFragment, "");
        if (!(!Intrinsics.areEqual(scheduledTermResult, ScheduledTermResult.Hide.INSTANCE))) {
            View root = portfolioRiskScheduledTermWidgetFragment.IsEnabledMessage().getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "");
            ViewExtentionKt.IsEnabledMessageCompanion(root);
        } else {
            if (!(scheduledTermResult instanceof ScheduledTermResult.Term)) {
                throw new NoWhenBranchMatchedException();
            }
            int i4 = ColorUtilsCompanion + 55;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            View root2 = portfolioRiskScheduledTermWidgetFragment.IsEnabledMessage().getRoot();
            Intrinsics.checkNotNullExpressionValue(root2, "");
            ViewExtentionKt.FlutterError(root2);
            SomaDialog somaDialog = portfolioRiskScheduledTermWidgetFragment.IsEnabledMessage().ColorUtilsCompanion;
            Context context = somaDialog.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            ScheduledTermResult.Term term = (ScheduledTermResult.Term) scheduledTermResult;
            somaDialog.setInfoIcon(ContextExtensionKt.IsEnabledMessageCompanion(context, term.getResult().getIcon()));
            somaDialog.setTitle(term.getResult().getTitle());
            somaDialog.setMessage(term.getResult().getContent());
        }
        return Unit.INSTANCE;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/riskgenius/scheduledterm/presentation/PortfolioRiskScheduledTermWidgetFragment$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/riskgenius/scheduledterm/presentation/PortfolioRiskScheduledTermWidgetFragment;", "IsEnabledMessage", "()Lbr/com/xpinc/riskgenius/scheduledterm/presentation/PortfolioRiskScheduledTermWidgetFragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        public static PortfolioRiskScheduledTermWidgetFragment IsEnabledMessage() {
            int i = 2 % 2;
            PortfolioRiskScheduledTermWidgetFragment portfolioRiskScheduledTermWidgetFragment = new PortfolioRiskScheduledTermWidgetFragment();
            int i2 = ColorUtilsCompanion + 109;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return portfolioRiskScheduledTermWidgetFragment;
            }
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static /* synthetic */ Unit ColorUtils(PortfolioRiskScheduledTermWidgetFragment portfolioRiskScheduledTermWidgetFragment, ScheduledTermResult scheduledTermResult) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(portfolioRiskScheduledTermWidgetFragment, scheduledTermResult);
        int i4 = IsEnabledMessageCompanion + 63;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unitColorUtilsCompanion;
        }
        throw null;
    }
}
