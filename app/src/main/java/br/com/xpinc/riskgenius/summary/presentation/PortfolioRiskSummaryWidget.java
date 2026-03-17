package br.com.xpinc.riskgenius.summary.presentation;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.view.LifecycleOwner;
import br.com.xp.productoperations.suitability.presentation.SuitabilityChangePresenter;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.FragmentViewModelDelegate;
import br.com.xpinc.mobile.commons.livedata.SafeObserver;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.riskgenius.core.databind.BindingAdapter;
import br.com.xpinc.riskgenius.riskgenius.R;
import br.com.xpinc.riskgenius.riskgenius.databinding.WidgetPortfolioRiskSummaryBinding;
import br.com.xpinc.riskgenius.simulate.domain.model.CardRiskContent;
import br.com.xpinc.soma.riskgenius.SomaCardRisk;
import com.xpinc.soma.view.StateComponent;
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
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0003R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0015R\u0014\u0010\u0011\u001a\u00020\u00148CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u0012\u001a\u00020\u00198CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u001a\u001a\u0004\b\u0016\u0010\u001b"}, d2 = {"Lbr/com/xpinc/riskgenius/summary/presentation/PortfolioRiskSummaryWidget;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "ColorUtils", "FlutterError", "IsEnabledMessage", "Lbr/com/xpinc/riskgenius/riskgenius/databinding/WidgetPortfolioRiskSummaryBinding;", "Lbr/com/xpinc/riskgenius/riskgenius/databinding/WidgetPortfolioRiskSummaryBinding;", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/riskgenius/riskgenius/databinding/WidgetPortfolioRiskSummaryBinding;", "Lbr/com/xpinc/riskgenius/summary/presentation/PortfolioRiskSummaryWidgetViewModel;", "Lbr/com/xpinc/mobile/commons/base/FragmentViewModelDelegate;", "()Lbr/com/xpinc/riskgenius/summary/presentation/PortfolioRiskSummaryWidgetViewModel;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PortfolioRiskSummaryWidget extends BaseMvvmFragment {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessage = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private WidgetPortfolioRiskSummaryBinding ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final FragmentViewModelDelegate FlutterError;
    static final /* synthetic */ KProperty<Object>[] IsEnabledMessage = {Reflection.property1(new PropertyReference1Impl(PortfolioRiskSummaryWidget.class, "viewModel", "getViewModel()Lbr/com/xpinc/riskgenius/summary/presentation/PortfolioRiskSummaryWidgetViewModel;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~((~i4) | i);
        int i8 = (~((~i) | (~i2))) | i7;
        int i9 = i | i2;
        int i10 = i + i2 + i5 + ((-39394691) * i6) + ((-2104995841) * i3);
        int i11 = i10 * i10;
        int i12 = (i * (-1880913482)) + 198443008 + ((-1880913482) * i2) + ((-1126725195) * i7) + (i8 * 1126725195) + (1126725195 * i9) + ((-754188288) * i5) + ((-1529085952) * i6) + ((-319553536) * i3) + ((-289079296) * i11);
        int i13 = ((i * 1773844906) - 1404835566) + (i2 * 1773844906) + (i7 * (-613)) + (i8 * 613) + (i9 * 613) + (i5 * 1773845519) + (i6 * 1055723859) + (i3 * 1996616689) + (i11 * (-1450508288));
        return i12 + ((i13 * i13) * (-778371072)) != 1 ? ColorUtilsCompanion(objArr) : IsEnabledMessage(objArr);
    }

    public PortfolioRiskSummaryWidget() {
        final PortfolioRiskSummaryWidget portfolioRiskSummaryWidget = this;
        this.FlutterError = new FragmentViewModelDelegate(Reflection.getOrCreateKotlinClass(PortfolioRiskSummaryWidgetViewModel.class), portfolioRiskSummaryWidget, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.riskgenius.summary.presentation.PortfolioRiskSummaryWidget$special$$inlined$appViewModel$1
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            private DaggerViewModelFactory ColorUtilsCompanion() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 35;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory factory = portfolioRiskSummaryWidget.getFactory();
                int i4 = ColorUtils + 87;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 87 / 0;
                }
                return factory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 41;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryColorUtilsCompanion = ColorUtilsCompanion();
                int i4 = ColorUtils + 13;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return daggerViewModelFactoryColorUtilsCompanion;
                }
                throw null;
            }
        });
    }

    private final WidgetPortfolioRiskSummaryBinding IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        WidgetPortfolioRiskSummaryBinding widgetPortfolioRiskSummaryBinding = this.ColorUtilsCompanion;
        Intrinsics.checkNotNull(widgetPortfolioRiskSummaryBinding);
        int i4 = FlutterError + 71;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return widgetPortfolioRiskSummaryBinding;
        }
        throw null;
    }

    static {
        int i = WakelockPlusApiCompanion + 103;
        ToggleMessage = i % 128;
        int i2 = i % 2;
    }

    private final PortfolioRiskSummaryWidgetViewModel ColorUtilsCompanion() {
        FragmentViewModelDelegate fragmentViewModelDelegate;
        PortfolioRiskSummaryWidget portfolioRiskSummaryWidget;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            fragmentViewModelDelegate = this.FlutterError;
            portfolioRiskSummaryWidget = this;
            kProperty = IsEnabledMessage[0];
        } else {
            fragmentViewModelDelegate = this.FlutterError;
            portfolioRiskSummaryWidget = this;
            kProperty = IsEnabledMessage[0];
        }
        return (PortfolioRiskSummaryWidgetViewModel) fragmentViewModelDelegate.FlutterError(portfolioRiskSummaryWidget, kProperty);
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        PortfolioRiskSummaryWidget portfolioRiskSummaryWidget = (PortfolioRiskSummaryWidget) objArr[0];
        LayoutInflater layoutInflater = (LayoutInflater) objArr[1];
        ViewGroup viewGroup = (ViewGroup) objArr[2];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(layoutInflater, "");
        portfolioRiskSummaryWidget.ColorUtilsCompanion = (WidgetPortfolioRiskSummaryBinding) DataBindingUtil.inflate(LayoutInflater.from(portfolioRiskSummaryWidget.getContext()), R.layout.ColorUtils, viewGroup, false);
        portfolioRiskSummaryWidget.IsEnabledMessageCompanion();
        portfolioRiskSummaryWidget.getLifecycle().addObserver(portfolioRiskSummaryWidget.ColorUtilsCompanion());
        View root = portfolioRiskSummaryWidget.IsEnabledMessageCompanion().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "");
        int i4 = IsEnabledMessageCompanion + 5;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return root;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            super.onViewCreated(p0, p1);
            ColorUtils();
            IsEnabledMessage();
            FlutterError();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        ColorUtils();
        IsEnabledMessage();
        FlutterError();
        int i3 = IsEnabledMessageCompanion + 117;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        super.onDestroyView();
        this.ColorUtilsCompanion = null;
        if (i3 == 0) {
            throw null;
        }
        int i4 = FlutterError + 89;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SomaCardRisk somaCardRisk = IsEnabledMessageCompanion().ColorUtils;
        somaCardRisk.setBeforeLabel(somaCardRisk.getContext().getString(R.string.FlutterError));
        somaCardRisk.setAfterLabel(somaCardRisk.getContext().getString(R.string.IsEnabledMessageCompanion));
        somaCardRisk.setPolicyLimitLabel(somaCardRisk.getContext().getString(R.string.ColorUtilsCompanion));
        somaCardRisk.setProfileLimitLabel(somaCardRisk.getContext().getString(R.string.WakelockPlusApi));
        int i4 = IsEnabledMessageCompanion + 65;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private final void FlutterError() {
        int i = 2 % 2;
        SingleLiveEvent<StateComponent.State> singleLiveEventIsEnabledMessage = ColorUtilsCompanion().IsEnabledMessage();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "");
        singleLiveEventIsEnabledMessage.observe(viewLifecycleOwner, new SafeObserver(new Function1() { // from class: br.com.xpinc.riskgenius.summary.presentation.PortfolioRiskSummaryWidget$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 63;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = PortfolioRiskSummaryWidget.IsEnabledMessage(this.IsEnabledMessage, (StateComponent.State) obj);
                int i5 = FlutterError + 103;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 5 / 0;
                }
                return unitIsEnabledMessage;
            }
        }));
        int i2 = FlutterError + 49;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static final Unit FlutterError(PortfolioRiskSummaryWidget portfolioRiskSummaryWidget, StateComponent.State state) {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(portfolioRiskSummaryWidget, "");
            Intrinsics.checkNotNullParameter(state, "");
            portfolioRiskSummaryWidget.IsEnabledMessageCompanion().ColorUtils.setCurrentState(state);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(portfolioRiskSummaryWidget, "");
        Intrinsics.checkNotNullParameter(state, "");
        portfolioRiskSummaryWidget.IsEnabledMessageCompanion().ColorUtils.setCurrentState(state);
        int i3 = 79 / 0;
        return Unit.INSTANCE;
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        SingleLiveEvent<CardRiskContent> singleLiveEventColorUtilsCompanion = ColorUtilsCompanion().ColorUtilsCompanion();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "");
        singleLiveEventColorUtilsCompanion.observe(viewLifecycleOwner, new SafeObserver(new Function1() { // from class: br.com.xpinc.riskgenius.summary.presentation.PortfolioRiskSummaryWidget$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 27;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = PortfolioRiskSummaryWidget.ColorUtilsCompanion(this.IsEnabledMessage, (CardRiskContent) obj);
                int i5 = ColorUtils + 67;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 59 / 0;
                }
                return unitColorUtilsCompanion;
            }
        }));
        int i2 = FlutterError + 23;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        PortfolioRiskSummaryWidget portfolioRiskSummaryWidget = (PortfolioRiskSummaryWidget) objArr[0];
        CardRiskContent cardRiskContent = (CardRiskContent) objArr[1];
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(portfolioRiskSummaryWidget, "");
            Intrinsics.checkNotNullParameter(cardRiskContent, "");
            SomaCardRisk somaCardRisk = portfolioRiskSummaryWidget.IsEnabledMessageCompanion().ColorUtils;
            BindingAdapter bindingAdapter = BindingAdapter.INSTANCE;
            Intrinsics.checkNotNull(somaCardRisk);
            BindingAdapter.ColorUtilsCompanion(somaCardRisk, cardRiskContent);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(portfolioRiskSummaryWidget, "");
        Intrinsics.checkNotNullParameter(cardRiskContent, "");
        SomaCardRisk somaCardRisk2 = portfolioRiskSummaryWidget.IsEnabledMessageCompanion().ColorUtils;
        BindingAdapter bindingAdapter2 = BindingAdapter.INSTANCE;
        Intrinsics.checkNotNull(somaCardRisk2);
        BindingAdapter.ColorUtilsCompanion(somaCardRisk2, cardRiskContent);
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/riskgenius/summary/presentation/PortfolioRiskSummaryWidget$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/riskgenius/summary/presentation/PortfolioRiskSummaryWidget;", "FlutterError", "()Lbr/com/xpinc/riskgenius/summary/presentation/PortfolioRiskSummaryWidget;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int FlutterError;

        private Companion() {
        }

        public static PortfolioRiskSummaryWidget FlutterError() {
            int i = 2 % 2;
            PortfolioRiskSummaryWidget portfolioRiskSummaryWidget = new PortfolioRiskSummaryWidget();
            int i2 = FlutterError + 57;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 2 / 0;
            }
            return portfolioRiskSummaryWidget;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        return (View) IsEnabledMessage(2063113523, -2063113522, SuitabilityChangePresenter.ColorUtilsCompanion(), new Object[]{this, p0, p1, p2}, SuitabilityChangePresenter.ColorUtilsCompanion(), SuitabilityChangePresenter.ColorUtilsCompanion(), SuitabilityChangePresenter.ColorUtilsCompanion());
    }

    private static final Unit IsEnabledMessage(PortfolioRiskSummaryWidget portfolioRiskSummaryWidget, CardRiskContent cardRiskContent) {
        return (Unit) IsEnabledMessage(-501172585, 501172585, SuitabilityChangePresenter.ColorUtilsCompanion(), new Object[]{portfolioRiskSummaryWidget, cardRiskContent}, SuitabilityChangePresenter.ColorUtilsCompanion(), SuitabilityChangePresenter.ColorUtilsCompanion(), SuitabilityChangePresenter.ColorUtilsCompanion());
    }

    public static /* synthetic */ Unit IsEnabledMessage(PortfolioRiskSummaryWidget portfolioRiskSummaryWidget, StateComponent.State state) {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(portfolioRiskSummaryWidget, state);
        int i4 = IsEnabledMessageCompanion + 67;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return unitFlutterError;
        }
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(PortfolioRiskSummaryWidget portfolioRiskSummaryWidget, CardRiskContent cardRiskContent) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) IsEnabledMessage(-501172585, 501172585, SuitabilityChangePresenter.ColorUtilsCompanion(), new Object[]{portfolioRiskSummaryWidget, cardRiskContent}, SuitabilityChangePresenter.ColorUtilsCompanion(), SuitabilityChangePresenter.ColorUtilsCompanion(), SuitabilityChangePresenter.ColorUtilsCompanion());
        int i4 = IsEnabledMessageCompanion + 89;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }
}
