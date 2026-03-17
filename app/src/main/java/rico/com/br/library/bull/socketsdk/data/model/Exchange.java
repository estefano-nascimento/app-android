package rico.com.br.library.bull.socketsdk.data.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\f"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/Exchange;", "", "", "code", "<init>", "(Ljava/lang/String;II)V", "I", "getCode", "()I", "Companion", "UNKNOW", "XPBSP", "XPBMF"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Exchange extends Enum<Exchange> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Exchange[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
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
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/Exchange$Companion;", "", "<init>", "()V", "", "value", "Lrico/com/br/library/bull/socketsdk/data/model/Exchange;", "getValue", "(I)Lrico/com/br/library/bull/socketsdk/data/model/Exchange;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @JvmStatic
        public final Exchange getValue(int value) {
            if (value == 1) {
                return Exchange.XPBSP;
            }
            if (value != 2) {
                return null;
            }
            return Exchange.XPBMF;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static Exchange valueOf(String str) {
        return (Exchange) Enum.valueOf(Exchange.class, str);
    }

    public static Exchange[] values() {
        return (Exchange[]) $VALUES.clone();
    }

    public final int getCode() {
        return this.code;
    }

    @JvmStatic
    public static final Exchange getValue(int i) {
        return INSTANCE.getValue(i);
    }

    public static EnumEntries<Exchange> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ Exchange[] $values() {
        return new Exchange[]{UNKNOW, XPBSP, XPBMF};
    }
}
