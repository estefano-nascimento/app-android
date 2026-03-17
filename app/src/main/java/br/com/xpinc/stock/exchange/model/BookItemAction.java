package br.com.xpinc.stock.exchange.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010"}, d2 = {"Lbr/com/xpinc/stock/exchange/model/BookItemAction;", "", "", "code", "<init>", "(Ljava/lang/String;II)V", "I", "getCode", "()I", "Companion", "ADD", "MODIFY", "DELETE", "DELETE_THRU", "DELETE_FROM", "OVERLAY", "NONE"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BookItemAction {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ BookItemAction[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;
    private final int code;
    public static final BookItemAction ADD = new BookItemAction("ADD", 0, 0);
    public static final BookItemAction MODIFY = new BookItemAction("MODIFY", 1, 1);
    public static final BookItemAction DELETE = new BookItemAction("DELETE", 2, 2);
    public static final BookItemAction DELETE_THRU = new BookItemAction("DELETE_THRU", 3, 3);
    public static final BookItemAction DELETE_FROM = new BookItemAction("DELETE_FROM", 4, 4);
    public static final BookItemAction OVERLAY = new BookItemAction("OVERLAY", 5, 5);
    public static final BookItemAction NONE = new BookItemAction("NONE", 6, 6);

    private BookItemAction(String str, int i, int i2) {
        this.code = i2;
    }

    static {
        BookItemAction[] bookItemActionArr$values = $values();
        $VALUES = bookItemActionArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(bookItemActionArr$values);
        INSTANCE = new Companion(null);
        int i = ColorUtilsCompanion + 117;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/exchange/model/BookItemAction$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/stock/exchange/model/BookItemAction;", "ColorUtilsCompanion", "(Ljava/lang/Integer;)Lbr/com/xpinc/stock/exchange/model/BookItemAction;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        private Companion() {
        }

        public static BookItemAction ColorUtilsCompanion(Integer p0) {
            BookItemAction bookItemAction;
            int i;
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 65;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            if (p0 != null && p0.intValue() == 0) {
                int i5 = FlutterError + 125;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return BookItemAction.ADD;
                }
                BookItemAction bookItemAction2 = BookItemAction.ADD;
                throw null;
            }
            if (p0 == null || p0.intValue() != 1) {
                if (p0 != null && p0.intValue() == 2) {
                    return BookItemAction.DELETE;
                }
                if (p0 != null) {
                    int i6 = FlutterError + 3;
                    ColorUtilsCompanion = i6 % 128;
                    if (i6 % 2 != 0 ? p0.intValue() == 3 : p0.intValue() == 4) {
                        return BookItemAction.DELETE_THRU;
                    }
                }
                if (p0 != null) {
                    int i7 = FlutterError + 95;
                    ColorUtilsCompanion = i7 % 128;
                    int i8 = i7 % 2;
                    if (p0.intValue() == 4) {
                        bookItemAction = BookItemAction.DELETE_FROM;
                        i = ColorUtilsCompanion + 65;
                    }
                }
                if (p0 != null) {
                    int i9 = FlutterError + 17;
                    ColorUtilsCompanion = i9 % 128;
                    if (i9 % 2 != 0 ? p0.intValue() == 5 : p0.intValue() == 5) {
                        return BookItemAction.OVERLAY;
                    }
                }
                return BookItemAction.NONE;
            }
            int i10 = ColorUtilsCompanion + 61;
            FlutterError = i10 % 128;
            if (i10 % 2 != 0) {
                bookItemAction = BookItemAction.MODIFY;
                int i11 = 78 / 0;
            } else {
                bookItemAction = BookItemAction.MODIFY;
            }
            i = ColorUtilsCompanion + 109;
            FlutterError = i % 128;
            int i12 = i % 2;
            return bookItemAction;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static BookItemAction valueOf(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        BookItemAction bookItemAction = (BookItemAction) Enum.valueOf(BookItemAction.class, str);
        int i4 = IsEnabledMessageCompanion + 123;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return bookItemAction;
    }

    public static BookItemAction[] values() {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return (BookItemAction[]) $VALUES.clone();
        }
        int i3 = 19 / 0;
        return (BookItemAction[]) $VALUES.clone();
    }

    public final int getCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.code;
        if (i3 == 0) {
            int i5 = 79 / 0;
        }
        return i4;
    }

    public static EnumEntries<BookItemAction> getEntries() {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        EnumEntries<BookItemAction> enumEntries = $ENTRIES;
        int i5 = i3 + 61;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return enumEntries;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final /* synthetic */ BookItemAction[] $values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 121;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        BookItemAction[] bookItemActionArr = {ADD, MODIFY, DELETE, DELETE_THRU, DELETE_FROM, OVERLAY, NONE};
        int i5 = i2 + 1;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return bookItemActionArr;
        }
        throw null;
    }
}
