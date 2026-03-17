package rico.com.br.library.bull.socketsdk.data.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/BookUpdateAction;", "", "", "code", "<init>", "(Ljava/lang/String;II)V", "I", "getCode", "()I", "Companion", "NONE", "ADD", "MODIFY", "REMOVE", "REMOVE_ALL", "REMOVE_TOP"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BookUpdateAction extends Enum<BookUpdateAction> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ BookUpdateAction[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final int code;
    public static final BookUpdateAction NONE = new BookUpdateAction("NONE", 0, 0);
    public static final BookUpdateAction ADD = new BookUpdateAction("ADD", 1, 1);
    public static final BookUpdateAction MODIFY = new BookUpdateAction("MODIFY", 2, 2);
    public static final BookUpdateAction REMOVE = new BookUpdateAction("REMOVE", 3, 3);
    public static final BookUpdateAction REMOVE_ALL = new BookUpdateAction("REMOVE_ALL", 4, 4);
    public static final BookUpdateAction REMOVE_TOP = new BookUpdateAction("REMOVE_TOP", 5, 5);

    private BookUpdateAction(String str, int i, int i2) {
        super(str, i);
        this.code = i2;
    }

    static {
        BookUpdateAction[] bookUpdateActionArr$values = $values();
        $VALUES = bookUpdateActionArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(bookUpdateActionArr$values);
        INSTANCE = new Companion(null);
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/BookUpdateAction$Companion;", "", "<init>", "()V", "", "value", "Lrico/com/br/library/bull/socketsdk/data/model/BookUpdateAction;", "getValue", "(I)Lrico/com/br/library/bull/socketsdk/data/model/BookUpdateAction;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @JvmStatic
        public final BookUpdateAction getValue(int value) {
            if (value == 1) {
                return BookUpdateAction.ADD;
            }
            if (value == 2) {
                return BookUpdateAction.MODIFY;
            }
            if (value == 3) {
                return BookUpdateAction.REMOVE;
            }
            if (value == 4) {
                return BookUpdateAction.REMOVE_ALL;
            }
            if (value == 5) {
                return BookUpdateAction.REMOVE_TOP;
            }
            return BookUpdateAction.NONE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static BookUpdateAction valueOf(String str) {
        return (BookUpdateAction) Enum.valueOf(BookUpdateAction.class, str);
    }

    public static BookUpdateAction[] values() {
        return (BookUpdateAction[]) $VALUES.clone();
    }

    public final int getCode() {
        return this.code;
    }

    @JvmStatic
    public static final BookUpdateAction getValue(int i) {
        return INSTANCE.getValue(i);
    }

    public static EnumEntries<BookUpdateAction> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ BookUpdateAction[] $values() {
        return new BookUpdateAction[]{NONE, ADD, MODIFY, REMOVE, REMOVE_ALL, REMOVE_TOP};
    }
}
