package br.com.xpinc.finance.navigations.deeplinks.faq;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001:\u0001\u0002"}, d2 = {"Lbr/com/xpinc/finance/navigations/deeplinks/faq/PaymentLimitsDeeplink;", "", "PaymentLimitsFaqArticlesID"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PaymentLimitsDeeplink {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\b\b\u0082\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\b\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007j\u0002\b\nj\u0002\b\b"}, d2 = {"Lbr/com/xpinc/finance/navigations/deeplinks/faq/PaymentLimitsDeeplink$PaymentLimitsFaqArticlesID;", "", "", "p0", "<init>", "(Ljava/lang/String;II)V", "IsEnabledMessage", "I", "FlutterError", "Companion", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class PaymentLimitsFaqArticlesID {
        private static final /* synthetic */ EnumEntries ColorUtils;
        private static final /* synthetic */ PaymentLimitsFaqArticlesID[] ColorUtilsCompanion;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE;
        private static int Messages_gKt = 1;
        private static int ToggleMessage = 0;
        private static int ToggleMessageCompanion = 1;
        private static int WakelockPlusApiCompanion;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final int FlutterError;
        public static final PaymentLimitsFaqArticlesID IsEnabledMessageCompanion = new PaymentLimitsFaqArticlesID("RICO", 0, 3144);
        public static final PaymentLimitsFaqArticlesID FlutterError = new PaymentLimitsFaqArticlesID("XP", 1, 3143);

        private PaymentLimitsFaqArticlesID(String str, int i, int i2) {
            this.FlutterError = i2;
        }

        static {
            PaymentLimitsFaqArticlesID[] paymentLimitsFaqArticlesIDArrColorUtilsCompanion = ColorUtilsCompanion();
            ColorUtilsCompanion = paymentLimitsFaqArticlesIDArrColorUtilsCompanion;
            ColorUtils = EnumEntriesKt.enumEntries(paymentLimitsFaqArticlesIDArrColorUtilsCompanion);
            INSTANCE = new Companion(null);
            int i = Messages_gKt + 77;
            ToggleMessage = i % 128;
            int i2 = i % 2;
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/navigations/deeplinks/faq/PaymentLimitsDeeplink$PaymentLimitsFaqArticlesID$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public static PaymentLimitsFaqArticlesID valueOf(String str) {
            int i = 2 % 2;
            int i2 = ToggleMessageCompanion + 69;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            PaymentLimitsFaqArticlesID paymentLimitsFaqArticlesID = (PaymentLimitsFaqArticlesID) Enum.valueOf(PaymentLimitsFaqArticlesID.class, str);
            int i4 = ToggleMessageCompanion + 117;
            WakelockPlusApiCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return paymentLimitsFaqArticlesID;
            }
            throw null;
        }

        public static PaymentLimitsFaqArticlesID[] values() {
            int i = 2 % 2;
            int i2 = ToggleMessageCompanion + 83;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            PaymentLimitsFaqArticlesID[] paymentLimitsFaqArticlesIDArr = (PaymentLimitsFaqArticlesID[]) ColorUtilsCompanion.clone();
            int i4 = ToggleMessageCompanion + 125;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            return paymentLimitsFaqArticlesIDArr;
        }

        private static final /* synthetic */ PaymentLimitsFaqArticlesID[] ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = ToggleMessageCompanion + 123;
            int i3 = i2 % 128;
            WakelockPlusApiCompanion = i3;
            int i4 = i2 % 2;
            PaymentLimitsFaqArticlesID[] paymentLimitsFaqArticlesIDArr = {IsEnabledMessageCompanion, FlutterError};
            int i5 = i3 + 31;
            ToggleMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return paymentLimitsFaqArticlesIDArr;
            }
            throw null;
        }
    }
}
