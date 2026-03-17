package br.com.xpinc.stock.exchange.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\f"}, d2 = {"Lbr/com/xpinc/stock/exchange/model/BookItemType;", "", "", "code", "<init>", "(Ljava/lang/String;II)V", "I", "getCode", "()I", "Companion", "BID_BUY", "ASK_SELL", "UNKNOWN"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BookItemType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ BookItemType[] $VALUES;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;
    private final int code;
    public static final BookItemType BID_BUY = new BookItemType("BID_BUY", 0, 0);
    public static final BookItemType ASK_SELL = new BookItemType("ASK_SELL", 1, 1);
    public static final BookItemType UNKNOWN = new BookItemType("UNKNOWN", 2, 2);

    private BookItemType(String str, int i, int i2) {
        this.code = i2;
    }

    static {
        BookItemType[] bookItemTypeArr$values = $values();
        $VALUES = bookItemTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(bookItemTypeArr$values);
        INSTANCE = new Companion(null);
        int i = FlutterError + 97;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/exchange/model/BookItemType$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static BookItemType valueOf(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 49;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        BookItemType bookItemType = (BookItemType) Enum.valueOf(BookItemType.class, str);
        int i4 = ColorUtilsCompanion + 31;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return bookItemType;
        }
        throw null;
    }

    public static BookItemType[] values() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 47;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return (BookItemType[]) $VALUES.clone();
        }
        int i3 = 69 / 0;
        return (BookItemType[]) $VALUES.clone();
    }

    public final int getCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 63;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.code;
        int i6 = i2 + 9;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public static EnumEntries<BookItemType> getEntries() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        EnumEntries<BookItemType> enumEntries = $ENTRIES;
        int i5 = i3 + 117;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return enumEntries;
    }

    private static final /* synthetic */ BookItemType[] $values() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        BookItemType[] bookItemTypeArr = {BID_BUY, ASK_SELL, UNKNOWN};
        int i5 = i3 + 29;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return bookItemTypeArr;
    }
}
