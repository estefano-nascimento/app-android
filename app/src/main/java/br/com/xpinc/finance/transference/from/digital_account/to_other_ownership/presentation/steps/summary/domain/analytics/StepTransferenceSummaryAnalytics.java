package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.domain.analytics;

import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceActivity;
import br.com.xpinc.mobile.commons.analytics.AnalyticsImpl;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000e"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/summary/domain/analytics/StepTransferenceSummaryAnalytics;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/summary/domain/analytics/IStepTransferenceSummaryAnalytics;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/ToOtherOwnershipTransferenceActivity;", "p0", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "p1", "<init>", "(Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/ToOtherOwnershipTransferenceActivity;Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;)V", "", "IsEnabledMessageCompanion", "()V", "IsEnabledMessage", "ColorUtils", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/ToOtherOwnershipTransferenceActivity;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "FlutterError", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StepTransferenceSummaryAnalytics implements IStepTransferenceSummaryAnalytics {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion = 0;
    private static int Messages_gKt = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final ToOtherOwnershipTransferenceActivity IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final IAnalytics FlutterError;

    @Inject
    public StepTransferenceSummaryAnalytics(ToOtherOwnershipTransferenceActivity toOtherOwnershipTransferenceActivity, IAnalytics iAnalytics) {
        Intrinsics.checkNotNullParameter(toOtherOwnershipTransferenceActivity, "");
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        this.IsEnabledMessage = toOtherOwnershipTransferenceActivity;
        this.FlutterError = iAnalytics;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/summary/domain/analytics/StepTransferenceSummaryAnalytics$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.domain.analytics.IStepTransferenceSummaryAnalytics
    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.FlutterError.IsEnabledMessage(this.IsEnabledMessage, "ContaDigital_transferir_outra_conta_xp_resumo");
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.FlutterError.IsEnabledMessage(this.IsEnabledMessage, "ContaDigital_transferir_outra_conta_xp_resumo");
        int i3 = FlutterError + 71;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.domain.analytics.IStepTransferenceSummaryAnalytics
    public final void IsEnabledMessage() {
        int i = 2 % 2;
        IAnalytics.DefaultImpls.IsEnabledMessage(this.FlutterError, new Function1() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.domain.analytics.StepTransferenceSummaryAnalytics$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 13;
                IsEnabledMessageCompanion = i3 % 128;
                AnalyticsImpl.AnalyticsParams analyticsParams = (AnalyticsImpl.AnalyticsParams) obj;
                if (i3 % 2 != 0) {
                    return StepTransferenceSummaryAnalytics.ColorUtilsCompanion(analyticsParams);
                }
                StepTransferenceSummaryAnalytics.ColorUtilsCompanion(analyticsParams);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = IsEnabledMessageCompanion + 43;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 66 / 0;
        }
    }

    private static final AnalyticsImpl.AnalyticsParams IsEnabledMessage(AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(analyticsParams, "");
        analyticsParams.ColorUtils("ContaDigital_transferir_outra_conta_xp_resumo");
        analyticsParams.FlutterError("clique");
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage = analyticsParams.IsEnabledMessage("botao_continuar_para_autenticacao");
        int i4 = FlutterError + 37;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return analyticsParamsIsEnabledMessage;
    }

    static {
        int i = Messages_gKt + 77;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams ColorUtilsCompanion(AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage = IsEnabledMessage(analyticsParams);
        if (i3 != 0) {
            int i4 = 40 / 0;
        }
        return analyticsParamsIsEnabledMessage;
    }
}
