package rico.com.br.library.bull.socketsdk.data.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\f"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/BookType;", "", "", "code", "<init>", "(Ljava/lang/String;II)V", "I", "getCode", "()I", "Companion", "UNKNOW", "BID_BUY", "ASK_SELL"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BookType extends Enum<BookType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ BookType[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final int code;
    public static final BookType UNKNOW = new BookType("UNKNOW", 0, 0);
    public static final BookType BID_BUY = new BookType("BID_BUY", 1, 1);
    public static final BookType ASK_SELL = new BookType("ASK_SELL", 2, 2);

    private BookType(String str, int i, int i2) {
        super(str, i);
        this.code = i2;
    }

    static {
        BookType[] bookTypeArr$values = $values();
        $VALUES = bookTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(bookTypeArr$values);
        INSTANCE = new Companion(null);
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/BookType$Companion;", "", "<init>", "()V", "", "value", "Lrico/com/br/library/bull/socketsdk/data/model/BookType;", "getValue", "(I)Lrico/com/br/library/bull/socketsdk/data/model/BookType;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @JvmStatic
        public final BookType getValue(int value) {
            if (value == 1) {
                return BookType.BID_BUY;
            }
            if (value == 2) {
                return BookType.ASK_SELL;
            }
            return BookType.UNKNOW;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static BookType valueOf(String str) {
        return (BookType) Enum.valueOf(BookType.class, str);
    }

    public static BookType[] values() {
        return (BookType[]) $VALUES.clone();
    }

    public final int getCode() {
        return this.code;
    }

    @JvmStatic
    public static final BookType getValue(int i) {
        return INSTANCE.getValue(i);
    }

    public static EnumEntries<BookType> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ BookType[] $values() {
        return new BookType[]{UNKNOW, BID_BUY, ASK_SELL};
    }
}
