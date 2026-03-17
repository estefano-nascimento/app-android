package br.com.xpinc.stock.exchange.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\f"}, d2 = {"Lbr/com/xpinc/stock/exchange/model/BookType;", "", "", "code", "<init>", "(Ljava/lang/String;II)V", "I", "getCode", "()I", "Companion", "UNKNOW", "BID_BUY", "ASK_SELL"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BookType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ BookType[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;
    private final int code;
    public static final BookType UNKNOW = new BookType("UNKNOW", 0, 0);
    public static final BookType BID_BUY = new BookType("BID_BUY", 1, 1);
    public static final BookType ASK_SELL = new BookType("ASK_SELL", 2, 2);

    private BookType(String str, int i, int i2) {
        this.code = i2;
    }

    static {
        BookType[] bookTypeArr$values = $values();
        $VALUES = bookTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(bookTypeArr$values);
        INSTANCE = new Companion(null);
        int i = ColorUtils + 97;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/exchange/model/BookType$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/stock/exchange/model/BookType;", "FlutterError", "(Ljava/lang/Integer;)Lbr/com/xpinc/stock/exchange/model/BookType;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        private Companion() {
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x002a  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
        @kotlin.jvm.JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static br.com.xpinc.stock.exchange.model.BookType FlutterError(java.lang.Integer r3) {
            /*
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.stock.exchange.model.BookType.Companion.FlutterError
                int r1 = r1 + 81
                int r2 = r1 % 128
                br.com.xpinc.stock.exchange.model.BookType.Companion.ColorUtilsCompanion = r2
                int r1 = r1 % r0
                if (r1 != 0) goto L15
                r1 = 57
                int r1 = r1 / 0
                if (r3 == 0) goto L2a
                goto L17
            L15:
                if (r3 == 0) goto L2a
            L17:
                int r1 = r3.intValue()
                r2 = 1
                if (r1 != r2) goto L2a
                br.com.xpinc.stock.exchange.model.BookType r3 = br.com.xpinc.stock.exchange.model.BookType.BID_BUY
                int r1 = br.com.xpinc.stock.exchange.model.BookType.Companion.ColorUtilsCompanion
                int r1 = r1 + 79
            L24:
                int r2 = r1 % 128
                br.com.xpinc.stock.exchange.model.BookType.Companion.FlutterError = r2
                int r1 = r1 % r0
                goto L4e
            L2a:
                if (r3 == 0) goto L4c
                int r1 = br.com.xpinc.stock.exchange.model.BookType.Companion.FlutterError
                int r1 = r1 + 45
                int r2 = r1 % 128
                br.com.xpinc.stock.exchange.model.BookType.Companion.ColorUtilsCompanion = r2
                int r1 = r1 % r0
                if (r1 != 0) goto L3f
                int r3 = r3.intValue()
                r1 = 4
                if (r3 != r1) goto L4c
                goto L45
            L3f:
                int r3 = r3.intValue()
                if (r3 != r0) goto L4c
            L45:
                br.com.xpinc.stock.exchange.model.BookType r3 = br.com.xpinc.stock.exchange.model.BookType.ASK_SELL
                int r1 = br.com.xpinc.stock.exchange.model.BookType.Companion.ColorUtilsCompanion
                int r1 = r1 + 93
                goto L24
            L4c:
                br.com.xpinc.stock.exchange.model.BookType r3 = br.com.xpinc.stock.exchange.model.BookType.UNKNOW
            L4e:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.exchange.model.BookType.Companion.FlutterError(java.lang.Integer):br.com.xpinc.stock.exchange.model.BookType");
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static BookType valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return (BookType) Enum.valueOf(BookType.class, str);
        }
        throw null;
    }

    public static BookType[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return (BookType[]) $VALUES.clone();
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 109;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.code;
        int i6 = i2 + 119;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 74 / 0;
        }
        return i5;
    }

    @JvmStatic
    public static final BookType getValue(Integer num) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return Companion.FlutterError(num);
        }
        Companion.FlutterError(num);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static EnumEntries<BookType> getEntries() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        EnumEntries<BookType> enumEntries = $ENTRIES;
        int i5 = i3 + 49;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return enumEntries;
    }

    private static final /* synthetic */ BookType[] $values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 93;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        BookType[] bookTypeArr = {UNKNOW, BID_BUY, ASK_SELL};
        int i5 = i2 + 61;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return bookTypeArr;
    }
}
