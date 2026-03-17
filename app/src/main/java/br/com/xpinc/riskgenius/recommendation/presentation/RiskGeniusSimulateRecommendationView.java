package br.com.xpinc.riskgenius.recommendation.presentation;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ViewFlipper;
import br.com.xp.carteira.di.DaggerAppComponent;
import br.com.xpinc.riskgenius.recommendation.R;
import br.com.xpinc.riskgenius.recommendation.databinding.ViewSimulateRecommendationContainerBinding;
import br.com.xpinc.riskgenius.recommendation.domain.model.RiskSimulateRecommendationContent;
import br.com.xpinc.soma.riskgenius.SomaCardRisk;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.ContextExtensionKt;
import com.xpinc.soma.utils.Style;
import com.xpinc.soma.utils.StyleTextExtensionKt;
import com.xpinc.soma.utils.ViewExtentionKt;
import com.xpinc.soma.view.StateComponent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 =2\u00020\u0001:\u0002=>B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\f\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\u000fJ\u000f\u0010\u0017\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0017\u0010\u000fJ\u0017\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0019\u0010\u000fR\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u0014\u0010\u0016\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001dR\u0016\u0010\f\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u001aR\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u001eR\"\u0010 \u001a\u00020\u001f8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010'\u001a\u00020&8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u0010-\u001a\u00020&8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b-\u0010(\u001a\u0004\b.\u0010*\"\u0004\b/\u0010,R.\u00101\u001a\u0004\u0018\u00010\u00142\b\u00100\u001a\u0004\u0018\u00010\u00148\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u0010\u0015R(\u00107\u001a\b\u0012\u0004\u0012\u00020\u000b068\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<"}, d2 = {"Lbr/com/xpinc/riskgenius/recommendation/presentation/RiskGeniusSimulateRecommendationView;", "Landroid/widget/ViewFlipper;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "FlutterError", "(Landroid/util/AttributeSet;)V", "IsEnabledMessage", "()V", "Lbr/com/xpinc/riskgenius/recommendation/domain/model/RiskSimulateRecommendationContent;", "result", "setSimulateRecommendationRiskData", "(Lbr/com/xpinc/riskgenius/recommendation/domain/model/RiskSimulateRecommendationContent;)V", "Lbr/com/xpinc/riskgenius/recommendation/presentation/RiskGeniusSimulateRecommendationView$SimulateRecommendationViewState;", "(Lbr/com/xpinc/riskgenius/recommendation/presentation/RiskGeniusSimulateRecommendationView$SimulateRecommendationViewState;)V", "ColorUtilsCompanion", "ToggleMessage", "(I)V", "ColorUtils", "I", "IsEnabledMessageCompanion", "Lbr/com/xpinc/riskgenius/recommendation/databinding/ViewSimulateRecommendationContainerBinding;", "Lbr/com/xpinc/riskgenius/recommendation/databinding/ViewSimulateRecommendationContainerBinding;", "Ljava/lang/Integer;", "", "shouldRetryOnError", "Z", "getShouldRetryOnError", "()Z", "setShouldRetryOnError", "(Z)V", "", "simulateErrorTitle", "Ljava/lang/String;", "getSimulateErrorTitle", "()Ljava/lang/String;", "setSimulateErrorTitle", "(Ljava/lang/String;)V", "simulateErrorMessage", "getSimulateErrorMessage", "setSimulateErrorMessage", "value", "currentState", "Lbr/com/xpinc/riskgenius/recommendation/presentation/RiskGeniusSimulateRecommendationView$SimulateRecommendationViewState;", "getCurrentState", "()Lbr/com/xpinc/riskgenius/recommendation/presentation/RiskGeniusSimulateRecommendationView$SimulateRecommendationViewState;", "setCurrentState", "Lkotlin/Function0;", "onRetry", "Lkotlin/jvm/functions/Function0;", "getOnRetry", "()Lkotlin/jvm/functions/Function0;", "setOnRetry", "(Lkotlin/jvm/functions/Function0;)V", "Companion", "SimulateRecommendationViewState"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RiskGeniusSimulateRecommendationView extends ViewFlipper {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final ViewSimulateRecommendationContainerBinding ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private int FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private Integer ColorUtils;
    private final int IsEnabledMessage;
    private final int IsEnabledMessageCompanion;
    private SimulateRecommendationViewState currentState;
    private Function0<Unit> onRetry;
    private boolean shouldRetryOnError;
    private String simulateErrorMessage;
    private String simulateErrorTitle;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~(i | i5);
        int i8 = (~i2) | (~i5);
        int i9 = (~i8) | i;
        int i10 = (~(i5 | i2)) | (~((~i) | i2)) | (~(i8 | i));
        int i11 = i2 + i + i3 + ((-101282902) * i6) + ((-829309908) * i4);
        int i12 = i11 * i11;
        int i13 = ((i2 * 42798203) - 224002048) + (42798203 * i) + ((-1233194106) * i7) + (1828579084 * i9) + (1233194106 * i10) + ((-1190395904) * i3) + (1710751744 * i6) + ((-1643118592) * i4) + ((-1134166016) * i12);
        int i14 = (i2 * 1745018779) + 1790267665 + (i * 1745018779) + (i7 * (-58)) + (i9 * PaymentManager.ERROR_SPAY_RESET) + (i10 * 58) + (i3 * 1745018721) + (i6 * (-1587019414)) + (i4 * (-1871011668)) + (i12 * 1017511936);
        if (i13 + (i14 * i14 * (-1139146752)) != 1) {
            return FlutterError(objArr);
        }
        RiskGeniusSimulateRecommendationView riskGeniusSimulateRecommendationView = (RiskGeniusSimulateRecommendationView) objArr[0];
        int i15 = 2 % 2;
        int i16 = WakelockPlusApi + 47;
        Messages_gKt = i16 % 128;
        if (i16 % 2 == 0) {
            IsEnabledMessage(2050617922, -2050617922, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), new Object[]{riskGeniusSimulateRecommendationView}, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion());
            riskGeniusSimulateRecommendationView.setMeasureAllChildren(true);
        } else {
            IsEnabledMessage(2050617922, -2050617922, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), new Object[]{riskGeniusSimulateRecommendationView}, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion());
            riskGeniusSimulateRecommendationView.setMeasureAllChildren(false);
        }
        riskGeniusSimulateRecommendationView.ColorUtilsCompanion.ColorUtilsCompanion.setCurrentState(StateComponent.State.WakelockPlusApi);
        return null;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ RiskGeniusSimulateRecommendationView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            int i4 = Messages_gKt;
            int i5 = i4 + 63;
            WakelockPlusApi = i5 % 128;
            if (i5 % 2 != 0) {
                throw null;
            }
            int i6 = i4 + 107;
            WakelockPlusApi = i6 % 128;
            int i7 = i6 % 2;
            int i8 = 2 % 2;
            attributeSet = null;
        }
        i = (i3 & 4) != 0 ? R.attr.IsEnabledMessageCompanion : i;
        if ((i3 & 8) != 0) {
            int i9 = Messages_gKt + 111;
            WakelockPlusApi = i9 % 128;
            int i10 = i9 % 2;
            i2 = R.style.IsEnabledMessageCompanion;
        }
        this(context, attributeSet, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private RiskGeniusSimulateRecommendationView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        this.IsEnabledMessage = i;
        this.IsEnabledMessageCompanion = i2;
        ViewSimulateRecommendationContainerBinding viewSimulateRecommendationContainerBindingIsEnabledMessageCompanion = ViewSimulateRecommendationContainerBinding.IsEnabledMessageCompanion(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(viewSimulateRecommendationContainerBindingIsEnabledMessageCompanion, "");
        this.ColorUtilsCompanion = viewSimulateRecommendationContainerBindingIsEnabledMessageCompanion;
        this.shouldRetryOnError = true;
        String string = context.getString(R.string.WakelockPlusApiCompanion);
        Intrinsics.checkNotNullExpressionValue(string, "");
        this.simulateErrorTitle = string;
        String string2 = context.getString(R.string.FlutterError);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        this.simulateErrorMessage = string2;
        this.onRetry = new Function0() { // from class: br.com.xpinc.riskgenius.recommendation.presentation.RiskGeniusSimulateRecommendationView$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = 2 % 2;
                int i4 = ColorUtils + 101;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                Unit unitIsEnabledMessageCompanion = RiskGeniusSimulateRecommendationView.IsEnabledMessageCompanion();
                int i6 = IsEnabledMessageCompanion + 35;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                return unitIsEnabledMessageCompanion;
            }
        };
        FlutterError(attributeSet);
        int iColorUtilsCompanion = DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion();
        IsEnabledMessage(-1015730258, 1015730259, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), new Object[]{this}, iColorUtilsCompanion, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion());
        setCurrentState(SimulateRecommendationViewState.FlutterError);
    }

    public final void setCurrentState(SimulateRecommendationViewState simulateRecommendationViewState) {
        SimulateRecommendationViewState simulateRecommendationViewState2;
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 27;
        WakelockPlusApi = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        if (simulateRecommendationViewState != null) {
            if (simulateRecommendationViewState != this.currentState) {
                int i4 = i2 + 45;
                WakelockPlusApi = i4 % 128;
                int i5 = i4 % 2;
                simulateRecommendationViewState2 = simulateRecommendationViewState;
            } else {
                simulateRecommendationViewState2 = null;
            }
            if (simulateRecommendationViewState2 != null) {
                int i6 = WakelockPlusApi + 27;
                Messages_gKt = i6 % 128;
                if (i6 % 2 != 0) {
                    this.currentState = simulateRecommendationViewState;
                    FlutterError(simulateRecommendationViewState2);
                } else {
                    this.currentState = simulateRecommendationViewState;
                    FlutterError(simulateRecommendationViewState2);
                    throw null;
                }
            }
        }
    }

    private static final Unit FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 9;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApi + 107;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    public final void setSimulateRecommendationRiskData(RiskSimulateRecommendationContent result) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(result, "");
        setCurrentState(SimulateRecommendationViewState.IsEnabledMessageCompanion);
        SomaCardRisk somaCardRisk = this.ColorUtilsCompanion.IsEnabledMessageCompanion;
        somaCardRisk.setTitle(result.getTitle());
        somaCardRisk.setPolicyLimitLabel(somaCardRisk.getContext().getString(R.string.ColorUtils));
        somaCardRisk.setPolicyLimitTitle(result.getInvestorProfile().getPolicy().getName());
        somaCardRisk.setPolicyLimitValue(result.getInvestorProfile().getPolicy().getLimit());
        somaCardRisk.setPolicyLimitFormattedValue(result.getInvestorProfile().getPolicy().getLimitLabel());
        somaCardRisk.setPolicyLimitIconRef(result.getInvestorProfile().getProfile().getIcon());
        somaCardRisk.setProfileLimitLabel(somaCardRisk.getContext().getString(R.string.IsEnabledMessageCompanion));
        somaCardRisk.setProfileLimitTitle(result.getInvestorProfile().getProfile().getName());
        somaCardRisk.setProfileLimitValue(result.getInvestorProfile().getProfile().getLimit());
        somaCardRisk.setProfileLimitFormattedValue(result.getInvestorProfile().getProfile().getLimitLabel());
        somaCardRisk.setProfileLimitIconRef(result.getInvestorProfile().getProfile().getIcon());
        somaCardRisk.setBeforeLabel(somaCardRisk.getContext().getString(R.string.ColorUtilsCompanion));
        somaCardRisk.setBeforeValue(result.getPortfolioRiskBeforeOperation().getValue());
        somaCardRisk.setBeforeFormattedValue(result.getPortfolioRiskBeforeOperation().getLabel());
        somaCardRisk.setAfterLabel(somaCardRisk.getContext().getString(R.string.IsEnabledMessage));
        somaCardRisk.setAfterValue(result.getPortfolioRiskAfterOperation().getValue());
        somaCardRisk.setAfterFormattedValue(result.getPortfolioRiskAfterOperation().getLabel());
        String advisory = result.getAdvisory();
        if (advisory != null) {
            Object obj = null;
            if (StringsKt.isBlank(advisory)) {
                advisory = null;
            }
            if (advisory != null) {
                int i2 = Messages_gKt + 3;
                WakelockPlusApi = i2 % 128;
                int i3 = i2 % 2;
                SomaTextView somaTextView = this.ColorUtilsCompanion.ColorUtils;
                Intrinsics.checkNotNullExpressionValue(somaTextView, "");
                ViewExtentionKt.FlutterError(somaTextView);
                this.ColorUtilsCompanion.ColorUtils.setText(StyleTextExtensionKt.IsEnabledMessage(advisory, new Style[0]));
                int i4 = WakelockPlusApi + 1;
                Messages_gKt = i4 % 128;
                if (i4 % 2 != 0) {
                    return;
                }
                obj.hashCode();
                throw null;
            }
        }
        SomaTextView somaTextView2 = this.ColorUtilsCompanion.ColorUtils;
        Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
        ViewExtentionKt.IsEnabledMessageCompanion(somaTextView2);
    }

    private final void FlutterError(SimulateRecommendationViewState p0) {
        int i = 2 % 2;
        int i2 = WhenMappings.$EnumSwitchMapping$0[p0.ordinal()];
        if (i2 == 1) {
            ToggleMessage();
        } else {
            int i3 = WakelockPlusApi + 93;
            int i4 = i3 % 128;
            Messages_gKt = i4;
            if (i3 % 2 != 0 ? i2 == 2 : i2 == 5) {
                int i5 = i4 + 81;
                WakelockPlusApi = i5 % 128;
                if (i5 % 2 != 0) {
                    ColorUtilsCompanion();
                    throw null;
                }
                ColorUtilsCompanion();
            }
        }
        ColorUtilsCompanion(p0.IsEnabledMessage());
    }

    private static final Unit FlutterError(RiskGeniusSimulateRecommendationView riskGeniusSimulateRecommendationView) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 29;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(riskGeniusSimulateRecommendationView, "");
            riskGeniusSimulateRecommendationView.onRetry.invoke();
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(riskGeniusSimulateRecommendationView, "");
        riskGeniusSimulateRecommendationView.onRetry.invoke();
        int i3 = 73 / 0;
        return Unit.INSTANCE;
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        this.ColorUtilsCompanion.IsEnabledMessageCompanion.setCurrentState(StateComponent.State.ColorUtils);
        this.ColorUtilsCompanion.IsEnabledMessageCompanion.setCardRiskErrorTitle(this.simulateErrorTitle);
        this.ColorUtilsCompanion.IsEnabledMessageCompanion.setCardRiskErrorMessage(this.simulateErrorMessage);
        this.ColorUtilsCompanion.IsEnabledMessageCompanion.setOnRetryClickListener(new Function0() { // from class: br.com.xpinc.riskgenius.recommendation.presentation.RiskGeniusSimulateRecommendationView$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = FlutterError + 69;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = RiskGeniusSimulateRecommendationView.ColorUtilsCompanion(this.ColorUtils);
                int i5 = FlutterError + 7;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtilsCompanion;
            }
        });
        SomaTextView somaTextView = this.ColorUtilsCompanion.ColorUtils;
        Intrinsics.checkNotNullExpressionValue(somaTextView, "");
        ViewExtentionKt.IsEnabledMessageCompanion(somaTextView);
        int i2 = Messages_gKt + 117;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ToggleMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 67;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtilsCompanion.IsEnabledMessageCompanion.setCurrentState(StateComponent.State.ColorUtilsCompanion);
        int i4 = Messages_gKt + 21;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ColorUtilsCompanion(int p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 63;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        setDisplayedChild(p0);
        int i4 = Messages_gKt + 109;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        RiskGeniusSimulateRecommendationView riskGeniusSimulateRecommendationView = (RiskGeniusSimulateRecommendationView) objArr[0];
        int i = 2 % 2;
        Integer num = riskGeniusSimulateRecommendationView.ColorUtils;
        if (num == null) {
            riskGeniusSimulateRecommendationView.ColorUtilsCompanion.IsEnabledMessageCompanion.setBackgroundColor(riskGeniusSimulateRecommendationView.FlutterError);
            riskGeniusSimulateRecommendationView.ColorUtilsCompanion.ColorUtilsCompanion.setBackgroundColor(riskGeniusSimulateRecommendationView.FlutterError);
            int i2 = WakelockPlusApi + 95;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            return null;
        }
        int iIntValue = num.intValue();
        riskGeniusSimulateRecommendationView.ColorUtilsCompanion.ColorUtilsCompanion.setBackgroundResource(iIntValue);
        riskGeniusSimulateRecommendationView.ColorUtilsCompanion.IsEnabledMessageCompanion.setBackgroundResource(iIntValue);
        int i4 = Messages_gKt + 105;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/riskgenius/recommendation/presentation/RiskGeniusSimulateRecommendationView$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\n\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\u000bj\u0002\b\fj\u0002\b\b"}, d2 = {"Lbr/com/xpinc/riskgenius/recommendation/presentation/RiskGeniusSimulateRecommendationView$SimulateRecommendationViewState;", "", "", "p0", "<init>", "(Ljava/lang/String;II)V", "Messages_gKt", "I", "IsEnabledMessage", "()I", "ColorUtilsCompanion", "FlutterError", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class SimulateRecommendationViewState {
        private static final /* synthetic */ SimulateRecommendationViewState[] ColorUtils;
        private static final /* synthetic */ EnumEntries ColorUtilsCompanion;
        private static int ToggleMessage = 1;
        private static int ToggleMessageCompanion = 1;
        private static int WakelockPlusApi;
        private static int WakelockPlusApiCompanion;

        /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
        private final int ColorUtilsCompanion;
        public static final SimulateRecommendationViewState FlutterError = new SimulateRecommendationViewState("LOADING", 0, 0);
        public static final SimulateRecommendationViewState IsEnabledMessageCompanion = new SimulateRecommendationViewState("REGULAR", 1, 1);
        public static final SimulateRecommendationViewState IsEnabledMessage = new SimulateRecommendationViewState("ERROR", 2, 1);

        private SimulateRecommendationViewState(String str, int i, int i2) {
            this.ColorUtilsCompanion = i2;
        }

        static {
            SimulateRecommendationViewState[] simulateRecommendationViewStateArrColorUtils = ColorUtils();
            ColorUtils = simulateRecommendationViewStateArrColorUtils;
            ColorUtilsCompanion = EnumEntriesKt.enumEntries(simulateRecommendationViewStateArrColorUtils);
            int i = WakelockPlusApi + 51;
            ToggleMessage = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        }

        public static SimulateRecommendationViewState valueOf(String str) {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCompanion + 79;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            SimulateRecommendationViewState simulateRecommendationViewState = (SimulateRecommendationViewState) Enum.valueOf(SimulateRecommendationViewState.class, str);
            int i4 = ToggleMessageCompanion + 47;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            return simulateRecommendationViewState;
        }

        public static SimulateRecommendationViewState[] values() {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCompanion + 13;
            ToggleMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return (SimulateRecommendationViewState[]) ColorUtils.clone();
            }
            throw null;
        }

        public final int IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCompanion + 103;
            int i3 = i2 % 128;
            ToggleMessageCompanion = i3;
            int i4 = i2 % 2;
            int i5 = this.ColorUtilsCompanion;
            int i6 = i3 + 15;
            WakelockPlusApiCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 12 / 0;
            }
            return i5;
        }

        private static final /* synthetic */ SimulateRecommendationViewState[] ColorUtils() {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCompanion + 39;
            ToggleMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return new SimulateRecommendationViewState[]{FlutterError, IsEnabledMessageCompanion, IsEnabledMessage};
            }
            SimulateRecommendationViewState[] simulateRecommendationViewStateArr = new SimulateRecommendationViewState[3];
            simulateRecommendationViewStateArr[0] = FlutterError;
            simulateRecommendationViewStateArr[0] = IsEnabledMessageCompanion;
            simulateRecommendationViewStateArr[2] = IsEnabledMessage;
            return simulateRecommendationViewStateArr;
        }
    }

    private final void FlutterError(AttributeSet p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 23;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(p0, R.styleable.MediaDescriptionCompatApi21Impl, this.IsEnabledMessage, this.IsEnabledMessageCompanion);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        int i4 = R.styleable.RatingCompat1;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        this.FlutterError = typedArrayObtainStyledAttributes.getColor(i4, ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.ColorUtilsCompanion));
        Integer numValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getResourceId(R.styleable.MediaMetadataCompat, 0));
        if (numValueOf.intValue() == 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            this.ColorUtils = Integer.valueOf(numValueOf.intValue());
        }
        this.shouldRetryOnError = typedArrayObtainStyledAttributes.getBoolean(R.styleable.RatingCompatStarStyle, this.shouldRetryOnError);
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.RatingCompat);
        if (string == null) {
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "");
            string = ContextExtensionKt.IsEnabledMessage(context2);
        }
        this.simulateErrorTitle = string;
        String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.RatingCompatApi19Impl);
        if (string2 == null) {
            int i5 = WakelockPlusApi + 81;
            Messages_gKt = i5 % 128;
            if (i5 % 2 == 0) {
                Context context3 = getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "");
                ContextExtensionKt.IsEnabledMessage(context3);
                throw null;
            }
            Context context4 = getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "");
            string2 = ContextExtensionKt.IsEnabledMessage(context4);
        }
        this.simulateErrorMessage = string2;
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setSimulateErrorTitle(String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 81;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.simulateErrorTitle = str;
        int i4 = Messages_gKt + 81;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setSimulateErrorMessage(String str) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 83;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.simulateErrorMessage = str;
        int i4 = Messages_gKt + 19;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public final void setShouldRetryOnError(boolean z) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 85;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        this.shouldRetryOnError = z;
        int i5 = i2 + 29;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setOnRetry(Function0<Unit> function0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 31;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function0, "");
        this.onRetry = function0;
        int i4 = WakelockPlusApi + 79;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getSimulateErrorTitle() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 79;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        String str = this.simulateErrorTitle;
        int i5 = i2 + 103;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getSimulateErrorMessage() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 17;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        String str = this.simulateErrorMessage;
        if (i3 != 0) {
            int i4 = 31 / 0;
        }
        return str;
    }

    public final boolean getShouldRetryOnError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 53;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.shouldRetryOnError;
        int i5 = i2 + 85;
        Messages_gKt = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 41 / 0;
        }
        return z;
    }

    public final Function0<Unit> getOnRetry() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 47;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        Function0<Unit> function0 = this.onRetry;
        int i5 = i2 + 3;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return function0;
    }

    public final SimulateRecommendationViewState getCurrentState() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 75;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        SimulateRecommendationViewState simulateRecommendationViewState = this.currentState;
        int i5 = i3 + 103;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return simulateRecommendationViewState;
    }

    private final void ColorUtils() {
        int iColorUtilsCompanion = DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion();
        IsEnabledMessage(2050617922, -2050617922, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), new Object[]{this}, iColorUtilsCompanion, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion());
    }

    private final void IsEnabledMessage() {
        int iColorUtilsCompanion = DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion();
        IsEnabledMessage(-1015730258, 1015730259, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), new Object[]{this}, iColorUtilsCompanion, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RiskGeniusSimulateRecommendationView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RiskGeniusSimulateRecommendationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RiskGeniusSimulateRecommendationView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    static {
        int i = WakelockPlusApiCompanion + 31;
        ToggleMessageCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        static {
            int[] iArr = new int[SimulateRecommendationViewState.values().length];
            try {
                iArr[SimulateRecommendationViewState.IsEnabledMessageCompanion.ordinal()] = 1;
                int i = IsEnabledMessage + 49;
                IsEnabledMessageCompanion = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SimulateRecommendationViewState.IsEnabledMessage.ordinal()] = 2;
                int i4 = IsEnabledMessage + 5;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                int i6 = 2 % 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(RiskGeniusSimulateRecommendationView riskGeniusSimulateRecommendationView) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 15;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(riskGeniusSimulateRecommendationView);
        int i4 = Messages_gKt + 17;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return unitFlutterError;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 43;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError();
        int i4 = WakelockPlusApi + 15;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return unitFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
