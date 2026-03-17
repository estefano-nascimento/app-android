package br.com.xpinc.finance.navigations.model.payment.vehiculardebits;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/payment/vehiculardebits/VehicleDebitPaymentFlow;", "", "<init>", "(Ljava/lang/String;I)V", "UNKNOWN", "CREDIT_CARD", "DIGITAL_ACCOUNT"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class VehicleDebitPaymentFlow {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ VehicleDebitPaymentFlow[] $VALUES;
    private static int ColorUtils = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;
    public static final VehicleDebitPaymentFlow UNKNOWN = new VehicleDebitPaymentFlow("UNKNOWN", 0);
    public static final VehicleDebitPaymentFlow CREDIT_CARD = new VehicleDebitPaymentFlow("CREDIT_CARD", 1);
    public static final VehicleDebitPaymentFlow DIGITAL_ACCOUNT = new VehicleDebitPaymentFlow("DIGITAL_ACCOUNT", 2);

    private VehicleDebitPaymentFlow(String str, int i) {
    }

    static {
        VehicleDebitPaymentFlow[] vehicleDebitPaymentFlowArr$values = $values();
        $VALUES = vehicleDebitPaymentFlowArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(vehicleDebitPaymentFlowArr$values);
        int i = IsEnabledMessage + 105;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public static VehicleDebitPaymentFlow valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return (VehicleDebitPaymentFlow) Enum.valueOf(VehicleDebitPaymentFlow.class, str);
        }
        int i3 = 87 / 0;
        return (VehicleDebitPaymentFlow) Enum.valueOf(VehicleDebitPaymentFlow.class, str);
    }

    public static VehicleDebitPaymentFlow[] values() {
        VehicleDebitPaymentFlow[] vehicleDebitPaymentFlowArr;
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            vehicleDebitPaymentFlowArr = (VehicleDebitPaymentFlow[]) $VALUES.clone();
            int i3 = 24 / 0;
        } else {
            vehicleDebitPaymentFlowArr = (VehicleDebitPaymentFlow[]) $VALUES.clone();
        }
        int i4 = IsEnabledMessageCompanion + 41;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return vehicleDebitPaymentFlowArr;
    }

    public static EnumEntries<VehicleDebitPaymentFlow> getEntries() {
        EnumEntries<VehicleDebitPaymentFlow> enumEntries;
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            enumEntries = $ENTRIES;
            int i4 = 48 / 0;
        } else {
            enumEntries = $ENTRIES;
        }
        int i5 = i3 + 79;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return enumEntries;
    }

    private static final /* synthetic */ VehicleDebitPaymentFlow[] $values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 5;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        VehicleDebitPaymentFlow[] vehicleDebitPaymentFlowArr = {UNKNOWN, CREDIT_CARD, DIGITAL_ACCOUNT};
        int i5 = i2 + 25;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return vehicleDebitPaymentFlowArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
