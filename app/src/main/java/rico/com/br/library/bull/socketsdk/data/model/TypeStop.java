package rico.com.br.library.bull.socketsdk.data.model;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\f\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0001\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\n\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rj\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/TypeStop;", "", "", "code", "<init>", "(Ljava/lang/String;IC)V", CoreConstants.Wrapper.Type.CORDOVA, "getCode", "()C", "", "intCode", "I", "getIntCode", "()I", "Companion", "UNKNOWN", "NONE", "START_LOSS", "START_GAIN", "STOP_LOSS", "STOP_GAIN"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TypeStop {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TypeStop[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final char code;
    private final int intCode;
    public static final TypeStop UNKNOWN = new TypeStop("UNKNOWN", 0, '0');
    public static final TypeStop NONE = new TypeStop("NONE", 1, '1');
    public static final TypeStop START_LOSS = new TypeStop("START_LOSS", 2, 'S');
    public static final TypeStop START_GAIN = new TypeStop("START_GAIN", 3, 'H');
    public static final TypeStop STOP_LOSS = new TypeStop("STOP_LOSS", 4, Matrix.MATRIX_TYPE_RANDOM_LT);
    public static final TypeStop STOP_GAIN = new TypeStop("STOP_GAIN", 5, 'G');

    private TypeStop(String str, int i, char c) {
        this.code = c;
        this.intCode = c;
    }

    static {
        TypeStop[] typeStopArr$values = $values();
        $VALUES = typeStopArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(typeStopArr$values);
        INSTANCE = new Companion(null);
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/TypeStop$Companion;", "", "<init>", "()V", "", "value", "Lrico/com/br/library/bull/socketsdk/data/model/TypeStop;", "fromInt", "(I)Lrico/com/br/library/bull/socketsdk/data/model/TypeStop;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final TypeStop fromInt(int value) {
            TypeStop typeStop;
            TypeStop[] typeStopArrValues = TypeStop.values();
            int length = typeStopArrValues.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    typeStop = null;
                    break;
                }
                typeStop = typeStopArrValues[i];
                if (typeStop.getIntCode() == value) {
                    break;
                }
                i++;
            }
            return typeStop == null ? TypeStop.UNKNOWN : typeStop;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static TypeStop valueOf(String str) {
        return (TypeStop) Enum.valueOf(TypeStop.class, str);
    }

    public static TypeStop[] values() {
        return (TypeStop[]) $VALUES.clone();
    }

    public final int getIntCode() {
        return this.intCode;
    }

    public final char getCode() {
        return this.code;
    }

    public static EnumEntries<TypeStop> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ TypeStop[] $values() {
        return new TypeStop[]{UNKNOWN, NONE, START_LOSS, START_GAIN, STOP_LOSS, STOP_GAIN};
    }
}
