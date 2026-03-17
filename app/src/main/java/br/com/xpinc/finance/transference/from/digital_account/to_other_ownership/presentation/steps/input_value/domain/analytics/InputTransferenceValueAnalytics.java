package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.analytics;

import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceActivity;
import br.com.xpinc.mobile.commons.analytics.AnalyticsImpl;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.koin.androidx.scope.R;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\nR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000f"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/domain/analytics/InputTransferenceValueAnalytics;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/domain/analytics/IInputTransferenceValueAnalytics;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/ToOtherOwnershipTransferenceActivity;", "p0", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "p1", "<init>", "(Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/ToOtherOwnershipTransferenceActivity;Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;)V", "", "IsEnabledMessageCompanion", "()V", "IsEnabledMessage", "ColorUtilsCompanion", "ColorUtils", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/ToOtherOwnershipTransferenceActivity;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InputTransferenceValueAnalytics implements IInputTransferenceValueAnalytics {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessageCompanion = 1;
    private final ToOtherOwnershipTransferenceActivity ColorUtils;
    private final IAnalytics ColorUtilsCompanion;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~(i | i6);
        int i8 = i5 | i7;
        int i9 = (~(i6 | (~i5))) | i;
        int i10 = i + i5 + i3 + ((-1932811043) * i4) + (1521317780 * i2);
        int i11 = i10 * i10;
        int i12 = ((i * (-919556932)) - 154402816) + ((-919556932) * i5) + ((-1121407813) * i7) + (i8 * 1121407813) + (1121407813 * i9) + (201850880 * i3) + ((-2098724864) * i4) + ((-1398800384) * i2) + ((-1444151296) * i11);
        int i13 = (i * 1794637580) + 2133191799 + (i5 * 1794637580) + (i7 * (-161)) + (i8 * 161) + (i9 * 161) + (i3 * 1794637741) + (i4 * (-1844343719)) + (i2 * (-1188939004)) + (i11 * (-394526720));
        if (i12 + (i13 * i13 * 821297152) != 1) {
            return ColorUtilsCompanion(objArr);
        }
        InputTransferenceValueAnalytics inputTransferenceValueAnalytics = (InputTransferenceValueAnalytics) objArr[0];
        int i14 = 2 % 2;
        IAnalytics.DefaultImpls.IsEnabledMessage(inputTransferenceValueAnalytics.ColorUtilsCompanion, new Function1() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.analytics.InputTransferenceValueAnalytics$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i15 = 2 % 2;
                int i16 = IsEnabledMessageCompanion + 71;
                ColorUtilsCompanion = i16 % 128;
                int i17 = i16 % 2;
                AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage = InputTransferenceValueAnalytics.IsEnabledMessage((AnalyticsImpl.AnalyticsParams) obj);
                if (i17 == 0) {
                    int i18 = 86 / 0;
                }
                int i19 = ColorUtilsCompanion + 97;
                IsEnabledMessageCompanion = i19 % 128;
                int i20 = i19 % 2;
                return analyticsParamsIsEnabledMessage;
            }
        });
        int i15 = IsEnabledMessage + 21;
        IsEnabledMessageCompanion = i15 % 128;
        int i16 = i15 % 2;
        return null;
    }

    @Inject
    public InputTransferenceValueAnalytics(ToOtherOwnershipTransferenceActivity toOtherOwnershipTransferenceActivity, IAnalytics iAnalytics) {
        Intrinsics.checkNotNullParameter(toOtherOwnershipTransferenceActivity, "");
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        this.ColorUtils = toOtherOwnershipTransferenceActivity;
        this.ColorUtilsCompanion = iAnalytics;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/domain/analytics/InputTransferenceValueAnalytics$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.analytics.IInputTransferenceValueAnalytics
    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            this.ColorUtilsCompanion.IsEnabledMessage(this.ColorUtils, "ContaDigital_transferir_agencia_conta_informar_valor");
            obj.hashCode();
            throw null;
        }
        this.ColorUtilsCompanion.IsEnabledMessage(this.ColorUtils, "ContaDigital_transferir_agencia_conta_informar_valor");
        int i3 = IsEnabledMessage + 103;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.analytics.IInputTransferenceValueAnalytics
    public final void IsEnabledMessage() {
        int i = 2 % 2;
        IAnalytics.DefaultImpls.IsEnabledMessage(this.ColorUtilsCompanion, new Function1() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.analytics.InputTransferenceValueAnalytics$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 57;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsImpl.AnalyticsParams analyticsParamsColorUtils = InputTransferenceValueAnalytics.ColorUtils((AnalyticsImpl.AnalyticsParams) obj);
                int i5 = FlutterError + 11;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return analyticsParamsColorUtils;
            }
        });
        int i2 = IsEnabledMessageCompanion + 95;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final AnalyticsImpl.AnalyticsParams WakelockPlusApi(AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(analyticsParams, "");
            analyticsParams.ColorUtils("ContaDigital_transferir_agencia_conta_informar_valor");
            analyticsParams.FlutterError("clique");
            return analyticsParams.IsEnabledMessage("botao_continuar");
        }
        Intrinsics.checkNotNullParameter(analyticsParams, "");
        analyticsParams.ColorUtils("ContaDigital_transferir_agencia_conta_informar_valor");
        analyticsParams.FlutterError("clique");
        analyticsParams.IsEnabledMessage("botao_continuar");
        throw null;
    }

    @Override // br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.analytics.IInputTransferenceValueAnalytics
    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        IAnalytics.DefaultImpls.IsEnabledMessage(this.ColorUtilsCompanion, new Function1() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.analytics.InputTransferenceValueAnalytics$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 95;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsImpl.AnalyticsParams analyticsParamsColorUtilsCompanion = InputTransferenceValueAnalytics.ColorUtilsCompanion((AnalyticsImpl.AnalyticsParams) obj);
                int i5 = ColorUtils + 17;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return analyticsParamsColorUtilsCompanion;
            }
        });
        int i2 = IsEnabledMessageCompanion + 15;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final AnalyticsImpl.AnalyticsParams FlutterError(AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(analyticsParams, "");
            analyticsParams.ColorUtils("ContaDigital_transferir_agencia_conta_informar_valor");
            analyticsParams.FlutterError("clique");
            analyticsParams.IsEnabledMessage("botao_continuar_mesmo_assim");
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(analyticsParams, "");
        analyticsParams.ColorUtils("ContaDigital_transferir_agencia_conta_informar_valor");
        analyticsParams.FlutterError("clique");
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage = analyticsParams.IsEnabledMessage("botao_continuar_mesmo_assim");
        int i3 = IsEnabledMessage + 29;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return analyticsParamsIsEnabledMessage;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        AnalyticsImpl.AnalyticsParams analyticsParams = (AnalyticsImpl.AnalyticsParams) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(analyticsParams, "");
        analyticsParams.ColorUtils("ContaDigital_transferir_agencia_conta_informar_valor");
        analyticsParams.FlutterError("clique");
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage = analyticsParams.IsEnabledMessage("botao_cancelar_duplicidade");
        int i4 = IsEnabledMessageCompanion + 23;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return analyticsParamsIsEnabledMessage;
    }

    @Override // br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.analytics.IInputTransferenceValueAnalytics
    public final void ColorUtils() {
        ColorUtilsCompanion(1175614332, R.dimen.IsEnabledMessage(), new Object[]{this}, R.dimen.IsEnabledMessage(), R.dimen.IsEnabledMessage(), -1175614331, R.dimen.IsEnabledMessage());
    }

    private static final AnalyticsImpl.AnalyticsParams IsEnabledMessageCompanion(AnalyticsImpl.AnalyticsParams analyticsParams) {
        return (AnalyticsImpl.AnalyticsParams) ColorUtilsCompanion(118368997, R.dimen.IsEnabledMessage(), new Object[]{analyticsParams}, R.dimen.IsEnabledMessage(), R.dimen.IsEnabledMessage(), -118368997, R.dimen.IsEnabledMessage());
    }

    static {
        int i = FlutterError + 81;
        ToggleMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams IsEnabledMessage(AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsImpl.AnalyticsParams analyticsParams2 = (AnalyticsImpl.AnalyticsParams) ColorUtilsCompanion(118368997, R.dimen.IsEnabledMessage(), new Object[]{analyticsParams}, R.dimen.IsEnabledMessage(), R.dimen.IsEnabledMessage(), -118368997, R.dimen.IsEnabledMessage());
        int i4 = IsEnabledMessageCompanion + 77;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return analyticsParams2;
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams ColorUtilsCompanion(AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsImpl.AnalyticsParams analyticsParamsFlutterError = FlutterError(analyticsParams);
        int i4 = IsEnabledMessageCompanion + 113;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return analyticsParamsFlutterError;
        }
        throw null;
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams ColorUtils(AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsImpl.AnalyticsParams analyticsParamsWakelockPlusApi = WakelockPlusApi(analyticsParams);
        int i4 = IsEnabledMessage + 109;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return analyticsParamsWakelockPlusApi;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
