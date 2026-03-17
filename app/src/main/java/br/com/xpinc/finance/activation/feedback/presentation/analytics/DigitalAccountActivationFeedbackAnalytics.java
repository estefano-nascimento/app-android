package br.com.xpinc.finance.activation.feedback.presentation.analytics;

import br.com.xpinc.finance.activation.feedback.presentation.DigitalAccountActivationFeedbackActivity;
import br.com.xpinc.mobile.commons.analytics.AnalyticsImpl;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0010"}, d2 = {"Lbr/com/xpinc/finance/activation/feedback/presentation/analytics/DigitalAccountActivationFeedbackAnalytics;", "Lbr/com/xpinc/finance/activation/feedback/presentation/analytics/IDigitalAccountActivationFeedbackAnalytics;", "Lbr/com/xpinc/finance/activation/feedback/presentation/DigitalAccountActivationFeedbackActivity;", "p0", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "p1", "<init>", "(Lbr/com/xpinc/finance/activation/feedback/presentation/DigitalAccountActivationFeedbackActivity;Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;)V", "", "", "FlutterError", "(Z)V", "IsEnabledMessage", "ColorUtilsCompanion", "Lbr/com/xpinc/finance/activation/feedback/presentation/DigitalAccountActivationFeedbackActivity;", "ColorUtils", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "IsEnabledMessageCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DigitalAccountActivationFeedbackAnalytics implements IDigitalAccountActivationFeedbackAnalytics {
    private static int ColorUtils = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessage = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final DigitalAccountActivationFeedbackActivity ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final IAnalytics IsEnabledMessageCompanion;

    @Inject
    public DigitalAccountActivationFeedbackAnalytics(DigitalAccountActivationFeedbackActivity digitalAccountActivationFeedbackActivity, IAnalytics iAnalytics) {
        Intrinsics.checkNotNullParameter(digitalAccountActivationFeedbackActivity, "");
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        this.ColorUtils = digitalAccountActivationFeedbackActivity;
        this.IsEnabledMessageCompanion = iAnalytics;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/activation/feedback/presentation/analytics/DigitalAccountActivationFeedbackAnalytics$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.finance.activation.feedback.presentation.analytics.IDigitalAccountActivationFeedbackAnalytics
    public final void FlutterError(final boolean p0) {
        int i = 2 % 2;
        IAnalytics.DefaultImpls.IsEnabledMessage(this.IsEnabledMessageCompanion, new Function1() { // from class: br.com.xpinc.finance.activation.feedback.presentation.analytics.DigitalAccountActivationFeedbackAnalytics$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 83;
                ColorUtilsCompanion = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    DigitalAccountActivationFeedbackAnalytics.ColorUtilsCompanion(p0, (AnalyticsImpl.AnalyticsParams) obj);
                    throw null;
                }
                AnalyticsImpl.AnalyticsParams analyticsParamsColorUtilsCompanion = DigitalAccountActivationFeedbackAnalytics.ColorUtilsCompanion(p0, (AnalyticsImpl.AnalyticsParams) obj);
                int i4 = ColorUtilsCompanion + 85;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return analyticsParamsColorUtilsCompanion;
                }
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = IsEnabledMessage + 25;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final br.com.xpinc.mobile.commons.analytics.AnalyticsImpl.AnalyticsParams FlutterError(boolean r3, br.com.xpinc.mobile.commons.analytics.AnalyticsImpl.AnalyticsParams r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.activation.feedback.presentation.analytics.DigitalAccountActivationFeedbackAnalytics.ColorUtils
            int r1 = r1 + 59
            int r2 = r1 % 128
            br.com.xpinc.finance.activation.feedback.presentation.analytics.DigitalAccountActivationFeedbackAnalytics.IsEnabledMessage = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 == 0) goto L1a
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            r1 = 11
            int r1 = r1 / 0
            if (r3 == 0) goto L22
            goto L1f
        L1a:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            if (r3 == 0) goto L22
        L1f:
            java.lang.String r3 = "ContaDigital_ativacao_solicitada"
            goto L2d
        L22:
            java.lang.String r3 = "ContaDigital_ativacao_falha"
            int r1 = br.com.xpinc.finance.activation.feedback.presentation.analytics.DigitalAccountActivationFeedbackAnalytics.IsEnabledMessage
            int r1 = r1 + 39
            int r2 = r1 % 128
            br.com.xpinc.finance.activation.feedback.presentation.analytics.DigitalAccountActivationFeedbackAnalytics.ColorUtils = r2
            int r1 = r1 % r0
        L2d:
            r4.ColorUtils(r3)
            java.lang.String r3 = "clique"
            r4.FlutterError(r3)
            java.lang.String r3 = "botao_ir_conta"
            br.com.xpinc.mobile.commons.analytics.AnalyticsImpl$AnalyticsParams r3 = r4.IsEnabledMessage(r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.activation.feedback.presentation.analytics.DigitalAccountActivationFeedbackAnalytics.FlutterError(boolean, br.com.xpinc.mobile.commons.analytics.AnalyticsImpl$AnalyticsParams):br.com.xpinc.mobile.commons.analytics.AnalyticsImpl$AnalyticsParams");
    }

    @Override // br.com.xpinc.finance.activation.feedback.presentation.analytics.IDigitalAccountActivationFeedbackAnalytics
    public final void IsEnabledMessage(boolean p0) {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 41;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        IAnalytics iAnalytics = this.IsEnabledMessageCompanion;
        DigitalAccountActivationFeedbackActivity digitalAccountActivationFeedbackActivity = this.ColorUtils;
        if (p0) {
            int i5 = i2 + 63;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                throw null;
            }
            str = "ContaDigital_ativacao_solicitada";
        } else {
            str = "ContaDigital_ativacao_falha";
        }
        iAnalytics.IsEnabledMessage(digitalAccountActivationFeedbackActivity, str);
    }

    static {
        int i = IsEnabledMessageCompanion + 15;
        ToggleMessage = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams ColorUtilsCompanion(boolean z, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(z, analyticsParams);
            throw null;
        }
        AnalyticsImpl.AnalyticsParams analyticsParamsFlutterError = FlutterError(z, analyticsParams);
        int i3 = IsEnabledMessage + 81;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 47 / 0;
        }
        return analyticsParamsFlutterError;
    }
}
