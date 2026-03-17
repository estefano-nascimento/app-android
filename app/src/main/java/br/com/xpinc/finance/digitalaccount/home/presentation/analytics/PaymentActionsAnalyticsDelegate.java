package br.com.xpinc.finance.digitalaccount.home.presentation.analytics;

import br.com.xpinc.finance.financecomponents.analytics.BaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\bf\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0004H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H&¢\u0006\u0004\b\n\u0010\tR\u0014\u0010\r\u001a\u00020\u00028WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/analytics/PaymentActionsAnalyticsDelegate;", "Lbr/com/xpinc/finance/financecomponents/analytics/BaseAnalytics;", "", "p0", "", "ColorUtils", "(Ljava/lang/String;)V", "IsEnabledMessageCompanion", "WakelockPlusApiCompanioncodec2", "()V", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCodec", "()Ljava/lang/String;", "FlutterError", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface PaymentActionsAnalyticsDelegate extends BaseAnalytics {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.IsEnabledMessage;

    void ColorUtils(String p0);

    void IsEnabledMessageCompanion(String p0);

    @Override // br.com.xpinc.finance.financecomponents.analytics.BaseAnalytics
    String WakelockPlusApiCodec();

    void WakelockPlusApiCompanionExternalSyntheticLambda0();

    void WakelockPlusApiCompanioncodec2();

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        public static void IsEnabledMessage(PaymentActionsAnalyticsDelegate paymentActionsAnalyticsDelegate, String str, String str2, String str3, String str4) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 93;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(str, "");
                Intrinsics.checkNotNullParameter(str2, "");
                Intrinsics.checkNotNullParameter(str3, "");
                Intrinsics.checkNotNullParameter(str4, "");
                BaseAnalytics.DefaultImpls.FlutterError(paymentActionsAnalyticsDelegate, str, str2, str3, str4);
                return;
            }
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(str3, "");
            Intrinsics.checkNotNullParameter(str4, "");
            BaseAnalytics.DefaultImpls.FlutterError(paymentActionsAnalyticsDelegate, str, str2, str3, str4);
            int i3 = 88 / 0;
        }

        public static void IsEnabledMessageCompanion(PaymentActionsAnalyticsDelegate paymentActionsAnalyticsDelegate, String str, String str2) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 95;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(str, "");
                Intrinsics.checkNotNullParameter(str2, "");
                BaseAnalytics.DefaultImpls.ColorUtils(paymentActionsAnalyticsDelegate, str, str2);
            } else {
                Intrinsics.checkNotNullParameter(str, "");
                Intrinsics.checkNotNullParameter(str2, "");
                BaseAnalytics.DefaultImpls.ColorUtils(paymentActionsAnalyticsDelegate, str, str2);
                int i3 = 33 / 0;
            }
        }

        public static String ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 31;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int i4 = i2 + 21;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 25 / 0;
            }
            return "pagamento de boleto";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/analytics/PaymentActionsAnalyticsDelegate$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 1;
        static final /* synthetic */ Companion IsEnabledMessage = new Companion();
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        static {
            int i = IsEnabledMessageCompanion + 83;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }
}
