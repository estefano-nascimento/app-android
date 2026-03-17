package br.com.xpinc.finance.navigations.model.payment;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/payment/PaymentFlowType;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "UNDEFINED", "INVESTMENT_ACCOUNT", "DIGITAL_ACCOUNT", "CREDIT_CARD"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PaymentFlowType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PaymentFlowType[] $VALUES;
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    public static final PaymentFlowType UNDEFINED = new PaymentFlowType("UNDEFINED", 0);
    public static final PaymentFlowType INVESTMENT_ACCOUNT = new PaymentFlowType("INVESTMENT_ACCOUNT", 1);
    public static final PaymentFlowType DIGITAL_ACCOUNT = new PaymentFlowType("DIGITAL_ACCOUNT", 2);
    public static final PaymentFlowType CREDIT_CARD = new PaymentFlowType("CREDIT_CARD", 3);

    private PaymentFlowType(String str, int i) {
    }

    static {
        PaymentFlowType[] paymentFlowTypeArr$values = $values();
        $VALUES = paymentFlowTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(paymentFlowTypeArr$values);
        INSTANCE = new Companion(null);
        int i = ColorUtils + 105;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            int i2 = 52 / 0;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/payment/PaymentFlowType$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static PaymentFlowType valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        PaymentFlowType paymentFlowType = (PaymentFlowType) Enum.valueOf(PaymentFlowType.class, str);
        int i4 = IsEnabledMessageCompanion + 91;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return paymentFlowType;
    }

    public static PaymentFlowType[] values() {
        PaymentFlowType[] paymentFlowTypeArr;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            paymentFlowTypeArr = (PaymentFlowType[]) $VALUES.clone();
            int i3 = 82 / 0;
        } else {
            paymentFlowTypeArr = (PaymentFlowType[]) $VALUES.clone();
        }
        int i4 = ColorUtilsCompanion + 101;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return paymentFlowTypeArr;
        }
        throw null;
    }

    public static EnumEntries<PaymentFlowType> getEntries() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 79;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        EnumEntries<PaymentFlowType> enumEntries = $ENTRIES;
        int i5 = i2 + 33;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 61 / 0;
        }
        return enumEntries;
    }

    private static final /* synthetic */ PaymentFlowType[] $values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 103;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        PaymentFlowType[] paymentFlowTypeArr = {UNDEFINED, INVESTMENT_ACCOUNT, DIGITAL_ACCOUNT, CREDIT_CARD};
        int i5 = i2 + 125;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return paymentFlowTypeArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
