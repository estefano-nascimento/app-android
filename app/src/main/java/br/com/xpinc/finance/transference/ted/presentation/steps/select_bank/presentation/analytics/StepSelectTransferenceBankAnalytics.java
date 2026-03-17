package br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.analytics;

import br.com.xpinc.finance.transference.ted.presentation.TransferenceUsingAgencyAndAccountActivity;
import br.com.xpinc.mobile.commons.analytics.AnalyticsImpl;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import com.google.android.gms.internal.measurement.zzbd;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\nJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\nR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000fR\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0010"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/analytics/StepSelectTransferenceBankAnalytics;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/analytics/IStepSelectTransferenceBankAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "p0", "Lbr/com/xpinc/finance/transference/ted/presentation/TransferenceUsingAgencyAndAccountActivity;", "p1", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;Lbr/com/xpinc/finance/transference/ted/presentation/TransferenceUsingAgencyAndAccountActivity;)V", "", "ColorUtilsCompanion", "()V", "IsEnabledMessage", "IsEnabledMessageCompanion", "FlutterError", "ColorUtils", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "Lbr/com/xpinc/finance/transference/ted/presentation/TransferenceUsingAgencyAndAccountActivity;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StepSelectTransferenceBankAnalytics implements IStepSelectTransferenceBankAnalytics {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final TransferenceUsingAgencyAndAccountActivity ColorUtils;
    private final IAnalytics IsEnabledMessageCompanion;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i4;
        int i8 = ~((~i3) | i7);
        int i9 = (~i2) | (~(i7 | i3));
        int i10 = i3 | i2 | i7;
        int i11 = i2 + i4 + i6 + (1635157569 * i) + ((-1141649966) * i5);
        int i12 = i11 * i11;
        int i13 = (((-1186836012) * i2) - 711983104) + (488484398 * i4) + (i8 * 1309823443) + (1309823443 * i9) + ((-1309823443) * i10) + (1798307840 * i6) + (1462763520 * i) + (1566572544 * i5) + (1631846400 * i12);
        int i14 = (i2 * 1521345644) + 2088555610 + (i4 * 1521346098) + (i8 * (-227)) + (i9 * (-227)) + (i10 * 227) + (i6 * 1521345871) + (i * (-1382509809)) + (i5 * 37969358) + (i12 * (-671350784));
        return i13 + ((i14 * i14) * (-1069809664)) != 1 ? IsEnabledMessage(objArr) : FlutterError(objArr);
    }

    @Inject
    public StepSelectTransferenceBankAnalytics(IAnalytics iAnalytics, TransferenceUsingAgencyAndAccountActivity transferenceUsingAgencyAndAccountActivity) {
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        Intrinsics.checkNotNullParameter(transferenceUsingAgencyAndAccountActivity, "");
        this.IsEnabledMessageCompanion = iAnalytics;
        this.ColorUtils = transferenceUsingAgencyAndAccountActivity;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        StepSelectTransferenceBankAnalytics stepSelectTransferenceBankAnalytics = (StepSelectTransferenceBankAnalytics) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            stepSelectTransferenceBankAnalytics.IsEnabledMessageCompanion.IsEnabledMessage(stepSelectTransferenceBankAnalytics.ColorUtils, "ContaDigital_Transferir_AgenciaConta_BancoDestino");
            return null;
        }
        stepSelectTransferenceBankAnalytics.IsEnabledMessageCompanion.IsEnabledMessage(stepSelectTransferenceBankAnalytics.ColorUtils, "ContaDigital_Transferir_AgenciaConta_BancoDestino");
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.analytics.IStepSelectTransferenceBankAnalytics
    public final void IsEnabledMessage() {
        int i = 2 % 2;
        IAnalytics.DefaultImpls.IsEnabledMessage(this.IsEnabledMessageCompanion, new Function1() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.analytics.StepSelectTransferenceBankAnalytics$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 79;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsImpl.AnalyticsParams analyticsParamsColorUtils = StepSelectTransferenceBankAnalytics.ColorUtils((AnalyticsImpl.AnalyticsParams) obj);
                int i5 = ColorUtilsCompanion + 61;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return analyticsParamsColorUtils;
                }
                throw null;
            }
        });
        int i2 = IsEnabledMessage + 81;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final AnalyticsImpl.AnalyticsParams IsEnabledMessageCompanion(AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(analyticsParams, "");
            analyticsParams.ColorUtils("ContaDigital_Transferir_AgenciaConta_BancoDestino");
            analyticsParams.FlutterError("clique");
            return analyticsParams.IsEnabledMessage("banco_selecionado");
        }
        Intrinsics.checkNotNullParameter(analyticsParams, "");
        analyticsParams.ColorUtils("ContaDigital_Transferir_AgenciaConta_BancoDestino");
        analyticsParams.FlutterError("clique");
        analyticsParams.IsEnabledMessage("banco_selecionado");
        throw null;
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.analytics.IStepSelectTransferenceBankAnalytics
    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            this.IsEnabledMessageCompanion.IsEnabledMessage(this.ColorUtils, "TED_transferencia_interna_TEF_bottom_sheet");
            return;
        }
        this.IsEnabledMessageCompanion.IsEnabledMessage(this.ColorUtils, "TED_transferencia_interna_TEF_bottom_sheet");
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.analytics.IStepSelectTransferenceBankAnalytics
    public final void FlutterError() {
        int i = 2 % 2;
        IAnalytics.DefaultImpls.IsEnabledMessage(this.IsEnabledMessageCompanion, new Function1() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.analytics.StepSelectTransferenceBankAnalytics$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 45;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage = StepSelectTransferenceBankAnalytics.IsEnabledMessage((AnalyticsImpl.AnalyticsParams) obj);
                int i5 = ColorUtilsCompanion + 31;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return analyticsParamsIsEnabledMessage;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = IsEnabledMessage + 101;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static final AnalyticsImpl.AnalyticsParams Messages_gKt(AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = ColorUtils + 13;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(analyticsParams, "");
            analyticsParams.ColorUtils("TED_transferencia_interna_TEF_bottom_sheet");
            analyticsParams.FlutterError("clique");
            return analyticsParams.IsEnabledMessage("botao_continuar");
        }
        Intrinsics.checkNotNullParameter(analyticsParams, "");
        analyticsParams.ColorUtils("TED_transferencia_interna_TEF_bottom_sheet");
        analyticsParams.FlutterError("clique");
        analyticsParams.IsEnabledMessage("botao_continuar");
        throw null;
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.analytics.IStepSelectTransferenceBankAnalytics
    public final void ColorUtils() {
        int i = 2 % 2;
        IAnalytics.DefaultImpls.IsEnabledMessage(this.IsEnabledMessageCompanion, new Function1() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.analytics.StepSelectTransferenceBankAnalytics$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 11;
                IsEnabledMessageCompanion = i3 % 128;
                AnalyticsImpl.AnalyticsParams analyticsParams = (AnalyticsImpl.AnalyticsParams) obj;
                Object[] objArr = new Object[1];
                if (i3 % 2 == 0) {
                    objArr[0] = analyticsParams;
                    return (AnalyticsImpl.AnalyticsParams) StepSelectTransferenceBankAnalytics.IsEnabledMessage(zzbd.IsEnabledMessageCompanion(), -586791099, zzbd.IsEnabledMessageCompanion(), 586791099, objArr, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion());
                }
                objArr[0] = analyticsParams;
                int i4 = 96 / 0;
                return (AnalyticsImpl.AnalyticsParams) StepSelectTransferenceBankAnalytics.IsEnabledMessage(zzbd.IsEnabledMessageCompanion(), -586791099, zzbd.IsEnabledMessageCompanion(), 586791099, objArr, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion());
            }
        });
        int i2 = ColorUtils + 15;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final AnalyticsImpl.AnalyticsParams FlutterError(AnalyticsImpl.AnalyticsParams analyticsParams) {
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage;
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(analyticsParams, "");
            analyticsParams.ColorUtils("TED_transferencia_interna_TEF_bottom_sheet");
            analyticsParams.FlutterError("clique");
            analyticsParamsIsEnabledMessage = analyticsParams.IsEnabledMessage("botao_cancelar");
            int i3 = 88 / 0;
        } else {
            Intrinsics.checkNotNullParameter(analyticsParams, "");
            analyticsParams.ColorUtils("TED_transferencia_interna_TEF_bottom_sheet");
            analyticsParams.FlutterError("clique");
            analyticsParamsIsEnabledMessage = analyticsParams.IsEnabledMessage("botao_cancelar");
        }
        int i4 = IsEnabledMessage + 113;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 4 / 0;
        }
        return analyticsParamsIsEnabledMessage;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        AnalyticsImpl.AnalyticsParams analyticsParams = (AnalyticsImpl.AnalyticsParams) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsImpl.AnalyticsParams analyticsParamsFlutterError = FlutterError(analyticsParams);
        int i4 = IsEnabledMessage + 83;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return analyticsParamsFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.analytics.IStepSelectTransferenceBankAnalytics
    public final void ColorUtilsCompanion() {
        IsEnabledMessage(zzbd.IsEnabledMessageCompanion(), 143190681, zzbd.IsEnabledMessageCompanion(), -143190680, new Object[]{this}, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams IsEnabledMessage(AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsImpl.AnalyticsParams analyticsParamsMessages_gKt = Messages_gKt(analyticsParams);
        int i4 = IsEnabledMessage + 83;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 65 / 0;
        }
        return analyticsParamsMessages_gKt;
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams ColorUtils(AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion(analyticsParams);
        }
        IsEnabledMessageCompanion(analyticsParams);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams ColorUtilsCompanion(AnalyticsImpl.AnalyticsParams analyticsParams) {
        return (AnalyticsImpl.AnalyticsParams) IsEnabledMessage(zzbd.IsEnabledMessageCompanion(), -586791099, zzbd.IsEnabledMessageCompanion(), 586791099, new Object[]{analyticsParams}, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion());
    }
}
