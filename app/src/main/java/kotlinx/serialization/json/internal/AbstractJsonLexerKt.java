package kotlinx.serialization.json.internal;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "p0", "", "IsEnabledMessage", "(C)B", "", "FlutterError", "(I)C"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class AbstractJsonLexerKt {
    public static final byte IsEnabledMessage(char c) {
        if (c < '~') {
            return CharMappings.IsEnabledMessageCompanion[c];
        }
        return (byte) 0;
    }

    public static final char FlutterError(int i) {
        if (i < 117) {
            return CharMappings.IsEnabledMessage[i];
        }
        return (char) 0;
    }
}
