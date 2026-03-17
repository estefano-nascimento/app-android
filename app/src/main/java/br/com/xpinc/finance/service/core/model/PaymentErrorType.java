package br.com.xpinc.finance.service.core.model;

import com.google.common.net.HttpHeaders;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0001\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n"}, d2 = {"Lbr/com/xpinc/finance/service/core/model/PaymentErrorType;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "Default", "NonBlocker", "Blocker", HttpHeaders.WARNING, "Unknown", "NoPaymentError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PaymentErrorType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PaymentErrorType[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static final Map<Integer, PaymentErrorType> map;
    public static final PaymentErrorType Default = new PaymentErrorType("Default", 0);
    public static final PaymentErrorType NonBlocker = new PaymentErrorType("NonBlocker", 1);
    public static final PaymentErrorType Blocker = new PaymentErrorType("Blocker", 2);
    public static final PaymentErrorType Warning = new PaymentErrorType(HttpHeaders.WARNING, 3);
    public static final PaymentErrorType Unknown = new PaymentErrorType("Unknown", 4);
    public static final PaymentErrorType NoPaymentError = new PaymentErrorType("NoPaymentError", 5);

    private PaymentErrorType(String str, int i) {
    }

    static {
        int i = 0;
        PaymentErrorType[] paymentErrorTypeArr$values = $values();
        $VALUES = paymentErrorTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(paymentErrorTypeArr$values);
        INSTANCE = new Companion(null);
        PaymentErrorType[] paymentErrorTypeArrValues = values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(paymentErrorTypeArrValues.length), 16));
        int length = paymentErrorTypeArrValues.length;
        int i2 = FlutterError + 75;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 2 % 2;
        }
        while (i < length) {
            int i4 = ColorUtilsCompanion + 63;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            PaymentErrorType paymentErrorType = paymentErrorTypeArrValues[i];
            linkedHashMap.put(Integer.valueOf(paymentErrorType.ordinal()), paymentErrorType);
            i++;
            int i6 = FlutterError + 107;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 4 / 2;
            } else {
                int i8 = 2 % 2;
            }
        }
        map = linkedHashMap;
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bR \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/finance/service/core/model/PaymentErrorType$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/finance/service/core/model/PaymentErrorType;", "ColorUtilsCompanion", "(Ljava/lang/Integer;)Lbr/com/xpinc/finance/service/core/model/PaymentErrorType;", "", "map", "Ljava/util/Map;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        public static PaymentErrorType ColorUtilsCompanion(Integer p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 93;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                PaymentErrorType paymentErrorType = (PaymentErrorType) PaymentErrorType.access$getMap$cp().get(p0);
                int i3 = 89 / 0;
                if (paymentErrorType != null) {
                    return paymentErrorType;
                }
            } else {
                PaymentErrorType paymentErrorType2 = (PaymentErrorType) PaymentErrorType.access$getMap$cp().get(p0);
                if (paymentErrorType2 != null) {
                    return paymentErrorType2;
                }
            }
            int i4 = IsEnabledMessageCompanion + 75;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return PaymentErrorType.Unknown;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static PaymentErrorType valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return (PaymentErrorType) Enum.valueOf(PaymentErrorType.class, str);
        }
        throw null;
    }

    public static PaymentErrorType[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        PaymentErrorType[] paymentErrorTypeArr = (PaymentErrorType[]) $VALUES.clone();
        int i3 = IsEnabledMessage + 101;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            return paymentErrorTypeArr;
        }
        obj.hashCode();
        throw null;
    }

    public static EnumEntries<PaymentErrorType> getEntries() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 23;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        EnumEntries<PaymentErrorType> enumEntries = $ENTRIES;
        int i5 = i2 + 65;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return enumEntries;
    }

    public static final /* synthetic */ Map access$getMap$cp() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 79;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Map<Integer, PaymentErrorType> map2 = map;
        int i5 = i2 + 59;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return map2;
    }

    private static final /* synthetic */ PaymentErrorType[] $values() {
        PaymentErrorType[] paymentErrorTypeArr;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 125;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            paymentErrorTypeArr = new PaymentErrorType[126];
            paymentErrorTypeArr[1] = Default;
            paymentErrorTypeArr[0] = NonBlocker;
            paymentErrorTypeArr[2] = Blocker;
            paymentErrorTypeArr[4] = Warning;
            paymentErrorTypeArr[3] = Unknown;
            paymentErrorTypeArr[4] = NoPaymentError;
        } else {
            paymentErrorTypeArr = new PaymentErrorType[]{Default, NonBlocker, Blocker, Warning, Unknown, NoPaymentError};
        }
        int i4 = i2 + 25;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return paymentErrorTypeArr;
    }
}
