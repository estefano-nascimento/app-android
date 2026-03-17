package rico.com.br.library.bull.socketsdk.data.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/TypeChannel;", "", "", "code", "<init>", "(Ljava/lang/String;II)V", "I", "getCode", "()I", "QUOTE", "ORDER"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TypeChannel {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TypeChannel[] $VALUES;
    private final int code;
    public static final TypeChannel QUOTE = new TypeChannel("QUOTE", 0, 0);
    public static final TypeChannel ORDER = new TypeChannel("ORDER", 1, 1);

    private TypeChannel(String str, int i, int i2) {
        this.code = i2;
    }

    static {
        TypeChannel[] typeChannelArr$values = $values();
        $VALUES = typeChannelArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(typeChannelArr$values);
    }

    public static TypeChannel valueOf(String str) {
        return (TypeChannel) Enum.valueOf(TypeChannel.class, str);
    }

    public static TypeChannel[] values() {
        return (TypeChannel[]) $VALUES.clone();
    }

    public final int getCode() {
        return this.code;
    }

    public static EnumEntries<TypeChannel> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ TypeChannel[] $values() {
        return new TypeChannel[]{QUOTE, ORDER};
    }
}
