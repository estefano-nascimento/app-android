package br.com.xpinc.stock.exchange.domain.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\f"}, d2 = {"Lbr/com/xpinc/stock/exchange/domain/model/Exchange;", "", "", "code", "<init>", "(Ljava/lang/String;II)V", "I", "getCode", "()I", "Companion", "UNKNOW", "XPBSP", "XPBMF"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Exchange extends Enum<Exchange> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Exchange[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final int code;
    public static final Exchange UNKNOW = new Exchange("UNKNOW", 0, 0);
    public static final Exchange XPBSP = new Exchange("XPBSP", 1, 1);
    public static final Exchange XPBMF = new Exchange("XPBMF", 2, 2);

    private Exchange(String str, int i, int i2) {
        super(str, i);
        this.code = i2;
    }

    static {
        Exchange[] exchangeArr$values = $values();
        $VALUES = exchangeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(exchangeArr$values);
        INSTANCE = new Companion(null);
        int i = ColorUtilsCompanion + 19;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            int i2 = 57 / 0;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/exchange/domain/model/Exchange$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/stock/exchange/domain/model/Exchange;", "IsEnabledMessageCompanion", "(I)Lbr/com/xpinc/stock/exchange/domain/model/Exchange;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        @JvmStatic
        public static Exchange IsEnabledMessageCompanion(int p0) {
            int i = 2 % 2;
            if (p0 == 1) {
                return Exchange.XPBSP;
            }
            if (p0 != 2) {
                int i2 = ColorUtils + 49;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    int i3 = 5 % 3;
                }
                return null;
            }
            Exchange exchange = Exchange.XPBMF;
            int i4 = IsEnabledMessageCompanion + 41;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return exchange;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static Exchange valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Exchange exchange = (Exchange) Enum.valueOf(Exchange.class, str);
        int i4 = FlutterError + 19;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return exchange;
    }

    public static Exchange[] values() {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        Exchange[] exchangeArr = (Exchange[]) $VALUES.clone();
        int i3 = FlutterError + 107;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return exchangeArr;
        }
        obj.hashCode();
        throw null;
    }

    public final int getCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.code;
        }
        throw null;
    }

    @JvmStatic
    public static final Exchange getValue(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 9;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Exchange exchangeIsEnabledMessageCompanion = Companion.IsEnabledMessageCompanion(i);
        if (i4 != 0) {
            int i5 = 78 / 0;
        }
        int i6 = FlutterError + 17;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return exchangeIsEnabledMessageCompanion;
    }

    public static EnumEntries<Exchange> getEntries() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        EnumEntries<Exchange> enumEntries = $ENTRIES;
        int i5 = i3 + 81;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return enumEntries;
    }

    private static final /* synthetic */ Exchange[] $values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return new Exchange[]{UNKNOW, XPBSP, XPBMF};
        }
        Exchange[] exchangeArr = new Exchange[5];
        exchangeArr[1] = UNKNOW;
        exchangeArr[0] = XPBSP;
        exchangeArr[4] = XPBMF;
        return exchangeArr;
    }
}
