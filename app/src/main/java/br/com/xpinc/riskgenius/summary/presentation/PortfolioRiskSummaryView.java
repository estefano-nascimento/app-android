package br.com.xpinc.riskgenius.summary.presentation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentActivity;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import br.com.xpinc.mobile.commons.livedata.SafeObserver;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.riskgenius.core.databind.BindingAdapter;
import br.com.xpinc.riskgenius.riskgenius.R;
import br.com.xpinc.riskgenius.riskgenius.databinding.PortfolioRiskSummaryBinding;
import br.com.xpinc.riskgenius.simulate.domain.model.CardRiskContent;
import br.com.xpinc.soma.riskgenius.SomaCardRisk;
import com.xpinc.soma.view.StateComponent;
import io.flutter.plugins.pathprovider.Messages$PathProviderApi$$ExternalSyntheticLambda6;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.androidx.viewmodel.ext.android.ViewModelStoreOwnerExtKt;
import org.koin.core.Koin;
import org.koin.core.KoinComponent;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B%\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\rJ\u000f\u0010\u0011\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\rR\u001b\u0010\u0011\u001a\u00020\u00128CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\"\u0010\u0018\u001a\u00020\u00178\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d"}, d2 = {"Lbr/com/xpinc/riskgenius/summary/presentation/PortfolioRiskSummaryView;", "Landroid/widget/LinearLayout;", "Lorg/koin/core/KoinComponent;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "onAttachedToWindow", "()V", "onDetachedFromWindow", "ColorUtils", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "Lbr/com/xpinc/riskgenius/summary/presentation/PortfolioRiskSummaryViewModel;", "FlutterError", "Lkotlin/Lazy;", "IsEnabledMessage", "()Lbr/com/xpinc/riskgenius/summary/presentation/PortfolioRiskSummaryViewModel;", "Lbr/com/xpinc/riskgenius/riskgenius/databinding/PortfolioRiskSummaryBinding;", "binding", "Lbr/com/xpinc/riskgenius/riskgenius/databinding/PortfolioRiskSummaryBinding;", "getBinding", "()Lbr/com/xpinc/riskgenius/riskgenius/databinding/PortfolioRiskSummaryBinding;", "setBinding", "(Lbr/com/xpinc/riskgenius/riskgenius/databinding/PortfolioRiskSummaryBinding;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PortfolioRiskSummaryView extends LinearLayout implements KoinComponent {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy ColorUtilsCompanion;
    private PortfolioRiskSummaryBinding binding;

    public static /* synthetic */ Object ColorUtils(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~i3;
        int i9 = ~i5;
        int i10 = (~(i8 | i9)) | i7;
        int i11 = ~(i5 | i3);
        int i12 = i10 | i11;
        int i13 = (~(i7 | i3)) | (~(i7 | i9)) | (~(i9 | i3));
        int i14 = i3 + i2 + i + (669352129 * i6) + (266941808 * i4);
        int i15 = i14 * i14;
        int i16 = (720661947 * i3) + 1572077568 + ((-1243901369) * i2) + (1165201990 * i12) + (i11 * (-1165201990)) + ((-1165201990) * i13) + (1885863936 * i) + ((-1100480512) * i6) + ((-1249902592) * i4) + ((-491520000) * i15);
        int i17 = (i3 * 1617402437) + 56426783 + (i2 * 1617401273) + (i12 * (-582)) + (i11 * 582) + (i13 * 582) + (i * 1617401855) + (i6 * 1244927807) + (i4 * (-404665712)) + (i15 * (-45350912));
        return i16 + ((i17 * i17) * 1565261824) != 1 ? ColorUtils(objArr) : ColorUtilsCompanion(objArr);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PortfolioRiskSummaryView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            int i3 = IsEnabledMessageCompanion + 73;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 75 / 0;
            }
            attributeSet = null;
        }
        if ((i2 & 4) != 0) {
            int i5 = ColorUtils;
            int i6 = i5 + 113;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            int i8 = i5 + 53;
            IsEnabledMessageCompanion = i8 % 128;
            if (i8 % 2 == 0) {
                int i9 = 4 / 3;
            } else {
                int i10 = 2 % 2;
            }
            i = 0;
        }
        this(context, attributeSet, i);
    }

    @Override // org.koin.core.KoinComponent
    public final Koin FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return KoinComponent.DefaultImpls.IsEnabledMessageCompanion();
        }
        KoinComponent.DefaultImpls.IsEnabledMessageCompanion();
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PortfolioRiskSummaryView(Context context, AttributeSet attributeSet, int i) {
        Lifecycle lifecycle;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        final FragmentActivity fragmentActivity = (FragmentActivity) context;
        this.ColorUtilsCompanion = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<PortfolioRiskSummaryViewModel>() { // from class: br.com.xpinc.riskgenius.summary.presentation.PortfolioRiskSummaryView$special$$inlined$viewModel$default$1
            private static int $ColorUtils = 1;
            private static int $IsEnabledMessageCompanion;
            final /* synthetic */ Qualifier $IsEnabledMessage = null;
            final /* synthetic */ Function0 $ColorUtilsCompanion = null;

            /* JADX WARN: Type inference failed for: r1v7, types: [androidx.lifecycle.ViewModel, br.com.xpinc.riskgenius.summary.presentation.PortfolioRiskSummaryViewModel] */
            public final PortfolioRiskSummaryViewModel IsEnabledMessage() {
                int i2 = 2 % 2;
                int i3 = $IsEnabledMessageCompanion + 25;
                $ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    ViewModelStoreOwnerExtKt.ColorUtils(fragmentActivity, Reflection.getOrCreateKotlinClass(PortfolioRiskSummaryViewModel.class), this.$IsEnabledMessage, this.$ColorUtilsCompanion);
                    throw null;
                }
                ?? ColorUtils2 = ViewModelStoreOwnerExtKt.ColorUtils(fragmentActivity, Reflection.getOrCreateKotlinClass(PortfolioRiskSummaryViewModel.class), this.$IsEnabledMessage, this.$ColorUtilsCompanion);
                int i4 = $IsEnabledMessageCompanion + 49;
                $ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    return ColorUtils2;
                }
                throw null;
            }

            /* JADX WARN: Type inference failed for: r1v4, types: [androidx.lifecycle.ViewModel, br.com.xpinc.riskgenius.summary.presentation.PortfolioRiskSummaryViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ PortfolioRiskSummaryViewModel invoke() {
                int i2 = 2 % 2;
                int i3 = $ColorUtils + 57;
                $IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                ?? IsEnabledMessage = IsEnabledMessage();
                int i5 = $ColorUtils + 51;
                $IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return IsEnabledMessage;
                }
                throw null;
            }

            {
                super(0);
            }
        });
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(LayoutInflater.from(context), R.layout.IsEnabledMessageCompanion, this, true);
        Intrinsics.checkNotNullExpressionValue(viewDataBindingInflate, "");
        PortfolioRiskSummaryBinding portfolioRiskSummaryBinding = (PortfolioRiskSummaryBinding) viewDataBindingInflate;
        this.binding = portfolioRiskSummaryBinding;
        portfolioRiskSummaryBinding.IsEnabledMessageCompanion((PortfolioRiskSummaryViewModel) ColorUtils(Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), new Object[]{this}, 998229429, -998229429, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion()));
        this.binding.setLifecycleOwner((LifecycleOwner) context);
        LifecycleOwner lifecycleOwner = this.binding.getLifecycleOwner();
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            int i2 = ColorUtils + 97;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            lifecycle.addObserver((PortfolioRiskSummaryViewModel) ColorUtils(Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), new Object[]{this}, 998229429, -998229429, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion()));
            int i4 = ColorUtils + 101;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 4 / 5;
            } else {
                int i6 = 2 % 2;
            }
        }
        SomaCardRisk somaCardRisk = this.binding.IsEnabledMessage;
        somaCardRisk.setCurrentState(StateComponent.State.ColorUtilsCompanion);
        somaCardRisk.setBeforeLabel(context.getString(R.string.FlutterError));
        somaCardRisk.setAfterLabel(context.getString(R.string.IsEnabledMessageCompanion));
        somaCardRisk.setPolicyLimitLabel(context.getString(R.string.ColorUtilsCompanion));
        somaCardRisk.setProfileLimitLabel(context.getString(R.string.WakelockPlusApi));
        IsEnabledMessageCompanion();
        ColorUtils();
        int i7 = ColorUtils + 13;
        IsEnabledMessageCompanion = i7 % 128;
        int i8 = i7 % 2;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        PortfolioRiskSummaryView portfolioRiskSummaryView = (PortfolioRiskSummaryView) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return (PortfolioRiskSummaryViewModel) portfolioRiskSummaryView.ColorUtilsCompanion.getValue();
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onAttachedToWindow() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            super.onAttachedToWindow();
            int iIsEnabledMessageCompanion = Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion();
            ((PortfolioRiskSummaryViewModel) ColorUtils(Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), new Object[]{this}, 998229429, -998229429, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion())).IsEnabledMessage();
            int i3 = 14 / 0;
            return;
        }
        super.onAttachedToWindow();
        int iIsEnabledMessageCompanion2 = Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion();
        ((PortfolioRiskSummaryViewModel) ColorUtils(Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), new Object[]{this}, 998229429, -998229429, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion2, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion())).IsEnabledMessage();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onDetachedFromWindow() {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion();
        super.onDetachedFromWindow();
        int i4 = ColorUtils + 101;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        int iIsEnabledMessageCompanion = Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion();
        SingleLiveEvent<StateComponent.State> singleLiveEventColorUtils = ((PortfolioRiskSummaryViewModel) ColorUtils(Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), new Object[]{this}, 998229429, -998229429, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion())).ColorUtils();
        Object context = getContext();
        Intrinsics.checkNotNull(context, "");
        singleLiveEventColorUtils.observe((LifecycleOwner) context, new SafeObserver(new Function1() { // from class: br.com.xpinc.riskgenius.summary.presentation.PortfolioRiskSummaryView$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 65;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                PortfolioRiskSummaryView portfolioRiskSummaryView = this.IsEnabledMessageCompanion;
                StateComponent.State state = (StateComponent.State) obj;
                if (i4 != 0) {
                    return PortfolioRiskSummaryView.IsEnabledMessageCompanion(portfolioRiskSummaryView, state);
                }
                PortfolioRiskSummaryView.IsEnabledMessageCompanion(portfolioRiskSummaryView, state);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        int i2 = ColorUtils + 91;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 23 / 0;
        }
    }

    private static final Unit FlutterError(PortfolioRiskSummaryView portfolioRiskSummaryView, StateComponent.State state) {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(portfolioRiskSummaryView, "");
            Intrinsics.checkNotNullParameter(state, "");
            portfolioRiskSummaryView.binding.IsEnabledMessage.setCurrentState(state);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(portfolioRiskSummaryView, "");
        Intrinsics.checkNotNullParameter(state, "");
        portfolioRiskSummaryView.binding.IsEnabledMessage.setCurrentState(state);
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int iIsEnabledMessageCompanion = Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion();
        SingleLiveEvent<CardRiskContent> singleLiveEventFlutterError = ((PortfolioRiskSummaryViewModel) ColorUtils(Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), new Object[]{this}, 998229429, -998229429, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion())).FlutterError();
        Object context = getContext();
        Intrinsics.checkNotNull(context, "");
        singleLiveEventFlutterError.observe((LifecycleOwner) context, new SafeObserver(new Function1() { // from class: br.com.xpinc.riskgenius.summary.presentation.PortfolioRiskSummaryView$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 75;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = PortfolioRiskSummaryView.FlutterError(this.FlutterError, (CardRiskContent) obj);
                int i5 = IsEnabledMessageCompanion + 99;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitFlutterError;
            }
        }));
        int i2 = IsEnabledMessageCompanion + 63;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        PortfolioRiskSummaryView portfolioRiskSummaryView = (PortfolioRiskSummaryView) objArr[0];
        CardRiskContent cardRiskContent = (CardRiskContent) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(portfolioRiskSummaryView, "");
            Intrinsics.checkNotNullParameter(cardRiskContent, "");
            SomaCardRisk somaCardRisk = portfolioRiskSummaryView.binding.IsEnabledMessage;
            BindingAdapter bindingAdapter = BindingAdapter.INSTANCE;
            Intrinsics.checkNotNull(somaCardRisk);
            BindingAdapter.ColorUtilsCompanion(somaCardRisk, cardRiskContent);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(portfolioRiskSummaryView, "");
        Intrinsics.checkNotNullParameter(cardRiskContent, "");
        SomaCardRisk somaCardRisk2 = portfolioRiskSummaryView.binding.IsEnabledMessage;
        BindingAdapter bindingAdapter2 = BindingAdapter.INSTANCE;
        Intrinsics.checkNotNull(somaCardRisk2);
        BindingAdapter.ColorUtilsCompanion(somaCardRisk2, cardRiskContent);
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessageCompanion = Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion();
        SingleLiveEvent<CardRiskContent> singleLiveEventFlutterError = ((PortfolioRiskSummaryViewModel) ColorUtils(Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), new Object[]{this}, 998229429, -998229429, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion())).FlutterError();
        Object context = getContext();
        Intrinsics.checkNotNull(context, "");
        singleLiveEventFlutterError.removeObservers((LifecycleOwner) context);
        int iIsEnabledMessageCompanion2 = Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion();
        SingleLiveEvent<StateComponent.State> singleLiveEventColorUtils = ((PortfolioRiskSummaryViewModel) ColorUtils(Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), new Object[]{this}, 998229429, -998229429, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion2, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion())).ColorUtils();
        Object context2 = getContext();
        Intrinsics.checkNotNull(context2, "");
        singleLiveEventColorUtils.removeObservers((LifecycleOwner) context2);
        int i4 = IsEnabledMessageCompanion + 41;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public final void setBinding(PortfolioRiskSummaryBinding portfolioRiskSummaryBinding) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(portfolioRiskSummaryBinding, "");
        this.binding = portfolioRiskSummaryBinding;
        int i4 = ColorUtils + 45;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 46 / 0;
        }
    }

    public final PortfolioRiskSummaryBinding getBinding() {
        int i = 2 % 2;
        int i2 = ColorUtils + 65;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        PortfolioRiskSummaryBinding portfolioRiskSummaryBinding = this.binding;
        if (i3 == 0) {
            int i4 = 28 / 0;
        }
        return portfolioRiskSummaryBinding;
    }

    private static final Unit ColorUtils(PortfolioRiskSummaryView portfolioRiskSummaryView, CardRiskContent cardRiskContent) {
        return (Unit) ColorUtils(Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), new Object[]{portfolioRiskSummaryView, cardRiskContent}, -2071872306, 2071872307, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion());
    }

    private final PortfolioRiskSummaryViewModel IsEnabledMessage() {
        return (PortfolioRiskSummaryViewModel) ColorUtils(Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), new Object[]{this}, 998229429, -998229429, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PortfolioRiskSummaryView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PortfolioRiskSummaryView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(PortfolioRiskSummaryView portfolioRiskSummaryView, StateComponent.State state) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(portfolioRiskSummaryView, state);
        int i4 = ColorUtils + 57;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unitFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(PortfolioRiskSummaryView portfolioRiskSummaryView, CardRiskContent cardRiskContent) {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessageCompanion = Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion();
        Unit unit = (Unit) ColorUtils(Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), new Object[]{portfolioRiskSummaryView, cardRiskContent}, -2071872306, 2071872307, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion());
        int i4 = IsEnabledMessageCompanion + 17;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }
}
