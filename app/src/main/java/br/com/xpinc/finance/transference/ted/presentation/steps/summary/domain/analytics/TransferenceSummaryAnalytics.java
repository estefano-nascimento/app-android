package br.com.xpinc.finance.transference.ted.presentation.steps.summary.domain.analytics;

import br.com.xpinc.finance.transference.ted.presentation.TransferenceUsingAgencyAndAccountActivity;
import br.com.xpinc.mobile.commons.analytics.AnalyticsImpl;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/domain/analytics/TransferenceSummaryAnalytics;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/domain/analytics/ITransferenceSummaryAnalytics;", "Lbr/com/xpinc/finance/transference/ted/presentation/TransferenceUsingAgencyAndAccountActivity;", "p0", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "p1", "<init>", "(Lbr/com/xpinc/finance/transference/ted/presentation/TransferenceUsingAgencyAndAccountActivity;Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;)V", "", "FlutterError", "()V", "IsEnabledMessageCompanion", "IsEnabledMessage", "Lbr/com/xpinc/finance/transference/ted/presentation/TransferenceUsingAgencyAndAccountActivity;", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TransferenceSummaryAnalytics implements ITransferenceSummaryAnalytics {
    private static int ColorUtils = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IAnalytics IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final TransferenceUsingAgencyAndAccountActivity ColorUtilsCompanion;

    @Inject
    public TransferenceSummaryAnalytics(TransferenceUsingAgencyAndAccountActivity transferenceUsingAgencyAndAccountActivity, IAnalytics iAnalytics) {
        Intrinsics.checkNotNullParameter(transferenceUsingAgencyAndAccountActivity, "");
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        this.ColorUtilsCompanion = transferenceUsingAgencyAndAccountActivity;
        this.IsEnabledMessageCompanion = iAnalytics;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/domain/analytics/TransferenceSummaryAnalytics$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.steps.summary.domain.analytics.ITransferenceSummaryAnalytics
    public final void FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessageCompanion.IsEnabledMessage(this.ColorUtilsCompanion, "ContaDigital_transferir_agencia_conta_resumo");
        int i4 = IsEnabledMessageCompanion + 89;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.steps.summary.domain.analytics.ITransferenceSummaryAnalytics
    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        IAnalytics.DefaultImpls.IsEnabledMessage(this.IsEnabledMessageCompanion, new Function1() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.summary.domain.analytics.TransferenceSummaryAnalytics$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 97;
                IsEnabledMessageCompanion = i3 % 128;
                Object obj2 = null;
                AnalyticsImpl.AnalyticsParams analyticsParams = (AnalyticsImpl.AnalyticsParams) obj;
                if (i3 % 2 != 0) {
                    TransferenceSummaryAnalytics.IsEnabledMessageCompanion(analyticsParams);
                    throw null;
                }
                AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessageCompanion = TransferenceSummaryAnalytics.IsEnabledMessageCompanion(analyticsParams);
                int i4 = IsEnabledMessageCompanion + 35;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return analyticsParamsIsEnabledMessageCompanion;
                }
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = IsEnabledMessageCompanion + 83;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 88 / 0;
        }
    }

    private static final AnalyticsImpl.AnalyticsParams ColorUtils(AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(analyticsParams, "");
            analyticsParams.ColorUtils("ContaDigital_transferir_agencia_conta_resumo");
            analyticsParams.FlutterError("clique");
            return analyticsParams.IsEnabledMessage("botao_continuar");
        }
        Intrinsics.checkNotNullParameter(analyticsParams, "");
        analyticsParams.ColorUtils("ContaDigital_transferir_agencia_conta_resumo");
        analyticsParams.FlutterError("clique");
        analyticsParams.IsEnabledMessage("botao_continuar");
        throw null;
    }

    static {
        int i = ToggleMessageCompanion + 123;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            int i2 = 65 / 0;
        }
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams IsEnabledMessageCompanion(AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsImpl.AnalyticsParams analyticsParamsColorUtils = ColorUtils(analyticsParams);
        int i4 = IsEnabledMessageCompanion + 39;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return analyticsParamsColorUtils;
    }
}
