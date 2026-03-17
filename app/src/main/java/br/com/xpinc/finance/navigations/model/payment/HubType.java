package br.com.xpinc.finance.navigations.model.payment;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/payment/HubType;", "", "<init>", "(Ljava/lang/String;I)V", "PaymentsHub"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HubType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ HubType[] $VALUES;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    public static final HubType PaymentsHub = new HubType("PaymentsHub", 0);

    private HubType(String str, int i) {
    }

    static {
        HubType[] hubTypeArr$values = $values();
        $VALUES = hubTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(hubTypeArr$values);
        int i = IsEnabledMessageCompanion + 115;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }

    public static HubType valueOf(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 63;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        HubType hubType = (HubType) Enum.valueOf(HubType.class, str);
        int i4 = ColorUtilsCompanion + 113;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return hubType;
        }
        throw null;
    }

    public static HubType[] values() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        HubType[] hubTypeArr = (HubType[]) $VALUES.clone();
        int i4 = ColorUtilsCompanion + 35;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return hubTypeArr;
    }

    public static EnumEntries<HubType> getEntries() {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return $ENTRIES;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final /* synthetic */ HubType[] $values() {
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return new HubType[]{PaymentsHub};
        }
        HubType[] hubTypeArr = new HubType[1];
        hubTypeArr[1] = PaymentsHub;
        return hubTypeArr;
    }
}
