package br.com.xpinc.finance.navigations.deeplinks.receipts.model;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\nj\u0002\b\u000b"}, d2 = {"Lbr/com/xpinc/finance/navigations/deeplinks/receipts/model/ReceiptOrigin;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "Companion", "FROM_INVESTMENT_ACCOUNT", "FROM_DIGITAL_ACCOUNT"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ReceiptOrigin extends Enum<ReceiptOrigin> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ReceiptOrigin[] $VALUES;
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private static final Map<String, ReceiptOrigin> map;
    private final String value;
    public static final ReceiptOrigin FROM_INVESTMENT_ACCOUNT = new ReceiptOrigin("FROM_INVESTMENT_ACCOUNT", 0, "102");
    public static final ReceiptOrigin FROM_DIGITAL_ACCOUNT = new ReceiptOrigin("FROM_DIGITAL_ACCOUNT", 1, "348");

    private ReceiptOrigin(String str, int i, String str2) {
        super(str, i);
        this.value = str2;
    }

    static {
        int i = 0;
        ReceiptOrigin[] receiptOriginArr$values = $values();
        $VALUES = receiptOriginArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(receiptOriginArr$values);
        INSTANCE = new Companion(null);
        ReceiptOrigin[] receiptOriginArrValues = values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(receiptOriginArrValues.length), 16));
        int length = receiptOriginArrValues.length;
        while (i < length) {
            int i2 = IsEnabledMessageCompanion + 87;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                ReceiptOrigin receiptOrigin = receiptOriginArrValues[i];
                linkedHashMap.put(receiptOrigin.value, receiptOrigin);
                i++;
            } else {
                ReceiptOrigin receiptOrigin2 = receiptOriginArrValues[i];
                linkedHashMap.put(receiptOrigin2.value, receiptOrigin2);
                i += 9;
            }
            int i3 = 2 % 2;
        }
        map = linkedHashMap;
        int i4 = ColorUtilsCompanion + 79;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/navigations/deeplinks/receipts/model/ReceiptOrigin$Companion;", "", "<init>", "()V", "", "", "Lbr/com/xpinc/finance/navigations/deeplinks/receipts/model/ReceiptOrigin;", "map", "Ljava/util/Map;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static ReceiptOrigin valueOf(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ReceiptOrigin receiptOrigin = (ReceiptOrigin) Enum.valueOf(ReceiptOrigin.class, str);
        int i4 = FlutterError + 87;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return receiptOrigin;
    }

    public static ReceiptOrigin[] values() {
        int i = 2 % 2;
        int i2 = FlutterError + 73;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ReceiptOrigin[] receiptOriginArr = (ReceiptOrigin[]) $VALUES.clone();
        int i4 = FlutterError + 21;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return receiptOriginArr;
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 39;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.value;
        int i5 = i2 + 95;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static EnumEntries<ReceiptOrigin> getEntries() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 121;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        EnumEntries<ReceiptOrigin> enumEntries = $ENTRIES;
        int i5 = i2 + 73;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return enumEntries;
    }

    public static final /* synthetic */ Map access$getMap$cp() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 99;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Map<String, ReceiptOrigin> map2 = map;
        int i5 = i2 + 81;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return map2;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final /* synthetic */ ReceiptOrigin[] $values() {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return new ReceiptOrigin[]{FROM_INVESTMENT_ACCOUNT, FROM_DIGITAL_ACCOUNT};
        }
        ReceiptOrigin[] receiptOriginArr = new ReceiptOrigin[5];
        receiptOriginArr[0] = FROM_INVESTMENT_ACCOUNT;
        receiptOriginArr[0] = FROM_DIGITAL_ACCOUNT;
        return receiptOriginArr;
    }
}
