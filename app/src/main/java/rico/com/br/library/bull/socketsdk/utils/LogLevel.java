package rico.com.br.library.bull.socketsdk.utils;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u0007\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u000b"}, d2 = {"Lrico/com/br/library/bull/socketsdk/utils/LogLevel;", "", "<init>", "()V", "", "p0", "", "IsEnabledMessageCompanion", "(I)Ljava/lang/String;", "p1", "", "(II)Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LogLevel {
    public static final LogLevel INSTANCE = new LogLevel();

    public static boolean IsEnabledMessageCompanion(int p0, int p1) {
        return (p0 & p1) == p1;
    }

    private LogLevel() {
    }

    public static String IsEnabledMessageCompanion(int p0) {
        if (p0 == 2) {
            return "ERROR";
        }
        switch (p0) {
            case 8:
                return "QUOTE";
            case 9:
                return "TRADE";
            case 10:
                return "MAPPER";
            case 11:
                return "CONNECTION";
            default:
                return "INFO";
        }
    }
}
