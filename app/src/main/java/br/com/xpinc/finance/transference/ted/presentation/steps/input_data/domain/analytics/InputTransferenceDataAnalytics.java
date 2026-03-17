package br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.analytics;

import br.com.xpinc.finance.transference.ted.presentation.TransferenceUsingAgencyAndAccountActivity;
import br.com.xpinc.mobile.commons.analytics.AnalyticsImpl;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/analytics/InputTransferenceDataAnalytics;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/analytics/IInputTransferenceDataAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "p0", "Lbr/com/xpinc/finance/transference/ted/presentation/TransferenceUsingAgencyAndAccountActivity;", "p1", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;Lbr/com/xpinc/finance/transference/ted/presentation/TransferenceUsingAgencyAndAccountActivity;)V", "", "IsEnabledMessageCompanion", "()V", "ColorUtils", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "FlutterError", "Lbr/com/xpinc/finance/transference/ted/presentation/TransferenceUsingAgencyAndAccountActivity;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InputTransferenceDataAnalytics implements IInputTransferenceDataAnalytics {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private static int Messages_gKt = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IAnalytics IsEnabledMessageCompanion;
    private final TransferenceUsingAgencyAndAccountActivity FlutterError;

    @Inject
    public InputTransferenceDataAnalytics(IAnalytics iAnalytics, TransferenceUsingAgencyAndAccountActivity transferenceUsingAgencyAndAccountActivity) {
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        Intrinsics.checkNotNullParameter(transferenceUsingAgencyAndAccountActivity, "");
        this.IsEnabledMessageCompanion = iAnalytics;
        this.FlutterError = transferenceUsingAgencyAndAccountActivity;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/analytics/InputTransferenceDataAnalytics$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.analytics.IInputTransferenceDataAnalytics
    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessageCompanion.IsEnabledMessage(this.FlutterError, "ContaDigital_Transferir_AgenciaConta_BancoDestino");
        int i4 = IsEnabledMessageCompanion + 59;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.analytics.IInputTransferenceDataAnalytics
    public final void ColorUtils() {
        int i = 2 % 2;
        IAnalytics.DefaultImpls.IsEnabledMessage(this.IsEnabledMessageCompanion, new Function1() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.analytics.InputTransferenceDataAnalytics$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 33;
                ColorUtils = i3 % 128;
                AnalyticsImpl.AnalyticsParams analyticsParams = (AnalyticsImpl.AnalyticsParams) obj;
                if (i3 % 2 == 0) {
                    InputTransferenceDataAnalytics.IsEnabledMessage(analyticsParams);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage = InputTransferenceDataAnalytics.IsEnabledMessage(analyticsParams);
                int i4 = ColorUtils + 117;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 74 / 0;
                }
                return analyticsParamsIsEnabledMessage;
            }
        });
        int i2 = IsEnabledMessageCompanion + 83;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final AnalyticsImpl.AnalyticsParams ColorUtilsCompanion(AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(analyticsParams, "");
            analyticsParams.ColorUtils("ContaDigital_Transferir_AgenciaConta_BancoDestino");
            analyticsParams.FlutterError("clique");
            return analyticsParams.IsEnabledMessage("salvar_contato");
        }
        Intrinsics.checkNotNullParameter(analyticsParams, "");
        analyticsParams.ColorUtils("ContaDigital_Transferir_AgenciaConta_BancoDestino");
        analyticsParams.FlutterError("clique");
        analyticsParams.IsEnabledMessage("salvar_contato");
        throw null;
    }

    static {
        int i = Messages_gKt + 25;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams IsEnabledMessage(AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(analyticsParams);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AnalyticsImpl.AnalyticsParams analyticsParamsColorUtilsCompanion = ColorUtilsCompanion(analyticsParams);
        int i3 = IsEnabledMessageCompanion + 63;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return analyticsParamsColorUtilsCompanion;
    }
}
